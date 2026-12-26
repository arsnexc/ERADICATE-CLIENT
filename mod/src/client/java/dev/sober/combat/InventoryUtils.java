package dev.sober.combat;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Predicate;

/**
 * Hotbar selection helpers for combat macros: select a slot by index, by
 * item type, or by predicate, syncing the carried-item packet.
 */
public final class InventoryUtils {

    private InventoryUtils() {
    }

    public static void selectHotbarSlot(int slot) {
        Minecraft mc = Minecraft.getInstance();
        if (slot < 0 || slot >= 9 || mc.player == null) {
            return;
        }
        mc.player.getInventory().setSelectedSlot(slot);
        if (mc.getConnection() != null) {
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(slot));
        }
    }

    public static boolean selectHotbarItem(Item item) {
        return choose(stack -> stack.is(item));
    }

    public static boolean selectItem(Item... items) {
        return choose(stack -> {
            for (Item item : items) {
                if (stack.is(item)) {
                    return true;
                }
            }
            return false;
        });
    }

    public static boolean selectStack(Predicate<ItemStack> predicate) {
        return choose(predicate);
    }

    public static boolean choose(Predicate<ItemStack> predicate) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return false;
        }
        var inventory = mc.player.getInventory();
        for (int slot = 0; slot < 9; slot++) {
            if (predicate.test(inventory.getItem(slot))) {
                selectHotbarSlot(slot);
                return true;
            }
        }
        return false;
    }
}
