package dev.sober.modules.sc;

import dev.sober.setting.BoolSetting;

public final class ScClock extends ScWidget {

    public final BoolSetting twelveHour;

    public ScClock() {
        super("Clock", "The time on its own glass card.", 6, 137, false, false);
        group("Clock");
        twelveHour = add(new BoolSetting("12 Hour", "Shows the time as 12 hour with AM and PM.", false));
        style();
    }
}
