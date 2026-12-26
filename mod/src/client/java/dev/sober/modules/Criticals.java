package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

/**
 * Every hit on the ground lands as a critical hit: just before attacking a
 * living entity, spoof the position slightly up and back down so the server
 * sees a falling hit. The original hooks the attack call directly; here the
 * attack-key edge against the crosshair entity triggers the same packets.
 */
public final class Criticals extends Module {

    private boolean wasAttackDown;

    public Criticals() {
        super("Criticals", "Every hit on the ground lands as a critical hit.", Category.MOVEMENT);
    }

    /** Spoofs the up/down position pair that makes a grounded hit critical. */
    public static void beforeAttack(Entity target) {
        if (!(target instanceof LivingEntity)) {
            return;
        }
        var player = mc.player;
        if (player == null || mc.getConnection() == null) {
            return;
        }
        if (!player.onGround() || player.isInWater() || player.isInLava()
                || player.hasEffect(MobEffects.BLINDNESS) || player.isFallFlying()) {
            return;
        }
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y + 0.0625, z, false, player.horizontalCollision));
        mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y, z, false, player.horizontalCollision));
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null) {
            return;
        }
        boolean down = mc.options.keyAttack.isDown();
        if (down && !wasAttackDown && mc.gui.screen() == null
                && mc.hitResult instanceof EntityHitResult hit) {
            beforeAttack(hit.getEntity());
        }
        wasAttackDown = down;
    }
}
