package dev.sober.setting;

import io.eradicate.client.module.Setting;

import java.awt.Color;
import java.util.function.BooleanSupplier;

/** Original {@code ColorSetting(name, description, java.awt.Color)} on the hex+alpha model. */
public class ColorSetting extends Setting.ColorSetting {

    public ColorSetting(String name, String description, Color def) {
        super(name, description, "", toHex(def), def == null ? 1.0 : def.getAlpha() / 255.0);
    }

    private static String toHex(Color color) {
        if (color == null) {
            return "#ffffff";
        }
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }

    public Color getColor() {
        return new Color(argb(), true);
    }

    public ColorSetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }

    @Override
    public void set(String value) {
        super.set(value);
        fireChanged();
    }
}
