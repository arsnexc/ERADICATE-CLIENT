package dev.sober.modules.sc;

import dev.sober.setting.BoolSetting;

public final class ScCoords extends ScWidget {

    public final BoolSetting facing;

    public ScCoords() {
        super("Coordinates", "Your block coordinates on a glass card.", 6, 118, false, false);
        group("Coordinates");
        facing = add(new BoolSetting("Facing", "Adds the direction you face.", true));
        style();
    }
}
