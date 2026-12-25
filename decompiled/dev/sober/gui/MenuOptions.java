// === dev/sober/gui/MenuOptions   (dev/sober/gui/MenuOptions.class)
 class MenuOptions extends dev/sober/module/Module {
    final Setting style;
    final Setting settingsOpen;
    final Setting theme;
    final Setting themeColor;
    final Setting launcher;
    final Setting panelWidth;
    final Setting panelHeight;
    final Setting panelScale;
    final Setting favorites;
    final Setting format;
    final Setting glassTint;
    final Setting shimmer;
    final Setting guiScale;
    final Setting glassOpacity;
    final Setting backgroundDim;
    final Setting accentMode;
    final Setting accent;
    final Setting accentSpeed;
    final Setting panelColor;
    final Setting panelOpacity;
    final Setting textColor;
    private final Setting styleVersion;
    private final Setting lookVersion;
    final Setting uppercase;
    final Setting blur;
    final Setting font;
    final Setting fontWeight;
    final Setting gameFont;
    final Setting gameWeight;
    final Setting volume;
    final Setting soundPack;
    final Setting openSound;
    final Setting hoverSound;
    final Setting hoverStyle;
    final Setting clickSound;
    final Setting moduleSound;
    final Setting animationSpeed;
    final Setting overrideKeys;
    private final Setting resetAll;
    private long resetArmedAt;
    
     void <init>() {
            // stack=12 locals=1 len=523
        super('Click GUI', 'Opens the module menu.', dev/sober/module/Category.CLIENT);
        this.group('Interface');
        new dev/sober/setting/EnumSetting('Module Settings', "How a module's settings open: a panel beside the menu, a small popover at the module, their own page, or in the list.", dev/sober/gui/GlassScreen$Open.SIDE);
        this.settingsOpen = this.add(new dev/sober/setting/EnumSetting('Module Settings', "How a module's settings open: a panel beside the menu, a small popover at the module, their own page, or in the list.", dev/sober/gui/GlassScreen$Open.SIDE));
        new dev/sober/setting/EnumSetting('Theme', 'Colors of the menu and the launcher. Frost is milky white glass, Noir is pure black and white, Custom uses your own color.', dev/sober/gui/UiTheme$Preset.Sakura);
        this.theme = this.add(new dev/sober/setting/EnumSetting('Theme', 'Colors of the menu and the launcher. Frost is milky white glass, Noir is pure black and white, Custom uses your own color.', dev/sober/gui/UiTheme$Preset.Sakura));
        new dev/sober/render/Color(255, 170, 210, 255);
        new dev/sober/setting/ColorSetting('Theme Color', 'Accent color of the Custom theme.', new dev/sober/render/Color(255, 170, 210, 255));
        this.themeColor = this.add(new dev/sober/setting/ColorSetting('Theme Color', 'Accent color of the Custom theme.', new dev/sober/render/Color(255, 170, 210, 255))).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/BoolSetting('Launcher', 'Opens the menu on the petal launcher with your categories around your head. Off goes straight to the module window.', 1);
        this.launcher = this.add(new dev/sober/setting/BoolSetting('Launcher', 'Opens the menu on the petal launcher with your categories around your head. Off goes straight to the module window.', 1));
        new dev/sober/setting/EnumSetting('Menu Style', 'Panel is one window with tabs and the modules as cards. Dropdown shows the floating category panels.', dev/sober/gui/MenuOptions$Style.Panel);
        this.style = this.add(new dev/sober/setting/EnumSetting('Menu Style', 'Panel is one window with tabs and the modules as cards. Dropdown shows the floating category panels.', dev/sober/gui/MenuOptions$Style.Panel)).visible([lambda: getAsBoolean()]);
        new dev/sober/setting/IntSetting('Panel Width', 'Width of the Panel window in percent of your screen. You can also drag its bottom right corner.', 68, 35, 100);
        this.panelWidth = this.add(new dev/sober/setting/IntSetting('Panel Width', 'Width of the Panel window in percent of your screen. You can also drag its bottom right corner.', 68, 35, 100)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Panel Height', 'Height of the Panel window in percent of your screen. You can also drag its bottom right corner.', 74, 35, 100);
        this.panelHeight = this.add(new dev/sober/setting/IntSetting('Panel Height', 'Height of the Panel window in percent of your screen. You can also drag its bottom right corner.', 74, 35, 100)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Panel Scale', 'Size of the text and everything inside the Panel, in percent. Ctrl and the mouse wheel change it too.', 46, 35, 160);
        this.panelScale = this.add(new dev/sober/setting/IntSetting('Panel Scale', 'Size of the text and everything inside the Panel, in percent. Ctrl and the mouse wheel change it too.', 46, 35, 160)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/StringSetting('Favorites', '', '', 1);
        this.favorites = this.add(new dev/sober/setting/StringSetting('Favorites', '', '', 1)).visible([lambda: getAsBoolean()]);
        new dev/sober/setting/EnumSetting('Format', 'Look of the dropdown menu, the HUD and the start menu. Liquid Glass draws clear see-through glass panels with a light rim and a soft shine.', dev/sober/gui/MenuOptions$Format.Standard);
        this.format = this.add(new dev/sober/setting/EnumSetting('Format', 'Look of the dropdown menu, the HUD and the start menu. Liquid Glass draws clear see-through glass panels with a light rim and a soft shine.', dev/sober/gui/MenuOptions$Format.Standard));
        new dev/sober/setting/IntSetting('Glass Tint', 'How strongly the Liquid Glass is tinted in your accent color, in percent. 0 is clear glass.', 45, 0, 100);
        this.glassTint = this.add(new dev/sober/setting/IntSetting('Glass Tint', 'How strongly the Liquid Glass is tinted in your accent color, in percent. 0 is clear glass.', 45, 0, 100)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/BoolSetting('Shimmer', 'Now and then a soft light runs over the glass panels.', 1);
        this.shimmer = this.add(new dev/sober/setting/BoolSetting('Shimmer', 'Now and then a soft light runs over the glass panels.', 1)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('GUI Scale', 'Size of the panel relative to your screen in percent. It always fits every resolution and Minecraft GUI scale.', 100, 50, 100);
        this.guiScale = this.add(new dev/sober/setting/IntSetting('GUI Scale', 'Size of the panel relative to your screen in percent. It always fits every resolution and Minecraft GUI scale.', 100, 50, 100));
        new dev/sober/setting/IntSetting('Glass Opacity', 'Opacity of the panel in percent.', 88, 55, 100);
        this.glassOpacity = this.add(new dev/sober/setting/IntSetting('Glass Opacity', 'Opacity of the panel in percent.', 88, 55, 100));
        new dev/sober/setting/IntSetting('Background Dim', 'Darkness behind the panel in percent.', 45, 0, 90);
        this.backgroundDim = this.add(new dev/sober/setting/IntSetting('Background Dim', 'Darkness behind the panel in percent.', 45, 0, 90));
        this.group('Theme');
        new dev/sober/setting/EnumSetting('Accent Mode', 'Static color, flowing rainbow or a galaxy shimmer.', dev/sober/gui/MenuOptions$AccentMode.Static);
        this.accentMode = this.add(new dev/sober/setting/EnumSetting('Accent Mode', 'Static color, flowing rainbow or a galaxy shimmer.', dev/sober/gui/MenuOptions$AccentMode.Static));
        new dev/sober/render/Color(139, 92, 246, 255);
        new dev/sober/setting/ColorSetting('Accent', 'Accent color of the GUI, HUD and notifications.', new dev/sober/render/Color(139, 92, 246, 255));
        this.accent = this.add(new dev/sober/setting/ColorSetting('Accent', 'Accent color of the GUI, HUD and notifications.', new dev/sober/render/Color(139, 92, 246, 255))).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Accent Speed', 'Speed of the rainbow and galaxy accent.', 5, 1, 20);
        this.accentSpeed = this.add(new dev/sober/setting/IntSetting('Accent Speed', 'Speed of the rainbow and galaxy accent.', 5, 1, 20)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/render/Color(24, 16, 48, 255);
        new dev/sober/setting/ColorSetting('Panel Color', 'Background color of panels and notifications.', new dev/sober/render/Color(24, 16, 48, 255));
        this.panelColor = this.add(new dev/sober/setting/ColorSetting('Panel Color', 'Background color of panels and notifications.', new dev/sober/render/Color(24, 16, 48, 255)));
        new dev/sober/setting/IntSetting('Panel Opacity', 'How solid the panel backgrounds are, in percent. Module rows stay the same. 100 makes the background fully opaque.', 88, 10, 100);
        this.panelOpacity = this.add(new dev/sober/setting/IntSetting('Panel Opacity', 'How solid the panel backgrounds are, in percent. Module rows stay the same. 100 makes the background fully opaque.', 88, 10, 100));
        new dev/sober/render/Color(255, 255, 255, 255);
        new dev/sober/setting/ColorSetting('Text Color', 'Main text color.', new dev/sober/render/Color(255, 255, 255, 255));
        this.textColor = this.add(new dev/sober/setting/ColorSetting('Text Color', 'Main text color.', new dev/sober/render/Color(255, 255, 255, 255)));
        new dev/sober/setting/IntSetting('Style Version', '', 0, 0, 100);
        this.styleVersion = this.add(new dev/sober/setting/IntSetting('Style Version', '', 0, 0, 100)).visible([lambda: getAsBoolean()]);
        new dev/sober/setting/IntSetting('Look Version', '', 0, 0, 100);
        this.lookVersion = this.add(new dev/sober/setting/IntSetting('Look Version', '', 0, 0, 100)).visible([lambda: getAsBoolean()]);
        new dev/sober/setting/BoolSetting('Uppercase', 'Writes module and panel names in capitals.', 0);
        this.uppercase = this.add(new dev/sober/setting/BoolSetting('Uppercase', 'Writes module and panel names in capitals.', 0));
        new dev/sober/setting/BoolSetting('Background Blur', 'Blurs the game behind the menu for a frosted glass look. Uses the blur strength from the video settings.', 1);
        this.blur = this.add(new dev/sober/setting/BoolSetting('Background Blur', 'Blurs the game behind the menu for a frosted glass look. Uses the blur strength from the video settings.', 1));
        this.group('Fonts');
        new dev/sober/setting/EnumSetting('Menu Font', 'Font of the Click GUI menus, notifications and the region map. Ubuntu is the default. The HUD always uses Ubuntu.', dev/sober/gui/Fonts$Family.Ubuntu);
        this.font = this.add(new dev/sober/setting/EnumSetting('Menu Font', 'Font of the Click GUI menus, notifications and the region map. Ubuntu is the default. The HUD always uses Ubuntu.', dev/sober/gui/Fonts$Family.Ubuntu));
        new dev/sober/setting/EnumSetting('Menu Weight', 'Thickness of the GUI font.', dev/sober/gui/Fonts$Weight.Medium);
        this.fontWeight = this.add(new dev/sober/setting/EnumSetting('Menu Weight', 'Thickness of the GUI font.', dev/sober/gui/Fonts$Weight.Medium)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/EnumSetting('Game Font', 'Font for the whole game: chat, menus, tooltips and signs.', dev/sober/gui/Fonts$Family.Inter);
        this.gameFont = this.add(new dev/sober/setting/EnumSetting('Game Font', 'Font for the whole game: chat, menus, tooltips and signs.', dev/sober/gui/Fonts$Family.Inter));
        new dev/sober/setting/EnumSetting('Game Weight', 'Thickness of the game font.', dev/sober/gui/Fonts$Weight.Regular);
        this.gameWeight = this.add(new dev/sober/setting/EnumSetting('Game Weight', 'Thickness of the game font.', dev/sober/gui/Fonts$Weight.Regular)).visible([lambda: getAsBoolean(this)]);
        this.group('Sounds');
        new dev/sober/setting/IntSetting('Master Volume', 'Volume of all GUI sounds in percent.', 70, 0, 100);
        this.volume = this.add(new dev/sober/setting/IntSetting('Master Volume', 'Volume of all GUI sounds in percent.', 70, 0, 100));
        new dev/sober/setting/EnumSetting('Sound Pack', 'Glass is the iOS style pack: soft glassy ticks, switch clicks, airy open and close chimes and a chime for the Dynamic Island. Glide plays a soft rising tone when the menu opens, a falling one when it closes, a small click when modules turn on or off and calm, soft tones for clicks, switches and typing. Pulse plays a tick with a soft tone when modules turn on or off, a light swish for clicks and a short tock when the menu opens. Silk plays soft, clean tones. Minecraft uses the game sounds.', dev/sober/gui/MenuOptions$SoundPack.Glass);
        this.soundPack = this.add(new dev/sober/setting/EnumSetting('Sound Pack', 'Glass is the iOS style pack: soft glassy ticks, switch clicks, airy open and close chimes and a chime for the Dynamic Island. Glide plays a soft rising tone when the menu opens, a falling one when it closes, a small click when modules turn on or off and calm, soft tones for clicks, switches and typing. Pulse plays a tick with a soft tone when modules turn on or off, a light swish for clicks and a short tock when the menu opens. Silk plays soft, clean tones. Minecraft uses the game sounds.', dev/sober/gui/MenuOptions$SoundPack.Glass)).onChanged([lambda: accept()]);
        new dev/sober/setting/BoolSetting('Open/Close', 'Sound when the GUI opens or closes.', 1);
        this.openSound = this.add(new dev/sober/setting/BoolSetting('Open/Close', 'Sound when the GUI opens or closes.', 1));
        new dev/sober/setting/BoolSetting('Hover', 'Soft tick when hovering modules.', 1);
        this.hoverSound = this.add(new dev/sober/setting/BoolSetting('Hover', 'Soft tick when hovering modules.', 1));
        new dev/sober/setting/EnumSetting('Hover Sound', 'Which sound plays when you hover a module. Changing it plays a preview. Classic is the old sound.', dev/sober/gui/MenuOptions$HoverStyle.Glide);
        java/util/Objects.requireNonNull(this.hoverSound);
        this.hoverStyle = this.add(new dev/sober/setting/EnumSetting('Hover Sound', 'Which sound plays when you hover a module. Changing it plays a preview. Classic is the old sound.', dev/sober/gui/MenuOptions$HoverStyle.Glide)).visible([lambda: getAsBoolean(this.hoverSound)]).onChanged([lambda: accept()]);
        new dev/sober/setting/BoolSetting('Clicks & Toggles', 'Sound when clicking and toggling.', 1);
        this.clickSound = this.add(new dev/sober/setting/BoolSetting('Clicks & Toggles', 'Sound when clicking and toggling.', 1));
        new dev/sober/setting/BoolSetting('Module On/Off', 'Sound when you turn a module on or off in the menu. With Glide and Pulse it only plays in the menu, not on keybinds.', 0);
        this.moduleSound = this.add(new dev/sober/setting/BoolSetting('Module On/Off', 'Sound when you turn a module on or off in the menu. With Glide and Pulse it only plays in the menu, not on keybinds.', 0));
        this.group('Animations');
        new dev/sober/setting/IntSetting('Animation Speed', 'Speed of all GUI animations in percent.', 100, 25, 300);
        this.animationSpeed = this.add(new dev/sober/setting/IntSetting('Animation Speed', 'Speed of all GUI animations in percent.', 100, 25, 300));
        this.group('Keybinds');
        new dev/sober/setting/BoolSetting('Override Keys', 'Keys you bind to modules only toggle the module and no longer trigger Minecraft or server actions, for example G for the DonutSMP quick actions menu.', 1);
        this.overrideKeys = this.add(new dev/sober/setting/BoolSetting('Override Keys', 'Keys you bind to modules only toggle the module and no longer trigger Minecraft or server actions, for example G for the DonutSMP quick actions menu.', 1));
        this.group('Reset');
        new dev/sober/setting/BoolSetting('Reset All', 'Resets SoberClient completely, like the very first start: every module, every setting, every keybind, the HUD and menu layout, your saved configs, friends and areas. Press it twice within 5 seconds. Your old files are moved to config/sober-backups, nothing is deleted.', 0);
        this.resetAll = this.add(new dev/sober/setting/BoolSetting('Reset All', 'Resets SoberClient completely, like the very first start: every module, every setting, every keybind, the HUD and menu layout, your saved configs, friends and areas. Press it twice within 5 seconds. Your old files are moved to config/sober-backups, nothing is deleted.', 0)).onChanged([lambda: accept(this)]);
        this.setKey(344);
        return;
    }
    
     boolean migrate() {
            // stack=7 locals=2 len=567
        i1 = 0;
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 2) goto L93;
        new dev/sober/render/Color(13, 17, 32, 255);
        this.panelColor.set(new dev/sober/render/Color(13, 17, 32, 255));
        this.panelOpacity.set(java/lang/Integer.valueOf(86));
        new dev/sober/render/Color(255, 255, 255, 255);
        this.textColor.set(new dev/sober/render/Color(255, 255, 255, 255));
        this.styleVersion.set(java/lang/Integer.valueOf(2));
        i1 = 1;
          L93:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 4) goto L178;
        this.font.set(dev/sober/gui/Fonts$Family.Xuong);
        this.fontWeight.set(dev/sober/gui/Fonts$Weight.Regular);
        new dev/sober/render/Color(27, 30, 35, 255);
        this.panelColor.set(new dev/sober/render/Color(27, 30, 35, 255));
        this.panelOpacity.set(java/lang/Integer.valueOf(88));
        this.styleVersion.set(java/lang/Integer.valueOf(4));
        i1 = 1;
          L178:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 5) goto L239;
        this.font.set(dev/sober/gui/Fonts$Family.Geist);
        this.fontWeight.set(dev/sober/gui/Fonts$Weight.Regular);
        this.uppercase.set(java/lang/Boolean.valueOf(0));
        this.styleVersion.set(java/lang/Integer.valueOf(5));
        i1 = 1;
          L239:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 6) goto L302;
        this.font.set(dev/sober/gui/Fonts$Family.Ubuntu);
        this.fontWeight.set(dev/sober/gui/Fonts$Weight.Medium);
        this.blur.set(java/lang/Boolean.valueOf(1));
        this.styleVersion.set(java/lang/Integer.valueOf(6));
        i1 = 1;
          L302:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 7) goto L369;
        this.accentMode.set(dev/sober/gui/MenuOptions$AccentMode.Static);
        new dev/sober/render/Color(255, 210, 31, 255);
        this.accent.set(new dev/sober/render/Color(255, 210, 31, 255));
        this.styleVersion.set(java/lang/Integer.valueOf(7));
        i1 = 1;
          L369:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 8) goto L422;
        this.soundPack.set(dev/sober/gui/MenuOptions$SoundPack.Pulse);
        this.moduleSound.set(java/lang/Boolean.valueOf(1));
        this.styleVersion.set(java/lang/Integer.valueOf(8));
        i1 = 1;
          L422:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 9) goto L486;
        this.soundPack.set(dev/sober/gui/MenuOptions$SoundPack.Glide);
        this.moduleSound.set(java/lang/Boolean.valueOf(1));
        this.openSound.set(java/lang/Boolean.valueOf(1));
        this.styleVersion.set(java/lang/Integer.valueOf(9));
        i1 = 1;
          L486:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 10) goto L538;
        this.soundPack.set(dev/sober/gui/MenuOptions$SoundPack.Glide);
        this.hoverStyle.set(dev/sober/gui/MenuOptions$HoverStyle.Glide);
        this.styleVersion.set(java/lang/Integer.valueOf(10));
        i1 = 1;
          L538:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 11) goto L660;
        this.accentMode.set(dev/sober/gui/MenuOptions$AccentMode.Static);
        new dev/sober/render/Color(139, 92, 246, 255);
        this.accent.set(new dev/sober/render/Color(139, 92, 246, 255));
        new dev/sober/render/Color(24, 16, 48, 255);
        this.panelColor.set(new dev/sober/render/Color(24, 16, 48, 255));
        this.panelOpacity.set(java/lang/Integer.valueOf(90));
        this.font.set(dev/sober/gui/Fonts$Family.Montserrat);
        this.fontWeight.set(dev/sober/gui/Fonts$Weight.Medium);
        this.styleVersion.set(java/lang/Integer.valueOf(11));
        i1 = 1;
          L660:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 12) goto L725;
        this.format.set(dev/sober/gui/MenuOptions$Format.LiquidGlass);
        this.glassTint.set(java/lang/Integer.valueOf(45));
        this.shimmer.set(java/lang/Boolean.valueOf(1));
        this.styleVersion.set(java/lang/Integer.valueOf(12));
        i1 = 1;
          L725:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 13) goto L767;
        this.format.set(dev/sober/gui/MenuOptions$Format.Standard);
        this.styleVersion.set(java/lang/Integer.valueOf(13));
        i1 = 1;
          L767:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 14) goto L809;
        this.style.set(dev/sober/gui/MenuOptions$Style.Panel);
        this.styleVersion.set(java/lang/Integer.valueOf(14));
        i1 = 1;
          L809:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 15) goto L851;
        this.style.set(dev/sober/gui/MenuOptions$Style.Panel);
        this.styleVersion.set(java/lang/Integer.valueOf(15));
        i1 = 1;
          L851:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 16) goto L919;
        this.panelScale.set(java/lang/Integer.valueOf(80));
        this.panelWidth.set(java/lang/Integer.valueOf(74));
        this.panelHeight.set(java/lang/Integer.valueOf(80));
        this.styleVersion.set(java/lang/Integer.valueOf(16));
        i1 = 1;
          L919:
        if (((java/lang/Integer) this.styleVersion.get()).intValue() >= 17) goto L963;
        this.panelScale.set(java/lang/Integer.valueOf(65));
        this.styleVersion.set(java/lang/Integer.valueOf(17));
        i1 = 1;
          L963:
        if (((java/lang/Integer) this.lookVersion.get()).intValue() >= 3) goto L1133;
        this.accentMode.set(dev/sober/gui/MenuOptions$AccentMode.Static);
        new dev/sober/render/Color(255, 255, 255, 255);
        this.accent.set(new dev/sober/render/Color(255, 255, 255, 255));
        new dev/sober/render/Color(8, 8, 10, 255);
        this.panelColor.set(new dev/sober/render/Color(8, 8, 10, 255));
        new dev/sober/render/Color(255, 255, 255, 255);
        this.textColor.set(new dev/sober/render/Color(255, 255, 255, 255));
        this.panelOpacity.set(java/lang/Integer.valueOf(90));
        this.format.set(dev/sober/gui/MenuOptions$Format.LiquidGlass);
        this.glassTint.set(java/lang/Integer.valueOf(0));
        this.shimmer.set(java/lang/Boolean.valueOf(0));
        this.blur.set(java/lang/Boolean.valueOf(1));
        this.lookVersion.set(java/lang/Integer.valueOf(3));
        i1 = 1;
          L1133:
        if (((java/lang/Integer) this.lookVersion.get()).intValue() >= 4) goto L1219;
        this.style.set(dev/sober/gui/MenuOptions$Style.Panel);
        this.panelScale.set(java/lang/Integer.valueOf(52));
        this.panelWidth.set(java/lang/Integer.valueOf(70));
        this.panelHeight.set(java/lang/Integer.valueOf(74));
        this.format.set(dev/sober/gui/MenuOptions$Format.LiquidGlass);
        this.lookVersion.set(java/lang/Integer.valueOf(4));
        i1 = 1;
          L1219:
        if (((java/lang/Integer) this.lookVersion.get()).intValue() >= 6) goto L1272;
        this.soundPack.set(dev/sober/gui/MenuOptions$SoundPack.Glass);
        this.moduleSound.set(java/lang/Boolean.valueOf(1));
        this.lookVersion.set(java/lang/Integer.valueOf(6));
        i1 = 1;
          L1272:
        if (((java/lang/Integer) this.lookVersion.get()).intValue() >= 5) goto L1314;
        this.panelScale.set(java/lang/Integer.valueOf(46));
        this.lookVersion.set(java/lang/Integer.valueOf(5));
        i1 = 1;
          L1314:
        return i1;
    }
    
    private void pressReset(boolean boolean) {
            // stack=4 locals=4 len=31
        if (boolean == 0) goto L68;
        this.resetAll.set(java/lang/Boolean.valueOf(0));
        l2 = java/lang/System.currentTimeMillis();
        // lcmp l2 - this.resetArmedAt <=> 5000
        if (cmp <= 0) goto L52;
        this.resetArmedAt = l2;
        dev/sober/gui/Notifications.push('Reset All', 'Press Reset All again within 5 seconds to reset everything.', dev/sober/gui/Notifications$Type.WARNING);
        goto L68;
          L52:
        this.resetArmedAt = 0L;
        dev/sober/gui/MenuOptions.mc.execute([lambda: run()]);
          L68:
        return;
    }
    
     void onEnable() {
            // stack=2 locals=1 len=8
        dev/sober/gui/MenuOptions.mc.method_1507(dev/sober/gui/MenuKit.menu());
        dev/sober/gui/UiSounds.open();
        this.setEnabledSilently(0);
        return;
    }
    
     boolean showInHud() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private /*syn*/ void lambda$new$16(Boolean boolean) {
            // stack=2 locals=2 len=5
        this.pressReset(boolean.booleanValue());
        return;
    }
    
    private static /*syn*/ void lambda$new$15(MenuOptions$HoverStyle menuOptionsHoverStyle) {
            // stack=0 locals=1 len=2
        dev/sober/gui/UiSounds.previewHover();
        return;
    }
    
    private static /*syn*/ void lambda$new$14(MenuOptions$SoundPack menuOptionsSoundPack) {
            // stack=0 locals=1 len=2
        dev/sober/gui/UiSounds.click();
        return;
    }
    
    private /*syn*/ boolean lambda$new$13() {
            // stack=1 locals=1 len=6
        return ((dev/sober/gui/Fonts$Family) this.gameFont.get()).hasWeights();
    }
    
    private /*syn*/ boolean lambda$new$12() {
            // stack=1 locals=1 len=6
        return ((dev/sober/gui/Fonts$Family) this.font.get()).hasWeights();
    }
    
    private static /*syn*/ boolean lambda$new$11() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    private static /*syn*/ boolean lambda$new$10() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$9() {
            // stack=2 locals=1 len=9
        if (this.accentMode.get() == dev/sober/gui/MenuOptions$AccentMode.Static) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$8() {
            // stack=2 locals=1 len=9
        if (this.accentMode.get() != dev/sober/gui/MenuOptions$AccentMode.Static) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$7() {
            // stack=2 locals=1 len=9
        if (this.format.get() != dev/sober/gui/MenuOptions$Format.LiquidGlass) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$6() {
            // stack=2 locals=1 len=9
        if (this.format.get() != dev/sober/gui/MenuOptions$Format.LiquidGlass) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$new$5() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$4() {
            // stack=2 locals=1 len=9
        if (this.style.get() != dev/sober/gui/MenuOptions$Style.Panel) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=9
        if (this.style.get() != dev/sober/gui/MenuOptions$Style.Panel) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=9
        if (this.style.get() != dev/sober/gui/MenuOptions$Style.Panel) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$new$1() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.theme.get() != dev/sober/gui/UiTheme$Preset.Custom) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
}
