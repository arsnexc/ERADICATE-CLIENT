package io.eradicate.client.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the client's block-state prediction handler (for probe packet sequences). */
@Mixin(ClientLevel.class)
public interface BlockStatePredictionAccessor {

    @Accessor("blockStatePredictionHandler")
    BlockStatePredictionHandler eradicate$getPredictionHandler();
}
