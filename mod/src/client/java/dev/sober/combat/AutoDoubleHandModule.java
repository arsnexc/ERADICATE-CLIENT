package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import net.minecraft.world.item.Items;

/**
 * Select a hotbar totem when a chosen condition triggers: offhand missing
 * a totem, health at or below the threshold, or becoming airborne — each
 * fired once per trigger edge, optionally skipped while blocking.
 */
public final class AutoDoubleHandModule extends SoberModule {

    private final BoolSetting skipWhileBlocking;
    private final BoolSetting whenOffhandMissing;
    private final BoolSetting whenLowHealth;
    private final BoolSetting whenAirborne;
    private final NumberOption healthThreshold;
    private boolean healthTriggered;
    private boolean offhandTriggered;
    private boolean airborneTriggered;

    public AutoDoubleHandModule() {
        super("Auto Double Hand", "Select a hotbar totem when a chosen condition triggers");
        group("Options");
        skipWhileBlocking = flag("Skip while blocking", false);
        whenOffhandMissing = flag("When offhand missing", false);
        whenLowHealth = flag("When low health", false);
        whenAirborne = flag("When airborne", false);
        healthThreshold = number("Health threshold", 1.0, 20.0, 2.0, 1.0);
    }

    @Override
    public void frame(Action action) {
        if (mc.player == null) {
            return;
        }
        if (skipWhileBlocking.get() && mc.player.isBlocking()) {
            return;
        }
        boolean offhandTotem = mc.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
        if (!offhandTotem && whenOffhandMissing.get() && !offhandTriggered) {
            offhandTriggered = true;
            InventoryUtils.selectHotbarItem(Items.TOTEM_OF_UNDYING);
        }
        if (offhandTotem) {
            offhandTriggered = false;
        }
        if (mc.player.getHealth() <= healthThreshold.getDoubleValue()) {
            if (whenLowHealth.get() && !healthTriggered) {
                healthTriggered = true;
                InventoryUtils.selectHotbarItem(Items.TOTEM_OF_UNDYING);
            }
        } else {
            healthTriggered = false;
        }
        if (!mc.player.onGround()) {
            if (whenAirborne.get() && !airborneTriggered) {
                airborneTriggered = true;
                InventoryUtils.selectHotbarItem(Items.TOTEM_OF_UNDYING);
            }
        } else {
            airborneTriggered = false;
        }
    }
}
