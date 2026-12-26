package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

import java.util.Locale;

/**
 * Lite colour: an ARGB int, optionally with its alpha replaced on read.
 * Delegates to a shared colour setting once built (the shared setting stores
 * RGB hex, so alpha round-trips through the packed int on the way out).
 */
public final class ColorSetting extends LiteSetting {

    private final int initial;
    private dev.sober.setting.ColorSetting setting;

    public ColorSetting(String name, int initialArgb) {
        super(name);
        this.initial = initialArgb;
    }

    @Override
    protected Setting<?> create() {
        setting = new dev.sober.setting.ColorSetting(name(), "", dev.sober.render.Color.fromPacked(initial).toAwt());
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public int argb() {
        if (setting == null) {
            return initial;
        }
        int rgb = parseHex(setting.get());
        int alpha = (initial >>> 24) & 255;
        return (alpha << 24) | rgb;
    }

    public int rgb() {
        return argb() & 0xFFFFFF;
    }

    public int argbWithAlpha(int alpha) {
        return ((alpha & 255) << 24) | rgb();
    }

    public void setArgb(int argb) {
        if (setting != null) {
            setting.set(String.format(Locale.ROOT, "#%06x", argb & 0xFFFFFF));
        }
    }

    public dev.sober.render.Color color() {
        return dev.sober.render.Color.fromPacked(argb());
    }

    private static int parseHex(String hex) {
        if (hex == null) {
            return 0xFFFFFF;
        }
        try {
            return Integer.parseInt(hex.replace("#", ""), 16) & 0xFFFFFF;
        } catch (NumberFormatException e) {
            return 0xFFFFFF;
        }
    }
}
