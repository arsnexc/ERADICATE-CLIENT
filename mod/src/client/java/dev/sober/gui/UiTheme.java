package dev.sober.gui;

import io.eradicate.client.module.ModuleManager;

/**
 * Resolves the active GUI colours from the Click GUI module's theme settings.
 * {@code Sakura} (the default) and {@code Custom} both take their accent from
 * the Theme Color setting (pink by default); the other presets use fixed
 * accents. Panels are the accent mixed toward black, unless the user picked
 * an explicit Panel Color.
 */
public final class UiTheme {

    private UiTheme() {
    }

    public enum Preset {
        Frost,
        Sakura,
        Lilac,
        Midnight,
        Mint,
        Ember,
        Noir,
        Custom
    }

    private static MenuOptions options() {
        return ModuleManager.byId("click-gui") instanceof MenuOptions menu ? menu : null;
    }

    public static Preset preset() {
        MenuOptions menu = options();
        return menu != null ? menu.theme.getEnum() : Preset.Sakura;
    }

    /** Accent colour as 0xRRGGBB. */
    public static int accent() {
        MenuOptions menu = options();
        int themeColor = menu != null ? menu.themeColor.getColor().getRGB() & 0xFFFFFF : 0xFFAAD2;
        return switch (preset()) {
            case Custom, Sakura -> themeColor;
            case Frost -> 0xF2F2F5;
            case Noir -> 0xFFFFFF;
            case Midnight -> 0x7D8CFF;
            case Lilac -> 0xB7A6FF;
            case Mint -> 0x7DFFC4;
            case Ember -> 0xFF9A5C;
        };
    }

    public static int accentArgb() {
        return 0xFF000000 | accent();
    }

    /** Panel background as ARGB: the Panel Color setting, or the accent darkened. */
    public static int panel() {
        MenuOptions menu = options();
        if (menu != null) {
            return menu.panelColor.getColor().getRGB();
        }
        return 0xFF000000 | mixRgb(accent(), 0, 0.88);
    }

    public static int argb(int rgb, double alpha) {
        int a = (int) Math.round(alpha * 255.0);
        a = Math.max(0, Math.min(255, a));
        return (a << 24) | (rgb & 0xFFFFFF);
    }

    /** Mixes {@code rgb} toward {@code toward} by {@code t} (0 = rgb, 1 = toward). */
    public static int mixRgb(int rgb, int toward, double t) {
        int r = mix((rgb >> 16) & 255, (toward >> 16) & 255, t);
        int g = mix((rgb >> 8) & 255, (toward >> 8) & 255, t);
        int b = mix(rgb & 255, toward & 255, t);
        return (r << 16) | (g << 8) | b;
    }

    private static int mix(int from, int to, double t) {
        return (int) Math.round(from + (to - from) * t);
    }
}
