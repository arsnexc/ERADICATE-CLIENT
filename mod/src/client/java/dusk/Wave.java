package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/**
 * Send a ripple of light across the ground when you land. Draws expanding,
 * fading rings at the feet on landing and (optionally) on footsteps and
 * other players' movement. (The original drives a shader wave through the
 * ground; this renders the same expanding rings directly.)
 */
public final class Wave extends Module {

    private record Ring(double x, double y, double z, long startedAt, double power) {
    }

    private record Tracked(boolean onGround, double x, double z, double walked) {
    }

    private final ModeSetting palette;
    private final ColorSetting customColor;
    private final NumberSetting strength;
    private final NumberSetting size;
    private final NumberSetting glow;
    private final BooleanSetting steps;
    private final BooleanSetting blasts;
    private final BooleanSetting others;

    private final List<Ring> rings = new ArrayList<>();
    private final java.util.Map<UUID, Tracked> tracked = new java.util.HashMap<>();
    private boolean wasOnGround;
    private double lastFallDistance;
    private double walked;
    private Vec3 lastPos;

    public Wave() {
        super("Shockwave", "Send a ripple of light across the ground when you land.",
                Category.VISUALS);
        palette = addSetting(new ModeSetting("Palette", "Accent", "Accent", "Sober", "Dream", "Custom"));
        customColor = addSetting(new ColorSetting("Colour", 0xFF62ADFF));
        strength = addSetting(new NumberSetting("Strength (%)", 100.0f, 40.0f, 200.0f));
        size = addSetting(new NumberSetting("Size (%)", 100.0f, 50.0f, 200.0f));
        glow = addSetting(new NumberSetting("Glow (%)", 70.0f, 0.0f, 100.0f));
        steps = addSetting(new BooleanSetting("Footsteps", true));
        blasts = addSetting(new BooleanSetting("Explosions", true));
        others = addSetting(new BooleanSetting("Other players", false));
        customColor.visibleWhen(() -> palette.get().equals("Custom"));
    }

    private Color baseColor() {
        return switch (palette.get()) {
            case "Sober" -> new Color(170, 110, 255, 255);
            case "Dream" -> new Color(255, 140, 220, 255);
            case "Custom" -> Color.fromPacked(customColor.argb());
            default -> new Color(98, 173, 255, 255);
        };
    }

    @Override
    public void onDisable() {
        rings.clear();
        tracked.clear();
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.level == null) {
            return;
        }
        boolean onGround = mc.player.onGround();
        Vec3 pos = mc.player.position();
        if (!wasOnGround && onGround && lastFallDistance > 0.5f) {
            double power = Math.min(2.0, 0.6 + lastFallDistance * 0.12) * strength.get() / 100.0;
            rings.add(new Ring(pos.x, pos.y + 0.05, pos.z, System.currentTimeMillis(), power));
        }
        if (lastPos != null && onGround) {
            double dx = pos.x - lastPos.x;
            double dz = pos.z - lastPos.z;
            walked += Math.sqrt(dx * dx + dz * dz);
            if (steps.get() && walked > 2.2) {
                walked = 0;
                rings.add(new Ring(pos.x, pos.y + 0.05, pos.z,
                        System.currentTimeMillis(), 0.35 * strength.get() / 100.0));
            }
        }
        wasOnGround = onGround;
        lastFallDistance = mc.player.fallDistance;
        lastPos = pos;

        if (others.get()) {
            for (Player player : mc.level.players()) {
                if (player == mc.player) {
                    continue;
                }
                UUID id = player.getUUID();
                Tracked prev = tracked.get(id);
                Vec3 p = player.position();
                if (prev != null && !prev.onGround() && player.onGround()
                        && player.fallDistance > 0.5f) {
                    rings.add(new Ring(p.x, p.y + 0.05, p.z, System.currentTimeMillis(),
                            Math.min(2.0, 0.6 + player.fallDistance * 0.12) * strength.get() / 100.0));
                }
                double step = 0;
                if (prev != null && player.onGround()) {
                    double dx = p.x - prev.x();
                    double dz = p.z - prev.z();
                    step = prev.walked() + Math.sqrt(dx * dx + dz * dz);
                    if (steps.get() && step > 2.2) {
                        step = 0;
                        rings.add(new Ring(p.x, p.y + 0.05, p.z, System.currentTimeMillis(),
                                0.35 * strength.get() / 100.0));
                    }
                }
                tracked.put(id, new Tracked(player.onGround(), p.x, p.z, step));
            }
        }
        long now = System.currentTimeMillis();
        rings.removeIf(ring -> now - ring.startedAt() > 900);
        if (rings.size() > 64) {
            rings.subList(0, rings.size() - 64).clear();
        }
    }

    @Override
    public void onRender(Render3D render) {
        Color base = baseColor();
        double sizeFactor = size.get() / 100.0;
        double glowFactor = glow.get() / 100.0;
        long now = System.currentTimeMillis();
        Iterator<Ring> it = rings.iterator();
        while (it.hasNext()) {
            Ring ring = it.next();
            double age = (now - ring.startedAt()) / 900.0;
            if (age >= 1.0) {
                it.remove();
                continue;
            }
            double radius = (0.5 + age * 7.0) * sizeFactor * ring.power();
            int alpha = (int) (255 * (1.0 - age) * glowFactor);
            if (alpha <= 0) {
                continue;
            }
            Color color = base.withAlpha(Math.max(0, Math.min(255, alpha)));
            int segments = 40;
            double y = ring.y();
            for (int i = 0; i < segments; i++) {
                double a1 = (double) i / segments * Math.PI * 2;
                double a2 = (double) (i + 1) / segments * Math.PI * 2;
                render.line(
                        ring.x() + Math.cos(a1) * radius, y, ring.z() + Math.sin(a1) * radius,
                        ring.x() + Math.cos(a2) * radius, y, ring.z() + Math.sin(a2) * radius,
                        color);
            }
        }
    }
}
