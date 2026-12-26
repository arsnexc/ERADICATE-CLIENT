package io.eradicate.client.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Accessors for the block-breaking state SpeedMine drives: current destroy
 * position/progress and the between-blocks delay counter.
 */
@Mixin(MultiPlayerGameMode.class)
public interface SpeedMineAccessor {

    @Accessor("destroyProgress")
    float eradicate$getDestroyProgress();

    @Accessor("destroyProgress")
    void eradicate$setDestroyProgress(float progress);

    @Accessor("destroyPos")
    BlockPos eradicate$getDestroyPos();

    @Accessor("destroyDelay")
    void eradicate$setDestroyDelay(int delay);
}
