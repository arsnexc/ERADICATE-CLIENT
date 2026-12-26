package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * Modifies your movement speed when moving on the ground, in two modes:
 * Vanilla drives the horizontal velocity straight from input at the Vanilla
 * Speed (blocks/sec), Strafe runs the classic stage-based strafe hop with
 * its own speed curve. The Timer setting scales a global timer multiplier
 * the original applies through its tick speedup hook; here the multiplier
 * is maintained but the game timer itself is untouched.
 */
public final class Speed extends Module {

    public static Speed active;
    public static float timerMultiplier = 1.0f;

    private final ModeSetting mode;
    private final NumberSetting vanillaSpeed;
    private final NumberSetting strafeSpeed;
    private final BooleanSetting speedLimit;
    private final NumberSetting timer;
    private final BooleanSetting inLiquids;
    private final BooleanSetting whenSneaking;
    private final BooleanSetting onlyOnGround;
    private SpeedMode currentMode;
    private boolean rubberband;

    public Speed() {
        super("speed-movement", "Speed", "Modifies your movement speed when moving on the ground.", Category.MOVEMENT);
        mode = addSetting("mode", new ModeSetting("Mode", "Vanilla", "Strafe", "Vanilla"));
        vanillaSpeed = addSetting("vanilla-speed", new NumberSetting("Vanilla Speed", 5.6f, 0.0f, 20.0f).step(0.1f));
        strafeSpeed = addSetting("strafe-speed", new NumberSetting("Strafe Speed", 1.6f, 0.0f, 3.0f).step(0.1f));
        speedLimit = addSetting("speed-limit", new BooleanSetting("Speed Limit", false));
        timer = addSetting("timer", new NumberSetting("Timer", 1.0f, 0.01f, 10.0f).step(0.01f));
        inLiquids = addSetting("in-liquids", new BooleanSetting("In Liquids", false));
        whenSneaking = addSetting("when-sneaking", new BooleanSetting("When Sneaking", false));
        onlyOnGround = addSetting("only-on-ground", new BooleanSetting("Only On Ground", false));
        vanillaSpeed.visibleWhen(() -> mode.is("Vanilla"));
        strafeSpeed.visibleWhen(() -> mode.is("Strafe"));
        speedLimit.visibleWhen(() -> mode.is("Strafe"));
        onlyOnGround.visibleWhen(() -> mode.is("Vanilla"));
        mode.onChange(() -> {
            if (currentMode != null) {
                currentMode.onDeactivate();
            }
            currentMode = createMode();
            currentMode.onActivate();
        });
        currentMode = createMode();
    }

    @Override
    public void onEnable() {
        currentMode = createMode();
        rubberband = false;
        active = this;
        currentMode.onActivate();
    }

    @Override
    public void onDisable() {
        active = null;
        timerMultiplier = 1.0f;
        currentMode.onDeactivate();
    }

    private SpeedMode createMode() {
        return mode.is("Strafe") ? new StrafeSpeedMode(this) : new VanillaSpeedMode(this);
    }

    @Override
    public void onTick() {
        if (rubberband) {
            rubberband = false;
            currentMode.onRubberband();
        }
        if (mc.player == null) {
            timerMultiplier = 1.0f;
            return;
        }
        if (stopSpeed(mc.player)) {
            timerMultiplier = 1.0f;
            return;
        }
        onSelfMove(mc.player, mc.player.getDeltaMovement());
    }

    /** Marks a teleport-rubberband so the mode resets next tick. */
    public void notifyRubberband() {
        rubberband = true;
    }

    /** Applies the timer multiplier and the mode's move shaping for this tick. */
    public Vec3 onSelfMove(Player player, Vec3 velocity) {
        if (player != mc.player || stopSpeed(player)) {
            return velocity;
        }
        timerMultiplier = timer.get() != 1.0f && isMoving(player) ? timer.get() : 1.0f;
        currentMode.onTick(player);
        Vec3 out = currentMode.onMove(player, velocity);
        if (out != velocity && velocity.equals(player.getDeltaMovement())) {
            player.setDeltaMovement(out);
        }
        return out;
    }

    private boolean stopSpeed(Player player) {
        if (player.isFallFlying() || player.hasEffect(MobEffects.BLINDNESS) || player.getVehicle() != null) {
            return true;
        }
        if (!whenSneaking.get() && player.isShiftKeyDown()) {
            return true;
        }
        if (onlyOnGround.get() && mode.is("Vanilla") && !player.onGround()) {
            return true;
        }
        return !inLiquids.get() && (player.isInWater() || player.isInLava());
    }

    static boolean isMoving(Player player) {
        return mc.options != null && (mc.options.keyUp.isDown() || mc.options.keyDown.isDown()
                || mc.options.keyLeft.isDown() || mc.options.keyRight.isDown());
    }

    double vanillaSpeed() {
        return vanillaSpeed.get();
    }

    double strafeSpeed() {
        return strafeSpeed.get();
    }

    boolean speedLimit() {
        return speedLimit.get();
    }

    // ------------------------------------------------------------------ modes

    abstract static class SpeedMode {
        private static final double BASE_SPEED = 0.2873;

        protected final Speed settings;
        protected int stage;
        protected double distance;
        protected double speed;

        protected SpeedMode(Speed settings) {
            this.settings = settings;
            reset();
        }

        void onTick(Player player) {
        }

        Vec3 onMove(Player player, Vec3 velocity) {
            return velocity;
        }

        void onRubberband() {
            reset();
        }

        void onActivate() {
        }

        void onDeactivate() {
        }

        protected double getDefaultSpeed(Player player) {
            double value = BASE_SPEED;
            MobEffectInstance speedEffect = player.getEffect(MobEffects.SPEED);
            if (speedEffect != null) {
                value *= 1.0 + 0.2 * (speedEffect.getAmplifier() + 1);
            }
            MobEffectInstance slowness = player.getEffect(MobEffects.SLOWNESS);
            if (slowness != null) {
                value /= 1.0 + 0.2 * (slowness.getAmplifier() + 1);
            }
            return value;
        }

        protected void reset() {
            stage = 0;
            distance = 0.0;
            speed = BASE_SPEED;
        }

        protected double getHop(Player player, double hop) {
            MobEffectInstance jump = player.getEffect(MobEffects.JUMP_BOOST);
            if (jump != null) {
                hop += (jump.getAmplifier() + 1) * 0.1;
            }
            return hop;
        }
    }

    /** Vanilla mode: horizontal velocity straight from input at the set speed. */
    static final class VanillaSpeedMode extends SpeedMode {

        private static final double DIAGONAL = 1.0 / Math.sqrt(2.0);

        VanillaSpeedMode(Speed settings) {
            super(settings);
        }

        @Override
        Vec3 onMove(Player player, Vec3 velocity) {
            Vec3 horizontal = horizontalVelocity(player, settings.vanillaSpeed());
            double x = horizontal.x;
            double z = horizontal.z;
            MobEffectInstance speedEffect = player.getEffect(MobEffects.SPEED);
            if (speedEffect != null) {
                double factor = (speedEffect.getAmplifier() + 1) * 0.205;
                x += x * factor;
                z += z * factor;
            }
            return new Vec3(x, velocity.y, z);
        }

        private static Vec3 horizontalVelocity(Player player, double speed) {
            float yaw = player.getYRot();
            Vec3 forward = Vec3.directionFromRotation(0.0f, yaw);
            Vec3 left = Vec3.directionFromRotation(0.0f, yaw + 90.0f);
            double x = 0.0;
            double z = 0.0;
            boolean fb = false;
            boolean strafe = false;
            var options = MinecraftOptions();
            if (options.keyUp.isDown()) {
                x += forward.x / 20.0 * speed;
                z += forward.z / 20.0 * speed;
                fb = true;
            }
            if (options.keyDown.isDown()) {
                x -= forward.x / 20.0 * speed;
                z -= forward.z / 20.0 * speed;
                fb = true;
            }
            if (options.keyLeft.isDown()) {
                x += left.x / 20.0 * speed;
                z += left.z / 20.0 * speed;
                strafe = true;
            }
            if (options.keyRight.isDown()) {
                x -= left.x / 20.0 * speed;
                z -= left.z / 20.0 * speed;
                strafe = true;
            }
            if (fb && strafe) {
                x *= DIAGONAL;
                z *= DIAGONAL;
            }
            return new Vec3(x, 0.0, z);
        }

        private static net.minecraft.client.Options MinecraftOptions() {
            return net.minecraft.client.Minecraft.getInstance().options;
        }
    }

    /** Strafe mode: stage-based hop speed with timer-based speed limiting. */
    static final class StrafeSpeedMode extends SpeedMode {

        private long timer;
        private double lastX;
        private double lastZ;

        StrafeSpeedMode(Speed settings) {
            super(settings);
            timer = 0L;
        }

        @Override
        Vec3 onMove(Player player, Vec3 velocity) {
            boolean moving = Speed.isMoving(player);
            double y = velocity.y;
            switch (stage) {
                case 0 -> {
                    if (moving) {
                        speed = 1.18 * getDefaultSpeed(player) - 0.01;
                        stage = 1;
                    }
                }
                case 1 -> {
                    if (moving && player.onGround()) {
                        y = getHop(player, 0.40123128);
                        speed *= settings.strafeSpeed();
                        stage = 2;
                    }
                }
                case 2 -> {
                    speed = distance - 0.76 * distance - getDefaultSpeed(player);
                    stage = 3;
                }
                default -> {
                    if (player.horizontalCollision || !player.onGround() || stage <= 0) {
                        stage = 0;
                    }
                    speed = distance - distance / 159.0;
                }
            }
            speed = Math.max(speed, getDefaultSpeed(player));
            if (settings.speedLimit()) {
                long now = System.currentTimeMillis();
                if (now - timer > 2500) {
                    timer = now;
                    speed = Math.min(speed, 0.44);
                }
            }
            double[] strafe = transformStrafe(player, speed);
            if (strafe.length < 2) {
                strafe = new double[]{velocity.x, velocity.z};
            }
            return new Vec3(strafe[0], y, strafe[1]);
        }

        private static double[] transformStrafe(Player player, double speed) {
            var options = net.minecraft.client.Minecraft.getInstance().options;
            float strafeSign = Math.signum((options.keyLeft.isDown() ? 1 : 0) - (options.keyRight.isDown() ? 1 : 0));
            float forwardSign = Math.signum((options.keyUp.isDown() ? 1 : 0) - (options.keyDown.isDown() ? 1 : 0));
            if (strafeSign == 0 && forwardSign == 0) {
                return new double[0];
            }
            float yaw = player.getYRot();
            float turn = 90.0f * forwardSign;
            if (strafeSign != 0) {
                turn *= strafeSign * 0.5f;
            }
            yaw -= turn;
            if (strafeSign < 0) {
                yaw -= 180.0f;
            }
            double radians = Math.toRadians(yaw);
            return new double[]{-Math.sin(radians) * speed, Math.cos(radians) * speed};
        }

        @Override
        void onTick(Player player) {
            double dx = player.getX() - lastX;
            double dz = player.getZ() - lastZ;
            distance = Math.sqrt(dx * dx + dz * dz);
            lastX = player.getX();
            lastZ = player.getZ();
        }
    }
}
