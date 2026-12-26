package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;

/**
 * Deletes a home and sets it again where you stand, with one toggle: on
 * enable it sends /delhome, waits the configured delay in ticks, then
 * /sethome and turns itself off.
 */
public final class HomeReset extends Module {

    private final StringSetting home;
    private final NumberSetting delay;
    private int timer;

    public HomeReset() {
        super("Home Reset", "Deletes a home and sets it again where you stand, with one key press.", Category.DONUT);
        home = addSetting(new StringSetting("Home", "1"));
        delay = addSetting(new NumberSetting("Delay", 10.0f, 0.0f, 60.0f));
    }

    private String name() {
        String text = home.get().trim();
        return text.startsWith("/") ? text.substring(1) : text;
    }

    @Override
    public void onEnable() {
        if (mc.player == null || name().isEmpty()) {
            if (name().isEmpty()) {
                warning("Set a home name first.");
            }
            setEnabled(false);
            return;
        }
        DonutUtils.command("delhome " + name());
        timer = (int) delay.get();
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            setEnabled(false);
            return;
        }
        if (--timer > 0) {
            return;
        }
        DonutUtils.command("sethome " + name());
        info("Home %s was reset here.", name());
        setEnabled(false);
    }
}
