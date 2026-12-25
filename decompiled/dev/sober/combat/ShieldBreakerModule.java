// === dev/sober/combat/ShieldBreakerModule   (dev/sober/combat/ShieldBreakerModule.class)
final class ShieldBreakerModule extends dev/sober/combat/SoberModule {
    private final EnumSetting mode;
    private final KeySetting activateKey;
    private final BoolSetting switchBack;
    private final SoberModule$NumberOption switchDelay;
    private int previousSlot;
    private int ticks;
    private boolean restoring;
    
     void <init>() {
            // stack=11 locals=1 len=47
        super('Shield Breaker', 'Switch to an axe against a blocking player');
        this.previousSlot = 1;
        this.group('Options');
        this.mode = this.choice('Mode', dev/sober/combat/ShieldBreakerModule$Mode.Automatic);
        this.group('Controls');
        this.activateKey = this.key('Action key', 1);
        this.group('Options');
        this.switchBack = this.flag('Switch back', 1);
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 3.0, 0.0, 1.0);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
    private void reset() {
            // stack=2 locals=1 len=10
        this.previousSlot = 1;
        this.ticks = 0;
        this.restoring = 0;
        return;
    }
    
     void tick(Action action) {
            // stack=5 locals=4 len=126
        if (dev/sober/combat/ShieldBreakerModule.mc.field_1724 == null) goto L18;
        if (dev/sober/combat/ShieldBreakerModule.mc.field_1761 != null) goto L19;
          L18:
        return;
          L19:
        if (this.restoring == 0) goto L87;
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L87;
        if (this.ticks >= this.switchDelay.getIntValue()) goto L67;
        this.ticks = this.ticks + 1;
        return;
          L67:
        if (this.previousSlot == 1) goto L82;
        dev/sober/combat/InventoryUtils.selectHotbarSlot(this.previousSlot);
          L82:
        this.reset();
        return;
          L87:
        if (this.mode.get() == dev/sober/combat/ShieldBreakerModule$Mode.Automatic) goto L120;
        if (dev/sober/combat/Combat.pressed(((java/lang/Integer) this.activateKey.get()).intValue()) != 0) goto L120;
        return;
          L120:
        o3 = dev/sober/combat/ShieldBreakerModule.mc.field_1692;
        if ((o3 instanceof net/minecraft/class_1657) == 0) goto L154;
        o2 = ((net/minecraft/class_1657) o3);
        if (o2.method_6039() == 0) goto L154;
        if (this.behindShield(o2) == 0) goto L155;
          L154:
        return;
          L155:
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L195;
        if (this.previousSlot != 1) goto L195;
        this.previousSlot = dev/sober/combat/ShieldBreakerModule.mc.field_1724.method_31548().method_67532();
          L195:
        /* new java/lang/Object[] */
        new array[0] = [lambda: test()];
        new array[1] = java/lang/Long.valueOf(0L);
        if (dev/sober/combat/InventoryUtils.selectItem(new array) != 0) goto L221;
        return;
          L221:
        dev/sober/combat/ShieldBreakerModule.mc.field_1761.method_2918(dev/sober/combat/ShieldBreakerModule.mc.field_1724, o2);
        dev/sober/combat/ShieldBreakerModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L283;
        if (this.previousSlot == 1) goto L283;
        this.restoring = 1;
        this.ticks = 0;
          L283:
        return;
    }
    
    private boolean behindShield(class_1657 class_1657) {
            // stack=10 locals=8 len=47
        o2 = dev/sober/combat/ShieldBreakerModule.mc.field_1724.method_73189().method_1020(class_1657.method_73189()).method_1029();
        d3 = java/lang/Math.toRadians((double) class_1657.method_36454());
        d5 = java/lang/Math.toRadians((double) class_1657.method_36455());
        new net/minecraft/class_243((-java/lang/Math.sin(d3)) * java/lang/Math.cos(d5), (-java/lang/Math.sin(d5)), java/lang/Math.cos(d3) * java/lang/Math.cos(d5));
        o7 = new net/minecraft/class_243((-java/lang/Math.sin(d3)) * java/lang/Math.cos(d5), (-java/lang/Math.sin(d5)), java/lang/Math.cos(d3) * java/lang/Math.cos(d5)).method_1029();
        if (Double.compare(o7.method_1026(o2), 0.0) >= 0) goto L93;
        goto L94;
          L93:
          L94:
        return 0;
    }
    
    /*syn*/ /*bridge*/ void packet(Action action) {
            // stack=2 locals=2 len=4
        this.packet(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void margin(Action action) {
            // stack=2 locals=2 len=4
        this.margin(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void mine(Action action) {
            // stack=2 locals=2 len=4
        this.mine(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void use(Action action) {
            // stack=2 locals=2 len=4
        this.use(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void attack(Action action) {
            // stack=2 locals=2 len=4
        this.attack(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void pop(Action action) {
            // stack=2 locals=2 len=4
        this.pop(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void frame(Action action) {
            // stack=2 locals=2 len=4
        this.frame(action);
        return;
    }
    
    private static /*syn*/ boolean lambda$tick$0(class_1792 class_1792) {
            // stack=1 locals=1 len=3
        return (class_1792 instanceof net/minecraft/class_1743);
    }
}
