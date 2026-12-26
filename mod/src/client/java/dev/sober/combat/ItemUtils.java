package dev.sober.combat;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.enchantment.Enchantment;

/**
 * Enchantment queries (regular or stored, for enchanted books) and chest
 * armor detection used by the combat macros.
 */
public final class ItemUtils {

    private ItemUtils() {
    }

    private static ItemEnchantments enchantments(ItemStack stack) {
        if (stack.is(Items.ENCHANTED_BOOK)) {
            return stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        }
        return stack.getEnchantments();
    }

    public static boolean hasEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        if (stack.isEmpty()) {
            return false;
        }
        for (var entry : enchantments(stack).entrySet()) {
            if (entry.getKey().value() == enchantment.value()) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasExactEnchantmentLevel(ItemStack stack, Holder<Enchantment> enchantment, int level) {
        if (stack.isEmpty()) {
            return false;
        }
        for (var entry : enchantments(stack).entrySet()) {
            if (entry.getKey().value() == enchantment.value() && entry.getIntValue() == level) {
                return true;
            }
        }
        return false;
    }

    public static void copyEnchantments(ItemStack stack, Object2IntMap<Holder<Enchantment>> target) {
        target.clear();
        if (stack.isEmpty()) {
            return;
        }
        for (var entry : enchantments(stack).entrySet()) {
            target.put(entry.getKey(), entry.getIntValue());
        }
    }

    public static boolean isChestArmor(Item item) {
        var equippable = item.getDefaultInstance().get(DataComponents.EQUIPPABLE);
        return equippable != null
                && equippable.slot() == net.minecraft.world.entity.EquipmentSlot.CHEST
                && item != Items.ELYTRA;
    }
}
