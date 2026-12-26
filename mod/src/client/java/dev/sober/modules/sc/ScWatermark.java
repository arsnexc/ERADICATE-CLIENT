package dev.sober.modules.sc;

import dev.sober.setting.BoolSetting;

public final class ScWatermark extends ScWidget {

    public final BoolSetting showName;

    public ScWatermark() {
        super("Watermark", "SC logo and the client name on a glass card.", 6, 6, false, false);
        group("Watermark");
        showName = add(new BoolSetting("Player Name", "Shows your name under the client name.", true));
        style();
    }
}
