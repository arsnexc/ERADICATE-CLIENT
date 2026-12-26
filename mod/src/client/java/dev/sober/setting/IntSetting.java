package dev.sober.setting;

import io.eradicate.client.module.Setting;

import java.util.function.BooleanSupplier;

/** Original {@code IntSetting(name, description, default, min, max)} — unit step, clamped on write. */
public class IntSetting extends Setting.DoubleSetting {

    public IntSetting(String name, String description, int def, int min, int max) {
        super(name, description, "", def, min, max, 1.0);
    }

    public int intValue() {
        return get().intValue();
    }

    public IntSetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }

    @Override
    public void set(Double value) {
        super.set(value);
        fireChanged();
    }
}
