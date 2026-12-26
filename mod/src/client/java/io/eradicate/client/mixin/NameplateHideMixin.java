package io.eradicate.client.mixin;

import dusk.Plates;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Hides the vanilla nameplate for entities the Custom Name Tags module
 * draws its own plate for, so the two never stack.
 */
@Mixin(EntityRenderer.class)
public abstract class NameplateHideMixin {

    @Inject(method = "shouldShowName", at = @At("HEAD"), cancellable = true)
    private void eradicate$hidePlate(Entity entity, double distanceToCameraSq,
                                     CallbackInfoReturnable<Boolean> cir) {
        if (Plates.handles(entity)) {
            cir.setReturnValue(false);
        }
    }
}
