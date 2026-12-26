package dev.sober.modules.sc;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.StringSetting;

import java.util.Locale;

/**
 * Name Protect — hides your Minecraft username and shows the typed fake
 * name instead, everywhere it would otherwise appear (client-side only).
 * The {@link #replace(String)} helper is the exact original algorithm:
 * case-insensitive replacement of every occurrence of the real name.
 */
public class NameProtect extends Module {

    private static NameProtect instance;
    private static String real;
    public final StringSetting fakeName;

    public NameProtect() {
        super("Name Protect", "Hides your Minecraft username and shows the name you type below everywhere instead. Only changes what you see.", Category.CLIENT);
        group("Customize Your Name");
        fakeName = add(new StringSetting("Fake Name", "The name shown instead of your username.", "Player"));
        instance = this;
    }

    private static String realName() {
        if (real != null) {
            return real;
        }
        String name = mc.getUser().getName();
        if (name != null && !name.isBlank()) {
            real = name;
        }
        return real;
    }

    static String replace(String text) {
        NameProtect self = instance;
        if (self == null || text == null || text.isEmpty() || !self.isActive()) {
            return text;
        }
        String realName = realName();
        if (realName == null || text.length() < realName.length()) {
            return text;
        }
        String fake = (String) self.fakeName.get();
        if (fake == null || fake.isEmpty()) {
            fake = "Player";
        }
        if (fake.toLowerCase(Locale.ROOT).contains(realName.toLowerCase(Locale.ROOT))) {
            return text;
        }
        int index = indexOfIgnoreCase(text, realName, 0);
        if (index < 0) {
            return text;
        }
        StringBuilder out = new StringBuilder(text.length() + 8);
        int from = 0;
        while (index >= 0) {
            out.append(text, from, index).append(fake);
            from = index + realName.length();
            index = indexOfIgnoreCase(text, realName, from);
        }
        return out.append(text, from, text.length()).toString();
    }

    private static int indexOfIgnoreCase(String text, String needle, int from) {
        int limit = text.length() - needle.length();
        for (int i = from; i <= limit; i++) {
            if (text.regionMatches(true, i, needle, 0, needle.length())) {
                return i;
            }
        }
        return -1;
    }
}
