package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.KeySetting;
import io.eradicate.client.module.ModuleManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.Vec3;

/**
 * Fly with a boat. WASD flies, holding the height key (sprint by default)
 * and looking up/down changes height, optional up/down keys override,
 * jump (exit key) gets you out. With Phase on, the boat ignores blocks
 * entirely. Drives the vehicle directly each tick (the original hooks
 * entity movement; servers that check vehicle movement may pull you back).
 */
public final class Boatfly extends Module {

    private final IntSetting speed;
    private final IntSetting verticalSpeed;
    private final BoolSetting phase;
    private final BoolSetting turn;
    private final BoolSetting allVehicles;
    private final KeySetting forwardKey;
    private final KeySetting backKey;
    private final KeySetting leftKey;
    private final KeySetting rightKey;
    private final KeySetting heightKey;
    private final KeySetting upKey;
    private final KeySetting downKey;
    private final KeySetting exitKey;

    private static Entity phased;

    public Boatfly() {
        super("Boatfly", "Fly with a boat. WASD moves, hold the sprint key (Ctrl) and look up or down to change height, jump (Space) gets you out. All keys can be changed in the settings. Servers that do not allow flying can kick you after a few seconds in the air.", Category.MOVEMENT);
        speed = add(new IntSetting("Speed", "Horizontal flying speed, in blocks per second.", 20, 1, 100));
        verticalSpeed = add(new IntSetting("Vertical Speed", "How fast you rise or sink with the height key, the up key or the down key, in blocks per second.", 10, 1, 60));
        phase = add(new BoolSetting("Phase", "Flies through blocks with the boat. Only works on servers that do not check vehicle movement, otherwise the boat gets pulled back.", false));
        turn = add(new BoolSetting("Face Look Direction", "Turns the boat to where you are looking.", true));
        allVehicles = add(new BoolSetting("All Vehicles", "Also flies with horses, pigs, striders and other rideable mobs, not only boats.", false));
        forwardKey = add(new KeySetting("Forward Key", "Flies forward. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.keyUp));
        backKey = add(new KeySetting("Back Key", "Flies backwards. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.keyDown));
        leftKey = add(new KeySetting("Left Key", "Flies to the left. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.keyLeft));
        rightKey = add(new KeySetting("Right Key", "Flies to the right. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.keyRight));
        heightKey = add(new KeySetting("Height Key", "Hold it and look up to rise or look down to sink. Default is your sprint key (Ctrl).", () -> mc.options.keySprint));
        upKey = add(new KeySetting("Up Key", "Optional key that always rises while held. Right click removes it.", () -> null));
        downKey = add(new KeySetting("Down Key", "Optional key that always sinks while held. Right click removes it.", () -> null));
        exitKey = add(new KeySetting("Exit Key", "Gets you out of the boat. Default is your jump key (Space).", () -> mc.options.keyJump));
    }

    private static Boatfly instance() {
        var module = ModuleManager.byId("boatfly");
        return module instanceof Boatfly boatfly ? boatfly : null;
    }

    public static boolean controlling() {
        if (mc.player == null || mc.player.getVehicle() == null) {
            return false;
        }
        Boatfly inst = instance();
        if (inst == null || !inst.isEnabled()) {
            return false;
        }
        return mc.player.getVehicle() instanceof AbstractBoat || inst.allVehicles.get();
    }

    public static boolean exitPressed() {
        Boatfly inst = instance();
        return inst != null && inst.exitKey.isPressed();
    }

    public static boolean phasing() {
        return phased != null && mc.player != null && phased == mc.player.getVehicle();
    }

    private void release(boolean force) {
        if (phased == null) {
            return;
        }
        if (!force && phase.get() && phasing()) {
            return;
        }
        phased.noPhysics = false;
        phased = null;
    }

    @Override
    public void onTick() {
        release(false);
        if (mc.player == null || mc.level == null) {
            return;
        }
        Entity vehicle = mc.player.getVehicle();
        if (vehicle == null) {
            return;
        }
        if (!(vehicle instanceof AbstractBoat) && !allVehicles.get()) {
            return;
        }
        move(vehicle);
    }

    @Override
    public void onDisable() {
        release(true);
    }

    private void move(Entity vehicle) {
        double vertical = 0.0;
        if (heightKey.isPressed()) {
            double sine = Math.sin(Math.toRadians(mc.player.getXRot()));
            if (Math.abs(sine) > 0.15) {
                vertical = -sine;
            }
        }
        boolean up = upKey.isPressed();
        boolean down = downKey.isPressed();
        if (up != down) {
            vertical = up ? 1.0 : -1.0;
        }
        Vec3 velocity = horizontal(mc.player.getYRot(), speed.intValue() / 20.0)
                .add(0.0, vertical * (verticalSpeed.intValue() / 20.0), 0.0);
        if (turn.get()) {
            vehicle.setYRot(mc.player.getYRot());
        }
        if (phase.get()) {
            vehicle.noPhysics = true;
            phased = vehicle;
            vehicle.setPos(vehicle.getX() + velocity.x, vehicle.getY() + velocity.y, vehicle.getZ() + velocity.z);
        } else {
            vehicle.setDeltaMovement(velocity);
        }
    }

    private Vec3 horizontal(float yaw, double speed) {
        double forward = 0.0;
        double strafe = 0.0;
        if (forwardKey.isPressed()) {
            forward += 1.0;
        }
        if (backKey.isPressed()) {
            forward -= 1.0;
        }
        if (leftKey.isPressed()) {
            strafe += 1.0;
        }
        if (rightKey.isPressed()) {
            strafe -= 1.0;
        }
        if (forward == 0.0 && strafe == 0.0) {
            return Vec3.ZERO;
        }
        double length = Math.sqrt(forward * forward + strafe * strafe);
        forward /= length;
        strafe /= length;
        double radians = Math.toRadians(yaw);
        double sin = Math.sin(radians);
        double cos = Math.cos(radians);
        return new Vec3((-sin) * forward * speed + cos * strafe * speed, 0.0,
                cos * forward * speed + sin * strafe * speed);
    }

    @Override
    public String getInfoString() {
        return phase.get() ? "Phase" : speed.intValue() + " bps";
    }
}
