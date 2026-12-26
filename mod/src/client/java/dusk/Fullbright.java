package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;

/**
 * Brighten dark areas without changing video settings. Raises the minimum
 * of the vanilla light curve (see LightmapMixin) to the Brightness percent.
 */
public final class Fullbright extends Module {

    private static Fullbright instance;

    private final NumberSetting strength;

    public Fullbright() {
        super("Fullbright", "Brighten dark areas without changing video settings.",
                Category.VISUALS);
        strength = addSetting(new NumberSetting("Brightness", 100.0f, 0.0f, 100.0f));
        instance = this;
    }

    /** Raises {@code value} to at least the configured minimum while active. */
    public static float lift(float value) {
        Fullbright self = instance;
        if (self == null || !self.isActive()) {
            return value;
        }
        return Math.max(value, self.strength.get() / 100.0f);
    }

    @Override
    public boolean bindable() {
        return false;
    }
}
