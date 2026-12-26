package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

/**
 * Swaps to a spear on attack, preferring Lunge then Sharpness enchanted
 * spears when those filters are enabled, then restores the prior slot.
 */
public final class SpearSwapModule extends SoberModule {

    private static final Item[] SPEARS = {
            Items.WOODEN_SPEAR,
            Items.STONE_SPEAR,
            Items.COPPER_SPEAR,
            Items.GOLDEN_SPEAR,
            Items.IRON_SPEAR,
            Items.DIAMOND_SPEAR,
            Items.NETHERITE_SPEAR,
    };

    private final BoolSetting lunge;
    private final BoolSetting sharpness;
    private final BoolSetting onlySword;
    private final BoolSetting onlyAxe;
    private final BoolSetting switchBack;
    private final NumberOption switchDelay;
    private boolean restoring;
    private int previousSlot = 1;
    private int restoreTicks;

    public SpearSwapModule() {
        super("Spear Swap", "Switch to a spear for an attack");
        group("Options");
        lunge = flag("Lunge", true);
        sharpness = flag("Sharpness", false);
        onlySword = flag("Only sword", false);
        onlyAxe = flag("Only axe", false);
        switchBack = flag("Switch back", true);
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 20.0, 1.0, 1.0);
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

    private boolean holdingSpear() {
        for (Item spear : SPEARS) {
            if (mc.player.getMainHandItem().is(spear)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasEnchant(ItemStack stack, ResourceKey<Enchantment> key) {
        return stack.getEnchantments().keySet().stream().anyMatch(holder -> holder.is(key));
    }

    private boolean selectEnchanted(ResourceKey<Enchantment> key) {
        return InventoryUtils.selectStack(stack -> {
            for (Item spear : SPEARS) {
                if (stack.is(spear)) {
                    return hasEnchant(stack, key);
                }
            }
            return false;
        });
    }

    @Override
    public void attack(Action action) {
        if (mc.player == null || holdingSpear()) {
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
        boolean selected = false;
        if (lunge.get()) {
            selected = selectEnchanted(Enchantments.LUNGE);
        }
        if (!selected && sharpness.get()) {
            selected = selectEnchanted(Enchantments.SHARPNESS);
        }
        if (!selected) {
            for (Item spear : SPEARS) {
                if (InventoryUtils.selectHotbarItem(spear)) {
                    break;
                }
            }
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
