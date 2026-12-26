package dev.sober.combat;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.EntityHitResult;

/**
 * Remove struck crystals locally: when your crosshair is on an end crystal
 * at attack-packet time, the crystal is discarded client-side so it never
 * renders blocking your view. The packet hook is approximated from tick.
 */
public final class CrystalOptimizerModule extends SoberModule {

    public CrystalOptimizerModule() {
        super("Crystal Optimizer", "Remove struck crystals locally");
    }

    @Override
    public void packet(Action action) {
        if (mc.hitResult instanceof EntityHitResult entityHit
                && entityHit.getEntity() instanceof EndCrystal crystal) {
            crystal.remove(Entity.RemovalReason.DISCARDED);
        }
    }

    @Override
    public void tick(Action action) {
        packet(action);
    }
}
