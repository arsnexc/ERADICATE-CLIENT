package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;

/**
 * Shoots a beacon-like beam into the sky above every mob spawner nearby.
 * Spawners are found by scanning loaded chunks (once on enable, on chunk
 * load, and on a slow background rescan), pruned when they unload or are
 * mined, and announced in chat (batched, closest first) when Notify is on.
 * Beams fade in over ~0.9s, breathe when Pulse is on, and can cycle hue
 * with Rainbow.
 */
public final class SpawnerBeam extends Module {

    private final ColorSetting color;
    private final BooleanSetting rainbow;
    private final NumberSetting height;
    private final NumberSetting width;
    private final BooleanSetting pulse;
    private final BooleanSetting outline;
    private final BooleanSetting throughWalls;
    private final BooleanSetting tracers;
    private final BooleanSetting notify;

    private final Map<BlockPos, Long> spawners = new HashMap<>();
    private final Queue<ChunkPos> queue = new ArrayDeque<>();
    private int perTick = 16;
    private int ticks;
    private int pendingAlerts;
    private BlockPos pendingPos;

    public SpawnerBeam() {
        super("Spawner Beam", "Shoots a beacon like beam into the sky above every mob spawner.", Category.BASE_FINDING);
        group("Beam");
        color = addSetting(new ColorSetting("Beam Color", 0xFFAA6EFF));
        rainbow = addSetting(new BooleanSetting("Rainbow", false));
        height = addSetting(new NumberSetting("Beam Height", 120.0f, 10.0f, 320.0f));
        width = addSetting(new NumberSetting("Beam Width", 4.0f, 1.0f, 10.0f));
        pulse = addSetting(new BooleanSetting("Pulse", true));
        outline = addSetting(new BooleanSetting("Outline", true));
        throughWalls = addSetting(new BooleanSetting("Through Walls", true));
        tracers = addSetting(new BooleanSetting("Tracers", false));
        group("Alerts");
        notify = addSetting(new BooleanSetting("Notify", true));
    }

    private int scanRange() {
        return mc.options.renderDistance().get() + 2;
    }

    private LevelChunk chunkAt(int cx, int cz) {
        if (!mc.level.getChunkSource().hasChunk(cx, cz)) {
            return null;
        }
        return mc.level.getChunkSource().getChunk(cx, cz, ChunkStatus.FULL, false);
    }

    @Override
    public void onEnable() {
        spawners.clear();
        ticks = 0;
        if (mc.level == null || mc.player == null) {
            return;
        }
        int range = scanRange();
        int pcx = mc.player.chunkPosition().x();
        int pcz = mc.player.chunkPosition().z();
        for (int cx = pcx - range; cx <= pcx + range; cx++) {
            for (int cz = pcz - range; cz <= pcz + range; cz++) {
                LevelChunk chunk = chunkAt(cx, cz);
                if (chunk != null) {
                    scan(chunk, false);
                }
            }
        }
    }

    @Override
    public void onDisable() {
        spawners.clear();
    }

    @Override
    public void onGameLeft() {
        spawners.clear();
        pendingAlerts = 0;
        pendingPos = null;
    }

    @Override
    public void onChunkLoad(LevelChunk chunk) {
        scan(chunk, true);
    }

    @Override
    public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
        if (newState.is(Blocks.SPAWNER)) {
            found(pos, true);
        } else if (oldState.is(Blocks.SPAWNER)) {
            spawners.remove(pos);
        }
    }

    @Override
    public void onTick() {
        if (ticks % 60 == 0) {
            flushAlerts();
        }
        ticks++;
        if (mc.player == null || mc.level == null) {
            return;
        }
        if (queue.isEmpty() && ticks % 100 == 0) {
            int range = scanRange();
            int pcx = mc.player.chunkPosition().x();
            int pcz = mc.player.chunkPosition().z();
            for (int cx = pcx - range; cx <= pcx + range; cx++) {
                for (int cz = pcz - range; cz <= pcz + range; cz++) {
                    if (mc.level.getChunkSource().hasChunk(cx, cz)) {
                        queue.add(new ChunkPos(cx, cz));
                    }
                }
            }
            perTick = Math.max(16, (queue.size() + 37) / 38);
        }
        for (int i = 0; i < perTick && !queue.isEmpty(); i++) {
            ChunkPos pos = queue.poll();
            if (pos == null) {
                break;
            }
            LevelChunk chunk = chunkAt(pos.x(), pos.z());
            if (chunk != null) {
                scan(chunk, true);
            }
        }
        if (ticks % 40 == 0) {
            int range = scanRange();
            int pcx = mc.player.chunkPosition().x();
            int pcz = mc.player.chunkPosition().z();
            Iterator<BlockPos> it = spawners.keySet().iterator();
            while (it.hasNext()) {
                BlockPos pos = it.next();
                int cx = pos.getX() >> 4;
                int cz = pos.getZ() >> 4;
                if (Math.abs(cx - pcx) > range || Math.abs(cz - pcz) > range) {
                    it.remove();
                } else if (mc.level.getChunkSource().hasChunk(cx, cz)
                        && !mc.level.getBlockState(pos).is(Blocks.SPAWNER)) {
                    it.remove();
                }
            }
        }
    }

    private void scan(LevelChunk chunk, boolean alert) {
        if (chunk == null) {
            return;
        }
        for (var blockEntity : chunk.getBlockEntities().values()) {
            if (blockEntity instanceof SpawnerBlockEntity) {
                found(blockEntity.getBlockPos(), alert);
            }
        }
    }

    private void found(BlockPos pos, boolean alert) {
        if (spawners.putIfAbsent(pos, System.currentTimeMillis()) != null) {
            return;
        }
        if (!alert || !notify.get()) {
            return;
        }
        pendingAlerts++;
        if (pendingPos == null
                || (mc.player != null
                        && mc.player.distanceToSqr(Vec3.atCenterOf(pos))
                                < mc.player.distanceToSqr(Vec3.atCenterOf(pendingPos)))) {
            pendingPos = pos;
        }
    }

    private void flushAlerts() {
        if (pendingAlerts == 0 || pendingPos == null) {
            return;
        }
        if (pendingAlerts == 1) {
            info("Spawner found at %d, %d, %d",
                    pendingPos.getX(), pendingPos.getY(), pendingPos.getZ());
        } else {
            info("%d spawners found, closest at %d, %d, %d",
                    pendingAlerts, pendingPos.getX(), pendingPos.getY(), pendingPos.getZ());
        }
        pendingAlerts = 0;
        pendingPos = null;
    }

    @Override
    public void onRender(Render3D render3D) {
        if (spawners.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        render3D.setDepthTest(!throughWalls.get());
        for (Map.Entry<BlockPos, Long> entry : spawners.entrySet()) {
            BlockPos pos = entry.getKey();
            double fade = Math.min(1.0, (now - entry.getValue()) / 900.0);
            fade = 1.0 - Math.pow(1.0 - fade, 3.0);
            double phase = pos.getX() * 0.37 + (pos.getZ() * 0.61 % (Math.PI * 2.0));
            double pulseAmt = pulse.get() ? 0.5 + 0.5 * Math.sin(now / 600.0 + phase) : 0.5;
            Color base;
            if (rainbow.get()) {
                float hue = (float) ((now / 5000.0 + phase) % 1.0);
                base = Color.fromPacked(java.awt.Color.HSBtoRGB(hue, 0.85f, 1.0f)).withAlpha(255);
            } else {
                base = Color.fromPacked(color.argb()).withAlpha(255);
            }
            double bx = pos.getX() + 0.5;
            double bz = pos.getZ() + 0.5;
            double yBottom = pos.getY() + 1;
            double yTop = yBottom + height.get() * fade;
            double radius = width.get() / 20.0 * 0.9 + 0.1 * pulseAmt;
            render3D.beam(bx, bz, yBottom, yTop, radius, base.scaleAlpha(fade), 0.75 + 0.25 * pulseAmt);
            if (outline.get()) {
                render3D.boxSides(pos.getX(), pos.getY(), pos.getZ(),
                        pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1,
                        base.scaleAlpha(0.14 * fade));
                render3D.setLineWidth(2.0f + (float) pulseAmt);
                render3D.boxLines(pos.getX(), pos.getY(), pos.getZ(),
                        pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1,
                        base.scaleAlpha(fade));
            }
            if (tracers.get()) {
                render3D.tracer(bx, pos.getY() + 0.5, bz, base.scaleAlpha(0.8 * fade));
            }
        }
        render3D.setLineWidth(2.0f);
        render3D.setDepthTest(true);
    }
}
