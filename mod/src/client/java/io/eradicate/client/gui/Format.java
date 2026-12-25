package io.eradicate.client.gui;

import java.math.BigDecimal;
import java.util.Locale;

/**
 * Value formatting for sliders, ported from the web interface
 * (ui/src/lib/format.ts): the same decimals-for-step rule and the same
 * label-implied units (Range is blocks, Delay is ticks, ...).
 */
public final class Format {

    private Format() {
    }

    public static int decimalsFor(double step) {
        if (step == 0 || step == Math.floor(step)) {
            return 0;
        }
        String s = BigDecimal.valueOf(step).stripTrailingZeros().toPlainString();
        int dot = s.indexOf('.');
        if (dot < 0) {
            return 0;
        }
        return Math.min(2, s.length() - dot - 1);
    }

    /** Suffix the client implies from a label, exactly as the web UI does. */
    public static String unitFor(String label, double max) {
        String l = label == null ? "" : label.toLowerCase(Locale.ROOT);
        if (containsAny(l, "opacity", "percent", "alpha", "chance", "volume", "probability", "scale %")) {
            return "%";
        }
        if (containsAny(l, "fov", "field of view", "angle", "yaw", "pitch", "rotation", "arc", "tilt")) {
            return "\u00B0";
        }
        if (containsAny(l, "tick", "delay", "interval", "cooldown", "hold") && max <= 120) {
            return "t";
        }
        if (containsAny(l, "range", "distance", "radius", "depth", "height", "reach", "pixel", "size", "length") && max >= 2) {
            return "m";
        }
        if (containsAny(l, "hp", "health", "hearts")) {
            return " HP";
        }
        return "";
    }

    private static boolean containsAny(String s, String... needles) {
        for (String needle : needles) {
            if (s.contains(needle)) {
                return true;
            }
        }
        return false;
    }

    /** A slider's display value: fixed decimals by step, plus the implied unit. */
    public static String number(double value, double step, String label, double max) {
        int decimals = decimalsFor(step);
        String n = decimals == 0
                ? Long.toString(Math.round(value))
                : String.format(Locale.ROOT, "%." + decimals + "f", value);
        return n + unitFor(label, max);
    }
}
