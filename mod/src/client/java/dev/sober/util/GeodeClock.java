package dev.sober.util;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Map;

/**
 * Estimates how long players have been near a geode by comparing each
 * growth face's current stage against its generated start stage. Face
 * growth is modelled as a Poisson process (per-side steps); a grid of
 * candidate hour values is scored by log-likelihood and the best fit
 * plus its ±1.35 log-likelihood interval is reported. Faces hidden in
 * unloaded light fall back to the tracked light level.
 */
public final class GeodeClock {

    static final double STEPS_PER_HOUR = 0.25;
    private static final double[] HOURS = buildHours();

    private GeodeClock() {
    }

    private static double[] buildHours() {
        double[] hours = new double[100];
        hours[0] = 0.0;
        double value = 0.02;
        for (int i = 1; i < hours.length; i++) {
            hours[i] = value;
            value *= 1.075;
        }
        return hours;
    }

    public record Measure(int seen, int useful, int grownSpots, int mined, int confirmed, int wrong,
                          double hours, double low, double high, int grew, int empty) {

        public double grownShare() {
            return seen == 0 ? 0.0 : (double) grownSpots / (double) seen;
        }

        public boolean known() {
            return useful >= 3 && confirmed >= 1 && wrong * 4 <= seen;
        }

        public boolean full() {
            return Double.isInfinite(high);
        }
    }

    public static Measure measure(SeedGeodes.Geode geode, ClientLevel level) {
        return measure(geode, level, Long.MIN_VALUE);
    }

    public static Long2ObjectOpenHashMap<Measure> byChunk(SeedGeodes.Geode geode, ClientLevel level) {
        LongOpenHashSet chunks = new LongOpenHashSet();
        for (long packed : geode.buddingBlocks()) {
            chunks.add(net.minecraft.world.level.ChunkPos.asLong(
                    BlockPos.getX(packed) >> 4, BlockPos.getZ(packed) >> 4));
        }
        Long2ObjectOpenHashMap<Measure> out = new Long2ObjectOpenHashMap<>();
        if (chunks.size() < 2) {
            return out;
        }
        for (long chunk : chunks) {
            out.put(chunk, measure(geode, level, chunk));
        }
        return out;
    }

    private static long parentChunk(LongOpenHashSet budding, BlockState state, int x, int y, int z) {
        if (state.hasProperty(BlockStateProperties.FACING)) {
            Direction facing = state.getValue(BlockStateProperties.FACING);
            long back = BlockPos.asLong(x - facing.getStepX(), y - facing.getStepY(), z - facing.getStepZ());
            if (budding.contains(back)) {
                return net.minecraft.world.level.ChunkPos.asLong(
                        BlockPos.getX(back) >> 4, BlockPos.getZ(back) >> 4);
            }
        }
        for (Direction direction : Direction.values()) {
            long candidate = BlockPos.asLong(
                    x + direction.getStepX(), y + direction.getStepY(), z + direction.getStepZ());
            if (budding.contains(candidate)) {
                return net.minecraft.world.level.ChunkPos.asLong(
                        BlockPos.getX(candidate) >> 4, BlockPos.getZ(candidate) >> 4);
            }
        }
        return Long.MIN_VALUE + 1;
    }

    public static Measure measure(SeedGeodes.Geode geode, ClientLevel level, long onlyChunk) {
        boolean only = onlyChunk != Long.MIN_VALUE;
        LongOpenHashSet buddingSet = new LongOpenHashSet(geode.buddingBlocks());
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int confirmed = 0;
        int mined = 0;
        for (long packed : geode.buddingBlocks()) {
            int x = BlockPos.getX(packed);
            int y = BlockPos.getY(packed);
            int z = BlockPos.getZ(packed);
            if (!level.hasChunk(x >> 4, z >> 4)) {
                continue;
            }
            if (only && net.minecraft.world.level.ChunkPos.asLong(x >> 4, z >> 4) != onlyChunk) {
                continue;
            }
            BlockState state = level.getBlockState(cursor.set(x, y, z));
            if (state.is(Blocks.BUDDING_AMETHYST)) {
                confirmed++;
                continue;
            }
            if (!state.isAir()) {
                continue;
            }
            if (y >= 16 || neighbourShown(level, cursor)) {
                mined++;
            }
        }

        int seen = 0;
        int grownSpots = 0;
        int grew = 0;
        int empty = 0;
        int wrong = 0;
        int useful = 0;
        int litConfirmed = 0;
        int faceCount = geode.faceBlocks().length;
        int[] starts = new int[faceCount];
        int[] observedStages = new int[faceCount];
        int[] sides = new int[faceCount];

        for (int i = 0; i < faceCount; i++) {
            long packed = geode.faceBlocks()[i];
            int x = BlockPos.getX(packed);
            int y = BlockPos.getY(packed);
            int z = BlockPos.getZ(packed);
            if (!level.hasChunk(x >> 4, z >> 4)) {
                continue;
            }
            BlockState state = level.getBlockState(cursor.set(x, y, z));
            if (only && parentChunk(buddingSet, state, x, y, z) != onlyChunk) {
                continue;
            }
            int observed = SeedGeodes.stage(state);
            if (y < 16 && observed == 0 && !buddingNext(level, cursor)) {
                int lightStage = lightStage(x, y, z);
                if (lightStage == -2) {
                    continue;
                }
                observed = lightStage;
                litConfirmed++;
            }
            if (observed < 0) {
                if (y < 16) {
                    continue;
                }
                wrong++;
                seen++;
                continue;
            }
            seen++;
            if (observed == 4) {
                grownSpots++;
            }
            int start = geode.faceStart()[i];
            if (observed < start) {
                if (observed == 0) {
                    mined++;
                }
                continue;
            }
            if (start < 4) {
                if (start == 0 && observed == 0) {
                    empty++;
                    continue;
                }
                if (observed > start) {
                    grew++;
                }
            } else {
                continue;
            }
            starts[useful] = start;
            observedStages[useful] = observed;
            sides[useful] = Math.max(1, geode.faceSides()[i]);
            useful++;
        }

        if (litConfirmed >= 3) {
            confirmed = Math.max(confirmed, 2);
        }
        if (useful == 0) {
            return new Measure(seen, 0, grownSpots, mined, confirmed, wrong,
                    0.0, 0.0, Double.POSITIVE_INFINITY, grew, empty);
        }

        double[] logLik = new double[HOURS.length];
        double best = Double.NEGATIVE_INFINITY;
        int bestIndex = 0;
        for (int h = 0; h < HOURS.length; h++) {
            double ll = score(HOURS[h], starts, observedStages, sides, useful);
            logLik[h] = ll;
            if (ll > best) {
                best = ll;
                bestIndex = h;
            }
        }
        int lowIndex = bestIndex;
        while (lowIndex > 0 && logLik[lowIndex - 1] >= best - 1.35) {
            lowIndex--;
        }
        int highIndex = bestIndex;
        while (highIndex < HOURS.length - 1 && logLik[highIndex + 1] >= best - 1.35) {
            highIndex++;
        }
        double high = highIndex == HOURS.length - 1
                ? Double.POSITIVE_INFINITY : HOURS[highIndex];
        return new Measure(seen, useful, grownSpots, mined, confirmed, wrong,
                HOURS[bestIndex], HOURS[lowIndex], high, grew, empty);
    }

    private static double score(double hours, int[] starts, int[] observedStages, int[] sides, int useful) {
        double ll = 0.0;
        for (int i = 0; i < useful; i++) {
            double lambda = 1.0 + (sides[i] - 1) * STEPS_PER_HOUR * hours;
            int delta = observedStages[i] - starts[i];
            double p = observedStages[i] == 4 ? atLeast(delta, lambda) : exactly(delta, lambda);
            if (starts[i] != 0) {
                p /= Math.max(1e-12, 1.0 - exactly(0, lambda));
            }
            ll += Math.log(Math.max(p, 1e-300));
        }
        return ll;
    }

    /** Light-based fallback stage: -2 unknown/leaking, 0 dark, 1 lit by own light not neighbours'. */
    static int lightStage(int x, int y, int z) {
        int own = LightLeak.block(x, y, z);
        if (own < 0) {
            return -2;
        }
        if (own == 0) {
            return 0;
        }
        int neighbourMax = 0;
        for (Direction direction : Direction.values()) {
            neighbourMax = Math.max(neighbourMax, LightLeak.block(
                    x + direction.getStepX(), y + direction.getStepY(), z + direction.getStepZ()));
        }
        if (own < neighbourMax) {
            return -2;
        }
        return 1;
    }

    private static boolean buddingNext(ClientLevel level, BlockPos.MutableBlockPos cursor) {
        int x = cursor.getX();
        int y = cursor.getY();
        int z = cursor.getZ();
        for (Direction direction : Direction.values()) {
            BlockState state = level.getBlockState(cursor.set(
                    x + direction.getStepX(),
                    y + direction.getStepY(),
                    z + direction.getStepZ()));
            if (state.is(Blocks.BUDDING_AMETHYST)) {
                cursor.set(x, y, z);
                return true;
            }
        }
        cursor.set(x, y, z);
        return false;
    }

    private static boolean neighbourShown(ClientLevel level, BlockPos.MutableBlockPos cursor) {
        int x = cursor.getX();
        int y = cursor.getY();
        int z = cursor.getZ();
        for (Direction direction : Direction.values()) {
            BlockState state = level.getBlockState(cursor.set(
                    x + direction.getStepX(),
                    y + direction.getStepY(),
                    z + direction.getStepZ()));
            boolean shown = state.is(Blocks.AMETHYST_BLOCK)
                    || state.is(Blocks.BUDDING_AMETHYST)
                    || state.is(Blocks.CALCITE)
                    || SeedGeodes.stage(state) > 0;
            if (shown) {
                cursor.set(x, y, z);
                return true;
            }
        }
        cursor.set(x, y, z);
        return false;
    }

    /** Poisson P(X = k) for rate lambda. */
    private static double exactly(int k, double lambda) {
        if (lambda <= 0.0) {
            return k == 0 ? 1.0 : 0.0;
        }
        double logValue = -lambda + k * Math.log(lambda);
        for (int i = 2; i <= k; i++) {
            logValue -= Math.log(i);
        }
        return Math.exp(logValue);
    }

    /** Poisson P(X >= k) for rate lambda. */
    private static double atLeast(int k, double lambda) {
        if (k <= 0) {
            return 1.0;
        }
        double sum = 0.0;
        for (int i = 0; i < k; i++) {
            sum += exactly(i, lambda);
        }
        return Math.max(0.0, 1.0 - sum);
    }
}
