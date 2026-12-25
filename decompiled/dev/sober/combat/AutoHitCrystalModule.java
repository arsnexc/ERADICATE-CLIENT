// === dev/sober/combat/AutoHitCrystalModule   (dev/sober/combat/AutoHitCrystalModule.class)
final class AutoHitCrystalModule extends dev/sober/combat/SoberModule {
    private final KeySetting activateKey;
    private final BoolSetting checkPlace;
    private final BoolSetting workWithTotem;
    private final BoolSetting workWithCrystal;
    private final BoolSetting swordSwap;
    private final SoberModule$NumberOption switchDelay;
    private final SoberModule$NumberOption placeDelay;
    private int placeCooldown;
    private int switchCooldown;
    private boolean active;
    private boolean baseReady;
    private boolean selectedCrystal;
    
     void <init>() {
            // stack=11 locals=1 len=65
        super('Auto Hit Crystal', 'Switch from a weapon to obsidian and crystals');
        this.group('Controls');
        this.activateKey = this.key('Action key', 1);
        this.group('Options');
        this.checkPlace = this.flag('Check place', 0);
        this.group('Timing');
        this.switchDelay = this.number('Switch delay', 0.0, 20.0, 0.0, 1.0);
        this.placeDelay = this.number('Place delay', 0.0, 20.0, 0.0, 1.0);
        this.group('Options');
        this.workWithTotem = this.flag('Work with totem', 0);
        this.workWithCrystal = this.flag('Work with crystal', 0);
        this.swordSwap = this.flag('Sword swap', 1);
        return;
    }
    
    private boolean clearAbove(class_2338 class_2338) {
            // stack=16 locals=4 len=49
        o2 = class_2338.method_10084();
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1687.method_22347(o2) != 0) goto L20;
        return 0;
          L20:
        new net/minecraft/class_238((double) o2.method_10263(), (double) o2.method_10264(), (double) o2.method_10260(), (double) o2.method_10263() + 1, (double) o2.method_10264() + 1, (double) o2.method_10260() + 1);
        o3 = dev/sober/combat/AutoHitCrystalModule.mc.field_1687.method_8335(null, new net/minecraft/class_238((double) o2.method_10263(), (double) o2.method_10264(), (double) o2.method_10260(), (double) o2.method_10263() + 1, (double) o2.method_10264() + 1, (double) o2.method_10260() + 1));
        o3.removeIf([lambda: test()]);
        return o3.isEmpty();
    }
    
    private void reset() {
            // stack=2 locals=1 len=20
        this.placeCooldown = this.placeDelay.getIntValue();
        this.switchCooldown = this.switchDelay.getIntValue();
        this.active = 0;
        this.baseReady = 0;
        this.selectedCrystal = 0;
        return;
    }
    
     void tick(Action action) {
            // stack=4 locals=5 len=275
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1755 != null) goto L36;
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724 == null) goto L36;
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1687 == null) goto L36;
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1761 != null) goto L37;
          L36:
        return;
          L37:
        if (dev/sober/combat/Combat.pressed(((java/lang/Integer) this.activateKey.get()).intValue()) != 0) goto L61;
        this.reset();
        return;
          L61:
        o3 = dev/sober/combat/AutoHitCrystalModule.mc.field_1765;
        if ((o3 instanceof net/minecraft/class_3965) == 0) goto L125;
        o2 = ((net/minecraft/class_3965) o3);
        if (o2.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L125;
        if (this.active != 0) goto L125;
        if (this.clearAbove(o2.method_17777()) != 0) goto L125;
        if (((java/lang/Boolean) this.checkPlace.get()).booleanValue() == 0) goto L125;
        return;
          L125:
        o2 = dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_6047();
        if (o2.method_31573(net/minecraft/class_3489.field_42611) != 0) goto L205;
        if (((java/lang/Boolean) this.workWithTotem.get()).booleanValue() == 0) goto L171;
        if (o2.method_31574(net/minecraft/class_1802.field_8288) != 0) goto L205;
          L171:
        if (((java/lang/Boolean) this.workWithCrystal.get()).booleanValue() == 0) goto L197;
        if (o2.method_31574(net/minecraft/class_1802.field_8301) != 0) goto L205;
          L197:
        if (this.active != 0) goto L205;
        return;
          L205:
        o4 = dev/sober/combat/AutoHitCrystalModule.mc.field_1765;
        if ((o4 instanceof net/minecraft/class_3965) == 0) goto L303;
        o3 = ((net/minecraft/class_3965) o4);
        if (this.active != 0) goto L303;
        if (((java/lang/Boolean) this.swordSwap.get()).booleanValue() == 0) goto L303;
        if (o3.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L303;
        o4 = dev/sober/combat/AutoHitCrystalModule.mc.field_1687.method_8320(o3.method_17777()).method_26204();
        if (o4 == net/minecraft/class_2246.field_10540) goto L295;
        if (o4 != net/minecraft/class_2246.field_9987) goto L299;
          L295:
        goto L300;
          L299:
          L300:
        1.baseReady = 0;
          L303:
        this.active = 1;
        if (this.baseReady != 0) goto L539;
        o4 = dev/sober/combat/AutoHitCrystalModule.mc.field_1765;
        if ((o4 instanceof net/minecraft/class_3965) == 0) goto L539;
        o3 = ((net/minecraft/class_3965) o4);
        if (o3.method_17783() != net/minecraft/class_239$class_240.field_1333) goto L348;
        return;
          L348:
        o4 = dev/sober/combat/AutoHitCrystalModule.mc.field_1687.method_8320(o3.method_17777());
        if (o4.method_26204() != net/minecraft/class_2246.field_10540) goto L382;
        this.baseReady = 1;
        goto L539;
          L382:
        if (o4.method_26204() != net/minecraft/class_2246.field_23152) goto L411;
        if (((java/lang/Integer) o4.method_11654(net/minecraft/class_4969.field_23153)).intValue() == 0) goto L411;
        return;
          L411:
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_24518(net/minecraft/class_1802.field_8281) != 0) goto L466;
        if (this.switchCooldown <= 0) goto L444;
        this.switchCooldown = this.switchCooldown - 1;
        return;
          L444:
        this.switchCooldown = this.switchDelay.getIntValue();
        dev/sober/combat/Inventory.selectHotbarItem(dev/sober/combat/AutoHitCrystalModule.mc, net/minecraft/class_1802.field_8281);
        return;
          L466:
        if (this.placeCooldown <= 0) goto L484;
        this.placeCooldown = this.placeCooldown - 1;
        return;
          L484:
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1761.method_2896(dev/sober/combat/AutoHitCrystalModule.mc.field_1724, net/minecraft/class_1268.field_5808, o3).method_23665() == 0) goto L523;
        dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
          L523:
        this.placeCooldown = this.placeDelay.getIntValue();
        this.baseReady = 1;
          L539:
        if (this.baseReady != 0) goto L547;
        return;
          L547:
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_24518(net/minecraft/class_1802.field_8301) != 0) goto L612;
        if (this.selectedCrystal != 0) goto L612;
        if (this.switchCooldown <= 0) goto L587;
        this.switchCooldown = this.switchCooldown - 1;
        return;
          L587:
        this.selectedCrystal = dev/sober/combat/Inventory.selectHotbarItem(dev/sober/combat/AutoHitCrystalModule.mc, net/minecraft/class_1802.field_8301);
        this.switchCooldown = this.switchDelay.getIntValue();
        return;
          L612:
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_24518(net/minecraft/class_1802.field_8301) == 0) goto L653;
        o3 = ((dev/sober/combat/AutoCrystalModule) dev/sober/combat/Combat.find(class dev/sober/combat/AutoCrystalModule));
        if (o3 == null) goto L653;
        if (o3.isActive() != 0) goto L653;
        o3.tick(null);
          L653:
        return;
    }
    
     void use(Action action) {
            // stack=2 locals=3 len=29
        if (this.active == 0) goto L16;
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724 != null) goto L17;
          L16:
        return;
          L17:
        o2 = dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_6047();
        if (o2.method_31574(net/minecraft/class_1802.field_8301) != 0) goto L47;
        if (o2.method_31574(net/minecraft/class_1802.field_8281) == 0) goto L70;
          L47:
        if (dev/sober/combat/Combat.pressed(((java/lang/Integer) this.activateKey.get()).intValue()) != 0) goto L70;
        action.cancel();
          L70:
        return;
    }
    
     void attack(Action action) {
            // stack=2 locals=2 len=22
        if (this.active == 0) goto L57;
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724 == null) goto L57;
        if (dev/sober/combat/AutoHitCrystalModule.mc.field_1724.method_6047().method_31574(net/minecraft/class_1802.field_8301) == 0) goto L57;
        if (dev/sober/combat/Combat.pressed(((java/lang/Integer) this.activateKey.get()).intValue()) != 0) goto L57;
        action.cancel();
          L57:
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
    
    private static /*syn*/ boolean lambda$clearAbove$0(class_1297 class_1297) {
            // stack=1 locals=1 len=3
        return (class_1297 instanceof net/minecraft/class_1542);
    }
}
