package dev.sober.modules;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.StringSetting;
import io.eradicate.client.config.ConfigManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.commands.SharedSuggestionProvider;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * While it is on, /pay &lt;player&gt; &lt;amount&gt; is not sent to the server and
 * only shows the pay message in your own chat and action bar. /fakepay send
 * and /fakepay receive show a message without paying. Nothing is sent and
 * nobody else sees it. Templates support %player%, %amount%,
 * %amount_grouped% and %icon%, plus &amp; color codes and &amp;#RRGGBB.
 */
public final class FakePay extends Module {

    private final StringSetting icon;
    private final StringSetting chatPaid;
    private final StringSetting actionbarPaid;
    private final StringSetting chatReceived;
    private final StringSetting actionbarReceived;
    private final StringSetting amounts;

    public FakePay() {
        super("Fake Pay",
                "While it is on, /pay <player> <amount> is not sent to the server and only shows the pay message in your own chat and action bar. /fakepay send and /fakepay receive show a message without paying. Nothing is sent and nobody else sees it.",
                Category.DONUT);
        icon = addSetting(new StringSetting("Icon", ""));
        chatPaid = addSetting(new StringSetting("Chat Paid",
                "&fYou paid %icon%%player% &a$ %amount%"));
        actionbarPaid = addSetting(new StringSetting("Action Bar Paid",
                "&fYou paid %player% &a$ %amount%"));
        chatReceived = addSetting(new StringSetting("Chat Received",
                "&f%icon%%player% paid you &a$ %amount%"));
        actionbarReceived = addSetting(new StringSetting("Action Bar Received",
                "&f%player% paid you &a$ %amount%"));
        amounts = addSetting(new StringSetting("Amounts",
                "100, 1000, 10000, 100000, 1000000"));
        ClientSendMessageEvents.ALLOW_COMMAND.register(this::allowCommand);
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> register(dispatcher));
    }

    private boolean allowCommand(String content) {
        if (!isActive()) {
            return true;
        }
        String[] parts = content.trim().split("\\s+", 3);
        if (parts.length < 3 || !parts[0].equalsIgnoreCase("pay")) {
            return true;
        }
        mc.execute(() -> showPaid(parts[1], parts[2].trim()));
        return false;
    }

    private void register(com.mojang.brigadier.CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(literal("fakepay")
                .executes(ctx -> status(ctx.getSource()))
                .then(literal("on")
                        .executes(ctx -> intercept(ctx.getSource(), true)))
                .then(literal("off")
                        .executes(ctx -> intercept(ctx.getSource(), false)))
                .then(literal("toggle")
                        .executes(ctx -> intercept(ctx.getSource(), !isActive())))
                .then(literal("send")
                        .then(argument("player", StringArgumentType.word())
                                .suggests((ctx, builder) -> SharedSuggestionProvider.suggest(
                                        playerNames(), builder))
                                .then(argument("amount", StringArgumentType.greedyString())
                                        .suggests((ctx, builder) -> SharedSuggestionProvider.suggest(
                                                amountList(), builder))
                                        .executes(ctx -> run(ctx, true)))))
                .then(literal("receive")
                        .then(argument("player", StringArgumentType.word())
                                .suggests((ctx, builder) -> SharedSuggestionProvider.suggest(
                                        playerNames(), builder))
                                .then(argument("amount", StringArgumentType.greedyString())
                                        .suggests((ctx, builder) -> SharedSuggestionProvider.suggest(
                                                amountList(), builder))
                                        .executes(ctx -> run(ctx, false))))));
    }

    private static com.mojang.brigadier.builder.LiteralArgumentBuilder<FabricClientCommandSource> literal(String name) {
        return com.mojang.brigadier.builder.LiteralArgumentBuilder.literal(name);
    }

    private static <T> com.mojang.brigadier.builder.RequiredArgumentBuilder<FabricClientCommandSource, T> argument(
            String name, com.mojang.brigadier.arguments.ArgumentType<T> type) {
        return com.mojang.brigadier.builder.RequiredArgumentBuilder.argument(name, type);
    }

    private List<String> playerNames() {
        List<String> names = new ArrayList<>();
        if (mc.getConnection() != null) {
            mc.getConnection().getOnlinePlayers().forEach(info ->
                    names.add(info.getProfile().name()));
        }
        return names;
    }

    private int run(CommandContext<FabricClientCommandSource> ctx, boolean paid) {
        String player = StringArgumentType.getString(ctx, "player");
        String amount = StringArgumentType.getString(ctx, "amount").trim();
        if (paid) {
            showPaid(player, amount);
        } else {
            showReceived(player, amount);
        }
        return 1;
    }

    private int intercept(FabricClientCommandSource source, boolean enabled) {
        setEnabled(enabled);
        ConfigManager.save();
        return status(source);
    }

    private int status(FabricClientCommandSource source) {
        source.sendFeedback(parse(isActive()
                ? "&7Fake Pay: /pay is &ablocked&7 and only shows the message."
                : "&7Fake Pay: /pay is &csent to the server&7 as normal."));
        return 1;
    }

    private List<String> amountList() {
        List<String> out = new ArrayList<>();
        for (String part : amounts.get().split(",")) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                out.add(trimmed);
            }
        }
        return out;
    }

    private void showPaid(String player, String amount) {
        show(chatPaid.get(), actionbarPaid.get(), player, amount);
    }

    private void showReceived(String player, String amount) {
        show(chatReceived.get(), actionbarReceived.get(), player, amount);
    }

    private void show(String chat, String actionbar, String player, String amount) {
        if (mc.getConnection() == null) {
            return;
        }
        String chatText = fill(chat, player, amount);
        String barText = fill(actionbar, player, amount);
        if (!chatText.isBlank()) {
            mc.gui.hud.getChat().addClientSystemMessage(parse(chatText));
        }
        if (!barText.isBlank()) {
            mc.player.sendOverlayMessage(parse(barText));
        }
    }

    private String fill(String template, String player, String amount) {
        if (template == null) {
            return "";
        }
        return template.replace("%icon%", icon.get())
                .replace("%player%", player)
                .replace("%amount_grouped%", grouped(amount))
                .replace("%amount%", amount);
    }

    static String grouped(String amount) {
        try {
            String cleaned = amount.replace(",", "").replace("_", "").trim();
            if (cleaned.contains(".")) {
                NumberFormat format = NumberFormat.getNumberInstance(Locale.US);
                format.setMaximumFractionDigits(2);
                return format.format(Double.parseDouble(cleaned));
            }
            return NumberFormat.getIntegerInstance(Locale.US).format(Long.parseLong(cleaned));
        } catch (Exception e) {
            return amount;
        }
    }

    /** Parses {@code &} and {@code §} color codes, including {@code &#RRGGBB}. */
    static MutableComponent parse(String text) {
        MutableComponent out = Component.empty();
        if (text == null || text.isEmpty()) {
            return out;
        }
        Style style = Style.EMPTY;
        StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if ((c == '&' || c == '§') && i + 1 < text.length()) {
                char code = Character.toLowerCase(text.charAt(i + 1));
                if (code == '#' && i + 7 < text.length()) {
                    int rgb;
                    try {
                        rgb = Integer.parseInt(text.substring(i + 2, i + 8), 16);
                    } catch (NumberFormatException e) {
                        buffer.append(c);
                        continue;
                    }
                    flush(out, buffer, style);
                    style = Style.EMPTY.withColor(TextColor.fromRgb(rgb));
                    i += 7;
                    continue;
                }
                ChatFormatting formatting = ChatFormatting.getByCode(code);
                if (formatting != null) {
                    flush(out, buffer, style);
                    if (formatting == ChatFormatting.RESET) {
                        style = Style.EMPTY;
                    } else if (isColorCode(formatting)) {
                        style = Style.EMPTY.applyFormat(formatting);
                    } else {
                        style = style.applyFormat(formatting);
                    }
                    i++;
                    continue;
                }
            }
            buffer.append(c);
        }
        flush(out, buffer, style);
        return out;
    }

    private static boolean isColorCode(ChatFormatting formatting) {
        return switch (formatting) {
            case BLACK, DARK_BLUE, DARK_GREEN, DARK_AQUA, DARK_RED, DARK_PURPLE, GOLD, GRAY,
                 DARK_GRAY, BLUE, GREEN, AQUA, RED, LIGHT_PURPLE, YELLOW, WHITE -> true;
            default -> false;
        };
    }

    private static void flush(MutableComponent out, StringBuilder buffer, Style style) {
        if (buffer.isEmpty()) {
            return;
        }
        out.append(Component.literal(buffer.toString()).withStyle(style));
        buffer.setLength(0);
    }

    @Override
    public boolean showInHud() {
        return false;
    }
}
