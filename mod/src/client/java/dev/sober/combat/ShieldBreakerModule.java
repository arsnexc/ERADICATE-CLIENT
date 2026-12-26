package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.KeySetting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Switches to an axe and strikes a blocking player under the crosshair,
 * automatically or while the action key is held, then restores the slot.
 */
public final class ShieldBreakerModule extends SoberModule {

    public enum Mode {
        Automatic,
        Manual
    }

    private final EnumSetting<Mode> mode;
    private final KeySetting activateKey;
    private final BoolSetting switchBack;
    private final NumberOption switchDelay;
    private int previousSlot = 1;
    private int ticks;
    private boolean restoring;

    public ShieldBreakerModule() {
        super("Shield Breaker", "Switch to an axe against a blocking player");
        group("Options");
        mode = choice("Mode", Mode.Automatic);
        group("Controls");
        activateKey = key("Action key", 1);
        group("Options");
        switchBack = flag("Switch back", true);
        group("Timing");
        switchDelay = number("Switch delay", 0.0, 3.0, 0.0, 1.0);
    }

    @Override
    public void onEnable() {
        reset();
    }

    @Override
    public void onDisable() {
        reset();
    }

    private void reset() {
        previousSlot = 1;
        ticks = 0;
        restoring = false;
    }

    @Override
    public void tick(Action action) {
        if (mc.player == null || mc.gameMode == null) {
            return;
        }
        if (restoring && switchBack.get()) {
            if (ticks >= switchDelay.getIntValue()) {
                if (previousSlot != 1) {
                    InventoryUtils.selectHotbarSlot(previousSlot);
                }
                reset();
            } else {
                ticks++;
            }
            return;
        }
        if (mode.getEnum() != Mode.Automatic && !Combat.pressed(keyCode(activateKey))) {
            return;
        }
        if (!(mc.hitResult instanceof EntityHitResult hit)) {
            return;
        }
        if (!(hit.getEntity() instanceof Player target) || !target.isBlocking() || behindShield(target)) {
            return;
        }
        if (switchBack.get() && previousSlot == 1) {
            previousSlot = mc.player.getInventory().getSelectedSlot();
        }
        if (!InventoryUtils.selectStack(stack -> stack.getItem() instanceof AxeItem)) {
            return;
        }
        mc.gameMode.attack(mc.player, target);
        mc.player.swing(InteractionHand.MAIN_HAND);
        if (switchBack.get() && previousSlot != 1) {
            restoring = true;
            ticks = 0;
        }
    }

    /** True when the target is facing away from us, so its shield is not covering us. */
    private boolean behindShield(Player target) {
        Vec3 toSelf = mc.player.position().subtract(target.position()).normalize();
        double yaw = Math.toRadians(target.getYRot());
        double pitch = Math.toRadians(target.getXRot());
        Vec3 look = new Vec3(
                -Math.sin(yaw) * Math.cos(pitch),
                -Math.sin(pitch),
                Math.cos(yaw) * Math.cos(pitch)).normalize();
        return look.dot(toSelf) < 0.0;
    }
}
