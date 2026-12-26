package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;

/**
 * Lower the fire overlay without changing fire in the world. The overlay
 * hook itself is not wired yet (26.2 moved the first-person fire overlay
 * out of the obvious GUI/GameRenderer paths); {@link #offset} holds the
 * scaling logic ready for the mixin target.
 */
public final class LowFire extends Module {

    private static LowFire instance;

    private final NumberSetting height;

    public LowFire() {
        super("Low Fire", "Lower the fire overlay without changing fire in the world.",
                Category.VISUALS);
        height = addSetting(new NumberSetting("Fire height (%)", 30.0f, 0.0f, 100.0f));
        instance = this;
    }

    /** Scales a fire-overlay height value while the module is active. */
    public static float offset(float value) {
        LowFire self = instance;
        if (self == null || !self.isActive()) {
            return value;
        }
        return value * self.height.get() / 100.0f;
    }
}
