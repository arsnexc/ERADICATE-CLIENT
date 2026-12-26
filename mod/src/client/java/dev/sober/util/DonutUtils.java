package dev.sober.util;

import io.eradicate.client.mixin.PlayerTabListAccessor;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Shared helpers for the DonutSMP server modules: price parsing/formatting
 * from shop tooltips, container clicks, chat commands, and detecting
 * whether the current server is a Donut server (by saved server address,
 * server brand, or the tab-list header/footer).
 */
public final class DonutUtils {

    private static final Minecraft mc = Minecraft.getInstance();
    private static final Pattern PRICE_LINE = Pattern.compile("(?i).*price\\s*:.*");
    private static final Pattern PRICE_NUMBER =
            Pattern.compile("(\\d+(?:\\.\\d+)?)\\s*([KMBT])?", Pattern.CASE_INSENSITIVE);
    private static final TextColor WHITE = TextColor.fromLegacyFormat(ChatFormatting.WHITE);
    private static long donutCheckedAt;
    private static boolean donut;

    private DonutUtils() {
    }

    /** Parses "1.5M", "$2,000", "300K" style prices; -1 when unparsable. */
    public static double parsePrice(String s) {
        if (s == null) {
            return -1.0;
        }
        String text = s.trim().replace(",", "").replace("$", "").toUpperCase(Locale.ROOT);
        if (text.isEmpty()) {
            return -1.0;
        }
        double multiplier = 1.0;
        char last = text.charAt(text.length() - 1);
        switch (last) {
            case 'K' -> multiplier = 1_000.0;
            case 'M' -> multiplier = 1_000_000.0;
            case 'B' -> multiplier = 1_000_000_000.0;
            case 'T' -> multiplier = 1_000_000_000_000.0;
            default -> {
            }
        }
        if (multiplier != 1.0) {
            text = text.substring(0, text.length() - 1).trim();
        }
        try {
            return Double.parseDouble(text) * multiplier;
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }

    /** Formats a price compactly: 1.50B / 2.50M / 3.50K / plain below 1000. */
    public static String formatPrice(double price) {
        if (price >= 1_000_000_000.0) {
            return String.format(Locale.ROOT, "%.2fB", price / 1_000_000_000.0);
        }
        if (price >= 1_000_000.0) {
            return String.format(Locale.ROOT, "%.2fM", price / 1_000_000.0);
        }
        if (price >= 1000.0) {
            return String.format(Locale.ROOT, "%.2fK", price / 1000.0);
        }
        return String.format(Locale.ROOT, "%.2f", price);
    }

    public static List<Component> tooltip(ItemStack stack) {
        if (mc.level == null || mc.player == null) {
            return List.of();
        }
        return stack.getTooltipLines(Item.TooltipContext.of(mc.level), mc.player, TooltipFlag.NORMAL);
    }

    /** Extracts the "Price: $X" value from an item's tooltip, or -1. */
    public static double extractPrice(ItemStack stack) {
        for (Component line : tooltip(stack)) {
            String text = line.getString();
            if (!PRICE_LINE.matcher(text).matches()) {
                continue;
            }
            String rest = text.substring(text.indexOf(':') + 1).replace(",", "").replace("$", "");
            Matcher number = PRICE_NUMBER.matcher(rest);
            if (!number.find()) {
                continue;
            }
            String suffix = number.group(2) == null ? "" : number.group(2);
            return parsePrice(number.group(1) + suffix);
        }
        return -1.0;
    }

    /**
     * True when a tooltip line contains {@code needle} rendered in white —
     * Donut shop GUIs mark the active sort/filter that way.
     */
    public static boolean isSortActive(ItemStack stack, String needle) {
        for (Component line : tooltip(stack)) {
            if (!line.getString().contains(needle)) {
                continue;
            }
            AtomicBoolean found = new AtomicBoolean(false);
            line.visit((style, text) -> {
                if (text.contains(needle) && WHITE.equals(style.getColor())) {
                    found.set(true);
                }
                return Optional.empty();
            }, Style.EMPTY);
            if (found.get()) {
                return true;
            }
        }
        return false;
    }

    public static boolean isShulkerBox(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        var key = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem());
        return key != null && key.getPath().contains("shulker_box");
    }

    /** Clicks a slot in the currently open container menu. */
    public static void click(int containerId, int slot, int button, ContainerInput input) {
        if (mc.gameMode != null && mc.player != null) {
            mc.gameMode.handleContainerInput(containerId, slot, button, input, mc.player);
        }
    }

    /** Sends a chat command (without the leading slash). */
    public static void command(String command) {
        ClientPacketListener connection = mc.getConnection();
        if (connection != null) {
            connection.sendCommand(command);
        }
    }

    /** The server's reported brand string, or "" when unknown. */
    public static String brand() {
        ClientPacketListener connection = mc.getConnection();
        if (connection == null) {
            return "";
        }
        try {
            Field field = ClientPacketListener.class.getDeclaredField("serverBrand");
            field.setAccessible(true);
            Object value = field.get(connection);
            return value == null ? "" : value.toString();
        } catch (NoSuchFieldException | IllegalAccessException e) {
            return "";
        }
    }

    /** True when the current server looks like a Donut server (cached 1s). */
    public static boolean onDonut() {
        long now = System.currentTimeMillis();
        if (now - donutCheckedAt < 1000L) {
            return donut;
        }
        donutCheckedAt = now;
        donut = false;
        if (mc.getConnection() == null) {
            return false;
        }
        var server = mc.getCurrentServer();
        if (server != null && server.ip != null
                && server.ip.toLowerCase(Locale.ROOT).contains("donut")) {
            donut = true;
            return true;
        }
        if (brand().toLowerCase(Locale.ROOT).contains("donut")) {
            donut = true;
            return true;
        }
        var tabList = mc.gui.hud.getTabList();
        if (tabList != null) {
            PlayerTabListAccessor accessor = (PlayerTabListAccessor) (Object) tabList;
            Component header = accessor.eradicate$getHeader();
            Component footer = accessor.eradicate$getFooter();
            if (header != null && header.getString().toLowerCase(Locale.ROOT).contains("donut")) {
                donut = true;
                return true;
            }
            if (footer != null && footer.getString().toLowerCase(Locale.ROOT).contains("donut")) {
                donut = true;
                return true;
            }
        }
        return false;
    }
}
