package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

/**
 * Lite keybind: a GLFW key code, delegated to a shared key setting once built
 * (bound to the code at build time, like the original). Until built it
 * answers with the initial code.
 */
public final class KeySetting extends LiteSetting {

    private final int initial;
    private dev.sober.setting.KeySetting setting;

    public KeySetting(String name, int initialKeyCode) {
        super(name);
        this.initial = initialKeyCode;
    }

    @Override
    protected Setting<?> create() {
        setting = new dev.sober.setting.KeySetting(name(), "", () -> null);
        setting.bind(initial);
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public int value() {
        if (setting == null) {
            return initial;
        }
        Integer value = setting.get();
        return value != null ? value : initial;
    }

    public void setValue(int keyCode) {
        if (setting != null) {
            setting.bind(keyCode);
        }
    }
}
