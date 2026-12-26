package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Runs a random teleport command again and again until you land as close to
 * 0 0 as it gets. Max Distance mode stops at the first spot within the limit;
 * Smart mode first samples a few spots, then stops at the first one closer
 * than everything before it. Cooldown and cancel messages in chat are
 * understood and the wait is adjusted automatically.
 */
public final class RtpMethod extends Module {

    private static final Pattern TIME = Pattern.compile(
            "(\\d+)\\s*(s|sec|secs|second|seconds|sekunde|sekunden|m|min|mins|minute|minutes|minuten)?\\b");
    private static final double BEST_NONE = Double.MAX_VALUE;

    private enum Stage { SEND, TELEPORT, CHECK, WAIT }

    private final StringSetting command;
    private final NumberSetting delay;
    private final NumberSetting timeout;
    private final NumberSetting maxTries;
    private final ModeSetting mode;
    private final NumberSetting testTries;
    private final NumberSetting maxDistance;
    private final BooleanSetting square;
    private final BooleanSetting noWater;
    private final BooleanSetting notifyTries;
    private final BooleanSetting sound;
    private final BooleanSetting copy;

    private Stage stage = Stage.SEND;
    private int tries;
    private long nextAt;
    private long deadline;
    private long sentAt;
    private long landedAt;
    private Vec3 startPos;
    private Level startWorld;
    private Vec3 landPos;
    private double best = BEST_NONE;

    public RtpMethod() {
        super("RTP Method",
                "Runs a random teleport command again and again until you land as close to 0 0 as it gets.",
                Category.DONUT);
        command = addSetting(new StringSetting("Command", "rtp east"));
        delay = addSetting(new NumberSetting("Delay", 12.0f, 3.0f, 120.0f));
        timeout = addSetting(new NumberSetting("Teleport Timeout", 20.0f, 5.0f, 60.0f));
        maxTries = addSetting(new NumberSetting("Max Tries", 50.0f, 0.0f, 500.0f));
        mode = addSetting(new ModeSetting("Mode", "Smart", "Smart", "Max Distance"));
        testTries = addSetting(new NumberSetting("Test Tries", 5.0f, 1.0f, 30.0f));
        maxDistance = addSetting(new NumberSetting("Max Distance", 50.0f, 1.0f, 1000.0f));
        square = addSetting(new BooleanSetting("Square Distance", false));
        noWater = addSetting(new BooleanSetting("No Ocean", false));
        notifyTries = addSetting(new BooleanSetting("Notify Tries", true));
        sound = addSetting(new BooleanSetting("Sound", true));
        copy = addSetting(new BooleanSetting("Copy Coords", false));
        testTries.visibleWhen(() -> mode.get().equals("Smart"));
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            if (!overlay) {
                onMessage(message.getString());
            }
        });
    }

    private double limit() {
        return maxDistance.get() * 100.0;
    }

    private double distance(Vec3 pos) {
        if (square.get()) {
            return Math.max(Math.abs(pos.x), Math.abs(pos.z));
        }
        return Math.sqrt(pos.x * pos.x + pos.z * pos.z);
    }

    @Override
    public void onEnable() {
        if (mc.player == null || mc.level == null || command.get().isBlank()) {
            if (command.get().isBlank()) {
                warning("Set a command first, for example rtp east.");
            }
            setEnabled(false);
            return;
        }
        tries = 0;
        best = BEST_NONE;
        stage = Stage.SEND;
        nextAt = 0;
        double d = distance(mc.player.position());
        if (d <= limit()) {
            info("You are already %d blocks from 0 0, within the max distance of %d. Starting anyway.",
                    (int) d, (int) limit());
        }
    }

    @Override
    public void onGameLeft() {
        if (stage != Stage.TELEPORT) {
            stage = Stage.WAIT;
            nextAt = System.currentTimeMillis() + (long) delay.get() * 1000;
        }
    }

    @Override
    public void onTick() {
        long now = System.currentTimeMillis();
        switch (stage) {
            case SEND -> send(now);
            case TELEPORT -> waitTeleport(now);
            case CHECK -> check(now);
            case WAIT -> {
                if (now >= nextAt) {
                    stage = Stage.SEND;
                }
            }
        }
    }

    private void send(long now) {
        if (now < nextAt) {
            return;
        }
        if (maxTries.get() > 0 && tries >= maxTries.get()) {
            if (best < BEST_NONE) {
                warning("No spot within %d blocks after %d tries. The closest was %d blocks from 0 0.",
                        (int) limit(), tries, (int) best);
            } else {
                warning("No spot found after %d tries.", tries);
            }
            setEnabled(false);
            return;
        }
        tries++;
        startPos = mc.player.position();
        startWorld = mc.level;
        sentAt = now;
        deadline = now + (long) timeout.get() * 1000;
        stage = Stage.TELEPORT;
        String cmd = command.get().trim();
        if (cmd.startsWith("/")) {
            cmd = cmd.substring(1);
        }
        DonutUtils.command(cmd);
    }

    private void waitTeleport(long now) {
        boolean moved = mc.level != startWorld
                || mc.player.position().distanceToSqr(startPos) > 4096.0;
        if (moved) {
            stage = Stage.CHECK;
            landedAt = now;
            landPos = mc.player.position();
            return;
        }
        if (now >= deadline) {
            if (notifyTries.get()) {
                info("Try %d: no teleport happened, trying again.", tries);
            }
            retry(now);
        }
    }

    private void check(long now) {
        Vec3 pos = mc.player.position();
        if (landPos == null || pos.distanceToSqr(landPos) > 4096.0) {
            landPos = pos;
            landedAt = now;
        }
        double d = distance(pos);
        boolean within = d <= limit();
        boolean smartGood = mode.get().equals("Smart")
                && tries > testTries.get() && d < best;
        if (!within && !smartGood) {
            best = Math.min(best, d);
            reject(now, d, "too far");
            return;
        }
        if (noWater.get()) {
            if (now - landedAt < 1500) {
                return;
            }
            if (wet()) {
                reject(now, d, "water or ocean");
                return;
            }
        }
        best = Math.min(best, d);
        found(d);
    }

    private boolean wet() {
        if (mc.player.isInWater()) {
            return true;
        }
        BlockPos feet = mc.player.blockPosition();
        if (mc.level.getBlockState(feet).is(Blocks.WATER)) {
            return true;
        }
        Holder<Biome> biome = mc.level.getBiome(feet);
        return biome.is(BiomeTags.IS_OCEAN) || biome.is(BiomeTags.IS_DEEP_OCEAN)
                || biome.is(BiomeTags.IS_RIVER);
    }

    private void reject(long now, double d, String reason) {
        if (notifyTries.get()) {
            BlockPos p = mc.player.blockPosition();
            info("Try %d: X %d Z %d is %d blocks from 0 0, %s. Closest so far: %d.",
                    tries, p.getX(), p.getZ(), (int) d, reason, (int) best);
        }
        retry(now);
    }

    private void retry(long now) {
        stage = Stage.WAIT;
        nextAt = Math.max(now + 500, sentAt + (long) delay.get() * 1000);
    }

    private void found(double d) {
        BlockPos p = mc.player.blockPosition();
        info("Good spot after %d tries: X %d Y %d Z %d, only %d blocks from 0 0.",
                tries, p.getX(), p.getY(), p.getZ(), (int) d);
        if (sound.get() && mc.getSoundManager() != null) {
            mc.getSoundManager().play(SimpleSoundInstance.forUI(
                    SoundEvents.EXPERIENCE_ORB_PICKUP, 1.2f, 0.7f));
        }
        if (copy.get()) {
            mc.keyboardHandler.setClipboard(p.getX() + " " + p.getY() + " " + p.getZ());
        }
        setEnabled(false);
    }

    private void onMessage(String text) {
        if (!isActive() || stage != Stage.TELEPORT) {
            return;
        }
        String msg = text.toLowerCase(Locale.ROOT);
        long now = System.currentTimeMillis();
        boolean cancelled = msg.contains("cancel") || msg.contains("abgebrochen");
        boolean cooldown = msg.contains("cooldown") || msg.contains("wait")
                || msg.contains("warte") || msg.contains("again in") || msg.contains("erneut");
        if (cooldown) {
            long wait = (long) delay.get() * 1000;
            Matcher matcher = TIME.matcher(msg);
            if (matcher.find()) {
                long value = Long.parseLong(matcher.group(1));
                String unit = matcher.group(2);
                if (unit != null && unit.startsWith("m")) {
                    value *= 60;
                }
                wait = Math.min(value * 1000, 60000L * 1000);
            }
            if (notifyTries.get()) {
                info("Cooldown, next try in %d seconds.", (wait + 1000) / 1000);
            }
            tries = Math.max(0, tries - 1);
            stage = Stage.WAIT;
            nextAt = now + wait + 1000;
            return;
        }
        if (cancelled) {
            if (notifyTries.get()) {
                info("Try %d: teleport was cancelled, trying again.", tries);
            }
            stage = Stage.WAIT;
            nextAt = now + 2000;
        }
    }

    @Override
    public String getInfoString() {
        if (tries == 0) {
            return null;
        }
        if (best >= BEST_NONE) {
            return tries + " tries";
        }
        return tries + " tries · best " + (int) best;
    }
}
