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

/**
 * Wear animated wings and festive hats on your player. Wings are drawn as
 * flapping feather fans behind the shoulders and the hat as a cone over the
 * head, both following the wearer's yaw. (The original attaches them to the
 * player model; this renders the same shapes in world space.)
 */
public final class Wardrobe extends Module {

    private final BooleanSetting wings;
    private final ModeSetting design;
    private final ColorSetting wingColour;
    private final NumberSetting size;
    private final NumberSetting brightness;
    private final ModeSetting rest;
    private final BooleanSetting jumpBeat;
    private final BooleanSetting replaceElytra;
    private final BooleanSetting hat;
    private final ModeSetting cap;
    private final ColorSetting hatColour;
    private final BooleanSetting swing;

    public Wardrobe() {
        super("Cosmetics", "Wear animated wings and festive hats on your player.",
                Category.VISUALS);
        wings = addSetting(new BooleanSetting("Wings", true));
        design = addSetting(new ModeSetting("Wing design", "Seraph",
                "Seraph", "Raven", "Phoenix", "Dragon", "Butterfly"));
        wingColour = addSetting(new ColorSetting("Wing colour", -4222985));
        size = addSetting(new NumberSetting("Size (%)", 100.0f, 50.0f, 160.0f));
        brightness = addSetting(new NumberSetting("Glow (%)", 70.0f, 0.0f, 100.0f));
        rest = addSetting(new ModeSetting("At rest", "Folded", "Folded", "Unfolded"));
        jumpBeat = addSetting(new BooleanSetting("Beat on jump", true));
        replaceElytra = addSetting(new BooleanSetting("Replace elytra", true));
        hat = addSetting(new BooleanSetting("Christmas Hat", true));
        cap = addSetting(new ModeSetting("Hat design", "Santa",
                "Santa", "Elf", "Frost", "Reindeer", "Beanie"));
        hatColour = addSetting(new ColorSetting("Hat colour", -4222985));
        swing = addSetting(new BooleanSetting("Floppy", true));
        design.visibleWhen(wings::get);
        wingColour.visibleWhen(wings::get);
        size.visibleWhen(wings::get);
        brightness.visibleWhen(wings::get);
        rest.visibleWhen(wings::get);
        jumpBeat.visibleWhen(wings::get);
        replaceElytra.visibleWhen(wings::get);
        cap.visibleWhen(hat::get);
        hatColour.visibleWhen(() -> hat.get()
                && (cap.get().equals("Frost") || cap.get().equals("Beanie")));
        swing.visibleWhen(hat::get);
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onRender(Render3D render) {
        if (mc.level == null || mc.player == null) {
            return;
        }
        boolean firstPerson = mc.options.getCameraType().isFirstPerson();
        long now = System.currentTimeMillis();
        for (Player player : mc.level.players()) {
            if (player == mc.player && firstPerson) {
                continue;
            }
            if (player.distanceToSqr(mc.player) > 48 * 48) {
                continue;
            }
            if (wings.get()) {
                drawWings(render, player, now);
            }
            if (hat.get()) {
                drawHat(render, player, now);
            }
        }
    }

    private void drawWings(Render3D render, Player player, long now) {
        double yaw = Math.toRadians(player.getYRot());
        double fx = -Math.sin(yaw);
        double fz = Math.cos(yaw);
        double rx = -fx * 0 - fz; // right = (-fz, 0, fx)?? computed below properly
        rx = -fz;
        double rz = fx;
        double px = player.getX();
        double py = player.getY();
        double pz = player.getZ();
        double scale = size.get() / 100.0;
        boolean airborne = !player.onGround();
        double beat = jumpBeat.get() && airborne && player.getDeltaMovement().y > 0 ? 2.2 : 1.0;
        double flap = Math.sin(now / 520.0 * beat) * 0.55;
        double droop = rest.get().equals("Folded") ? -0.55 : 0.15;
        if (!airborne && player.getDeltaMovement().lengthSqr() < 0.0004) {
            flap = droop;
        }
        int alpha = 140 + (int) (115 * brightness.get() / 100.0);
        Color color = Color.fromPacked(wingColour.argb()).withAlpha(Math.min(255, alpha));
        int feathers = switch (design.get()) {
            case "Raven", "Dragon" -> 7;
            case "Phoenix" -> 9;
            case "Butterfly" -> 4;
            default -> 6;
        };
        for (int side = -1; side <= 1; side += 2) {
            double sx = px - fx * 0.30 + rx * side * 0.22;
            double sy = py + 1.38;
            double sz = pz - fz * 0.30 + rz * side * 0.22;
            double reach = 1.25 * scale;
            double liftEnd = Math.sin(flap) * 0.85 * scale;
            double tipX = sx + rx * side * reach - fx * 0.55;
            double tipY = sy + liftEnd - (rest.get().equals("Folded") && !airborne ? 0.35 : 0.0);
            double tipZ = sz + rz * side * reach - fz * 0.55;
            double midX = sx + rx * side * reach * 0.5 - fx * 0.30;
            double midY = sy + Math.sin(flap) * 0.5 * scale;
            double midZ = sz + rz * side * reach * 0.5 - fz * 0.30;
            render.line(sx, sy, sz, midX, midY, midZ, color);
            render.line(midX, midY, midZ, tipX, tipY, tipZ, color);
            for (int i = 1; i <= feathers; i++) {
                double f = (double) i / (feathers + 1);
                double fx1 = midX + (tipX - midX) * f;
                double fy1 = midY + (tipY - midY) * f;
                double fz1 = midZ + (tipZ - midZ) * f;
                double len = (0.35 + 0.45 * Math.sin(f * Math.PI)) * scale;
                render.line(fx1, fy1, fz1, fx1 - fx * len, fy1 - len * 0.55, fz1 - fz * len, color);
            }
            render.line(tipX, tipY, tipZ, tipX - fx * 0.7 * scale, tipY - 0.35 * scale,
                    tipZ - fz * 0.7 * scale, color);
            render.line(sx - fx * 0.5, sy - 0.3 * scale, sz - fz * 0.5, tipX - fx * 0.7 * scale,
                    tipY - 0.35 * scale, tipZ - fz * 0.7 * scale, color);
        }
    }

    private void drawHat(Render3D render, Player player, long now) {
        double yaw = Math.toRadians(player.getYRot());
        double fx = -Math.sin(yaw);
        double fz = Math.cos(yaw);
        double rx = -fz;
        double rz = fx;
        double px = player.getX();
        double py = player.getY() + 1.68;
        double pz = player.getZ();
        Color base;
        boolean tinted = cap.get().equals("Frost") || cap.get().equals("Beanie");
        if (tinted) {
            base = Color.fromPacked(hatColour.argb());
        } else {
            base = switch (cap.get()) {
                case "Elf" -> new Color(46, 160, 67, 255);
                case "Reindeer" -> new Color(139, 94, 60, 255);
                default -> new Color(212, 36, 38, 255);
            };
        }
        Color trim = new Color(245, 245, 245, 255);
        double sway = swing.get() ? Math.sin(now / 420.0) * 0.10 : 0.0;
        double swayZ = swing.get() ? Math.cos(now / 520.0) * 0.06 : 0.0;
        double apexX = px - fx * 0.12 + rx * sway;
        double apexY = py + 0.42;
        double apexZ = pz - fz * 0.12 + rz * sway;
        int ribs = 8;
        double prevX = 0;
        double prevZ = 0;
        double prevY = 0;
        for (int i = 0; i <= ribs; i++) {
            double a = (double) i / ribs * Math.PI * 2;
            double bx = px + Math.cos(a) * 0.34;
            double bz = pz + Math.sin(a) * 0.34;
            double by = py + 0.02;
            render.line(bx, by, bz, apexX, apexY, apexZ, base);
            render.line(bx, by, bz, bx, by - 0.06, bz, trim);
            if (i > 0) {
                render.line(prevX, prevY, prevZ, bx, by, bz, trim);
            }
            prevX = bx;
            prevZ = bz;
            prevY = by;
        }
        // pompom: small cross at the drooping tip
        double tipX = apexX - fx * 0.22 + rx * swayZ;
        double tipY = apexY - 0.10;
        double tipZ = apexZ - fz * 0.22 + rz * swayZ;
        render.line(apexX, apexY, apexZ, tipX, tipY, tipZ, base);
        render.line(tipX - 0.09, tipY, tipZ, tipX + 0.09, tipY, tipZ, trim);
        render.line(tipX, tipY - 0.09, tipZ, tipX, tipY + 0.09, tipZ, trim);
        render.line(tipX, tipY, tipZ - 0.09, tipX, tipY, tipZ + 0.09, trim);
        if (cap.get().equals("Reindeer")) {
            for (int side = -1; side <= 1; side += 2) {
                double ax = px + rx * side * 0.16;
                double az = pz + rz * side * 0.16;
                render.line(ax, py + 0.18, az, ax + rx * side * 0.14, py + 0.42, az + rz * side * 0.14,
                        new Color(180, 150, 110, 255));
            }
        }
    }
}
