package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

/**
 * You take no fall damage: while falling fast (and not flying, creative,
 * spectator-free or on the ground), spoof an on-ground move packet so the
 * server resets the fall distance every tick.
 */
public class NoFall extends Module {

    public NoFall() {
        super("No Fall", "You take no fall damage.", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.getConnection() == null) {
            return;
        }
        var player = mc.player;
        if (player.getAbilities().flying || player.isSpectator() || player.isCreative()
                || player.onGround() || player.isFallFlying()) {
            return;
        }
        if (player.fallDistance <= 2.0 || player.getDeltaMovement().y >= 0.0) {
            return;
        }
        mc.getConnection().send(new ServerboundMovePlayerPacket.StatusOnly(true, player.horizontalCollision));
    }
}
