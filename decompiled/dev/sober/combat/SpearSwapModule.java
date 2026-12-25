// === dev/sober/combat/SpearSwapModule   (dev/sober/combat/SpearSwapModule.class)
final class SpearSwapModule extends dev/sober/combat/SoberModule {
    private static final class_1792[] SPEARS;
    private final BoolSetting lunge;
    private final BoolSetting sharpness;
    private final BoolSetting onlySword;
    private final BoolSetting onlyAxe;
    private final BoolSetting switchBack;
    private final SoberModule$NumberOption switchDelay;
    private boolean restoring;
    private int previousSlot;
    private int restoreTicks;
    
     void <init>() {
            // stack=11 locals=1 len=53
        super('Spear Swap', 'Switch to a spear for an attack');
        this.previousSlot = 1;
        this.group('Options');
        this.lunge = this.flag('Lunge', 1);
        this.sharpness = this.flag('Sharpness', 0);
        this.onlySword = this.flag('Only sword', 0);
        this.onlyAxe = this.flag('Only axe', 0);
        this.switchBack = this.flag('Switch back', 1);
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 20.0, 1.0, 1.0);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
    private void reset() {
            // stack=2 locals=1 len=10
        this.previousSlot = 1;
        this.restoreTicks = 0;
        this.restoring = 0;
        return;
    }
    
    private boolean holdingSpear() {
            // stack=2 locals=5 len=26
        o1 = dev/sober/combat/SpearSwapModule.SPEARS;
        i2 = o1.length;
        i3 = 0;
          L9:
        if (i3 >= i2) goto L44;
        o4 = o1[i3];
        if (dev/sober/combat/SpearSwapModule.mc.field_1724.method_6047().method_31574(o4) == 0) goto L38;
        return 1;
          L38:
        i3 += 1;
        goto L9;
          L44:
        return 0;
    }
    
     void attack(Action action) {
            // stack=2 locals=10 len=115
        if (dev/sober/combat/SpearSwapModule.mc.field_1724 == null) goto L16;
        if (this.holdingSpear() == 0) goto L17;
          L16:
        return;
          L17:
        o2 = dev/sober/combat/SpearSwapModule.mc.field_1724.method_6047();
        i3 = o2.method_31573(net/minecraft/class_3489.field_42611);
        i4 = o2.method_31573(net/minecraft/class_3489.field_42612);
        if (((java/lang/Boolean) this.onlySword.get()).booleanValue() == 0) goto L86;
        if (((java/lang/Boolean) this.onlyAxe.get()).booleanValue() == 0) goto L86;
        if (i3 != 0) goto L128;
        if (i4 != 0) goto L128;
        return;
          L86:
        if (((java/lang/Boolean) this.onlySword.get()).booleanValue() == 0) goto L106;
        if (i3 == 0) goto L127;
          L106:
        if (((java/lang/Boolean) this.onlyAxe.get()).booleanValue() == 0) goto L128;
        if (i4 != 0) goto L128;
          L127:
        return;
          L128:
        if (this.previousSlot != 1) goto L152;
        this.previousSlot = dev/sober/combat/SpearSwapModule.mc.field_1724.method_31548().method_67532();
          L152:
        if (((java/lang/Boolean) this.lunge.get()).booleanValue() == 0) goto L182;
        if (this.selectEnchanted(net/minecraft/class_1893.field_63420) == 0) goto L182;
        goto L183;
          L182:
          L183:
        i5 = 0;
        if (i5 != 0) goto L215;
        if (((java/lang/Boolean) this.sharpness.get()).booleanValue() == 0) goto L215;
        i5 = this.selectEnchanted(net/minecraft/class_1893.field_9118);
          L215:
        if (i5 != 0) goto L264;
        o6 = dev/sober/combat/SpearSwapModule.SPEARS;
        i7 = o6.length;
        i8 = 0;
          L233:
        if (i8 >= i7) goto L264;
        o9 = o6[i8];
        if (dev/sober/combat/InventoryUtils.selectHotbarItem(o9) == 0) goto L258;
        goto L264;
          L258:
        i8 += 1;
        goto L233;
          L264:
        this.restoring = 1;
        return;
    }
    
    private boolean selectEnchanted(class_5321 class_5321) {
            // stack=5 locals=2 len=14
        /* new java/lang/Object[] */
        new array[0] = [lambda: test(class_5321)];
        new array[1] = java/lang/Long.valueOf(0L);
        return dev/sober/combat/InventoryUtils.selectStack(new array);
    }
    
     void tick(Action action) {
            // stack=3 locals=2 len=35
        if (dev/sober/combat/SpearSwapModule.mc.field_1755 != null) goto L25;
        if (dev/sober/combat/SpearSwapModule.mc.field_1724 == null) goto L25;
        if (this.restoring != 0) goto L26;
          L25:
        return;
          L26:
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L74;
        if (this.restoreTicks >= this.switchDelay.getIntValue()) goto L67;
        this.restoreTicks = this.restoreTicks + 1;
        return;
          L67:
        dev/sober/combat/InventoryUtils.selectHotbarSlot(this.previousSlot);
          L74:
        this.reset();
        return;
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
    
    private static /*syn*/ boolean lambda$selectEnchanted$0(class_5321 class_5321, class_1799 class_1799) {
            // stack=2 locals=7 len=35
        i2 = 0;
        o3 = dev/sober/combat/SpearSwapModule.SPEARS;
        i4 = o3.length;
        i5 = 0;
          L13:
        if (i5 >= i4) goto L46;
        o6 = o3[i5];
        if (class_1799.method_31574(o6) == 0) goto L40;
        i2 = 1;
        goto L46;
          L40:
        i5 += 1;
        goto L13;
          L46:
        if (i2 == 0) goto L62;
        if (dev/sober/combat/ItemUtils.hasEnchantment(class_1799, class_5321) == 0) goto L62;
        goto L63;
          L62:
          L63:
        return 0;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=32
        /* new net/minecraft/class_1792[] */
        new array[0] = net/minecraft/class_1802.field_63390;
        new array[1] = net/minecraft/class_1802.field_63389;
        new array[2] = net/minecraft/class_1802.field_63387;
        new array[3] = net/minecraft/class_1802.field_63388;
        new array[4] = net/minecraft/class_1802.field_63386;
        new array[5] = net/minecraft/class_1802.field_63385;
        new array[6] = net/minecraft/class_1802.field_63384;
        dev/sober/combat/SpearSwapModule.SPEARS = new array;
        return;
    }
}
