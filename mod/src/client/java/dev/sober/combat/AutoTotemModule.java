package dev.sober.combat;

import dev.sober.setting.EnumSetting;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

/**
 * Moves an inventory totem into the offhand. In Always mode it refills
 * whenever the offhand lacks a totem (with the configured delay between
 * attempts); in On Pop mode it refills after a totem pop.
 */
public final class AutoTotemModule extends SoberModule {

    private static final int OFFHAND_INDEX = 40;

    private final EnumSetting<TotemMode> mode;
    private final NumberOption delay;
    private int countdown;
    private boolean popPending;

    public AutoTotemModule() {
        super("Auto Totem", "Move an inventory totem to the offhand");
        group("Options");
        mode = choice("Mode", TotemMode.ALWAYS);
        group("Timing");
        delay = number("Delay", 0.0, 5.0, 1.0, 1.0);
    }

    @Override
    public void onDisable() {
        popPending = false;
        countdown = 0;
    }

    @Override
    public void pop(Action action) {
        if (mode.getEnum() != TotemMode.ON_POP || mc.player == null) {
            return;
        }
        popPending = true;
        countdown = delay.getIntValue();
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null || mc.gameMode == null) {
            return;
        }
        if (mc.gui.screen() != null || !mc.player.inventoryMenu.getCarried().isEmpty()) {
            return;
        }
        if (mode.getEnum() == TotemMode.ON_POP) {
            if (!popPending) {
                return;
            }
            if (countdown > 0) {
                countdown--;
                return;
            }
            popPending = false;
            equipTotem();
            return;
        }
        if (mc.player.getInventory().getItem(OFFHAND_INDEX).is(Items.TOTEM_OF_UNDYING)) {
            countdown = delay.getIntValue();
            return;
        }
        if (countdown > 0) {
            countdown--;
            return;
        }
        if (equipTotem()) {
            countdown = delay.getIntValue();
        }
    }

    private boolean equipTotem() {
        int index = findInventoryItem(Items.TOTEM_OF_UNDYING);
        if (index == -1) {
            return false;
        }
        int menuSlot = index < 9 ? 36 + index : index;
        mc.gameMode.handleContainerInput(
                mc.player.inventoryMenu.containerId, menuSlot, OFFHAND_INDEX, ContainerInput.SWAP, mc.player);
        mc.player.closeContainer();
        return true;
    }

    public int findInventoryItem(Item item) {
        if (mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 36; i++) {
            ItemStack stack = mc.player.getInventory().getItem(i);
            if (stack.is(item)) {
                return i;
            }
        }
        return -1;
    }
}
