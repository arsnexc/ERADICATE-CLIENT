package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

import java.util.Locale;

/**
 * Lite number: a float in [min, max], optionally snapped to a step grid via
 * {@link #step(float)} (default unit 0.01). Once built it delegates to a
 * shared {@code DoubleSetting}; {@link #formatted()} renders with the decimal
 * count the original picks from the step/range shape.
 */
public final class NumberSetting extends LiteSetting {

    private final float initial;
    private final float min;
    private final float max;
    private float step;
    private Setting.DoubleSetting setting;

    public NumberSetting(String name, float initial, float min, float max) {
        super(name);
        this.initial = initial;
        this.min = min;
        this.max = max;
    }

    public NumberSetting step(float step) {
        this.step = step;
        return this;
    }

    public float step() {
        return step;
    }

    private float unit() {
        return step > 0 ? step : 0.01f;
    }

    public int decimals() {
        if (step > 0) {
            return Math.max(decimalsOf(step), decimalsOf(min));
        }
        float range = max - min;
        if (min == Math.rint(min) && max == Math.rint(max) && range >= 20.0f) {
            return 0;
        }
        return range > 2.0f ? 1 : 2;
    }

    private static int decimalsOf(float value) {
        String text = Float.toString(Math.abs(value));
        if (text.contains("E")) {
            return 4;
        }
        int dot = text.indexOf('.');
        if (dot < 0) {
            return 0;
        }
        String frac = text.substring(dot + 1).replaceAll("0+$", "");
        return Math.min(4, frac.length());
    }

    @Override
    protected Setting<?> create() {
        setting = new Setting.DoubleSetting(name(), "", "General", initial, min, max, unit());
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public float get() {
        if (setting == null) {
            return initial;
        }
        return Math.max(min, Math.min(max, setting.get().floatValue()));
    }

    public int getInt() {
        return Math.round(get());
    }

    public void set(float value) {
        if (setting != null) {
            setting.set((double) Math.max(min, Math.min(max, value)));
        }
    }

    public float[] value() {
        return new float[]{get()};
    }

    public float min() {
        return min;
    }

    public float max() {
        return max;
    }

    public String formatted() {
        return String.format(Locale.ROOT, "%." + decimals() + "f", get());
    }
}
