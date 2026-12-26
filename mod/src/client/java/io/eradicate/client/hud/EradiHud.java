package io.eradicate.client.hud;

import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * The in-game HUD layer, mirroring the web HUD: an "ERADICATE" watermark,
 * optional FPS / TPS / coordinates / clock lines under it (each gated by
 * its module toggle), and the enabled-module list down the right edge,
 * longest name first. FPS/TPS are counted from client ticks over a
 * one-second window, so no platform counters are involved.
 */
public final class EradiHud {

    private static final Set<String> WIDGET_MODULES = Set.of(
            "watermark", "module-list", "fps", "ping", "tps", "coordinates", "clock");
    private static final DateTimeFormatter CLOCK_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static int ticks;
    private static int ticksPerSecond;
    private static long windowStart = System.currentTimeMillis();

    private EradiHud() {
    }

    /** One-second tick counter; called every client tick. */
    public static void tick() {
        ticks++;
        long now = System.currentTimeMillis();
        if (now - windowStart >= 1000) {
            ticksPerSecond = ticks;
            ticks = 0;
            windowStart = now;
        }
    }

    public static void render(GuiGraphicsExtractor graphics) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            return;
        }
        Font font = client.font;
        int x = 8;
        int y = 8;

        if (ModuleManager.isEnabled("watermark")) {
            Draw.textShadow(graphics, font, "ERADICATE", x, y, Theme.INK);
            y += 12;
        }

        List<String> lines = new ArrayList<>();
        if (ModuleManager.isEnabled("fps")) {
            lines.add("FPS " + ticksPerSecond);
        }
        if (ModuleManager.isEnabled("tps")) {
            lines.add("TPS " + ticksPerSecond);
        }
        if (ModuleManager.isEnabled("coordinates")) {
            lines.add(String.format(Locale.ROOT, "XYZ %.1f / %.1f / %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ()));
        }
        if (ModuleManager.isEnabled("clock")) {
            lines.add(LocalTime.now().format(CLOCK_FORMAT));
        }
        for (String line : lines) {
            Draw.textShadow(graphics, font, line, x, y, Theme.INK_2);
            y += 11;
        }

        if (ModuleManager.isEnabled("module-list")) {
            List<ClientModule> on = new ArrayList<>();
            for (ClientModule module : ModuleManager.modules()) {
                if (module.isEnabled() && !WIDGET_MODULES.contains(module.getId())) {
                    on.add(module);
                }
            }
            on.sort((a, b) -> Integer.compare(font.width(b.getName()), font.width(a.getName())));
            int rightEdge = client.getWindow().getGuiScaledWidth() - 8;
            int ly = 8;
            for (ClientModule module : on) {
                String name = module.getName();
                Draw.textShadow(graphics, font, name, rightEdge - font.width(name), ly, Theme.INK_2);
                ly += 11;
            }
        }

        dev.sober.gui.Notifications.render(graphics);
    }
}
