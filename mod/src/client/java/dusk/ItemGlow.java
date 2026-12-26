package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.render.ShapeMode;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Light up held items, hands, dropped items and creatures. The original
 * runs a screen-space outline shader over the rendered models; this port
 * draws the same glow, aura and outline treatments around the targets in
 * world space: a filled, glowing box for {@code Glow}, rising orbiting
 * light trails for {@code Aura} and a clean edge box for {@code Outline}.
 */
public final class ItemGlow extends Module {

    private final ModeSetting style;
    private final ModeSetting palette;
    private final ColorSetting customColor;
    private final BooleanSetting hand;
    private final BooleanSetting heldItems;
    private final BooleanSetting players;
    private final ModeSetting mobs;
    private final BooleanSetting drops;
    private final NumberSetting width;
    private final NumberSetting glow;
    private final NumberSetting fill;
    private final NumberSetting speed;
    private final NumberSetting range;
    private final BooleanSetting sparkles;
    private final BooleanSetting hits;
    private final BooleanSetting health;
    private final BooleanSetting rarity;

    public ItemGlow() {
        super("Item Glow", "Light up held items, hands, dropped items and creatures.",
                Category.VISUALS);
        group("Look");
        style = addSetting(new ModeSetting("Style", "Glow", "Glow", "Aura", "Outline"));
        palette = addSetting(new ModeSetting("Palette", "Accent",
                "Accent", "Sober", "Dream", "Custom"));
        customColor = addSetting(new ColorSetting("Colour", 0xFF62ADFF));
        customColor.visibleWhen(() -> palette.get().equals("Custom"));
        group("What glows");
        hand = addSetting(new BooleanSetting("Your hand", true));
        heldItems = addSetting(new BooleanSetting("Held items", true));
        players = addSetting(new BooleanSetting("Players", true));
        mobs = addSetting(new ModeSetting("Mobs", "All", "Off", "Monsters", "All"));
        drops = addSetting(new BooleanSetting("Dropped items", true));
        group("Fine-tuning");
        width = addSetting(new NumberSetting("Line width", 4.0f, 1.0f, 8.0f));
        glow = addSetting(new NumberSetting("Glow (%)", 60.0f, 5.0f, 100.0f));
        glow.visibleWhen(() -> !style.get().equals("Outline"));
        fill = addSetting(new NumberSetting("Fill (%)", 20.0f, 0.0f, 100.0f));
        speed = addSetting(new NumberSetting("Animation speed (%)", 100.0f, 0.0f, 300.0f));
        range = addSetting(new NumberSetting("Range", 48.0f, 8.0f, 128.0f));
        group("Extras");
        sparkles = addSetting(new BooleanSetting("Sparkles", true));
        hits = addSetting(new BooleanSetting("Hit flash", true));
        health = addSetting(new BooleanSetting("Health colours", false));
        rarity = addSetting(new BooleanSetting("Rarity colours", false));
    }

    @Override
    public boolean bindable() {
        return false;
    }

    /** Animated palette colour at phase {@code t} (0..1 loops). */
    private Color paletteColor(double t) {
        return switch (palette.get()) {
            case "Sober" -> cycle(t, new Color(170, 110, 255, 255), new Color(120, 90, 255, 255),
                    new Color(200, 140, 255, 255));
            case "Dream" -> cycle(t, new Color(255, 140, 220, 255), new Color(170, 140, 255, 255),
                    new Color(120, 210, 255, 255));
            case "Custom" -> Color.fromPacked(customColor.argb());
            default -> cycle(t, new Color(98, 173, 255, 255), new Color(80, 220, 255, 255),
                    new Color(140, 120, 255, 255));
        };
    }

    private static Color cycle(double t, Color a, Color b, Color c) {
        double x = (t - Math.floor(t)) * 3.0;
        if (x < 1.0) {
            return a.lerp(b, x);
        }
        if (x < 2.0) {
            return b.lerp(c, x - 1.0);
        }
        return c.lerp(a, x - 2.0);
    }

    private Color targetColor(double t, LivingEntity living, ItemStack stack) {
        Color color = paletteColor(t);
        if (rarity.get() && stack != null && !stack.isEmpty()) {
            color = switch (stack.getRarity().ordinal()) {
                case 1 -> new Color(255, 255, 120, 255);
                case 2 -> new Color(90, 220, 255, 255);
                case 3 -> new Color(210, 110, 255, 255);
                default -> new Color(200, 200, 200, 255);
            };
        }
        if (health.get() && living != null && living.getMaxHealth() > 0.0f) {
            double frac = Math.max(0.0, Math.min(1.0, living.getHealth() / living.getMaxHealth()));
            Color byHealth = new Color(255, 60, 50, 255).lerp(new Color(70, 255, 120, 255), frac);
            color = rarity.get() && stack != null && !stack.isEmpty() ? color : byHealth;
        }
        return color;
    }

    @Override
    public void onRender(Render3D render) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        double speedFactor = speed.get() / 100.0;
        double phase = System.currentTimeMillis() * 0.00012 * speedFactor;
        double maxDist = range.get();
        double maxDistSq = maxDist * maxDist;
        Vec3 eye = mc.player.getEyePosition();
        render.setLineWidth(width.get());

        int drawn = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (drawn >= 160) {
                break;
            }
            if (entity.position().distanceToSqr(eye) > maxDistSq) {
                continue;
            }
            if (entity instanceof ItemEntity itemEntity) {
                if (!drops.get()) {
                    continue;
                }
                ItemStack stack = itemEntity.getItem();
                AABB box = itemEntity.getBoundingBox().inflate(0.12);
                drawTarget(render, box, targetColor(phase, null, stack), itemEntity, phase);
                drawn++;
                continue;
            }
            if (!(entity instanceof LivingEntity living) || !living.isAlive() || living.isSpectator()) {
                continue;
            }
            boolean isSelf = entity == mc.player;
            ItemStack stack = null;
            if (entity instanceof Player) {
                if (!players.get()) {
                    continue;
                }
                stack = living.getMainHandItem();
                if (stack.isEmpty()) {
                    stack = living.getOffhandItem();
                }
            } else {
                String mobMode = mobs.get();
                if (mobMode.equals("Off")) {
                    continue;
                }
                if (mobMode.equals("Monsters") && !(entity instanceof Enemy)) {
                    continue;
                }
            }
            AABB box = living.getBoundingBox().inflate(0.08);
            drawTarget(render, box, targetColor(phase, living, stack), living, phase);
            drawn++;
        }

        // First-person hand / held item: a glow anchored where the held
        // item is drawn, offset to the side the hand is on.
        if (heldItems.get() || hand.get()) {
            boolean mainEmpty = mc.player.getMainHandItem().isEmpty();
            boolean offEmpty = mc.player.getOffhandItem().isEmpty();
            if ((heldItems.get() && (!mainEmpty || !offEmpty)) || (hand.get() && mainEmpty && offEmpty)) {
                ItemStack stack = mainEmpty ? mc.player.getOffhandItem() : mc.player.getMainHandItem();
                Vec3 look = mc.player.getLookAngle();
                Vec3 right = look.cross(new Vec3(0.0, 1.0, 0.0));
                if (right.lengthSqr() < 1.0e-6) {
                    right = new Vec3(1.0, 0.0, 0.0);
                } else {
                    right = right.normalize();
                }
                double side = mainEmpty ? -0.34 : 0.34;
                Vec3 center = eye.add(look.scale(0.85)).add(right.scale(side)).add(0.0, -0.32, 0.0);
                double s = stack.isEmpty() ? 0.16 : 0.26;
                AABB box = new AABB(center.x - s, center.y - s, center.z - s,
                        center.x + s, center.y + s, center.z + s);
                drawTarget(render, box, targetColor(phase, mc.player, stack), null, phase);
            }
        }
        render.setLineWidth(2.0f);
    }

    private void drawTarget(Render3D render, AABB box, Color color, Entity entity, double phase) {
        boolean flash = hits.get() && entity instanceof LivingEntity living && living.hurtTime > 0;
        Color lineColor = flash ? new Color(255, 255, 255, 255) : color;
        double grow = flash ? 0.05 * livingHurt(entity) : 0.0;
        AABB b = box.inflate(grow);
        double cx = (b.minX + b.maxX) / 2.0;
        double cy = (b.minY + b.maxY) / 2.0;
        double cz = (b.minZ + b.maxZ) / 2.0;

        switch (style.get()) {
            case "Outline" -> render.box(b, color, lineColor, ShapeMode.Lines);
            case "Aura" -> {
                render.box(b, color.withAlpha(0), lineColor.scaleAlpha(0.5), ShapeMode.Lines);
                drawAura(render, b, lineColor, entity, phase);
            }
            default -> { // Glow
                int fillAlpha = (int) (255 * fill.get() / 100.0 * 0.55);
                if (fillAlpha > 0) {
                    render.box(b, color.withAlpha(fillAlpha), lineColor, ShapeMode.Both);
                } else {
                    render.box(b, color, lineColor, ShapeMode.Lines);
                }
                double glowSize = Math.max(b.maxX - b.minX, Math.max(b.maxY - b.minY, b.maxZ - b.minZ))
                        * (0.7 + glow.get() / 100.0);
                render.billboardGlow(cx, cy, cz, glowSize * 0.5,
                        color.scaleAlpha(0.35 * glow.get() / 100.0),
                        color.scaleAlpha(0.12 * glow.get() / 100.0), 4);
            }
        }

        if (sparkles.get()) {
            double radius = Math.max(b.maxX - b.minX, b.maxZ - b.minZ) * 0.75 + 0.15;
            for (int i = 0; i < 3; i++) {
                double a = phase * Math.PI * 2.0 + i * (Math.PI * 2.0 / 3.0);
                double tw = 0.5 + 0.5 * Math.sin(System.currentTimeMillis() * 0.008 + i * 2.1);
                double y = b.minY + (b.maxY - b.minY) * (0.5 + 0.5 * Math.sin(a * 2.0 + i));
                render.billboardGlow(cx + Math.cos(a) * radius, y, cz + Math.sin(a) * radius, 0.09,
                        lineColor.scaleAlpha(0.25 + 0.55 * tw), lineColor.scaleAlpha(0.08 * tw), 4);
            }
        }
        if (flash) {
            double radius = Math.max(b.maxX - b.minX, b.maxZ - b.minZ) * 0.9 + livingHurt(entity) * 0.6;
            int segments = 24;
            for (int i = 0; i < segments; i++) {
                double a1 = (double) i / segments * Math.PI * 2;
                double a2 = (double) (i + 1) / segments * Math.PI * 2;
                render.line(cx + Math.cos(a1) * radius, b.minY + 0.03, cz + Math.sin(a1) * radius,
                        cx + Math.cos(a2) * radius, b.minY + 0.03, cz + Math.sin(a2) * radius,
                        lineColor.scaleAlpha(0.8));
            }
        }
    }

    private static double livingHurt(Entity entity) {
        return entity instanceof LivingEntity living ? living.hurtTime / 10.0 : 0.0;
    }

    /** Rising orbiting light motes climbing the target's sides. */
    private void drawAura(Render3D render, AABB box, Color color, Entity entity, double phase) {
        double cx = (box.minX + box.maxX) / 2.0;
        double cz = (box.minZ + box.maxZ) / 2.0;
        double radius = Math.max(box.maxX - box.minX, box.maxZ - box.minZ) * 0.72;
        double height = box.maxY - box.minY;
        int trails = 3;
        int points = 10;
        for (int trail = 0; trail < trails; trail++) {
            double baseAngle = phase * Math.PI * 4.0 + trail * (Math.PI * 2.0 / trails);
            double prevX = 0;
            double prevY = 0;
            double prevZ = 0;
            for (int i = 0; i <= points; i++) {
                double f = (double) i / points;
                double rise = (f + phase * 2.0) % 1.0;
                double a = baseAngle + rise * Math.PI * 1.5;
                double x = cx + Math.cos(a) * radius;
                double z = cz + Math.sin(a) * radius;
                double y = box.minY + rise * height;
                if (i > 0) {
                    Color faded = color.scaleAlpha((1.0 - f) * 0.75);
                    render.line(prevX, prevY, prevZ, x, y, z, faded);
                }
                prevX = x;
                prevY = y;
                prevZ = z;
            }
        }
    }
}
