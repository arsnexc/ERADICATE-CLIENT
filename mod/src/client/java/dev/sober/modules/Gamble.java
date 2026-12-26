package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.util.Util;

import java.net.URI;

/**
 * Opens DonutGlint in the browser. One-shot: enabling immediately turns
 * the module back off, and it never shows in the HUD list.
 */
public final class Gamble extends Module {

    public Gamble() {
        super("Gamble", "Ask to open DonutGlint in your browser.", Category.DONUT);
    }

    @Override
    public void onEnable() {
        setEnabledSilently(false);
        Util.getPlatform().openUri(URI.create("https://donutglint.com/"));
    }

    @Override
    public boolean showInHud() {
        return false;
    }
}
