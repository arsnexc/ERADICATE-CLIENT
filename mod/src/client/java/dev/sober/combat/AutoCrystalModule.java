package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.KeySetting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Place or break crystals under the crosshair while holding an end
 * crystal and the action key (default: always on). Places on obsidian or
 * bedrock with clear space above, breaks crystals under the crosshair,
 * each with its own delay. Optionally stops after a nearby kill.
 */
public final class AutoCrystalModule extends SoberModule {

    private final KeySetting activateKey;
    private final BoolSetting stopOnKill;
    private final NumberOption placeDelay;
    private final NumberOption breakDelay;
    private int placeCooldown;
    private int breakCooldown;

    public AutoCrystalModule() {
        super("Auto Crystal", "Place or break crystals under the crosshair");
        group("Controls");
        activateKey = key("Action key", 1);
        group("Options");
        stopOnKill = flag("Stop on kill", false);
        group("Timing");
        placeDelay = number("Place delay", 0.0, 20.0, 0.0, 1.0);
        breakDelay = number("Break delay", 0.0, 20.0, 0.0, 1.0);
    }

    private void resetCooldowns() {
        placeCooldown = 0;
        breakCooldown = 0;
    }

    @Override
    public void onEnable() {
        resetCooldowns();
    }

    /**
     * Approximation of the original death scan: another player within
     * 6 blocks (36 sqr) at zero health.
     */
    private boolean nearbyPlayerDied() {
        for (var player : mc.level.players()) {
            if (player != mc.player
                    && player.distanceToSqr(mc.player) <= 36.0
                    && player.getHealth() <= 0.0f) {
                return true;
            }
        }
        return false;
    }

    private boolean crystalBase(net.minecraft.core.BlockPos pos) {
        var block = mc.level.getBlockState(pos).getBlock();
        return block == Blocks.OBSIDIAN || block == Blocks.BEDROCK;
    }

    private boolean placeable(net.minecraft.core.BlockPos pos) {
        var above = pos.above();
        if (!mc.level.getBlockState(above).isAir()) {
            return false;
        }
        var box = new AABB(above.getX(), above.getY(), above.getZ(),
                above.getX() + 1.0, above.getY() + 2.0, above.getZ() + 1.0);
        return mc.level.getEntities(null, box).isEmpty();
    }

    @Override
    public void tick(Action action) {
        if (mc.gui.screen() != null || mc.player == null || mc.level == null || mc.gameMode == null) {
            return;
        }
        if (stopOnKill.get() && nearbyPlayerDied()) {
            return;
        }
        if (placeCooldown > 0) {
            placeCooldown--;
        }
        if (breakCooldown > 0) {
            breakCooldown--;
        }
        if (mc.player.isUsingItem()) {
            return;
        }
        int code = keyCode(activateKey);
        if (code != 1 && !Combat.pressed(code)) {
            resetCooldowns();
            return;
        }
        if (!mc.player.getMainHandItem().is(Items.END_CRYSTAL)) {
            return;
        }
        if (mc.hitResult instanceof BlockHitResult blockHit) {
            placeCrystal(blockHit);
        } else if (mc.hitResult instanceof EntityHitResult entityHit) {
            breakCrystal(entityHit);
        }
    }

    private void placeCrystal(BlockHitResult hit) {
        if (hit.getType() != HitResult.Type.BLOCK || placeCooldown > 0) {
            return;
        }
        var pos = hit.getBlockPos();
        if (!crystalBase(pos) || !placeable(pos)) {
            return;
        }
        if (mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, hit).consumesAction()) {
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
        placeCooldown = placeDelay.getIntValue();
    }

    private void breakCrystal(EntityHitResult hit) {
        if (breakCooldown > 0) {
            return;
        }
        if (!(hit.getEntity() instanceof EndCrystal)) {
            return;
        }
        mc.gameMode.attack(mc.player, hit.getEntity());
        mc.player.swing(InteractionHand.MAIN_HAND);
        breakCooldown = breakDelay.getIntValue();
    }

    @Override
    public void use(Action action) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        if (!mc.player.getMainHandItem().is(Items.END_CRYSTAL)) {
            return;
        }
        if (mc.hitResult instanceof BlockHitResult blockHit
                && blockHit.getType() == HitResult.Type.BLOCK
                && crystalBase(blockHit.getBlockPos())) {
            action.cancel();
        }
    }
}
