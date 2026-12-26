package io.eradicate.client.mixin;

import dev.sober.modules.Jesus;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyReturnValue;

/**
 * Powder snow walking for Jesus: the local player stands on powder snow
 * when the module's Powder Snow setting is on.
 */
@Mixin(LivingEntity.class)
public abstract class JesusPowderSnowMixin {

    @ModifyReturnValue(method = "canStandOnPowderSnow", at = @At("RETURN"))
    private static boolean eradicate$jesusPowderSnow(boolean original, Entity entity) {
        if (original) {
            return true;
        }
        Jesus active = Jesus.active;
        return active != null
                && entity == Minecraft.getInstance().player
                && active.canWalkOnPowderSnow();
    }
}
