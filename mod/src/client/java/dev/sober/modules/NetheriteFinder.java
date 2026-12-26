package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.util.netherite.NetheriteChunkTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Boxes Nether chunk sections hiding ancient debris. Candidates arrive
 * from the packet tracker (palette lists debris, no cell uses it);
 * the Advanced Finder then probes blocks with destroy-start packets to
 * make the server reveal the truth. Renders section boxes/scan planes,
 * tracers and distance labels, and bursts when debris is exposed.
 */
public final class NetheriteFinder extends Module {

    private static final int MAX_RENDERED_SECTIONS = 128;
    private static final long NOTIFY_COOLDOWN_MS = 2000L;

    private final ColorSetting color;
    private final ColorSetting farColor;
    private final NumberSetting fade;
    private final NumberSetting range;
    private final BooleanSetting tracers;
    private final NumberSetting tracerCount;
    private final BooleanSetting advanced;
    private final BooleanSetting showProbes;
    private final ModeSetting probeStyle;
    private final NumberSetting missingFrom;

    private final AdvancedFinder advancedFinder;
    private final NetheriteVisuals visuals;

    private int pendingCount;
    private BlockPos nearestPending;
    private double nearestPendingDistanceSq = Double.MAX_VALUE;
    private long lastNotifyAt;

    private static NetheriteFinder instance;

    public NetheriteFinder() {
        super("netherite-finder", "Netherite Finder",
                "Boxes Nether chunk sections hiding ancient debris.", Category.DONUT);
        color = addSetting(new ColorSetting("Near Color", -34304));
        farColor = addSetting(new ColorSetting("Far Color", -11688961));
        fade = addSetting(new NumberSetting("Fade Distance", 192.0f, 32.0f, 512.0f).step(8.0f));
        range = addSetting(new NumberSetting("Range", 512.0f, 64.0f, 1024.0f).step(1.0f));
        tracers = addSetting(new BooleanSetting("Chunk Tracers", true));
        tracerCount = addSetting(new NumberSetting("Tracer Count", 3.0f, 1.0f, 8.0f).step(1.0f));
        advanced = addSetting(new BooleanSetting("Advanced Finder", false));
        showProbes = addSetting(new BooleanSetting("Show Probes", true));
        probeStyle = addSetting(new ModeSetting("Probe Style", "Dots", "Dots", "Cubes", "Pulses"));
        missingFrom = addSetting(new NumberSetting("Mark Missing From %", 60.0f, 30.0f, 100.0f).step(5.0f));
        advancedFinder = new AdvancedFinder(this);
        visuals = new NetheriteVisuals();
        tracerCount.visibleWhen(() -> tracers.get());
        showProbes.visibleWhen(() -> advanced.get());
        probeStyle.visibleWhen(() -> advanced.get());
        missingFrom.visibleWhen(() -> advanced.get());
        instance = this;
    }

    /** Chat lines from helpers (AdvancedFinder has no module chat of its own). */
    void notifyChat(String message) {
        info("%s", message);
    }

    @Override
    @Override
    public void onEnable() {
        clearPending();
        lastNotifyAt = 0L;
        NetheriteChunkTracker.setListener(this::onCandidate);
        NetheriteChunkTracker.setRevealListener(this::onRevealed);
    }

    @Override
    @Override
    public void onDisable() {
        NetheriteChunkTracker.setListener(null);
        NetheriteChunkTracker.setRevealListener(null);
        advancedFinder.reset(Minecraft.getInstance());
        visuals.clear();
    }

    private void onRevealed(BlockPos pos) {
        if (advancedFinder.onRevealed(pos)) {
            visuals.burst(pos, color.argb());
        }
    }

    private void onCandidate(NetheriteChunkTracker.Candidate candidate) {
        BlockPos center = new BlockPos(
                (candidate.chunkX() << 4) + 8,
                (candidate.sectionY() << 4) + 8,
                (candidate.chunkZ() << 4) + 8);
        pendingCount++;
        Minecraft mc = Minecraft.getInstance();
        double distanceSq = 0.0;
        if (mc.player != null) {
            distanceSq = mc.player.position().distanceToSqr(Vec3.atCenterOf(center));
        }
        if (nearestPending == null || distanceSq < nearestPendingDistanceSq) {
            nearestPending = center;
            nearestPendingDistanceSq = distanceSq;
        }
    }

    @Override
    public void onTick() {
        flushNotifications();
        Minecraft mc = Minecraft.getInstance();
        advancedFinder.maintain(mc);
        if (advanced.get()) {
            if (!advancedFinder.armed()) {
                advancedFinder.arm();
            }
            advancedFinder.tick(mc);
        } else if (advancedFinder.armed()) {
            advancedFinder.disarm(mc);
        }
    }

    private void flushNotifications() {
        if (pendingCount == 0) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastNotifyAt < NOTIFY_COOLDOWN_MS) {
            return;
        }
        String noun = pendingCount == 1 ? " debris section found" : " debris sections found";
        String where = nearestPending == null ? ""
                : ", nearest at " + nearestPending.getX() + " " + nearestPending.getY()
                        + " " + nearestPending.getZ();
        info("%s%s%s", pendingCount, noun, where);
        clearPending();
        lastNotifyAt = now;
    }

    private void clearPending() {
        pendingCount = 0;
        nearestPending = null;
        nearestPendingDistanceSq = Double.MAX_VALUE;
    }

    @Override
    public void onRender(Render3D r3d) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || !NetheriteChunkTracker.isNether(mc.level)) {
            visuals.clear();
            return;
        }
        Vec3 eye = mc.player.position();
        double rangeDistance = range.get();
        List<NetheriteVisuals.Section> sections = new ArrayList<>();
        for (NetheriteChunkTracker.Candidate candidate : NetheriteChunkTracker.snapshot()) {
            if (advancedFinder.isDone(candidate)) {
                continue;
            }
            double minX = (double) candidate.chunkX() * 16.0;
            double minY = (double) candidate.sectionY() * 16.0;
            double minZ = (double) candidate.chunkZ() * 16.0;
            AABB box = new AABB(minX, minY, minZ, minX + 16.0, minY + 16.0, minZ + 16.0);
            double distance = Math.sqrt(distanceSq(box, eye));
            if (distance > rangeDistance) {
                continue;
            }
            sections.add(new NetheriteVisuals.Section(box, distance, advancedFinder.progress(candidate)));
        }
        sections.sort(Comparator.comparingDouble(NetheriteVisuals.Section::distance));
        if (sections.size() > MAX_RENDERED_SECTIONS) {
            sections = sections.subList(0, MAX_RENDERED_SECTIONS);
        }
        NetheriteVisuals.Options options = new NetheriteVisuals.Options(
                color.argb(), farColor.argb(), fade.get(), rangeDistance, probeStyle.get(),
                missingFrom.get() / 100.0f, tracers.get() ? tracerCount.getInt() : 0,
                showProbes.get());
        visuals.render(r3d, eye, sections, List.copyOf(advancedFinder.revealed()),
                advancedFinder, options);
    }

    /** Static HUD hook used by EradiHud (labels follow the 3D pass). */
    public static void renderLabels(GuiGraphicsExtractor graphics) {
        if (instance != null && instance.isEnabled() && instance.visuals.hasLabels()) {
            instance.visuals.overlay(graphics);
        }
    }

    private static double distanceSq(AABB box, Vec3 point) {
        double dx = Math.max(0.0, Math.max(box.minX - point.x, point.x - box.maxX));
        double dy = Math.max(0.0, Math.max(box.minY - point.y, point.y - box.maxY));
        double dz = Math.max(0.0, Math.max(box.minZ - point.z, point.z - box.maxZ));
        return dx * dx + dy * dy + dz * dz;
    }
}
