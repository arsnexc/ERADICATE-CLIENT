package io.eradicate.client;

import com.mojang.blaze3d.platform.InputConstants;
import io.eradicate.client.config.ConfigManager;
import io.eradicate.client.gui.EradiGuiScreen;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/**
 * Registers and dispatches the keys the mod owns: Right Shift opens/closes
 * the ClickGUI, and one mapping per module toggles it. Polled once per
 * client tick (the pattern that works while a screen is open).
 */
public final class KeybindManager {

    private static KeyMapping openGuiKey;

    private KeybindManager() {
    }

    public static void registerOpenKey() {
        openGuiKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.eradicate.open_gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                ModuleManager.KEY_CATEGORY));
    }

    /** Polls every registered keybind for clicks. Must run once per client tick. */
    public static void onClientTick(Minecraft client) {
        if (openGuiKey != null) {
            while (openGuiKey.consumeClick()) {
                if (client.gui.screen() instanceof EradiGuiScreen) {
                    client.gui.setScreen(null);
                } else if (client.gui.screen() == null) {
                    client.gui.setScreen(new EradiGuiScreen());
                }
            }
        }

        for (ClientModule module : ModuleManager.modules()) {
            KeyMapping mapping = module.getKeyMapping();
            if (mapping == null) {
                continue;
            }
            boolean toggled = false;
            while (mapping.consumeClick()) {
                toggled = true;
            }
            if (toggled) {
                module.toggle();
                ConfigManager.save();
            }
        }
    }
}
