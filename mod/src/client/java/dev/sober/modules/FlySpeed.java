package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import net.minecraft.world.phys.Vec3;

/**
 * Fly faster with an elytra and in creative mode: creative flight speed is
 * scaled by a percentage (restored to the 0.05 default afterwards), and
 * gliding pushes you toward the top speed along your look direction with
 * the given acceleration.
 */
public final class FlySpeed extends Module {

    private static final float DEFAULT_FLY_SPEED = 0.05f;

    private final BoolSetting elytra;
    private final IntSetting elytraSpeed;
    private final IntSetting acceleration;
    private final BoolSetting holdForward;
    private final BoolSetting creative;
    private final IntSetting creativeSpeed;
    private boolean changedFlySpeed;

    public FlySpeed() {
        super("Fly Speed", "Fly faster with an elytra and in creative mode.", Category.MOVEMENT);
        group("Elytra");
        elytra = add(new BoolSetting("Elytra Boost", "Pushes you forward while gliding with an elytra.", true));
        elytraSpeed = add(new IntSetting("Elytra Speed", "Top speed while gliding, in blocks per second.", 45, 15, 150));
        elytraSpeed.visible(() -> elytra.get());
        acceleration = add(new IntSetting("Acceleration", "How fast you reach the top speed.", 6, 1, 30));
        acceleration.visible(() -> elytra.get());
        holdForward = add(new BoolSetting("Hold Forward", "Only boosts while you hold the forward key.", true));
        holdForward.visible(() -> elytra.get());
        group("Creative");
        creative = add(new BoolSetting("Creative Flight", "Faster flying in creative and spectator mode.", true));
        creativeSpeed = add(new IntSetting("Creative Speed", "Creative flying speed in percent.", 250, 100, 1000));
        creativeSpeed.visible(() -> creative.get());
    }

    @Override
    public void onDisable() {
        restoreFlySpeed();
    }

    @Override
    public void onGameLeft() {
        changedFlySpeed = false;
    }

    private void restoreFlySpeed() {
        if (!changedFlySpeed || mc.player == null) {
            return;
        }
        mc.player.getAbilities().setFlyingSpeed(DEFAULT_FLY_SPEED);
        changedFlySpeed = false;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null) {
            return;
        }
        var abilities = mc.player.getAbilities();
        if (creative.get() && abilities.mayfly) {
            abilities.setFlyingSpeed(DEFAULT_FLY_SPEED * creativeSpeed.intValue() / 100.0f);
            changedFlySpeed = true;
        } else {
            restoreFlySpeed();
        }

        if (!elytra.get() || !mc.player.isFallFlying()) {
            return;
        }
        if (holdForward.get() && !mc.options.keyUp.isDown()) {
            return;
        }
        Vec3 velocity = mc.player.getDeltaMovement();
        double topSpeed = elytraSpeed.intValue() / 20.0;
        if (velocity.length() >= topSpeed) {
            return;
        }
        Vec3 boosted = velocity.add(mc.player.getLookAngle().scale(acceleration.intValue() / 100.0));
        if (boosted.length() > topSpeed) {
            boosted = boosted.normalize().scale(topSpeed);
        }
        mc.player.setDeltaMovement(boosted);
    }
}
