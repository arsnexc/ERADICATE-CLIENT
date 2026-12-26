package dev.sober.setting;

import io.eradicate.client.module.Setting;

import java.util.function.BooleanSupplier;

/** Original {@code StringSetting(name, description, default[, hidden])}. */
public class StringSetting extends Setting.TextSetting {

    private final boolean hidden;

    public StringSetting(String name, String description, String def) {
        this(name, description, def, false);
    }

    public StringSetting(String name, String description, String def, boolean hidden) {
        super(name, description, "", def, "", false);
        this.hidden = hidden;
    }

    public boolean isHidden() {
        return hidden;
    }

    public StringSetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }

    @Override
    public void set(String value) {
        super.set(value);
        fireChanged();
    }
}
