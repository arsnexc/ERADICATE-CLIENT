package dev.sober.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.function.Predicate;

/**
 * Shared combat helpers: weapon detection (swords, axes, tridents, maces)
 * and hotbar slot lookup by item predicate.
 */
public final class CombatItems {

    private CombatItems() {
    }

    public static boolean isWeapon(ItemStack stack) {
        return stack.is(ItemTags.SWORDS)
                || stack.is(ItemTags.AXES)
                || stack.is(Items.TRIDENT)
                || stack.is(Items.MACE);
    }

    /** First hotbar slot (0–8) whose stack matches, or -1. */
    public static int hotbarSlot(Predicate<ItemStack> predicate) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return -1;
        }
        for (int slot = 0; slot < 9; slot++) {
            if (predicate.test(mc.player.getInventory().getItem(slot))) {
                return slot;
            }
        }
        return -1;
    }
}
