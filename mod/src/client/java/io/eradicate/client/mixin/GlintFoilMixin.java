package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dusk.Dusk;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.SpecialModelWrapper;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Custom Glint filtering: wraps the foil assignment in both item-model
 * wrappers so the module's apply mode (all / swords only / none, plus the
 * enchanted-only filter) decides whether the shimmer renders at all.
 */
@Mixin(CuboidItemModelWrapper.class)
public abstract class GlintFoilMixin {

    @Unique
    private static final String FOIL_TARGET =
            "Lnet/minecraft/client/renderer/item/ItemStackRenderState$LayerRenderState;"
                    + "setFoilType(Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V";

    @WrapOperation(method = "update", at = @At(value = "INVOKE", target = GlintFoilMixin.FOIL_TARGET))
    private void eradicate$cuboidFoil(ItemStackRenderState.LayerRenderState layer,
                                      ItemStackRenderState.FoilType foilType, Operation<Void> original,
                                      ItemStackRenderState output, ItemStack item,
                                      ItemModelResolver resolver, ItemDisplayContext displayContext,
                                      ClientLevel level, ItemOwner owner, int seed) {
        if (Dusk.glintAllowed(item)) {
            original.call(layer, foilType);
        }
    }
}

/** Special-model counterpart of {@link GlintFoilMixin}. */
@Mixin(SpecialModelWrapper.class)
abstract class GlintFoilSpecialMixin {

    @WrapOperation(method = "update", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/renderer/item/ItemStackRenderState$LayerRenderState;"
                    + "setFoilType(Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"))
    private void eradicate$specialFoil(ItemStackRenderState.LayerRenderState layer,
                                       ItemStackRenderState.FoilType foilType, Operation<Void> original,
                                       ItemStackRenderState output, ItemStack item,
                                       ItemModelResolver resolver, ItemDisplayContext displayContext,
                                       ClientLevel level, ItemOwner owner, int seed) {
        if (Dusk.glintAllowed(item)) {
            original.call(layer, foilType);
        }
    }
}
