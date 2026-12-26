package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import dusk.Cameras;
import net.minecraft.client.CameraType;
import net.minecraft.util.Mth;

/**
 * Look around your player without turning. The camera orbits the player at
 * a configurable distance (mouse wheel to zoom), optionally gliding out of
 * your head when Freelook turns on and back in when it turns off. Mouse
 * look is routed here by the camera hooks instead of rotating the player.
 */
public final class Freelook extends Module {

    private static final double VANILLA_DISTANCE = 4.0;
    private static final double HEAD_THRESHOLD = 0.7;

    private final NumberSetting distanceSetting;
    private final BooleanSetting throughWalls;
    private final NumberSetting smoothness;
    private final BooleanSetting animation;

    private float yaw;
    private float pitch;
    private double shownDistance;
    private long lastFrame;
    private CameraType previous;
    private long enterAt;
    private double enterFrom;
    private boolean exiting;
    private long exitAt;
    private float exitYaw;
    private float exitPitch;
    private double exitFrom;

    public Freelook() {
        super("Freelook",
                "Look around your player without turning. The camera goes through walls and zooms with the mouse wheel.",
                Category.BASE_FINDING);
        distanceSetting = addSetting(new NumberSetting("Distance", 4.0f, 1.0f, 50.0f));
        throughWalls = addSetting(new BooleanSetting("Through Walls", true));
        smoothness = addSetting(new NumberSetting("Smoothness", 6.0f, 0.0f, 10.0f));
        animation = addSetting(new BooleanSetting("Animation", true));
    }

    @Override
    public void onEnable() {
        Cameras.exclusive(this);
        if (mc.player == null) {
            setEnabledSilently(false);
            return;
        }
        if (exiting) {
            exiting = false;
            enterFrom = shownDistance;
        } else {
            yaw = mc.player.getYRot();
            pitch = mc.player.getXRot();
            previous = mc.options.getCameraType();
            enterFrom = previous == CameraType.FIRST_PERSON ? 0.0 : VANILLA_DISTANCE;
        }
        enterAt = System.nanoTime();
        lastFrame = 0L;
        if (!animation.get()) {
            shownDistance = distanceSetting.get();
            mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
        } else {
            shownDistance = enterFrom;
            if (enterFrom >= HEAD_THRESHOLD) {
                mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
            }
        }
    }

    @Override
    public void onDisable() {
        if (animation.get() && mc.player != null && mc.level != null && previous != null) {
            exiting = true;
            exitAt = System.nanoTime();
            exitYaw = yaw;
            exitPitch = pitch;
            exitFrom = shownDistance;
        } else {
            finishExit();
        }
    }

    private void finishExit() {
        exiting = false;
        if (previous != null) {
            mc.options.setCameraType(previous);
        }
        previous = null;
    }

    @Override
    public void onGameLeft() {
        setEnabled(false);
        if (exiting) {
            finishExit();
        }
    }

    /** True while the glide-back-out animation is still running. */
    public boolean exiting() {
        if (exiting && (mc.player == null || mc.level == null)) {
            finishExit();
        }
        return exiting;
    }

    /** Routes a mouse-look delta into freelook's own yaw/pitch. */
    public void turn(double dx, double dy) {
        yaw += (float) dx * 0.15f;
        pitch = Mth.clamp(pitch + (float) dy * 0.15f, -90.0f, 90.0f);
    }

    /** Mouse-wheel zoom: scroll up brings the camera closer. */
    public void scroll(double notches) {
        float next = distanceSetting.get() - (float) Math.signum(notches);
        distanceSetting.set(Math.max(1.0f, Math.min(50.0f, next)));
    }

    private static double easeOut(double t) {
        double inv = 1.0 - Math.max(0.0, Math.min(1.0, t));
        return 1.0 - inv * inv * inv;
    }

    private static double easeInOut(double t) {
        t = Math.max(0.0, Math.min(1.0, t));
        if (t < 0.5) {
            return 4.0 * t * t * t;
        }
        return 1.0 - Math.pow(-2.0 * t + 2.0, 3.0) / 2.0;
    }

    private double exitProgress() {
        return easeInOut((System.nanoTime() - exitAt) / 1.0e9 / 0.22);
    }

    /** Current camera distance, advancing enter/exit/smooth animations. */
    public double distance() {
        long now = System.nanoTime();
        double dt = lastFrame == 0L ? 0.0 : Math.min(0.1, (now - lastFrame) / 1.0e9);
        lastFrame = now;
        if (exiting) {
            double progress = exitProgress();
            double target = previous == CameraType.FIRST_PERSON ? 0.0 : VANILLA_DISTANCE;
            shownDistance = Mth.lerp(progress, exitFrom, target);
            if (previous != CameraType.FIRST_PERSON && shownDistance < HEAD_THRESHOLD) {
                mc.options.setCameraType(CameraType.FIRST_PERSON);
            }
            if (progress >= 1.0) {
                finishExit();
            }
            return shownDistance;
        }
        double target = distanceSetting.get();
        double sinceEnter = (now - enterAt) / 1.0e9;
        if (animation.get() && sinceEnter < 0.28) {
            shownDistance = Mth.lerp(easeOut(sinceEnter / 0.28), enterFrom, target);
        } else if (smoothness.get() == 0.0f) {
            shownDistance = target;
        } else {
            double rate = Math.max(1.0, 24.0 - smoothness.get() * 2.0);
            shownDistance += (target - shownDistance) * (1.0 - Math.exp(-dt * rate));
        }
        if (shownDistance >= HEAD_THRESHOLD && mc.options.getCameraType() == CameraType.FIRST_PERSON) {
            mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
        }
        return shownDistance;
    }

    public boolean throughWalls() {
        return throughWalls.get();
    }

    public float yaw() {
        if (exiting && mc.player != null) {
            float p = (float) exitProgress();
            return exitYaw + Mth.wrapDegrees(mc.player.getYRot() - exitYaw) * p;
        }
        return yaw;
    }

    public float pitch() {
        if (exiting && mc.player != null) {
            float p = (float) exitProgress();
            return exitPitch + (mc.player.getXRot() - exitPitch) * p;
        }
        return pitch;
    }

    /** 0..1 ease-in used by the HUD hint shown when freelook engages. */
    public float hint() {
        if (exiting || !isActive()) {
            return 0.0f;
        }
        double t = (System.nanoTime() - enterAt) / 1.0e9;
        return t < 0.2 ? (float) easeOut(t / 0.2) : 1.0f;
    }

    @Override
    public String getInfoString() {
        return String.valueOf((int) distanceSetting.get());
    }
}
