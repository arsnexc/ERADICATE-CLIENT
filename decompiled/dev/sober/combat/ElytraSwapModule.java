// === dev/sober/combat/ElytraSwapModule   (dev/sober/combat/ElytraSwapModule.class)
final class ElytraSwapModule extends dev/sober/combat/SoberModule {
    private final KeySetting activateKey;
    private final SoberModule$NumberOption delay;
    private final SoberModule$NumberOption switchDelay;
    private final SoberModule$NumberOption elytraSlot;
    private final BoolSetting switchBack;
    private final BoolSetting moveToSlot;
    private boolean active;
    private boolean used;
    private boolean selected;
    private int ticks;
    private int restoreTicks;
    private int activationCooldown;
    private int previousSlot;
    
     void <init>() {
            // stack=11 locals=1 len=68
        super('Elytra Swap (Combat)', 'Switch between wings and chest armor');
        this.previousSlot = 1;
        this.group('Controls');
        this.activateKey = this.key('Action key', 71);
        this.group('Timing');
        this.delay = this.number('Delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.switchBack = this.flag('Switch back', 1);
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.moveToSlot = this.flag('Move to slot', 1);
        this.elytraSlot = this.number('Elytra slot', 1.0, 9.0, 9.0, 1.0);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
    private void reset() {
            // stack=5 locals=1 len=19
        this.previousSlot = 1;
        0.ticks = 0;
        this.restoreTicks = this;
        0.selected = 0;
        this.used = this;
        this.active = this;
        return;
    }
    
     void tick(Action action) {
            // stack=6 locals=5 len=188
        if (dev/sober/combat/ElytraSwapModule.mc.field_1755 != null) goto L27;
        if (dev/sober/combat/ElytraSwapModule.mc.field_1724 == null) goto L27;
        if (dev/sober/combat/ElytraSwapModule.mc.field_1761 != null) goto L28;
          L27:
        return;
          L28:
        if (this.activationCooldown <= 0) goto L48;
        this.activationCooldown = this.activationCooldown - 1;
        goto L77;
          L48:
        if (dev/sober/combat/Combat.pressed(((java/lang/Integer) this.activateKey.get()).intValue()) == 0) goto L77;
        this.active = 1;
        this.activationCooldown = 4;
          L77:
        if (this.active != 0) goto L85;
        return;
          L85:
        if (this.previousSlot != 1) goto L109;
        this.previousSlot = dev/sober/combat/ElytraSwapModule.mc.field_1724.method_31548().method_67532();
          L109:
        if (this.ticks >= this.delay.getIntValue()) goto L134;
        this.ticks = this.ticks + 1;
        return;
          L134:
        if (dev/sober/combat/ElytraSwapModule.mc.field_1724.method_6118(net/minecraft/class_1304.field_6174).method_31574(net/minecraft/class_1802.field_8833) == 0) goto L163;
        goto L168;
          L163:
          L168:
        o2 = [lambda: test()];
        if (this.selected != 0) goto L330;
        /* new java/lang/Object[] */
        new array[0] = o2;
        new array[1] = java/lang/Long.valueOf(0L);
        if (dev/sober/combat/InventoryUtils.selectItem(new array) != 0) goto L325;
        if (((java/lang/Boolean) this.moveToSlot.get()).booleanValue() != 0) goto L218;
        this.reset();
        return;
          L218:
        i3 = 1;
        i4 = 9;
          L224:
        if (i4 >= 35) goto L269;
        if (o2.test(dev/sober/combat/ElytraSwapModule.mc.field_1724.method_31548().method_5438(i4).method_7909()) == 0) goto L263;
        i3 = i4;
        goto L269;
          L263:
        i4 += 1;
        goto L224;
          L269:
        if (i3 != 1) goto L279;
        this.reset();
        return;
          L279:
        dev/sober/combat/ElytraSwapModule.mc.field_1761.method_2906(dev/sober/combat/ElytraSwapModule.mc.field_1724.field_7512.field_7763, i3, this.elytraSlot.getIntValue() - 1, net/minecraft/class_1713.field_7791, dev/sober/combat/ElytraSwapModule.mc.field_1724);
        this.ticks = 0;
        return;
          L325:
        this.selected = 1;
          L330:
        if (this.used != 0) goto L373;
        dev/sober/combat/ElytraSwapModule.mc.field_1761.method_2919(dev/sober/combat/ElytraSwapModule.mc.field_1724, net/minecraft/class_1268.field_5808);
        dev/sober/combat/ElytraSwapModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
        this.used = 1;
          L373:
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L421;
        if (this.restoreTicks >= this.switchDelay.getIntValue()) goto L414;
        this.restoreTicks = this.restoreTicks + 1;
        return;
          L414:
        dev/sober/combat/InventoryUtils.selectHotbarSlot(this.previousSlot);
          L421:
        this.reset();
        return;
    }
    
    private static boolean chestArmor(class_1792 class_1792) {
            // stack=1 locals=1 len=3
        return dev/sober/combat/ItemUtils.isChestArmor(class_1792);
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
            // stack=2 locals=1 len=7
        if (class_1792 != net/minecraft/class_1802.field_8833) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
}
