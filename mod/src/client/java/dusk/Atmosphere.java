package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;

import java.util.Random;

/**
 * Local rain or snowfall with wind and ground effects. Rain drives the
 * client weather directly; snow spawns drifting snowflake particles around
 * you. (The original renders a custom weather layer; this uses the game's
 * own weather/particles so it works everywhere.)
 */
public final class Atmosphere extends Module {

    private final ModeSetting mode;
    private final NumberSetting intensity;
    private final NumberSetting wind;
    private final NumberSetting size;
    private final NumberSetting range;
    private final BooleanSetting ground;
    private final NumberSetting coverage;
    private final BooleanSetting reflections;
    private final BooleanSetting storm;
    private final NumberSetting lightningAmt;
    private final BooleanSetting sound;
    private final NumberSetting volume;

    private final Random random = new Random();
    private long nextThunder;

    public Atmosphere() {
        super("Atmosphere", "Local rain or snowfall with wind and ground effects.",
                Category.VISUALS);
        mode = addSetting(new ModeSetting("Precipitation", "Rain", "Rain", "Snow"));
        intensity = addSetting(new NumberSetting("Intensity", 100.0f, 10.0f, 200.0f));
        wind = addSetting(new NumberSetting("Wind", 45.0f, 0.0f, 200.0f));
        size = addSetting(new NumberSetting("Particle size", 100.0f, 50.0f, 200.0f));
        range = addSetting(new NumberSetting("Range", 24.0f, 8.0f, 40.0f));
        ground = addSetting(new BooleanSetting("Ground effects", true));
        coverage = addSetting(new NumberSetting("Coverage", 85.0f, 0.0f, 100.0f));
        reflections = addSetting(new BooleanSetting("Reflections", true));
        storm = addSetting(new BooleanSetting("Thunderstorm", false));
        lightningAmt = addSetting(new NumberSetting("Lightning", 65.0f, 0.0f, 100.0f));
        sound = addSetting(new BooleanSetting("Ambient sounds", true));
        volume = addSetting(new NumberSetting("Volume", 65.0f, 0.0f, 100.0f));
        coverage.visibleWhen(ground::get);
        reflections.visibleWhen(() -> mode.get().equals("Rain"));
        storm.visibleWhen(() -> mode.get().equals("Rain"));
        lightningAmt.visibleWhen(() -> mode.get().equals("Rain") && storm.get());
        volume.visibleWhen(sound::get);
    }

    private boolean rainMode() {
        return mode.get().equals("Rain");
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onDisable() {
        if (mc.level instanceof ClientLevel level) {
            level.setRainLevel(0.0f);
            level.setThunderLevel(0.0f);
        }
    }

    @Override
    public void onTick() {
        if (mc.player == null || !(mc.level instanceof ClientLevel level)) {
            return;
        }
        if (rainMode()) {
            level.setRainLevel(dusk.cord.ClearView.weather(true, true) ? 1.0f : 0.0f);
            if (!dusk.cord.ClearView.weather(true, true)) {
                level.setThunderLevel(0.0f);
                return;
            }
            long now = System.currentTimeMillis();
            if (storm.get() && lightningAmt.get() > 0 && now >= nextThunder) {
                level.setThunderLevel(lightningAmt.get() / 100.0f);
                if (sound.get()) {
                    mc.getSoundManager().play(SimpleSoundInstance.forUI(
                            SoundEvents.LIGHTNING_BOLT_THUNDER,
                            volume.get() / 100.0f, 0.8f));
                }
                nextThunder = now + 4000 + random.nextInt(9000);
            } else if (!storm.get() || lightningAmt.get() <= 0) {
                level.setThunderLevel(0.0f);
            }
        } else {
            level.setRainLevel(0.0f);
            level.setThunderLevel(0.0f);
            spawnSnow(level);
        }
    }

    private void spawnSnow(ClientLevel level) {
        double r = range.get();
        int count = Math.max(1, (int) (intensity.get() / 100.0 * 3));
        double gust = Math.sin(System.currentTimeMillis() / 2400.0) * wind.get() / 100.0;
        double vx = gust * 0.6;
        double vz = gust * 0.25;
        double px = mc.player.getX();
        double py = mc.player.getY();
        double pz = mc.player.getZ();
        for (int i = 0; i < count; i++) {
            double x = px + (random.nextDouble() * 2 - 1) * r;
            double z = pz + (random.nextDouble() * 2 - 1) * r;
            double y = py + 8 + random.nextDouble() * 10;
            level.addParticle(ParticleTypes.SNOWFLAKE, x, y, z, vx, -0.9, vz);
        }
    }
}
