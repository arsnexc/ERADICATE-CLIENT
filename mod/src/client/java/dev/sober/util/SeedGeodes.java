package dev.sober.util;

import io.eradicate.client.mixin.ChunkGeneratorFeaturesAccessor;
import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.WorldGenLevel;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.jspecify.annotations.Nullable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Replays the amethyst-geode configured feature against a stand-in
 * level for a given chunk (terrain from the seed world, writes captured
 * in a map) to learn where geodes would generate: budding blocks, the
 * growth faces around them and each face's starting stage.
 */
public final class SeedGeodes {

    private static final Logger LOG = LoggerFactory.getLogger("eradicate");
    private static final ExecutorService WORKER = Executors.newFixedThreadPool(
            Math.max(1, Math.min(2, Runtime.getRuntime().availableProcessors() / 4)),
            runnable -> {
                Thread thread = new Thread(runnable, "Eradicate seed geodes");
                thread.setDaemon(true);
                thread.setPriority(1);
                return thread;
            });
    private static final Long2ObjectOpenHashMap<Optional<Geode>> CHUNKS = new Long2ObjectOpenHashMap<>();
    private static final Set<Long> PENDING = ConcurrentHashMap.newKeySet();
    private static long forSeed = Long.MIN_VALUE;
    private static Holder<PlacedFeature> feature;
    private static int index = 1;

    private SeedGeodes() {
    }

    /** Growth stage of a block: 0 = no bud, 1..3 = bud sizes, 4 = cluster. */
    static int stage(BlockState state) {
        if (state.is(Blocks.SMALL_AMETHYST_BUD)) {
            return 1;
        }
        if (state.is(Blocks.MEDIUM_AMETHYST_BUD)) {
            return 2;
        }
        if (state.is(Blocks.LARGE_AMETHYST_BUD)) {
            return 3;
        }
        if (state.is(Blocks.AMETHYST_CLUSTER)) {
            return 4;
        }
        if (state.isAir() || state.is(Blocks.WATER)) {
            return 0;
        }
        return 1;
    }

    private static synchronized boolean prepare() {
        if (!SeedWorld.ready()) {
            return false;
        }
        if (forSeed != SeedWorld.seed()) {
            forSeed = SeedWorld.seed();
            synchronized (CHUNKS) {
                CHUNKS.clear();
            }
            PENDING.clear();
            feature = null;
            index = 1;
        }
        if (feature != null) {
            return true;
        }
        try {
            RegistryAccess.Frozen registries = SeedWorld.registries();
            Holder<PlacedFeature> holder = registries.lookupOrThrow(Registries.PLACED_FEATURE)
                    .getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE,
                            Identifier.withDefaultNamespace("amethyst_geode")));
            int step = GenerationStep.Decoration.UNDERGROUND_ORES.ordinal();
            var featuresPerStep = ((ChunkGeneratorFeaturesAccessor) SeedWorld.generator())
                    .eradicate$featuresPerStep().get();
            index = featuresPerStep.get(step).indexMapping().applyAsInt(holder.value());
            feature = holder;
            LOG.info("Seed geodes: amethyst geode is feature {} of step {}", index, step);
            return true;
        } catch (Throwable t) {
            LOG.error("Seed geodes could not find the geode feature", t);
            return false;
        }
    }

    @Nullable
    public static Optional<Geode> in(int chunkX, int chunkZ) {
        if (!prepare()) {
            return null;
        }
        long key = net.minecraft.world.level.ChunkPos.asLong(chunkX, chunkZ);
        synchronized (CHUNKS) {
            Optional<Geode> cached = CHUNKS.get(key);
            if (cached != null) {
                return cached;
            }
        }
        if (PENDING.size() < 2000 && PENDING.add(key)) {
            WORKER.execute(() -> {
                Optional<Geode> result;
                try {
                    result = Optional.ofNullable(generate(chunkX, chunkZ));
                } catch (Throwable t) {
                    LOG.warn("Seed geode failed at chunk {} {}: {}", chunkX, chunkZ, t.toString());
                    result = Optional.empty();
                }
                synchronized (CHUNKS) {
                    if (CHUNKS.size() > 50000) {
                        CHUNKS.clear();
                    }
                    CHUNKS.put(key, result);
                }
                PENDING.remove(key);
            });
        }
        return null;
    }

    @Nullable
    public static Geode generateNow(int chunkX, int chunkZ) {
        if (!prepare()) {
            return null;
        }
        return generate(chunkX, chunkZ);
    }

    @Nullable
    private static Geode generate(int chunkX, int chunkZ) {
        long seed = SeedWorld.seed();
        ChunkGenerator generator = SeedWorld.generator();
        NoiseGeneratorSettings settings = SeedWorld.noise();
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
        long decorationSeed = random.setDecorationSeed(seed, chunkX * 16, chunkZ * 16);
        random.setFeatureSeed(decorationSeed, index,
                GenerationStep.Decoration.UNDERGROUND_ORES.ordinal());
        Stand stand = new Stand(seed, generator, settings);
        WorldGenLevel level = (WorldGenLevel) Proxy.newProxyInstance(
                SeedWorld.class.getClassLoader(), new Class<?>[]{WorldGenLevel.class}, stand);
        boolean placed = feature.value().place(level, generator, random,
                new BlockPos(chunkX * 16, -64, chunkZ * 16));
        if (!placed || stand.placed.isEmpty()) {
            return null;
        }
        it.unimi.dsi.fastutil.longs.LongArrayList budding = new it.unimi.dsi.fastutil.longs.LongArrayList();
        int buds = 0;
        int startClusters = 0;
        long sumX = 0;
        long sumY = 0;
        long sumZ = 0;
        int centroidCount = 0;
        for (Long2ObjectOpenHashMap.Entry<BlockState> entry : stand.placed.long2ObjectEntrySet()) {
            BlockState state = entry.getValue();
            BlockPos pos = BlockPos.of(entry.getLongKey());
            if (state.is(Blocks.BUDDING_AMETHYST)) {
                budding.add(entry.getLongKey());
            } else if (state.is(Blocks.AMETHYST_CLUSTER)) {
                startClusters++;
                buds++;
            } else if (state.is(Blocks.SMALL_AMETHYST_BUD)
                    || state.is(Blocks.MEDIUM_AMETHYST_BUD)
                    || state.is(Blocks.LARGE_AMETHYST_BUD)) {
                buds++;
            }
            if (state.is(Blocks.AMETHYST_BLOCK) || state.is(Blocks.BUDDING_AMETHYST)) {
                sumX += pos.getX();
                sumY += pos.getY();
                sumZ += pos.getZ();
                centroidCount++;
            }
        }
        if (budding.isEmpty() || centroidCount == 0) {
            return null;
        }
        Long2IntLinkedOpenHashMap faceCounts = new Long2IntLinkedOpenHashMap();
        for (long buddingPos : budding) {
            BlockPos center = BlockPos.of(buddingPos);
            for (Direction direction : Direction.values()) {
                BlockPos neighbor = center.relative(direction);
                if (stage(stand.state(neighbor)) > 0) {
                    faceCounts.addTo(neighbor.asLong(), 1);
                }
            }
        }
        long[] faceBlocks = new long[faceCounts.size()];
        byte[] faceStart = new byte[faceCounts.size()];
        byte[] faceSides = new byte[faceCounts.size()];
        int i = 0;
        for (Long2IntLinkedOpenHashMap.Entry entry : faceCounts.long2IntEntrySet()) {
            faceBlocks[i] = entry.getLongKey();
            faceStart[i] = (byte) stage(stand.state(BlockPos.of(entry.getLongKey())));
            faceSides[i] = (byte) entry.getIntValue();
            i++;
        }
        return new Geode(
                (int) (sumX / centroidCount),
                (int) (sumY / centroidCount),
                (int) (sumZ / centroidCount),
                budding.size(), faceBlocks.length, buds, startClusters,
                budding.toLongArray(), faceBlocks, faceStart, faceSides);
    }

    /** A generated geode: centroid, block inventories and growth faces. */
    public record Geode(int x, int y, int z, int budding, int faces, int buds, int startClusters,
                        long[] buddingBlocks, long[] faceBlocks, byte[] faceStart, byte[] faceSides) {
    }

    /** Stand-in WorldGenLevel over seed terrain; captures everything the feature writes. */
    static final class Stand implements InvocationHandler {
        Function<BlockPos, BlockState> base;
        BiFunction<Integer, Integer, Object> chunks;
        final Long2ObjectOpenHashMap<BlockState> placed = new Long2ObjectOpenHashMap<>();
        private final Long2ObjectOpenHashMap<BlockState> terrain = new Long2ObjectOpenHashMap<>();
        private final Map<Long, NoiseColumn> columns = new ConcurrentHashMap<>();
        private final long seed;
        private final ChunkGenerator gen;
        private final NoiseGeneratorSettings noise;
        private static final Set<String> WARNED = ConcurrentHashMap.newKeySet();

        Stand(long seed, ChunkGenerator gen, NoiseGeneratorSettings noise) {
            this.seed = seed;
            this.gen = gen;
            this.noise = noise;
        }

        private NoiseColumn column(int x, int z) {
            long key = (long) x << 32 | (long) z & 4294967295L;
            return columns.computeIfAbsent(key, ignored ->
                    gen.getBaseColumn(x, z, SeedWorld.OVERWORLD, SeedWorld.randomState()));
        }

        BlockState state(BlockPos pos) {
            long key = pos.asLong();
            BlockState state = placed.get(key);
            if (state != null) {
                return state;
            }
            state = terrain.get(key);
            if (state != null) {
                return state;
            }
            if (base != null) {
                state = base.apply(pos);
                if (state != null) {
                    return state;
                }
            }
            int y = pos.getY();
            if (y <= -64) {
                state = Blocks.BEDROCK.defaultBlockState();
            } else if (SeedWorld.solidNow(pos.getX(), y, pos.getZ())) {
                state = Blocks.STONE.defaultBlockState();
            } else {
                BlockState columnState = column(pos.getX(), pos.getZ()).getBlock(y);
                if (columnState.is(Blocks.WATER) || columnState.is(Blocks.LAVA)) {
                    state = columnState;
                } else {
                    state = Blocks.AIR.defaultBlockState();
                }
            }
            terrain.put(key, state);
            return state;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            if (chunks != null && args != null && args.length >= 1
                    && ChunkAccess.class.isAssignableFrom(method.getReturnType())) {
                if (args.length >= 2 && args[0] instanceof Integer && args[1] instanceof Integer) {
                    return chunks.apply((Integer) args[0], (Integer) args[1]);
                }
                if (args[0] instanceof BlockPos pos) {
                    return chunks.apply(pos.getX() >> 4, pos.getZ() >> 4);
                }
            }
            if (chunks != null && args != null && args.length == 3
                    && method.getReturnType() == int.class
                    && args[0] instanceof net.minecraft.world.level.levelgen.Heightmap.Types types
                    && args[1] instanceof Integer x && args[2] instanceof Integer z) {
                Object chunk = chunks.apply(x >> 4, z >> 4);
                if (chunk instanceof ChunkAccess access) {
                    return access.getHeight(types, x & 15, z & 15) + 1;
                }
            }
            switch (method.getName()) {
                case "getBlockState":
                    return state((BlockPos) args[0]);
                case "getFluidState":
                    return state((BlockPos) args[0]).getFluidState();
                case "setBlockState":
                    placed.put(((BlockPos) args[0]).asLong(), (BlockState) args[1]);
                    return true;
                case "removeBlock":
                    placed.put(((BlockPos) args[0]).asLong(), Blocks.AIR.defaultBlockState());
                    return true;
                case "testBlockState":
                    return ((Predicate<BlockState>) args[1]).test(state((BlockPos) args[0]));
                case "testFluidState":
                    return ((Predicate<?>) args[1]).test(state((BlockPos) args[0]).getFluidState());
                case "isAir":
                    return state((BlockPos) args[0]).isAir();
                case "getMinY":
                    return -64;
                case "getHeight":
                    return 384;
                case "getMaxY":
                    return 319;
                case "getMinSectionY":
                    return -4;
                case "getMaxSectionY":
                    return 20;
                case "getSeed":
                    return seed;
                case "isValidForSetBlock":
                    return true;
                case "getBiome": {
                    BlockPos pos = (BlockPos) args[0];
                    return gen.getBiomeSource().getNoiseBiome(
                            QuartPos.fromBlock(pos.getX()),
                            QuartPos.fromBlock(pos.getY()),
                            QuartPos.fromBlock(pos.getZ()),
                            SeedWorld.randomState().sampler());
                }
                case "scheduleTick":
                case "setCurrentlyGenerating":
                    return null;
                case "hashCode":
                    return System.identityHashCode(proxy);
                case "equals":
                    return proxy == args[0];
                case "toString":
                    return "SeedGeodes.Stand";
                default:
                    break;
            }
            if (method.isDefault()) {
                return InvocationHandler.invokeDefault(proxy, method, args);
            }
            if (WARNED.add(method.getName())) {
                LOG.info("Seed geodes: stand in world asked for {}", method.getName());
            }
            Class<?> type = method.getReturnType();
            if (type == boolean.class) {
                return false;
            }
            if (type == int.class) {
                return 0;
            }
            if (type == long.class) {
                return 0L;
            }
            if (type == float.class) {
                return 0.0f;
            }
            if (type == double.class) {
                return 0.0;
            }
            return null;
        }
    }

}
