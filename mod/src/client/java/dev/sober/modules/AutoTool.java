package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Auto Tool — switches to the best tool in the hotbar while mining.
 * Reconstructed from the original client: while the attack key is held
 * with a block targeted, the hotbar slot whose stack scores highest for
 * the targeted block becomes selected (mining speed, +1000 penalty for
 * right-speed-wrong-tool, efficiency squared plus one, silk touch bonus);
 * the previous slot is remembered and restored when mining stops.
 */
public class AutoTool extends Module {

    private final BoolSetting switchBack;
    private final BoolSetting antiBreak;
    private final IntSetting minDurability;
    private final BoolSetting preferSilk;
    private int previousSlot;

    public AutoTool() {
        super("Auto Tool", "Switches to the best tool in your hotbar while mining.", Category.BASE_FINDING);
        this.switchBack = add(new BoolSetting("Switch Back", "Goes back to your old slot when you stop mining.", true));
        this.antiBreak = add(new BoolSetting("Anti Break", "Never uses tools that are about to break.", true));
        this.minDurability = add(new IntSetting("Min Durability", "Durability a tool needs to still be used.", 10, 1, 100))
                .visible(() -> antiBreak.get());
        this.preferSilk = add(new BoolSetting("Prefer Silk Touch", "Takes silk touch tools when they mine just as fast.", false));
        this.previousSlot = -1;
    }

    @Override
    public void onDisable() {
        restore();
    }

    @Override
    public void onGameLeft() {
        previousSlot = -1;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.level == null || mc.gameMode == null) {
            return;
        }
        boolean mining = mc.options.keyAttack.isDown()
                && mc.gui.screen() == null
                && mc.hitResult != null
                && mc.hitResult.getType() == HitResult.Type.BLOCK;
        if (!mining || mc.player.isSpectator()) {
            restore();
            return;
        }

        BlockHitResult hit = (BlockHitResult) mc.hitResult;
        BlockState state = mc.level.getBlockState(hit.getBlockPos());
        if (state.isAir()) {
            return;
        }

        var inventory = mc.player.getInventory();
        int selected = inventory.getSelectedSlot();
        int best = selected;
        double bestScore = score(inventory.getItem(selected), state);
        for (int i = 0; i < 9; i++) {
            double s = score(inventory.getItem(i), state);
            if (s > bestScore + 0.001) {
                bestScore = s;
                best = i;
            }
        }
        if (best == selected) {
            return;
        }
        if (previousSlot == -1) {
            previousSlot = selected;
        }
        inventory.setSelectedSlot(best);
    }

    private double score(ItemStack stack, BlockState state) {
        if (antiBreak.get() && stack.isDamageableItem()
                && stack.getMaxDamage() - stack.getOrDefault(DataComponents.DAMAGE, 0) <= minDurability.intValue()) {
            return -1.0;
        }
        double speed = stack.getDestroySpeed(state);
        if (speed <= 1.0) {
            return 1.0;
        }
        if (!stack.isCorrectToolForDrops(state)) {
            speed += 1000.0;
        }
        var enchantments = mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        int efficiency = enchantments.get(Enchantments.EFFICIENCY.identifier())
                .map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, stack))
                .orElse(0);
        if (efficiency > 0) {
            speed += (double) efficiency * efficiency + 1.0;
        }
        if (preferSilk.get()) {
            int silk = enchantments.get(Enchantments.SILK_TOUCH.identifier())
                    .map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, stack))
                    .orElse(0);
            if (silk > 0) {
                speed += 0.5;
            }
        }
        return speed;
    }

    private void restore() {
        if (previousSlot != -1 && switchBack.get() && mc.player != null) {
            mc.player.getInventory().setSelectedSlot(previousSlot);
        }
        previousSlot = -1;
    }
}
