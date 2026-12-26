package io.eradicate.client.mixin;

import dev.sober.modules.Jesus;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Marks when the local player is carried by a bubble column so Jesus can
 * boost the rise while jump is held.
 */
@Mixin(Entity.class)
public abstract class JesusEntityMixin {

    @Inject(method = "handleBubbleColumn", at = @At("HEAD"))
    private void eradicate$jesusBubbleColumn(CallbackInfo ci) {
        Jesus active = Jesus.active;
        if (active != null && (Entity) (Object) this == Minecraft.getInstance().player) {
            active.markInBubbleColumn();
        }
    }
}
