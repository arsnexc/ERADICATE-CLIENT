package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dusk.Dusk;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Custom Skins: your own skin is replaced on this client only. */
@Mixin(AbstractClientPlayer.class)
public abstract class SkinMixin {

    @ModifyReturnValue(method = "getSkin", at = @At("RETURN"))
    private PlayerSkin eradicate$skin(PlayerSkin original) {
        AbstractClientPlayer self = (AbstractClientPlayer) (Object) this;
        if (self == Minecraft.getInstance().player) {
            PlayerSkin override = Dusk.skinOverride(self);
            if (override != null) {
                return override;
            }
        }
        return original;
    }
}
