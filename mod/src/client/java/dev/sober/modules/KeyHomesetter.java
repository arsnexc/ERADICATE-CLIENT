package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;

/**
 * Sets a home where you stand each time the module is toggled on (bind a
 * key and tap it). With Cycle Homes it steps through home numbers
 * 1..Homes, wrapping back to 1; otherwise it uses the Home name/number.
 * One-shot: turns itself back off after use.
 */
public final class KeyHomesetter extends Module {

    private final BooleanSetting cycle;
    private final NumberSetting homes;
    private final StringSetting home;
    private int next;

    public KeyHomesetter() {
        super("Key Homesetter", "Sets a home where you stand each time you press the key.", Category.DONUT);
        cycle = addSetting(new BooleanSetting("Cycle Homes", false));
        homes = addSetting(new NumberSetting("Homes", 3.0f, 1.0f, 10.0f));
        homes.visibleWhen(cycle::get);
        home = addSetting(new StringSetting("Home", "1"));
        home.visibleWhen(() -> !cycle.get());
    }

    @Override
    public void onEnable() {
        String name = name();
        if (mc.player != null && !name.isEmpty()) {
            DonutUtils.command("sethome " + name);
            info("Home %s set here.", name);
        } else if (name.isEmpty()) {
            warning("Set a home name first.");
        }
        setEnabled(false);
    }

    private String name() {
        if (cycle.get()) {
            next = next % (int) homes.get() + 1;
            return String.valueOf(next);
        }
        String text = home.get().trim();
        return text.startsWith("/") ? text.substring(1) : text;
    }
}
