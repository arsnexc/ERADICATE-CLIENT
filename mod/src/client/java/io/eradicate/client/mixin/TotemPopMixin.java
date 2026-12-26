package io.eradicate.client.mixin;

import dusk.optics.VisualTrio;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TotemParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Tiny Totem: scales totem pop particles to the configured percentage. */
@Mixin(TotemParticle.class)
public abstract class TotemPopMixin {

    @Shadow
    protected float quadSize;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void eradicate$scale(ClientLevel level, double x, double y, double z,
                                 double xa, double ya, double za, SpriteSet sprites,
                                 CallbackInfo ci) {
        float scale = VisualTrio.tinyScale();
        if (scale != 1.0f) {
            quadSize *= scale;
        }
    }
}
