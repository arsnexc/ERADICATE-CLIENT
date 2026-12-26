package io.eradicate.client.mixin;

import dev.sober.modules.Jesus;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyReturnValue;

/**
 * Lets Jesus solidify the liquid surface: every block collision shape is
 * offered to {@link Jesus#collisionShape} while it is active.
 */
@Mixin(BlockState.class)
public abstract class JesusCollisionMixin {

    @ModifyReturnValue(method = "getCollisionShape", at = @At("RETURN"))
    private VoxelShape eradicate$jesusShape(VoxelShape original, BlockGetter level, BlockPos pos, CollisionContext context) {
        Jesus active = Jesus.active;
        if (active == null) {
            return original;
        }
        return active.collisionShape(level, (BlockState) (Object) this, pos, original);
    }
}
