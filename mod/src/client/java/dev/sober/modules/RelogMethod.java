package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.KeySetting;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import io.eradicate.client.config.ConfigManager;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;

/**
 * Logs out when you pass a set Y level (Height mode, arming only after you
 * have been back on the safe side of it) or press the relog key (Keybind
 * mode), then optionally rejoins after the configured delay. With Auto Off
 * the module disables itself after one relog. Runs its own always-on tick
 * so the pending rejoin can complete while disconnected.
 */
public final class RelogMethod extends Module {

    private final ModeSetting mode;
    private final KeySetting relogKey;
    private final NumberSetting height;
    private final ModeSetting trigger;
    private final BooleanSetting rejoin;
    private final NumberSetting delay;
    private final BooleanSetting autoOff;

    private boolean armed;
    private boolean joinChecked;
    private boolean keyDown;
    private ServerData server;
    private long rejoinAt = -1;
    private int triggeredY;
    private boolean byKey;

    public RelogMethod() {
        super("Relog Method",
                "Logs out when you reach a set height or press your relog key, and joins again right away.",
                Category.DONUT);
        mode = addSetting(new ModeSetting("Mode", "Height", "Height", "Keybind"));
        KeySetting keySetting = new KeySetting("Relog Key",
                "Relogs when you press it. Click and press a key. Right click removes it.",
                () -> null);
        keySetting.visible(() -> mode.get().equals("Keybind"));
        relogKey = add(keySetting);
        height = addSetting(new NumberSetting("Height", 0.0f, -64.0f, 320.0f));
        height.visibleWhen(() -> mode.get().equals("Height"));
        trigger = addSetting(new ModeSetting("Trigger", "Below", "Below", "Above"));
        trigger.visibleWhen(() -> mode.get().equals("Height"));
        rejoin = addSetting(new BooleanSetting("Rejoin", true));
        delay = addSetting(new NumberSetting("Rejoin Delay", 1000.0f, 0.0f, 10000.0f));
        delay.visibleWhen(rejoin::get);
        autoOff = addSetting(new BooleanSetting("Auto Off", false));
        ClientTickEvents.END_CLIENT_TICK.register(this::tickAlways);
    }

    private boolean keybindMode() {
        return mode.get().equals("Keybind");
    }

    /** True when {@code y} is on the trigger side of the configured height. */
    private boolean past(double y) {
        return trigger.get().equals("Below") ? y < height.get() : y > height.get();
    }

    @Override
    public void onEnable() {
        armed = mc.player != null && !past(mc.player.getY());
        keyDown = relogKey.isPressed();
        rejoinAt = -1;
    }

    @Override
    public void onDisable() {
        rejoinAt = -1;
    }

    @Override
    public void onGameLeft() {
        joinChecked = false;
    }

    @Override
    public void onTick() {
        if (!keybindMode()) {
            if (mc.player == null || mc.isLocalServer() || mc.player.tickCount < 40) {
                return;
            }
            double y = mc.player.getY();
            if (!joinChecked) {
                joinChecked = true;
                if (past(y)) {
                    armed = false;
                }
            }
            if (!armed) {
                if (!past(y)) {
                    armed = true;
                }
            } else if (past(y)) {
                relog(y, false);
            }
            return;
        }
        boolean pressed = relogKey.isPressed();
        boolean edge = pressed && !keyDown;
        keyDown = pressed;
        if (!edge || mc.player == null || mc.isLocalServer() || mc.player.tickCount < 40) {
            return;
        }
        relog(mc.player.getY(), true);
    }

    private void relog(double y, boolean byKeyPress) {
        ServerData current = mc.getCurrentServer();
        if (current == null) {
            return;
        }
        armed = false;
        server = current;
        byKey = byKeyPress;
        triggeredY = (int) Math.floor(y);
        rejoinAt = rejoin.get() ? System.currentTimeMillis() + (long) delay.get() : -1;
        if (autoOff.get()) {
            setEnabledSilently(false);
            ConfigManager.save();
        }
        mc.execute(() -> {
            if (mc.getConnection() != null) {
                mc.getConnection().getConnection()
                        .disconnect(Component.literal("SoberClient Relog Method"));
            }
        });
    }

    private void tickAlways(Minecraft client) {
        if (rejoinAt < 0 || server == null || System.currentTimeMillis() < rejoinAt
                || client.level != null || client.getConnection() != null) {
            return;
        }
        rejoinAt = -1;
        ServerData target = server;
        ConnectScreen.startConnecting(client.gui.screen(), client,
                ServerAddress.parseString(target.ip), target, false, null);
        if (autoOff.get()) {
            info("Relogged at Y %d. Relog Method is now off.", triggeredY);
        } else if (byKey) {
            info("Relogged at Y %d. Press %s to relog again.", triggeredY, relogKey.get());
        } else {
            info("Relogged at Y %d. Relog Method stays on and triggers again after you went back past Y %d.",
                    triggeredY, (int) height.get());
        }
    }

    @Override
    public String getInfoString() {
        if (keybindMode()) {
            return relogKey.get();
        }
        return (trigger.get().equals("Below") ? "< " : "> ") + (int) height.get();
    }
}
