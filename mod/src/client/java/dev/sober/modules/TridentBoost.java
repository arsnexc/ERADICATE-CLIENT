package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;

/**
 * Boosts you when using riptide with a trident: the riptide velocity is
 * multiplied by the Boost factor. The original applies this in the riptide
 * hook ({@link #riptideMultiplier()} / {@link #allowOutOfWater()}); here the
 * launch is scaled on the tick the spin attack starts.
 */
public final class TridentBoost extends Module {

    public static TridentBoost active;

    private final NumberSetting boost;
    private final BooleanSetting outOfWater;
    private boolean wasSpinning;

    public TridentBoost() {
        super("Trident Boost", "Boosts you when using riptide with a trident.", Category.MOVEMENT);
        boost = addSetting("boost", new NumberSetting("Boost", 2.0f, 0.1f, 10.0f).step(0.1f));
        outOfWater = addSetting("out-of-water", new BooleanSetting("Out Of Water", true));
    }

    @Override
    public void onEnable() {
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
        wasSpinning = false;
    }

    public static double riptideMultiplier() {
        return active != null && active.isEnabled() ? active.boost.get() : 1.0;
    }

    public static boolean allowOutOfWater() {
        return active != null && active.isEnabled() && active.outOfWater.get();
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        boolean spinning = mc.player.isAutoSpinAttack();
        if (spinning && !wasSpinning) {
            if (outOfWater.get() || mc.player.isInWater()) {
                mc.player.setDeltaMovement(mc.player.getDeltaMovement().scale(boost.get()));
            }
        }
        wasSpinning = spinning;
    }
}
