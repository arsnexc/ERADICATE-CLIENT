package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;
import io.eradicate.client.module.ModuleManager;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Fly your boat through blocks and entities: while riding, the boat's
 * collisions are disabled and it is driven by your movement input at the
 * configured speeds (slower inside blocks), with jump/sprint as up/down
 * and a constant fall speed otherwise. Conflicts with Boatfly.
 */
public final class BoatNoclip extends Module {

    public static BoatNoclip active;

    private final NumberSetting speed;
    private final NumberSetting speedInsideBlocks;
    private final NumberSetting verticalSpeed;
    private final NumberSetting fallSpeed;
    private AbstractBoat noclipBoat;

    public BoatNoclip() {
        super("Boat Noclip", "Fly your boat through blocks and entities.", Category.MOVEMENT);
        speed = addSetting("speed", new NumberSetting("Speed", 10.0f, 0.0f, 50.0f).step(0.5f));
        speedInsideBlocks = addSetting("speed-inside-blocks", new NumberSetting("Speed Inside Blocks", 5.0f, 0.0f, 50.0f).step(0.5f));
        verticalSpeed = addSetting("vertical-speed", new NumberSetting("Vertical Speed", 6.0f, 0.0f, 20.0f).step(0.5f));
        fallSpeed = addSetting("fall-speed", new NumberSetting("Fall Speed", 0.0f, 0.0f, 10.0f).step(0.1f));
    }

    @Override
    public void onEnable() {
        if (ModuleManager.byId("boatfly") != null) {
            ModuleManager.byId("boatfly").setEnabled(false);
        }
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
        releaseBoat();
    }

    private void releaseBoat() {
        if (noclipBoat != null) {
            noclipBoat.noPhysics = false;
        }
        noclipBoat = null;
    }

    @Override
    public void onTick() {
        if (noclipBoat != null && (mc.player == null || mc.player.getVehicle() != noclipBoat)) {
            releaseBoat();
        }
        if (mc.player != null && mc.player.getVehicle() instanceof AbstractBoat boat) {
            boat.setDeltaMovement(boatMovement(boat, mc.player));
        }
    }

    /** The noclip velocity for this boat this tick, from the rider's input. */
    public Vec3 boatMovement(AbstractBoat boat, net.minecraft.world.entity.player.Player player) {
        if (noclipBoat != boat) {
            releaseBoat();
            noclipBoat = boat;
        }
        boat.noPhysics = true;
        double chosenSpeed = isInsideBlock(boat, player) ? speedInsideBlocks.get() : speed.get();
        Vec3 horizontal = horizontalVelocity(player, chosenSpeed);
        double y = 0.0;
        if (mc.options.keyJump.isDown()) {
            y += verticalSpeed.get() / 20.0;
        }
        if (mc.options.keySprint.isDown()) {
            y -= verticalSpeed.get() / 20.0;
        } else {
            y -= fallSpeed.get() / 20.0;
        }
        return new Vec3(horizontal.x, y, horizontal.z);
    }

    private static Vec3 horizontalVelocity(net.minecraft.world.entity.player.Player player, double speed) {
        float yaw = player.getYRot();
        Vec3 forward = Vec3.directionFromRotation(0.0f, yaw);
        Vec3 left = Vec3.directionFromRotation(0.0f, yaw + 90.0f);
        double x = 0.0;
        double z = 0.0;
        boolean fb = false;
        boolean strafe = false;
        var mcInst = net.minecraft.client.Minecraft.getInstance();
        if (mcInst.options.keyUp.isDown()) {
            x += forward.x / 20.0 * speed;
            z += forward.z / 20.0 * speed;
            fb = true;
        }
        if (mcInst.options.keyDown.isDown()) {
            x -= forward.x / 20.0 * speed;
            z -= forward.z / 20.0 * speed;
            fb = true;
        }
        if (mcInst.options.keyLeft.isDown()) {
            x += left.x / 20.0 * speed;
            z += left.z / 20.0 * speed;
            strafe = true;
        }
        if (mcInst.options.keyRight.isDown()) {
            x -= left.x / 20.0 * speed;
            z -= left.z / 20.0 * speed;
            strafe = true;
        }
        if (fb && strafe) {
            double diagonal = 1.0 / Math.sqrt(2.0);
            x *= diagonal;
            z *= diagonal;
        }
        return new Vec3(x, 0.0, z);
    }

    private static boolean isInsideBlock(AbstractBoat boat, net.minecraft.world.entity.player.Player player) {
        if (mc.level == null) {
            return false;
        }
        AABB box = boat.getBoundingBox().move(0.0, 0.05, 0.0).inflate(0.5, 0.0, 0.5);
        BlockPos min = BlockPos.containing(box.minX, box.minY, box.minZ);
        BlockPos max = BlockPos.containing(box.maxX, box.maxY, box.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            BlockState state = mc.level.getBlockState(pos);
            if (state.isAir()) {
                continue;
            }
            VoxelShape shape = state.getCollisionShape(mc.level, pos, CollisionContext.of(boat));
            if (shape.isEmpty()) {
                continue;
            }
            if (box.intersects(shape.bounds().move(pos.getX(), pos.getY(), pos.getZ()))) {
                return true;
            }
        }
        for (Entity entity : mc.level.getEntities(boat, box)) {
            if (entity == player || entity.getVehicle() == boat || boat.getVehicle() == entity) {
                continue;
            }
            if (!entity.onGround() || !entity.getBoundingBox().intersects(box)) {
                continue;
            }
            return true;
        }
        return false;
    }
}
