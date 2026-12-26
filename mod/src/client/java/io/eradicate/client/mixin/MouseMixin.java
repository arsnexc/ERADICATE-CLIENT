package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import dusk.Cameras;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mouse handling for the camera modules: look deltas go to the active
 * module (freecam first, then freelook), and the scroll wheel adjusts
 * freecam speed / freelook distance instead of the vanilla hotbar zoom.
 */
@Mixin(MouseHandler.class)
public abstract class MouseMixin {

    @WrapOperation(
            method = "turnPlayer",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void eradicate$look(LocalPlayer player, double dx, double dy, Operation<Void> original) {
        Freecam fly = Cameras.fly();
        if (fly.isActive()) {
            fly.turn(dx, dy);
            return;
        }
        Freelook look = Cameras.look();
        if (look.isActive()) {
            look.turn(dx, dy);
            return;
        }
        original.call(player, dx, dy);
    }

    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void eradicate$scroll(long window, double horizontal, double vertical, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.screen() != null || mc.player == null || vertical == 0.0) {
            return;
        }
        Freecam fly = Cameras.fly();
        if (fly.isActive() && fly.scroll(vertical)) {
            ci.cancel();
            return;
        }
        Freelook look = Cameras.look();
        if (look.isActive()) {
            look.scroll(vertical);
            ci.cancel();
        }
    }
}
