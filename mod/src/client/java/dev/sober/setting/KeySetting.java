package dev.sober.setting;

import com.mojang.blaze3d.platform.InputConstants;
import io.eradicate.client.module.Setting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/**
 * Original {@code KeySetting(name, description, defaultKeyCode | fallback)}:
 * a per-module keybind as a setting. The live binding sits on a KeyMapping
 * (attached by the registrar, persisted by vanilla options); pressed state
 * is polled with {@link #isPressed()}, suppressed while a screen is open.
 */
public class KeySetting extends Setting.KeySetting {

    private final Supplier<KeyMapping> fallback;

    public KeySetting(String name, String description, int defaultKeyCode) {
        super(name, description, "", "", defaultKeyCode);
        this.fallback = null;
    }

    public KeySetting(String name, String description, Supplier<KeyMapping> fallback) {
        super(name, description, "", "", -1);
        this.fallback = fallback;
    }

    public boolean isPressed() {
        Minecraft client = Minecraft.getInstance();
        if (client.gui.screen() != null) {
            return false;
        }
        KeyMapping mapping = getKeyMapping();
        if (mapping != null) {
            return mapping.isDown();
        }
        if (fallback != null) {
            KeyMapping fallbackMapping = fallback.get();
            return fallbackMapping != null && fallbackMapping.isDown();
        }
        return false;
    }

    /** Binds a GLFW key code (-1 clears). Applied through the attached mapping. */
    public void bind(int glfwKeyCode) {
        KeyMapping mapping = getKeyMapping();
        if (mapping == null) {
            return;
        }
        mapping.setKey(glfwKeyCode < 0
                ? InputConstants.UNKNOWN
                : InputConstants.Type.KEYSYM.getOrCreate(glfwKeyCode));
        KeyMapping.resetMapping();
        Minecraft.getInstance().options.save();
    }

    public KeySetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }
}
