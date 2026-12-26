package dev.sober.modules;

import dev.sober.gui.Notifications;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.NumberSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

/**
 * Joins the server again a few seconds after you were kicked or lost the
 * connection. It runs its own always-on tick (the module may be toggled
 * while disconnected): it remembers the last server, waits on the
 * disconnect screen for the configured delay, then reconnects — up to
 * Attempts times in a row (0 tries forever), resetting the counter after
 * 100 ticks alive in-world. {@link #skipNext()} suppresses one reconnect
 * (used by AutoLog so a manual logout stays logged out).
 */
public final class AutoReconnect extends Module {

    private static boolean skip;

    private final NumberSetting delay;
    private final NumberSetting attempts;
    private ServerData server;
    private Screen waitingOn;
    private long reconnectAt = -1;
    private int tries;

    public AutoReconnect() {
        super("Auto Reconnect", "Joins the server again a few seconds after you were kicked or lost the connection.", Category.DONUT);
        delay = addSetting(new NumberSetting("Delay", 5.0f, 1.0f, 60.0f));
        attempts = addSetting(new NumberSetting("Attempts", 5.0f, 0.0f, 50.0f));
        ClientTickEvents.END_CLIENT_TICK.register(this::tickAlways);
    }

    /** Suppresses the next scheduled reconnect (after a manual logout). */
    public static void skipNext() {
        skip = true;
    }

    private void tickAlways(Minecraft client) {
        if (client.level != null) {
            ServerData current = client.getCurrentServer();
            if (current != null && !client.isLocalServer()) {
                server = current;
            }
            if (client.player != null && client.player.tickCount > 100) {
                tries = 0;
            }
            waitingOn = null;
            return;
        }
        Screen screen = client.gui.screen();
        if (!(screen instanceof DisconnectedScreen)) {
            waitingOn = null;
            return;
        }
        if (!isActive() || server == null) {
            return;
        }
        long now = System.currentTimeMillis();
        if (waitingOn != screen) {
            waitingOn = screen;
            if (skip) {
                skip = false;
                reconnectAt = -1;
                return;
            }
            if (attempts.get() > 0 && tries >= attempts.get()) {
                Notifications.push("Auto Reconnect",
                        "Gave up after " + tries + " attempts.", Notifications.Type.WARNING);
                reconnectAt = -1;
                return;
            }
            reconnectAt = now + (long) delay.get() * 1000L;
            Notifications.push("Auto Reconnect",
                    "Reconnecting to " + server.ip + " in " + (int) delay.get() + "s.",
                    Notifications.Type.INFO);
            return;
        }
        if (reconnectAt < 0 || now < reconnectAt) {
            return;
        }
        reconnectAt = -1;
        tries++;
        ConnectScreen.startConnecting(client.gui.screen(), client,
                ServerAddress.parseString(server.ip), server, false, null);
    }

    @Override
    public String getInfoString() {
        return (int) delay.get() + "s";
    }
}
