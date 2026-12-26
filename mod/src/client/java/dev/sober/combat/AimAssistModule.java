package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.ItemSetting;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;

/**
 * Track the nearest nearby player with separate yaw and pitch speeds:
 * each frame it steers your view toward the target's aim point (head,
 * chest or legs) at the sampled speeds, gated by slot/item/left-click
 * conditions, radius, FOV cone, visibility and crosshair-on-target stops.
 */
public final class AimAssistModule extends SoberModule {

    public enum AimAt {
        Head,
        Chest,
        Legs
    }

    private final BoolSetting onlySlot;
    private final BoolSetting onlyItem;
    private final BoolSetting onLeftClick;
    private final BoolSetting stopVertical;
    private final BoolSetting stopHorizontal;
    private final BoolSetting filterFov;
    private final BoolSetting visibleOnly;
    private final BoolSetting horizontal;
    private final BoolSetting vertical;
    private final NumberOption slot;
    private final NumberOption radius;
    private final NumberOption fov;
    private final ItemSetting item;
    private final EnumSetting<AimAt> aimAt;
    private final RangeOption verticalSpeed;
    private final RangeOption horizontalSpeed;

    private float sampledVertical;
    private float sampledHorizontal;

    public AimAssistModule() {
        super("Aim Assist", "Track a nearby player with separate yaw and pitch speeds");
        group("Options");
        onlySlot = flag("Only slot", false);
        slot = number("Slot", 1.0, 9.0, 1.0, 1.0);
        onlyItem = flag("Only item", false);
        item = item("Item", Items.DIAMOND_SWORD);
        onLeftClick = flag("On left click", false);
        aimAt = choice("Aim at", AimAt.Chest);
        stopVertical = flag("Stop vertical", true);
        stopHorizontal = flag("Stop horizontal", false);
        radius = number("Radius", 0.1, 64.0, 32.0, 0.1);
        fov = number("Fov", 5.0, 360.0, 180.0, 1.0);
        group("Timing");
        verticalSpeed = range("Vertical speed", 10.0, 0.1, 2.0, 4.0);
        horizontalSpeed = range("Horizontal speed", 10.0, 0.1, 2.0, 4.0);
        group("Options");
        filterFov = flag("Filter FOV", false);
        visibleOnly = flag("Visible only", false);
        horizontal = flag("Horizontal", true);
        vertical = flag("Vertical", true);
    }

    @Override
    public void onEnable() {
        sampledVertical = (float) verticalSpeed.sampleDouble();
        sampledHorizontal = (float) horizontalSpeed.sampleDouble();
    }

    @Override
    public void frame(Action action) {
        if (mc.player == null || mc.level == null || mc.gui.screen() != null) {
            return;
        }
        if (onlySlot.get() && mc.player.getInventory().getSelectedSlot() != slot.getIntValue() - 1) {
            return;
        }
        if (onlyItem.get() && !mc.player.getMainHandItem().is(item.getItem())) {
            return;
        }
        if (onLeftClick.get()
                && GLFW.glfwGetMouseButton(mc.getWindow().handle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
            return;
        }
        Player target = findTarget();
        if (target == null) {
            return;
        }
        double height = switch (aimAt.getEnum()) {
            case Head -> target.getBbHeight();
            case Chest -> target.getBbHeight() * 0.5;
            case Legs -> target.getBbHeight() * 0.1;
        };
        float[] angles = anglesTo(target.position().add(0.0, height, 0.0));
        if (angleDistance(angles) > fov.getIntValue() / 2.0) {
            return;
        }
        boolean onTarget = mc.hitResult instanceof EntityHitResult entityHit && entityHit.getEntity() == target;
        if (horizontal.get() && !(stopHorizontal.get() && onTarget)) {
            mc.player.setYRot(interpolateAngle(mc.player.getYRot(), angles[0], sampledHorizontal / 50.0f));
        }
        if (vertical.get() && !(stopVertical.get() && onTarget)) {
            mc.player.setXRot(interpolateAngle(mc.player.getXRot(), angles[1], sampledVertical / 50.0f));
        }
    }

    private Player findTarget() {
        Player best = null;
        double bestDistance = radius.getDoubleValue();
        for (Player player : mc.level.players()) {
            if (player == mc.player || !player.isAlive() || player.getHealth() <= 0.0f) {
                continue;
            }
            double distance = mc.player.distanceTo(player);
            if (distance > radius.getDoubleValue()) {
                continue;
            }
            if (filterFov.get()
                    && angleDistance(anglesTo(player.position().add(0.0, 1.0, 0.0))) > fov.getIntValue() / 2.0) {
                continue;
            }
            if (visibleOnly.get() && !visible(player)) {
                continue;
            }
            if (distance < bestDistance) {
                bestDistance = distance;
                best = player;
            }
        }
        return best;
    }

    private boolean visible(Player target) {
        return clearRay(target.getEyePosition())
                || clearRay(target.position().add(0.0, 1.0, 0.0))
                || clearRay(target.position());
    }

    private boolean clearRay(Vec3 point) {
        var context = new ClipContext(
                mc.player.getEyePosition(), point, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, mc.player);
        return mc.level.clip(context).getType() == HitResult.Type.MISS;
    }

    private float[] anglesTo(Vec3 point) {
        Vec3 delta = point.subtract(mc.player.getEyePosition());
        float yaw = (float) Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0f;
        float pitch = (float) -Math.toDegrees(Math.atan2(delta.y, Math.sqrt(delta.x * delta.x + delta.z * delta.z)));
        return new float[]{yaw, pitch};
    }

    private double angleDistance(float[] angles) {
        double dyaw = Mth.wrapDegrees(angles[0] - mc.player.getYRot());
        double dpitch = angles[1] - mc.player.getXRot();
        return Math.sqrt(dyaw * dyaw + dpitch * dpitch);
    }

    private static float interpolateAngle(float current, float target, float amount) {
        return current + Mth.wrapDegrees(target - current) * amount;
    }
}
