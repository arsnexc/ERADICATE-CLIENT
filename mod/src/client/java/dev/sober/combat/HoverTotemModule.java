package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;

import java.lang.reflect.Field;

/**
 * Equip a hovered inventory totem: while your inventory screen is open
 * and you hover a totem, it swaps into your offhand (or into the chosen
 * hotbar slot when the offhand already holds a totem), after the tick
 * delay, optionally switching your selected slot first.
 */
public final class HoverTotemModule extends SoberModule {

    private final NumberOption tickDelay;
    private final BoolSetting hotbarTotem;
    private final NumberOption hotbarSlot;
    private final BoolSetting autoSwitch;
    private int remainingTicks;

    public HoverTotemModule() {
        super("Hover Totem", "Equip a hovered inventory totem");
        group("Timing");
        tickDelay = number("Tick delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        hotbarTotem = flag("Hotbar totem", true);
        hotbarSlot = number("Hotbar slot", 1.0, 9.0, 1.0, 1.0);
        autoSwitch = flag("Auto switch", false);
    }

    @Override
    public void onEnable() {
        resetDelay();
    }

    private void resetDelay() {
        remainingTicks = tickDelay.getIntValue();
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null || mc.gameMode == null) {
            return;
        }
        if (!(mc.gui.screen() instanceof InventoryScreen screen)) {
            resetDelay();
            return;
        }
        Slot hovered = focusedSlot(screen);
        if (hovered == null) {
            return;
        }
        int slot = hotbarSlot.getIntValue() - 1;
        if (autoSwitch.get()) {
            mc.player.getInventory().setSelectedSlot(slot);
        }
        if (!hovered.getItem().is(Items.TOTEM_OF_UNDYING)) {
            return;
        }
        if (remainingTicks > 0) {
            remainingTicks--;
            return;
        }
        int button;
        if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
            if (!hotbarTotem.get() || !mc.player.getInventory().getItem(slot).is(Items.TOTEM_OF_UNDYING)) {
                return;
            }
            button = slot;
        } else {
            button = 40;
        }
        int menuSlot = screen.getMenu().slots.indexOf(hovered);
        if (menuSlot < 0) {
            return;
        }
        mc.gameMode.handleContainerInput(
                screen.getMenu().containerId, menuSlot, button, ContainerInput.SWAP, mc.player);
        resetDelay();
    }

    /** The slot under the cursor (accessed reflectively; field is protected). */
    private static Slot focusedSlot(AbstractContainerScreen<?> screen) {
        try {
            Field field = AbstractContainerScreen.class.getDeclaredField("hoveredSlot");
            field.setAccessible(true);
            return (Slot) field.get(screen);
        } catch (ReflectiveOperationException | ClassCastException e) {
            return null;
        }
    }
}
