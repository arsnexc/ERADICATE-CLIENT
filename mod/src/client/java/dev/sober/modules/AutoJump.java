package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.entity.player.Player;

/**
 * Automatically jumps: on the ground with movement input, either a full
 * jump or a low hop with the Velocity Height upward speed, gated by the
 * Jump If mode (sprinting / walking / always).
 */
public final class AutoJump extends Module {

    private final ModeSetting mode;
    private final ModeSetting jumpIf;
    private final NumberSetting velocityHeight;

    public AutoJump() {
        super("Auto Jump", "Automatically jumps.", Category.MOVEMENT);
        mode = addSetting("mode", new ModeSetting("Mode", "Jump", "Jump", "LowHop"));
        jumpIf = addSetting("jump-if", new ModeSetting("Jump If", "Always", "Sprinting", "Walking", "Always"));
        velocityHeight = addSetting("velocity-height", new NumberSetting("Velocity Height", 0.25f, 0.0f, 2.0f).step(0.05f));
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null) {
            return;
        }
        var player = mc.player;
        if (!player.onGround() || player.isShiftKeyDown()) {
            return;
        }
        if (!shouldJump(player)) {
            return;
        }
        if (mode.is("Jump")) {
            player.jumpFromGround();
        } else {
            var velocity = player.getDeltaMovement();
            player.setDeltaMovement(velocity.x, velocityHeight.get(), velocity.z);
        }
    }

    private boolean shouldJump(Player player) {
        boolean moving = mc.options.keyUp.isDown() || mc.options.keyDown.isDown()
                || mc.options.keyLeft.isDown() || mc.options.keyRight.isDown();
        if (!moving) {
            return false;
        }
        return switch (jumpIf.get()) {
            case "Sprinting" -> player.isSprinting();
            case "Walking" -> !player.isSprinting();
            default -> true;
        };
    }
}
