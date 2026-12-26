package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.ModeSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;

import java.lang.reflect.Field;

/**
 * Removes the delay between placing blocks and throwing items while holding
 * right click. In "Xp Bottles" mode the cooldown is only cleared while
 * holding an experience bottle in either hand.
 *
 * <p>The vanilla client-side use cooldown is a private Minecraft field in
 * 26.2, so it is located reflectively (no accessor mixin needed).
 */
public final class FastUse extends Module {

    private final ModeSetting mode;
    private Field cooldownField;
    private boolean resolved;

    public FastUse() {
        super("Fast Use",
                "Removes the delay between placing blocks and throwing items while you hold right click.",
                Category.COMBAT);
        mode = addSetting(new ModeSetting("Mode", "All", "All", "Xp Bottles"));
    }

    @Override
    public String getInfoString() {
        return mode.get();
    }

    private Field cooldownField() {
        if (!resolved) {
            resolved = true;
            for (String name : new String[]{"rightClickDelay", "itemUseCooldown"}) {
                try {
                    Field field = Minecraft.class.getDeclaredField(name);
                    field.setAccessible(true);
                    cooldownField = field;
                    break;
                } catch (NoSuchFieldException ignored) {
                    // try the next candidate name
                }
            }
        }
        return cooldownField;
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        Field field = cooldownField();
        if (field == null) {
            return;
        }
        try {
            if (field.getInt(mc) <= 0) {
                return;
            }
            if (mode.get().equals("Xp Bottles")
                    && !mc.player.getMainHandItem().is(Items.EXPERIENCE_BOTTLE)
                    && !mc.player.getOffhandItem().is(Items.EXPERIENCE_BOTTLE)) {
                return;
            }
            field.setInt(mc, 0);
        } catch (IllegalAccessException ignored) {
            // field became inaccessible; Fast Use simply does nothing
        }
    }
}
