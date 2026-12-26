package io.eradicate.client.mixin;

import dusk.cord.FieldKit;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Feeds block-entity data packets to the Block Entity Debug lens. */
@Mixin(ClientPacketListener.class)
public abstract class BlockEntityPacketMixin {

    @Inject(method = "handleBlockEntityData", at = @At("HEAD"))
    private void eradicate$onBlockEntityData(ClientboundBlockEntityDataPacket packet,
                                             CallbackInfo ci) {
        FieldKit.update(packet, (ClientPacketListener) (Object) this);
    }
}
