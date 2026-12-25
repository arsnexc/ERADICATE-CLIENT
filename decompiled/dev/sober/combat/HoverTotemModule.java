// === dev/sober/combat/HoverTotemModule   (dev/sober/combat/HoverTotemModule.class)
final class HoverTotemModule extends dev/sober/combat/SoberModule {
    private final SoberModule$NumberOption tickDelay;
    private final BoolSetting hotbarTotem;
    private final SoberModule$NumberOption hotbarSlot;
    private final BoolSetting autoSwitch;
    private int remainingTicks;
    
     void <init>() {
            // stack=11 locals=1 len=41
        super('Hover Totem', 'Equip a hovered inventory totem');
        this.group('Timing');
        this.tickDelay = this.number('Tick delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.hotbarTotem = this.flag('Hotbar totem', 1);
        this.hotbarSlot = this.number('Hotbar slot', 1.0, 9.0, 1.0, 1.0);
        this.autoSwitch = this.flag('Auto switch', 0);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.resetDelay();
        return;
    }
    
    private void resetDelay() {
            // stack=2 locals=1 len=6
        this.remainingTicks = this.tickDelay.getIntValue();
        return;
    }
    
     void tick(Action action) {
            // stack=6 locals=6 len=105
        if (dev/sober/combat/HoverTotemModule.mc.field_1724 == null) goto L18;
        if (dev/sober/combat/HoverTotemModule.mc.field_1761 != null) goto L19;
          L18:
        return;
          L19:
        o3 = dev/sober/combat/HoverTotemModule.mc.field_1755;
        if ((o3 instanceof net/minecraft/class_490) == 0) goto L41;
        o2 = ((net/minecraft/class_490) o3);
        goto L46;
          L41:
        this.resetDelay();
        return;
          L46:
        o3 = dev/sober/combat/Inventory.focusedSlot(o2);
        if (o3 == null) goto L64;
        if (o3.method_34266() <= 35) goto L65;
          L64:
        return;
          L65:
        i4 = this.hotbarSlot.getIntValue() - 1;
        if (((java/lang/Boolean) this.autoSwitch.get()).booleanValue() == 0) goto L106;
        dev/sober/combat/HoverTotemModule.mc.field_1724.method_31548().method_61496(i4);
          L106:
        if (o3.method_7677().method_31574(net/minecraft/class_1802.field_8288) != 0) goto L120;
        return;
          L120:
        if (this.remainingTicks <= 0) goto L138;
        this.remainingTicks = this.remainingTicks - 1;
        return;
          L138:
        if (dev/sober/combat/HoverTotemModule.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8288) != 0) goto L163;
        i5 = 40;
        goto L207;
          L163:
        if (((java/lang/Boolean) this.hotbarTotem.get()).booleanValue() == 0) goto L202;
        if (dev/sober/combat/HoverTotemModule.mc.field_1724.method_31548().method_5438(i4).method_31574(net/minecraft/class_1802.field_8288) == 0) goto L203;
          L202:
        return;
          L203:
        i5 = i4;
          L207:
        dev/sober/combat/HoverTotemModule.mc.field_1761.method_2906(((net/minecraft/class_1723) o2.method_17577()).field_7763, o3.method_34266(), i5, net/minecraft/class_1713.field_7791, dev/sober/combat/HoverTotemModule.mc.field_1724);
        this.resetDelay();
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
