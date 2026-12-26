package dev.sober.modules;

import dev.sober.util.netherite.NetheriteChunkTracker;
import io.eradicate.client.mixin.BlockStatePredictionAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The Advanced Finder engine: for every candidate section near the
 * player it "probes" blocks with reach-limited destroy-start packets —
 * the server answers with the block's true state, exposing disguised
 * ancient debris. Probe budget refills at 18/tick (cap 600); positions
 * on a 3-grid go first, then the rest, nearest first. A section is done
 * when a recount finds no unprobed probe-worthy block left.
 */
final class AdvancedFinder {

    private static final double REACH = 5.0;
    private static final double PROBES_PER_TICK = 18.0;
    private static final double BURST = 600.0;
    private static final int RECOUNT_INTERVAL_TICKS = 10;
    private static final int MAX_REVEALED = 256;
    private static final int MISSING_REFRESH_TICKS = 10;

    interface ProbeVisitor {
        void visit(int x, int y, int z, int ageTicks);
    }

    interface MissingVisitor {
        void visit(int x, int y, int z);
    }

    static final class Scan {
        final NetheriteChunkTracker.Candidate section;
        final BitSet probed = new BitSet(4096);
        final int[] stamp = new int[4096];
        final int[] missing = new int[4096];
        int total;
        int sent;
        boolean dirty;
        int missingCount;
        int missingAt = -100;

        Scan(NetheriteChunkTracker.Candidate section, int total) {
            this.section = section;
            this.total = total;
        }
    }

    record Probe(Scan scan, int index, BlockPos pos, double distanceSq) {
    }

    private final NetheriteFinder module;
    private final Map<NetheriteChunkTracker.Candidate, Scan> scans = new HashMap<>();
    private final Set<NetheriteChunkTracker.Candidate> done = new HashSet<>();
    private final Set<BlockPos> revealed = new LinkedHashSet<>();
    private boolean armed;
    private int ticks;
    private double budget;
    private int recountCooldown;
    private int handWarning;
    private String lastReason = "";
    private ClientLevel level;

    AdvancedFinder(NetheriteFinder module) {
        this.module = module;
    }

    boolean armed() {
        return armed;
    }

    Collection<BlockPos> revealed() {
        return revealed;
    }

    boolean isDone(NetheriteChunkTracker.Candidate candidate) {
        return done.contains(candidate);
    }

    float progress(NetheriteChunkTracker.Candidate candidate) {
        if (!armed) {
            return -1.0f;
        }
        Scan scan = scans.get(candidate);
        return scan == null ? -1.0f : fraction(scan);
    }

    private static float fraction(Scan scan) {
        if (scan.total == 0) {
            return 1.0f;
        }
        return Math.min(1.0f, (float) scan.sent / (float) scan.total);
    }

    void forEachProbe(Vec3 eye, double radius, int limit, float minFraction, ProbeVisitor visitor) {
        if (!armed) {
            return;
        }
        double radiusSq = radius * radius;
        int count = 0;
        for (Scan scan : scans.values()) {
            if (Float.compare(fraction(scan), minFraction) < 0) {
                continue;
            }
            int baseX = scan.section.chunkX() << 4;
            int baseY = scan.section.sectionY() << 4;
            int baseZ = scan.section.chunkZ() << 4;
            for (int i = 0; i < 4096; i++) {
                int stamp = scan.stamp[i];
                if (stamp == 0) {
                    continue;
                }
                int x = baseX + (i & 15);
                int y = baseY + (i >> 8);
                int z = baseZ + ((i >> 4) & 15);
                double dx = x + 0.5 - eye.x;
                double dy = y + 0.5 - eye.y;
                double dz = z + 0.5 - eye.z;
                if (dx * dx + dy * dy + dz * dz > radiusSq) {
                    continue;
                }
                visitor.visit(x, y, z, ticks - stamp + 1);
                if (++count >= limit) {
                    return;
                }
            }
        }
    }

    void forEachMissing(Vec3 eye, double radius, int limit, float minFraction, MissingVisitor visitor) {
        if (!armed) {
            return;
        }
        double radiusSq = radius * radius;
        int count = 0;
        for (Scan scan : scans.values()) {
            if (Float.compare(fraction(scan), minFraction) < 0) {
                continue;
            }
            refreshMissing(scan);
            int baseX = scan.section.chunkX() << 4;
            int baseY = scan.section.sectionY() << 4;
            int baseZ = scan.section.chunkZ() << 4;
            for (int i = 0; i < scan.missingCount; i++) {
                int index = scan.missing[i];
                if (scan.probed.get(index)) {
                    continue;
                }
                int x = baseX + (index & 15);
                int y = baseY + (index >> 8);
                int z = baseZ + ((index >> 4) & 15);
                double dx = x + 0.5 - eye.x;
                double dy = y + 0.5 - eye.y;
                double dz = z + 0.5 - eye.z;
                if (dx * dx + dy * dy + dz * dz > radiusSq) {
                    continue;
                }
                visitor.visit(x, y, z);
                if (++count >= limit) {
                    return;
                }
            }
        }
    }

    private void refreshMissing(Scan scan) {
        if (level == null || ticks - scan.missingAt < MISSING_REFRESH_TICKS) {
            return;
        }
        scan.missingAt = ticks;
        int baseX = scan.section.chunkX() << 4;
        int baseY = scan.section.sectionY() << 4;
        int baseZ = scan.section.chunkZ() << 4;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int count = 0;
        for (int i = scan.probed.nextClearBit(0); i < 4096; i = scan.probed.nextClearBit(i + 1)) {
            cursor.set(baseX + (i & 15), baseY + (i >> 8), baseZ + ((i >> 4) & 15));
            if (worthProbing(level, cursor)) {
                scan.missing[count++] = i;
            }
        }
        scan.missingCount = count;
    }

    void arm() {
        armed = true;
        lastReason = "";
    }

    void disarm(Minecraft client) {
        armed = false;
        lastReason = "";
    }

    void reset(Minecraft client) {
        disarm(client);
        scans.clear();
        done.clear();
        revealed.clear();
        budget = 0.0;
        level = null;
    }

    boolean onRevealed(BlockPos pos) {
        NetheriteChunkTracker.Candidate section =
                new NetheriteChunkTracker.Candidate(pos.getX() >> 4, pos.getZ() >> 4, pos.getY() >> 4);
        if (!revealed.add(pos)) {
            return false;
        }
        if (revealed.size() > MAX_REVEALED) {
            Iterator<BlockPos> it = revealed.iterator();
            it.next();
            it.remove();
        }
        if (armed && scans.remove(section) != null) {
            done.add(section);
            module.notifyChat("Ancient debris found at " + pos.getX() + " " + pos.getY() + " " + pos.getZ());
        }
        return true;
    }

    void maintain(Minecraft client) {
        ClientLevel current = client.level;
        if (current != level) {
            scans.clear();
            done.clear();
            revealed.clear();
            level = current;
        } else if (current != null) {
            revealed.removeIf(pos -> !current.getBlockState(pos).is(Blocks.ANCIENT_DEBRIS));
        }
    }

    void tick(Minecraft client) {
        if (!armed) {
            return;
        }
        LocalPlayer player = client.player;
        ClientLevel currentLevel = client.level;
        if (player == null || currentLevel == null || player.connection == null
                || client.gameMode == null) {
            return;
        }
        ticks++;
        budget = Math.min(BURST, budget + PROBES_PER_TICK);
        if (handWarning > 0) {
            handWarning--;
        }
        if (!NetheriteChunkTracker.isNether(currentLevel)) {
            hold("Not in the Nether");
            return;
        }
        lastReason = "";
        if (client.screen != null || player.isSpectator() || client.gameMode == null) {
            return;
        }
        Vec3 eye = player.getEyePosition();
        refreshScans(currentLevel, eye);
        if (scans.isEmpty() || budget < 1.0) {
            return;
        }
        List<Probe> probes = collect(currentLevel, eye);
        if (probes.isEmpty()) {
            return;
        }
        int currentSlot = player.getInventory().getSelectedSlot();
        int slot = probeSlot(player, currentSlot);
        if (slot < 0) {
            if (handWarning <= 0) {
                handWarning = 200;
                module.notifyChat("Hotbar needs an empty or non-tool slot");
            }
            return;
        }
        if (slot != currentSlot) {
            player.connection.send(new ServerboundSetCarriedItemPacket(slot));
        }
        BlockPos last = null;
        for (Probe probe : probes) {
            if (budget < 1.0) {
                break;
            }
            sendAction(player, currentLevel,
                    ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK, probe.pos());
            probe.scan().probed.set(probe.index());
            probe.scan().sent++;
            probe.scan().stamp[probe.index()] = ticks;
            probe.scan().dirty = true;
            budget -= 1.0;
            last = probe.pos();
        }
        if (last != null) {
            sendAction(player, currentLevel,
                    ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, last);
        }
        if (slot != currentSlot) {
            player.connection.send(new ServerboundSetCarriedItemPacket(currentSlot));
        }
    }

    private void refreshScans(ClientLevel currentLevel, Vec3 eye) {
        Set<NetheriteChunkTracker.Candidate> current =
                new HashSet<>(NetheriteChunkTracker.snapshot());
        scans.keySet().retainAll(current);
        for (NetheriteChunkTracker.Candidate candidate : current) {
            if (done.contains(candidate) || scans.containsKey(candidate)) {
                continue;
            }
            if (distanceToSectionSq(eye, candidate) > REACH * REACH) {
                continue;
            }
            scans.put(candidate, new Scan(candidate, countProbeable(currentLevel, candidate)));
        }
        if (--recountCooldown > 0) {
            return;
        }
        recountCooldown = RECOUNT_INTERVAL_TICKS;
        Iterator<Scan> it = scans.values().iterator();
        while (it.hasNext()) {
            Scan scan = it.next();
            if (!scan.dirty) {
                continue;
            }
            scan.dirty = false;
            if (hasUnprobed(currentLevel, scan)) {
                continue;
            }
            it.remove();
            done.add(scan.section);
            NetheriteChunkTracker.Candidate s = scan.section;
            module.notifyChat("Section clean at " + (s.chunkX() * 16 + 8) + " "
                    + (s.sectionY() * 16 + 8) + " " + (s.chunkZ() * 16 + 8));
        }
    }

    private List<Probe> collect(ClientLevel currentLevel, Vec3 eye) {
        List<Probe> primary = new ArrayList<>();
        List<Probe> rest = new ArrayList<>();
        int reach = (int) Math.ceil(REACH);
        int eyeX = (int) Math.floor(eye.x);
        int eyeY = (int) Math.floor(eye.y);
        int eyeZ = (int) Math.floor(eye.z);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (Scan scan : scans.values()) {
            int baseX = scan.section.chunkX() << 4;
            int baseY = scan.section.sectionY() << 4;
            int baseZ = scan.section.chunkZ() << 4;
            int minX = Math.max(baseX, eyeX - reach);
            int maxX = Math.min(baseX + 15, eyeX + reach);
            int minY = Math.max(baseY, eyeY - reach);
            int maxY = Math.min(baseY + 15, eyeY + reach);
            int minZ = Math.max(baseZ, eyeZ - reach);
            int maxZ = Math.min(baseZ + 15, eyeZ + reach);
            for (int x = minX; x <= maxX; x++) {
                for (int y = minY; y <= maxY; y++) {
                    for (int z = minZ; z <= maxZ; z++) {
                        int localX = x & 15;
                        int localY = y & 15;
                        int localZ = z & 15;
                        int index = (localY << 8) | (localZ << 4) | localX;
                        if (scan.probed.get(index)) {
                            continue;
                        }
                        cursor.set(x, y, z);
                        double distSq = distanceToBlockSq(eye, cursor);
                        if (distSq > REACH * REACH) {
                            continue;
                        }
                        if (!worthProbing(currentLevel, cursor)) {
                            scan.probed.set(index);
                            continue;
                        }
                        Probe probe = new Probe(scan, index, cursor.immutable(), distSq);
                        if (localX % 3 == 1 && localY % 3 == 1 && localZ % 3 == 1) {
                            primary.add(probe);
                        } else {
                            rest.add(probe);
                        }
                    }
                }
            }
        }
        primary.sort(Comparator.comparingDouble(Probe::distanceSq));
        rest.sort(Comparator.comparingDouble(Probe::distanceSq));
        primary.addAll(rest);
        return primary;
    }

    private static int countProbeable(ClientLevel level, NetheriteChunkTracker.Candidate section) {
        int baseX = section.chunkX() << 4;
        int baseY = section.sectionY() << 4;
        int baseZ = section.chunkZ() << 4;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        int count = 0;
        for (int i = 0; i < 4096; i++) {
            cursor.set(baseX + (i & 15), baseY + (i >> 8), baseZ + ((i >> 4) & 15));
            if (worthProbing(level, cursor)) {
                count++;
            }
        }
        return count;
    }

    private static boolean hasUnprobed(ClientLevel level, Scan scan) {
        int baseX = scan.section.chunkX() << 4;
        int baseY = scan.section.sectionY() << 4;
        int baseZ = scan.section.chunkZ() << 4;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int i = scan.probed.nextClearBit(0); i < 4096; i = scan.probed.nextClearBit(i + 1)) {
            cursor.set(baseX + (i & 15), baseY + (i >> 8), baseZ + ((i >> 4) & 15));
            if (worthProbing(level, cursor)) {
                return true;
            }
        }
        return false;
    }

    private static boolean worthProbing(ClientLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return false;
        }
        if (!state.canOcclude()) {
            return false;
        }
        if (state.is(Blocks.ANCIENT_DEBRIS)) {
            return false;
        }
        return state.getLightDampening(level, pos) > 0;
    }

    private void hold(String reason) {
        if (reason.equals(lastReason)) {
            return;
        }
        lastReason = reason;
        module.notifyChat(reason);
    }

    private static void sendAction(LocalPlayer player, ClientLevel level,
                                   ServerboundPlayerActionPacket.Action action, BlockPos pos) {
        BlockStatePredictionHandler predicting =
                ((BlockStatePredictionAccessor) level).eradicate$getPredictionHandler().startPredicting();
        try {
            player.connection.send(new ServerboundPlayerActionPacket(
                    action, pos, net.minecraft.core.Direction.DOWN, predicting.currentSequence()));
        } finally {
            predicting.close();
        }
    }

    private static double distanceToSectionSq(Vec3 eye, NetheriteChunkTracker.Candidate section) {
        double minX = (double) section.chunkX() * 16.0;
        double minY = (double) section.sectionY() * 16.0;
        double minZ = (double) section.chunkZ() * 16.0;
        double dx = Math.max(0.0, Math.max(minX - eye.x, eye.x - minX + 16.0));
        double dy = Math.max(0.0, Math.max(minY - eye.y, eye.y - minY + 16.0));
        double dz = Math.max(0.0, Math.max(minZ - eye.z, eye.z - minZ + 16.0));
        return dx * dx + dy * dy + dz * dz;
    }

    private static double distanceToBlockSq(Vec3 eye, BlockPos pos) {
        double dx = Math.max(0.0, Math.max((double) pos.getX() - eye.x, eye.x - (double) pos.getX() + 1.0));
        double dy = Math.max(0.0, Math.max((double) pos.getY() - eye.y, eye.y - (double) pos.getY() + 1.0));
        double dz = Math.max(0.0, Math.max((double) pos.getZ() - eye.z, eye.z - (double) pos.getZ() + 1.0));
        return dx * dx + dy * dy + dz * dz;
    }

    private static int probeSlot(LocalPlayer player, int currentSlot) {
        if (!isTool(player.getInventory().getItem(currentSlot))) {
            return currentSlot;
        }
        for (int i = 0; i < 9; i++) {
            if (player.getInventory().getItem(i).isEmpty()) {
                return i;
            }
        }
        for (int i = 0; i < 9; i++) {
            if (!isTool(player.getInventory().getItem(i))) {
                return i;
            }
        }
        return -1;
    }

    private static boolean isTool(ItemStack stack) {
        return stack.is(ItemTags.SWORDS) || stack.is(ItemTags.PICKAXES)
                || stack.is(ItemTags.AXES) || stack.is(ItemTags.SHOVELS)
                || stack.is(ItemTags.HOES);
    }
}
