package dev.sober.modules;

import dev.sober.render.Color;
import dev.sober.render.Render3D;
import io.eradicate.client.mixin.GameRenderStateAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/**
 * Drawing for the Netherite Finder: candidate section boxes (pulsing
 * scan plane while the Advanced Finder works), shells + tracers +
 * distance labels over revealed debris, probe dots/cubes/pulses and
 * unprobed "missing" markers, plus the reveal burst (rings, sparks,
 * chime). Adapted from the original glyph-canvas renderer onto the
 * queued Render3D.
 */
final class NetheriteVisuals {

    static final String DOTS = "Dots";
    static final String CUBES = "Cubes";
    static final String PULSES = "Pulses";

    private static final long PULSE_NANOS = 1_400_000_000L;
    private static final double WAVE_SECONDS = 0.9;
    private static final int MAX_WAVES = 12;
    private static final int DEBRIS_TRACERS = 3;
    private static final int LABEL_LIMIT = 8;
    private static final double PROBE_RADIUS = 12.0;
    private static final int DOT_LIMIT = 1800;
    private static final double MISSING_RADIUS = 32.0;
    private static final int MISSING_LIMIT = 1600;
    private static final float PROBE_FRESH_TICKS = 14.0f;
    private static final float[] SHELL_INFLATE = {0.06f, 0.16f, 0.30f};
    private static final float[] SHELL_ALPHA = {0.16f, 0.08f, 0.04f};

    record Options(int near, int far, double fade, double range, String probeStyle,
                   float missingFrom, int tracerCount, boolean showProbes) {
    }

    record Section(AABB box, double distance, float progress) {
    }

    record Label(Vec3 pos, String primary, String secondary) {
    }

    record Wave(double x, double y, double z, long born) {
    }

    private static final class Spark {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        float life;
        float age;
        float size;
        int argb;
    }

    private final RandomSource random = RandomSource.create();
    private final List<Wave> waves = new ArrayList<>();
    private final List<Label> labels = new ArrayList<>();
    private final List<Spark> sparks = new ArrayList<>();
    private long lastFrame;

    void clear() {
        waves.clear();
        labels.clear();
        sparks.clear();
        lastFrame = 0L;
    }

    boolean hasLabels() {
        return !labels.isEmpty();
    }

    void burst(BlockPos pos, int argb) {
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.5;
        double z = pos.getZ() + 0.5;
        if (waves.size() >= MAX_WAVES) {
            waves.removeFirst();
        }
        waves.add(new Wave(x, y, z, System.nanoTime()));
        int lifted = lift(argb, 0.55f);
        for (int i = 0; i < 2; i++) {
            spawnSpark(0, x + jitter(0.3f), y + 0.6, z + jitter(0.3f),
                    jitter(0.2f), 1.1f, jitter(0.2f), 1.8f, 0.22f, lifted);
        }
        for (int i = 0; i < 10; i++) {
            double angle = random.nextFloat() * (Math.PI * 2.0);
            float speed = 2.2f + random.nextFloat() * 1.6f;
            int mixed = mix(argb, 0xFFFFFFFF, random.nextFloat() * 0.5f);
            spawnSpark(0, x, y, z,
                    (float) Math.cos(angle) * speed,
                    1.2f + random.nextFloat() * 1.5f,
                    (float) Math.sin(angle) * speed,
                    0.8f, 0.09f, mixed);
        }
        SoundManager sounds = Minecraft.getInstance().getSoundManager();
        if (sounds != null) {
            sounds.play(net.minecraft.client.resources.sounds.SimpleSoundInstance.forUI(
                    SoundEvents.EXPERIENCE_ORB_PICKUP, 1.3f, 0.9f));
        }
    }

    private void spawnSpark(int type, double x, double y, double z,
                            float vx, float vy, float vz, float life, float size, int argb) {
        Spark spark = new Spark();
        spark.x = x;
        spark.y = y;
        spark.z = z;
        spark.vx = vx;
        spark.vy = vy;
        spark.vz = vz;
        spark.life = life;
        spark.size = size;
        spark.argb = argb;
        sparks.add(spark);
    }

    private float jitter(float amount) {
        return random.nextFloat() * 2.0f - 1.0f * amount;
    }

    void render(Render3D r3d, Vec3 eye, List<Section> sections, List<BlockPos> revealed,
                AdvancedFinder finder, Options options) {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 0.016f
                : Math.min(0.1f, (float) (now - lastFrame) / 1_000_000_000.0f);
        lastFrame = now;
        stepSparks(dt);

        int near = withAlpha(options.near(), 1.0f);
        int lifted = lift(near, 0.55f);
        float pulse = 0.5f + 0.5f * (float) Math.sin((now % PULSE_NANOS) / (double) PULSE_NANOS * Math.PI * 2.0);
        labels.clear();
        drawRevealed(r3d, eye, revealed, options, near, lifted, pulse);
        drawWaves(r3d, now, near, lifted);
        if (options.showProbes()) {
            drawProbes(r3d, eye, finder, options, near, lifted, pulse);
        }
        drawSections(r3d, sections, options, lifted, pulse);
        drawTracers(r3d, sections, options);
        drawSparks(r3d);
    }

    private void stepSparks(float dt) {
        Iterator<Spark> it = sparks.iterator();
        while (it.hasNext()) {
            Spark spark = it.next();
            spark.age += dt;
            if (spark.age >= spark.life) {
                it.remove();
                continue;
            }
            spark.x += spark.vx * dt;
            spark.y += spark.vy * dt;
            spark.z += spark.vz * dt;
        }
    }

    private void drawSparks(Render3D r3d) {
        for (Spark spark : sparks) {
            float fade = 1.0f - spark.age / spark.life;
            Color glow = color(withAlpha(spark.argb, fade));
            r3d.billboardGlow(spark.x, spark.y, spark.z, spark.size * 4.0f,
                    glow, glow.scaleAlpha(0.0), 10);
        }
    }

    /** HUD overlay: distance labels for revealed debris and traced sections. */
    @SuppressWarnings("unchecked")
    void overlay(GuiGraphicsExtractor graphics) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || labels.isEmpty()) {
            return;
        }
        CameraRenderState camera = ((GameRenderStateAccessor) mc.gameRenderer)
                .eradicate$getGameRenderState().levelRenderState.cameraRenderState;
        if (camera == null || !camera.initialized) {
            return;
        }
        Matrix4f projection = camera.projectionMatrix;
        Matrix4f viewRotation = camera.viewRotationMatrix;
        Vec3 camPos = camera.pos;
        int guiW = mc.getWindow().getGuiScaledWidth();
        int guiH = mc.getWindow().getGuiScaledHeight();
        for (Label label : labels) {
            Vector4f clip = new Vector4f(
                    (float) (label.pos().x - camPos.x),
                    (float) (label.pos().y - camPos.y),
                    (float) (label.pos().z - camPos.z), 1.0f)
                    .mul(viewRotation).mul(projection);
            if (clip.w <= 0.0f) {
                continue;
            }
            double ndcX = clip.x / clip.w;
            double ndcY = clip.y / clip.w;
            if (Math.abs(ndcX) > 1.0 || Math.abs(ndcY) > 1.0) {
                continue;
            }
            int sx = (int) ((ndcX + 1.0) * 0.5 * guiW);
            int sy = (int) ((1.0 - ndcY) * 0.5 * guiH);
            io.eradicate.client.gui.Draw.textCentered(graphics, mc.font, label.primary(), sx, sy,
                    0xFFFFFFFF);
            if (label.secondary() != null && !label.secondary().isEmpty()) {
                io.eradicate.client.gui.Draw.textCentered(graphics, mc.font, label.secondary(),
                        sx, sy + 10, 0xFFAAAAAA);
            }
        }
    }

    private static int tint(Options options, double distance) {
        float f = (float) clamp(distance / options.fade(), 0.0, 1.0);
        return withAlpha(mix(options.near(), options.far(), f), 1.0f);
    }

    private void drawSections(Render3D r3d, List<Section> sections, Options options,
                              int lifted, float pulse) {
        for (Section section : sections) {
            if (section.progress() >= 0.0f) {
                drawScanning(r3d, section, lifted, pulse);
            }
        }
        for (Section section : sections) {
            if (section.progress() < 0.0f) {
                drawCandidate(r3d, section, options);
            }
        }
    }

    private void drawCandidate(Render3D r3d, Section section, Options options) {
        double f = clamp(section.distance() / options.fade(), 0.0, 1.0);
        int argb = tint(options, section.distance());
        AABB box = section.box();
        r3d.boxLines(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                color(withAlpha(argb, (float) (0.95 - 0.3 * f))));
        r3d.boxSides(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                color(withAlpha(argb, (float) (0.07 - 0.03 * f))));
    }

    private void drawScanning(Render3D r3d, Section section, int lifted, float pulse) {
        AABB box = section.box();
        r3d.boxLines(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                color(withAlpha(lifted, 0.6f + 0.4f * pulse)));
        r3d.boxSides(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                color(withAlpha(lifted, 0.05f)));
        double planeY = box.minY + (box.maxY - box.minY) * (1.0 - section.progress());
        Color plane = color(withAlpha(lifted, 0.2f));
        r3d.quad(box.minX, planeY, box.minZ, box.maxX, planeY, box.minZ,
                box.maxX, planeY, box.maxZ, box.minX, planeY, box.maxZ, plane);
        Color edge = color(withAlpha(lifted, 0.95f));
        r3d.line(box.minX, planeY, box.minZ, box.maxX, planeY, box.minZ, edge);
        r3d.line(box.maxX, planeY, box.minZ, box.maxX, planeY, box.maxZ, edge);
        r3d.line(box.maxX, planeY, box.maxZ, box.minX, planeY, box.maxZ, edge);
        r3d.line(box.minX, planeY, box.maxZ, box.minX, planeY, box.minZ, edge);
    }

    private void drawTracers(Render3D r3d, List<Section> sections, Options options) {
        int drawn = 0;
        for (Section section : sections) {
            if (drawn >= options.tracerCount()) {
                break;
            }
            if (section.distance() < 1.0) {
                continue;
            }
            Vec3 center = section.box().getCenter();
            r3d.tracer(center.x, center.y, center.z,
                    color(withAlpha(tint(options, section.distance()), 0.85f)));
            String text = String.format(Locale.ROOT, "%.0fm", section.distance());
            labels.add(new Label(center, text, null));
            drawn++;
        }
    }

    private void drawProbes(Render3D r3d, Vec3 eye, AdvancedFinder finder, Options options,
                            int near, int lifted, float pulse) {
        int missingColor = mix(lifted, 0xFFFFFFFF, 0.5f);
        finder.forEachMissing(eye, MISSING_RADIUS, MISSING_LIMIT, options.missingFrom(),
                (x, y, z) -> {
                    Color glow = color(withAlpha(missingColor, 0.5f + 0.45f * pulse));
                    r3d.billboardGlow(x + 0.5, y + 0.5, z + 0.5,
                            (0.11 + 0.05 * pulse) * 4.0, glow, glow.scaleAlpha(0.0), 10);
                });

        int freshBase = mix(lifted, 0xFFFFFFFF, 0.6f);
        String style = options.probeStyle();
        finder.forEachProbe(eye, PROBE_RADIUS, DOT_LIMIT, options.missingFrom(),
                (x, y, z, age) -> {
                    float fresh = Math.min(1.0f, age / PROBE_FRESH_TICKS);
                    int probeColor = mix(near, freshBase, fresh);
                    double cx = x + 0.5;
                    double cy = y + 0.5;
                    double cz = z + 0.5;
                    if (CUBES.equals(style)) {
                        double half = 0.2 - 0.1 * fresh;
                        r3d.boxSides(cx - half, cy - half, cz - half, cx + half, cy + half, cz + half,
                                color(withAlpha(probeColor, 0.65f - 0.3f * fresh)));
                    } else {
                        Color glow = color(withAlpha(probeColor, 0.95f - 0.5f * fresh));
                        r3d.billboardGlow(cx, cy, cz, (0.13 - 0.06 * fresh) * 4.0,
                                glow, glow.scaleAlpha(0.0), 10);
                        if (PULSES.equals(style) && fresh < 1.0f) {
                            Color halo = color(withAlpha(near, 0.55f * (1.0f - fresh)));
                            r3d.billboardGlow(cx, cy, cz, (0.15 + 0.55 * fresh) * 4.0,
                                    halo, halo.scaleAlpha(0.0), 10);
                        }
                    }
                });
    }

    private void drawRevealed(Render3D r3d, Vec3 eye, List<BlockPos> revealed, Options options,
                              int near, int lifted, float pulse) {
        List<BlockPos> sorted = new ArrayList<>(revealed);
        sorted.sort(Comparator.comparingDouble(pos -> Vec3.atCenterOf(pos).distanceToSqr(eye)));
        for (int i = 0; i < sorted.size(); i++) {
            BlockPos pos = sorted.get(i);
            double distance = Math.sqrt(Vec3.atCenterOf(pos).distanceToSqr(eye));
            if (distance > options.range()) {
                break;
            }
            AABB box = new AABB(pos);
            if (i < 32) {
                for (int s = 0; s < SHELL_INFLATE.length; s++) {
                    AABB shell = box.inflate(SHELL_INFLATE[s]);
                    r3d.boxSides(shell.minX, shell.minY, shell.minZ, shell.maxX, shell.maxY, shell.maxZ,
                            color(withAlpha(near, SHELL_ALPHA[s] * 0.7f + 0.3f * pulse)));
                }
            }
            r3d.boxSides(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                    color(withAlpha(near, 0.3f)));
            r3d.boxLines(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ,
                    color(withAlpha(lifted, 0.95f)));
            if (i < DEBRIS_TRACERS) {
                Vec3 center = Vec3.atCenterOf(pos);
                r3d.tracer(center.x, center.y, center.z, color(withAlpha(near, 0.8f)));
            }
            if (i < LABEL_LIMIT) {
                Vec3 center = Vec3.atCenterOf(pos).add(0.0, 0.9, 0.0);
                labels.add(new Label(center, String.format(Locale.ROOT, "%.0fm", distance), null));
            }
        }
    }

    private void drawWaves(Render3D r3d, long now, int near, int lifted) {
        Iterator<Wave> it = waves.iterator();
        while (it.hasNext()) {
            Wave wave = it.next();
            float t = (float) (now - wave.born()) / 1_000_000_000.0f / (float) WAVE_SECONDS;
            if (t >= 1.0f) {
                it.remove();
                continue;
            }
            float ease = 1.0f - (float) Math.pow(1.0 - t, 3.0);
            double radius = 0.4 + 2.6 * ease;
            ring(r3d, wave, radius * 0.86, radius, color(withAlpha(lifted, (1.0f - t) * 0.9f)));
            ring(r3d, wave, radius, radius * 1.25, color(withAlpha(near, (1.0f - t) * 0.3f)));
        }
    }

    private void ring(Render3D r3d, Wave wave, double inner, double outer, Color color) {
        int segments = 32;
        double mid = (inner + outer) * 0.5;
        for (int i = 0; i < segments; i++) {
            double a1 = (double) i / segments * Math.PI * 2.0;
            double a2 = (double) (i + 1) / segments * Math.PI * 2.0;
            r3d.line(wave.x() + Math.cos(a1) * mid, wave.y(), wave.z() + Math.sin(a1) * mid,
                    wave.x() + Math.cos(a2) * mid, wave.y(), wave.z() + Math.sin(a2) * mid, color);
        }
    }

    // ---- color helpers (GlyphTint equivalents) ----

    static int withAlpha(int argb, float alpha) {
        int a = Math.max(0, Math.min(255, Math.round(alpha * 255.0f)));
        return (a << 24) | (argb & 0x00FFFFFF);
    }

    static int lift(int argb, float amount) {
        return mix(argb, 0xFFFFFFFF, amount);
    }

    static int mix(int first, int second, float fraction) {
        float f = Math.max(0.0f, Math.min(1.0f, fraction));
        int a = mixChannel(first >>> 24, second >>> 24, f);
        int r = mixChannel((first >> 16) & 0xFF, (second >> 16) & 0xFF, f);
        int g = mixChannel((first >> 8) & 0xFF, (second >> 8) & 0xFF, f);
        int b = mixChannel(first & 0xFF, second & 0xFF, f);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int mixChannel(int first, int second, float fraction) {
        return Math.round(first + (second - first) * fraction);
    }

    private static Color color(int argb) {
        return Color.fromPacked(argb);
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
