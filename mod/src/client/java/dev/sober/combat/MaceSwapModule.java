package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

/**
 * Swaps to a mace on attack, preferring Wind Burst / Breach enchanted maces
 * when only one of those filters is enabled, then restores the prior slot.
 */
public final class MaceSwapModule extends SoberModule {

    private final BoolSetting windBurst;
    private final BoolSetting breach;
    private final BoolSetting onlySword;
    private final BoolSetting onlyAxe;
    private final BoolSetting switchBack;
    private final NumberOption switchDelay;
    private boolean restoring;
    private int previousSlot = 1;
    private int restoreTicks;

    public MaceSwapModule() {
        super("Mace Swap", "Equip a mace during a falling attack");
        group("Options");
        windBurst = flag("Wind burst", true);
        breach = flag("Breach", true);
        onlySword = flag("Only sword", false);
        onlyAxe = flag("Only axe", false);
        switchBack = flag("Switch back", true);
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 20.0, 0.0, 1.0);
    }

    @Override
    public void onEnable() {
        reset();
    }

    private void reset() {
        previousSlot = 1;
        restoreTicks = 0;
        restoring = false;
    }

    private static boolean hasEnchant(ItemStack stack, ResourceKey<Enchantment> key) {
        return stack.getEnchantments().keySet().stream().anyMatch(holder -> holder.is(key));
    }

    @Override
    public void attack(Action action) {
        if (mc.player == null) {
            return;
        }
        ItemStack held = mc.player.getMainHandItem();
        boolean isSword = held.is(ItemTags.SWORDS);
        boolean isAxe = held.is(ItemTags.AXES);
        if (onlySword.get() && onlyAxe.get()) {
            if (!isSword && !isAxe) {
                return;
            }
        } else if (onlySword.get()) {
            if (!isSword) {
                return;
            }
        } else if (onlyAxe.get()) {
            if (!isAxe) {
                return;
            }
        }
        if (previousSlot == 1) {
            previousSlot = mc.player.getInventory().getSelectedSlot();
        }
        if (windBurst.get().equals(breach.get())) {
            InventoryUtils.selectHotbarItem(Items.MACE);
        } else if (windBurst.get()) {
            InventoryUtils.selectStack(stack -> hasEnchant(stack, Enchantments.WIND_BURST));
        } else {
            InventoryUtils.selectStack(stack -> hasEnchant(stack, Enchantments.BREACH));
        }
        restoring = true;
    }

    @Override
    public void tick(Action action) {
        if (mc.gui.screen() != null || mc.player == null || !restoring) {
            return;
        }
        if (switchBack.get()) {
            if (restoreTicks >= switchDelay.getIntValue()) {
                InventoryUtils.selectHotbarSlot(previousSlot);
            } else {
                restoreTicks++;
                return;
            }
        }
        reset();
    }
}
