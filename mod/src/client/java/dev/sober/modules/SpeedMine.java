package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import io.eradicate.client.mixin.SpeedMineAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Mines blocks faster. Damage mode scales the break progress gained per
 * tick, Early Finish sets progress to complete once it reaches the chosen
 * percent, and Haste grants a client-side Haste effect (only you can see
 * it). No Break Delay removes the pause before the next block. Progress is
 * driven through the {@link SpeedMineAccessor} mixin; without it only Haste
 * mode does anything.
 */
public final class SpeedMine extends Module {

    public enum Mode {
        Damage,
        Finish,
        Haste
    }

    private final EnumSetting<Mode> mode;
    private final IntSetting speed;
    private final IntSetting finishAt;
    private final IntSetting haste;
    private final BoolSetting noDelay;
    private BlockPos lastPos;
    private float lastProgress;
    private boolean gaveHaste;

    public SpeedMine() {
        super("Speed Mine", "Mines blocks faster. Servers with an anticheat can flag it, so keep the speed low there.", Category.MOVEMENT);
        mode = add(new EnumSetting<>("Mode", "Damage mines every block faster by the speed below. Early Finish breaks the block as soon as it reaches the progress below. Haste gives you a Haste effect that only you can see.", Mode.Damage));
        speed = add(new IntSetting("Speed", "How much faster you mine in percent. 100 is normal speed.", 140, 100, 300));
        speed.visible(() -> mode.getEnum() == Mode.Damage);
        finishAt = add(new IntSetting("Finish At", "Progress in percent at which the block breaks.", 75, 40, 100));
        finishAt.visible(() -> mode.getEnum() == Mode.Finish);
        haste = add(new IntSetting("Haste Level", "Level of the Haste effect.", 2, 1, 4));
        haste.visible(() -> mode.getEnum() == Mode.Haste);
        noDelay = add(new BoolSetting("No Break Delay", "Removes the short pause before you can start on the next block.", true));
    }

    @Override
    public void onDisable() {
        removeHaste();
        lastPos = null;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.gameMode == null) {
            return;
        }
        SpeedMineAccessor access = mc.gameMode instanceof SpeedMineAccessor accessor ? accessor : null;
        if (access != null && noDelay.get()) {
            access.eradicate$setDestroyDelay(0);
        }
        if (mode.getEnum() == Mode.Haste) {
            tickHaste();
            return;
        }
        removeHaste();
        if (access == null) {
            return;
        }
        BlockPos pos = access.eradicate$getDestroyPos();
        if (pos == null) {
            lastPos = null;
            return;
        }
        float progress = access.eradicate$getDestroyProgress();
        if (mode.getEnum() == Mode.Finish) {
            float at = finishAt.intValue() / 100.0f;
            if (progress >= at && progress < 1.0f) {
                access.eradicate$setDestroyProgress(1.0f);
                progress = 1.0f;
            }
        } else if (pos.equals(lastPos) && progress > lastProgress) {
            float boosted = progress + (progress - lastProgress) * (speed.intValue() / 100.0f - 1.0f);
            boosted = Math.min(1.0f, boosted);
            access.eradicate$setDestroyProgress(boosted);
            progress = boosted;
        }
        lastPos = pos.immutable();
        lastProgress = progress;
    }

    private void tickHaste() {
        MobEffectInstance effect = mc.player.getEffect(MobEffects.HASTE);
        if (effect != null && (effect.getDuration() >= 40 || !gaveHaste)) {
            return;
        }
        mc.player.addEffect(new MobEffectInstance(MobEffects.HASTE, 200, haste.intValue() - 1, false, false, false));
        gaveHaste = true;
    }

    private void removeHaste() {
        if (!gaveHaste || mc.player == null) {
            return;
        }
        mc.player.removeEffect(MobEffects.HASTE);
        gaveHaste = false;
    }

    @Override
    public String getInfoString() {
        return switch (mode.getEnum()) {
            case Damage -> speed.intValue() + "%";
            case Finish -> finishAt.intValue() + "%";
            case Haste -> "Haste " + haste.intValue();
        };
    }
}
