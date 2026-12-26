package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import io.eradicate.client.config.ConfigManager;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

/**
 * Leaves the server when another player comes within Range blocks (0 turns
 * that check off) or your health — hearts including absorption — drops to
 * the Health threshold (0 turns that off). Only counts players that have a
 * tab-list entry, and waits 40 ticks after joining before it can fire.
 * With Auto Off the module disables itself after logging out, and the
 * pending auto-reconnect is skipped.
 */
public final class AutoLog extends Module {

    private final NumberSetting range;
    private final NumberSetting health;
    private final BooleanSetting autoOff;

    public AutoLog() {
        super("Auto Log", "Leaves the server when a player comes near you or your health gets low.", Category.DONUT);
        range = addSetting(new NumberSetting("Range", 32.0f, 0.0f, 128.0f));
        health = addSetting(new NumberSetting("Health", 0.0f, 0.0f, 20.0f));
        autoOff = addSetting(new BooleanSetting("Auto Off", true));
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.level == null || mc.getConnection() == null
                || mc.isLocalServer() || mc.player.tickCount < 40) {
            return;
        }
        String reason = null;
        if (health.get() > 0.0f
                && mc.player.getHealth() + mc.player.getAbsorptionAmount() <= health.get() * 2.0f) {
            reason = String.format("Only %d hearts left", Math.round(mc.player.getHealth() / 2.0f));
        } else if (range.get() > 0.0f) {
            Player nearest = nearest();
            if (nearest != null) {
                reason = String.format("%s is %d blocks away",
                        nearest.getName().getString(),
                        Math.round(nearest.distanceTo(mc.player)));
            }
        }
        if (reason == null) {
            return;
        }
        if (autoOff.get()) {
            setEnabledSilently(false);
            ConfigManager.save();
        }
        AutoReconnect.skipNext();
        mc.getConnection().getConnection().disconnect(Component.literal("AutoLog: " + reason));
    }

    private Player nearest() {
        if (range.get() <= 0.0f) {
            return null;
        }
        Player best = null;
        double bestDist = (double) range.get() * range.get();
        for (Player player : mc.level.players()) {
            if (player == mc.player || player.isSpectator()) {
                continue;
            }
            if (mc.getConnection().getPlayerInfo(player.getUUID()) == null) {
                continue;
            }
            double dist = player.distanceToSqr(mc.player);
            if (dist > bestDist) {
                continue;
            }
            bestDist = dist;
            best = player;
        }
        return best;
    }

    @Override
    public String getInfoString() {
        return range.get() > 0.0f ? String.valueOf((int) range.get()) : null;
    }
}
