// === dev/sober/combat/NoHitDelayModule   (dev/sober/combat/NoHitDelayModule.class)
final class NoHitDelayModule extends dev/sober/combat/SoberModule {
    private final BoolSetting onlyItem;
    private final ItemSetting item;
    private final BoolSetting air;
    private final BoolSetting blocks;
    private final BlockListSetting whitelist;
    
     void <init>() {
            // stack=4 locals=1 len=37
        super('No Hit Delay', 'Filter missed attacks and block swings');
        this.group('Options');
        this.onlyItem = this.flag('Only item', 1);
        this.item = this.item('Item', net/minecraft/class_1802.field_8162);
        this.air = this.flag('Air', 1);
        this.blocks = this.flag('Blocks', 0);
        this.whitelist = this.blocks('Allowed blocks');
        return;
    }
    
    private boolean matchesItem() {
            // stack=2 locals=1 len=21
        if (dev/sober/combat/NoHitDelayModule.mc.field_1724 == null) goto L51;
        if (((java/lang/Boolean) this.onlyItem.get()).booleanValue() == 0) goto L47;
        if (dev/sober/combat/NoHitDelayModule.mc.field_1724.method_6047().method_7909() != this.item.get()) goto L51;
          L47:
        goto L52;
          L51:
          L52:
        return 0;
    }
    
    private boolean cancelBlockAction() {
            // stack=3 locals=3 len=46
        if (((java/lang/Boolean) this.blocks.get()).booleanValue() != 0) goto L18;
        return 0;
          L18:
        if (((java/util/Set) this.whitelist.get()).isEmpty() == 0) goto L38;
        return 1;
          L38:
        if (dev/sober/combat/NoHitDelayModule.mc.field_1687 == null) goto L106;
        o2 = dev/sober/combat/NoHitDelayModule.mc.field_1765;
        if ((o2 instanceof net/minecraft/class_3965) == 0) goto L106;
        o1 = ((net/minecraft/class_3965) o2);
        if (((java/util/Set) this.whitelist.get()).contains(dev/sober/combat/NoHitDelayModule.mc.field_1687.method_8320(o1.method_17777()).method_26204()) != 0) goto L104;
        goto L105;
          L104:
          L105:
        return 0;
          L106:
        return 1;
    }
    
     void attack(Action action) {
            // stack=2 locals=2 len=30
        if (this.matchesItem() == 0) goto L16;
        if (dev/sober/combat/NoHitDelayModule.mc.field_1765 != null) goto L17;
          L16:
        return;
          L17:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (((java/lang/Boolean) this.air.get()).booleanValue() == 0) goto L97;
        action.cancel();
        goto L97;
        if (this.cancelBlockAction() == 0) goto L97;
        action.cancel();
        goto L97;
          L97:
        return;
    }
    
     void mine(Action action) {
            // stack=2 locals=2 len=17
        if (this.matchesItem() == 0) goto L42;
        if (dev/sober/combat/NoHitDelayModule.mc.field_1765 == null) goto L42;
        if (dev/sober/combat/NoHitDelayModule.mc.field_1765.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L42;
        if (this.cancelBlockAction() == 0) goto L42;
        action.cancel();
          L42:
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
    
    /*syn*/ /*bridge*/ void tick(Action action) {
            // stack=2 locals=2 len=4
        this.tick(action);
        return;
    }
}
