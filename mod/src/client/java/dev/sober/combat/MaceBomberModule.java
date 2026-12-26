package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.StringSetting;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/**
 * While fall-flying, circles a target: aims at the predicted intercept with
 * speed-scaled smoothing, swaps the elytra for a chestplate and a mace when
 * the fall line-up looks good, then holds attack through the strike.
 */
public final class MaceBomberModule extends SoberModule {

    private enum Phase {
        IDLE,
        CIRCLING,
        STRIKING
    }

    public enum TargetPriority {
        Nearest,
        Named
    }

    private final EnumSetting<TargetPriority> priority;
    private final StringSetting targetName;
    private final BoolSetting ignoreFriends;

    private Phase phase = Phase.IDLE;
    private Player target;
    private Vec3 lastTargetPosition;
    private Vec3 targetVelocity = Vec3.ZERO;
    private int ticks;
    private float desiredYaw;
    private float desiredPitch;
    private float smoothing = 0.5f;
    private boolean rotating;

    public MaceBomberModule() {
        super("Mace Bomber", "Track a target in flight and switch for a mace strike");
        group("Options");
        priority = choice("Priority", TargetPriority.Nearest);
        targetName = text("Target name");
        ignoreFriends = flag("Ignore friends", true);
        excluded = text("Skip players");
    }

    @Override
    public void onEnable() {
        reset();
    }

    @Override
    public void onDisable() {
        reset();
    }

    private void reset() {
        phase = Phase.IDLE;
        target = null;
        lastTargetPosition = null;
        targetVelocity = Vec3.ZERO;
        ticks = 0;
        rotating = false;
        if (mc.options != null) {
            mc.options.keyAttack.setDown(false);
        }
    }

    private void transition(Phase next) {
        phase = next;
        ticks = 0;
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null || mc.level == null || mc.gui.screen() != null) {
            return;
        }
        ticks++;
        switch (phase) {
            case IDLE -> idle();
            case CIRCLING -> circle();
            case STRIKING -> strike();
        }
    }

    @Override
    public void frame(Action action) {
        if (mc.player == null || mc.level == null || !rotating) {
            return;
        }
        mc.player.setYRot(mc.player.getYRot()
                + Mth.wrapDegrees(desiredYaw - mc.player.getYRot()) * smoothing);
        mc.player.setXRot(mc.player.getXRot()
                + Mth.wrapDegrees(desiredPitch - mc.player.getXRot()) * smoothing);
    }

    private void idle() {
        rotating = false;
        if (mc.player.onGround() || !mc.player.isFallFlying()) {
            return;
        }
        target = findTarget();
        if (target != null) {
            transition(Phase.CIRCLING);
        }
    }

    private void circle() {
        if (mc.player.onGround()) {
            reset();
            return;
        }
        if (!mc.player.isFallFlying()) {
            transition(Phase.STRIKING);
            return;
        }
        target = findTarget();
        if (target == null) {
            transition(Phase.IDLE);
            return;
        }
        trackTarget();
        Vec3 playerPos = mc.player.position();
        Vec3 targetPos = target.position();
        Vec3 velocity = mc.player.getDeltaMovement();
        double heightAbove = playerPos.y - targetPos.y;
        double horizontalDist = horizontalDistance(playerPos, targetPos);
        double speed = Math.hypot(velocity.x, velocity.z);
        double fallTicks = Math.sqrt(2.0 * Math.max(heightAbove, 1.0) / 0.08);
        Vec3 intercept = new Vec3(
                playerPos.x + velocity.x * fallTicks * 0.7,
                targetPos.y,
                playerPos.z + velocity.z * fallTicks * 0.7);
        Vec3 predictedTarget = targetPos.add(
                targetVelocity.x * fallTicks, 0.0, targetVelocity.z * fallTicks);
        double missDistance = horizontalDistance(intercept, predictedTarget);
        if (missDistance < 2.5 && heightAbove > 5.0 && heightAbove < 14.0) {
            swapToChestArmor();
            selectMace();
            transition(Phase.STRIKING);
            return;
        }
        float yaw;
        float pitch;
        if (horizontalDist > 15.0 || (horizontalDist > 8.0 && speed < 0.5)) {
            Vec3 ahead = targetPos.add(targetVelocity.x * 40.0, 0.0, targetVelocity.z * 40.0);
            yaw = (float) Math.toDegrees(Math.atan2(ahead.z - playerPos.z, ahead.x - playerPos.x)) - 90.0f;
            pitch = 50.0f;
        } else {
            yaw = (float) Math.toDegrees(Math.atan2(
                    predictedTarget.z - intercept.z, predictedTarget.x - intercept.x)) - 90.0f;
            pitch = 45.0f;
            if (missDistance > 8.0 && speed < 0.4) {
                pitch = 35.0f;
            }
        }
        smoothing = (float) Mth.clamp(0.3 + speed * 0.2, 0.3, 0.6);
        desiredYaw = yaw;
        desiredPitch = pitch;
        rotating = true;
    }

    private void strike() {
        if (mc.player.isFallFlying()) {
            swapToChestArmor();
        }
        target = findTarget();
        selectMace();
        trackTarget();
        if (target != null && !target.isRemoved() && !target.isSpectator()) {
            Vec3 targetPos = target.position();
            double fallSpeed = Math.max(Math.abs(mc.player.getDeltaMovement().y), 0.5);
            double time = Math.min(Math.max(
                    (mc.player.position().y - targetPos.y) / fallSpeed, 0.0), 20.0);
            aim(targetPos.add(
                    targetVelocity.x * time, target.getBbHeight() / 2.0, targetVelocity.z * time));
        }
        if (mc.options != null) {
            mc.options.keyAttack.setDown(true);
        }
        if (mc.player.onGround()) {
            reset();
        }
    }

    private void aim(Vec3 point) {
        Vec3 relative = point.subtract(mc.player.getEyePosition());
        desiredYaw = (float) Math.toDegrees(Math.atan2(relative.z, relative.x)) - 90.0f;
        desiredPitch = Mth.clamp((float) (-Math.toDegrees(Math.atan2(
                relative.y, Math.sqrt(relative.x * relative.x + relative.z * relative.z)))),
                -90.0f, 90.0f);
        smoothing = relative.length() >= 5.0 ? 0.5f : 0.7f;
        rotating = true;
    }

    private void swapToChestArmor() {
        if (!mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) || mc.gameMode == null) {
            return;
        }
        int found = -1;
        for (int slot = 0; slot < 9; slot++) {
            if (ItemUtils.isChestArmor(mc.player.getInventory().getItem(slot).getItem())) {
                found = slot;
                break;
            }
        }
        if (found < 0) {
            return;
        }
        int previous = mc.player.getInventory().getSelectedSlot();
        try {
            mc.player.getInventory().setSelectedSlot(found);
            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
        } finally {
            mc.player.getInventory().setSelectedSlot(previous);
        }
    }

    private boolean selectMace() {
        if (mc.player.getMainHandItem().is(Items.MACE)) {
            return true;
        }
        return InventoryUtils.selectHotbarItem(Items.MACE);
    }

    private void trackTarget() {
        if (target == null) {
            return;
        }
        Vec3 pos = target.position();
        if (lastTargetPosition != null) {
            targetVelocity = pos.subtract(lastTargetPosition);
        }
        lastTargetPosition = pos;
    }

    private boolean eligible(Player player) {
        if (player == mc.player || player.isRemoved() || player.isSpectator()) {
            return false;
        }
        return !ignoreFriends.get() || !skip(player);
    }

    private Player findTarget() {
        if (priority.getEnum() == TargetPriority.Named) {
            String name = targetName.get();
            if (name == null || name.isEmpty()) {
                return null;
            }
            for (Player player : mc.level.players()) {
                if (eligible(player) && player.getName().getString().equalsIgnoreCase(name)) {
                    return player;
                }
            }
            return null;
        }
        Player best = null;
        double bestDistance = Double.MAX_VALUE;
        for (Player player : mc.level.players()) {
            if (!eligible(player)) {
                continue;
            }
            double dist = player.distanceToSqr(mc.player);
            if (dist < bestDistance) {
                bestDistance = dist;
                best = player;
            }
        }
        return best;
    }

    private static double horizontalDistance(Vec3 a, Vec3 b) {
        double dx = a.x - b.x;
        double dz = a.z - b.z;
        return Math.sqrt(dx * dx + dz * dz);
    }
}
