package dusk.cord;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;

/**
 * Choose which weather and fluid effects to clear. Rain suppression is
 * applied directly (and Atmosphere rain honours it); the water/lava/fire
 * gates are consulted by the overlay hooks.
 */
public final class ClearView extends Module {

    private static ClearView instance;

    private final BooleanSetting rain;
    private final BooleanSetting water;
    private final BooleanSetting lava;
    private final BooleanSetting flames;

    public ClearView() {
        super("Clear View", "Choose which weather and fluid effects to clear.",
                Category.VISUALS);
        rain = addSetting(new BooleanSetting("Rain", true));
        water = addSetting(new BooleanSetting("Water", true));
        lava = addSetting(new BooleanSetting("Lava", true));
        flames = addSetting(new BooleanSetting("Fire overlay", true));
        instance = this;
    }

    public static boolean on() {
        return instance != null && instance.isActive() && instance.water.get();
    }

    public static boolean rain() {
        return instance != null && instance.isActive() && instance.rain.get();
    }

    public static boolean lava() {
        return instance != null && instance.isActive() && instance.lava.get();
    }

    public static boolean flames() {
        return instance != null && instance.isActive() && instance.flames.get();
    }

    /** Whether the given weather should actually render (Atmosphere gate). */
    public static boolean weather(boolean active, boolean rainMode) {
        return active && !(rain() && rainMode);
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onTick() {
        if (rain.get() && mc.level != null) {
            mc.level.setRainLevel(0.0f);
        }
    }
}
