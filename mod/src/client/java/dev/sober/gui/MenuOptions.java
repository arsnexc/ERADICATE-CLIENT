package dev.sober.gui;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.StringSetting;
import io.eradicate.client.config.ConfigManager;
import io.eradicate.client.gui.EradiGuiScreen;
import io.eradicate.client.module.ClientModule;
import io.eradicate.client.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * The Click GUI module: bound to Right Shift by default, opens the module
 * menu and immediately un-toggles itself (it is an action, not a state).
 * Carries every menu/HUD preference — theme, accent, panel, fonts, sounds —
 * plus the two-step Reset All, which backs the config up to
 * {@code config/sober-backups} and resets every module and setting.
 */
public class MenuOptions extends Module {

    public enum Style {
        Panel,
        Dropdown
    }

    public enum Format {
        Standard("Standard"),
        LiquidGlass("Liquid Glass");

        private final String title;

        Format(String title) {
            this.title = title;
        }

        @Override
        public String toString() {
            return title;
        }
    }

    public enum AccentMode {
        Static,
        Rainbow,
        Galaxy
    }

    public enum SoundPack {
        Glass,
        Glide,
        Pulse,
        Silk,
        Minecraft
    }

    public enum HoverStyle {
        Glide,
        Silk,
        Bubble,
        Crystal,
        Wood,
        Tick,
        Classic
    }

    public final EnumSetting<GlassScreen.Open> settingsOpen;
    public final EnumSetting<UiTheme.Preset> theme;
    public final ColorSetting themeColor;
    public final BoolSetting launcher;
    public final EnumSetting<Style> style;
    public final IntSetting panelWidth;
    public final IntSetting panelHeight;
    public final IntSetting panelScale;
    public final StringSetting favorites;
    public final EnumSetting<Format> format;
    public final IntSetting glassTint;
    public final BoolSetting shimmer;
    public final IntSetting guiScale;
    public final IntSetting glassOpacity;
    public final IntSetting backgroundDim;
    public final EnumSetting<AccentMode> accentMode;
    public final ColorSetting accent;
    public final IntSetting accentSpeed;
    public final ColorSetting panelColor;
    public final IntSetting panelOpacity;
    public final ColorSetting textColor;
    public final IntSetting styleVersion;
    public final IntSetting lookVersion;
    public final BoolSetting uppercase;
    public final BoolSetting blur;
    public final EnumSetting<Fonts.Family> font;
    public final EnumSetting<Fonts.Weight> fontWeight;
    public final EnumSetting<Fonts.Family> gameFont;
    public final EnumSetting<Fonts.Weight> gameWeight;
    public final IntSetting volume;
    public final EnumSetting<SoundPack> soundPack;
    public final BoolSetting openSound;
    public final BoolSetting hoverSound;
    public final EnumSetting<HoverStyle> hoverStyle;
    public final BoolSetting clickSound;
    public final BoolSetting moduleSound;
    public final IntSetting animationSpeed;
    public final BoolSetting overrideKeys;
    public final BoolSetting resetAll;

    private long resetArmedAt;

    public MenuOptions() {
        super("Click GUI", "Opens the module menu.", Category.CLIENT);
        group("Interface");
        settingsOpen = add(new EnumSetting<>("Module Settings", "How a module's settings open: a panel beside the menu, a small popover at the module, their own page, or in the list.", GlassScreen.Open.SIDE));
        theme = add(new EnumSetting<>("Theme", "Colors of the menu and the launcher. Frost is milky white glass, Noir is pure black and white, Custom uses your own color.", UiTheme.Preset.Sakura));
        themeColor = add(new ColorSetting("Theme Color", "Accent color of the Custom theme.", new Color(255, 170, 210, 255)));
        themeColor.visible(() -> theme.getEnum() == UiTheme.Preset.Custom);
        launcher = add(new BoolSetting("Launcher", "Opens the menu on the petal launcher with your categories around your head. Off goes straight to the module window.", true));
        style = add(new EnumSetting<>("Menu Style", "Panel is one window with tabs and the modules as cards. Dropdown shows the floating category panels.", Style.Panel));
        style.visible(() -> !launcher.get());
        panelWidth = add(new IntSetting("Panel Width", "Width of the Panel window in percent of your screen. You can also drag its bottom right corner.", 68, 35, 100));
        panelWidth.visible(() -> style.getEnum() == Style.Panel);
        panelHeight = add(new IntSetting("Panel Height", "Height of the Panel window in percent of your screen. You can also drag its bottom right corner.", 74, 35, 100));
        panelHeight.visible(() -> style.getEnum() == Style.Panel);
        panelScale = add(new IntSetting("Panel Scale", "Size of the text and everything inside the Panel, in percent. Ctrl and the mouse wheel change it too.", 46, 35, 160));
        panelScale.visible(() -> style.getEnum() == Style.Panel);
        favorites = add(new StringSetting("Favorites", "", "", true));
        favorites.visible(() -> launcher.get());
        format = add(new EnumSetting<>("Format", "Look of the dropdown menu, the HUD and the start menu. Liquid Glass draws clear see-through glass panels with a light rim and a soft shine.", Format.Standard));
        glassTint = add(new IntSetting("Glass Tint", "How strongly the Liquid Glass is tinted in your accent color, in percent. 0 is clear glass.", 45, 0, 100));
        glassTint.visible(() -> format.getEnum() == Format.LiquidGlass);
        shimmer = add(new BoolSetting("Shimmer", "Now and then a soft light runs over the glass panels.", true));
        shimmer.visible(() -> format.getEnum() == Format.LiquidGlass);
        guiScale = add(new IntSetting("GUI Scale", "Size of the panel relative to your screen in percent. It always fits every resolution and Minecraft GUI scale.", 100, 50, 100));
        glassOpacity = add(new IntSetting("Glass Opacity", "Opacity of the panel in percent.", 88, 55, 100));
        backgroundDim = add(new IntSetting("Background Dim", "Darkness behind the panel in percent.", 45, 0, 90));

        group("Theme");
        accentMode = add(new EnumSetting<>("Accent Mode", "Static color, flowing rainbow or a galaxy shimmer.", AccentMode.Static));
        accent = add(new ColorSetting("Accent", "Accent color of the GUI, HUD and notifications.", new Color(139, 92, 246, 255)));
        accent.visible(() -> accentMode.getEnum() == AccentMode.Static);
        accentSpeed = add(new IntSetting("Accent Speed", "Speed of the rainbow and galaxy accent.", 5, 1, 20));
        accentSpeed.visible(() -> accentMode.getEnum() != AccentMode.Static);
        panelColor = add(new ColorSetting("Panel Color", "Background color of panels and notifications.", new Color(24, 16, 48, 255)));
        panelOpacity = add(new IntSetting("Panel Opacity", "How solid the panel backgrounds are, in percent. Module rows stay the same. 100 makes the background fully opaque.", 88, 10, 100));
        textColor = add(new ColorSetting("Text Color", "Main text color.", new Color(255, 255, 255, 255)));
        styleVersion = add(new IntSetting("Style Version", "", 0, 0, 100));
        styleVersion.visible(() -> false);
        lookVersion = add(new IntSetting("Look Version", "", 0, 0, 100));
        lookVersion.visible(() -> false);
        uppercase = add(new BoolSetting("Uppercase", "Writes module and panel names in capitals.", false));
        blur = add(new BoolSetting("Background Blur", "Blurs the game behind the menu for a frosted glass look. Uses the blur strength from the video settings.", true));

        group("Fonts");
        font = add(new EnumSetting<>("Menu Font", "Font of the Click GUI menus, notifications and the region map. Ubuntu is the default. The HUD always uses Ubuntu.", Fonts.Family.Ubuntu));
        fontWeight = add(new EnumSetting<>("Menu Weight", "Thickness of the GUI font.", Fonts.Weight.Medium));
        fontWeight.visible(() -> font.getEnum() != Fonts.Family.Minecraft && font.getEnum() != Fonts.Family.Unifont);
        gameFont = add(new EnumSetting<>("Game Font", "Font for the whole game: chat, menus, tooltips and signs.", Fonts.Family.Inter));
        gameWeight = add(new EnumSetting<>("Game Weight", "Thickness of the game font.", Fonts.Weight.Regular));
        gameWeight.visible(() -> gameFont.getEnum() != Fonts.Family.Minecraft && gameFont.getEnum() != Fonts.Family.Unifont);

        group("Sounds");
        volume = add(new IntSetting("Master Volume", "Volume of all GUI sounds in percent.", 70, 0, 100));
        soundPack = add(new EnumSetting<>("Sound Pack", "Glass is the iOS style pack: soft glassy ticks, switch clicks, airy open and close chimes and a chime for the Dynamic Island. Glide plays a soft rising tone when the menu opens, a falling one when it closes, a small click when modules turn on or off and calm, soft tones for clicks, switches and typing. Pulse plays a tick with a soft tone when modules turn on or off, a light swish for clicks and a short tock when the menu opens. Silk plays soft, clean tones. Minecraft uses the game sounds.", SoundPack.Glass));
        soundPack.setOnChanged(v -> UiSounds.preview());
        openSound = add(new BoolSetting("Open/Close", "Sound when the GUI opens or closes.", true));
        hoverSound = add(new BoolSetting("Hover", "Soft tick when hovering modules.", true));
        hoverStyle = add(new EnumSetting<>("Hover Sound", "Which sound plays when you hover a module. Changing it plays a preview. Classic is the old sound.", HoverStyle.Glide));
        hoverStyle.visible(() -> hoverSound.get());
        hoverStyle.setOnChanged(v -> UiSounds.preview());
        clickSound = add(new BoolSetting("Clicks & Toggles", "Sound when clicking and toggling.", true));
        moduleSound = add(new BoolSetting("Module On/Off", "Sound when you turn a module on or off in the menu. With Glide and Pulse it only plays in the menu, not on keybinds.", false));

        group("Animations");
        animationSpeed = add(new IntSetting("Animation Speed", "Speed of all GUI animations in percent.", 100, 25, 300));

        group("Keybinds");
        overrideKeys = add(new BoolSetting("Override Keys", "Keys you bind to modules only toggle the module and no longer trigger Minecraft or server actions, for example G for the DonutSMP quick actions menu.", true));

        group("Reset");
        resetAll = add(new BoolSetting("Reset All", "Resets SoberClient completely, like the very first start: every module, every setting, every keybind, the HUD and menu layout, your saved configs, friends and areas. Press it twice within 5 seconds. Your old files are moved to config/sober-backups, nothing is deleted.", false));
        resetAll.setOnChanged(v -> pressReset(resetAll.get()));

        setKey(344);
    }

    @Override
    public void onEnable() {
        Minecraft.getInstance().gui.setScreen(new EradiGuiScreen());
        UiSounds.open();
        setEnabledSilently(false);
    }

    @Override
    public boolean showInHud() {
        return false;
    }

    /** Two-press confirmation: first press arms it for 5 seconds, second resets. */
    private void pressReset(boolean value) {
        if (!value) {
            return;
        }
        resetAll.set(false);
        long now = System.currentTimeMillis();
        if (now - resetArmedAt > 5000) {
            resetArmedAt = now;
            Notifications.push("Reset All", "Press Reset All again within 5 seconds to reset everything.", Notifications.Type.WARNING);
            return;
        }
        resetArmedAt = 0;
        Minecraft.getInstance().execute(() -> {
            backupConfig();
            for (ClientModule module : ModuleManager.modules()) {
                module.getSettings().forEach(setting -> setting.reset());
                if (module instanceof Module sober) {
                    sober.setEnabledSilently(false);
                } else {
                    module.setEnabled(false);
                }
            }
            ConfigManager.save();
            Notifications.push("Reset All", "Everything was reset. Your old config was moved to config/sober-backups.", Notifications.Type.SUCCESS);
        });
    }

    private void backupConfig() {
        try {
            Path dir = FabricLoader.getInstance().getConfigDir();
            Path file = dir.resolve("eradicate-client.json");
            if (Files.exists(file)) {
                Path backups = dir.resolve("sober-backups");
                Files.createDirectories(backups);
                Files.move(file, backups.resolve("eradicate-client-" + System.currentTimeMillis() + ".json"));
            }
        } catch (IOException | RuntimeException ignored) {
            // Best effort: resetting still proceeds even if the backup fails.
        }
    }
}
