package dev.sober.setting;

import io.eradicate.client.module.Setting;

import java.util.function.BooleanSupplier;

/** Original {@code BoolSetting(name, description, default)} on the shared setting model. */
public class BoolSetting extends Setting.BooleanSetting {

    public BoolSetting(String name, String description, boolean def) {
        super(name, description, "", def);
    }

    public void toggle() {
        set(!get());
    }

    public BoolSetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }

    @Override
    public void set(Boolean value) {
        super.set(value);
        fireChanged();
    }
}
