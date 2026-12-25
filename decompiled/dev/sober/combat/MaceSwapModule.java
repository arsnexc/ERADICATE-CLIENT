// === dev/sober/combat/MaceSwapModule   (dev/sober/combat/MaceSwapModule.class)
final class MaceSwapModule extends dev/sober/combat/SoberModule {
    private final BoolSetting windBurst;
    private final BoolSetting breach;
    private final BoolSetting onlySword;
    private final BoolSetting onlyAxe;
    private final BoolSetting switchBack;
    private final SoberModule$NumberOption switchDelay;
    private boolean restoring;
    private int previousSlot;
    private int restoreTicks;
    
     void <init>() {
            // stack=11 locals=1 len=53
        super('Mace Swap', 'Equip a mace during a falling attack');
        this.previousSlot = 1;
        this.group('Options');
        this.windBurst = this.flag('Wind burst', 1);
        this.breach = this.flag('Breach', 1);
        this.onlySword = this.flag('Only sword', 0);
        this.onlyAxe = this.flag('Only axe', 0);
        this.switchBack = this.flag('Switch back', 1);
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 20.0, 0.0, 1.0);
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
    
     void attack(Action action) {
            // stack=5 locals=5 len=108
        if (dev/sober/combat/MaceSwapModule.mc.field_1724 != null) goto L10;
        return;
          L10:
        o2 = dev/sober/combat/MaceSwapModule.mc.field_1724.method_6047();
        i3 = o2.method_31573(net/minecraft/class_3489.field_42611);
        i4 = o2.method_31573(net/minecraft/class_3489.field_42612);
        if (((java/lang/Boolean) this.onlySword.get()).booleanValue() == 0) goto L79;
        if (((java/lang/Boolean) this.onlyAxe.get()).booleanValue() == 0) goto L79;
        if (i3 != 0) goto L121;
        if (i4 != 0) goto L121;
        return;
          L79:
        if (((java/lang/Boolean) this.onlySword.get()).booleanValue() == 0) goto L99;
        if (i3 == 0) goto L120;
          L99:
        if (((java/lang/Boolean) this.onlyAxe.get()).booleanValue() == 0) goto L121;
        if (i4 != 0) goto L121;
          L120:
        return;
          L121:
        if (this.previousSlot != 1) goto L145;
        this.previousSlot = dev/sober/combat/MaceSwapModule.mc.field_1724.method_31548().method_67532();
          L145:
        if (this.windBurst.get() != this.breach.get()) goto L172;
        dev/sober/combat/InventoryUtils.selectHotbarItem(net/minecraft/class_1802.field_49814);
        goto L237;
          L172:
        if (((java/lang/Boolean) this.windBurst.get()).booleanValue() == 0) goto L214;
        /* new java/lang/Object[] */
        new array[0] = [lambda: test()];
        new array[1] = java/lang/Long.valueOf(0L);
        dev/sober/combat/InventoryUtils.selectStack(new array);
        goto L237;
          L214:
        /* new java/lang/Object[] */
        new array[0] = [lambda: test()];
        new array[1] = java/lang/Long.valueOf(0L);
        dev/sober/combat/InventoryUtils.selectStack(new array);
          L237:
        this.restoring = 1;
        return;
    }
    
     void tick(Action action) {
            // stack=3 locals=2 len=35
        if (dev/sober/combat/MaceSwapModule.mc.field_1755 != null) goto L25;
        if (dev/sober/combat/MaceSwapModule.mc.field_1724 == null) goto L25;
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
    
    private static /*syn*/ boolean lambda$attack$1(class_1799 class_1799) {
            // stack=2 locals=1 len=4
        return dev/sober/combat/ItemUtils.hasEnchantment(class_1799, net/minecraft/class_1893.field_50158);
    }
    
    private static /*syn*/ boolean lambda$attack$0(class_1799 class_1799) {
            // stack=2 locals=1 len=4
        return dev/sober/combat/ItemUtils.hasEnchantment(class_1799, net/minecraft/class_1893.field_50159);
    }
}
