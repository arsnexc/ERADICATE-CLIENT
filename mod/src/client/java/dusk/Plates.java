package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import io.eradicate.client.gui.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Custom name tags ("plates"): frosted-glass, solid or minimal cards above
 * players, named mobs and dropped items, with faces, health and the
 * server's under-name line. World points are projected through the level
 * renderer's camera matrices each HUD frame; line-of-sight checks are
 * budgeted (16 raycasts per frame, cached for 90ms) exactly like the
 * original so through-wall dimming stays cheap. The original's custom
 * Inter font is not bundled with this port, so both font modes use the
 * Minecraft font.
 */
public final class Plates extends Module {

    private record Sight(boolean clear, long atNanos) {
    }

    private static final class Card {
        Entity entity;
        String name;
        String below = "";
        ItemStack stack;
        int pileCount;
        double dist;
        double anchorX;
        double anchorY;
        float alpha = 1.0f;
        float scale = 1.0f;
    }

    private static Plates instance;

    private final ModeSetting style;
    private final BooleanSetting faces;
    private final ModeSetting healthMode;
    private final BooleanSetting belowName;
    private final BooleanSetting ownTag;
    private final BooleanSetting mobs;
    private final ModeSetting droppedItems;
    private final NumberSetting itemRange;
    private final BooleanSetting piles;
    private final NumberSetting size;
    private final NumberSetting shrink;
    private final NumberSetting opacity;
    private final ModeSetting fontMode;
    private final BooleanSetting teamColours;
    private final ModeSetting throughWalls;
    private final NumberSetting entityRange;

    private final Map<Entity, Sight> sight = new HashMap<>();

    public Plates() {
        super("Custom Name Tags", "Style names, health and nearby item labels.",
                Category.VISUALS);
        instance = this;
        style = addSetting(new ModeSetting("Style", "Glass", "Glass", "Solid", "Minimal"));
        faces = addSetting(new BooleanSetting("Faces", true));
        healthMode = addSetting(new ModeSetting("Health", "Bar", "Off", "Bar", "Hearts"));
        belowName = addSetting(new BooleanSetting("Below name", true));
        ownTag = addSetting(new BooleanSetting("Your own tag", true));
        mobs = addSetting(new BooleanSetting("Named mobs", true));
        droppedItems = addSetting(new ModeSetting("Dropped items", "Nearby", "Off", "LookingAt", "Nearby"));
        itemRange = addSetting(new NumberSetting("Item range", 12.0f, 4.0f, 128.0f));
        piles = addSetting(new BooleanSetting("Group piles", true));
        size = addSetting(new NumberSetting("Size (%)", 100.0f, 50.0f, 200.0f));
        shrink = addSetting(new NumberSetting("Shrink with distance (%)", 60.0f, 0.0f, 100.0f));
        opacity = addSetting(new NumberSetting("Background opacity (%)", 80.0f, 0.0f, 100.0f));
        fontMode = addSetting(new ModeSetting("Font", "Sober", "Sober", "Minecraft"));
        teamColours = addSetting(new BooleanSetting("Team colours", true));
        throughWalls = addSetting(new ModeSetting("Through walls", "Dim", "Hide", "Dim", "Show"));
        entityRange = addSetting(new NumberSetting("Player & mob range", 128.0f, 4.0f, 512.0f));
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onDisable() {
        sight.clear();
    }

    public static boolean active() {
        return instance != null && instance.isActive();
    }

    /** Whether this module draws a tag for the entity (vanilla plates hide). */
    public static boolean handles(Entity entity) {
        if (!active() || entity == null || !entity.isAlive() || entity.isInvisible()) {
            return false;
        }
        if (entity instanceof Player) {
            return true;
        }
        if (entity instanceof ItemEntity) {
            return !instance.droppedItems.get().equals("Off");
        }
        if (entity instanceof LivingEntity) {
            return instance.mobs.get() && entity.hasCustomName();
        }
        return false;
    }

    /** HUD entry point, called from the eradicate HUD pass. */
    public static void renderTags(GuiGraphicsExtractor graphics) {
        if (!active()) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.level == null) {
            return;
        }
        instance.frame(graphics, client);
    }

    private void frame(GuiGraphicsExtractor graphics, Minecraft client) {
        CameraRenderState camera = ((io.eradicate.client.mixin.GameRenderStateAccessor) client.gameRenderer)
                .eradicate$getGameRenderState().levelRenderState.cameraRenderState;
        if (!camera.initialized) {
            return;
        }
        Matrix4f projection = camera.projectionMatrix;
        Matrix4f viewRotation = camera.viewRotationMatrix;
        Vec3 camPos = camera.pos;
        int guiW = client.getWindow().getGuiScaledWidth();
        int guiH = client.getWindow().getGuiScaledHeight();
        long now = System.nanoTime();
        int sightBudget = 16;
        int itemCount = 0;
        List<Card> cards = new ArrayList<>();
        boolean firstPerson = client.options.getCameraType().isFirstPerson();
        Vec3 eye = client.player.getEyePosition();

        for (Entity entity : client.level.entitiesForRendering()) {
            if (!handles(entity)) {
                continue;
            }
            boolean isSelf = entity == client.player;
            if (isSelf && (!ownTag.get() || firstPerson)) {
                continue;
            }
            boolean isItem = entity instanceof ItemEntity;
            if (isItem && itemCount >= 96) {
                continue;
            }
            Vec3 anchor = entity.position().add(0.0, entity.getBbHeight() + 0.35, 0.0);
            double dist = eye.distanceTo(anchor);
            double maxDist = isItem ? itemRange.get() : entityRange.get();
            if (dist > maxDist) {
                continue;
            }
            Vector4f clip = new Vector4f(
                    (float) (anchor.x - camPos.x),
                    (float) (anchor.y - camPos.y),
                    (float) (anchor.z - camPos.z), 1.0f)
                    .mul(viewRotation).mul(projection);
            if (clip.w <= 0.0f) {
                continue;
            }
            double ndcX = clip.x / clip.w;
            double ndcY = clip.y / clip.w;
            double ndcZ = clip.z / clip.w;
            if (ndcZ <= -1.0 || ndcZ >= 1.0 || Math.abs(ndcX) > 1.0 || Math.abs(ndcY) > 1.0) {
                continue;
            }
            if (isItem && droppedItems.get().equals("LookingAt")
                    && client.crosshairPickEntity != entity) {
                double aspect = (double) guiW / (double) guiH;
                if (Math.hypot(ndcX * aspect, ndcY) > 0.14) {
                    continue;
                }
            }

            float alpha = 1.0f;
            if (!isSelf && !throughWalls.get().equals("Show")) {
                Sight seen = sight.get(entity);
                if (seen == null || now - seen.atNanos() > 90_000_000L) {
                    if (sightBudget > 0) {
                        sightBudget--;
                        boolean clear = hasLineOfSight(client, camPos, anchor, entity);
                        seen = new Sight(clear, now);
                        sight.put(entity, seen);
                    } else {
                        seen = null;
                    }
                }
                boolean clear = seen != null && seen.clear();
                if (!clear) {
                    boolean sneaking = entity.isShiftKeyDown();
                    if (throughWalls.get().equals("Hide") || sneaking) {
                        continue;
                    }
                    alpha = 0.4f;
                }
            }

            double screenX = (ndcX * 0.5 + 0.5) * guiW;
            double screenY = (0.5 - ndcY * 0.5) * guiH;

            if (isItem) {
                itemCount++;
                ItemEntity itemEntity = (ItemEntity) entity;
                if (piles.get()) {
                    Card pile = null;
                    for (Card card : cards) {
                        if (card.entity instanceof ItemEntity
                                && card.alpha == alpha
                                && card.stack.getItem() == itemEntity.getItem().getItem()
                                && card.entity.position().distanceToSqr(entity.position()) < 1.6 * 1.6) {
                            pile = card;
                            break;
                        }
                    }
                    if (pile != null) {
                        pile.pileCount += itemEntity.getItem().getCount();
                        pile.name = itemLabel(pile.stack, pile.pileCount);
                        continue;
                    }
                }
            }

            Card card = new Card();
            card.entity = entity;
            card.dist = dist;
            card.anchorX = screenX;
            card.anchorY = screenY;
            card.alpha = alpha;
            if (entity instanceof ItemEntity itemEntity) {
                card.stack = itemEntity.getItem();
                card.pileCount = card.stack.getCount();
                card.name = itemLabel(card.stack, card.pileCount);
            } else {
                card.name = entity.getName().getString();
                card.below = belowLine(entity);
            }
            card.scale = Math.max(0.32f,
                    size.get() * 0.01f - shrink.get() * 0.01f * (float) Math.min(1.0, dist / 80.0));
            cards.add(card);
        }

        cards.sort(Comparator.comparingDouble((Card c) -> c.dist).reversed());
        Font font = client.font;
        for (Card card : cards) {
            paint(graphics, font, card);
        }
    }

    private boolean hasLineOfSight(Minecraft client, Vec3 from, Vec3 targetAnchor, Entity entity) {
        Vec3 target = entity.position().add(0.0, entity.getBbHeight() * 0.5, 0.0);
        HitResult hit = client.level.clip(new ClipContext(from, target,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, client.player));
        if (hit.getType() == HitResult.Type.MISS) {
            return true;
        }
        return hit.getLocation().distanceTo(target) < 1.0;
    }

    private String itemLabel(ItemStack stack, int count) {
        String name = stack.getHoverName().getString();
        if (name.length() > 82) {
            name = name.substring(0, 79) + "...";
        }
        return count > 1 ? name + " x" + count : name;
    }

    private String belowLine(Entity entity) {
        if (!belowName.get() || !(entity instanceof Player player)) {
            return "";
        }
        Team team = player.getTeam();
        if (!(team instanceof PlayerTeam playerTeam)) {
            return "";
        }
        String prefix = playerTeam.getPlayerPrefix().getString();
        String suffix = playerTeam.getPlayerSuffix().getString();
        String line = (prefix + suffix).trim();
        return line.length() > 60 ? line.substring(0, 57) + "..." : line;
    }

    private void paint(GuiGraphicsExtractor graphics, Font font, Card card) {
        Entity entity = card.entity;
        boolean living = entity instanceof LivingEntity;
        boolean showFace = faces.get() && living;
        boolean healthBar = living && healthMode.get().equals("Bar");
        boolean hearts = living && healthMode.get().equals("Hearts")
                && entity instanceof LivingEntity le && le.getMaxHealth() > 0.0f;
        String heartsText = hearts
                ? "♥ " + Math.max(1, Math.round(((LivingEntity) entity).getHealth()))
                : "";

        String name = card.name.length() > 82 ? card.name.substring(0, 79) + "..." : card.name;
        int nameW = font.width(name);
        int heartsW = heartsText.isEmpty() ? 0 : font.width(heartsText) + 4;
        int belowW = card.below.isEmpty() ? 0 : font.width(card.below);
        int faceSlot = showFace ? 14 : 0;
        int innerW = Math.max(13 + faceSlot, belowW) + 12;
        int width = Math.max(innerW, 12 + faceSlot + nameW + heartsW);
        int height = 12 + (!card.below.isEmpty() ? 10 : 0) + (healthBar ? 3 : 0);

        float scale = Math.min(card.scale, (float) (graphicsWidth(graphics) - 6) / width);
        if (scale <= 0.0f) {
            return;
        }
        int alphaByte = Math.max(0, Math.min(255, Math.round(card.alpha * 255.0f)));
        Matrix3x2fStack pose = graphics.pose();
        pose.pushMatrix();
        try {
            pose.translate((float) card.anchorX, (float) card.anchorY);
            pose.scale(scale, scale);
            pose.translate(-width / 2.0f, -height);

            if (!style.get().equals("Minimal")) {
                int bgAlpha = (int) Math.round(card.alpha * opacity.get() * 2.55);
                bgAlpha = Math.max(0, Math.min(255, bgAlpha));
                if (style.get().equals("Glass")) {
                    Draw.roundRect(graphics, 0, 0, width, height, 4, (bgAlpha << 24) | 0x0E141B);
                    graphics.fill(3, 0, width - 3, 1, ((bgAlpha / 2) << 24) | 0xD9E2E7);
                } else {
                    Draw.roundRect(graphics, 0, 0, width, height, 4, (bgAlpha << 24) | 0x101418);
                }
            }

            int nameX = 6;
            if (showFace) {
                if (entity instanceof AbstractClientPlayer player) {
                    Identifier skin = player.getSkin().body().id();
                    graphics.blit(RenderPipelines.GUI_TEXTURED, skin, 5, 3, 8.0f, 8.0f,
                            10, 10, 8, 8, 64, 64, (alphaByte << 24) | 0xFFFFFF);
                } else {
                    graphics.fill(6, 4, 14, 12, (alphaByte << 24) | 0x71C9FF);
                    Draw.text(graphics, font, "◆", 7, 4, (alphaByte << 24) | 0x0B1220);
                }
                nameX = 19;
            }

            int nameColor = chatColor(entity);
            Draw.textShadow(graphics, font, name, nameX, 4, (alphaByte << 24) | nameColor);
            if (!heartsText.isEmpty()) {
                Draw.textShadow(graphics, font, heartsText, nameX + nameW + 4, 4,
                        (alphaByte << 24) | 0xFF6B6B);
            }
            if (!card.below.isEmpty()) {
                Draw.textShadow(graphics, font, card.below, (width - belowW) / 2, 14,
                        (alphaByte << 24) | 0xDCE7EF);
            }
            if (healthBar) {
                LivingEntity livingEntity = (LivingEntity) entity;
                float frac = livingEntity.getMaxHealth() > 0.0f
                        ? Math.max(0.0f, Math.min(1.0f, livingEntity.getHealth() / livingEntity.getMaxHealth()))
                        : 0.0f;
                graphics.fill(5, height - 4, width - 5, height - 2, (alphaByte << 24) | 0x343F47);
                int fillEnd = 5 + Math.round((width - 10) * frac);
                if (fillEnd > 5) {
                    Color c = new Color(255, 70, 60, 255).lerp(new Color(80, 220, 90, 255), frac);
                    graphics.fill(5, height - 4, fillEnd, height - 2,
                            (alphaByte << 24) | ((c.r() << 16) | (c.g() << 8) | c.b()));
                }
            }
        } finally {
            pose.popMatrix();
        }
    }

    private int graphicsWidth(GuiGraphicsExtractor graphics) {
        return Minecraft.getInstance().getWindow().getGuiScaledWidth();
    }

    private int chatColor(Entity entity) {
        if (teamColours.get() && entity instanceof Player player) {
            Team team = player.getTeam();
            if (team != null) {
                // 26.2 team colours are an Optional<TeamColor>; parse its
                // name rather than depending on the exact record shape.
                return teamColorRgb(team.getColor().map(Object::toString).orElse(""));
            }
        }
        return 0xFFFFFF;
    }

    private static int teamColorRgb(String name) {
        String n = name.toUpperCase(java.util.Locale.ROOT);
        if (n.contains("DARK_BLUE")) return 0x0000AA;
        if (n.contains("DARK_GREEN")) return 0x00AA00;
        if (n.contains("DARK_AQUA")) return 0x00AAAA;
        if (n.contains("DARK_RED")) return 0xAA0000;
        if (n.contains("DARK_PURPLE")) return 0xAA00AA;
        if (n.contains("DARK_GRAY") || n.contains("DARK_GREY")) return 0x555555;
        if (n.contains("LIGHT_PURPLE")) return 0xFF55FF;
        if (n.contains("GOLD") || n.contains("ORANGE")) return 0xFFAA00;
        if (n.contains("YELLOW")) return 0xFFFF55;
        if (n.contains("GREEN")) return 0x55FF55;
        if (n.contains("AQUA")) return 0x55FFFF;
        if (n.contains("BLUE")) return 0x5555FF;
        if (n.contains("RED")) return 0xFF5555;
        if (n.contains("GRAY") || n.contains("GREY")) return 0xAAAAAA;
        if (n.contains("BLACK")) return 0x000000;
        return 0xFFFFFF;
    }
}
