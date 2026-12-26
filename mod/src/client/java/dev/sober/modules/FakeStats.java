package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Changes your money, shards, kills, deaths and playtime on the scoreboard.
 * Only you see it. Lines are matched by label (or by explicit line number);
 * when the value can't be found in the line text it is patched into the
 * score number instead. Hooks are called from the sidebar mixins.
 */
public final class FakeStats extends Module {

    private static FakeStats instance;
    private static final String SMALL = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";

    private record Stat(StringSetting value, NumberSetting line, String[] labels, int donutLine) {
    }

    private final BooleanSetting lineNumbers;
    private final List<Stat> stats;
    private final String[] scoreValues = new String[17];

    private static boolean sidebarActive;
    private static int nameLine;
    private static int scoreLine;

    public FakeStats() {
        super("Fake Stats",
                "Changes your money, shards, kills, deaths and playtime on the scoreboard. Only you see it.",
                Category.DONUT);
        StringSetting money = addSetting(new StringSetting("Money", ""));
        StringSetting shards = addSetting(new StringSetting("Shards", ""));
        StringSetting kills = addSetting(new StringSetting("Kills", ""));
        StringSetting deaths = addSetting(new StringSetting("Deaths", ""));
        StringSetting playtime = addSetting(new StringSetting("Playtime", ""));
        lineNumbers = addSetting(new BooleanSetting("Show Line Numbers", false));
        NumberSetting moneyLine = addSetting(new NumberSetting("Money Line", 0.0f, 0.0f, 15.0f));
        NumberSetting shardsLine = addSetting(new NumberSetting("Shards Line", 0.0f, 0.0f, 15.0f));
        NumberSetting killsLine = addSetting(new NumberSetting("Kills Line", 0.0f, 0.0f, 15.0f));
        NumberSetting deathsLine = addSetting(new NumberSetting("Deaths Line", 0.0f, 0.0f, 15.0f));
        NumberSetting playtimeLine = addSetting(new NumberSetting("Playtime Line", 0.0f, 0.0f, 15.0f));
        stats = List.of(
                new Stat(money, moneyLine,
                        new String[]{"money", "balance", "bal", "coins"}, 4),
                new Stat(shards, shardsLine, new String[]{"shards", "shard"}, 2),
                new Stat(kills, killsLine, new String[]{"kills", "kill"}, 2),
                new Stat(deaths, deathsLine, new String[]{"deaths", "death"}, 2),
                new Stat(playtime, playtimeLine,
                        new String[]{"playtime", "play time", "time played"}, 3));
        instance = this;
        // Setting any value auto-enables the module (mirrors the original onChanged hooks).
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!isActive()) {
                for (Stat stat : stats) {
                    if (!stat.value().get().isBlank()) {
                        setEnabled(true);
                        break;
                    }
                }
            }
        });
    }

    public static void beginSidebar() {
        if (instance != null) {
            Arrays.fill(instance.scoreValues, null);
        }
        sidebarActive = true;
        nameLine = 0;
        scoreLine = 0;
    }

    public static void endSidebar() {
        sidebarActive = false;
    }

    static boolean inSidebar() {
        return sidebarActive;
    }

    public static Component applyNameComponent(Component component) {
        if (!sidebarActive) {
            return component;
        }
        return applyLine(++nameLine, component);
    }

    public static Component applyScoreComponent(Component component) {
        if (!sidebarActive) {
            return component;
        }
        return applyScore(++scoreLine, component);
    }

    static Component applyLine(int line, Component component) {
        FakeStats self = instance;
        if (self == null || component == null || !self.isActive() || line < 1 || line > 15) {
            return component;
        }
        Component out = component;
        String text = component.getString();
        String normalized = normalize(text);
        boolean donut = DonutUtils.onDonut();
        for (Stat stat : self.stats) {
            String value = stat.value().get().trim();
            if (value.isEmpty()) {
                continue;
            }
            int configured = (int) stat.line().get();
            int start;
            if (configured != 0) {
                if (configured != line) {
                    continue;
                }
                start = labelEnd(normalized, stat.labels());
            } else {
                start = -1;
                for (String label : stat.labels()) {
                    int idx = indexOfWord(normalized, label);
                    if (idx >= 0) {
                        start = idx + label.length();
                        break;
                    }
                }
                if (start < 0) {
                    if (!donut || stat.donutLine() != line) {
                        continue;
                    }
                    start = 0;
                }
            }
            int vs = valueStart(text, Math.max(0, start));
            if (vs < 0) {
                self.scoreValues[line] = value;
            } else {
                out = replace(component, vs, value);
            }
            break;
        }
        if (self.lineNumbers.get()) {
            out = Component.empty()
                    .append(Component.literal(line + " ").withStyle(ChatFormatting.DARK_GRAY))
                    .append(out);
        }
        return out;
    }

    static Component applyScore(int line, Component component) {
        FakeStats self = instance;
        if (self == null || component == null || !self.isActive() || line < 1 || line > 15) {
            return component;
        }
        String value = self.scoreValues[line];
        if (value == null || component.getString().isBlank()) {
            return component;
        }
        return Component.literal(value).withStyle(firstStyle(component));
    }

    private static int labelEnd(String text, String[] labels) {
        for (String label : labels) {
            int idx = indexOfWord(text, label);
            if (idx >= 0) {
                return idx + label.length();
            }
        }
        return 0;
    }

    private static int indexOfWord(String text, String word) {
        int from = 0;
        while (true) {
            int idx = text.indexOf(word, from);
            if (idx < 0) {
                return -1;
            }
            boolean beforeOk = idx == 0 || !Character.isLetter(text.charAt(idx - 1));
            int after = idx + word.length();
            boolean afterOk = after >= text.length() || !Character.isLetter(text.charAt(after));
            if (beforeOk && afterOk) {
                return idx;
            }
            from = idx + 1;
        }
    }

    private static String normalize(String text) {
        StringBuilder out = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            int idx = SMALL.indexOf(c);
            out.append(idx >= 0 ? (char) ('a' + idx) : Character.toLowerCase(c));
        }
        return out.toString();
    }

    private static int valueStart(String text, int from) {
        for (int i = from; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) {
                return i;
            }
        }
        int colon = text.indexOf(':', from);
        if (colon >= 0) {
            for (int i = colon + 1; i < text.length(); i++) {
                if (!Character.isWhitespace(text.charAt(i))) {
                    return i;
                }
            }
        }
        return -1;
    }

    private static Style firstStyle(Component component) {
        Style[] found = new Style[1];
        component.visit((style, text) -> {
            if (!text.isEmpty() && found[0] == null) {
                found[0] = style;
            }
            return Optional.empty();
        }, Style.EMPTY);
        return found[0] != null ? found[0] : Style.EMPTY;
    }

    private static Component replace(Component component, int at, String value) {
        List<Style> styles = new ArrayList<>();
        List<String> texts = new ArrayList<>();
        component.visit((style, text) -> {
            styles.add(style);
            texts.add(text);
            return Optional.empty();
        }, Style.EMPTY);
        MutableComponent out = Component.empty();
        int offset = 0;
        for (int i = 0; i < texts.size(); i++) {
            String text = texts.get(i);
            Style style = styles.get(i);
            int end = offset + text.length();
            if (end <= at) {
                out.append(Component.literal(text).withStyle(style));
                offset = end;
                continue;
            }
            int local = Math.max(0, at - offset);
            if (local > 0) {
                out.append(Component.literal(text.substring(0, local)).withStyle(style));
            }
            out.append(Component.literal(value).withStyle(style));
            return out;
        }
        return component;
    }

    @Override
    public String getInfoString() {
        int count = 0;
        for (Stat stat : stats) {
            if (!stat.value().get().isBlank()) {
                count++;
            }
        }
        return count > 0 ? String.valueOf(count) : null;
    }
}
