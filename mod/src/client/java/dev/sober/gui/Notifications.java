package dev.sober.gui;

import dev.sober.module.Module;
import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.List;

/**
 * Toast notifications: the original client's {@code Notifications.push}
 * surface, rendered as a fading stack at the top centre of the HUD.
 * Module toggles and module chat helpers both report through here.
 */
public final class Notifications {

    public enum Type {
        INFO, SUCCESS, WARNING, ERROR
    }

    private record Entry(String title, String message, Type type, long atMillis) {
    }

    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final long LIFETIME_MS = 4000;

    private Notifications() {
    }

    public static void push(String title, String message, Type type) {
        long now = System.currentTimeMillis();
        ENTRIES.removeIf(e -> now - e.atMillis() > LIFETIME_MS);
        ENTRIES.add(0, new Entry(
                title == null ? "" : title,
                message == null ? "" : message,
                type == null ? Type.INFO : type,
                now));
        while (ENTRIES.size() > 5) {
            ENTRIES.remove(ENTRIES.size() - 1);
        }
    }

    public static void toggled(Module module) {
        boolean on = module.isEnabled();
        push(module.getName(), on ? "Enabled" : "Disabled", on ? Type.SUCCESS : Type.INFO);
    }

    /** Draws the live toast stack. Called once per frame from the HUD layer. */
    public static void render(GuiGraphicsExtractor graphics) {
        if (ENTRIES.isEmpty()) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        Font font = client.font;
        long now = System.currentTimeMillis();
        ENTRIES.removeIf(e -> now - e.atMillis() > LIFETIME_MS);
        if (ENTRIES.isEmpty()) {
            return;
        }
        int screenW = client.getWindow().getGuiScaledWidth();
        int y = 10;
        for (Entry entry : ENTRIES) {
            long age = now - entry.atMillis();
            // Quick fade-in, hold, then fade out over the last second.
            int alpha = age < 150 ? (int) (age / 150.0 * 255) : age > LIFETIME_MS - 900 ? (int) ((LIFETIME_MS - age) / 900.0 * 255) : 255;
            if (alpha <= 0) {
                continue;
            }
            String text = entry.title().isEmpty() ? entry.message()
                    : entry.message().isEmpty() ? entry.title()
                    : entry.title() + "  " + entry.message();
            text = Draw.trunc(font, text, 260);
            int w = font.width(text) + 18;
            int x = (screenW - w) / 2;
            int bg = (Math.max(0, Math.min(255, alpha)) << 24) | 0x141414;
            int border = (Math.max(0, Math.min(255, alpha)) << 24) | 0x2A2A2A;
            Draw.roundOutline(graphics, x, y, w, 18, 5, border, bg);
            int tick = (Math.max(0, Math.min(255, alpha)) << 24)
                    | (entry.type() == Type.SUCCESS ? 0xFFFFFF : 0x8A8A8A);
            graphics.fill(x + 5, y + 5, x + 7, y + 13, tick);
            int ink = (Math.max(0, Math.min(255, alpha)) << 24) | 0xD0D0D0;
            Draw.text(graphics, font, text, x + 11, y + 5, ink);
            y += 22;
        }
    }
}
