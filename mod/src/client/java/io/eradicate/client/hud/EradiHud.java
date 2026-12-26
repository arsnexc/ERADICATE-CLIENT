package io.eradicate.client.hud;

import dev.sober.gui.Notifications;
import dev.sober.modules.sc.ScClock;
import dev.sober.modules.sc.ScCoords;
import dev.sober.modules.sc.ScModuleList;
import dev.sober.modules.sc.ScWatermark;
import io.eradicate.client.gui.Draw;
import io.eradicate.client.gui.Theme;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import dusk.cord.ClientWidgets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * The in-game HUD layer: watermark (with optional player name), the widget
 * lines (FPS / TPS / ping / coordinates (+facing) / speed / clock / active
 * effects) each gated by its own module — the dev.sober.modules.sc widget
 * modules, whose settings drive the details — and the enabled-module list
 * down the right edge. FPS/TPS are counted from client ticks; speed from
 * horizontal movement per tick; ping from the player-info latency.
 */
public final class EradiHud {

    private static final Set<String> WIDGET_MODULES = Set.of(
            "watermark", "module-list", "fps", "ping", "tps", "coordinates", "clock",
            "speed", "effects", "fps-interface", "coordinates-interface", "cps", "keyboard");
    private static final DateTimeFormatter CLOCK_24 = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter CLOCK_12 = DateTimeFormatter.ofPattern("h:mm:ss a");
    private static final String[] DIRS = {
            "South", "Southwest", "West", "Northwest", "North", "Northeast", "East", "Southeast"};

    private static int ticks;
    private static int ticksPerSecond;
    private static long windowStart = System.currentTimeMillis();
    private static double lastX;
    private static double lastZ;
    private static double speed;
    private static boolean speedInit;

    private EradiHud() {
    }

    /** One-second tick counter + horizontal speed sampler; called every client tick. */
    public static void tick() {
        ticks++;
        long now = System.currentTimeMillis();
        if (now - windowStart >= 1000) {
            ticksPerSecond = ticks;
            ticks = 0;
            windowStart = now;
        }
        var player = Minecraft.getInstance().player;
        if (player != null) {
            if (speedInit) {
                double dx = player.getX() - lastX;
                double dz = player.getZ() - lastZ;
                double instant = Math.hypot(dx, dz) * 20.0;
                speed = speed * 0.8 + instant * 0.2;
            }
            lastX = player.getX();
            lastZ = player.getZ();
            speedInit = true;
        } else {
            speedInit = false;
            speed = 0;
        }
        ClientWidgets.tick();
        dusk.Choreo.tick();
    }

    public static void render(GuiGraphicsExtractor graphics) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            return;
        }
        dusk.Plates.renderTags(graphics);
        dev.sober.modules.NetheriteFinder.renderLabels(graphics);
        dev.sober.modules.SusChunks.renderHud(graphics);
        var player = client.player;
        Font font = client.font;
        int x = 8;
        int y = 8;

        if (ModuleManager.isEnabled("watermark")) {
            Draw.textShadow(graphics, font, "ERADICATE", x, y, Theme.INK);
            y += 12;
            if (ModuleManager.byId("watermark") instanceof ScWatermark watermark && watermark.showName.get()) {
                Draw.textShadow(graphics, font, player.getName().getString(), x, y, Theme.INK_3);
                y += 11;
            }
        }

        List<String> lines = new ArrayList<>();
        if (ModuleManager.isEnabled("fps") || ModuleManager.isEnabled("fps-interface")) {
            lines.add("FPS " + ticksPerSecond);
        }
        if (ModuleManager.isEnabled("tps")) {
            lines.add("TPS " + ticksPerSecond);
        }
        if (ModuleManager.isEnabled("ping")) {
            int ping = ping();
            lines.add("PING " + (ping >= 0 ? ping + "ms" : "--"));
        }
        if (ModuleManager.isEnabled("coordinates") || ModuleManager.isEnabled("coordinates-interface")) {
            String coords = String.format(Locale.ROOT, "XYZ %.1f / %.1f / %.1f",
                    player.getX(), player.getY(), player.getZ());
            if (ModuleManager.byId("coordinates") instanceof ScCoords coordsModule && coordsModule.facing.get()) {
                coords += " " + facing(player.getYRot());
            }
            lines.add(coords);
        }
        if (ModuleManager.isEnabled("speed")) {
            lines.add(String.format(Locale.ROOT, "SPEED %.1f", speed));
        }
        if (ModuleManager.isEnabled("cps")) {
            lines.add("CPS " + ClientWidgets.cpsLeft() + " | " + ClientWidgets.cpsRight());
        }
        if (ModuleManager.isEnabled("keyboard")) {
            String keys = ClientWidgets.keyboardLine();
            if (!keys.isEmpty()) {
                lines.add(keys);
            }
        }
        if (ModuleManager.isEnabled("clock")) {
            boolean twelveHour = ModuleManager.byId("clock") instanceof ScClock clock && clock.twelveHour.get();
            lines.add(LocalTime.now().format(twelveHour ? CLOCK_12 : CLOCK_24));
        }
        if (ModuleManager.isEnabled("effects")) {
            int shown = 0;
            for (MobEffectInstance effect : player.getActiveEffects()) {
                if (shown++ >= 6) {
                    break;
                }
                var key = BuiltInRegistries.MOB_EFFECT.getKey(effect.getEffect().value());
                String name = key == null ? "?" : key.getPath();
                int seconds = effect.getDuration() / 20;
                lines.add(String.format(Locale.ROOT, "%s %d:%02d", name, seconds / 60, seconds % 60));
            }
        }
        for (String line : lines) {
            Draw.textShadow(graphics, font, line, x, y, Theme.INK_2);
            y += 11;
        }

        if (ModuleManager.isEnabled("module-list")) {
            renderModuleList(graphics, font, client.getWindow().getGuiScaledWidth() - 8);
        }

        Notifications.render(graphics);
    }

    private static void renderModuleList(GuiGraphicsExtractor graphics, Font font, int rightEdge) {
        List<ClientModule> on = new ArrayList<>();
        for (ClientModule module : ModuleManager.modules()) {
            if (module.isEnabled() && !WIDGET_MODULES.contains(module.getId())) {
                on.add(module);
            }
        }
        boolean alphabetical = ModuleManager.byId("module-list") instanceof ScModuleList list
                && list.sort.getEnum() == ScModuleList.Sort.Alphabetical;
        boolean showInfo = ModuleManager.byId("module-list") instanceof ScModuleList list2 && list2.info.get();
        if (alphabetical) {
            on.sort(Comparator.comparing(ClientModule::getName));
        } else {
            on.sort((a, b) -> Integer.compare(font.width(b.getName()), font.width(a.getName())));
        }
        boolean uppercase = ModuleManager.byId("click-gui") instanceof dev.sober.gui.MenuOptions menu
                && menu.uppercase.get();
        int ly = 8;
        for (ClientModule module : on) {
            String name = uppercase ? module.getName().toUpperCase(Locale.ROOT) : module.getName();
            Draw.textShadow(graphics, font, name, rightEdge - font.width(name), ly, Theme.INK_2);
            if (showInfo && module instanceof dev.sober.module.Module sober) {
                String info = sober.getInfoString();
                if (info != null && !info.isEmpty()) {
                    String suffix = " " + info;
                    Draw.textShadow(graphics, font, suffix,
                            rightEdge - font.width(name) - font.width(suffix), ly, Theme.INK_4);
                }
            }
            ly += 11;
        }
    }

    /** Player-info latency for the local player, or -1 when unavailable. */
    private static int ping() {
        try {
            Minecraft client = Minecraft.getInstance();
            if (client.player == null || client.getConnection() == null) {
                return -1;
            }
            var info = client.getConnection().getPlayerInfo(client.player.getUUID());
            return info == null ? -1 : info.getLatency();
        } catch (RuntimeException e) {
            return -1;
        }
    }

    private static String facing(float yaw) {
        float normalized = yaw % 360.0f + 360.0f;
        normalized %= 360.0f;
        return DIRS[Math.round(normalized / 45.0f) & 7];
    }
}
