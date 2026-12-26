package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

/**
 * Lite boolean: delegates to a shared {@code BoolSetting} once built; before
 * that it answers with the initial value.
 */
public final class BooleanSetting extends LiteSetting {

    private final boolean initial;
    private dev.sober.setting.BoolSetting setting;

    public BooleanSetting(String name, boolean initial) {
        super(name);
        this.initial = initial;
    }

    @Override
    protected Setting<?> create() {
        setting = new dev.sober.setting.BoolSetting(name(), "", initial);
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public boolean get() {
        return setting != null ? setting.get() : initial;
    }

    public void set(boolean value) {
        if (setting != null) {
            setting.set(value);
        }
    }

    public void toggle() {
        set(!get());
    }
}
