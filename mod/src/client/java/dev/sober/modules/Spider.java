package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;

/**
 * Allows you to climb walls like a spider: while pushing against a wall and
 * not rising fast, the vertical velocity is set to the climb speed.
 */
public final class Spider extends Module {

    private static final double CLIMB_VELOCITY_THRESHOLD = 0.2;

    private final NumberSetting climbSpeed;

    public Spider() {
        super("Spider", "Allows you to climb walls like a spider.", Category.MOVEMENT);
        climbSpeed = addSetting("climb-speed", new NumberSetting("Climb Speed", 0.2f, 0.0f, 10.0f).step(0.1f));
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        var player = mc.player;
        if (!player.horizontalCollision) {
            return;
        }
        var velocity = player.getDeltaMovement();
        if (velocity.y >= CLIMB_VELOCITY_THRESHOLD) {
            return;
        }
        player.setDeltaMovement(velocity.x, climbSpeed.get(), velocity.z);
    }
}
