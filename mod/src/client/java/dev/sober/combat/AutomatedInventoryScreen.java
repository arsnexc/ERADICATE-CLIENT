package dev.sober.combat;

import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.ContainerInput;
import com.mojang.blaze3d.platform.InputConstants;

/**
 * Headless inventory screen used by AutoInvTotem so its container clicks
 * run against a real inventory menu while swallowing manual slot clicks
 * and key presses.
 */
public class AutomatedInventoryScreen extends InventoryScreen {

    public AutomatedInventoryScreen(Player player) {
        super(player);
    }

    @Override
    protected void slotClicked(Slot slot, int slotId, int button, ContainerInput clickType) {
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return false;
    }
}
