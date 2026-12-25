// === dev/sober/combat/TriggerBotModule   (dev/sober/combat/TriggerBotModule.class)
final class TriggerBotModule extends dev/sober/combat/SoberModule {
    private final BoolSetting onLeftClick;
    private final BoolSetting checkShield;
    private final BoolSetting onlyCrit;
    private final BoolSetting whileAscending;
    private final BoolSetting allEntities;
    private final BoolSetting samePlayer;
    private final BoolSetting onlyItem;
    private final SoberModule$RangeOption hitDelay;
    private final ItemSetting item;
    private int cooldown;
    
     void <init>() {
            // stack=11 locals=1 len=76
        super('Trigger Bot', 'Attack a valid target under the crosshair');
        this.group('Options');
        this.onLeftClick = this.flag('On left click', 0);
        this.group('Timing');
        this.hitDelay = this.range('Hit delay', 20.0, 1.0, 9.0, 11.0);
        this.group('Options');
        this.checkShield = this.flag('Check shield', 0);
        this.onlyCrit = this.flag('Only crit', 0);
        this.whileAscending = this.flag('While ascending', 0);
        this.allEntities = this.flag('All entities', 0);
        this.samePlayer = this.flag('Same player', 0);
        this.onlyItem = this.flag('Only item', 0);
        this.item = this.item('Item', net/minecraft/class_1802.field_8162);
        this.excluded = this.text('Skip players');
        return;
    }
    
    private boolean mousePressed(int int) {
            // stack=3 locals=2 len=11
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(dev/sober/combat/TriggerBotModule.mc.method_22683().method_4490(), int) != 1) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private static boolean foodOrShield(class_1799 class_1799) {
            // stack=2 locals=1 len=14
        if (class_1799.method_7909().method_57347().method_57832(net/minecraft/class_9334.field_50075) != 0) goto L28;
        if ((class_1799.method_7909() instanceof net/minecraft/class_1819) == 0) goto L32;
          L28:
        goto L33;
          L32:
          L33:
        return 0;
    }
    
    private boolean behindShield(class_1657 class_1657) {
            // stack=10 locals=8 len=47
        o2 = dev/sober/combat/TriggerBotModule.mc.field_1724.method_73189().method_1020(class_1657.method_73189()).method_1029();
        d3 = java/lang/Math.toRadians((double) class_1657.method_36454());
        d5 = java/lang/Math.toRadians((double) class_1657.method_36455());
        new net/minecraft/class_243((-java/lang/Math.sin(d3)) * java/lang/Math.cos(d5), (-java/lang/Math.sin(d5)), java/lang/Math.cos(d3) * java/lang/Math.cos(d5));
        o7 = new net/minecraft/class_243((-java/lang/Math.sin(d3)) * java/lang/Math.cos(d5), (-java/lang/Math.sin(d5)), java/lang/Math.cos(d3) * java/lang/Math.cos(d5)).method_1029();
        if (Double.compare(o7.method_1026(o2), 0.0) >= 0) goto L93;
        goto L94;
          L93:
          L94:
        return 0;
    }
    
     void tick(Action action) {
            // stack=4 locals=5 len=203
        if (this.cooldown <= 0) goto L18;
        this.cooldown = this.cooldown - 1;
        return;
          L18:
        if (dev/sober/combat/TriggerBotModule.mc.field_1755 != null) goto L45;
        if (dev/sober/combat/TriggerBotModule.mc.field_1724 == null) goto L45;
        if (dev/sober/combat/TriggerBotModule.mc.field_1761 != null) goto L46;
          L45:
        return;
          L46:
        if (((java/lang/Boolean) this.onlyItem.get()).booleanValue() == 0) goto L85;
        if (dev/sober/combat/TriggerBotModule.mc.field_1724.method_6047().method_7909() == this.item.get()) goto L85;
        return;
          L85:
        if (((java/lang/Boolean) this.onLeftClick.get()).booleanValue() == 0) goto L110;
        if (this.mousePressed(0) != 0) goto L110;
        return;
          L110:
        if (dev/sober/combat/TriggerBotModule.foodOrShield(dev/sober/combat/TriggerBotModule.mc.field_1724.method_6047()) != 0) goto L140;
        if (dev/sober/combat/TriggerBotModule.foodOrShield(dev/sober/combat/TriggerBotModule.mc.field_1724.method_6079()) == 0) goto L149;
          L140:
        if (this.mousePressed(1) == 0) goto L149;
        return;
          L149:
        if (((java/lang/Boolean) this.whileAscending.get()).booleanValue() != 0) goto L252;
        if (dev/sober/combat/TriggerBotModule.mc.field_1724.method_24828() != 0) goto L225;
        if (Double.compare(dev/sober/combat/TriggerBotModule.mc.field_1724.method_18798().field_1351, 0.0) <= 0) goto L225;
        if (dev/sober/combat/TriggerBotModule.mc.field_1724.method_52535() != 0) goto L225;
        if (dev/sober/combat/TriggerBotModule.mc.field_1724.method_55667().method_26204() == net/minecraft/class_2246.field_10343) goto L225;
        return;
          L225:
        if (dev/sober/combat/TriggerBotModule.mc.field_1724.method_24828() != 0) goto L252;
        if (Double.compare(dev/sober/combat/TriggerBotModule.mc.field_1724.field_6017, 0.0) > 0) goto L252;
        return;
          L252:
        o3 = dev/sober/combat/TriggerBotModule.mc.field_1765;
        if ((o3 instanceof net/minecraft/class_3966) == 0) goto L274;
        o2 = ((net/minecraft/class_3966) o3);
        goto L275;
          L274:
        return;
          L275:
        o3 = o2.method_17782();
        if (dev/sober/combat/TriggerBotModule.mc.field_1724.method_6052() == null) goto L322;
        if (((java/lang/Boolean) this.samePlayer.get()).booleanValue() == 0) goto L322;
        if (o3 == dev/sober/combat/TriggerBotModule.mc.field_1724.method_6052()) goto L322;
        return;
          L322:
        if ((o3 instanceof net/minecraft/class_1657) != 0) goto L353;
        if ((o3 instanceof net/minecraft/class_1642) != 0) goto L353;
        if (((java/lang/Boolean) this.allEntities.get()).booleanValue() != 0) goto L353;
        return;
          L353:
        if ((o3 instanceof net/minecraft/class_1657) == 0) goto L376;
        o4 = ((net/minecraft/class_1657) o3);
        if (this.skip(o4) == 0) goto L376;
        return;
          L376:
        if ((o3 instanceof net/minecraft/class_1657) == 0) goto L423;
        o4 = ((net/minecraft/class_1657) o3);
        if (((java/lang/Boolean) this.checkShield.get()).booleanValue() == 0) goto L423;
        if (o4.method_6039() == 0) goto L423;
        if (this.behindShield(o4) != 0) goto L423;
        return;
          L423:
        if (((java/lang/Boolean) this.onlyCrit.get()).booleanValue() == 0) goto L454;
        if (Double.compare(dev/sober/combat/TriggerBotModule.mc.field_1724.field_6017, 0.0) > 0) goto L454;
        return;
          L454:
        dev/sober/combat/TriggerBotModule.mc.field_1761.method_2918(dev/sober/combat/TriggerBotModule.mc.field_1724, o3);
        dev/sober/combat/TriggerBotModule.mc.field_1724.method_6104(net/minecraft/class_1268.field_5808);
        this.cooldown = this.hitDelay.sampleInt();
        return;
    }
    
     void attack(Action action) {
            // stack=2 locals=2 len=7
        if (this.mousePressed(0) != 0) goto L12;
        action.cancel();
          L12:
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
