package dev.sober.combat;

import dev.sober.setting.KeySetting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import org.lwjgl.glfw.GLFW;

/**
 * Run a two-anchor placement sequence: aiming at obsidian with anchor and
 * glowstone in the hotbar, pressing the action key (G by default) selects
 * the anchor, swaps to glowstone, interacts twice, then switches to the
 * totem slot — advancing one stage per switch delay.
 */
public final class DoubleAnchorModule extends SoberModule {

    private final KeySetting activateKey;
    private final NumberOption switchDelay;
    private final NumberOption totemSlot;
    private int delayTicks;
    private int stage;
    private boolean active;

    public DoubleAnchorModule() {
        super("Double Anchor", "Run a two-anchor placement sequence");
        group("Controls");
        activateKey = key("Action key", GLFW.GLFW_KEY_G);
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 20.0, 0.0, 1.0);
        group("Options");
        totemSlot = number("Totem slot", 1.0, 9.0, 1.0, 1.0);
    }

    @Override
    public void tick(Action action) {
        if (mc.gui.screen() != null || mc.player == null || mc.level == null || mc.gameMode == null) {
            return;
        }
        if (!hasMaterials()) {
            return;
        }
        if (!active) {
            int code = keyCode(activateKey);
            if (code != 1 && Combat.pressed(code)) {
                active = true;
            } else {
                delayTicks = 0;
                return;
            }
        }
        if (!(mc.hitResult instanceof BlockHitResult hit)
                || !mc.level.getBlockState(hit.getBlockPos()).is(Blocks.OBSIDIAN)) {
            active = false;
            delayTicks = 0;
            return;
        }
        if (delayTicks < switchDelay.getIntValue()) {
            delayTicks++;
            return;
        }
        switch (stage) {
            case 0 -> InventoryUtils.selectHotbarItem(Items.RESPAWN_ANCHOR);
            case 1 -> InventoryUtils.selectHotbarItem(Items.GLOWSTONE);
            case 2 -> interact(hit);
            case 3 -> {
                interact(hit);
                interact(hit);
            }
            case 4 -> InventoryUtils.selectHotbarSlot(totemSlot.getIntValue() - 1);
            default -> {
                active = false;
                stage = 0;
                delayTicks = 0;
                return;
            }
        }
        stage++;
        delayTicks = 0;
    }

    private boolean hasMaterials() {
        boolean anchor = false;
        boolean glowstone = false;
        for (int i = 0; i < 9; i++) {
            var stack = mc.player.getInventory().getItem(i);
            anchor |= stack.is(Items.RESPAWN_ANCHOR);
            glowstone |= stack.is(Items.GLOWSTONE);
        }
        return anchor && glowstone;
    }

    private void interact(BlockHitResult hit) {
        if (mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, hit).consumesAction()) {
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }
}
