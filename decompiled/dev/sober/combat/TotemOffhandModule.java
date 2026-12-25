// === dev/sober/combat/TotemOffhandModule   (dev/sober/combat/TotemOffhandModule.class)
final class TotemOffhandModule extends dev/sober/combat/SoberModule {
    private final SoberModule$NumberOption switchDelay;
    private final SoberModule$NumberOption equipDelay;
    private final SoberModule$NumberOption healthThreshold;
    private final BoolSetting switchBack;
    private final BoolSetting healthCheck;
    private int remainingTicks;
    private int previousSlot;
    private boolean active;
    private boolean equipWaiting;
    private boolean swapped;
    
     void <init>() {
            // stack=11 locals=1 len=53
        super('Totem Offhand', 'Switch to a hotbar totem and equip it offhand');
        this.previousSlot = 1;
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 5.0, 0.0, 1.0);
        this.equipDelay = this.number('Equip delay', 1.0, 5.0, 1.0, 1.0);
        this.group('Options');
        this.switchBack = this.flag('Switch back', 0);
        this.healthCheck = this.flag('Health check', 0);
        this.healthThreshold = this.number('Health threshold', 2.0, 20.0, 1.0, 0.5);
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
    private void reset() {
            // stack=5 locals=1 len=16
        this.remainingTicks = 0;
        this.previousSlot = 1;
        0.swapped = 0;
        this.equipWaiting = this;
        this.active = this;
        return;
    }
    
     void tick(Action action) {
            // stack=6 locals=2 len=126
        if (dev/sober/combat/TotemOffhandModule.mc.field_1755 != null) goto L27;
        if (dev/sober/combat/TotemOffhandModule.mc.field_1724 == null) goto L27;
        if (dev/sober/combat/TotemOffhandModule.mc.method_1562() != null) goto L28;
          L27:
        return;
          L28:
        if (this.remainingTicks <= 0) goto L46;
        this.remainingTicks = this.remainingTicks - 1;
        return;
          L46:
        if (this.active != 0) goto L131;
        if (dev/sober/combat/TotemOffhandModule.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8288) == 0) goto L72;
        return;
          L72:
        if (((java/lang/Boolean) this.healthCheck.get()).booleanValue() == 0) goto L110;
        if (Double.compare((double) dev/sober/combat/TotemOffhandModule.mc.field_1724.method_6032(), this.healthThreshold.getDoubleValue()) <= 0) goto L110;
        return;
          L110:
        this.reset();
        this.active = 1;
        this.remainingTicks = this.switchDelay.getIntValue();
        return;
          L131:
        if (this.previousSlot != 1) goto L155;
        this.previousSlot = dev/sober/combat/TotemOffhandModule.mc.field_1724.method_31548().method_67532();
          L155:
        if (dev/sober/combat/InventoryUtils.selectHotbarItem(net/minecraft/class_1802.field_8288) != 0) goto L169;
        this.reset();
        return;
          L169:
        if (this.equipWaiting != 0) goto L193;
        this.remainingTicks = this.equipDelay.getIntValue();
        this.equipWaiting = 1;
        return;
          L193:
        if (this.swapped != 0) goto L266;
        new net/minecraft/class_2846(net/minecraft/class_2846$class_2847.field_12969, net/minecraft/class_2338.field_10980, net/minecraft/class_2350.field_11033);
        dev/sober/combat/TotemOffhandModule.mc.method_1562().method_48296().method_10743(new net/minecraft/class_2846(net/minecraft/class_2846$class_2847.field_12969, net/minecraft/class_2338.field_10980, net/minecraft/class_2350.field_11033));
        this.swapped = 1;
        if (((java/lang/Boolean) this.switchBack.get()).booleanValue() == 0) goto L261;
        this.remainingTicks = this.switchDelay.getIntValue();
        return;
          L261:
        this.reset();
        return;
          L266:
        if (this.previousSlot == 1) goto L281;
        dev/sober/combat/InventoryUtils.selectHotbarSlot(this.previousSlot);
          L281:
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
