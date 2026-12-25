// === dev/sober/combat/MaceBomberModule   (dev/sober/combat/MaceBomberModule.class)
final class MaceBomberModule extends dev/sober/combat/SoberModule {
    private final EnumSetting priority;
    private final StringSetting targetName;
    private final BoolSetting ignoreFriends;
    private MaceBomberModule$Phase phase;
    private class_1657 target;
    private class_243 lastTargetPosition;
    private class_243 targetVelocity;
    private int ticks;
    private float desiredYaw;
    private float desiredPitch;
    private float smoothing;
    private boolean rotating;
    
     void <init>() {
            // stack=4 locals=1 len=39
        super('Mace Bomber', 'Track a target in flight and switch for a mace strike');
        this.phase = dev/sober/combat/MaceBomberModule$Phase.IDLE;
        this.targetVelocity = net/minecraft/class_243.field_1353;
        this.smoothing = 0.5;
        this.group('Options');
        this.priority = this.choice('Priority', dev/sober/combat/MaceBomberModule$TargetPriority.Nearest);
        this.targetName = this.text('Target name');
        this.ignoreFriends = this.flag('Ignore friends', 1);
        this.excluded = this.text('Skip players');
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=5
        this.onEnable();
        this.reset();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=5
        this.onDisable();
        this.reset();
        return;
    }
    
    private void reset() {
            // stack=2 locals=1 len=19
        this.phase = dev/sober/combat/MaceBomberModule$Phase.IDLE;
        this.target = null;
        this.lastTargetPosition = null;
        this.targetVelocity = net/minecraft/class_243.field_1353;
        this.ticks = 0;
        this.rotating = 0;
        return;
    }
    
    private void transition(MaceBomberModule$Phase maceBomberModulePhase) {
            // stack=2 locals=2 len=7
        this.phase = maceBomberModulePhase;
        this.ticks = 0;
        return;
    }
    
     void tick(Action action) {
            // stack=3 locals=2 len=29
        if (dev/sober/combat/MaceBomberModule.mc.field_1724 == null) goto L27;
        if (dev/sober/combat/MaceBomberModule.mc.field_1687 == null) goto L27;
        if (dev/sober/combat/MaceBomberModule.mc.field_1755 == null) goto L28;
          L27:
        return;
          L28:
        this.ticks = this.ticks + 1;
        switch (this.phase.ordinal()) {
          // (switch bodies unparsed)
        }
          L72:
        this.idle();
        goto L90;
          L79:
        this.circle();
        goto L90;
          L86:
        this.strike();
          L90:
        return;
    }
    
     void frame(Action action) {
            // stack=4 locals=2 len=45
        if (dev/sober/combat/MaceBomberModule.mc.field_1724 == null) goto L25;
        if (dev/sober/combat/MaceBomberModule.mc.field_1687 == null) goto L25;
        if (this.rotating != 0) goto L26;
          L25:
        return;
          L26:
        dev/sober/combat/MaceBomberModule.mc.field_1724.method_36456(dev/sober/combat/MaceBomberModule.mc.field_1724.method_36454() + net/minecraft/class_3532.method_15393(this.desiredYaw - dev/sober/combat/MaceBomberModule.mc.field_1724.method_36454()) * this.smoothing);
        dev/sober/combat/MaceBomberModule.mc.field_1724.method_36457(dev/sober/combat/MaceBomberModule.mc.field_1724.method_36455() + net/minecraft/class_3532.method_15393(this.desiredPitch - dev/sober/combat/MaceBomberModule.mc.field_1724.method_36455()) * this.smoothing);
        return;
    }
    
    private void idle() {
            // stack=2 locals=1 len=22
        this.rotating = 0;
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_24828() != 0) goto L51;
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_6128() == 0) goto L51;
        this.target = this.findTarget();
        if (this.target == null) goto L51;
        this.transition(dev/sober/combat/MaceBomberModule$Phase.CIRCLING);
          L51:
        return;
    }
    
    private void circle() {
            // stack=12 locals=23 len=280
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_24828() == 0) goto L17;
        this.reset();
        return;
          L17:
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_6128() != 0) goto L37;
        this.transition(dev/sober/combat/MaceBomberModule$Phase.STRIKING);
        return;
          L37:
        this.target = this.findTarget();
        if (this.target != null) goto L60;
        this.transition(dev/sober/combat/MaceBomberModule$Phase.IDLE);
        return;
          L60:
        this.trackTarget();
        o1 = dev/sober/combat/MaceBomberModule.mc.field_1724.method_73189();
        o2 = this.target.method_73189();
        o3 = dev/sober/combat/MaceBomberModule.mc.field_1724.method_18798();
        d4 = o1.field_1351 - o2.field_1351;
        d6 = dev/sober/combat/MaceBomberModule.horizontalDistance(o1, o2);
        d8 = o3.method_37267();
        d10 = java/lang/Math.sqrt(2.0 * java/lang/Math.max(d4, 1.0) / 0.08);
        new net/minecraft/class_243(o1.field_1352 + o3.field_1352 * d10 * 0.7, o2.field_1351, o1.field_1350 + o3.field_1350 * d10 * 0.7);
        o12 = new net/minecraft/class_243(o1.field_1352 + o3.field_1352 * d10 * 0.7, o2.field_1351, o1.field_1350 + o3.field_1350 * d10 * 0.7);
        o13 = o2.method_1031(this.targetVelocity.field_1352 * d10, 0.0, this.targetVelocity.field_1350 * d10);
        d14 = dev/sober/combat/MaceBomberModule.horizontalDistance(o12, o13);
        if (Double.compare(d14, 2.5) >= 0) goto L260;
        if (Double.compare(d4, 5.0) <= 0) goto L260;
        if (Double.compare(d4, 14.0) >= 0) goto L260;
        this.swapToChestArmor();
        this.selectMace();
        this.transition(dev/sober/combat/MaceBomberModule$Phase.STRIKING);
        return;
          L260:
        if (Double.compare(d6, 15.0) > 0) goto L287;
        if (Double.compare(d6, 8.0) <= 0) goto L436;
        if (Double.compare(d8, 0.5) >= 0) goto L436;
          L287:
        if (Double.compare(d8, 0.2) <= 0) goto L304;
        goto L307;
          L304:
          L307:
        d18 = java/lang/Math.min(40.0, 50.0);
        o20 = o2.method_1031(this.targetVelocity.field_1352 * d18, 0.0, this.targetVelocity.field_1350 * d18);
        f16 = (float) java/lang/Math.toDegrees(java/lang/Math.atan2(o20.field_1350 - o1.field_1350, o20.field_1352 - o1.field_1352)) - 90.0;
        d21 = dev/sober/combat/MaceBomberModule.horizontalDistance(o1, o20);
        if (Double.compare(d21, 40.0) <= 0) goto L398;
        goto L431;
          L398:
        if (Double.compare(d21, 25.0) <= 0) goto L413;
        goto L431;
          L413:
        if (Double.compare(d21, 15.0) <= 0) goto L428;
        goto L431;
          L428:
          L431:
        f17 = 50.0;
        goto L542;
          L436:
        f16 = (float) java/lang/Math.toDegrees(java/lang/Math.atan2(o13.field_1350 - o12.field_1350, o13.field_1352 - o12.field_1352)) - 90.0;
        if (Double.compare(d8, 1.0) <= 0) goto L484;
        goto L517;
          L484:
        if (Double.compare(d8, 0.6) <= 0) goto L499;
        goto L517;
          L499:
        if (Double.compare(d8, 0.3) <= 0) goto L514;
        goto L517;
          L514:
          L517:
        f17 = 45.0;
        if (Double.compare(d14, 8.0) <= 0) goto L542;
        if (Double.compare(d8, 0.4) >= 0) goto L542;
        f17 = 35.0;
          L542:
        this.smoothing = (float) net/minecraft/class_3532.method_15350(0.3 + d8 * 0.2, 0.3, 0.6);
        this.desiredYaw = f16;
        this.desiredPitch = f17;
        this.rotating = 1;
        if (this.ticks <= 400) goto L604;
        this.swapToChestArmor();
        this.transition(dev/sober/combat/MaceBomberModule$Phase.STRIKING);
          L604:
        return;
    }
    
    private void strike() {
            // stack=10 locals=5 len=81
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_6128() == 0) goto L16;
        this.swapToChestArmor();
          L16:
        this.target = this.findTarget();
        this.selectMace();
        this.trackTarget();
        if (this.target == null) goto L152;
        if (this.target.method_29504() != 0) goto L152;
        if (this.target.method_31481() != 0) goto L152;
        o1 = dev/sober/combat/MaceBomberModule.mc.field_1724.method_73189();
        o2 = this.target.method_73189();
        d3 = java/lang/Math.min(o1.field_1351 - o2.field_1351 / java/lang/Math.max(java/lang/Math.abs(dev/sober/combat/MaceBomberModule.mc.field_1724.method_18798().field_1351), 0.5), 20.0);
        this.aim(o2.method_1031(this.targetVelocity.field_1352 * d3, (double) this.target.method_17682() / 2.0f, this.targetVelocity.field_1350 * d3));
          L152:
        net/minecraft/class_304.method_1420(net/minecraft/class_3675$class_307.field_1672.method_1447(0));
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_24828() == 0) goto L178;
        this.reset();
          L178:
        return;
    }
    
    private void aim(class_243 class_243) {
            // stack=9 locals=3 len=54
        o2 = class_243.method_1020(dev/sober/combat/MaceBomberModule.mc.field_1724.method_33571());
        this.desiredYaw = (float) java/lang/Math.toDegrees(java/lang/Math.atan2(o2.field_1350, o2.field_1352)) - 90.0;
        this.desiredPitch = net/minecraft/class_3532.method_15363((float) (-java/lang/Math.toDegrees(java/lang/Math.atan2(o2.field_1351, java/lang/Math.sqrt(o2.field_1352 * o2.field_1352 + o2.field_1350 * o2.field_1350)))), -90.0, 90.0);
        if (Double.compare(o2.method_1033(), 5.0) >= 0) goto L102;
        goto L104;
          L102:
          L104:
        0.699999988079071.smoothing = 0.5;
        this.rotating = 1;
        return;
    }
    
    private void swapToChestArmor() {
            // stack=3 locals=4 len=67
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_6118(net/minecraft/class_1304.field_6174).method_31574(net/minecraft/class_1802.field_8833) == 0) goto L30;
        if (dev/sober/combat/MaceBomberModule.mc.field_1761 != null) goto L31;
          L30:
        return;
          L31:
        i1 = 1;
        i2 = 0;
          L35:
        if (i2 >= 9) goto L74;
        if (dev/sober/combat/ItemUtils.isChestArmor(dev/sober/combat/MaceBomberModule.mc.field_1724.method_31548().method_5438(i2).method_7909()) == 0) goto L68;
        i1 = i2;
        goto L74;
          L68:
        i2 += 1;
        goto L35;
          L74:
        if (i1 != 1) goto L80;
        return;
          L80:
        i2 = dev/sober/combat/MaceBomberModule.mc.field_1724.method_31548().method_67532();
        dev/sober/combat/MaceBomberModule.mc.field_1724.method_31548().method_61496(i1);
        dev/sober/combat/MaceBomberModule.mc.field_1761.method_2919(dev/sober/combat/MaceBomberModule.mc.field_1724, net/minecraft/class_1268.field_5808);
        dev/sober/combat/MaceBomberModule.mc.field_1724.method_31548().method_61496(i2);
        goto L157;
        o3 = <stack-empty>;
        dev/sober/combat/MaceBomberModule.mc.field_1724.method_31548().method_61496(i2);
        throw o3;
          L157:
        return;
    }
    
    private boolean selectMace() {
            // stack=2 locals=1 len=13
        if (dev/sober/combat/MaceBomberModule.mc.field_1724.method_6047().method_31574(net/minecraft/class_1802.field_49814) != 0) goto L27;
        if (dev/sober/combat/InventoryUtils.selectHotbarItem(net/minecraft/class_1802.field_49814) == 0) goto L31;
          L27:
        goto L32;
          L31:
          L32:
        return 0;
    }
    
    private void trackTarget() {
            // stack=3 locals=2 len=21
        if (this.target != null) goto L8;
        return;
          L8:
        o1 = this.target.method_73189();
        if (this.lastTargetPosition == null) goto L35;
        this.targetVelocity = o1.method_1020(this.lastTargetPosition);
          L35:
        this.lastTargetPosition = o1;
        return;
    }
    
    private boolean eligible(class_1657 class_1657) {
            // stack=2 locals=2 len=26
        if (class_1657 == dev/sober/combat/MaceBomberModule.mc.field_1724) goto L24;
        if (class_1657.method_29504() != 0) goto L24;
        if (class_1657.method_31481() == 0) goto L26;
          L24:
        return 0;
          L26:
        if (((java/lang/Boolean) this.ignoreFriends.get()).booleanValue() == 0) goto L52;
        if (this.skip(class_1657) == 0) goto L52;
        return 0;
          L52:
        return 1;
    }
    
    private class_1657 findTarget() {
            // stack=3 locals=2 len=51
        if (this.priority.get() != dev/sober/combat/MaceBomberModule$TargetPriority.Named) goto L86;
        o1 = ((java/lang/String) this.targetName.get());
        if (o1 == null) goto L35;
        if (o1.isEmpty() == 0) goto L37;
          L35:
        return null;
          L37:
        return ((net/minecraft/class_1657) dev/sober/combat/MaceBomberModule.mc.field_1687.method_18456().stream().filter([lambda: test(this)]).filter([lambda: test(o1)]).findFirst().orElse(null));
          L86:
        java/util/Objects.requireNonNull(dev/sober/combat/MaceBomberModule.mc.field_1724);
        return ((net/minecraft/class_1657) dev/sober/combat/MaceBomberModule.mc.field_1687.method_18456().stream().filter([lambda: test(this)]).min(java/util/Comparator.comparingDouble([lambda: applyAsDouble(dev/sober/combat/MaceBomberModule.mc.field_1724)])).orElse(null));
    }
    
    private static double horizontalDistance(class_243 class_243, class_243 class_2432) {
            // stack=6 locals=6 len=21
        d2 = class_243.field_1352 - class_2432.field_1352;
        d4 = class_243.field_1350 - class_2432.field_1350;
        return java/lang/Math.sqrt(d2 * d2 + d4 * d4);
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
    
    private static /*syn*/ boolean lambda$findTarget$0(String s, class_742 class_742) {
            // stack=2 locals=2 len=6
        return class_742.method_5477().getString().equalsIgnoreCase(s);
    }
}
