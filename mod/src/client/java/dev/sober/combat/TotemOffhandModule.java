package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.item.Items;

/**
 * Switches to a hotbar totem and equips it offhand (swap-with-mainhand
 * action), optionally switching back afterwards, with configurable delays
 * and an optional health check.
 */
public final class TotemOffhandModule extends SoberModule {

    private final NumberOption switchDelay;
    private final NumberOption equipDelay;
    private final BoolSetting switchBack;
    private final BoolSetting healthCheck;
    private final NumberOption healthThreshold;

    private int remainingTicks;
    private int previousSlot = -1;
    private boolean running;
    private boolean equipWaiting;
    private boolean swapped;

    public TotemOffhandModule() {
        super("Totem Offhand", "Switch to a hotbar totem and equip it offhand");
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 5.0, 0.0, 1.0);
        equipDelay = number("Equip delay", 1.0, 5.0, 1.0, 1.0);
        group("Options");
        switchBack = flag("Switch back", false);
        healthCheck = flag("Health check", false);
        healthThreshold = number("Health threshold", 2.0, 20.0, 1.0, 0.5);
    }

    @Override
    public void onEnable() {
        reset();
    }

    private void reset() {
        remainingTicks = 0;
        previousSlot = -1;
        swapped = false;
        equipWaiting = false;
        running = false;
    }

    @Override
    public void tick(Action action) {
        if (mc.gui.screen() != null || mc.player == null || mc.getConnection() == null) {
            return;
        }
        if (remainingTicks > 0) {
            remainingTicks--;
            return;
        }
        if (!running) {
            if (mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
                return;
            }
            if (healthCheck.get() && mc.player.getHealth() > healthThreshold.getDoubleValue()) {
                return;
            }
            reset();
            running = true;
            remainingTicks = switchDelay.getIntValue();
            return;
        }
        if (previousSlot == -1) {
            previousSlot = mc.player.getInventory().getSelectedSlot();
        }
        if (!InventoryUtils.selectHotbarItem(Items.TOTEM_OF_UNDYING)) {
            reset();
            return;
        }
        if (!equipWaiting) {
            remainingTicks = equipDelay.getIntValue();
            equipWaiting = true;
            return;
        }
        if (!swapped) {
            mc.getConnection().send(new ServerboundPlayerActionPacket(
                    ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_MAINHAND, BlockPos.ZERO, Direction.UP));
            swapped = true;
            if (switchBack.get()) {
                remainingTicks = switchDelay.getIntValue();
            } else {
                reset();
            }
            return;
        }
        if (previousSlot != -1) {
            InventoryUtils.selectHotbarSlot(previousSlot);
        }
        reset();
    }
}
