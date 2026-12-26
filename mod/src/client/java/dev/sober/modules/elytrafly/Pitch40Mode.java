package dev.sober.modules.elytrafly;

import dev.sober.modules.ElytraFly;
import net.minecraft.network.chat.Component;

/**
 * Pitch40: oscillate your pitch between the configured bounds — dive to
 * gain speed below the lower bound, climb above the upper — letting vanilla
 * elytra physics do the flying. Refuses to start unless you are between
 * the bounds with at least 40 blocks of headroom.
 */
public final class Pitch40Mode extends ElytraFlightMode {

    private static final int MIN_START_ABOVE_LOWER = 40;

    private boolean pitchingDown = true;
    private float pitch;

    public Pitch40Mode(ElytraFly elytraFly) {
        super(elytraFly);
    }

    @Override
    public void onActivate() {
        var player = mc.player;
        if (player.getY() >= elytraFly.pitch40upperBounds.get()) {
            warn("Pitch40 can't start, you must be above the upper bound (Y "
                    + (int) elytraFly.pitch40upperBounds.get() + ")");
            elytraFly.disableFromMode();
        } else if (player.getY() - 40.0 < elytraFly.pitch40lowerBounds.get()) {
            warn("Pitch40 can't start, you must be at least 40 blocks above the lower bound (Y "
                    + (int) elytraFly.pitch40lowerBounds.get() + ")");
            elytraFly.disableFromMode();
        }
        pitch = 37.72f;
    }

    private void warn(String message) {
        if (mc.player != null) {
            mc.player.displayClientMessage(Component.literal(message), false);
        }
    }

    private float randPitch(float range, float spread) {
        return (float) (range + spread * Math.random() - 0.5);
    }

    @Override
    public void onTick() {
        super.onTick();
        var player = mc.player;
        if (player == null) {
            return;
        }
        if (pitchingDown && player.getY() <= elytraFly.pitch40lowerBounds.get()) {
            pitchingDown = false;
        } else if (!pitchingDown && player.getY() >= elytraFly.pitch40upperBounds.get()) {
            pitchingDown = true;
        }
        if (!pitchingDown) {
            pitch -= randPitch((float) elytraFly.pitch40rotationSpeedUp.get(), 1.0f);
            if (pitch < -54.77f) {
                pitch = -54.77f;
                pitchingDown = true;
            }
        } else if (pitch < 37.72f) {
            pitch += randPitch((float) elytraFly.pitch40rotationSpeedDown.get(), 0.5f);
        }
        player.setXRot(pitch);
    }

    @Override
    public void autoTakeoff() {
    }

    @Override
    public void handleHorizontalSpeed() {
        velX = mc.player.getDeltaMovement().x;
        velZ = mc.player.getDeltaMovement().z;
    }

    @Override
    public void handleVerticalSpeed() {
    }

    @Override
    public void handleFallMultiplier() {
    }

    @Override
    public void handleAutopilot() {
    }
}
