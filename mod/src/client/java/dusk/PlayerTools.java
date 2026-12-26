package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

/**
 * Holds the small player-facing tools: Low Fire (lower the first-person
 * fire overlay) and Fake Roles (preview a local role beside your name in
 * Tab; only your own entry changes).
 */
public final class PlayerTools {

    private PlayerTools() {
    }

    /** Lower the fire overlay without changing fire in the world. */
    public static final class Fire extends Module {

        private static Fire instance;

        private final NumberSetting height;

        public Fire() {
            super("Low Fire", "Lower the fire overlay without changing fire in the world.",
                    Category.VISUALS);
            height = addSetting(new NumberSetting("Fire height (%)", 30.0f, 0.0f, 100.0f));
            instance = this;
        }

        /** Scales a fire-overlay height value while the module is active. */
        static float offset(float value) {
            if (instance == null || !instance.isActive()) {
                return value;
            }
            return value * instance.height.get() / 100.0f;
        }
    }

    /** Preview a local role beside your name in Tab. */
    public static final class Roles extends Module {

        private final ModeSetting rank;

        public Roles() {
            super("Fake Roles", "Preview a local role beside your name in Tab.",
                    Category.DONUT);
            rank = addSetting(new ModeSetting("Role", "Developer",
                    "Developer", "Owner", "Staff", "Admin", "Moderator", "Helper"));
            PlayerTools.roles = this;
        }
    }

    private static Roles roles;

    /**
     * Called from the tab-list mixin. The overlay hook for Low Fire is not
     * wired yet (26.2 moved the first-person fire overlay out of the obvious
     * paths); {@link Fire#offset} holds the scaling logic ready for it.
     */
    public static Component label(PlayerInfo info, Component component) {
        if (roles == null || !roles.isActive() || component == null) {
            return component;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.player == null
                || !info.getProfile().id().equals(client.player.getUUID())) {
            return component;
        }
        Component prefix = Component.literal(roles.rank.get() + " ")
                .withStyle(Style.EMPTY.withColor(TextColor.fromRgb(7710719)));
        return Component.empty().append(prefix).append(component);
    }
}
