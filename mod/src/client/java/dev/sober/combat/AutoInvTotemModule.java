package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Refills the offhand (and optionally the held hotbar slot) with totems
 * from the main inventory, optionally opening a headless inventory screen
 * to do it. In On Pop mode it waits for a totem pop first.
 */
public final class AutoInvTotemModule extends SoberModule {

    public enum Mode {
        ALWAYS("Always"),
        ON_POP("On Pop");

        private final String label;

        Mode(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final EnumSetting<Mode> mode;
    private final NumberOption delay;
    private final BoolSetting hotbar;
    private final NumberOption totemSlot;
    private final BoolSetting autoSwitch;
    private final BoolSetting forceTotem;
    private final BoolSetting autoOpen;
    private final NumberOption stayOpenFor;

    private int delayTicks = -1;
    private int closeTicks = -1;
    private boolean popPending;

    public AutoInvTotemModule() {
        super("Auto Inventory Totem", "Refill offhand and hotbar from the inventory screen");
        group("Options");
        mode = choice("Mode", Mode.ALWAYS);
        group("Timing");
        delay = number("Delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        hotbar = flag("Hotbar", true);
        totemSlot = number("Totem slot", 1.0, 9.0, 1.0, 1.0);
        autoSwitch = flag("Auto switch", false);
        forceTotem = flag("Force totem", false);
        autoOpen = flag("Auto open", false);
        stayOpenFor = number("Stay open for", 0.0, 20.0, 0.0, 1.0);
    }

    @Override
    public void onEnable() {
        closeTicks = -1;
        delayTicks = -1;
        popPending = false;
    }

    @Override
    public void onDisable() {
        popPending = false;
    }

    @Override
    public void pop(Action action) {
        if (mode.getEnum() == Mode.ON_POP && mc.player != null) {
            popPending = true;
            delayTicks = delay.getIntValue();
        }
    }

    public boolean needsInventory() {
        if (mc.player == null || !(mc.gui.screen() instanceof AutomatedInventoryScreen)) {
            return false;
        }
        boolean offhandTotem = mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
        boolean slotTotem = mc.player.getInventory().getItem(totemSlot.getIntValue() - 1).is(Items.TOTEM_OF_UNDYING);
        if (offhandTotem && (!hotbar.get() || slotTotem)) {
            return false;
        }
        return randomTotemSlot() != -1;
    }

    public boolean isComplete() {
        if (mc.player == null || !(mc.gui.screen() instanceof AutomatedInventoryScreen)) {
            return false;
        }
        if (!mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        return !hotbar.get()
                || mc.player.getInventory().getItem(totemSlot.getIntValue() - 1).is(Items.TOTEM_OF_UNDYING);
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null || mc.gameMode == null) {
            return;
        }
        if (mode.getEnum() == Mode.ON_POP && !popPending) {
            return;
        }
        if (needsInventory() && autoOpen.get()) {
            mc.gui.setScreen(new AutomatedInventoryScreen(mc.player));
        }
        if (!(mc.gui.screen() instanceof AbstractContainerScreen<?> screen)) {
            closeTicks = -1;
            delayTicks = -1;
            return;
        }
        if (delayTicks == -1) {
            delayTicks = delay.getIntValue();
        }
        if (closeTicks == -1) {
            closeTicks = stayOpenFor.getIntValue();
        }
        if (delayTicks > 0) {
            delayTicks--;
        }
        if (autoSwitch.get()) {
            mc.player.getInventory().setSelectedSlot(totemSlot.getIntValue() - 1);
        }
        if (delayTicks > 0) {
            return;
        }
        int containerId = screen.getMenu().containerId;
        if (!mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
            int slot = randomTotemSlot();
            if (slot == -1) {
                return;
            }
            mc.gameMode.handleContainerInput(containerId, slot, 40, ContainerInput.SWAP, mc.player);
            popPending = false;
            return;
        }
        var mainHand = mc.player.getMainHandItem();
        if (hotbar.get() && (mainHand.isEmpty() || (forceTotem.get() && !mainHand.is(Items.TOTEM_OF_UNDYING)))) {
            int slot = randomTotemSlot();
            if (slot == -1) {
                return;
            }
            mc.gameMode.handleContainerInput(containerId, slot,
                    mc.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, mc.player);
            return;
        }
        if (!isComplete() || !autoOpen.get()) {
            return;
        }
        if (closeTicks > 0) {
            closeTicks--;
            return;
        }
        mc.gui.screen().onClose();
        closeTicks = stayOpenFor.getIntValue();
    }

    private int randomTotemSlot() {
        List<Integer> candidates = new ArrayList<>();
        for (int i = 9; i < 36; i++) {
            if (mc.player.getInventory().getItem(i).is(Items.TOTEM_OF_UNDYING)) {
                candidates.add(i);
            }
        }
        if (candidates.isEmpty()) {
            return -1;
        }
        return candidates.get(new Random().nextInt(candidates.size()));
    }
}
