package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.render.ShapeMode;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Highlights other players with boxes (and optional tracers), tinting close
 * players red when Distance Color is on, and notifies when players enter or
 * leave render distance (with a per-player cooldown between repeat alerts).
 */
public final class PlayerESP extends Module {

    private final ModeSetting shapeMode;
    private final ColorSetting color;
    private final BooleanSetting distanceColor;
    private final BooleanSetting tracers;
    private final BooleanSetting throughWalls;
    private final BooleanSetting invisible;
    private final BooleanSetting notify;
    private final BooleanSetting notifyLeave;
    private final NumberSetting cooldown;
    private final Set<UUID> present = new HashSet<>();
    private final Map<UUID, Long> lastAlert = new HashMap<>();

    public PlayerESP() {
        super("Player ESP", "Highlights other players and notifies you when someone shows up.", Category.BASE_FINDING);
        group("Render");
        shapeMode = addSetting(new ModeSetting("Shape Mode", "Both", "Lines", "Sides", "Both"));
        color = addSetting(new ColorSetting("Color", 0xFFB08CF0));
        distanceColor = addSetting(new BooleanSetting("Distance Color", true));
        tracers = addSetting(new BooleanSetting("Tracers", false));
        throughWalls = addSetting(new BooleanSetting("Through Walls", true));
        invisible = addSetting(new BooleanSetting("Invisible Players", true));
        group("Alerts");
        notify = addSetting(new BooleanSetting("Notify", true));
        notifyLeave = addSetting(new BooleanSetting("Notify Leave", false));
        cooldown = addSetting(new NumberSetting("Cooldown", 30.0f, 0.0f, 300.0f));
    }

    @Override
    public void onEnable() {
        present.clear();
        if (mc.level == null || mc.player == null) {
            return;
        }
        for (Player player : mc.level.players()) {
            if (player != mc.player) {
                present.add(player.getUUID());
            }
        }
    }

    @Override
    public void onGameLeft() {
        present.clear();
    }

    @Override
    public void onTick() {
        if (mc.level == null || mc.player == null) {
            return;
        }
        Set<UUID> current = new HashSet<>();
        long now = System.currentTimeMillis();
        for (Player player : mc.level.players()) {
            if (player == mc.player) {
                continue;
            }
            UUID id = player.getUUID();
            current.add(id);
            if (present.contains(id) || !notify.get()) {
                continue;
            }
            long last = lastAlert.getOrDefault(id, 0L);
            if (now - last < (long) cooldown.get() * 1000L) {
                continue;
            }
            lastAlert.put(id, now);
            long distance = Math.round(Math.sqrt(player.distanceToSqr(mc.player)));
            info("%s spotted, %d blocks away.", player.getName().getString(), distance);
        }
        if (notifyLeave.get()) {
            for (UUID id : present) {
                if (current.contains(id)) {
                    continue;
                }
                String name = "A player";
                if (mc.getConnection() != null) {
                    var entry = mc.getConnection().getPlayerInfo(id);
                    if (entry != null) {
                        name = entry.getProfile().name();
                    }
                }
                info("%s left render distance.", name);
            }
        }
        present.clear();
        present.addAll(current);
    }

    @Override
    public void onRender(Render3D render3D) {
        if (mc.level == null || mc.player == null) {
            return;
        }
        float partial = mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        render3D.setDepthTest(!throughWalls.get());
        Color base = Color.fromPacked(color.argb());
        for (Player player : mc.level.players()) {
            if (player == mc.player) {
                continue;
            }
            if (player.isInvisible() && !player.isGlowing() && !invisible.get()) {
                continue;
            }
            Vec3 lerped = new Vec3(
                    Mth.lerp(partial, player.xo, player.getX()),
                    Mth.lerp(partial, player.yo, player.getY()),
                    Mth.lerp(partial, player.zo, player.getZ()));
            AABB box = player.getBoundingBox()
                    .move(lerped.subtract(player.position()))
                    .inflate(0.05);
            Color draw = base;
            if (distanceColor.get()) {
                double f = Math.min(1.0, Math.sqrt(player.distanceToSqr(mc.player)) / 48.0);
                draw = new Color(255, 70, 90, base.a()).lerp(base, f);
            }
            render3D.box(box, draw, draw, ShapeMode.valueOf(shapeMode.get()));
            if (tracers.get()) {
                Vec3 center = box.getCenter();
                render3D.tracer(center.x, center.y, center.z, draw.scaleAlpha(0.8));
            }
        }
        render3D.setDepthTest(true);
    }

    @Override
    public String getInfoString() {
        return String.valueOf(present.size());
    }
}
