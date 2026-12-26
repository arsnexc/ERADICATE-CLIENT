package io.eradicate.client.mixin;

import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import dusk.Dusk;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Custom Sky: its "Minecraft Clouds" toggle hides the blocky cloud pass. */
@Mixin(LevelRenderer.class)
public abstract class SkyCloudsMixin {

    @Inject(method = "addCloudsPass", at = @At("HEAD"), cancellable = true)
    private void eradicate$clouds(FrameGraphBuilder frame, CloudStatus cloudStatus,
                                  Vec3 cameraPosition, long gameTime, float partialTicks,
                                  int cloudColor, float cloudHeight, int cloudRange,
                                  CallbackInfo ci) {
        if (Dusk.skyHideClouds()) {
            ci.cancel();
        }
    }
}
