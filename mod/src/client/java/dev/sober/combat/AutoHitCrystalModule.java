package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.KeySetting;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Switch from a weapon to obsidian and crystals: while the action key is
 * held (default right mouse) and you aim at a crystal base, it swaps to
 * obsidian, places it, swaps to a crystal, then hands off to Auto Crystal
 * to place and break it. Optionally refuses to start when the spot above
 * the base is blocked (Check place).
 */
public final class AutoHitCrystalModule extends SoberModule {

    private final KeySetting activateKey;
    private final BoolSetting checkPlace;
    private final NumberOption switchDelay;
    private final NumberOption placeDelay;
    private final BoolSetting workWithTotem;
    private final BoolSetting workWithCrystal;
    private final BoolSetting swordSwap;

    private int placeCooldown;
    private int switchCooldown;
    private boolean active;
    private boolean baseReady;
    private boolean selectedCrystal;

    public AutoHitCrystalModule() {
        super("Auto Hit Crystal", "Switch from a weapon to obsidian and crystals");
        group("Controls");
        activateKey = key("Action key", 1);
        group("Options");
        checkPlace = flag("Check place", false);
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 20.0, 0.0, 1.0);
        placeDelay = number("Place delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        workWithTotem = flag("Work with totem", false);
        workWithCrystal = flag("Work with crystal", false);
        swordSwap = flag("Sword swap", true);
    }

    private boolean clearAbove(net.minecraft.core.BlockPos pos) {
        var above = pos.above();
        if (!mc.level.getBlockState(above).isAir()) {
            return false;
        }
        var box = new AABB(above.getX(), above.getY(), above.getZ(),
                above.getX() + 1.0, above.getY() + 1.0, above.getZ() + 1.0);
        var entities = new java.util.ArrayList<>(mc.level.getEntities(null, box));
        entities.removeIf(entity -> entity instanceof net.minecraft.world.entity.item.ItemEntity);
        return entities.isEmpty();
    }

    private boolean hasItem(Item item) {
        var inventory = mc.player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (inventory.getItem(i).is(item)) {
                return true;
            }
        }
        return false;
    }

    private void reset() {
        placeCooldown = placeDelay.getIntValue();
        switchCooldown = switchDelay.getIntValue();
        active = false;
        baseReady = false;
        selectedCrystal = false;
    }

    @Override
    public void tick(Action action) {
        if (mc.gui.screen() != null || mc.player == null || mc.level == null || mc.gameMode == null) {
            return;
        }
        if (!Combat.pressed(keyCode(activateKey))) {
            reset();
            return;
        }
        if (!active
                && mc.hitResult instanceof BlockHitResult preHit
                && preHit.getType() == HitResult.Type.BLOCK
                && !clearAbove(preHit.getBlockPos())
                && checkPlace.get()) {
            return;
        }
        var held = mc.player.getMainHandItem();
        boolean weaponOk = held.is(ItemTags.SWORDS)
                || (workWithTotem.get() && held.is(Items.TOTEM_OF_UNDYING))
                || (workWithCrystal.get() && held.is(Items.END_CRYSTAL))
                || active;
        if (!weaponOk) {
            return;
        }
        if (!active && swordSwap.get() && mc.hitResult instanceof BlockHitResult blockHit
                && blockHit.getType() == HitResult.Type.BLOCK) {
            baseReady = false;
        }
        active = true;
        if (!baseReady) {
            if (!placeBase()) {
                return;
            }
        }
        if (!baseReady) {
            return;
        }
        if (!hasItem(Items.END_CRYSTAL) && !selectedCrystal) {
            if (switchCooldown > 0) {
                switchCooldown--;
                return;
            }
            selectedCrystal = InventoryUtils.selectHotbarItem(Items.END_CRYSTAL);
            switchCooldown = switchDelay.getIntValue();
            return;
        }
        if (hasItem(Items.END_CRYSTAL)) {
            AutoCrystalModule autoCrystal = Combat.find(AutoCrystalModule.class);
            if (autoCrystal != null && !autoCrystal.isEnabled()) {
                autoCrystal.tick(new Action());
            }
        }
    }

    /** Ensures an obsidian base is placed; true when staged to continue. */
    private boolean placeBase() {
        if (!(mc.hitResult instanceof BlockHitResult hit)) {
            return true;
        }
        if (hit.getType() == HitResult.Type.MISS) {
            return false;
        }
        BlockState state = mc.level.getBlockState(hit.getBlockPos());
        if (state.is(Blocks.OBSIDIAN)) {
            baseReady = true;
            return true;
        }
        if (state.is(Blocks.RESPAWN_ANCHOR)
                && state.getValue(BlockStateProperties.RESPAWN_ANCHOR_CHARGES) > 0) {
            return false;
        }
        if (!hasItem(Blocks.OBSIDIAN.asItem())) {
            if (switchCooldown > 0) {
                switchCooldown--;
                return false;
            }
            switchCooldown = switchDelay.getIntValue();
            InventoryUtils.selectHotbarItem(Blocks.OBSIDIAN.asItem());
            return false;
        }
        if (placeCooldown > 0) {
            placeCooldown--;
            return false;
        }
        if (mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, hit).consumesAction()) {
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
        placeCooldown = placeDelay.getIntValue();
        baseReady = true;
        return true;
    }

    @Override
    public void use(Action action) {
        if (!active || mc.player == null) {
            return;
        }
        var held = mc.player.getMainHandItem();
        if (held.is(Items.END_CRYSTAL) || held.is(Blocks.OBSIDIAN.asItem())) {
            if (!Combat.pressed(keyCode(activateKey))) {
                action.cancel();
            }
        }
    }

    @Override
    public void attack(Action action) {
        if (!active || mc.player == null) {
            return;
        }
        if (!mc.player.getMainHandItem().is(Items.END_CRYSTAL)) {
            return;
        }
        if (!Combat.pressed(keyCode(activateKey))) {
            action.cancel();
        }
    }
}
