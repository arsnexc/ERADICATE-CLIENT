package dev.sober.util.netherite;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Watches incoming chunk/block packets in the Nether for sections whose
 * palette lists ancient debris without using it, and keeps the list of
 * candidate sections (chunkX, chunkZ, sectionY), capped at 512 with
 * oldest-first eviction. When a real ancient-debris block update lands,
 * the candidate is dropped and the reveal listener fires.
 */
public final class NetheriteChunkTracker {

    static final int MAXIMUM_CANDIDATES = 512;
    private static final int ANCIENT_STATE_ID =
            Block.BLOCK_STATE_REGISTRY.getId(Blocks.ANCIENT_DEBRIS.defaultBlockState());
    private static final ResourceKey<Level> DONUT_NETHER = ResourceKey.create(
            Registries.DIMENSION, Identifier.fromNamespaceAndPath("worlds", "smp_nether"));
    private static final Set<Candidate> CANDIDATES = new LinkedHashSet<>();
    private static WeakReference<ClientLevel> lastLevel = new WeakReference<>(null);
    private static ResourceKey<Level> lastDimension;
    private static CandidateListener listener;
    private static RevealListener revealListener;

    public record Candidate(int chunkX, int chunkZ, int sectionY) {
    }

    @FunctionalInterface
    public interface CandidateListener {
        void onCandidate(Candidate candidate);
    }

    @FunctionalInterface
    public interface RevealListener {
        void onRevealed(BlockPos pos);
    }

    private NetheriteChunkTracker() {
    }

    public static void onPacketApplied(Packet<?> packet) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || !isNether(level)) {
            return;
        }
        if (packet instanceof ClientboundLevelChunkWithLightPacket chunk) {
            trackLevel(level);
            for (int sectionY : HiddenDebrisScanner.findHiddenSections(
                    chunk.getChunkData(), level.getSectionsCount(), level.getMinSectionY(),
                    ANCIENT_STATE_ID)) {
                add(new Candidate(chunk.getX(), chunk.getZ(), sectionY));
            }
        } else if (packet instanceof ClientboundBlockUpdatePacket update) {
            onBlockUpdate(update.getPos(), update.getBlockState());
        } else if (packet instanceof ClientboundSectionBlocksUpdatePacket multi) {
            multi.runUpdates(NetheriteChunkTracker::onBlockUpdate);
        }
    }

    private static void onBlockUpdate(BlockPos pos, BlockState state) {
        if (Block.BLOCK_STATE_REGISTRY.getId(state) != ANCIENT_STATE_ID) {
            return;
        }
        if (revealListener != null) {
            revealListener.onRevealed(pos.immutable());
        }
        CANDIDATES.remove(new Candidate(pos.getX() >> 4, pos.getZ() >> 4, pos.getY() >> 4));
    }

    private static void add(Candidate candidate) {
        if (CANDIDATES.contains(candidate)) {
            return;
        }
        if (CANDIDATES.size() >= MAXIMUM_CANDIDATES) {
            var eldest = CANDIDATES.iterator();
            eldest.next();
            eldest.remove();
        }
        CANDIDATES.add(candidate);
        if (listener != null) {
            listener.onCandidate(candidate);
        }
    }

    private static void trackLevel(ClientLevel level) {
        ResourceKey<Level> dimension = level.dimension();
        if (level != lastLevel.get() || !dimension.equals(lastDimension)) {
            CANDIDATES.clear();
            lastLevel = new WeakReference<>(level);
            lastDimension = dimension;
        }
    }

    public static boolean isNether(ClientLevel level) {
        ResourceKey<Level> dimension = level.dimension();
        return dimension.equals(Level.NETHER)
                || DONUT_NETHER.equals(dimension)
                || level.dimensionTypeRegistration().is(BuiltinDimensionTypes.NETHER);
    }

    public static List<Candidate> snapshot() {
        if (Minecraft.getInstance().level != lastLevel.get()) {
            return new ArrayList<>(CANDIDATES);
        }
        return List.copyOf(CANDIDATES);
    }

    public static void setListener(CandidateListener newListener) {
        listener = newListener;
    }

    public static void setRevealListener(RevealListener newRevealListener) {
        revealListener = newRevealListener;
    }
}
