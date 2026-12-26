package io.eradicate.client.mixin;

import dev.sober.util.netherite.NetheriteChunkTracker;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Feeds applied chunk/block packets to the Netherite Finder tracker. */
@Mixin(ClientPacketListener.class)
public abstract class ChunkPacketMixin {

    @Inject(method = "handleLevelChunkWithLight", at = @At("RETURN"))
    private void eradicate$onChunk(ClientboundLevelChunkWithLightPacket packet, CallbackInfo ci) {
        NetheriteChunkTracker.onPacketApplied(packet);
    }

    @Inject(method = "handleBlockUpdate", at = @At("RETURN"))
    private void eradicate$onBlock(ClientboundBlockUpdatePacket packet, CallbackInfo ci) {
        NetheriteChunkTracker.onPacketApplied(packet);
    }

    @Inject(method = "handleChunkBlocksUpdate", at = @At("RETURN"))
    private void eradicate$onSection(ClientboundSectionBlocksUpdatePacket packet, CallbackInfo ci) {
        NetheriteChunkTracker.onPacketApplied(packet);
    }
}
