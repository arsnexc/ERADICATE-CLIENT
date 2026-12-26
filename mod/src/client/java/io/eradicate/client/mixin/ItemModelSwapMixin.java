package io.eradicate.client.mixin;

import dusk.Dusk;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Dusk reskins: when a totem, ender pearl or sword model id is swapped for
 * a generated {@code eradicate:item/...} reskin, resolve that model
 * instead of the vanilla one.
 */
@Mixin(ItemModelResolver.class)
public abstract class ItemModelSwapMixin {

    @Shadow
    private ClientItem.Properties getItemProperties(Identifier modelId) {
        throw new AssertionError();
    }

    @Shadow
    private ItemModel getItemModel(Identifier modelId) {
        throw new AssertionError();
    }

    @Inject(method = "appendItemLayers", at = @At("HEAD"), cancellable = true)
    private void eradicate$swap(ItemStackRenderState output, ItemStack item,
                                ItemDisplayContext displayContext, Level level, ItemOwner owner,
                                int seed, CallbackInfo ci) {
        Identifier modelId = item.get(DataComponents.ITEM_MODEL);
        Identifier swapped = Dusk.swapItemModel(modelId);
        if (swapped == null || swapped == modelId) {
            return;
        }
        output.setOversizedInGui(this.getItemProperties(swapped).oversizedInGui());
        this.getItemModel(swapped).update(output, item, (ItemModelResolver) (Object) this, displayContext,
                level instanceof ClientLevel clientLevel ? clientLevel : null, owner, seed);
        ci.cancel();
    }
}
