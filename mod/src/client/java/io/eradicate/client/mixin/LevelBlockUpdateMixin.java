package io.eradicate.client.mixin;

import dusk.cord.FieldKit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Feeds block changes to the Activity Inspector. */
@Mixin(Level.class)
public abstract class LevelBlockUpdateMixin {

    @Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;"
            + "Lnet/minecraft/world/level/block/state/BlockState;II)Z",
            at = @At("HEAD"))
    private void eradicate$onBlockSet(BlockPos pos, BlockState state, int flags,
                                      int recursionLimit, CallbackInfo ci) {
        Level level = (Level) (Object) this;
        BlockState old = level.getBlockState(pos);
        if (old != state) {
            FieldKit.change(pos, old, state);
        }
    }
}
