// === dev/sober/modules/RelogMethod   (dev/sober/modules/RelogMethod.class)
 class RelogMethod extends dev/sober/module/Module {
    private final Setting mode;
    private final KeySetting relogKey;
    private final Setting height;
    private final Setting trigger;
    private final Setting rejoin;
    private final Setting delay;
    private final Setting autoOff;
    private boolean armed;
    private boolean joinChecked;
    private boolean keyDown;
    private class_642 server;
    private long rejoinAt;
    private int triggeredY;
    private boolean byKey;
    
     void <init>() {
            // stack=9 locals=1 len=104
        super('Relog Method', 'Logs out when you reach a set height or press your relog key, and joins again right away.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/EnumSetting('Mode', 'Height relogs when you pass a Y level. Keybind relogs when you press your relog key.', dev/sober/modules/RelogMethod$Mode.Height);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'Height relogs when you pass a Y level. Keybind relogs when you press your relog key.', dev/sober/modules/RelogMethod$Mode.Height));
        new dev/sober/setting/KeySetting('Relog Key', 'Relogs when you press it. Click and press a key. Right click removes it.', [lambda: get()]);
        this.relogKey = ((dev/sober/setting/KeySetting) this.add(new dev/sober/setting/KeySetting('Relog Key', 'Relogs when you press it. Click and press a key. Right click removes it.', [lambda: get()])).visible([lambda: getAsBoolean(this)]));
        new dev/sober/setting/IntSetting('Height', 'Y level that triggers the relog.', 0, -64, 320);
        this.height = this.add(new dev/sober/setting/IntSetting('Height', 'Y level that triggers the relog.', 0, -64, 320)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/EnumSetting('Trigger', 'Relog when you go below or above the height.', dev/sober/modules/RelogMethod$Trigger.Below);
        this.trigger = this.add(new dev/sober/setting/EnumSetting('Trigger', 'Relog when you go below or above the height.', dev/sober/modules/RelogMethod$Trigger.Below)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/BoolSetting('Rejoin', 'Joins the server again right after the logout.', 1);
        this.rejoin = this.add(new dev/sober/setting/BoolSetting('Rejoin', 'Joins the server again right after the logout.', 1));
        new dev/sober/setting/IntSetting('Rejoin Delay', 'Milliseconds to wait before joining again.', 1000, 0, 10000);
        java/util/Objects.requireNonNull(this.rejoin);
        this.delay = this.add(new dev/sober/setting/IntSetting('Rejoin Delay', 'Milliseconds to wait before joining again.', 1000, 0, 10000)).visible([lambda: getAsBoolean(this.rejoin)]);
        new dev/sober/setting/BoolSetting('Auto Off', 'Turns Relog Method off after one relog. Off keeps it running for the next relog.', 0);
        this.autoOff = this.add(new dev/sober/setting/BoolSetting('Auto Off', 'Turns Relog Method off after one relog. Off keeps it running for the next relog.', 0));
        this.rejoinAt = -1;
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick(this)]);
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=23
        if (dev/sober/modules/RelogMethod.mc.field_1724 == null) goto L26;
        if (this.past(dev/sober/modules/RelogMethod.mc.field_1724.method_23318()) != 0) goto L30;
          L26:
        goto L31;
          L30:
          L31:
        1.armed = 0;
        this.keyDown = this.relogKey.isPressed();
        this.rejoinAt = -1;
        return;
    }
    
     void onDisable() {
            // stack=3 locals=1 len=4
        this.rejoinAt = -1;
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=4
        this.joinChecked = 0;
        return;
    }
    
    private boolean past(double double) {
            // stack=4 locals=3 len=31
        if (this.trigger.get() != dev/sober/modules/RelogMethod$Trigger.Below) goto L40;
        if (Double.compare(double, (double) ((java/lang/Integer) this.height.get()).intValue()) > 0) goto L36;
        goto L64;
          L36:
        goto L64;
          L40:
        if (Double.compare(double, (double) ((java/lang/Integer) this.height.get()).intValue()) < 0) goto L63;
        goto L64;
          L63:
          L64:
        return 0;
    }
    
     void onTick() {
            // stack=4 locals=3 len=89
        if (this.mode.get() == dev/sober/modules/RelogMethod$Mode.Keybind) goto L120;
        if (dev/sober/modules/RelogMethod.mc.field_1724 == null) goto L200;
        if (dev/sober/modules/RelogMethod.mc.method_1542() != 0) goto L200;
        if (dev/sober/modules/RelogMethod.mc.field_1724.field_6012 < 40) goto L200;
        d1 = dev/sober/modules/RelogMethod.mc.field_1724.method_23318();
        if (this.joinChecked != 0) goto L80;
        this.joinChecked = 1;
        if (this.past(d1) == 0) goto L80;
        this.armed = 0;
          L80:
        if (this.armed != 0) goto L103;
        if (this.past(d1) != 0) goto L117;
        this.armed = 1;
        goto L117;
          L103:
        if (this.past(d1) == 0) goto L117;
        this.relog(d1, 0);
          L117:
        goto L200;
          L120:
        d1 = this.relogKey.isPressed();
        if (d1 == 0) goto L143;
        if (this.keyDown != 0) goto L143;
        goto L144;
          L143:
          L144:
        i2 = 0;
        this.keyDown = d1;
        if (i2 == 0) goto L200;
        if (dev/sober/modules/RelogMethod.mc.field_1724 == null) goto L200;
        if (dev/sober/modules/RelogMethod.mc.method_1542() != 0) goto L200;
        if (dev/sober/modules/RelogMethod.mc.field_1724.field_6012 < 40) goto L200;
        this.relog(dev/sober/modules/RelogMethod.mc.field_1724.method_23318(), 1);
          L200:
        return;
    }
    
    private void relog(double double, boolean boolean) {
            // stack=5 locals=5 len=52
        o4 = dev/sober/modules/RelogMethod.mc.method_1558();
        if (o4 == null) goto L120;
        this.armed = 0;
        this.server = o4;
        this.byKey = boolean;
        this.triggeredY = (int) java/lang/Math.floor(double);
        if (((java/lang/Boolean) this.rejoin.get()).booleanValue() == 0) goto L76;
        goto L79;
          L76:
          L79:
        java/lang/System.currentTimeMillis() + (long) ((java/lang/Integer) this.delay.get()).intValue().rejoinAt = -1;
        if (((java/lang/Boolean) this.autoOff.get()).booleanValue() == 0) goto L109;
        this.setEnabledSilently(0);
        dev/sober/SoberClient.CONFIG.save();
          L109:
        dev/sober/modules/RelogMethod.mc.execute([lambda: run()]);
          L120:
        return;
    }
    
    private void tickAlways(class_310 class_310) {
            // stack=6 locals=3 len=96
        // lcmp this.rejoinAt <=> 0L
        if (cmp < 0) goto L193;
        if (this.server == null) goto L193;
        // lcmp java/lang/System.currentTimeMillis() <=> this.rejoinAt
        if (cmp < 0) goto L193;
        if (class_310.field_1687 != null) goto L193;
        if (class_310.method_1562() != null) goto L193;
        this.rejoinAt = -1;
        o2 = this.server;
        new net/minecraft/class_442();
        new net/minecraft/class_500(new net/minecraft/class_442());
        net/minecraft/class_412.method_36877(new net/minecraft/class_500(new net/minecraft/class_442()), class_310, net/minecraft/class_639.method_2950(o2.field_3761), o2, 0, null);
        if (((java/lang/Boolean) this.autoOff.get()).booleanValue() == 0) goto L121;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.triggeredY);
        'Relogged at Y %d. Relog Method is now off.'.info(1, new array);
        goto L193;
          L121:
        if (this.byKey == 0) goto L162;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.triggeredY);
        new array[1] = this.relogKey.display();
        'Relogged at Y %d. Press %s to relog again.'.info(2, new array);
        goto L193;
          L162:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(this.triggeredY);
        new array[1] = this.height.get();
        'Relogged at Y %d. Relog Method stays on and triggers again after you went back past Y %d.'.info(2, new array);
          L193:
        return;
    }
    
     String getInfoString() {
            // stack=2 locals=1 len=23
        if (this.mode.get() != dev/sober/modules/RelogMethod$Mode.Keybind) goto L23;
        goto L60;
          L23:
        if (this.trigger.get() != dev/sober/modules/RelogMethod$Trigger.Below) goto L42;
        goto L45;
          L42:
          L45:
          L60:
        return [lambda: makeConcatWithConstants('> ', java/lang/String.valueOf(this.height.get()))];
    }
    
    private static /*syn*/ void lambda$relog$4() {
            // stack=2 locals=0 len=5
        dev/sober/modules/RelogMethod.mc.method_73360(net/minecraft/class_2561.method_43470('SoberClient Relog Method'));
        return;
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/RelogMethod$Mode.Height) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/RelogMethod$Mode.Height) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/RelogMethod$Mode.Keybind) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private static /*syn*/ class_304 lambda$new$0() {
            // stack=1 locals=0 len=2
        return null;
    }
}
