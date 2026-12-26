package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

import java.util.ArrayList;
import java.util.List;

/**
 * Lite mode selector over a list of string labels. Once built it delegates to
 * a shared enum setting holding the selected label; before that (and whenever
 * the selection falls outside the mode list) it answers with the initial
 * mode. {@link #setModes(List)} swaps the available labels.
 */
public final class ModeSetting extends LiteSetting {

    private final String initial;
    private List<String> modes;
    private Choice setting;

    public ModeSetting(String name, String initial, String... modes) {
        super(name);
        this.initial = initial;
        this.modes = new ArrayList<>(List.of(modes));
    }

    /** The built GUI setting: a string-valued select that fires on change. */
    static final class Choice extends Setting.EnumSetting {
        Choice(String label, List<String> options, String def) {
            super(label, "", "General", def, options);
        }

        @Override
        public void set(String value) {
            super.set(value);
            fireChanged();
        }
    }

    @Override
    protected Setting<?> create() {
        String def = modes.contains(initial) ? initial : (modes.isEmpty() ? initial : modes.get(0));
        setting = new Choice(name(), modes, def);
        setting.setOnChanged(v -> notifyChanged());
        return setting;
    }

    public String get() {
        if (setting == null) {
            return initial;
        }
        String value = setting.get();
        return modes.contains(value) ? value : initial;
    }

    public String value() {
        return get();
    }

    public boolean is(String mode) {
        return get().equals(mode);
    }

    public void set(String mode) {
        if (setting != null && modes.contains(mode)) {
            setting.set(mode);
        }
    }

    public List<String> modes() {
        return modes;
    }

    public void setModes(List<String> modes) {
        this.modes = new ArrayList<>(modes);
        if (setting != null && !this.modes.contains(setting.get()) && !this.modes.isEmpty()) {
            setting.set(this.modes.get(0));
        }
    }
}
