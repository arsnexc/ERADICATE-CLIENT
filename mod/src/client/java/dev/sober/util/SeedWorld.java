package dev.sober.util;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.jspecify.annotations.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Builds the vanilla overworld generator for an arbitrary seed off the
 * main thread: noise settings, the preset's chunk generator and a
 * RandomState, plus an exact (un-cached-cell) final-density function.
 * Columns of solidity are then computed on demand per (x,z) and cached
 * (LSU-bounded), as are coarse "cave open?" samples every 2 blocks.
 */
public final class SeedWorld {

    private static final Logger LOG = LoggerFactory.getLogger("eradicate");
    private static final ExecutorService WORKER = Executors.newFixedThreadPool(2,
            runnable -> daemon(runnable, "Eradicate seed world", 1));
    private static final ExecutorService URGENT = Executors.newFixedThreadPool(2,
            runnable -> daemon(runnable, "Eradicate seed world (near)", Thread.NORM_PRIORITY));
    private static final ExecutorService CAVE_WORKER = Executors.newFixedThreadPool(3,
            runnable -> daemon(runnable, "Eradicate seed caves", Thread.NORM_PRIORITY));

    private static long seed = Long.MIN_VALUE;
    private static NoiseBasedChunkGenerator generator;
    private static NoiseGeneratorSettings config;
    private static RandomState randomState;
    private static boolean failed;
    private static boolean building;
    private static RegistryAccess.Frozen registries;

    static final LevelHeightAccessor OVERWORLD = new LevelHeightAccessor() {
        @Override
        public int getHeight() {
            return 384;
        }

        @Override
        public int getMinY() {
            return -64;
        }
    };

    private static final Map<Long, boolean[]> COLUMNS = lru(60000);
    private static final Set<Long> PENDING = ConcurrentHashMap.newKeySet();
    private static final Set<Long> PENDING_NEAR = ConcurrentHashMap.newKeySet();
    private static DensityFunction exact;
    private static NoiseGeneratorSettings exactFor;
    private static boolean exactWarned;

    private static final Map<Long, boolean[]> CAVES = lru(80000);
    private static final Set<Long> CAVE_PENDING = ConcurrentHashMap.newKeySet();
    private static long caveSeed = Long.MIN_VALUE;
    private static boolean caveFailWarned;

    private SeedWorld() {
    }

    private static Thread daemon(Runnable runnable, String name, int priority) {
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(true);
        thread.setPriority(priority);
        return thread;
    }

    private static Map<Long, boolean[]> lru(int max) {
        return new LinkedHashMap<>(4096, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Long, boolean[]> eldest) {
                return size() > max;
            }
        };
    }

    public static synchronized void use(long newSeed) {
        if (seed == newSeed && (generator != null || failed || building)) {
            return;
        }
        seed = newSeed;
        generator = null;
        config = null;
        randomState = null;
        failed = false;
        synchronized (COLUMNS) {
            COLUMNS.clear();
        }
        PENDING.clear();
        PENDING_NEAR.clear();
        building = true;
        CompletableFuture.runAsync(() -> build(newSeed), WORKER);
    }

    private static void build(long forSeed) {
        try {
            RegistryAccess.Frozen access = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
            Holder<WorldPreset> preset = access.lookupOrThrow(Registries.WORLD_PRESET)
                    .getOrThrow(WorldPresets.NORMAL);
            net.minecraft.world.level.dimension.LevelStem stem = preset.value().createWorldDimensions()
                    .get(net.minecraft.world.level.dimension.LevelStem.OVERWORLD).orElseThrow();
            ChunkGenerator presetGenerator = stem.generator();
            NoiseGeneratorSettings settings = access.lookupOrThrow(Registries.NOISE_SETTINGS)
                    .getOrThrow(NoiseGeneratorSettings.OVERWORLD).value();
            RandomState state = RandomState.create(access, NoiseGeneratorSettings.OVERWORLD, forSeed);
            if (seed == forSeed) {
                registries = access;
                config = settings;
                generator = (NoiseBasedChunkGenerator) presetGenerator;
                randomState = state;
                LOG.info("Seed world ready for seed {}", forSeed);
            }
        } catch (Throwable t) {
            failed = true;
            LOG.error("Could not build the seed world", t);
        } finally {
            if (seed == forSeed) {
                building = false;
            }
        }
    }

    public static long seed() {
        return seed;
    }

    public static NoiseBasedChunkGenerator generator() {
        return generator;
    }

    public static NoiseGeneratorSettings noise() {
        return config;
    }

    @Nullable
    public static RandomState randomState() {
        return randomState;
    }

    public static RegistryAccess.Frozen registries() {
        return registries;
    }

    public static boolean ready() {
        return generator != null && config != null;
    }

    public static boolean failed() {
        return failed;
    }

    public static int cached() {
        synchronized (COLUMNS) {
            return COLUMNS.size();
        }
    }

    public static int pending() {
        return PENDING.size();
    }

    static long key(int x, int z) {
        return (long) x << 32 | (long) z & 4294967295L;
    }

    private static DensityFunction buildExact(NoiseGeneratorSettings settings) {
        try {
            return ExactDensity.of(randomState.router().finalDensity());
        } catch (Throwable t) {
            if (!exactWarned) {
                exactWarned = true;
                LOG.warn("Exact terrain could not be built, using the plain terrain function", t);
            }
            return ExactDensity.of(settings.noiseRouter().finalDensity());
        }
    }

    public static double density(int x, int y, int z) {
        DensityFunction fn = exact;
        NoiseGeneratorSettings current = config;
        if (fn == null || exactFor != current) {
            synchronized (SeedWorld.class) {
                if (exact == null || exactFor != config) {
                    exact = buildExact(config);
                    exactFor = config;
                }
                fn = exact;
            }
        }
        return fn.compute(new DensityFunction.SinglePointContext(x, y, z));
    }

    public static boolean solidNow(int x, int y, int z) {
        if (y < -63) {
            return true;
        }
        return density(x, y, z) > 0.0;
    }

    @Nullable
    public static boolean[] caves(int x, int z) {
        if (!ready()) {
            return null;
        }
        long key = key(x, z);
        synchronized (CAVES) {
            if (caveSeed != seed) {
                caveSeed = seed;
                CAVES.clear();
                CAVE_PENDING.clear();
            }
            boolean[] cachedColumn = CAVES.get(key);
            if (cachedColumn != null) {
                return cachedColumn;
            }
        }
        if (CAVE_PENDING.size() < 30000 && CAVE_PENDING.add(key)) {
            long forSeed = seed;
            CAVE_WORKER.execute(() -> computeCaves(x, z, forSeed, key));
        }
        return null;
    }

    private static void computeCaves(int x, int z, long forSeed, long key) {
        try {
            boolean[] column = new boolean[32];
            for (int i = 0; i < 32; i++) {
                int y = -64 + i * 2;
                column[i] = y > -60 && density(x, y, z) <= 0.0;
            }
            synchronized (CAVES) {
                if (caveSeed == forSeed) {
                    CAVES.put(key, column);
                }
            }
        } catch (Throwable t) {
            if (!caveFailWarned) {
                caveFailWarned = true;
                LOG.warn("Seed cave column failed", t);
            }
        } finally {
            CAVE_PENDING.remove(key);
        }
    }

    public static int solid(int x, int y, int z) {
        boolean[] column = column(x, z, false);
        return solidAt(column, y);
    }

    public static int solidNear(int x, int y, int z) {
        boolean[] column = column(x, z, true);
        return solidAt(column, y);
    }

    private static int solidAt(@Nullable boolean[] column, int y) {
        if (column == null) {
            return 1;
        }
        int index = y + 64;
        if (index < 0 || index >= column.length) {
            return 0;
        }
        return column[index] ? 1 : 0;
    }

    public static int surface(int x, int z) {
        boolean[] column = column(x, z);
        if (column == null) {
            return Integer.MIN_VALUE;
        }
        for (int i = column.length - 1; i >= 0; i--) {
            if (column[i]) {
                return i - 64;
            }
        }
        return -64;
    }

    @Nullable
    public static boolean[] column(int x, int z) {
        return column(x, z, false);
    }

    @Nullable
    public static boolean[] column(int x, int z, boolean near) {
        if (!ready()) {
            return null;
        }
        long key = key(x, z);
        synchronized (COLUMNS) {
            boolean[] cachedColumn = COLUMNS.get(key);
            if (cachedColumn != null) {
                return cachedColumn;
            }
        }
        Set<Long> set = PENDING;
        if (near && !PENDING.contains(key)) {
            set = PENDING_NEAR;
        }
        if (set.size() < 20000 && set.add(key)) {
            NoiseBasedChunkGenerator gen = generator;
            NoiseGeneratorSettings cfg = config;
            Set<Long> pendingSet = set;
            ExecutorService executor = near ? URGENT : WORKER;
            CompletableFuture.runAsync(() -> computeColumn(gen, x, z, cfg, key, pendingSet), executor);
        }
        return null;
    }

    private static void computeColumn(NoiseBasedChunkGenerator gen, int x, int z,
                                      NoiseGeneratorSettings cfg, long key, Set<Long> set) {
        try {
            if (gen == null || randomState == null) {
                return;
            }
            net.minecraft.world.level.NoiseColumn column = gen.getBaseColumn(x, z, OVERWORLD, randomState);
            boolean[] result = new boolean[384];
            for (int y = -64; y < 40; y++) {
                boolean solid = y < -59 || density(x, y, z) > 0.0;
                result[y + 64] = solid;
            }
            for (int y = 40; y < 320; y++) {
                BlockState state = column.getBlock(y);
                boolean solid = !state.isAir() && state.getFluidState().isEmpty();
                result[y + 64] = solid;
            }
            synchronized (COLUMNS) {
                COLUMNS.put(key, result);
            }
        } catch (Throwable ignored) {
        } finally {
            set.remove(key);
        }
    }

    /** Biome name at a position from the seed world ("" on failure). */
    public static String biomeName(int x, int y, int z) {
        try {
            Holder<Biome> holder = generator.getBiomeSource().getNoiseBiome(
                    net.minecraft.core.QuartPos.fromBlock(x),
                    net.minecraft.core.QuartPos.fromBlock(y),
                    net.minecraft.core.QuartPos.fromBlock(z), randomState.sampler());
            return holder.unwrapKey().map(k -> k.identifier().getPath()).orElse("");
        } catch (Throwable t) {
            return "";
        }
    }

}
