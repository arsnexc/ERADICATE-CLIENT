package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * Lets you fly, two ways: Abilities mode grants vanilla flight (mayfly +
 * flying, custom fly speed) and ignores server ability packets that would
 * revoke it; Velocity mode zeroes the fly flag and drives vertical velocity
 * from the jump/sneak keys at the Speed setting. Freecam interplay from the
 * original (suppressed vertical input while freecamming) is not ported.
 */
public final class Fly extends Module {

    public static Fly active;

    private static final float VANILLA_FLYING_SPEED = 0.05f;

    private final ModeSetting mode;
    private final NumberSetting speed;
    private final BooleanSetting verticalSpeedMatch;
    private final BooleanSetting noSneak;

    public Fly() {
        super("Fly", "Lets you fly.", Category.MOVEMENT);
        mode = addSetting("fly-mode", new ModeSetting("Mode", "Abilities", "Abilities", "Velocity"));
        speed = addSetting("fly-speed", new NumberSetting("Speed", 0.1f, 0.0f, 10.0f).step(0.05f));
        verticalSpeedMatch = addSetting("vertical-speed-match", new BooleanSetting("Vertical Speed Match", false));
        noSneak = addSetting("no-sneak", new BooleanSetting("No Sneak", false));
        noSneak.visibleWhen(() -> mode.is("Velocity"));
        mode.onChange(() -> {
            if (isEnabled() && mc.player != null) {
                abilitiesOff(mc.player);
            }
        });
    }

    @Override
    public void onEnable() {
        if (mc.player == null) {
            setEnabled(false);
            return;
        }
        active = this;
        if (mode.is("Abilities") && !mc.player.isSpectator()) {
            var abilities = mc.player.getAbilities();
            abilities.flying = true;
            if (!abilities.instabuild) {
                abilities.mayfly = true;
            }
        }
    }

    @Override
    public void onDisable() {
        active = null;
        if (mc.player != null && mode.is("Abilities")) {
            abilitiesOff(mc.player);
        }
    }

    private static void abilitiesOff(Player player) {
        if (player.isSpectator()) {
            return;
        }
        var abilities = player.getAbilities();
        abilities.flying = false;
        abilities.setFlyingSpeed(VANILLA_FLYING_SPEED);
        if (!abilities.instabuild) {
            abilities.mayfly = false;
        }
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null) {
            return;
        }
        var player = mc.player;
        if (mode.is("Velocity")) {
            if (!player.isSpectator()) {
                player.getAbilities().flying = false;
            }
            Vec3 velocity = player.getDeltaMovement();
            double vertical = 0.0;
            if (mc.options.keyJump.isDown()) {
                vertical += speed.get();
            }
            if (mc.options.keyShift.isDown()) {
                vertical -= speed.get();
            }
            player.setDeltaMovement(velocity.x, vertical, velocity.z);
            if (noSneak.get()) {
                player.setShiftKeyDown(false);
            }
            return;
        }
        if (player.isSpectator()) {
            return;
        }
        var abilities = player.getAbilities();
        abilities.setFlyingSpeed(speed.get());
        abilities.flying = true;
        if (!abilities.instabuild) {
            abilities.mayfly = true;
        }
    }

    /** Speed used for off-ground movement in Velocity mode, or -1 when inactive. */
    public float getOffGroundSpeed(Player player) {
        if (isEnabled() && mode.is("Velocity") && player.isSprinting()) {
            return speed.get();
        }
        return -1.0f;
    }

    public boolean noSneak() {
        return isEnabled() && mode.is("Velocity") && noSneak.get();
    }

    public boolean suppressFlightVerticalInput() {
        return false;
    }
}
