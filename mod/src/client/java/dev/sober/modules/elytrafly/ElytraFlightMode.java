package dev.sober.modules.elytrafly;

import dev.sober.modules.ElytraFly;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/**
 * Base elytra flight mode: velocity bookkeeping (velX/velY/velZ are the
 * per-tick movement the combiner applies), auto-takeoff, autopilot with
 * firework bursts, acceleration curve, and the shared on-tick upkeep
 * (firework replenish + worn-elytra replacement).
 */
public abstract class ElytraFlightMode {

    protected final Minecraft mc = Minecraft.getInstance();
    protected final ElytraFly elytraFly;
    protected boolean lastJumpPressed;
    protected boolean incrementJumpTimer;
    public boolean lastForwardPressed;
    protected int jumpTimer;
    public double velX;
    public double velY;
    public double velZ;
    protected double ticksLeft;
    public Vec3 forward;
    public Vec3 right;
    protected double acceleration;

    protected ElytraFlightMode(ElytraFly elytraFly) {
        this.elytraFly = elytraFly;
    }

    public void onTick() {
        var player = mc.player;
        if (player == null) {
            return;
        }
        if (elytraFly.autoReplenish.get()) {
            int slot = ElytraFlyInventory.find(stack -> stack.is(Items.FIREWORK_ROCKET));
            if (slot != -1 && !ElytraFlyInventory.isHotbar(slot)) {
                ElytraFlyInventory.moveToHotbar(slot, (int) elytraFly.replenishSlot.get() - 1);
            }
        }
        if (!elytraFly.replace.get()) {
            return;
        }
        ItemStack chest = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
        if (!ElytraFlyInventory.isElytra(chest)) {
            return;
        }
        int threshold = (int) elytraFly.replaceDurability.get();
        if (chest.getMaxDamage() - chest.getDamageValue() > threshold) {
            return;
        }
        int slot = ElytraFlyInventory.find(stack -> stack.getMaxDamage() - stack.getDamageValue() > threshold
                && ElytraFlyInventory.isElytra(stack));
        if (slot != -1) {
            ElytraFlyInventory.moveToChest(slot);
        }
    }

    public void onPreTick() {
    }

    public void onPositionPacket() {
    }

    public void onPlayerMove() {
    }

    public void onActivate() {
        lastJumpPressed = false;
        jumpTimer = 0;
        ticksLeft = 0.0;
        acceleration = 0.0;
    }

    public void onDeactivate() {
    }

    public void autoTakeoff() {
        var player = mc.player;
        if (incrementJumpTimer) {
            jumpTimer++;
        }
        boolean jumpDown = mc.options.keyJump.isDown();
        ElytraFlightModes mode = elytraFly.flightModeType();
        boolean allowed = (elytraFly.autoTakeOff.get() && mode != ElytraFlightModes.Pitch40)
                || (elytraFly.manualTakeoff.get() && mode == ElytraFlightModes.Bounce && jumpDown);
        if (allowed) {
            if (!lastJumpPressed && !player.isFallFlying()) {
                jumpTimer = 0;
                incrementJumpTimer = true;
            }
            if (jumpTimer >= 8) {
                jumpTimer = 0;
                incrementJumpTimer = false;
                player.setXRot(0.0f);
                player.setSprinting(true);
                player.tryToStartFallFlying();
                sendStartFallFlying(player);
            }
        }
        lastJumpPressed = jumpDown;
    }

    static void sendStartFallFlying(net.minecraft.world.entity.player.Player player) {
        Minecraft client = Minecraft.getInstance();
        if (client.getConnection() != null) {
            client.getConnection().send(new ServerboundPlayerCommandPacket(
                    player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
        }
    }

    public void handleAutopilot() {
        var player = mc.player;
        if (!player.isFallFlying()) {
            return;
        }
        if (elytraFly.autoPilot.get()
                && player.getY() > elytraFly.autoPilotMinimumHeight.get()
                && elytraFly.flightModeType() != ElytraFlightModes.Bounce) {
            mc.options.keyUp.setDown(true);
            lastForwardPressed = true;
        }
        if (!elytraFly.useFireworks.get()) {
            return;
        }
        if (ticksLeft <= 0.0) {
            ticksLeft = elytraFly.autoPilotFireworkDelay.get() * 20.0;
            int slot = ElytraFlyInventory.findInHotbar(stack -> stack.is(Items.FIREWORK_ROCKET));
            if (slot == -1 || mc.gameMode == null) {
                return;
            }
            if (slot == ElytraFlyInventory.OFFHAND) {
                mc.gameMode.useItem(player, InteractionHand.OFF_HAND);
                player.swing(InteractionHand.OFF_HAND);
            } else {
                ElytraFlyInventory.swap(slot, true);
                mc.gameMode.useItem(player, InteractionHand.MAIN_HAND);
                player.swing(InteractionHand.MAIN_HAND);
                ElytraFlyInventory.swapBack();
            }
        }
        ticksLeft -= 1.0;
    }

    public void handleHorizontalSpeed() {
        boolean fb = false;
        boolean strafe = false;
        if (mc.options.keyUp.isDown()) {
            velX += forward.x * getSpeed() * 10.0;
            velZ += forward.z * getSpeed() * 10.0;
            fb = true;
        } else if (mc.options.keyDown.isDown()) {
            velX -= forward.x * getSpeed() * 10.0;
            velZ -= forward.z * getSpeed() * 10.0;
            fb = true;
        }
        if (mc.options.keyLeft.isDown()) {
            velX += right.x * getSpeed() * 10.0;
            velZ += right.z * getSpeed() * 10.0;
            strafe = true;
        } else if (mc.options.keyRight.isDown()) {
            velX -= right.x * getSpeed() * 10.0;
            velZ -= right.z * getSpeed() * 10.0;
            strafe = true;
        }
        if (fb && strafe) {
            double diagonal = 1.0 / Math.sqrt(2.0);
            velX *= diagonal;
            velZ *= diagonal;
        }
    }

    public void handleVerticalSpeed() {
        if (mc.options.keyJump.isDown()) {
            velY += 0.5 * elytraFly.verticalSpeed.get();
        } else if (mc.options.keyShift.isDown()) {
            velY -= 0.5 * elytraFly.verticalSpeed.get();
        }
    }

    public void handleFallMultiplier() {
        if (velY < 0.0) {
            velY *= elytraFly.fallMultiplier.get();
        } else if (velY > 0.0) {
            velY = 0.0;
        }
    }

    public void handleAcceleration() {
        if (!elytraFly.acceleration.get()) {
            acceleration = 0.0;
            return;
        }
        if (!isMoving()) {
            acceleration = 0.0;
        }
        acceleration = Math.min(
                acceleration + elytraFly.accelerationMin.get() + elytraFly.accelerationStep.get() * 0.1,
                elytraFly.horizontalSpeed.get());
    }

    public void zeroAcceleration() {
        acceleration = 0.0;
    }

    protected double getSpeed() {
        return elytraFly.acceleration.get() ? acceleration : elytraFly.horizontalSpeed.get();
    }

    private boolean isMoving() {
        return mc.options.keyUp.isDown() || mc.options.keyDown.isDown()
                || mc.options.keyLeft.isDown() || mc.options.keyRight.isDown();
    }
}
