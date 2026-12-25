// === dev/sober/modules/TridentBoost   (dev/sober/modules/TridentBoost.class)
final class TridentBoost extends dev/sober/module/BusModule {
    static TridentBoost active;
    private final NumberSetting boost;
    private final BooleanSetting outOfWater;
    
     void <init>() {
            // stack=9 locals=1 len=33
        super('trident-boost', 'Trident Boost', 'Boosts you when using riptide with a trident.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/NumberSetting('Boost', 2.0f, 0.10000000149011612, 10.0);
        this.boost = ((dev/sober/setting/lite/NumberSetting) this.addSetting('boost', new dev/sober/setting/lite/NumberSetting('Boost', 2.0f, 0.10000000149011612, 10.0).step(0.10000000149011612)));
        new dev/sober/setting/lite/BooleanSetting('Out Of Water', 1);
        this.outOfWater = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('out-of-water', new dev/sober/setting/lite/BooleanSetting('Out Of Water', 1)));
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/TridentBoost.active = this;
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/TridentBoost.active = null;
        return;
    }
    
    static double riptideMultiplier() {
            // stack=2 locals=1 len=11
        o0 = dev/sober/modules/TridentBoost.active;
        if (o0 == null) goto L19;
        goto L20;
          L19:
          L20:
        return 1.0;
    }
    
    static boolean allowOutOfWater() {
            // stack=1 locals=1 len=12
        o0 = dev/sober/modules/TridentBoost.active;
        if (o0 == null) goto L22;
        if (o0.outOfWater.get() == 0) goto L22;
        goto L23;
          L22:
          L23:
        return 0;
    }
}
