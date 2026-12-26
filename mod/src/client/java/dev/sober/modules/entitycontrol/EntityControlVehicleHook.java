package dev.sober.modules.entitycontrol;

import dev.sober.modules.BoatNoclip;
import dev.sober.modules.EntityControl;
import dev.sober.modules.EntitySpeed;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MovementType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.Vec3;

/**
 * Shared vehicle-movement logic: decides the final movement delta for the
 * local player's vehicle combining BoatNoclip (boats), EntitySpeed
 * (horizontal drive) and EntityControl (yaw lock). The original applies
 * this from an entity-move hook; the ported modules also drive their
 * vehicles from their own ticks, and this stays available for that hook.
 */
public final class EntityControlVehicleHook {

    private static final double DIAGONAL = 1.0 / Math.sqrt(2.0);
    static boolean anyActive;

    private EntityControlVehicleHook() {
    }

    public static void refresh() {
        anyActive = EntityControl.active != null
                || EntitySpeed.active != null
                || BoatNoclip.active != null;
    }

    public static Vec3 onEntityMove(Entity entity, MovementType type, Vec3 delta) {
        if (type != MovementType.SELF) {
            return delta;
        }
        if (entity.getControllingPassenger() == null) {
            return delta;
        }
        Player player = Minecraft.getInstance().player;
        if (player == null || player.getVehicle() != entity
                || entity.getFirstPassenger() != player) {
            return delta;
        }
        Vec3 current = entity.getDeltaMovement();
        if (BoatNoclip.active != null && entity instanceof AbstractBoat boat) {
            Vec3 result = BoatNoclip.active.boatMovement(boat, player);
            entity.setYRot(player.getYRot());
            if (delta == current) {
                entity.setDeltaMovement(result);
            }
            return result;
        }
        double x = current.x;
        double y = current.y;
        double z = current.z;
        boolean changed = false;
        EntitySpeed speed = EntitySpeed.active;
        if (speed != null && speed.appliesTo(entity)) {
            Vec3 horizontal = horizontalVelocity(player, speed.horizontalSpeed());
            x = horizontal.x;
            z = horizontal.z;
            changed = true;
        }
        EntityControl control = EntityControl.active;
        if (control != null && control.locksYaw(entity)) {
            entity.setYRot(player.getYRot());
        }
        if (!changed) {
            return delta;
        }
        Vec3 result = new Vec3(x, y, z);
        if (delta == current) {
            entity.setDeltaMovement(result);
        }
        return result;
    }

    public static boolean locksBoatTurning(AbstractBoat boat) {
        if (!anyActive || boat.getControllingPassenger() == null) {
            return false;
        }
        if (BoatNoclip.active != null) {
            return true;
        }
        EntityControl control = EntityControl.active;
        return control != null && control.locksYaw(boat);
    }

    public static Vec3 horizontalVelocity(Player player, double speed) {
        float yaw = player.getYRot();
        Vec3 forwardVec = Vec3.directionFromRotation(0.0f, yaw);
        Vec3 rightVec = Vec3.directionFromRotation(0.0f, yaw + 90.0f);
        var options = Minecraft.getInstance().options;
        double x = 0.0;
        double z = 0.0;
        boolean fb = false;
        boolean strafe = false;
        if (options.keyUp.isDown()) {
            x += forwardVec.x / 20.0 * speed;
            z += forwardVec.z / 20.0 * speed;
            fb = true;
        }
        if (options.keyDown.isDown()) {
            x -= forwardVec.x / 20.0 * speed;
            z -= forwardVec.z / 20.0 * speed;
            fb = true;
        }
        if (options.keyLeft.isDown()) {
            x += rightVec.x / 20.0 * speed;
            z += rightVec.z / 20.0 * speed;
            strafe = true;
        }
        if (options.keyRight.isDown()) {
            x -= rightVec.x / 20.0 * speed;
            z -= rightVec.z / 20.0 * speed;
            strafe = true;
        }
        if (fb && strafe) {
            x *= DIAGONAL;
            z *= DIAGONAL;
        }
        return new Vec3(x, 0.0, z);
    }
}
