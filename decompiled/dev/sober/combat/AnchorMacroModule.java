// === dev/sober/combat/AnchorMacroModule   (dev/sober/combat/AnchorMacroModule.class)
final class AnchorMacroModule extends dev/sober/combat/SoberModule {
    private final SoberModule$NumberOption switchDelay;
    private final SoberModule$NumberOption chargeDelay;
    private final SoberModule$NumberOption detonateDelay;
    private final SoberModule$NumberOption detonateSlot;
    private int switchTicks;
    private int chargeTicks;
    private int detonateTicks;
    
     void <init>() {
            // stack=11 locals=1 len=47
        super('Anchor Macro', 'Charge and use a targeted anchor while holding use');
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 20.0, 0.0, 1.0);
        this.chargeDelay = this.number('Charge delay', 0.0, 20.0, 0.0, 1.0);
        this.detonateDelay = this.number('Detonate delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.detonateSlot = this.number('Detonate slot', 1.0, 9.0, 1.0, 1.0);
        return;
    }
    
     void onEnable() {
            // stack=5 locals=1 len=10
        0.detonateTicks = 0;
        this.chargeTicks = this;
        this.switchTicks = this;
        return;
    }
    
     void tick(Action action) {
            // stack=2 locals=7 len=86
        if (dev/sober/combat/AnchorMacroModule.mc.field_1724 == null) goto L36;
        if (dev/sober/combat/AnchorMacroModule.mc.field_1687 == null) goto L36;
        if (dev/sober/combat/AnchorMacroModule.mc.field_1761 == null) goto L36;
        if (dev/sober/combat/AnchorMacroModule.mc.field_1755 == null) goto L37;
          L36:
        return;
          L37:
        o2 = dev/sober/combat/AnchorMacroModule.mc.field_1724.method_6047().method_7909();
        o3 = dev/sober/combat/AnchorMacroModule.mc.field_1724.method_6079().method_7909();
        i4 = dev/sober/combat/Combat.pressed(1);
        if (i4 == 0) goto L118;
        if (o2.method_57347().method_57832(net/minecraft/class_9334.field_50075) != 0) goto L118;
        if (o3.method_57347().method_57832(net/minecraft/class_9334.field_50075) != 0) goto L118;
        if ((o2 instanceof net/minecraft/class_1819) != 0) goto L118;
        if ((o3 instanceof net/minecraft/class_1819) == 0) goto L119;
          L118:
        return;
          L119:
        o6 = dev/sober/combat/AnchorMacroModule.mc.field_1765;
        if ((o6 instanceof net/minecraft/class_3965) == 0) goto L145;
        o5 = ((net/minecraft/class_3965) o6);
        goto L146;
          L145:
        return;
          L146:
        o6 = dev/sober/combat/AnchorMacroModule.mc.field_1687.method_8320(o5.method_17777());
        if (o6.method_27852(net/minecraft/class_2246.field_23152) != 0) goto L174;
        return;
          L174:
        dev/sober/combat/AnchorMacroModule.mc.field_1690.field_1904.method_23481(0);
        if (((java/lang/Integer) o6.method_11654(net/minecraft/class_4969.field_23153)).intValue() != 0) goto L213;
        this.charge(o5);
        goto L219;
          L213:
        this.detonate(o5);
          L219:
        return;
    }
    
    private void charge(class_3965 class_3965) {
            // stack=3 locals=2 len=52
        if (dev/sober/combat/AnchorMacroModule.mc.field_1724.method_6047().method_31574(net/minecraft/class_1802.field_8801) != 0) goto L55;
        if (this.switchTicks >= this.switchDelay.getIntValue()) goto L43;
        this.switchTicks = this.switchTicks + 1;
        return;
          L43:
        this.switchTicks = 0;
        dev/sober/combat/InventoryUtils.selectHotbarItem(net/minecraft/class_1802.field_8801);
          L55:
        if (dev/sober/combat/AnchorMacroModule.mc.field_1724.method_6047().method_31574(net/minecraft/class_1802.field_8801) != 0) goto L74;
        return;
          L74:
        if (this.chargeTicks >= this.chargeDelay.getIntValue()) goto L99;
        this.chargeTicks = this.chargeTicks + 1;
        return;
          L99:
        this.chargeTicks = 0;
        this.interact(class_3965);
        return;
    }
    
    private void detonate(class_3965 class_3965) {
            // stack=3 locals=3 len=60
        i2 = this.detonateSlot.getIntValue() - 1;
        if (dev/sober/combat/AnchorMacroModule.mc.field_1724.method_31548().method_67532() == i2) goto L69;
        if (this.switchTicks >= this.switchDelay.getIntValue()) goto L51;
        this.switchTicks = this.switchTicks + 1;
        return;
          L51:
        this.switchTicks = 0;
        dev/sober/combat/AnchorMacroModule.mc.field_1724.method_31548().method_61496(i2);
          L69:
        if (dev/sober/combat/AnchorMacroModule.mc.field_1724.method_31548().method_67532() == i2) goto L86;
        return;
          L86:
        if (this.detonateTicks >= this.detonateDelay.getIntValue()) goto L111;
        this.detonateTicks = this.detonateTicks + 1;
        return;
          L111:
        this.detonateTicks = 0;
        this.interact(class_3965);
        return;
    }
    
    private void interact(class_3965 class_3965) {
            // stack=4 locals=2 len=14
        if (dev/sober/combat/AnchorMacroModule.mc.field_1761.method_2896(dev/sober/combat/AnchorMacroModule.mc.field_1724, net/minecraft/class_1268.field_5808, class_3965).method_23665() == 0) goto L39;
        dev/sober/combat/AnchorMacroModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
          L39:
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
}
