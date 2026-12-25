// === dev/sober/modules/AutoJump   (dev/sober/modules/AutoJump.class)
final class AutoJump extends dev/sober/module/BusModule {
    private final ModeSetting mode;
    private final ModeSetting jumpIf;
    private final NumberSetting velocityHeight;
    
     void <init>() {
            // stack=11 locals=1 len=68
        super('auto-jump', 'Auto Jump', 'Automatically jumps.', dev/sober/module/ModuleCategory.MOVEMENT);
        /* new java/lang/String[] */
        new array[0] = 'Jump';
        new array[1] = 'LowHop';
        'Mode' = new dev/sober/setting/lite/ModeSetting('Jump', 2, new array);
        this.mode = ((dev/sober/setting/lite/ModeSetting) 'mode'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        /* new java/lang/String[] */
        new array[0] = 'Sprinting';
        new array[1] = 'Walking';
        new array[2] = 'Always';
        'Jump If' = new dev/sober/setting/lite/ModeSetting('Always', 3, new array);
        this.jumpIf = ((dev/sober/setting/lite/ModeSetting) 'jump-if'.addSetting(new dev/sober/setting/lite/ModeSetting{}, new dev/sober/setting/lite/ModeSetting{}));
        new dev/sober/setting/lite/NumberSetting('Velocity Height', 0.25, 0.0f, 2.0f);
        this.velocityHeight = ((dev/sober/setting/lite/NumberSetting) this.addSetting('velocity-height', new dev/sober/setting/lite/NumberSetting('Velocity Height', 0.25, 0.0f, 2.0f).step(0.05000000074505806)));
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=7
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.PRE, [lambda: accept(this)]);
        return;
    }
    
    private void onPreTick(TickEvent tickEvent) {
            // stack=7 locals=4 len=37
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (o2 == null) goto L77;
        if (o2.method_24828() == 0) goto L77;
        if (o2.method_5715() != 0) goto L77;
        if (this.shouldJump(o2) == 0) goto L77;
        if (this.mode.is('Jump') == 0) goto L52;
        o2.method_6043();
        goto L77;
          L52:
        o3 = o2.method_18798();
        o2.method_18800(o3.field_1352, (double) this.velocityHeight.get(), o3.field_1350);
          L77:
        return;
    }
    
    private boolean shouldJump(class_746 class_746) {
            // stack=2 locals=6 len=53
        if (Float.compare(class_746.field_6250, 0.0f) != 0) goto L18;
        if (Float.compare(class_746.field_6212, 0.0f) == 0) goto L22;
          L18:
        goto L23;
          L22:
          L23:
        i2 = 0;
        o3 = this.jumpIf.get();
        o4 = o3;
        i5 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o4.equals('Sprinting') == 0) goto L97;
        i5 = 0;
        goto L97;
        if (o4.equals('Walking') == 0) goto L97;
        i5 = 1;
          L97:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (class_746.method_5624() == 0) goto L139;
        if (i2 == 0) goto L139;
        goto L148;
          L139:
        goto L148;
        goto L148;
          L147:
          L148:
        return 1;
    }
}
