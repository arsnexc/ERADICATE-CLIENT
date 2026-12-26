package io.eradicate.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Quaternionf;
import dev.sober.render.Render3D;
import io.eradicate.client.module.ModuleManager;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Dispatches the ported modules' world-space render hooks once per frame at
 * the end of level rendering, mirroring the original client's render event.
 * The pose stack carries the camera rotation only; vertices are emitted
 * camera-relative.
 */
@Mixin(LevelRenderer.class)
public abstract class LevelRenderMixin {

    @Inject(method = "renderLevel", at = @At("TAIL"))
    private void eradicate$renderModules(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || mc.gameRenderer == null) {
            return;
        }
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null) {
            return;
        }
        PoseStack pose = new PoseStack();
        pose.mulPose(new Quaternionf(camera.rotation()).conjugate());
        Render3D render3D = new Render3D(pose, camera.position(), mc.renderBuffers().bufferSource());
        try {
            ModuleManager.renderAll(render3D);
        } finally {
            render3D.flush();
        }
    }
}
