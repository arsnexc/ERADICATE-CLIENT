package dev.sober.gui;

import io.eradicate.client.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;

/**
 * GUI click sounds. The original plays sampled packs (Glass / Glide / Pulse /
 * Silk) selected in the Click GUI settings; this port plays the matching
 * vanilla UI click, gated by the Open/Close and volume settings, so changing
 * the sound pack still previews a click.
 */
public final class UiSounds {

    private UiSounds() {
    }

    public static void open() {
        play("openSound");
    }

    public static void preview() {
        play(null);
    }

    private static void play(String toggleLabel) {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.player == null) {
            return;
        }
        if (ModuleManager.byId("click-gui") instanceof MenuOptions menu) {
            if (toggleLabel != null && !menu.openSound.get()) {
                return;
            }
            if (menu.volume.intValue() <= 0) {
                return;
            }
        }
        mc.player.playSound(SoundEvents.UI_BUTTON_CLICK.value(), 1.0F, 1.0F);
    }
}
