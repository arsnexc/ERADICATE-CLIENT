package io.eradicate.client.mixin;

import dusk.optics.VisualTrio;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Custom Fire: suppresses the vanilla fire block model while the module
 * shapes its own flame quads (the module requests a chunk remesh on
 * toggle/change so this takes effect immediately).
 */
@Mixin(ModelBlockRenderer.class)
public abstract class FireHideMixin {

    @Inject(method = "tesselateBlock", at = @At("HEAD"), cancellable = true)
    private void eradicate$hideFire(BlockQuadOutput output, float x, float y, float z,
                                    BlockAndTintGetter level, BlockPos pos, BlockState state,
                                    BlockStateModel model, long seed, CallbackInfo ci) {
        if (VisualTrio.suppressFireBlock(state.getBlock())) {
            ci.cancel();
        }
    }
}
