package io.eradicate.client.mixin;

import dev.sober.modules.FakeStats;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Marks the sidebar-render window so FakeStats can patch entry components. */
@Mixin(Hud.class)
public abstract class HudSidebarMixin {

    @Inject(method = "displayScoreboardSidebar", at = @At("HEAD"))
    private void eradicate$beginSidebar(GuiGraphicsExtractor graphics, Objective objective,
                                        CallbackInfo ci) {
        FakeStats.beginSidebar();
    }

    @Inject(method = "displayScoreboardSidebar", at = @At("TAIL"))
    private void eradicate$endSidebar(GuiGraphicsExtractor graphics, Objective objective,
                                      CallbackInfo ci) {
        FakeStats.endSidebar();
    }
}
