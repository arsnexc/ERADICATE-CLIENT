package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Removes the delay between jumps. The original's jump hook replaces the
 * vanilla jump cooldown with {@link #rearm(int)} — the cooldown setting plus
 * a random 0..variance, capped by the vanilla value.
 */
public final class NoJumpDelay extends Module {

    public static NoJumpDelay active;

    private final NumberSetting cooldown;
    private final NumberSetting variance;

    public NoJumpDelay() {
        super("No Jump Delay", "Removes the delay between jumps.", Category.MOVEMENT);
        cooldown = addSetting("cooldown", new NumberSetting("Cooldown", 0.0f, 0.0f, 9.0f).step(1.0f));
        variance = addSetting("variance", new NumberSetting("Variance", 0.0f, 0.0f, 4.0f).step(1.0f));
    }

    @Override
    public void onEnable() {
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
    }

    /** The jump cooldown to re-arm with, replacing the vanilla delay. */
    public int rearm(int vanillaDelay) {
        int delay = cooldown.getInt();
        int spread = variance.getInt();
        if (spread > 0) {
            delay += ThreadLocalRandom.current().nextInt(spread + 1);
        }
        return Math.min(vanillaDelay, delay);
    }
}
