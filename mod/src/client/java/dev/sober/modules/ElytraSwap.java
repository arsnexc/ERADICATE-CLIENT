package dev.sober.modules;

import dev.sober.gui.Notifications;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.modules.elytrafly.ElytraFlyInventory;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.KeySetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantments;
import org.lwjgl.glfw.GLFW;

/**
 * Swaps between your chestplate and elytra with one key. Pressing the key
 * queues a swap that waits until you are standing still (no movement keys,
 * not sprinting, not using an item) for up to 20 ticks, then equips the
 * best chestplate (or the most durable elytra) from your inventory,
 * skipping anything bound by Curse of Binding. If you took the elytra off
 * a chestplate, landing (after the landing delay) swaps back.
 */
public final class ElytraSwap extends Module {

    private static final int[] SOURCE_INDICES;
    private static final int MAX_WAIT_TICKS = 20;

    static {
        int[] indices = new int[37];
        for (int i = 0; i < 36; i++) {
            indices[i] = i;
        }
        indices[36] = 40;
        SOURCE_INDICES = indices;
    }

    private final KeySetting key;
    private final BooleanSetting swapBackOnLanding;
    private final NumberSetting landingDelay;

    private boolean pending;
    private int pendingTicks;
    private boolean armed;
    private boolean glided;
    private int groundTicks;
    private int settleTicks;
    private int storedIndex = -1;
    private Item storedItem;
    private boolean keyWasDown;

    public ElytraSwap() {
        super("elytra-swap", "Elytra Swap", "Swaps between your chestplate and elytra with one key.", Category.MOVEMENT);
        key = addSetting("key", new KeySetting("Key", -1));
        swapBackOnLanding = addSetting("swap-back-on-landing", new BooleanSetting("Swap Back on Landing", true));
        landingDelay = addSetting("landing-delay", new NumberSetting("Landing Delay", 4.0f, 0.0f, 20.0f).step(0.1f));
        landingDelay.visibleWhen(() -> swapBackOnLanding.get());
    }

    @Override
    public void onEnable() {
        reset();
    }

    @Override
    public void onDisable() {
        reset();
    }

    private void reset() {
        pending = false;
        pendingTicks = 0;
        disarm();
    }

    private void disarm() {
        armed = false;
        glided = false;
        groundTicks = 0;
        settleTicks = 0;
        storedIndex = -1;
        storedItem = null;
    }

    @Override
    public void onTick() {
        pollKey();
        Player player = mc.player;
        if (player == null || mc.level == null || mc.gameMode == null) {
            reset();
            return;
        }
        if (!pending) {
            if (armed) {
                followFlight(player);
            }
            return;
        }
        String busy = busyReason(player);
        if (busy == null && mc.gui.screen() == null && swap(player)) {
            pending = false;
            return;
        }
        if (busy == null) {
            busy = "you kept moving";
        }
        pendingTicks++;
        if (pendingTicks > MAX_WAIT_TICKS) {
            pending = false;
            warn("Swap skipped, " + busy);
        }
    }

    private void pollKey() {
        int code = key.value();
        boolean down = false;
        if (code >= 0 && mc.player != null && mc.gui.screen() == null) {
            long window = mc.getWindow().handle();
            down = code >= 1000
                    ? GLFW.glfwGetMouseButton(window, code - 1000) == GLFW.GLFW_PRESS
                    : GLFW.glfwGetKey(window, code) == GLFW.GLFW_PRESS;
        }
        if (down && !keyWasDown && mc.player != null && mc.gui.screen() == null) {
            pending = true;
            pendingTicks = 0;
        }
        keyWasDown = down;
    }

    private String busyReason(Player player) {
        if (player.isUsingItem()) {
            return "you kept using an item";
        }
        return null;
    }

    private void followFlight(Player player) {
        if (!swapBackOnLanding.get()
                || !ElytraFlyInventory.isElytra(player.getItemBySlot(EquipmentSlot.CHEST))) {
            disarm();
            return;
        }
        if (player.isFallFlying()) {
            glided = true;
            groundTicks = 0;
            return;
        }
        if (!glided) {
            return;
        }
        if (!player.onGround() && !player.isInWater()) {
            groundTicks = 0;
            return;
        }
        groundTicks++;
        if (groundTicks < (int) landingDelay.get()) {
            return;
        }
        if (mc.gui.screen() != null || !inventoryReady(player) || busyReason(player) != null) {
            return;
        }
        if (isBound(player, player.getItemBySlot(EquipmentSlot.CHEST))) {
            disarm();
            return;
        }
        int index = chestplateToEquip(player);
        if (index == -1) {
            warn("Can't swap back, no chestplate left in your inventory");
            disarm();
            return;
        }
        if (!clickSafe(player)) {
            settleTicks++;
            if (settleTicks > MAX_WAIT_TICKS) {
                warn("Swap back skipped, you kept moving");
                disarm();
            } else {
                idleInput();
            }
            return;
        }
        if (!equip(player, index)) {
            warn("Swap failed, the item didn't move into the chest slot");
        }
        disarm();
    }

    private boolean swap(Player player) {
        if (player.isSpectator()) {
            return true;
        }
        if (!inventoryReady(player)) {
            warn("Swap skipped, close the open container first");
            return true;
        }
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        if (isBound(player, chest)) {
            warn("Can't swap, your chest piece has Curse of Binding");
            return true;
        }
        if (ElytraFlyInventory.isElytra(chest)) {
            int index = chestplateToEquip(player);
            if (index == -1) {
                warn("Can't swap, no chestplate in your inventory");
                disarm();
                return true;
            }
            if (!clickSafe(player)) {
                idleInput();
                return false;
            }
            if (!equip(player, index)) {
                warn("Swap failed, the item didn't move into the chest slot");
            }
            disarm();
            return true;
        }
        int index = findElytra(player);
        if (index == -1) {
            warn("Can't swap, no usable elytra in your inventory");
            return true;
        }
        if (!clickSafe(player)) {
            idleInput();
            return false;
        }
        boolean wasChestplate = isChestplate(chest);
        Item previousItem = chest.getItem();
        if (!equip(player, index)) {
            warn("Swap failed, the item didn't move into the chest slot");
            return true;
        }
        disarm();
        if (wasChestplate) {
            armed = swapBackOnLanding.get();
            storedIndex = index;
            storedItem = previousItem;
        }
        return true;
    }

    private int chestplateToEquip(Player player) {
        if (storedIndex >= 0 && storedItem != null) {
            ItemStack stack = player.getInventory().getItem(storedIndex);
            if (stack.is(storedItem) && !isBound(player, stack)) {
                return storedIndex;
            }
        }
        return findBestChestplate(player);
    }

    private static boolean equip(Player player, int index) {
        Item item = player.getInventory().getItem(index).getItem();
        Minecraft.getInstance().getConnection().send(
                new ServerboundSetCarriedItemPacket(player.getInventory().getSelectedSlot()));
        ElytraFlyInventory.moveToChest(index);
        return player.getItemBySlot(EquipmentSlot.CHEST).is(item);
    }

    private static boolean inventoryReady(Player player) {
        return player.inventoryMenu.getCarried().isEmpty();
    }

    private static boolean isBound(Player player, ItemStack stack) {
        if (player.hasInfiniteMaterials() || stack.isEmpty()) {
            return false;
        }
        return stack.getEnchantments().keySet().stream()
                .anyMatch(holder -> holder.is(Enchantments.BINDING_CURSE));
    }

    private static int findElytra(Player player) {
        int best = -1;
        int bestDurability = -1;
        for (int index : SOURCE_INDICES) {
            ItemStack stack = player.getInventory().getItem(index);
            if (!ElytraFlyInventory.isElytra(stack) || isBound(player, stack)) {
                continue;
            }
            int durability = durabilityLeft(stack);
            if (durability > bestDurability) {
                best = index;
                bestDurability = durability;
            }
        }
        return best;
    }

    private static int findBestChestplate(Player player) {
        int best = -1;
        double bestScore = -1.0;
        int bestDurability = -1;
        for (int index : SOURCE_INDICES) {
            ItemStack stack = player.getInventory().getItem(index);
            if (!isChestplate(stack) || isBound(player, stack)) {
                continue;
            }
            double score = armorScore(stack);
            int durability = durabilityLeft(stack);
            if (score > bestScore || (score == bestScore && durability > bestDurability)) {
                best = index;
                bestScore = score;
                bestDurability = durability;
            }
        }
        return best;
    }

    private static boolean isChestplate(ItemStack stack) {
        if (stack.isEmpty() || ElytraFlyInventory.isElytra(stack)) {
            return false;
        }
        var equippable = stack.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.slot() == EquipmentSlot.CHEST;
    }

    private static double armorScore(ItemStack stack) {
        ItemAttributeModifiers modifiers = stack.getOrDefault(
                DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        double score = 0.0;
        for (var entry : modifiers.modifiers()) {
            if (entry.slot() != EquipmentSlotGroup.CHEST) {
                continue;
            }
            if (entry.attribute() == Attributes.ARMOR || entry.attribute() == Attributes.ARMOR_TOUGHNESS) {
                score += entry.modifier().amount();
            }
        }
        return score;
    }

    private static int durabilityLeft(ItemStack stack) {
        if (!stack.isDamageableItem()) {
            return Integer.MAX_VALUE;
        }
        return stack.getMaxDamage() - stack.getDamageValue();
    }

    /** Safe to click inventory only when no movement input is in flight. */
    private static boolean clickSafe(Player player) {
        return !player.isSprinting()
                && !Minecraft.getInstance().options.keyUp.isDown()
                && !Minecraft.getInstance().options.keyDown.isDown()
                && !Minecraft.getInstance().options.keyLeft.isDown()
                && !Minecraft.getInstance().options.keyRight.isDown()
                && !Minecraft.getInstance().options.keyJump.isDown()
                && !Minecraft.getInstance().options.keyShift.isDown();
    }

    private static void idleInput() {
        var options = Minecraft.getInstance().options;
        options.keyUp.setDown(false);
        options.keyDown.setDown(false);
        options.keyLeft.setDown(false);
        options.keyRight.setDown(false);
        options.keyJump.setDown(false);
        options.keyShift.setDown(false);
        options.keySprint.setDown(false);
    }

    private void warn(String message) {
        Notifications.push("Elytra Swap", message, Notifications.Type.WARNING);
    }

}
