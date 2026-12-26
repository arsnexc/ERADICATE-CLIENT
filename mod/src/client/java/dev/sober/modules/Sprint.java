package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;

/**
 * Keeps you sprinting while you move forward, like vanilla Toggle Sprint.
 * The original is a BusModule whose {@link #holding()} is queried by the
 * sprint logic; here the tick keeps the sprint flag set directly.
 */
public final class Sprint extends Module {

    private static Sprint active;

    public Sprint() {
        super("Sprint", "Keeps you sprinting while you move forward, like vanilla Toggle Sprint.", Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
    }

    public static boolean holding() {
        return active != null && active.isEnabled();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null) {
            return;
        }
        if (mc.options.keyUp.isDown() && !mc.options.keyShift.isDown()
                && !mc.player.isFallFlying() && !mc.player.isPassenger()) {
            mc.player.setSprinting(true);
        }
    }
}
