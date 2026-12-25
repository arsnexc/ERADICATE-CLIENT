// === dev/sober/modules/Spider   (dev/sober/modules/Spider.class)
final class Spider extends dev/sober/module/BusModule {
    private static final double CLIMB_VELOCITY_THRESHOLD;
    private final NumberSetting climbSpeed;
    
     void <init>() {
            // stack=9 locals=1 len=22
        super('spider', 'Spider', 'Allows you to climb walls like a spider.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/NumberSetting('Climb Speed', 0.20000000298023224, 0.0f, 10.0);
        this.climbSpeed = ((dev/sober/setting/lite/NumberSetting) this.addSetting('climb-speed', new dev/sober/setting/lite/NumberSetting('Climb Speed', 0.20000000298023224, 0.0f, 10.0).step(0.10000000149011612)));
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=7
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.POST, [lambda: accept(this)]);
        return;
    }
    
    private void onPostTick(TickEvent tickEvent) {
            // stack=7 locals=4 len=27
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 == null) goto L54;
        if (o2.field_5976 == 0) goto L54;
        o3 = o2.method_18798();
        if (Double.compare(o3.field_1351, 0.2) >= 0) goto L54;
        o2.method_18800(o3.field_1352, (double) this.climbSpeed.get(), o3.field_1350);
          L54:
        return;
    }
}
