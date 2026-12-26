package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.ModeSetting;

/**
 * Sneaks for you. Vanilla mode holds the client sneak state; Packet mode is
 * meant to send sneak input without the pose — in this port both drive the
 * same sneak state (the original's mixin gates are preserved as
 * {@link #doPacket()} / {@link #doVanilla()}).
 */
public final class Sneak extends Module {

    private static Sneak active;

    private final ModeSetting mode;

    public Sneak() {
        super("Sneak", "Sneaks for you.", Category.MOVEMENT);
        mode = addSetting("mode", new ModeSetting("Mode", "Vanilla", "Packet", "Vanilla"));
    }

    @Override
    public void onEnable() {
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
        if (mc.player != null && !mc.options.keyShift.isDown()) {
            mc.player.setShiftKeyDown(false);
        }
    }

    public boolean doPacket() {
        return isEnabled() && mode.is("Packet") && !isFlying();
    }

    public boolean doVanilla() {
        return isEnabled() && mode.is("Vanilla") && !isFlying();
    }

    private static boolean isFlying() {
        return mc.player != null && mc.player.getAbilities().flying;
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        if (doVanilla() || doPacket()) {
            mc.player.setShiftKeyDown(true);
        }
    }
}
