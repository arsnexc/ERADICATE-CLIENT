package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dusk.PlayerTools;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Lets Fake Roles preview a role beside your own name in the Tab list. */
@Mixin(PlayerTabOverlay.class)
public abstract class TabRoleMixin {

    @ModifyReturnValue(method = "getNameForDisplay", at = @At("RETURN"))
    private Component eradicate$previewRole(Component original, PlayerInfo info) {
        return PlayerTools.label(info, original);
    }
}
