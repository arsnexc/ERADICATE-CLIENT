package io.eradicate.client.mixin;

import dusk.Dance;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies the live emote dance to the humanoid model after vanilla posing,
 * mirroring the original client's setupAnim hook. Non-fatal if the target
 * signature differs (see eradicate.mixins.json): dances then simply do not
 * animate.
 */
@Mixin(HumanoidModel.class)
public abstract class DancePoseMixin {

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;)V", at = @At("TAIL"))
    private void eradicate$applyDance(LivingEntityRenderState state, CallbackInfo ci) {
        Dance.pose((HumanoidModel<?>) (Object) this, state);
    }
}
