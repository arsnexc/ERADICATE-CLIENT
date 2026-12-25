// === dev/sober/combat/AutoCrystalModule   (dev/sober/combat/AutoCrystalModule.class)
final class AutoCrystalModule extends dev/sober/combat/SoberModule {
    private final KeySetting activateKey;
    private final BoolSetting stopOnKill;
    private final SoberModule$NumberOption placeDelay;
    private final SoberModule$NumberOption breakDelay;
    private int placeCooldown;
    private int breakCooldown;
    
     void <init>() {
            // stack=11 locals=1 len=44
        super('Auto Crystal', 'Place or break crystals under the crosshair');
        this.group('Controls');
        this.activateKey = this.key('Action key', 1);
        this.group('Options');
        this.stopOnKill = this.flag('Stop on kill', 0);
        this.group('Timing');
        this.placeDelay = this.number('Place delay', 0.0, 20.0, 0.0, 1.0);
        this.breakDelay = this.number('Break delay', 0.0, 20.0, 0.0, 1.0);
        return;
    }
    
    private void resetCooldowns() {
            // stack=2 locals=1 len=7
        this.placeCooldown = 0;
        this.breakCooldown = 0;
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=5
        this.resetCooldowns();
        this.onEnable();
        return;
    }
    
    private boolean nearbyPlayerDied() {
            // stack=2 locals=1 len=11
        return dev/sober/combat/AutoCrystalModule.mc.field_1687.method_18456().parallelStream().filter([lambda: test()]).filter([lambda: test()]).anyMatch([lambda: test()]);
    }
    
    private boolean crystalBase(class_2338 class_2338) {
            // stack=2 locals=3 len=16
        o2 = dev/sober/combat/AutoCrystalModule.mc.field_1687.method_8320(class_2338).method_26204();
        if (o2 == net/minecraft/class_2246.field_10540) goto L28;
        if (o2 != net/minecraft/class_2246.field_9987) goto L32;
          L28:
        goto L33;
          L32:
          L33:
        return 0;
    }
    
    private boolean placeable(class_2338 class_2338) {
            // stack=18 locals=9 len=43
        o2 = class_2338.method_10084();
        if (dev/sober/combat/AutoCrystalModule.mc.field_1687.method_22347(o2) != 0) goto L20;
        return 0;
          L20:
        d3 = (double) o2.method_10263();
        d5 = (double) o2.method_10264();
        d7 = (double) o2.method_10260();
        new net/minecraft/class_238(d3, d5, d7, d3 + 1.0, d5 + 2.0, d7 + 1.0);
        return dev/sober/combat/AutoCrystalModule.mc.field_1687.method_8335(null, new net/minecraft/class_238(d3, d5, d7, d3 + 1.0, d5 + 2.0, d7 + 1.0)).isEmpty();
    }
    
     void tick(Action action) {
            // stack=3 locals=6 len=94
        if (dev/sober/combat/AutoCrystalModule.mc.field_1755 != null) goto L36;
        if (dev/sober/combat/AutoCrystalModule.mc.field_1724 == null) goto L36;
        if (dev/sober/combat/AutoCrystalModule.mc.field_1687 == null) goto L36;
        if (dev/sober/combat/AutoCrystalModule.mc.field_1761 != null) goto L37;
          L36:
        return;
          L37:
        if (((java/lang/Boolean) this.stopOnKill.get()).booleanValue() == 0) goto L61;
        if (this.nearbyPlayerDied() == 0) goto L61;
        return;
          L61:
        if (this.placeCooldown <= 0) goto L78;
        this.placeCooldown = this.placeCooldown - 1;
          L78:
        if (this.breakCooldown <= 0) goto L95;
        this.breakCooldown = this.breakCooldown - 1;
          L95:
        if (dev/sober/combat/AutoCrystalModule.mc.field_1724.method_6115() == 0) goto L108;
        return;
          L108:
        i2 = ((java/lang/Integer) this.activateKey.get()).intValue();
        if (i2 == 1) goto L139;
        if (dev/sober/combat/Combat.pressed(i2) != 0) goto L139;
        this.resetCooldowns();
        return;
          L139:
        if (dev/sober/combat/AutoCrystalModule.mc.field_1724.method_6047().method_7909() == net/minecraft/class_1802.field_8301) goto L158;
        return;
          L158:
        o5 = dev/sober/combat/AutoCrystalModule.mc.field_1765;
        if ((o5 instanceof net/minecraft/class_3965) == 0) goto L188;
        o3 = ((net/minecraft/class_3965) o5);
        this.placeCrystal(o3);
        goto L217;
          L188:
        o5 = dev/sober/combat/AutoCrystalModule.mc.field_1765;
        if ((o5 instanceof net/minecraft/class_3966) == 0) goto L217;
        o4 = ((net/minecraft/class_3966) o5);
        this.breakCrystal(o4);
          L217:
        return;
    }
    
    private void placeCrystal(class_3965 class_3965) {
            // stack=4 locals=3 len=39
        if (class_3965.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L17;
        if (this.placeCooldown <= 0) goto L18;
          L17:
        return;
          L18:
        o2 = class_3965.method_17777();
        if (this.crystalBase(o2) == 0) goto L39;
        if (this.placeable(o2) != 0) goto L40;
          L39:
        return;
          L40:
        if (dev/sober/combat/AutoCrystalModule.mc.field_1761.method_2896(dev/sober/combat/AutoCrystalModule.mc.field_1724, net/minecraft/class_1268.field_5808, class_3965).method_23665() == 0) goto L79;
        dev/sober/combat/AutoCrystalModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
          L79:
        this.placeCooldown = this.placeDelay.getIntValue();
        return;
    }
    
    private void breakCrystal(class_3966 class_3966) {
            // stack=3 locals=3 len=30
        if (this.breakCooldown <= 0) goto L8;
        return;
          L8:
        o2 = class_3966.method_17782();
        if ((o2 instanceof net/minecraft/class_1511) != 0) goto L28;
        if ((o2 instanceof net/minecraft/class_1621) != 0) goto L28;
        return;
          L28:
        dev/sober/combat/AutoCrystalModule.mc.field_1761.method_2918(dev/sober/combat/AutoCrystalModule.mc.field_1724, o2);
        dev/sober/combat/AutoCrystalModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
        this.breakCooldown = this.breakDelay.getIntValue();
        return;
    }
    
     void use(Action action) {
            // stack=2 locals=4 len=34
        if (dev/sober/combat/AutoCrystalModule.mc.field_1724 == null) goto L36;
        if (dev/sober/combat/AutoCrystalModule.mc.field_1687 == null) goto L36;
        if (dev/sober/combat/AutoCrystalModule.mc.field_1724.method_6047().method_7909() == net/minecraft/class_1802.field_8301) goto L37;
          L36:
        return;
          L37:
        o3 = dev/sober/combat/AutoCrystalModule.mc.field_1765;
        if ((o3 instanceof net/minecraft/class_3965) == 0) goto L81;
        o2 = ((net/minecraft/class_3965) o3);
        if (o2.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L81;
        if (this.crystalBase(o2.method_17777()) == 0) goto L81;
        action.cancel();
          L81:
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
    
    private static /*syn*/ boolean lambda$nearbyPlayerDied$2(class_742 class_742) {
            // stack=1 locals=1 len=3
        return class_742.method_29504();
    }
    
    private static /*syn*/ boolean lambda$nearbyPlayerDied$1(class_742 class_742) {
            // stack=4 locals=1 len=11
        if (Double.compare(class_742.method_5858(dev/sober/combat/AutoCrystalModule.mc.field_1724), 36.0) > 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$nearbyPlayerDied$0(class_742 class_742) {
            // stack=2 locals=1 len=8
        if (class_742 == dev/sober/combat/AutoCrystalModule.mc.field_1724) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
}
