package dev.sober.modules.elytrafly;

import dev.sober.modules.ElytraFly;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * Bounce: vanilla elytra flight with automatic jump/forward holds, yaw and
 * pitch locking, sprint control, FOV freeze, and restart-on-rubberband —
 * when the server snaps you back (position packet), it waits the restart
 * delay and re-casts fall flying.
 */
public final class BounceMode extends ElytraFlightMode {

    private boolean rubberbanded;
    private int tickDelay;
    private double prevFov;

    public BounceMode(ElytraFly elytraFly) {
        super(elytraFly);
        tickDelay = (int) elytraFly.restartDelay.get();
    }

    @Override
    public void onTick() {
        super.onTick();
        var player = mc.player;
        if (player == null) {
            return;
        }
        if (mc.options.keyJump.isDown() && !player.isFallFlying() && !elytraFly.manualTakeoff.get()) {
            sendStartFallFlying(player);
        }
        if (!checkConditions(player)) {
            return;
        }
        if (!rubberbanded) {
            if (prevFov != 0.0 && !elytraFly.sprint.get()) {
                mc.options.fov().set(0.0);
            }
            if (elytraFly.autoJump.get()) {
                mc.options.keyJump.setDown(true);
            }
            mc.options.keyUp.setDown(true);
            player.setYRot(getYawDirection(player));
            if (elytraFly.lockPitch.get()) {
                player.setXRot((float) elytraFly.pitch.get());
            }
        }
        if (!elytraFly.sprint.get()) {
            player.setSprinting(player.isFallFlying() ? player.onGround() : true);
        }
        if (rubberbanded) {
            if (!elytraFly.restart.get()) {
                return;
            }
            if (tickDelay > 0) {
                tickDelay--;
                return;
            }
            sendStartFallFlying(player);
            rubberbanded = false;
            tickDelay = (int) elytraFly.restartDelay.get();
        }
    }

    @Override
    public void onPreTick() {
        super.onPreTick();
        var player = mc.player;
        if (player != null && checkConditions(player) && elytraFly.sprint.get()) {
            player.setSprinting(true);
        }
    }

    private void unpress() {
        mc.options.keyUp.setDown(false);
        if (elytraFly.autoJump.get()) {
            mc.options.keyJump.setDown(false);
        }
    }

    @Override
    public void onPositionPacket() {
        rubberbanded = true;
        var player = mc.player;
        if (player != null) {
            player.setDeltaMovement(Vec3.ZERO);
        }
    }

    public static boolean recastElytra(Player player) {
        if (!checkConditions(player) || !startGliding(player)) {
            return false;
        }
        sendStartFallFlying(player);
        return true;
    }

    public static boolean checkConditions(Player player) {
        if (!ElytraFlyInventory.isElytra(player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST))) {
            return false;
        }
        return !player.getAbilities().flying
                && !player.isSwimming()
                && !player.isInWater()
                && !player.hasEffect(MobEffects.LEVITATION);
    }

    private static boolean startGliding(Player player) {
        int slot = ElytraFlyInventory.find(ElytraFlyInventory::isElytra);
        if (slot == -1) {
            return false;
        }
        Minecraft.getInstance().execute(() -> ElytraFlyInventory.moveToChest(slot));
        return true;
    }

    private float getYawDirection(Player player) {
        return switch (elytraFly.yawLockMode.get()) {
            case "Simple" -> (float) elytraFly.yaw.get();
            case "Smart" -> {
                Vec3 velocity = player.getDeltaMovement();
                if (velocity.x * velocity.x + velocity.z * velocity.z > 0.0001) {
                    yield (float) Math.toDegrees(Math.atan2(velocity.z, velocity.x)) - 90.0f;
                }
                yield player.getYRot();
            }
            default -> player.getYRot();
        };
    }

    @Override
    public void onActivate() {
        prevFov = mc.options.fov().get();
    }

    @Override
    public void onDeactivate() {
        unpress();
        rubberbanded = false;
        if (prevFov != 0.0 && !elytraFly.sprint.get()) {
            mc.options.fov().set(prevFov);
        }
    }
}
