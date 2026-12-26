package dev.sober.combat;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;

/**
 * Time jumps after combat hits: when the player who last hurt you (on the
 * ground, not on fire) lands a fresh hit this tick (hurtTime just started
 * counting down), you jump — the classic jump-reset.
 */
public final class AutoJumpResetModule extends SoberModule {

    public AutoJumpResetModule() {
        super("Auto Jump Reset", "Time jumps after combat hits");
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null) {
            return;
        }
        if (mc.gui.screen() instanceof Screen) {
            return;
        }
        if (mc.player.isBlocking() || mc.player.isUsingItem() || mc.player.isInWater()) {
            return;
        }
        if (!(mc.player.getLastHurtByMob() instanceof Player attacker)) {
            return;
        }
        if (!attacker.onGround()
                || attacker.hurtTime <= 0
                || attacker.hurtTime >= 10
                || attacker.hurtTime != attacker.maxHurtTime - 1
                || attacker.isOnFire()) {
            return;
        }
        mc.player.tryToStartFallFlying();
    }
}
