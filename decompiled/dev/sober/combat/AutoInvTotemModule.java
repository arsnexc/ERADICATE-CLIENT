// === dev/sober/combat/AutoInvTotemModule   (dev/sober/combat/AutoInvTotemModule.class)
final class AutoInvTotemModule extends dev/sober/combat/SoberModule {
    private final EnumSetting mode;
    private final SoberModule$NumberOption delay;
    private final SoberModule$NumberOption totemSlot;
    private final SoberModule$NumberOption stayOpenFor;
    private final BoolSetting hotbar;
    private final BoolSetting autoSwitch;
    private final BoolSetting forceTotem;
    private final BoolSetting autoOpen;
    private int delayTicks;
    private int closeTicks;
    private boolean popPending;
    
     void <init>() {
            // stack=11 locals=1 len=77
        super('Auto Inventory Totem', 'Refill offhand and hotbar from the inventory screen');
        this.delayTicks = 1;
        this.closeTicks = 1;
        this.group('Options');
        this.mode = this.choice('Mode', dev/sober/combat/AutoInvTotemModule$Mode.ALWAYS);
        this.group('Timing');
        this.delay = this.number('Delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.hotbar = this.flag('Hotbar', 1);
        this.totemSlot = this.number('Totem slot', 1.0, 9.0, 1.0, 1.0);
        this.autoSwitch = this.flag('Auto switch', 0);
        this.forceTotem = this.flag('Force totem', 0);
        this.autoOpen = this.flag('Auto open', 0);
        this.stayOpenFor = this.number('Stay open for', 0.0, 20.0, 0.0, 1.0);
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=10
        1.closeTicks = 1;
        this.delayTicks = this;
        this.popPending = 0;
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=4
        this.popPending = 0;
        return;
    }
    
     void pop(Action action) {
            // stack=2 locals=2 len=18
        if (this.mode.get() != dev/sober/combat/AutoInvTotemModule$Mode.ON_POP) goto L22;
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724 != null) goto L23;
          L22:
        return;
          L23:
        this.popPending = 1;
        this.delayTicks = this.delay.getIntValue();
        return;
    }
    
     boolean needsInventory() {
            // stack=3 locals=4 len=58
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724 == null) goto L21;
        if ((dev/sober/combat/AutoInvTotemModule.mc.field_1755 instanceof dev/sober/combat/AutomatedInventoryScreen) == 0) goto L23;
          L21:
        return 0;
          L23:
        i1 = dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8288);
        i2 = dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_31548().method_5438(this.totemSlot.getIntValue() - 1).method_31574(net/minecraft/class_1802.field_8288);
        if (i1 == 0) goto L93;
        if (((java/lang/Boolean) this.hotbar.get()).booleanValue() == 0) goto L91;
        if (i2 == 0) goto L93;
          L91:
        return 0;
          L93:
        i3 = 9;
          L96:
        if (i3 >= 36) goto L132;
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_31548().method_5438(i3).method_31574(net/minecraft/class_1802.field_8288) == 0) goto L126;
        return 1;
          L126:
        i3 += 1;
        goto L96;
          L132:
        return 0;
    }
    
     boolean isComplete() {
            // stack=3 locals=1 len=35
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724 == null) goto L89;
        if ((dev/sober/combat/AutoInvTotemModule.mc.field_1755 instanceof dev/sober/combat/AutomatedInventoryScreen) == 0) goto L89;
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8288) == 0) goto L89;
        if (((java/lang/Boolean) this.hotbar.get()).booleanValue() == 0) goto L85;
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_31548().method_5438(this.totemSlot.getIntValue() - 1).method_31574(net/minecraft/class_1802.field_8288) == 0) goto L89;
          L85:
        goto L90;
          L89:
          L90:
        return 0;
    }
    
     void tick(Action action) {
            // stack=6 locals=5 len=197
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724 == null) goto L18;
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1761 != null) goto L19;
          L18:
        return;
          L19:
        if (this.mode.get() != dev/sober/combat/AutoInvTotemModule$Mode.ON_POP) goto L40;
        if (this.popPending != 0) goto L40;
        return;
          L40:
        if (this.needsInventory() == 0) goto L82;
        if (((java/lang/Boolean) this.autoOpen.get()).booleanValue() == 0) goto L82;
        new dev/sober/combat/AutomatedInventoryScreen(dev/sober/combat/AutoInvTotemModule.mc.field_1724);
        dev/sober/combat/AutoInvTotemModule.mc.method_1507(new dev/sober/combat/AutomatedInventoryScreen(dev/sober/combat/AutoInvTotemModule.mc.field_1724));
          L82:
        o3 = dev/sober/combat/AutoInvTotemModule.mc.field_1755;
        if ((o3 instanceof net/minecraft/class_490) == 0) goto L104;
        o2 = ((net/minecraft/class_490) o3);
        goto L115;
          L104:
        1.closeTicks = 1;
        this.delayTicks = this;
        return;
          L115:
        if (this.delayTicks != 1) goto L134;
        this.delayTicks = this.delay.getIntValue();
          L134:
        if (this.closeTicks != 1) goto L153;
        this.closeTicks = this.stayOpenFor.getIntValue();
          L153:
        if (this.delayTicks <= 0) goto L170;
        this.delayTicks = this.delayTicks - 1;
          L170:
        if (((java/lang/Boolean) this.autoSwitch.get()).booleanValue() == 0) goto L207;
        dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_31548().method_61496(this.totemSlot.getIntValue() - 1);
          L207:
        if (this.delayTicks <= 0) goto L215;
        return;
          L215:
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_6079().method_31574(net/minecraft/class_1802.field_8288) != 0) goto L280;
        o3 = this.randomTotemSlot();
        if (o3 == 1) goto L280;
        dev/sober/combat/AutoInvTotemModule.mc.field_1761.method_2906(((net/minecraft/class_1723) o2.method_17577()).field_7763, o3, 40, net/minecraft/class_1713.field_7791, dev/sober/combat/AutoInvTotemModule.mc.field_1724);
        this.popPending = 0;
        return;
          L280:
        o3 = dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_6047();
        if (((java/lang/Boolean) this.hotbar.get()).booleanValue() == 0) goto L394;
        if (o3.method_7960() != 0) goto L339;
        if (((java/lang/Boolean) this.forceTotem.get()).booleanValue() == 0) goto L394;
        if (o3.method_31574(net/minecraft/class_1802.field_8288) != 0) goto L394;
          L339:
        i4 = this.randomTotemSlot();
        if (i4 == 1) goto L394;
        dev/sober/combat/AutoInvTotemModule.mc.field_1761.method_2906(((net/minecraft/class_1723) o2.method_17577()).field_7763, i4, dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_31548().method_67532(), net/minecraft/class_1713.field_7791, dev/sober/combat/AutoInvTotemModule.mc.field_1724);
        return;
          L394:
        if (this.isComplete() == 0) goto L417;
        if (((java/lang/Boolean) this.autoOpen.get()).booleanValue() != 0) goto L418;
          L417:
        return;
          L418:
        if (this.closeTicks == 0) goto L436;
        this.closeTicks = this.closeTicks - 1;
        return;
          L436:
        dev/sober/combat/AutoInvTotemModule.mc.field_1755.method_25419();
        this.closeTicks = this.stayOpenFor.getIntValue();
        return;
    }
    
    private int randomTotemSlot() {
            // stack=3 locals=3 len=40
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        i2 = 9;
          L11:
        if (i2 >= 36) goto L54;
        if (dev/sober/combat/AutoInvTotemModule.mc.field_1724.method_31548().method_5438(i2).method_31574(net/minecraft/class_1802.field_8288) == 0) goto L48;
        o1.add(java/lang/Integer.valueOf(i2));
          L48:
        i2 += 1;
        goto L11;
          L54:
        if (o1.isEmpty() == 0) goto L65;
        goto L89;
          L65:
        new java/util/Random();
          L89:
        return ((java/lang/Integer) o1.get(new java/util/Random().nextInt(o1.size()))).intValue();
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
