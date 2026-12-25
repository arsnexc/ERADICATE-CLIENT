// === dev/sober/combat/DoubleAnchorModule   (dev/sober/combat/DoubleAnchorModule.class)
final class DoubleAnchorModule extends dev/sober/combat/SoberModule {
    private final KeySetting activateKey;
    private final SoberModule$NumberOption switchDelay;
    private final SoberModule$NumberOption totemSlot;
    private int delayTicks;
    private int stage;
    private boolean active;
    
     void <init>() {
            // stack=11 locals=1 len=38
        super('Double Anchor', 'Run a two-anchor placement sequence');
        this.group('Controls');
        this.activateKey = this.key('Action key', 71);
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.totemSlot = this.number('Totem slot', 1.0, 9.0, 1.0, 1.0);
        return;
    }
    
     void tick(Action action) {
            // stack=3 locals=4 len=123
        if (dev/sober/combat/DoubleAnchorModule.mc.field_1755 != null) goto L43;
        if (dev/sober/combat/DoubleAnchorModule.mc.field_1724 == null) goto L43;
        if (dev/sober/combat/DoubleAnchorModule.mc.field_1687 == null) goto L43;
        if (dev/sober/combat/DoubleAnchorModule.mc.field_1761 == null) goto L43;
        if (this.hasMaterials() != 0) goto L44;
          L43:
        return;
          L44:
        if (this.active != 0) goto L98;
        if (((java/lang/Integer) this.activateKey.get()).intValue() == 1) goto L87;
        if (dev/sober/combat/Combat.pressed(((java/lang/Integer) this.activateKey.get()).intValue()) != 0) goto L93;
          L87:
        this.delayTicks = 0;
        return;
          L93:
        this.active = 1;
          L98:
        o3 = dev/sober/combat/DoubleAnchorModule.mc.field_1765;
        if ((o3 instanceof net/minecraft/class_3965) == 0) goto L139;
        o2 = ((net/minecraft/class_3965) o3);
        if (dev/sober/combat/DoubleAnchorModule.mc.field_1687.method_8320(o2.method_17777()).method_27852(net/minecraft/class_2246.field_10124) == 0) goto L150;
          L139:
        this.active = 0;
        this.delayTicks = 0;
        return;
          L150:
        if (this.delayTicks >= this.switchDelay.getIntValue()) goto L175;
        this.delayTicks = this.delayTicks + 1;
        return;
          L175:
        switch (this.stage) {
          // (switch bodies unparsed)
        }
          L236:
        dev/sober/combat/InventoryUtils.selectHotbarItem(net/minecraft/class_1802.field_23141);
        goto L308;
          L246:
        dev/sober/combat/InventoryUtils.selectHotbarItem(net/minecraft/class_1802.field_8801);
        goto L308;
          L256:
        this.interact(o2);
        goto L308;
          L264:
        this.interact(o2);
        this.interact(o2);
        goto L308;
          L277:
        dev/sober/combat/InventoryUtils.selectHotbarSlot(this.totemSlot.getIntValue() - 1);
        goto L308;
          L292:
        this.active = 0;
        this.stage = 0;
        this.delayTicks = 0;
        return;
          L308:
        this.stage = this.stage + 1;
        return;
    }
    
    private boolean hasMaterials() {
            // stack=3 locals=5 len=37
        i1 = 0;
        i2 = 0;
        i3 = 0;
          L6:
        if (i3 >= 9) goto L55;
        o4 = dev/sober/combat/DoubleAnchorModule.mc.field_1724.method_31548().method_5438(i3);
        i1 = i1 | o4.method_31574(net/minecraft/class_1802.field_23141);
        i2 = i2 | o4.method_31574(net/minecraft/class_1802.field_8801);
        i3 += 1;
        goto L6;
          L55:
        if (i1 == 0) goto L67;
        if (i2 == 0) goto L67;
        goto L68;
          L67:
          L68:
        return 0;
    }
    
    private void interact(class_3965 class_3965) {
            // stack=4 locals=3 len=16
        o2 = dev/sober/combat/DoubleAnchorModule.mc.field_1761.method_2896(dev/sober/combat/DoubleAnchorModule.mc.field_1724, net/minecraft/class_1268.field_5808, class_3965);
        if (o2.method_23665() == 0) goto L41;
        dev/sober/combat/DoubleAnchorModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
          L41:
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
