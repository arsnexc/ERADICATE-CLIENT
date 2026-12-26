package io.eradicate.client.mixin;

import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import dusk.Cameras;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Routes the player's mouse-look deltas into the active camera module
 * instead of rotating the player (Freelook looks around the player;
 * Freecam turns its detached camera).
 */
@Mixin(Entity.class)
public abstract class EntityLookMixin {

    @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
    private void eradicate$cameraLook(double yawDelta, double pitchDelta, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if ((Object) this != mc.player) {
            return;
        }
        Freecam fly = Cameras.fly();
        if (fly.isActive()) {
            fly.turn(yawDelta, pitchDelta);
            ci.cancel();
            return;
        }
        Freelook look = Cameras.look();
        if (look.isActive()) {
            look.turn(yawDelta, pitchDelta);
            ci.cancel();
        }
    }
}
