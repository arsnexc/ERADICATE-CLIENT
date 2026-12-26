package dev.sober.modules;

import dev.sober.config.FriendStore;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.Vec3;

/**
 * Hits the closest target around you on its own: scans for the nearest
 * wanted entity in range (players/mobs/animals per settings, friends
 * skipped), optionally rotates to face it, and attacks once the attack
 * strength charge reaches the configured percent.
 */
public final class KillAura extends Module {

    private final IntSetting range;
    private final IntSetting charge;
    private final BoolSetting players;
    private final BoolSetting friends;
    private final BoolSetting mobs;
    private final BoolSetting animals;
    private final BoolSetting throughWalls;
    private final BoolSetting rotate;
    private final BoolSetting weaponOnly;
    private LivingEntity target;

    public KillAura() {
        super("Kill Aura", "Hits the closest player or mob around you on its own.", Category.MOVEMENT);
        range = add(new IntSetting("Range", "Players and mobs within this many blocks get hit.", 4, 2, 6));
        charge = add(new IntSetting("Charge", "Hits once your attack is charged this many percent. 100 gives full damage.", 100, 10, 100));
        players = add(new BoolSetting("Players", "Hits players.", true));
        friends = add(new BoolSetting("Ignore Friends", "Never hits players on your friend list.", true));
        friends.visible(() -> players.get());
        mobs = add(new BoolSetting("Mobs", "Hits hostile mobs.", true));
        animals = add(new BoolSetting("Animals", "Hits animals and other peaceful mobs.", false));
        throughWalls = add(new BoolSetting("Through Walls", "Also hits what you cannot see.", false));
        rotate = add(new BoolSetting("Rotate", "Turns your view to the target before every hit.", true));
        weaponOnly = add(new BoolSetting("Weapons Only", "Only hits while you hold a sword, axe, mace or trident.", false));
    }

    @Override
    public void onDisable() {
        target = null;
    }

    @Override
    public void onTick() {
        target = null;
        Player player = mc.player;
        if (player == null || mc.level == null || mc.gameMode == null || mc.gui.screen() != null) {
            return;
        }
        if (player.isSpectator() || player.isDeadOrDying()) {
            return;
        }
        if (weaponOnly.get() && !CombatItems.isWeapon(player.getMainHandItem())) {
            return;
        }
        target = find(player);
        if (target == null) {
            return;
        }
        if (player.getAttackStrengthScale(0.5f) * 100.0f < charge.intValue()) {
            return;
        }
        if (rotate.get()) {
            face(player, target);
        }
        mc.gameMode.attack(player, target);
        player.swing(InteractionHand.MAIN_HAND);
    }

    private LivingEntity find(Player player) {
        Vec3 eye = player.getEyePosition();
        double maxDistSq = (double) range.intValue() * (double) range.intValue();
        LivingEntity best = null;
        double bestDistSq = Double.MAX_VALUE;
        for (var entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living) || !wanted(living)) {
                continue;
            }
            double distSq = eye.distanceToSqr(closestPoint(living.getBoundingBox(), eye));
            if (distSq > maxDistSq || distSq >= bestDistSq) {
                continue;
            }
            if (!throughWalls.get() && !player.hasLineOfSight(living)) {
                continue;
            }
            best = living;
            bestDistSq = distSq;
        }
        return best;
    }

    private boolean wanted(LivingEntity entity) {
        if (entity == mc.player || !entity.isAlive() || entity.isSpectator()) {
            return false;
        }
        if (entity instanceof Player player) {
            if (!players.get()) {
                return false;
            }
            return !(friends.get() && FriendStore.getInstance().isFriend(player.getGameProfile().name()));
        }
        if (entity instanceof Enemy) {
            return mobs.get();
        }
        if (entity instanceof Animal) {
            return animals.get();
        }
        return false;
    }

    private static Vec3 closestPoint(net.minecraft.world.phys.AABB box, Vec3 point) {
        return new Vec3(
                Mth.clamp(point.x, box.minX, box.maxX),
                Mth.clamp(point.y, box.minY, box.maxY),
                Mth.clamp(point.z, box.minZ, box.maxZ));
    }

    private static void face(Player player, LivingEntity target) {
        Vec3 eye = player.getEyePosition();
        Vec3 center = target.getBoundingBox().getCenter();
        double dx = center.x - eye.x;
        double dy = center.y - eye.y;
        double dz = center.z - eye.z;
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90.0f;
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
        player.setYRot(player.getYRot() + Mth.wrapDegrees(yaw - player.getYRot()));
        player.setXRot(Mth.clamp(pitch, -90.0f, 90.0f));
        if (mc.getConnection() != null) {
            mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(
                    player.getYRot(), player.getXRot(), player.onGround(), player.horizontalCollision));
        }
    }

    @Override
    public String getInfoString() {
        return target == null ? "" : target.getName().getString();
    }
}
