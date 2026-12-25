// === dev/sober/combat/AutoDoubleHandModule   (dev/sober/combat/AutoDoubleHandModule.class)
final class AutoDoubleHandModule extends dev/sober/combat/SoberModule {
    private final BoolSetting skipWhileBlocking;
    private final BoolSetting whenOffhandMissing;
    private final BoolSetting whenLowHealth;
    private final BoolSetting whenAirborne;
    private final SoberModule$NumberOption healthThreshold;
    private boolean healthTriggered;
    private boolean offhandTriggered;
    private boolean airborneTriggered;
    
     void <init>() {
            // stack=11 locals=1 len=41
        super('Auto Double Hand', 'Select a hotbar totem when a chosen condition triggers');
        this.group('Options');
        this.skipWhileBlocking = this.flag('Skip while blocking', 0);
        this.whenOffhandMissing = this.flag('When offhand missing', 0);
        this.whenLowHealth = this.flag('When low health', 0);
        this.whenAirborne = this.flag('When airborne', 0);
        this.healthThreshold = this.number('Health threshold', 1.0, 20.0, 2.0, 1.0);
        return;
    }
    
     void frame(Action action) {
            // stack=4 locals=3 len=97
        if (dev/sober/combat/AutoDoubleHandModule.mc.field_1724 == null) goto L37;
        if (((java/lang/Boolean) this.skipWhileBlocking.get()).booleanValue() == 0) goto L38;
        if (dev/sober/combat/AutoDoubleHandModule.mc.field_1724.method_6039() == 0) goto L38;
          L37:
        return;
          L38:
        i2 = dev/sober/combat/AutoDoubleHandModule.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8288);
        if (i2 != 0) goto L96;
        if (((java/lang/Boolean) this.whenOffhandMissing.get()).booleanValue() == 0) goto L96;
        if (this.offhandTriggered != 0) goto L96;
        this.offhandTriggered = 1;
        dev/sober/combat/Inventory.selectHotbarItem(dev/sober/combat/AutoDoubleHandModule.mc, net/minecraft/class_1802.field_8288);
          L96:
        if (i2 == 0) goto L105;
        this.offhandTriggered = 0;
          L105:
        if (Double.compare((double) dev/sober/combat/AutoDoubleHandModule.mc.field_1724.method_6032(), this.healthThreshold.getDoubleValue()) > 0) goto L167;
        if (((java/lang/Boolean) this.whenLowHealth.get()).booleanValue() == 0) goto L172;
        if (this.healthTriggered != 0) goto L172;
        this.healthTriggered = 1;
        dev/sober/combat/Inventory.selectHotbarItem(dev/sober/combat/AutoDoubleHandModule.mc, net/minecraft/class_1802.field_8288);
        goto L172;
          L167:
        this.healthTriggered = 0;
          L172:
        if (dev/sober/combat/AutoDoubleHandModule.mc.field_1724.method_24828() != 0) goto L225;
        if (((java/lang/Boolean) this.whenAirborne.get()).booleanValue() == 0) goto L230;
        if (this.airborneTriggered != 0) goto L230;
        this.airborneTriggered = 1;
        dev/sober/combat/Inventory.selectHotbarItem(dev/sober/combat/AutoDoubleHandModule.mc, net/minecraft/class_1802.field_8288);
        goto L230;
          L225:
        this.airborneTriggered = 0;
          L230:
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
    
    /*syn*/ /*bridge*/ void tick(Action action) {
            // stack=2 locals=2 len=4
        this.tick(action);
        return;
    }
}
