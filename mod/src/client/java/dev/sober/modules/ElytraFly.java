package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.modules.elytrafly.BounceMode;
import dev.sober.modules.elytrafly.ElytraFlightMode;
import dev.sober.modules.elytrafly.ElytraFlightModes;
import dev.sober.modules.elytrafly.ElytraFlyInventory;
import dev.sober.modules.elytrafly.Pitch40Mode;
import dev.sober.modules.elytrafly.VanillaMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

/**
 * Gives you more control over your elytra. Three flight modes (Vanilla
 * steerable velocity flight, Pitch40 pitch oscillation, Bounce vanilla
 * flight with locks and rubberband restart) plus auto-takeoff, autopilot
 * with fireworks, acceleration curves, fall-multiplier, no-crash lookahead,
 * auto-hover, elytra replacement and chest swap. The original rewrites the
 * player move delta directly; here the combined velocity is applied to the
 * player each tick. Not persisted across restarts.
 */
public final class ElytraFly extends Module {

    public static ElytraFly active;

    public final ModeSetting flightMode;
    public final BooleanSetting autoTakeOff;
    public final NumberSetting fallMultiplier;
    public final NumberSetting horizontalSpeed;
    public final NumberSetting verticalSpeed;
    public final BooleanSetting acceleration;
    public final NumberSetting accelerationStep;
    public final NumberSetting accelerationMin;
    public final BooleanSetting stopInWater;
    public final BooleanSetting dontGoIntoUnloadedChunks;
    public final BooleanSetting autoHover;
    public final BooleanSetting noCrash;
    public final NumberSetting crashLookAhead;
    public final NumberSetting pitch40lowerBounds;
    public final NumberSetting pitch40upperBounds;
    public final NumberSetting pitch40rotationSpeedUp;
    public final NumberSetting pitch40rotationSpeedDown;
    public final BooleanSetting autoJump;
    public final ModeSetting yawLockMode;
    public final NumberSetting yaw;
    public final BooleanSetting lockPitch;
    public final NumberSetting pitch;
    public final BooleanSetting restart;
    public final NumberSetting restartDelay;
    public final BooleanSetting sprint;
    public final BooleanSetting manualTakeoff;
    public final BooleanSetting replace;
    public final NumberSetting replaceDurability;
    public final ModeSetting chestSwap;
    public final BooleanSetting autoReplenish;
    public final NumberSetting replenishSlot;
    public final BooleanSetting autoPilot;
    public final BooleanSetting useFireworks;
    public final NumberSetting autoPilotFireworkDelay;
    public final NumberSetting autoPilotMinimumHeight;

    private ElytraFlightModes modeType = ElytraFlightModes.Vanilla;
    private ElytraFlightMode currentMode;
    private boolean modeRequestedDisable;
    private boolean positionPacketReceived;
    private Player recastPlayer;
    private boolean previousGliding;
    private boolean groundSwapPending;

    public ElytraFly() {
        super("elytra-fly", "Elytra Fly", "Gives you more control over your elytra.", Category.MOVEMENT);
        flightMode = addSetting("mode", new ModeSetting("Mode", "Vanilla", "Vanilla", "Pitch40", "Bounce"));
        autoTakeOff = addSetting("auto-take-off", new BooleanSetting("Auto Take Off", false));
        fallMultiplier = addSetting("fall-multiplier", new NumberSetting("Fall Multiplier", 0.01f, 0.0f, 2.0f).step(0.01f));
        horizontalSpeed = addSetting("horizontal-speed", new NumberSetting("Horizontal Speed", 1.0f, 0.0f, 10.0f).step(0.1f));
        verticalSpeed = addSetting("vertical-speed", new NumberSetting("Vertical Speed", 1.0f, 0.0f, 10.0f).step(0.1f));
        acceleration = addSetting("acceleration", new BooleanSetting("Acceleration", false));
        accelerationStep = addSetting("acceleration-step", new NumberSetting("Acceleration Step", 1.0f, 0.1f, 5.0f).step(0.1f));
        accelerationMin = addSetting("acceleration-start", new NumberSetting("Acceleration Start", 0.0f, 0.0f, 10.0f).step(0.1f));
        stopInWater = addSetting("stop-in-water", new BooleanSetting("Stop In Water", true));
        dontGoIntoUnloadedChunks = addSetting("no-unloaded-chunks", new BooleanSetting("No Unloaded Chunks", true));
        autoHover = addSetting("auto-hover", new BooleanSetting("Auto Hover", false));
        noCrash = addSetting("no-crash", new BooleanSetting("No Crash", false));
        crashLookAhead = addSetting("crash-look-ahead", new NumberSetting("Crash Look Ahead", 5.0f, 1.0f, 15.0f).step(1.0f));
        pitch40lowerBounds = addSetting("pitch40-lower-bounds", new NumberSetting("Pitch40 Lower Bounds", 180.0f, -128.0f, 360.0f).step(1.0f));
        pitch40upperBounds = addSetting("pitch40-upper-bounds", new NumberSetting("Pitch40 Upper Bounds", 220.0f, -128.0f, 360.0f).step(1.0f));
        pitch40rotationSpeedUp = addSetting("pitch40-rotate-speed-up", new NumberSetting("Pitch40 Rotate Speed Up", 5.45f, 1.0f, 20.0f).step(0.05f));
        pitch40rotationSpeedDown = addSetting("pitch40-rotate-speed-down", new NumberSetting("Pitch40 Rotate Speed Down", 0.9f, 0.5f, 2.0f).step(0.05f));
        autoJump = addSetting("auto-jump", new BooleanSetting("Auto Jump", true));
        yawLockMode = addSetting("yaw-lock", new ModeSetting("Yaw Lock", "Smart", "Smart", "Simple", "None"));
        yaw = addSetting("yaw", new NumberSetting("Yaw", 0.0f, 0.0f, 360.0f).step(1.0f));
        lockPitch = addSetting("pitch-lock", new BooleanSetting("Pitch Lock", true));
        pitch = addSetting("pitch", new NumberSetting("Pitch", 85.0f, 0.0f, 90.0f).step(1.0f));
        restart = addSetting("restart", new BooleanSetting("Restart", true));
        restartDelay = addSetting("restart-delay", new NumberSetting("Restart Delay", 7.0f, 0.0f, 20.0f).step(1.0f));
        sprint = addSetting("sprint-constantly", new BooleanSetting("Sprint Constantly", true));
        manualTakeoff = addSetting("manual-takeoff", new BooleanSetting("Manual Takeoff", false));
        replace = addSetting("elytra-replace", new BooleanSetting("Elytra Replace", false));
        replaceDurability = addSetting("replace-durability", new NumberSetting("Replace Durability", 2.0f, 1.0f, 431.0f).step(1.0f));
        chestSwap = addSetting("chest-swap", new ModeSetting("Chest Swap", "Never", "Always", "Never", "WaitForGround"));
        autoReplenish = addSetting("replenish-fireworks", new BooleanSetting("Replenish Fireworks", false));
        replenishSlot = addSetting("replenish-slot", new NumberSetting("Replenish Slot", 9.0f, 1.0f, 9.0f).step(1.0f));
        autoPilot = addSetting("auto-pilot", new BooleanSetting("Auto Pilot", false));
        useFireworks = addSetting("use-fireworks", new BooleanSetting("Use Fireworks", false));
        autoPilotFireworkDelay = addSetting("firework-delay", new NumberSetting("Firework Delay", 8.0f, 1.0f, 20.0f).step(0.5f));
        autoPilotMinimumHeight = addSetting("minimum-height", new NumberSetting("Minimum Height", 120.0f, -128.0f, 260.0f).step(1.0f));

        flightMode.onChange(this::onModeChanged);
        autoTakeOff.visibleWhen(() -> !flightMode.get().equals("Pitch40"));
        fallMultiplier.visibleWhen(() -> !flightMode.get().equals("Pitch40"));
        horizontalSpeed.visibleWhen(() -> !flightMode.get().equals("Pitch40"));
        verticalSpeed.visibleWhen(() -> !flightMode.get().equals("Pitch40"));
        acceleration.visibleWhen(() -> !flightMode.get().equals("Pitch40"));
        accelerationStep.visibleWhen(() -> acceleration.get() && !flightMode.get().equals("Pitch40"));
        accelerationMin.visibleWhen(() -> acceleration.get() && !flightMode.get().equals("Pitch40"));
        stopInWater.visibleWhen(() -> !flightMode.get().equals("Bounce"));
        crashLookAhead.visibleWhen(() -> noCrash.get() && !flightMode.get().equals("Bounce"));
        noCrash.visibleWhen(() -> !flightMode.get().equals("Bounce"));
        pitch40lowerBounds.visibleWhen(() -> flightMode.get().equals("Pitch40"));
        pitch40upperBounds.visibleWhen(() -> flightMode.get().equals("Pitch40"));
        pitch40rotationSpeedUp.visibleWhen(() -> flightMode.get().equals("Pitch40"));
        pitch40rotationSpeedDown.visibleWhen(() -> flightMode.get().equals("Pitch40"));
        autoJump.visibleWhen(() -> flightMode.get().equals("Bounce"));
        yawLockMode.visibleWhen(() -> flightMode.get().equals("Bounce"));
        yaw.visibleWhen(() -> flightMode.get().equals("Bounce") && yawLockMode.get().equals("Simple"));
        lockPitch.visibleWhen(() -> flightMode.get().equals("Bounce"));
        pitch.visibleWhen(() -> flightMode.get().equals("Bounce") && lockPitch.get());
        restart.visibleWhen(() -> flightMode.get().equals("Bounce"));
        restartDelay.visibleWhen(() -> flightMode.get().equals("Bounce") && restart.get());
        sprint.visibleWhen(() -> flightMode.get().equals("Bounce"));
        manualTakeoff.visibleWhen(() -> flightMode.get().equals("Bounce"));
        replaceDurability.visibleWhen(() -> replace.get());
        replenishSlot.visibleWhen(() -> autoReplenish.get());
        autoPilot.visibleWhen(() -> !flightMode.get().equals("Pitch40"));
        useFireworks.visibleWhen(() -> autoPilot.get());
        autoPilotFireworkDelay.visibleWhen(() -> useFireworks.get());
        autoPilotMinimumHeight.visibleWhen(() -> autoPilot.get());
    }

    private boolean steerableMode() {
        return flightMode.get().equals("Pitch40") || flightMode.get().equals("Bounce");
    }

    public ElytraFlightModes flightModeType() {
        return modeType;
    }

    @Override
    public void onEnable() {
        Player player = mc.player;
        if (player == null) {
            setEnabled(false);
            return;
        }
        groundSwapPending = false;
        modeRequestedDisable = false;
        positionPacketReceived = false;
        recastPlayer = player;
        previousGliding = player.isFallFlying();
        modeType = ElytraFlightModes.valueOf(flightMode.get());
        currentMode = createMode(modeType);
        currentMode.onActivate();
        if (modeRequestedDisable) {
            return;
        }
        if ((chestSwap.get().equals("Always") || chestSwap.get().equals("WaitForGround"))
                && !ElytraFlyInventory.isElytra(player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST))) {
            ElytraFlyInventory.chestSwap();
        }
        active = this;
    }

    @Override
    public void onDisable() {
        ElytraFlightMode mode = currentMode;
        currentMode = null;
        Player player = mc.player;
        if (player != null && mode != null) {
            if (autoPilot.get()) {
                mc.options.keyUp.setDown(false);
            }
            if (chestSwap.get().equals("Always")
                    && ElytraFlyInventory.isElytra(player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST))) {
                ElytraFlyInventory.chestSwap();
            } else if (chestSwap.get().equals("WaitForGround")) {
                groundSwapPending = true;
            }
            mode.onDeactivate();
        }
        active = null;
        recastPlayer = null;
    }

    private void onModeChanged() {
        modeType = ElytraFlightModes.valueOf(flightMode.get());
        if (isEnabled() && currentMode != null) {
            currentMode.onDeactivate();
            currentMode = createMode(modeType);
            currentMode.onActivate();
        }
        if (modeType == ElytraFlightModes.Pitch40) {
            autoPilot.set(false);
        }
    }

    private ElytraFlightMode createMode(ElytraFlightModes type) {
        return switch (type) {
            case Vanilla -> new VanillaMode(this);
            case Pitch40 -> new Pitch40Mode(this);
            case Bounce -> new BounceMode(this);
        };
    }

    public void disableFromMode() {
        modeRequestedDisable = true;
        setEnabled(false);
    }

    @Override
    public void onTick() {
        Player player = mc.player;
        if (player == null || mc.level == null) {
            setEnabled(false);
            return;
        }
        if (groundSwapPending && player.onGround()
                && ElytraFlyInventory.isElytra(player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST))) {
            ElytraFlyInventory.chestSwap();
            groundSwapPending = false;
        }
        ElytraFlightMode mode = currentMode;
        if (mode == null) {
            return;
        }
        if (positionPacketReceived) {
            positionPacketReceived = false;
            mode.zeroAcceleration();
            mode.onPositionPacket();
        }
        mode.onPreTick();
        tickMovement(player, mode);
        mode.onTick();
    }

    private void tickMovement(Player player, ElytraFlightMode mode) {
        if (!ElytraFlyInventory.isElytra(player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST))) {
            return;
        }
        mode.autoTakeoff();
        boolean bounce = modeType == ElytraFlightModes.Bounce;
        if (!player.isFallFlying()) {
            if (mode.lastForwardPressed) {
                mc.options.keyUp.setDown(false);
                mode.lastForwardPressed = false;
            }
            return;
        }
        if (bounce) {
            return;
        }
        Vec3 velocity = player.getDeltaMovement();
        mode.velX = 0.0;
        mode.velY = velocity.y;
        mode.velZ = 0.0;
        mode.forward = Vec3.directionFromRotation(0.0f, player.getYRot()).scale(0.1);
        mode.right = Vec3.directionFromRotation(0.0f, player.getYRot() + 90.0f).scale(0.1);
        if (player.isInWater() && stopInWater.get()) {
            if (mc.getConnection() != null) {
                mc.getConnection().send(new ServerboundPlayerCommandPacket(
                        player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
            }
            return;
        }
        mode.handleFallMultiplier();
        mode.handleAutopilot();
        mode.handleAcceleration();
        mode.handleHorizontalSpeed();
        mode.handleVerticalSpeed();
        double vx = mode.velX;
        double vy = mode.velY;
        double vz = mode.velZ;
        if (dontGoIntoUnloadedChunks.get()) {
            int targetX = (int) ((int) player.getX() + vx / 16.0);
            int targetZ = (int) ((int) player.getZ() + vz / 16.0);
            if (!mc.level.getChunkSource().hasChunk(
                    SectionPos.blockToSectionCoord(targetX), SectionPos.blockToSectionCoord(targetZ))) {
                vx = 0.0;
                vz = 0.0;
            }
        }
        if (noCrash.get() && crashesAhead(player)) {
            vx = 0.0;
            vz = 0.0;
        }
        player.setDeltaMovement(vx, vy, vz);
        mode.onPlayerMove();
        handleAutoHover(player);
    }

    private boolean crashesAhead(Player player) {
        Vec3 velocity = player.getDeltaMovement();
        double horizontal = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        if (horizontal < 1.0e-6) {
            return false;
        }
        double reach = crashLookAhead.get();
        Vec3 end = new Vec3(
                player.getX() + velocity.x / horizontal * reach,
                player.getY(),
                player.getZ() + velocity.z / horizontal * reach);
        var context = new ClipContext(
                player.getEyePosition(), end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player);
        BlockHitResult hit = mc.level.clip(context);
        return hit.getType() == HitResult.Type.BLOCK;
    }

    private void handleAutoHover(Player player) {
        if (!autoHover.get() || !mc.options.keyJump.isDown() || !player.isFallFlying()) {
            return;
        }
        BlockPos head = player.blockPosition().above();
        BlockPos aboveHead = head.above();
        boolean headBlocked = isBlocked(head);
        boolean aboveBlocked = isBlocked(aboveHead);
        Vec3 current = player.getDeltaMovement();
        if (headBlocked) {
            if (player.getEyePosition().y > head.getY() + 1.34) {
                player.setDeltaMovement(current.x, 0.0, current.z);
                player.resetFallDistance();
            } else {
                player.setDeltaMovement(current.x, -0.03, current.z);
            }
            player.setXRot(Mth.clamp(player.getXRot(), -50.0f, 20.0f));
        } else if (aboveBlocked) {
            player.setDeltaMovement(current.x, -0.1, current.z);
            player.setXRot(Mth.clamp(player.getXRot(), -50.0f, 20.0f));
        }
    }

    private boolean isBlocked(BlockPos pos) {
        BlockState state = mc.level.getBlockState(pos);
        return !state.getCollisionShape(mc.level, pos, CollisionContext.of(mc.player)).isEmpty()
                || !state.getFluidState().isEmpty();
    }

    /** Hooked from fall-flying state changes: recast elytra in Bounce mode. */
    public boolean modifyFallFlying(Player player, boolean gliding) {
        if (player != recastPlayer) {
            recastPlayer = player;
            previousGliding = false;
        }
        boolean wasGliding = previousGliding;
        previousGliding = gliding;
        if (wasGliding && !gliding && modeType == ElytraFlightModes.Bounce) {
            return BounceMode.recastElytra(player);
        }
        return gliding;
    }
}
