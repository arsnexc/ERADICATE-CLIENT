package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * Makes you go faster horizontally when riding entities. The original hooks
 * vehicle movement through EntityControlVehicleHook; here the ridden
 * entity's horizontal velocity is driven along the rider's input direction.
 */
public final class EntitySpeed extends Module {

    public static EntitySpeed active;

    private final NumberSetting horizontalSpeed;
    private final BooleanSetting onlyOnGround;
    private final BooleanSetting inWater;

    public EntitySpeed() {
        super("Entity Speed", "Makes you go faster horizontally when riding entities.", Category.MOVEMENT);
        horizontalSpeed = addSetting("horizontal-speed", new NumberSetting("Horizontal Speed", 10.0f, 0.0f, 50.0f).step(0.5f));
        onlyOnGround = addSetting("only-on-ground", new BooleanSetting("Only On Ground", false));
        inWater = addSetting("in-water", new BooleanSetting("In Water", true));
    }

    @Override
    public void onEnable() {
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
    }

    public boolean appliesTo(Entity entity) {
        if (onlyOnGround.get() && !entity.onGround()) {
            return false;
        }
        return inWater.get() || !entity.isInWater();
    }

    public double horizontalSpeed() {
        return horizontalSpeed.get();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null) {
            return;
        }
        Entity vehicle = mc.player.getVehicle();
        if (vehicle == null || !appliesTo(vehicle)) {
            return;
        }
        double forward = (mc.options.keyUp.isDown() ? 1 : 0) - (mc.options.keyDown.isDown() ? 1 : 0);
        double strafe = (mc.options.keyLeft.isDown() ? 1 : 0) - (mc.options.keyRight.isDown() ? 1 : 0);
        if (forward == 0 && strafe == 0) {
            return;
        }
        float yaw = mc.player.getYRot() * ((float) Math.PI / 180.0f);
        double sin = Math.sin(yaw);
        double cos = Math.cos(yaw);
        double wx = forward * -sin + strafe * cos;
        double wz = forward * cos + strafe * -sin;
        double len = Math.hypot(wx, wz);
        if (len < 1e-6) {
            return;
        }
        double speed = horizontalSpeed() / 20.0;
        Vec3 velocity = vehicle.getDeltaMovement();
        vehicle.setDeltaMovement(wx / len * speed, velocity.y, wz / len * speed);
    }
}
