package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Sells your whole inventory and armor with /sell, then pays all your money
 * to one player. Knows the sell menu, deposit clicking, the balance reply
 * and rate-limit waits; press the key again to cancel. Driven by a tick state
 * machine (the original used a worker thread over the same steps).
 */
public final class PanicPay extends Module {

    private static final Pattern VALID_NAME = Pattern.compile("\\.?[A-Za-z0-9_]{1,16}");
    private static final Pattern RATE_LIMIT = Pattern.compile("you need to wait another ([\\d.]+) seconds?");
    private static final Pattern MONEY_TOKEN = Pattern.compile("\\$?[\\d,]+(?:\\.\\d+)?[KkMmBbTt]?");
    private static final int CONFIRM_SLOT = 53;
    private static final int MAX_STRIKES = 2;
    private static final int MAX_SELL_ROUNDS = 6;
    private static final int[] ARMOR_MENU_SLOTS = {5, 6, 7, 8};
    private static final int OFFHAND_MENU_SLOT = 45;
    private static final long COMMAND_GAP_MS = 1000;
    private static final long OPEN_TIMEOUT_MS = 8000;
    private static final long REPLY_TIMEOUT_MS = 6000;

    private enum Phase {
        SELL_SNAPSHOT, OPEN_SELL, WAIT_SELL_MENU, DEPOSIT, WAIT_DEPOSIT,
        CONFIRM_CLICK, WAIT_AFTER_SELL, CLOSE_AFTER_SELL, WAIT_AFTER_CLOSE,
        RECOUNT, TAKE_OFF, TAKE_OFF_WAIT, READ_BALANCE, WAIT_BALANCE,
        PAY, WAIT_PAY, DONE
    }

    private enum Payment { PAID, POOR, FAILED, RETRY }

    private final StringSetting payTo;
    private final BooleanSetting sellArmor;
    private final BooleanSetting sellOffhand;

    private boolean running;
    private Phase phase = Phase.DONE;
    private long phaseDeadline;
    private long paidAt;
    private long poorAt;
    private long errorAt;
    private String errorText = "";
    private long holdUntil;
    private long balanceAt;
    private double balance;
    private String balanceText = "";
    private long lastCommandAt;
    private long sentAt;

    private String target = "";
    private boolean wantArmor;
    private boolean wantOffhand;
    private final Map<Item, Integer> strikes = new HashMap<>();
    private Map<Item, Integer> before = Map.of();
    private int soldTotal;
    private int sellRound;
    private int openTries;
    private int balanceTries;
    private int payTries;
    private boolean secondSellPass;

    public PanicPay() {
        super("Panic Order/Pay",
                "Sells your whole inventory and armor with /sell, then pays all your money to one player.",
                Category.DONUT);
        payTo = addSetting(new StringSetting("Pay To", ""));
        sellArmor = addSetting(new BooleanSetting("Sell Armor", true));
        sellOffhand = addSetting(new BooleanSetting("Sell Offhand", true));
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            if (!overlay) {
                onChat(message.getString());
            }
        });
    }

    @Override
    public void onEnable() {
        running = false;
        if (mc.player == null || mc.getConnection() == null) {
            warning("Join a server first.");
            setEnabled(false);
            return;
        }
        String name = payTo.get().trim();
        if (!VALID_NAME.matcher(name).matches()) {
            warning("Set Pay To to a player name first.");
            setEnabled(false);
            return;
        }
        if (name.equalsIgnoreCase(mc.player.getGameProfile().name())) {
            warning("Pay To is your own name.");
            setEnabled(false);
            return;
        }
        target = name;
        wantArmor = sellArmor.get();
        wantOffhand = sellOffhand.get();
        strikes.clear();
        soldTotal = 0;
        sellRound = 0;
        secondSellPass = false;
        lastCommandAt = 0;
        holdUntil = 0;
        balance = 0;
        balanceText = "";
        running = true;
        info("Panic Pay started: selling everything, then paying %s. Press the key again to cancel.", name);
        phase = Phase.SELL_SNAPSHOT;
        phaseDeadline = 0;
    }

    @Override
    public void onDisable() {
        boolean wasRunning = running;
        running = false;
        phase = Phase.DONE;
        if (wasRunning && mc.player != null
                && mc.player.containerMenu != mc.player.inventoryMenu) {
            mc.player.closeContainer();
        }
    }

    private void onChat(String raw) {
        if (!running) {
            return;
        }
        String text = raw.toLowerCase(Locale.ROOT).replace('§', '&');
        long now = System.currentTimeMillis();
        Matcher rate = RATE_LIMIT.matcher(text);
        if (rate.find()) {
            try {
                holdUntil = now + (long) Math.ceil(Double.parseDouble(rate.group(1)) * 1000.0) + 100;
            } catch (NumberFormatException ignored) {
            }
            return;
        }
        if (text.startsWith("you paid ")) {
            paidAt = now;
            return;
        }
        if (text.contains("enough money")) {
            poorAt = now;
            return;
        }
        boolean balanceLine = text.startsWith("you have $")
                || (text.startsWith("balance") && text.contains("$"));
        if (balanceLine) {
            int dollar = text.indexOf('$');
            if (dollar >= 0) {
                Matcher money = MONEY_TOKEN.matcher(text.substring(dollar));
                if (money.find()) {
                    String token = money.group();
                    double value = DonutUtils.parsePrice(token.startsWith("$") ? token.substring(1) : token);
                    if (value >= 0) {
                        balance = value;
                        balanceText = token;
                        balanceAt = now;
                    }
                }
            }
            return;
        }
        if (text.contains("not online") || text.contains("not found")
                || text.contains("cannot pay") || text.contains("can't pay")
                || text.contains("not a valid") || text.contains("invalid")
                || text.contains("doesn't exist") || text.contains("does not exist")) {
            errorText = raw;
            errorAt = now;
        }
    }

    @Override
    public void onTick() {
        if (!running || mc.player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        switch (phase) {
            case SELL_SNAPSHOT -> {
                before = inventoryCounts();
                if (before.isEmpty()) {
                    nextAfterSellRounds();
                } else {
                    openTries = 0;
                    phase = Phase.OPEN_SELL;
                }
            }
            case OPEN_SELL -> {
                if (commandReady(now)) {
                    sendCommand("sell");
                    phase = Phase.WAIT_SELL_MENU;
                    phaseDeadline = now + OPEN_TIMEOUT_MS;
                }
            }
            case WAIT_SELL_MENU -> {
                if (sellMenuOpen()) {
                    phaseDeadline = now + 150;
                    phase = Phase.DEPOSIT;
                } else if (now >= phaseDeadline) {
                    closeAll();
                    openTries++;
                    if (openTries >= 3) {
                        fail("The sell menu did not open");
                    } else {
                        phase = Phase.OPEN_SELL;
                    }
                }
            }
            case DEPOSIT -> {
                if (now >= phaseDeadline) {
                    depositItems();
                    phase = Phase.WAIT_DEPOSIT;
                    phaseDeadline = now + 100; // ~2 ticks
                }
            }
            case WAIT_DEPOSIT -> {
                if (now >= phaseDeadline) {
                    if (sellMenuOpen() && mc.player.containerMenu.getSlot(CONFIRM_SLOT) != null) {
                        DonutUtils.click(CONFIRM_SLOT, 0, ClickType.PICKUP);
                    }
                    phase = Phase.WAIT_AFTER_SELL;
                    phaseDeadline = now + 700;
                }
            }
            case WAIT_AFTER_SELL -> {
                if (now >= phaseDeadline) {
                    closeAll();
                    phase = Phase.WAIT_AFTER_CLOSE;
                    phaseDeadline = now + 400;
                }
            }
            case WAIT_AFTER_CLOSE -> {
                if (now >= phaseDeadline) {
                    phase = Phase.RECOUNT;
                }
            }
            case RECOUNT -> {
                recount();
                sellRound++;
                if (sellRound < MAX_SELL_ROUNDS) {
                    phase = Phase.SELL_SNAPSHOT;
                } else {
                    nextAfterSellRounds();
                }
            }
            case TAKE_OFF -> {
                List<Integer> slots = takeOffSlots();
                if (slots.isEmpty()) {
                    nextAfterSellRounds();
                } else {
                    closeAll();
                    for (int slot : slots) {
                        DonutUtils.click(slot, 0, ClickType.QUICK_MOVE);
                    }
                    phase = Phase.TAKE_OFF_WAIT;
                    phaseDeadline = now + 200; // ~4 ticks
                }
            }
            case TAKE_OFF_WAIT -> {
                if (now >= phaseDeadline) {
                    mc.player.closeContainer();
                    nextAfterSellRounds();
                }
            }
            case READ_BALANCE -> {
                if (commandReady(now)) {
                    sentAt = now;
                    sendCommand("bal");
                    phase = Phase.WAIT_BALANCE;
                    phaseDeadline = now + REPLY_TIMEOUT_MS;
                }
            }
            case WAIT_BALANCE -> {
                if (balanceAt >= sentAt) {
                    phase = Phase.PAY;
                    payTries = 0;
                } else if (now >= phaseDeadline) {
                    balanceTries++;
                    if (balanceTries >= 3) {
                        fail("Could not read your balance from /bal");
                    } else {
                        phase = Phase.READ_BALANCE;
                    }
                }
            }
            case PAY -> {
                if (balance < 1.0) {
                    warning("You have no money to pay.");
                    finish();
                } else if (commandReady(now)) {
                    sentAt = now;
                    sendCommand("pay " + target + " " + balanceText);
                    paidAt = 0;
                    poorAt = 0;
                    errorAt = 0;
                    phase = Phase.WAIT_PAY;
                    phaseDeadline = now + REPLY_TIMEOUT_MS;
                }
            }
            case WAIT_PAY -> {
                Payment result = paymentResult();
                if (result == Payment.PAID) {
                    info("Paid %s to %s.", balanceText, target);
                    finish();
                } else if (result == Payment.POOR) {
                    fail("Could not pay " + target + " " + balanceText + ": not enough money");
                } else if (result == Payment.FAILED) {
                    fail(errorText);
                } else if (result == Payment.RETRY && now >= phaseDeadline) {
                    payTries++;
                    if (payTries >= 3) {
                        fail("Could not pay " + target + " " + balanceText);
                    } else {
                        phase = Phase.PAY;
                    }
                }
            }
            case DONE -> {
            }
        }
    }

    private Payment paymentResult() {
        if (paidAt >= sentAt && paidAt > 0) {
            return Payment.PAID;
        }
        if (poorAt >= sentAt && poorAt > 0) {
            return Payment.POOR;
        }
        if (errorAt >= sentAt && errorAt > 0) {
            return Payment.FAILED;
        }
        if (holdUntil > sentAt) {
            return Payment.RETRY;
        }
        return Payment.RETRY;
    }

    private void nextAfterSellRounds() {
        if (!secondSellPass && (wantArmor || wantOffhand)) {
            phase = Phase.TAKE_OFF;
            return;
        }
        if (phase == Phase.TAKE_OFF || phase == Phase.TAKE_OFF_WAIT || secondSellPass) {
            // fall through to the paid message once, then pay
            if (!secondSellPass) {
                secondSellPass = true;
                phase = Phase.SELL_SNAPSHOT;
                sellRound = 0;
                announceSold();
                return;
            }
        }
        announceSold();
        balanceTries = 0;
        phase = Phase.READ_BALANCE;
    }

    private void announceSold() {
        info("Sold %d %s, paying %s.", soldTotal, soldTotal == 1 ? "item" : "items", target);
    }

    private void fail(String message) {
        warning(message + ", stopped.");
        finish();
    }

    private void finish() {
        phase = Phase.DONE;
        if (running && isActive()) {
            setEnabled(false);
        }
        running = false;
    }

    private boolean commandReady(long now) {
        return now >= Math.max(holdUntil, lastCommandAt + COMMAND_GAP_MS);
    }

    private void sendCommand(String command) {
        DonutUtils.command(command);
        lastCommandAt = System.currentTimeMillis();
    }

    private void closeAll() {
        if (mc.gui.screen() instanceof AbstractContainerScreen) {
            mc.player.closeContainer();
        }
    }

    private Map<Item, Integer> inventoryCounts() {
        Map<Item, Integer> counts = new HashMap<>();
        for (int i = 0; i < 36; i++) {
            var stack = mc.player.getInventory().getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            Item item = stack.getItem();
            if (strikes.getOrDefault(item, 0) >= MAX_STRIKES) {
                continue;
            }
            counts.merge(item, stack.getCount(), Integer::sum);
        }
        return counts;
    }

    private void recount() {
        Map<Item, Integer> after = inventoryCounts();
        for (Map.Entry<Item, Integer> entry : before.entrySet()) {
            int now = after.getOrDefault(entry.getKey(), 0);
            if (now >= entry.getValue()) {
                int strikesNow = strikes.merge(entry.getKey(), 1, Integer::sum);
                if (strikesNow == MAX_STRIKES) {
                    warning("Could not sell %s, skipping it.",
                            entry.getKey().getDescription().getString());
                }
            } else {
                soldTotal += entry.getValue() - now;
            }
        }
    }

    private void depositItems() {
        List<Integer> toClick = new ArrayList<>();
        for (Slot slot : mc.player.containerMenu.slots) {
            if (!(slot.container instanceof Container)) {
                continue;
            }
            if (slot.getItem().isEmpty() || slot.index >= 36) {
                continue;
            }
            if (strikes.getOrDefault(slot.getItem().getItem(), 0) >= MAX_STRIKES) {
                continue;
            }
            toClick.add(slot.index);
        }
        for (int menuSlot : toClick) {
            DonutUtils.click(menuSlot, 0, ClickType.QUICK_MOVE);
        }
    }

    private List<Integer> takeOffSlots() {
        List<Integer> slots = new ArrayList<>();
        if (wantArmor) {
            for (int menuSlot : ARMOR_MENU_SLOTS) {
                if (!mc.player.inventoryMenu.getSlot(menuSlot).getItem().isEmpty()) {
                    slots.add(menuSlot);
                }
            }
        }
        if (wantOffhand
                && !mc.player.inventoryMenu.getSlot(OFFHAND_MENU_SLOT).getItem().isEmpty()) {
            slots.add(OFFHAND_MENU_SLOT);
        }
        return slots;
    }

    private boolean sellMenuOpen() {
        if (mc.player == null || mc.player.containerMenu == mc.player.inventoryMenu) {
            return false;
        }
        if (!(mc.gui.screen() instanceof AbstractContainerScreen)) {
            return false;
        }
        int foreign = 0;
        for (Slot slot : mc.player.containerMenu.slots) {
            if (!(slot.container instanceof net.minecraft.world.entity.player.Inventory)) {
                foreign++;
            }
        }
        return foreign > 53;
    }

    @Override
    public String getInfoString() {
        return running ? "panic" : null;
    }
}
