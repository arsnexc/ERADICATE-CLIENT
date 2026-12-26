package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

/**
 * Lite keybind: a GLFW key code, delegated to a shared key setting once built
 * (bound to the code at build time, like the original). The code is tracked
 * here directly because the shared setting's value is only a display label —
 * the live binding sits on its KeyMapping.
 */
public final class KeySetting extends LiteSetting {

    private final int initial;
    private int bound;
    private dev.sober.setting.KeySetting setting;

    public KeySetting(String name, int initialKeyCode) {
        super(name);
        this.initial = initialKeyCode;
        this.bound = initialKeyCode;
    }

    @Override
    protected Setting<?> create() {
        setting = new dev.sober.setting.KeySetting(name(), "", () -> null);
        setting.bind(initial);
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public int value() {
        return bound;
    }

    public void setValue(int keyCode) {
        this.bound = keyCode;
        if (setting != null) {
            setting.bind(keyCode);
        }
    }
}
