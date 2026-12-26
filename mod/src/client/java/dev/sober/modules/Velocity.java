package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import net.minecraft.world.phys.Vec3;

/**
 * Takes away the knockback you get from hits and explosions: the horizontal
 * and vertical components of knockback are scaled by the percentages.
 * The original applies this in the knockback/explosion hooks
 * ({@link #onKnockback} / {@link #onExplosion}); here a fresh-hurt edge in
 * the tick scales the applied velocity the same way.
 */
public final class Velocity extends Module {

    private static Velocity instance;

    private final IntSetting horizontal;
    private final IntSetting vertical;
    private final BoolSetting explosions;
    private int lastHurtTime;

    public Velocity() {
        super("Velocity", "Takes away the knockback you get from hits and explosions.", Category.MOVEMENT);
        horizontal = add(new IntSetting("Horizontal", "How much of the sideways knockback you still take, in percent.", 0, 0, 100));
        vertical = add(new IntSetting("Vertical", "How much of the upward knockback you still take, in percent.", 0, 0, 100));
        explosions = add(new BoolSetting("Explosions", "Also takes away the push of explosions.", true));
        instance = this;
    }

    private static Velocity active() {
        if (instance == null || !instance.isEnabled() || mc.player == null) {
            return null;
        }
        return instance;
    }

    /** Scales a knockback velocity for the local player by the percentages. */
    public static void onKnockback(int entityId, Vec3 velocity) {
        Velocity self = active();
        if (self == null || entityId != mc.player.getId()) {
            return;
        }
        double h = self.horizontal.intValue() / 100.0;
        double v = self.vertical.intValue() / 100.0;
        mc.player.setDeltaMovement(velocity.x * h, velocity.y * v, velocity.z * h);
    }

    /** Scales only the explosion-added part of a velocity change. */
    public static Vec3 onExplosion(Vec3 before, Vec3 after) {
        Velocity self = active();
        if (self == null || !self.explosions.get()) {
            return after;
        }
        double h = self.horizontal.intValue() / 100.0;
        double v = self.vertical.intValue() / 100.0;
        Vec3 delta = after.subtract(before);
        return before.add(delta.x * h, delta.y * v, delta.z * h);
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            lastHurtTime = 0;
            return;
        }
        int hurt = mc.player.hurtTime;
        if (hurt >= 10 && lastHurtTime < 10) {
            Vec3 velocity = mc.player.getDeltaMovement();
            double h = horizontal.intValue() / 100.0;
            double v = vertical.intValue() / 100.0;
            mc.player.setDeltaMovement(velocity.x * h, velocity.y * v, velocity.z * h);
        }
        lastHurtTime = hurt;
    }

    @Override
    public String getInfoString() {
        return horizontal.intValue() + "%/" + vertical.intValue() + "%";
    }
}
