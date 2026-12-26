package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import dusk.Cameras;
import net.minecraft.client.CameraType;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/**
 * Fly the camera freely while your player stays where it is. The camera
 * hooks (CameraMixin / EntityLookMixin / KeyboardInputMixin) freeze the
 * player's own input, route mouse look into {@link #turn}, and place the
 * camera at {@link #update()}'s returned position each frame. The speed is
 * adjustable live with the mouse wheel.
 */
public final class Freecam extends Module {

    private static final KeyInput SNEAKING = new KeyInput(false, false, false, false, false, true, false);
    private static final KeyInput EMPTY = new KeyInput(false, false, false, false, false, false, false);

    private final NumberSetting speed;
    private final BooleanSetting scrollSpeed;
    private final BooleanSetting lookDirection;
    private final NumberSetting smoothness;
    private final BooleanSetting showAll;
    private final BooleanSetting sneak;
    private final BooleanSetting hands;

    private Vec3 pos = Vec3.ZERO;
    private Vec3 velocity = Vec3.ZERO;
    private float yaw;
    private float pitch;
    private long lastFrame;
    private long enabledAt;
    private CameraType previous;

    public Freecam() {
        super("Freecam", "Fly the camera freely while your player stays where it is.", Category.BASE_FINDING);
        speed = addSetting(new NumberSetting("Speed", 20.0f, 1.0f, 200.0f));
        scrollSpeed = addSetting(new BooleanSetting("Scroll Speed", true));
        lookDirection = addSetting(new BooleanSetting("Fly Where You Look", false));
        smoothness = addSetting(new NumberSetting("Smoothness", 0.0f, 0.0f, 10.0f));
        showAll = addSetting(new BooleanSetting("Show All Chunks", true));
        sneak = addSetting(new BooleanSetting("Sneak", true));
        hands = addSetting(new BooleanSetting("Show Hands", true));
    }

    @Override
    public void onEnable() {
        Cameras.exclusive(this);
        if (mc.player == null) {
            setEnabledSilently(false);
            return;
        }
        pos = mc.player.getEyePosition();
        velocity = Vec3.ZERO;
        lastFrame = 0L;
        enabledAt = System.nanoTime();
        yaw = mc.player.getYRot();
        pitch = mc.player.getXRot();
        previous = mc.options.getCameraType();
        mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
    }

    @Override
    public void onDisable() {
        if (previous != null) {
            mc.options.setCameraType(previous);
        }
        previous = null;
    }

    @Override
    public void onGameLeft() {
        setEnabled(false);
    }

    /** Advances the free camera by the frame delta and returns its position. */
    public Vec3 update() {
        long now = System.nanoTime();
        double dt = lastFrame == 0L ? 0.0 : Math.min(0.1, (now - lastFrame) / 1.0e9);
        lastFrame = now;
        Vec3 desired = Vec3.ZERO;
        if (mc.gui.screen() == null) {
            double forward = axis(mc.options.keyUp.isDown(), mc.options.keyDown.isDown());
            double strafe = axis(mc.options.keyLeft.isDown(), mc.options.keyRight.isDown());
            double vertical = axis(mc.options.keyJump.isDown(), mc.options.keyShift.isDown());
            double yawRad = Math.toRadians(yaw);
            double sin = Math.sin(yawRad);
            double cos = Math.cos(yawRad);
            Vec3 move;
            if (lookDirection.get()) {
                double pitchRad = Math.toRadians(pitch);
                double cp = Math.cos(pitchRad);
                move = new Vec3(
                        -sin * cp * forward + cos * strafe,
                        -Math.sin(pitchRad) * forward + vertical,
                        cos * cp * forward + sin * strafe);
            } else {
                move = new Vec3(-sin * forward + cos * strafe, vertical, cos * forward + sin * strafe);
            }
            if (move.length() > 1.0) {
                move = move.normalize();
            }
            double blocksPerSecond = speed.get();
            if (mc.options.keySprint.isDown()) {
                blocksPerSecond *= 2.0;
            }
            desired = move.scale(blocksPerSecond);
        }
        if (smoothness.get() == 0.0f) {
            velocity = desired;
        } else {
            double rate = 30.0 / smoothness.get();
            velocity = velocity.add(desired.subtract(velocity).scale(1.0 - Math.exp(-rate * dt)));
            if (desired.length() == 0.0 && velocity.length() < 0.0001) {
                velocity = Vec3.ZERO;
            }
        }
        pos = pos.add(velocity.scale(dt));
        return pos;
    }

    private static double axis(boolean positive, boolean negative) {
        return (positive ? 1.0 : 0.0) - (negative ? 1.0 : 0.0);
    }

    /** Routes a mouse-look delta into the free camera's own yaw/pitch. */
    public void turn(double dx, double dy) {
        yaw += (float) dx * 0.15f;
        pitch = Mth.clamp(pitch + (float) dy * 0.15f, -90.0f, 90.0f);
    }

    /** Mouse-wheel speed adjustment; returns true if the event was consumed. */
    public boolean scroll(double notches) {
        if (!scrollSpeed.get()) {
            return false;
        }
        float next = speed.get() + (float) Math.signum(notches);
        speed.set(Math.max(1.0f, Math.min(200.0f, next)));
        return true;
    }

    /** 0..1 ease-in used by the HUD hint shown when freecam engages. */
    public float hint() {
        if (!isActive()) {
            return 0.0f;
        }
        float t = Math.min(1.0f, (System.nanoTime() - enabledAt) / 1.0e9f / 0.2f);
        float inv = 1.0f - t;
        return 1.0f - inv * inv * inv;
    }

    /** Input forced on the player while the camera flies (sneak-only or empty). */
    public KeyInput frozenInput() {
        return sneak.get() ? SNEAKING : EMPTY;
    }

    /** Whether the held-item hands should stay rendered during freecam. */
    public boolean showsHands() {
        return isActive() && hands.get();
    }

    public float yaw() {
        return yaw;
    }

    public float pitch() {
        return pitch;
    }

    @Override
    public String getInfoString() {
        return String.valueOf((int) speed.get());
    }
}
