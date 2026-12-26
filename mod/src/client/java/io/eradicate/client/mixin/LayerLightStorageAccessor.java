package io.eradicate.client.mixin;

import net.minecraft.world.level.lighting.DataLayerStorageMap;
import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the visible light-section storage (LightFinder). */
@Mixin(LayerLightSectionStorage.class)
public interface LayerLightStorageAccessor {

    @Accessor("visibleSectionData")
    DataLayerStorageMap<?> eradicate$getVisibleSectionData();
}
