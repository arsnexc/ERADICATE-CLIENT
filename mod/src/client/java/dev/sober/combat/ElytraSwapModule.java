package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.KeySetting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.function.Predicate;

/**
 * On the action key, swaps between an elytra and a chestplate: selects the
 * other piece (moving it into the configured hotbar slot if needed), uses
 * it to equip, then restores the previous hotbar slot.
 */
public final class ElytraSwapModule extends SoberModule {

    private final KeySetting activateKey;
    private final NumberOption delay;
    private final BoolSetting switchBack;
    private final NumberOption switchDelay;
    private final BoolSetting moveToSlot;
    private final NumberOption elytraSlot;
    private boolean active;
    private boolean used;
    private boolean selected;
    private int ticks;
    private int restoreTicks;
    private int activationCooldown;
    private int previousSlot = 1;

    public ElytraSwapModule() {
        super("Elytra Swap (Combat)", "Switch between wings and chest armor");
        group("Controls");
        activateKey = key("Action key", 71);
        group("Timing");
        delay = number("Delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        switchBack = flag("Switch back", true);
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        moveToSlot = flag("Move to slot", true);
        elytraSlot = number("Elytra slot", 1.0, 9.0, 9.0, 1.0);
    }

    @Override
    public void onEnable() {
        reset();
    }

    private void reset() {
        previousSlot = 1;
        ticks = 0;
        restoreTicks = 0;
        selected = false;
        used = false;
        active = false;
    }

    @Override
    public void tick(Action action) {
        if (mc.gui.screen() != null || mc.player == null || mc.level == null || mc.gameMode == null) {
            return;
        }
        if (activationCooldown > 0) {
            activationCooldown--;
        } else if (Combat.pressed(keyCode(activateKey))) {
            active = true;
            activationCooldown = 4;
        }
        if (!active) {
            return;
        }
        if (previousSlot == 1) {
            previousSlot = mc.player.getInventory().getSelectedSlot();
        }
        if (ticks < delay.getIntValue()) {
            ticks++;
            return;
        }
        boolean wearingElytra = mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
        Predicate<Item> predicate = wearingElytra
                ? ItemUtils::isChestArmor
                : item -> item == Items.ELYTRA;
        if (!selected) {
            if (InventoryUtils.selectStack(stack -> predicate.test(stack.getItem()))) {
                selected = true;
            } else if (moveToSlot.get()) {
                int found = -1;
                for (int slot = 9; slot < 35; slot++) {
                    if (predicate.test(mc.player.getInventory().getItem(slot).getItem())) {
                        found = slot;
                        break;
                    }
                }
                if (found == -1) {
                    reset();
                    return;
                }
                mc.gameMode.handleContainerInput(
                        mc.player.inventoryMenu.containerId,
                        found,
                        elytraSlot.getIntValue() - 1,
                        ContainerInput.SWAP,
                        mc.player);
                ticks = 0;
                return;
            } else {
                reset();
                return;
            }
        }
        if (!used) {
            mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
            mc.player.swing(InteractionHand.MAIN_HAND);
            used = true;
        }
        if (switchBack.get()) {
            if (restoreTicks < switchDelay.getIntValue()) {
                restoreTicks++;
                return;
            }
            InventoryUtils.selectHotbarSlot(previousSlot);
        }
        reset();
    }
}
