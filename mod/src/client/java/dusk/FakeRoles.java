package dusk;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.ModeSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

/**
 * Preview a local role beside your name in Tab. Only your own Tab entry
 * changes; the prefix is drawn in a fixed grey-blue.
 */
public final class FakeRoles extends Module {

    private static FakeRoles instance;

    private final ModeSetting rank;

    public FakeRoles() {
        super("Fake Roles", "Preview a local role beside your name in Tab.", Category.DONUT);
        rank = addSetting(new ModeSetting("Role", "Developer",
                "Developer", "Owner", "Staff", "Admin", "Moderator", "Helper"));
        instance = this;
    }

    /** Called from the tab-list mixin for every entry. */
    public static Component label(PlayerInfo info, Component component) {
        FakeRoles self = instance;
        if (self == null || !self.isActive() || component == null) {
            return component;
        }
        Minecraft client = Minecraft.getInstance();
        if (client.player == null
                || !info.getProfile().id().equals(client.player.getUUID())) {
            return component;
        }
        Component prefix = Component.literal(self.rank.get() + " ")
                .withStyle(Style.EMPTY.withColor(TextColor.fromRgb(7710719)));
        return Component.empty().append(prefix).append(component);
    }
}
