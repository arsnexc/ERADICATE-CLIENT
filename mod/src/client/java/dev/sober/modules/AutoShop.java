package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.util.DonutUtils;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Automatically buys the chosen item from /shop: opens the shop category,
 * clicks the item, then the quantity/confirm buttons, repeat for the set
 * number of stacks, then empties the inventory by dropping the items or by
 * delivering them to the best paying /order.
 */
public final class AutoShop extends Module {

    /** Item -> [category slot, item slot] in the /shop GUI. */
    private static final Map<Item, int[]> SHOP_SLOTS = new LinkedHashMap<>();

    static {
        SHOP_SLOTS.put(Items.ENDER_CHEST, new int[]{11, 9});
        SHOP_SLOTS.put(Items.ENDER_PEARL, new int[]{11, 10});
        SHOP_SLOTS.put(Items.END_STONE, new int[]{11, 11});
        SHOP_SLOTS.put(Items.DRAGON_BREATH, new int[]{11, 12});
        SHOP_SLOTS.put(Items.END_ROD, new int[]{11, 13});
        SHOP_SLOTS.put(Items.CHORUS_FRUIT, new int[]{11, 14});
        SHOP_SLOTS.put(Items.POPPED_CHORUS_FRUIT, new int[]{11, 15});
        SHOP_SLOTS.put(Items.SHULKER_SHELL, new int[]{11, 16});
        SHOP_SLOTS.put(Items.SHULKER_BOX, new int[]{11, 17});
        SHOP_SLOTS.put(Items.BLAZE_ROD, new int[]{12, 9});
        SHOP_SLOTS.put(Items.NETHER_WART, new int[]{12, 10});
        SHOP_SLOTS.put(Items.GLOWSTONE_DUST, new int[]{12, 11});
        SHOP_SLOTS.put(Items.MAGMA_CREAM, new int[]{12, 12});
        SHOP_SLOTS.put(Items.GHAST_TEAR, new int[]{12, 13});
        SHOP_SLOTS.put(Items.QUARTZ, new int[]{12, 14});
        SHOP_SLOTS.put(Items.SOUL_SAND, new int[]{12, 15});
        SHOP_SLOTS.put(Items.MAGMA_BLOCK, new int[]{12, 16});
        SHOP_SLOTS.put(Items.CRYING_OBSIDIAN, new int[]{12, 17});
        SHOP_SLOTS.put(Items.OBSIDIAN, new int[]{13, 9});
        SHOP_SLOTS.put(Items.END_CRYSTAL, new int[]{13, 10});
        SHOP_SLOTS.put(Items.RESPAWN_ANCHOR, new int[]{13, 11});
        SHOP_SLOTS.put(Items.GLOWSTONE, new int[]{13, 12});
        SHOP_SLOTS.put(Items.TOTEM_OF_UNDYING, new int[]{13, 13});
        SHOP_SLOTS.put(Items.GOLDEN_APPLE, new int[]{13, 15});
        SHOP_SLOTS.put(Items.EXPERIENCE_BOTTLE, new int[]{13, 16});
        SHOP_SLOTS.put(Items.TIPPED_ARROW, new int[]{13, 17});
        SHOP_SLOTS.put(Items.POTATO, new int[]{14, 9});
        SHOP_SLOTS.put(Items.SWEET_BERRIES, new int[]{14, 10});
        SHOP_SLOTS.put(Items.MELON_SLICE, new int[]{14, 11});
        SHOP_SLOTS.put(Items.CARROT, new int[]{14, 12});
        SHOP_SLOTS.put(Items.APPLE, new int[]{14, 13});
        SHOP_SLOTS.put(Items.COOKED_CHICKEN, new int[]{14, 14});
        SHOP_SLOTS.put(Items.COOKED_BEEF, new int[]{14, 15});
        SHOP_SLOTS.put(Items.GOLDEN_CARROT, new int[]{14, 16});
        SHOP_SLOTS.put(Items.ENCHANTED_GOLDEN_APPLE, new int[]{14, 17});
    }

    private final ItemSetting item;
    private final ModeSetting mode;
    private final NumberSetting amount;
    private final NumberSetting delay;
    private final NumberSetting dropDelay;

    private int wait;
    private int bought;
    private boolean buying;
    private boolean emptying;
    private int categorySyncId = 1;
    private int orderSyncId = 1;

    public AutoShop() {
        super("Auto Shop", "Automatically buys the chosen item from /shop.", Category.DONUT);
        item = add(new ItemSetting("Item",
                "Item to buy from /shop (item id, e.g. ender_pearl).", Items.SHULKER_BOX));
        mode = addSetting(new ModeSetting("Mode", "Drop", "Drop", "Order"));
        amount = addSetting(new NumberSetting("Amount", 36.0f, 1.0f, 36.0f));
        delay = addSetting(new NumberSetting("Delay", 2.0f, 0.0f, 20.0f));
        dropDelay = addSetting(new NumberSetting("Drop Delay", 1.0f, 0.0f, 20.0f));
        dropDelay.visibleWhen(() -> mode.get().equals("Drop"));
    }

    @Override
    public void onEnable() {
        wait = 0;
        bought = 0;
        buying = false;
        emptying = false;
        categorySyncId = 1;
        orderSyncId = 1;
    }

    @Override
    public void onTick() {
        if (wait > 0) {
            wait--;
            return;
        }
        int[] slots = SHOP_SLOTS.get(item.getItem());
        if (slots == null) {
            return;
        }
        if (emptying) {
            if (mode.get().equals("Drop")) {
                dropItems();
            } else {
                deliverItems();
            }
            return;
        }
        if (!(mc.player.containerMenu instanceof ChestMenu chest)) {
            buying = false;
            categorySyncId = 1;
            DonutUtils.command("shop");
            wait = 20;
            return;
        }
        if (chest.getRowCount() != 3) {
            mc.player.closeContainer();
            wait = 10;
            return;
        }
        if (buying) {
            if (chest.containerId == categorySyncId) {
                wait = 1;
                return;
            }
            if (chest.getSlot(slots[1]).getItem().is(item.getItem())) {
                DonutUtils.click(chest.containerId, 17, 0, ContainerInput.PICKUP);
                DonutUtils.click(chest.containerId, 23, 0, ContainerInput.PICKUP);
                wait = (int) delay.get();
                bought++;
                if (bought >= amount.get()) {
                    bought = 0;
                    buying = false;
                    emptying = true;
                }
            } else {
                buying = false;
            }
            return;
        }
        if (chest.getSlot(slots[1]).getItem().is(item.getItem())) {
            DonutUtils.click(chest.containerId, slots[1], 0, ContainerInput.PICKUP);
            buying = true;
            categorySyncId = chest.containerId;
        } else {
            DonutUtils.click(chest.containerId, slots[0], 0, ContainerInput.PICKUP);
        }
        wait = (int) delay.get();
    }

    private void dropItems() {
        if (mc.player.containerMenu instanceof ChestMenu) {
            mc.player.closeContainer();
            wait = 3;
            return;
        }
        if (mc.gui.screen() == null) {
            mc.gui.setScreen(new InventoryScreen(mc.player));
            wait = 1;
            return;
        }
        for (int i = 0; i < 36; i++) {
            if (!mc.player.getInventory().getItem(i).is(item.getItem())) {
                continue;
            }
            int menuSlot = i < 9 ? i + 36 : i;
            DonutUtils.click(mc.player.inventoryMenu.containerId, menuSlot, 1, ContainerInput.THROW);
            if (dropDelay.get() > 0) {
                wait = (int) dropDelay.get();
                return;
            }
        }
        mc.gui.setScreen(null);
        emptying = false;
    }

    private void deliverItems() {
        if (!hasItem()) {
            if (mc.player.containerMenu instanceof ChestMenu) {
                mc.player.closeContainer();
            }
            emptying = false;
            orderSyncId = 1;
            wait = 10;
            return;
        }
        if (!(mc.player.containerMenu instanceof ChestMenu chest)) {
            DonutUtils.command("order " + new ItemStack(item.getItem()).getHoverName().getString());
            wait = 20;
            return;
        }
        switch (chest.getRowCount()) {
            case 6 -> {
                if (orderSyncId == 1) {
                    pickOrder(chest);
                } else {
                    depositScan(chest);
                }
            }
            case 3 -> {
                DonutUtils.click(chest.containerId, 15, 0, ContainerInput.PICKUP);
                orderSyncId = -1; // next 6-row GUI is the deposit one
                wait = 10;
            }
            default -> {
                mc.player.closeContainer();
                wait = 10;
            }
        }
    }

    private void depositScan(ChestMenu chest) {
        int start = chest.getRowCount() * 9;
        for (int i = start; i < chest.slots.size(); i++) {
            if (chest.getSlot(i).getItem().is(item.getItem())) {
                DonutUtils.click(chest.containerId, i, 1, ContainerInput.QUICK_MOVE);
                wait = (int) delay.get();
                return;
            }
        }
        mc.player.closeContainer();
        orderSyncId = 1;
        wait = 10;
    }

    private void pickOrder(ChestMenu chest) {
        if (chest.containerId == orderSyncId) {
            wait = 2;
            return;
        }
        ItemStack sort = chest.getSlot(47).getItem();
        if (sort.isEmpty()) {
            mc.player.closeContainer();
            emptying = false;
            wait = 5;
            return;
        }
        if (!DonutUtils.isSortActive(sort, "Most Money Per Item")) {
            DonutUtils.click(chest.containerId, 47, 1, ContainerInput.QUICK_MOVE);
            wait = 2;
            return;
        }
        for (int i = 0; i < 45; i++) {
            if (chest.getSlot(i).getItem().is(item.getItem())) {
                DonutUtils.click(chest.containerId, i, 1, ContainerInput.QUICK_MOVE);
                orderSyncId = chest.containerId;
                wait = 2;
                return;
            }
        }
        mc.player.closeContainer();
        emptying = false;
        wait = 10;
    }

    private boolean hasItem() {
        for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getItem(i).is(item.getItem())) {
                return true;
            }
        }
        return false;
    }
}
