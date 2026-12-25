// === dev/sober/combat/AutoTotemModule   (dev/sober/combat/AutoTotemModule.class)
final class AutoTotemModule extends dev/sober/combat/SoberModule {
    private final EnumSetting mode;
    private final SoberModule$NumberOption delay;
    private int countdown;
    private boolean popPending;
    
     void <init>() {
            // stack=11 locals=1 len=26
        super('Auto Totem', 'Move an inventory totem to the offhand');
        this.group('Options');
        this.mode = this.choice('Mode', dev/sober/combat/TotemMode.ALWAYS);
        this.group('Timing');
        this.delay = this.number('Delay', 0.0, 5.0, 1.0, 1.0);
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=9
        this.onDisable();
        this.popPending = 0;
        this.countdown = 0;
        return;
    }
    
     void pop(Action action) {
            // stack=2 locals=2 len=18
        if (this.mode.get() != dev/sober/combat/TotemMode.ON_POP) goto L22;
        if (dev/sober/combat/AutoTotemModule.mc.field_1724 != null) goto L23;
          L22:
        return;
          L23:
        this.popPending = 1;
        this.countdown = this.delay.getIntValue();
        return;
    }
    
     void tick(Action action) {
            // stack=3 locals=2 len=77
        if (dev/sober/combat/AutoTotemModule.mc.field_1724 == null) goto L18;
        if (dev/sober/combat/AutoTotemModule.mc.field_1761 != null) goto L19;
          L18:
        return;
          L19:
        if (dev/sober/combat/AutoTotemModule.mc.field_1755 != null) goto L49;
        if (dev/sober/combat/AutoTotemModule.mc.field_1724.field_7512 == dev/sober/combat/AutoTotemModule.mc.field_1724.field_7498) goto L50;
          L49:
        return;
          L50:
        if (this.mode.get() != dev/sober/combat/TotemMode.ON_POP) goto L100;
        if (this.popPending != 0) goto L71;
        return;
          L71:
        if (this.countdown <= 0) goto L89;
        this.countdown = this.countdown - 1;
        return;
          L89:
        this.popPending = 0;
        this.equipTotem();
        return;
          L100:
        if (dev/sober/combat/AutoTotemModule.mc.field_1724.method_31548().method_5438(40).method_31574(net/minecraft/class_1802.field_8288) == 0) goto L135;
        this.countdown = this.delay.getIntValue();
        return;
          L135:
        if (this.countdown <= 0) goto L153;
        this.countdown = this.countdown - 1;
        return;
          L153:
        if (this.equipTotem() == 0) goto L171;
        this.countdown = this.delay.getIntValue();
          L171:
        return;
    }
    
    private boolean equipTotem() {
            // stack=6 locals=2 len=33
        i1 = this.findInventoryItem(net/minecraft/class_1802.field_8288);
        if (i1 != 1) goto L15;
        return 0;
          L15:
        if (i1 >= 9) goto L46;
        goto L47;
          L46:
          L47:
        dev/sober/combat/AutoTotemModule.mc.field_1724.field_7512.field_7763.method_2906(i1 + 36, i1, 40, net/minecraft/class_1713.field_7791, dev/sober/combat/AutoTotemModule.mc.field_1724);
        dev/sober/combat/AutoTotemModule.mc.field_1724.method_7346();
        return 1;
    }
    
     int findInventoryItem(class_1792 class_1792) {
            // stack=2 locals=3 len=24
        if (dev/sober/combat/AutoTotemModule.mc.field_1724 != null) goto L11;
        return 1;
          L11:
        i2 = 0;
          L13:
        if (i2 >= 36) goto L47;
        if (dev/sober/combat/AutoTotemModule.mc.field_1724.method_31548().method_5438(i2).method_31574(class_1792) == 0) goto L41;
        return i2;
          L41:
        i2 += 1;
        goto L13;
          L47:
        return 1;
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
    
    /*syn*/ /*bridge*/ void frame(Action action) {
            // stack=2 locals=2 len=4
        this.frame(action);
        return;
    }
}
