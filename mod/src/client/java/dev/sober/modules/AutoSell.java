package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

/**
 * Automatically sells the chosen item. In Sell mode it opens /sell and
 * deposits matching stacks (only the first stack's exact variant per
 * round, so variants never mix) until none are left. In Order mode it
 * opens /order for the item, sorts by Most Money Per Item, opens the best
 * order, and delivers into it. Between rounds it waits a few ticks so the
 * server GUI can catch up.
 */
public final class AutoSell extends Module {

    private final ModeSetting mode;
    private final ItemSetting item;
    private final StringSetting targetPlayer;
    private final NumberSetting delay;
    private final BooleanSetting quickDeliver;
    private int wait;

    public AutoSell() {
        super("Auto Sell", "Automatically sells the chosen item via /sell or /order.", Category.DONUT);
        mode = addSetting(new ModeSetting("Mode", "Sell", "Sell", "Order"));
        item = add(new ItemSetting("Item", "Item to sell (item id, e.g. sea_pickle).", Items.SEA_PICKLE));
        targetPlayer = addSetting(new StringSetting("Order Player", ""));
        targetPlayer.visibleWhen(() -> mode.get().equals("Order"));
        delay = addSetting(new NumberSetting("Delay", 2.0f, 0.0f, 20.0f));
        quickDeliver = addSetting(new BooleanSetting("Quick Deliver", true));
    }

    private boolean orderMode() {
        return mode.get().equals("Order");
    }

    @Override
    public void onEnable() {
        wait = 0;
    }

    @Override
    public void onTick() {
        if (wait > 0) {
            wait--;
            return;
        }
        if (mc.player == null) {
            return;
        }
        ChestMenu chest = null;
        if (mc.gui.screen() instanceof net.minecraft.client.gui.screens.inventory.AbstractContainerScreen<?> containerScreen
                && containerScreen.getMenu() instanceof ChestMenu cm) {
            chest = cm;
        }
        if (chest != null) {
            if (orderMode()) {
                if (chest.getRowCount() == 6) {
                    pickOrder(chest);
                } else if (chest.getRowCount() == 3) {
                    DonutUtils.click(chest.containerId, 15, 1, ContainerInput.QUICK_MOVE);
                    wait = 10;
                }
            } else {
                depositItems(chest);
            }
        } else {
            openGui();
        }
    }

    private void openGui() {
        if (!hasItem(item.getItem())) {
            wait = 20;
            return;
        }
        if (!orderMode()) {
            DonutUtils.command("sell");
        } else {
            var key = BuiltInRegistries.ITEM.getKey(item.getItem());
            String id = key == null ? "" : key.getPath();
            String cmd = "order " + id;
            if (!targetPlayer.get().isBlank()) {
                cmd += " " + targetPlayer.get().trim();
            }
            DonutUtils.command(cmd);
        }
        wait = 20;
    }

    private boolean hasItem(Item target) {
        for (int i = 0; i < mc.player.getInventory().getContainerSize(); i++) {
            if (mc.player.getInventory().getItem(i).is(target)) {
                return true;
            }
        }
        return false;
    }

    private void depositItems(ChestMenu menu) {
        int start = menu.getRowCount() * 9;
        List<Integer> slots = new ArrayList<>();
        ItemStack first = ItemStack.EMPTY;
        for (int i = start; i < menu.slots.size(); i++) {
            ItemStack stack = menu.getSlot(i).getItem();
            if (stack.isEmpty() || !stack.is(item.getItem())) {
                continue;
            }
            if (first.isEmpty()) {
                first = stack;
            }
            if (ItemStack.isSameItemSameComponents(first, stack)) {
                slots.add(i);
            }
        }
        if (slots.isEmpty()) {
            mc.player.closeContainer();
            wait = 10;
            return;
        }
        if (!quickDeliver.get() && delay.get() != 0.0f) {
            DonutUtils.click(menu.containerId, slots.getFirst(), 0, ContainerInput.QUICK_MOVE);
            wait = (int) delay.get();
            return;
        }
        for (int slot : slots) {
            DonutUtils.click(menu.containerId, slot, 0, ContainerInput.QUICK_MOVE);
        }
        wait = 5;
    }

    private void pickOrder(ChestMenu menu) {
        ItemStack sort = menu.getSlot(47).getItem();
        if (sort.isEmpty()) {
            wait = 2;
            return;
        }
        if (!DonutUtils.isSortActive(sort, "Most Money Per Item")) {
            DonutUtils.click(menu.containerId, 47, 1, ContainerInput.QUICK_MOVE);
            wait = 5;
            return;
        }
        for (int i = 0; i < 45; i++) {
            if (menu.getSlot(i).getItem().is(item.getItem())) {
                DonutUtils.click(menu.containerId, i, 1, ContainerInput.QUICK_MOVE);
                wait = 10;
                return;
            }
        }
        mc.player.closeContainer();
        wait = 40;
    }
}
