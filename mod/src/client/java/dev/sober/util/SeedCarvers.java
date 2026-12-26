package dev.sober.util;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;

/**
 * Simulates vanilla carver placement for a chunk on a stone-filled
 * ProtoChunk (carvers from the 17x17 neighbourhood, seeded like the
 * real generator) so the SusChunks dug-shaft check can tell natural
 * cave air from player-dug tunnels.
 */
public final class SeedCarvers {

    private static final Logger LOG = LoggerFactory.getLogger("eradicate");
    private static final ExecutorService WORKER = Executors.newFixedThreadPool(2, runnable -> {
        Thread thread = new Thread(runnable, "Eradicate seed carvers");
        thread.setDaemon(true);
        thread.setPriority(1);
        return thread;
    });
    private static final Long2ObjectOpenHashMap<ChunkAccess> CHUNKS = new Long2ObjectOpenHashMap<>();
    private static final Set<Long> PENDING = ConcurrentHashMap.newKeySet();
    private static long forSeed = Long.MIN_VALUE;
    private static boolean warned;

    private SeedCarvers() {
    }

    @Nullable
    public static ChunkAccess in(int chunkX, int chunkZ) {
        if (!SeedWorld.ready() || Minecraft.getInstance().level == null) {
            return null;
        }
        long key = ChunkPos.asLong(chunkX, chunkZ);
        synchronized (CHUNKS) {
            if (forSeed != SeedWorld.seed()) {
                forSeed = SeedWorld.seed();
                CHUNKS.clear();
                PENDING.clear();
            }
            ChunkAccess cached = CHUNKS.get(key);
            if (cached != null) {
                return cached;
            }
        }
        if (PENDING.size() < 4000 && PENDING.add(key)) {
            long seed = SeedWorld.seed();
            RegistryAccess registries = Minecraft.getInstance().level.registryAccess();
            WORKER.execute(() -> {
                try {
                    ChunkAccess carved = carve(chunkX, chunkZ, seed, registries);
                    synchronized (CHUNKS) {
                        if (forSeed == seed) {
                            if (CHUNKS.size() > 6000) {
                                CHUNKS.clear();
                            }
                            CHUNKS.put(key, carved);
                        }
                    }
                } catch (Throwable t) {
                    if (!warned) {
                        warned = true;
                        LOG.warn("Seed carvers failed", t);
                    }
                } finally {
                    PENDING.remove(key);
                }
            });
        }
        return null;
    }

    public static boolean cut(int x, int y, int z) {
        ChunkAccess chunk = in(x >> 4, z >> 4);
        if (chunk == null || y < -64 || y >= 320) {
            return false;
        }
        return chunk.getBlockState(new BlockPos(x, y, z)).isAir();
    }

    static ChunkAccess carve(int chunkX, int chunkZ, long seed, RegistryAccess registries) {
        NoiseBasedChunkGenerator generator = SeedWorld.generator();
        NoiseGeneratorSettings settings = SeedWorld.noise();
        RandomState randomState = SeedWorld.randomState();
        ChunkPos pos = new ChunkPos(chunkX, chunkZ);
        ProtoChunk chunk = new ProtoChunk(pos, UpgradeData.EMPTY, SeedWorld.OVERWORLD,
                PalettedContainerFactory.create(registries), null);
        LevelChunkSection[] sections = chunk.getSections();
        int fillSections = Math.min(13, sections.length);
        for (int sectionIndex = 0; sectionIndex < fillSections; sectionIndex++) {
            LevelChunkSection section = sections[sectionIndex];
            BlockState fill = sectionIndex < 4
                    ? Blocks.DEEPSLATE.defaultBlockState()
                    : Blocks.STONE.defaultBlockState();
            for (int x = 0; x < 16; x++) {
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {
                        section.setBlockState(x, y, z, fill, false);
                    }
                }
            }
        }

        Aquifer.FluidPicker fluidPicker = (x, y, z) ->
                new Aquifer.FluidStatus(Integer.MIN_VALUE, Blocks.AIR.defaultBlockState());
        NoiseChunk noiseChunk = chunk.getOrCreateNoiseChunk(c -> NoiseChunk.forChunk(
                c, randomState, Beardifier.EMPTY, settings, fluidPicker, Blender.empty()));
        CarvingContext context = new CarvingContext(generator, registries,
                SeedWorld.OVERWORLD, noiseChunk, randomState, settings.surfaceRule());
        var mask = chunk.getOrCreateCarvingMask();
        Aquifer aquifer = noiseChunk.aquifer();
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
        Function<BlockPos, Holder<Biome>> biomeGetter = p -> generator.getBiomeSource().getNoiseBiome(
                QuartPos.fromBlock(p.getX()),
                QuartPos.fromBlock(p.getY()),
                QuartPos.fromBlock(p.getZ()),
                randomState.sampler());

        for (int dx = -8; dx <= 8; dx++) {
            for (int dz = -8; dz <= 8; dz++) {
                ChunkPos sourcePos = new ChunkPos(chunkX + dx, chunkZ + dz);
                Holder<Biome> biome = generator.getBiomeSource().getNoiseBiome(
                        QuartPos.fromBlock(sourcePos.getMinBlockX()), 0,
                        QuartPos.fromBlock(sourcePos.getMinBlockZ()),
                        randomState.sampler());
                Iterable<Holder<ConfiguredWorldCarver<?>>> carvers =
                        biome.value().getGenerationSettings().getCarvers();
                int index = 0;
                for (Holder<ConfiguredWorldCarver<?>> holder : carvers) {
                    ConfiguredWorldCarver<?> carver = holder.value();
                    random.setLargeFeatureSeed(seed + index, sourcePos.x(), sourcePos.z());
                    if (carver.isStartChunk(random)) {
                        carver.carve(context, chunk, biomeGetter, random, aquifer, sourcePos, mask);
                    }
                    index++;
                }
            }
        }
        return chunk;
    }
}
