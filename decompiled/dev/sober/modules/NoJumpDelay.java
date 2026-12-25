// === dev/sober/modules/NoJumpDelay   (dev/sober/modules/NoJumpDelay.class)
final class NoJumpDelay extends dev/sober/module/BusModule {
    static NoJumpDelay active;
    private final NumberSetting cooldown;
    private final NumberSetting variance;
    
     void <init>() {
            // stack=9 locals=1 len=37
        super('no-jump-delay', 'No Jump Delay', 'Removes the delay between jumps.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/NumberSetting('Cooldown', 0.0f, 0.0f, 9.0);
        this.cooldown = ((dev/sober/setting/lite/NumberSetting) this.addSetting('cooldown', new dev/sober/setting/lite/NumberSetting('Cooldown', 0.0f, 0.0f, 9.0).step(1.0f)));
        new dev/sober/setting/lite/NumberSetting('Variance', 0.0f, 0.0f, 4.0);
        this.variance = ((dev/sober/setting/lite/NumberSetting) this.addSetting('variance', new dev/sober/setting/lite/NumberSetting('Variance', 0.0f, 0.0f, 4.0).step(1.0f)));
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/NoJumpDelay.active = this;
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        dev/sober/modules/NoJumpDelay.active = null;
        return;
    }
    
     int rearm(int int) {
            // stack=4 locals=4 len=22
        i2 = this.cooldown.getInt();
        i3 = this.variance.getInt();
        if (i3 <= 0) goto L32;
        i2 = i2 + java/util/concurrent/ThreadLocalRandom.current().nextInt(i3 + 1);
          L32:
        return java/lang/Math.min(int, i2);
    }
}
