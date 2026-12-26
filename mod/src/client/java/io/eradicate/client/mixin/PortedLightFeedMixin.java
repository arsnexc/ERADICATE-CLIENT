package io.eradicate.client.mixin;

import dev.sober.util.LightLeak;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Feeds every server light-update packet into {@link LightLeak} so
 * SusChunks can compare real light against seed-predicted terrain.
 */
@Mixin(ClientPacketListener.class)
public abstract class PortedLightFeedMixin {

    @Inject(method = "handleLightUpdatePacket", at = @At("TAIL"))
    private void eradicate$onLightRects(ClientboundLightUpdatePacket packet, CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null) {
            return;
        }
        LightLeak.update(packet.getX(), packet.getZ(), packet.getLightData(),
                client.level.getMinSectionY());
    }
}
