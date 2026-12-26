package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import net.minecraft.world.entity.player.Player;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Adjusts player targeting margins: expands the interaction box used when
 * targeting/attacking other players by the configured amount, and can
 * render that expansion.
 */
public final class HitBoxModule extends SoberModule {

    private final NumberOption expansion;
    private final BoolSetting renderExpansion;

    public HitBoxModule() {
        super("Hit Box", "Adjust player targeting margins");
        group("Options");
        expansion = number("Expansion", 0.0, 2.0, 0.5, 0.05);
        renderExpansion = flag("Render expansion", true);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void margin(Action action) {
        if (action.entity instanceof Player) {
            ((CallbackInfoReturnable<Float>) action.callback)
                    .setReturnValue((float) expansion.getDoubleValue());
        }
    }

    public double getRenderExpansion() {
        return renderExpansion.get() ? expansion.getDoubleValue() : 0.0;
    }
}
