package io.eradicate.client.mixin;

import dev.sober.modules.Freecam;
import dusk.Cameras;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * While Freecam flies the camera, the player's own input is frozen to the
 * module's forced input (sneak-only by default) so WASD drives the camera,
 * not the player.
 */
@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {



    @Inject(method = "tick", at = @At("TAIL"))
    private void eradicate$freezePlayer(CallbackInfo ci) {
        Freecam fly = Cameras.fly();
        if (fly.isActive()) {
            this.keyPresses = fly.frozenInput();
            this.moveVector = Vec2.ZERO;
        }
    }
}
