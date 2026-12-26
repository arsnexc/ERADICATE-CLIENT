package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;

/**
 * Keeps mining the block you look at, like holding left click, until the
 * module is turned off. Pauses while a menu is open and releases the
 * attack key on disable.
 */
public final class AutoMine extends Module {

    public AutoMine() {
        super("Auto Mine",
                "Keeps mining the block you look at, like holding left click, until you turn the module off. Pauses while a menu is open.",
                Category.DONUT);
    }

    @Override
    public void onTick() {
        if (mc.player != null && mc.gui.screen() == null) {
            mc.options.keyAttack.setDown(true);
        }
    }

    @Override
    public void onDisable() {
        if (mc.options != null) {
            mc.options.keyAttack.setDown(false);
        }
    }
}
