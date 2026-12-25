// === dev/sober/modules/Sneak   (dev/sober/modules/Sneak.class)
final class Sneak extends dev/sober/module/BusModule {
    static Sneak active;
    private final ModeSetting mode;
    
     void <init>() {
            // stack=11 locals=1 len=28
        super('sneak', 'Sneak', 'Sneaks for you.', dev/sober/module/ModuleCategory.MOVEMENT);
        /* new java/lang/String[] */
        new array[0] = 'Packet';
        new array[1] = 'Vanilla';
        'Mode' = new dev/sober/setting/lite/ModeSetting('Vanilla', 2, new array);
        this.mode = ((dev/sober/setting/lite/ModeSetting) 'mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/Sneak.active = this;
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/Sneak.active = null;
        return;
    }
    
     boolean doPacket() {
            // stack=2 locals=1 len=14
        if (this.isEnabled() == 0) goto L29;
        if (this.mode.is('Packet') == 0) goto L29;
        if (dev/sober/modules/Sneak.isFlying() != 0) goto L29;
        goto L30;
          L29:
          L30:
        return 0;
    }
    
     boolean doVanilla() {
            // stack=2 locals=1 len=14
        if (this.isEnabled() == 0) goto L29;
        if (this.mode.is('Vanilla') == 0) goto L29;
        if (dev/sober/modules/Sneak.isFlying() != 0) goto L29;
        goto L30;
          L29:
          L30:
        return 0;
    }
    
    private static boolean isFlying() {
            // stack=1 locals=1 len=13
        o0 = net/minecraft/class_310.method_1551().field_1724;
        if (o0 == null) goto L21;
        if (o0.method_31549().field_7479 == 0) goto L25;
          L21:
        goto L26;
          L25:
          L26:
        return 0;
    }
}
