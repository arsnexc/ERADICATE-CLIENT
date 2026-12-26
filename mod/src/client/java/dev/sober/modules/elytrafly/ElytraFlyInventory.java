package dev.sober.modules.elytrafly;

import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Equippable;

import java.util.function.Predicate;

/**
 * Inventory helpers for ElytraFly: slot search, quick-move item transfers
 * between inventory indices and inventory-menu slot ids, hotbar swaps with
 * packet sync, and chestplate/elytra equipping for Chest Swap.
 */
public final class ElytraFlyInventory {

    public static final int OFFHAND = 40;
    private static final int CHEST_ARMOR_ID = 6;
    private static int previousSlot = -1;

    private ElytraFlyInventory() {
    }

    public static int find(Predicate<ItemStack> predicate) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return -1;
        }
        return find(predicate, 0, player.getInventory().getContainerSize() - 1);
    }

    public static int find(Predicate<ItemStack> predicate, int from, int to) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return -1;
        }
        var inventory = player.getInventory();
        for (int i = from; i <= to; i++) {
            if (predicate.test(inventory.getItem(i))) {
                return i;
            }
        }
        return -1;
    }

    public static int findInHotbar(Predicate<ItemStack> predicate) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return -1;
        }
        if (predicate.test(player.getOffhandItem())) {
            return OFFHAND;
        }
        return find(predicate, 0, 8);
    }

    public static boolean isHotbar(int index) {
        return index >= 0 && index <= 8;
    }

    public static void moveToHotbar(int index, int hotbarSlot) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        move(player, indexToId(player, index), indexToId(player, hotbarSlot));
    }

    public static void moveToChest(int index) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        int id = indexToId(player, index);
        if (id == -1) {
            return;
        }
        move(player, id, CHEST_ARMOR_ID);
    }

    private static void move(Player player, int fromId, int toId) {
        var gameMode = Minecraft.getInstance().gameMode;
        if (gameMode == null || fromId == -1 || toId == -1) {
            return;
        }
        var menu = player.inventoryMenu;
        boolean wasEmpty = menu.getCarried().isEmpty();
        gameMode.handleInventoryMouseClick(menu.containerId, fromId, 0, ClickType.QUICK_MOVE, player);
        gameMode.handleInventoryMouseClick(menu.containerId, toId, 0, ClickType.QUICK_MOVE, player);
        if (wasEmpty && !menu.getCarried().isEmpty()) {
            gameMode.handleInventoryMouseClick(menu.containerId, fromId, 0, ClickType.QUICK_MOVE, player);
        }
    }

    /** Inventory index → inventory-menu slot id (player inventory open). */
    private static int indexToId(Player player, int index) {
        if (player.inventoryMenu != player.inventoryMenu) {
            return -1;
        }
        if (index >= 0 && index <= 8) {
            return 36 + index;
        }
        if (index >= 9 && index < 36) {
            return index;
        }
        if (index >= 36 && index <= 39) {
            return 8 - (index - 36);
        }
        if (index == OFFHAND) {
            return 45;
        }
        return -1;
    }

    public static boolean swap(int slot, boolean save) {
        if (slot == OFFHAND) {
            return true;
        }
        if (slot < 0 || slot > 8) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null || mc.gameMode == null) {
            return false;
        }
        if (save) {
            if (previousSlot == -1) {
                previousSlot = player.getInventory().getSelectedSlot();
            }
        } else {
            previousSlot = -1;
        }
        player.getInventory().setSelectedSlot(slot);
        if (mc.getConnection() != null) {
            mc.getConnection().send(new ServerboundSetCarriedItemPacket(slot));
        }
        return true;
    }

    public static boolean swapBack() {
        if (previousSlot == -1) {
            return false;
        }
        boolean result = swap(previousSlot, false);
        previousSlot = -1;
        return result;
    }

    public static boolean isElytra(ItemStack stack) {
        return stack.has(DataComponents.GLIDER);
    }

    private static boolean isChestEquippable(ItemStack stack) {
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.slot() == EquipmentSlot.CHEST;
    }

    public static void chestSwap() {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (isElytra(chest)) {
            equipChestplate(player);
            return;
        }
        if (isChestEquippable(chest)) {
            equipElytra(player);
            return;
        }
        if (!equipChestplate(player)) {
            equipElytra(player);
        }
    }

    private static boolean equipChestplate(Player player) {
        int found = -1;
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (isChestEquippable(stack) && !isElytra(stack)) {
                found = i;
            }
        }
        if (found == -1) {
            return false;
        }
        equip(player, found);
        return true;
    }

    private static void equipElytra(Player player) {
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            if (isElytra(inventory.getItem(i))) {
                equip(player, i);
                return;
            }
        }
    }

    private static void equip(Player player, int index) {
        if (indexToId(player, index) == -1) {
            return;
        }
        moveToChest(index);
    }
}
