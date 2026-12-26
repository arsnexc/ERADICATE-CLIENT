package io.eradicate.client.mixin;

import dusk.optics.VisualTrio;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** VisualTrio Particles / Custom Fire No Smoke: drop filtered particles at spawn. */
@Mixin(ClientLevel.class)
public abstract class ParticleFilterMixin {

    @Inject(method = "addParticle", at = @At("HEAD"), cancellable = true)
    private void eradicate$filter(ParticleOptions options, double x, double y, double z,
                                  double vx, double vy, double vz, CallbackInfo ci) {
        if (VisualTrio.hideParticle(options.getType())) {
            ci.cancel();
        }
    }
}
