package dev.sober.setting;

import io.eradicate.client.module.Setting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * Original {@code EnumSetting(name, description, defaultConstant)}: options
 * are the enum constants in declaration order, labelled by {@code toString()}
 * (what the GUI shows and what config stores), while {@link #getEnum()}
 * returns the live constant for module logic.
 */
public class EnumSetting<E extends Enum<E>> extends Setting.EnumSetting {

    private final E[] values;
    private E current;

    public EnumSetting(String name, String description, E def) {
        super(name, description, "", def.toString(), labelsOf(def));
        this.values = def.getDeclaringClass().getEnumConstants();
        this.current = def;
    }

    private static List<String> labelsOf(Enum<?> def) {
        List<String> labels = new ArrayList<>();
        for (Enum<?> constant : def.getDeclaringClass().getEnumConstants()) {
            labels.add(constant.toString());
        }
        return labels;
    }

    public E getEnum() {
        return current;
    }

    public E[] values() {
        return values;
    }

    public void setEnum(E value) {
        if (value != null) {
            set(value.toString());
        }
    }

    /** Original cycling entry point: forward=true moves to the next constant. */
    public void cycle(boolean forward) {
        cycle(forward ? 1 : -1);
    }

    @Override
    public void cycle(int dir) {
        super.cycle(dir);
        syncFromLabel();
        fireChanged();
    }

    @Override
    public void set(String value) {
        super.set(value);
        syncFromLabel();
        fireChanged();
    }

    private void syncFromLabel() {
        for (E constant : values) {
            if (constant.toString().equals(get())) {
                current = constant;
                return;
            }
        }
    }

    public dev.sober.setting.EnumSetting<E> visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }
}
