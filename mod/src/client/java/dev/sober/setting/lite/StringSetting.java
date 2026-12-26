package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

import java.util.List;

/**
 * Lite text: delegates to a shared text setting once built; before that it
 * answers with the initial value. {@link #hint(String)} is the placeholder
 * shown in the field, {@link #presets(List)} the quick-pick values.
 */
public final class StringSetting extends LiteSetting {

    private final String initial;
    private dev.sober.setting.StringSetting setting;
    private String hint = "";
    private List<String> presets = List.of();

    public StringSetting(String name, String initial) {
        super(name);
        this.initial = initial;
    }

    public StringSetting hint(String hint) {
        this.hint = hint;
        return this;
    }

    public StringSetting presets(List<String> presets) {
        this.presets = presets;
        return this;
    }

    public List<String> presets() {
        return presets;
    }

    @Override
    protected Setting<?> create() {
        setting = new dev.sober.setting.StringSetting(name(), hint, initial);
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public String get() {
        return setting != null ? setting.get() : initial;
    }

    public String getValue() {
        return get();
    }

    public void set(String value) {
        if (setting != null && value != null) {
            setting.set(value);
        }
    }
}
