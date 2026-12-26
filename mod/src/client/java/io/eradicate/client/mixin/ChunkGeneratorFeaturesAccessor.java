package io.eradicate.client.mixin;

import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;
import java.util.function.Supplier;

/** Exposes the chunk generator's per-step feature table (for the amethyst geode index). */
@Mixin(ChunkGenerator.class)
public interface ChunkGeneratorFeaturesAccessor {

    @Accessor("featuresPerStep")
    Supplier<List<FeatureSorter.StepFeatureData>> eradicate$featuresPerStep();
}
