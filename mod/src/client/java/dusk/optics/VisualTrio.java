package dusk.optics;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.HashSet;
import java.util.Set;

/**
 * Four small visual tweaks from the original optics module:
 * <ul>
 *   <li><b>Tiny Totem</b> — shrinks the totem pop particles to a chosen
 *       percentage of their normal size.</li>
 *   <li><b>Custom Fire</b> — replaces the world fire block model (regular
 *       and soul fire) with tinted crossed flame quads shaped by width,
 *       height and floor-offset sliders, optionally hiding fire smoke.</li>
 *   <li><b>Aspect</b> — sets the base field of view while keeping the
 *       game's movement/zoom FOV effects (applied proportionally).</li>
 *   <li><b>Particles</b> — hides crystal/anchor blasts, explosion debris,
 *       anchor sparks and flame particles.</li>
 * </ul>
 */
public final class VisualTrio {

    private static Tiny tiny;
    private static Fire fire;
    private static Aspect aspect;
    private static Particles particles;

    private VisualTrio() {
    }

    // ------------------------------------------------------------------ hooks

    /** Scale factor for totem pop particles (1 = vanilla). */
    public static float tinyScale() {
        return tiny != null && tiny.isActive() ? tiny.pop.get() / 100.0f : 1.0f;
    }

    /** Base FOV override, or -1 when Aspect is inactive. */
    public static int aspectBaseFov() {
        return aspect != null && aspect.isActive() ? (int) aspect.fov.get() : -1;
    }

    /** Whether the Custom Fire shape currently replaces the vanilla fire model. */
    public static boolean suppressFireBlock(Block block) {
        return fire != null && fire.shaping() && (block == Blocks.FIRE || block == Blocks.SOUL_FIRE);
    }

    /** Whether this particle type should be hidden by Particles / No Smoke. */
    public static boolean hideParticle(ParticleType<?> type) {
        if (particles != null && particles.isActive()) {
            if (type == ParticleTypes.EXPLOSION || type == ParticleTypes.EXPLOSION_EMITTER
                    || type == ParticleTypes.FLAME || type == ParticleTypes.SMALL_FLAME
                    || type == ParticleTypes.SOUL_FIRE_FLAME || type == ParticleTypes.ELECTRIC_SPARK
                    || type == ParticleTypes.END_ROD) {
                return true;
            }
        }
        if (fire != null && fire.isActive() && fire.noSmoke.get()) {
            return type == ParticleTypes.SMOKE || type == ParticleTypes.LARGE_SMOKE
                    || type == ParticleTypes.WHITE_SMOKE;
        }
        return false;
    }

    // ------------------------------------------------------------------ Tiny

    public static final class Tiny extends Module {
        private final NumberSetting pop;

        public Tiny() {
            super("Tiny Totem", "Shrink only the totem pop animation.", Category.VISUALS);
            pop = addSetting(new NumberSetting("Pop size (%)", 28.0f, 5.0f, 100.0f));
            tiny = this;
        }
    }

    // ------------------------------------------------------------------ Fire

    public static final class Fire extends Module {
        private final ColorSetting tint;
        private final NumberSetting lift;
        private final NumberSetting height;
        private final NumberSetting width;
        private final BooleanSetting noSmoke;

        private final Set<BlockPos> fires = new HashSet<>();
        private BlockPos scanCenter;
        private int scanIndex;
        private String shapeSignature = "";
        private String appliedSignature = "";
        private long signatureChangedAt;

        public Fire() {
            super("Custom Fire", "Shape regular and soul fire in the world. Changes apply after dragging.",
                    Category.VISUALS);
            tint = addSetting(new ColorSetting("Flame color", 0xFFFF8B30));
            lift = addSetting(new NumberSetting("Floor offset (%)", 0.0f, -50.0f, 100.0f));
            height = addSetting(new NumberSetting("Flame height (%)", 58.0f, 10.0f, 175.0f));
            width = addSetting(new NumberSetting("Flame width (%)", 90.0f, 20.0f, 150.0f));
            noSmoke = addSetting(new BooleanSetting("No Smoke", false));
            fire = this;
        }

        /** True when this module actively replaces the vanilla fire model. */
        boolean shaping() {
            return isActive() && tint.color().a() > 0;
        }

        @Override
        public void onEnable() {
            refreshChunks();
        }

        @Override
        public void onDisable() {
            fires.clear();
            refreshChunks();
        }

        private void refreshChunks() {
            if (mc.levelRenderer == null) {
                return;
            }
            // LevelRenderer's full-remesh entry point varies across 26.x
            // snapshots; invoke it reflectively so a rename degrades to
            // "applies on chunk reload" instead of breaking the build.
            for (String name : new String[] {"allChanged", "needsUpdate"}) {
                try {
                    mc.levelRenderer.getClass().getMethod(name).invoke(mc.levelRenderer);
                    return;
                } catch (ReflectiveOperationException ignored) {
                    // try the next name
                }
            }
        }

        private String signature() {
            return isActive() + ":" + tint.argb() + ":" + lift.get() + ":" + height.get() + ":" + width.get();
        }

        @Override
        public void onTick() {
            if (mc.player == null || mc.level == null) {
                fires.clear();
                scanCenter = null;
                return;
            }
            // Debounced chunk remesh after slider drags (350ms, like the original).
            String sig = signature();
            long now = System.currentTimeMillis();
            if (!sig.equals(shapeSignature)) {
                shapeSignature = sig;
                signatureChangedAt = now;
            } else if (!sig.equals(appliedSignature) && now - signatureChangedAt > 350) {
                appliedSignature = sig;
                refreshChunks();
            }

            BlockPos playerPos = mc.player.blockPosition();
            if (scanCenter == null || scanCenter.distSqr(playerPos) > 64) {
                scanCenter = playerPos.immutable();
                scanIndex = 0;
                fires.clear();
            }
            int radius = 20;
            int dim = radius * 2 + 1;
            int total = dim * dim * dim;
            int budget = 2048;
            while (budget-- > 0 && scanIndex < total) {
                int idx = scanIndex++;
                int dx = idx % dim - radius;
                int dz = (idx / dim) % dim - radius;
                int dy = idx / (dim * dim) - radius;
                BlockPos pos = scanCenter.offset(dx, dy, dz);
                Block block = mc.level.getBlockState(pos).getBlock();
                if (block == Blocks.FIRE || block == Blocks.SOUL_FIRE) {
                    fires.add(pos.immutable());
                } else {
                    fires.remove(pos);
                }
            }
            if (scanIndex >= total) {
                scanIndex = total; // sweep complete; outward move restarts it
            }
        }

        @Override
        public void onRender(Render3D render) {
            if (!shaping() || fires.isEmpty()) {
                return;
            }
            Color tintColor = tint.color();
            double w = width.get() / 100.0;
            double h = height.get() / 100.0;
            double liftY = lift.get() / 100.0;
            long now = System.currentTimeMillis();
            Color inner = tintColor.lerp(new Color(255, 255, 255, tintColor.a()), 0.35);
            for (BlockPos pos : fires) {
                double flicker = 0.92 + 0.08 * Math.sin(now * 0.01 + pos.hashCode() * 0.37);
                double hh = h * flicker;
                double cx = pos.getX() + 0.5;
                double cz = pos.getZ() + 0.5;
                double baseY = pos.getY() + liftY;
                drawFlame(render, cx, cz, baseY, w, hh, tintColor);
                drawFlame(render, cx, cz, baseY, w * 0.55, hh * 0.62, inner);
            }
        }

        private void drawFlame(Render3D render, double cx, double cz, double baseY,
                               double w, double h, Color color) {
            double hw = w / 2.0;
            double tw = w * 0.16 / 2.0;
            // Quad along X
            render.quad(cx - hw, baseY, cz, cx + hw, baseY, cz,
                    cx + tw, baseY + h, cz, cx - tw, baseY + h, cz, color);
            // Quad along Z
            render.quad(cx, baseY, cz - hw, cx, baseY, cz + hw,
                    cx, baseY + h, cz + tw, cx, baseY + h, cz - tw, color);
        }
    }

    // ------------------------------------------------------------------ Aspect

    public static final class Aspect extends Module {
        private final NumberSetting fov;

        public Aspect() {
            super("Aspect", "Set the base field of view while keeping movement and zoom effects.",
                    Category.VISUALS);
            fov = addSetting(new NumberSetting("FOV", 90.0f, 30.0f, 140.0f));
            aspect = this;
        }
    }

    // ------------------------------------------------------------------ Particles

    public static final class Particles extends Module {
        public Particles() {
            super("Particles", "Hide crystal and anchor blasts, explosion debris, anchor sparks and flame particles.",
                    Category.VISUALS);
            particles = this;
        }
    }
}
