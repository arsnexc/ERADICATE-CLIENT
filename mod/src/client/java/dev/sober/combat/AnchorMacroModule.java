package dev.sober.combat;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Charge and use a targeted respawn anchor while holding use (right
 * mouse) with a shield in the offhand: swaps to glowstone to charge the
 * anchor, then to the detonate slot to set it off, with per-step delays.
 */
public final class AnchorMacroModule extends SoberModule {

    private final NumberOption switchDelay;
    private final NumberOption chargeDelay;
    private final NumberOption detonateDelay;
    private final NumberOption detonateSlot;
    private int switchTicks;
    private int chargeTicks;
    private int detonateTicks;

    public AnchorMacroModule() {
        super("Anchor Macro", "Charge and use a targeted anchor while holding use");
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 20.0, 0.0, 1.0);
        chargeDelay = number("Charge delay", 0.0, 20.0, 0.0, 1.0);
        detonateDelay = number("Detonate delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        detonateSlot = number("Detonate slot", 1.0, 9.0, 1.0, 1.0);
    }

    @Override
    public void onEnable() {
        detonateTicks = 0;
        chargeTicks = 0;
        switchTicks = 0;
    }

    private static boolean isFood(ItemStack stack) {
        return stack.getItem().getDefaultInstance().has(DataComponents.FOOD);
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null || mc.level == null || mc.gameMode == null || mc.gui.screen() != null) {
            return;
        }
        var held = mc.player.getMainHandItem();
        var offhand = mc.player.getOffhandItem();
        if (!Combat.pressed(1)) {
            return;
        }
        if (isFood(held) || isFood(offhand)) {
            return;
        }
        if (held.getItem() instanceof ShieldItem || !(offhand.getItem() instanceof ShieldItem)) {
            return;
        }
        if (!(mc.hitResult instanceof BlockHitResult hit)) {
            return;
        }
        var state = mc.level.getBlockState(hit.getBlockPos());
        if (!state.is(Blocks.RESPAWN_ANCHOR)) {
            return;
        }
        mc.options.keyUse.setDown(false);
        if (state.getValue(BlockStateProperties.RESPAWN_ANCHOR_CHARGES) == 0) {
            charge(hit);
        } else {
            detonate(hit);
        }
    }

    private void charge(BlockHitResult hit) {
        if (!mc.player.getMainHandItem().is(Items.GLOWSTONE)) {
            if (switchTicks >= switchDelay.getIntValue()) {
                switchTicks = 0;
                InventoryUtils.selectHotbarItem(Items.GLOWSTONE);
            } else {
                switchTicks++;
                return;
            }
        }
        if (!mc.player.getMainHandItem().is(Items.GLOWSTONE)) {
            return;
        }
        if (chargeTicks >= chargeDelay.getIntValue()) {
            chargeTicks = 0;
            interact(hit);
        } else {
            chargeTicks++;
        }
    }

    private void detonate(BlockHitResult hit) {
        int slot = detonateSlot.getIntValue() - 1;
        if (mc.player.getInventory().getSelectedSlot() != slot) {
            if (switchTicks >= switchDelay.getIntValue()) {
                switchTicks = 0;
                mc.player.getInventory().setSelectedSlot(slot);
            } else {
                switchTicks++;
                return;
            }
        }
        if (mc.player.getInventory().getSelectedSlot() != slot) {
            return;
        }
        if (detonateTicks >= detonateDelay.getIntValue()) {
            detonateTicks = 0;
            interact(hit);
        } else {
            detonateTicks++;
        }
    }

    private void interact(BlockHitResult hit) {
        if (mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, hit).consumesAction()) {
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }
}
