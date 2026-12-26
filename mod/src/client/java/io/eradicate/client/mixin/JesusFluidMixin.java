package io.eradicate.client.mixin;

import dev.sober.modules.Jesus;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyReturnValue;

/**
 * Lets Jesus stand on fluids: when active for the local player, fluid
 * standing follows the module's water/lava solidity rules.
 */
@Mixin(Entity.class)
public abstract class JesusFluidMixin {

    @ModifyReturnValue(method = "canStandOnFluid", at = @At("RETURN"))
    private boolean eradicate$jesusFluid(boolean original, Fluid fluid) {
        if (original) {
            return true;
        }
        Jesus active = Jesus.active;
        if (active == null || (Entity) (Object) this != Minecraft.getInstance().player) {
            return false;
        }
        return active.canWalkOnFluid(fluid);
    }
}
