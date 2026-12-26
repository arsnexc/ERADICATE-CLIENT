package dev.sober.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Item;

/**
 * Thin facade over {@link InventoryUtils} kept from the original combat
 * API. (The original's focused-slot accessor needs its SlotAccess mixin
 * and is not ported.)
 */
public final class Inventory {

    private Inventory() {
    }

    public static boolean selectHotbarItem(Minecraft mc, Item item) {
        return InventoryUtils.selectHotbarItem(item);
    }
}
