package io.eradicate.client.mixin;

import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.GameRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the game render state (Plates camera matrices). */
@Mixin(GameRenderer.class)
public interface GameRenderStateAccessor {

    @Accessor("gameRenderState")
    GameRenderState eradicate$getGameRenderState();
}
