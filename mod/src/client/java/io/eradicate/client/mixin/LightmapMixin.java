package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dusk.Fullbright;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Applies Fullbright's minimum-light lift to the vanilla light curve. */
@Mixin(Lightmap.class)
public abstract class LightmapMixin {

    @ModifyReturnValue(method = "getBrightness", at = @At("RETURN"))
    private static float eradicate$fullbright(float original, DimensionType dimensionType, int level) {
        return Fullbright.lift(original);
    }
}
