package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dusk.Dusk;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Custom Glint finishes: the vanilla glint render types are rebuilt with
 * the selected finish texture (cached per texture id + kind).
 */
@Mixin(RenderTypes.class)
public abstract class GlintTypesMixin {

    @Unique
    private static final Map<String, RenderType> ERADICATE$GLINT_TYPES = new ConcurrentHashMap<>();

    @ModifyReturnValue(method = "glint", at = @At("RETURN"))
    private static RenderType eradicate$glint(RenderType original) {
        return eradicate$custom(original, "item", TextureTransform.GLINT_TEXTURING, false, false);
    }

    @ModifyReturnValue(method = "glintTranslucent", at = @At("RETURN"))
    private static RenderType eradicate$glintTranslucent(RenderType original) {
        return eradicate$custom(original, "item_translucent", TextureTransform.GLINT_TEXTURING, false, true);
    }

    @ModifyReturnValue(method = "entityGlint", at = @At("RETURN"))
    private static RenderType eradicate$entityGlint(RenderType original) {
        return eradicate$custom(original, "entity", TextureTransform.ENTITY_GLINT_TEXTURING, false, false);
    }

    @ModifyReturnValue(method = "armorEntityGlint", at = @At("RETURN"))
    private static RenderType eradicate$armorGlint(RenderType original) {
        return eradicate$custom(original, "armor", TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING, true, false);
    }

    @Unique
    private static RenderType eradicate$custom(RenderType original, String kind,
                                               TextureTransform transform, boolean armorLayering,
                                               boolean translucent) {
        Identifier texture = Dusk.glintTexture();
        if (texture == null) {
            return original;
        }
        String key = kind + "|" + texture;
        return ERADICATE$GLINT_TYPES.computeIfAbsent(key, ignored -> {
            RenderSetup.RenderSetupBuilder builder = RenderSetup.builder(RenderPipelines.GLINT)
                    .withTexture("Sampler0", texture)
                    .setTextureTransform(transform);
            if (armorLayering) {
                builder.setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING);
            }
            if (translucent) {
                builder.setOutputTarget(OutputTarget.ITEM_ENTITY_TARGET);
            }
            return RenderType.create("eradicate_glint_" + kind, builder.createRenderSetup());
        });
    }
}
