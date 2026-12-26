package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dusk.optics.VisualTrio;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Aspect module: scales the computed camera FOV by
 * (base override / options FOV) so sprint/zoom/death effects, which are
 * applied proportionally inside calculateFov, are preserved.
 */
@Mixin(Camera.class)
public abstract class AspectFovMixin {

    @Shadow
    private boolean isPanoramicMode;

    @ModifyReturnValue(method = "calculateFov", at = @At("RETURN"))
    private float eradicate$aspect(float original, float partialTicks) {
        if (isPanoramicMode) {
            return original;
        }
        int base = VisualTrio.aspectBaseFov();
        if (base < 0) {
            return original;
        }
        int optionsFov = Minecraft.getInstance().options.fov().get();
        if (optionsFov <= 0) {
            return original;
        }
        return original * base / optionsFov;
    }
}
