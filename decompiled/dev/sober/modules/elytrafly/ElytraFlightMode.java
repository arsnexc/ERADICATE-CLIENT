// === dev/sober/modules/elytrafly/ElytraFlightMode   (dev/sober/modules/elytrafly/ElytraFlightMode.class)
abstract class ElytraFlightMode extends java/lang/Object {
    protected final class_310 mc;
    protected final ElytraFly elytraFly;
    protected boolean lastJumpPressed;
    protected boolean incrementJumpTimer;
     boolean lastForwardPressed;
    protected int jumpTimer;
     double velX;
     double velY;
     double velZ;
    protected double ticksLeft;
     class_243 forward;
     class_243 right;
    protected double acceleration;
    
    protected void <init>(ElytraFly elytraFly) {
            // stack=2 locals=2 len=9
        super();
        this.mc = net/minecraft/class_310.method_1551();
        this.elytraFly = elytraFly;
        return;
    }
    
     void onTick() {
            // stack=3 locals=5 len=60
        o1 = this.mc.field_1724;
        if (o1 == null) goto L133;
        if (this.elytraFly.autoReplenish.get() == 0) goto L62;
        i2 = dev/sober/modules/elytrafly/ElytraFlyInventory.find([lambda: test()]);
        if (i2 == 1) goto L62;
        if (dev/sober/modules/elytrafly/ElytraFlyInventory.isHotbar(i2) != 0) goto L62;
        dev/sober/modules/elytrafly/ElytraFlyInventory.moveToHotbar(i2, this.elytraFly.replenishSlot.getInt() - 1);
          L62:
        if (this.elytraFly.replace.get() == 0) goto L133;
        i2 = o1.method_6118(net/minecraft/class_1304.field_6174);
        if (i2.method_7909() != net/minecraft/class_1802.field_8833) goto L133;
        i3 = this.elytraFly.replaceDurability.getInt();
        if (i2.method_7936() - i2.method_7919() > i3) goto L133;
        i4 = dev/sober/modules/elytrafly/ElytraFlyInventory.find([lambda: test(i3)]);
        dev/sober/modules/elytrafly/ElytraFlyInventory.moveToChest(i4);
          L133:
        return;
    }
    
     void onPreTick() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void onPacketSend(class_2596 class_2596) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void onPositionPacket() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void onPlayerMove() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void onActivate() {
            // stack=3 locals=1 len=13
        this.lastJumpPressed = 0;
        this.jumpTimer = 0;
        this.ticksLeft = 0.0;
        this.acceleration = 0.0;
        return;
    }
    
     void onDeactivate() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void autoTakeoff() {
            // stack=5 locals=4 len=86
        o1 = this.mc.field_1724;
        if (this.incrementJumpTimer == 0) goto L25;
        this.jumpTimer = this.jumpTimer + 1;
          L25:
        i2 = this.mc.field_1690.field_1903.method_1434();
        o3 = this.elytraFly.flightModeType();
        if (this.elytraFly.autoTakeOff.get() == 0) goto L74;
        if (o3 == dev/sober/modules/elytrafly/ElytraFlightModes.Pitch40) goto L74;
        if (o3 != dev/sober/modules/elytrafly/ElytraFlightModes.Bounce) goto L98;
          L74:
        if (this.elytraFly.manualTakeoff.get() != 0) goto L173;
        if (o3 != dev/sober/modules/elytrafly/ElytraFlightModes.Bounce) goto L173;
        if (i2 == 0) goto L173;
          L98:
        if (this.lastJumpPressed != 0) goto L122;
        if (o1.method_6128() != 0) goto L122;
        this.jumpTimer = 0;
        this.incrementJumpTimer = 1;
          L122:
        if (this.jumpTimer < 8) goto L173;
        this.jumpTimer = 0;
        this.incrementJumpTimer = 0;
        o1.method_6100(0);
        o1.method_5728(1);
        o1.method_6043();
        new net/minecraft/class_2848(o1, net/minecraft/class_2848$class_2849.field_12982);
        o1.field_3944.method_52787(new net/minecraft/class_2848(o1, net/minecraft/class_2848$class_2849.field_12982));
          L173:
        this.lastJumpPressed = i2;
        return;
    }
    
     void handleAutopilot() {
            // stack=5 locals=3 len=102
        o1 = this.mc.field_1724;
        if (o1.method_6128() == 0) goto L218;
        if (this.elytraFly.autoPilot.get() == 0) goto L79;
        if (Double.compare(o1.method_23318(), (double) this.elytraFly.autoPilotMinimumHeight.get()) <= 0) goto L79;
        if (this.elytraFly.flightModeType() == dev/sober/modules/elytrafly/ElytraFlightModes.Bounce) goto L79;
        this.mc.field_1690.field_1894.method_23481(1);
        this.lastForwardPressed = 1;
          L79:
        if (this.elytraFly.useFireworks.get() == 0) goto L218;
        if (Double.compare(this.ticksLeft, 0.0) > 0) goto L208;
        this.ticksLeft = (double) this.elytraFly.autoPilotFireworkDelay.get() * 20.0;
        i2 = dev/sober/modules/elytrafly/ElytraFlyInventory.findInHotbar([lambda: test()]);
        if (i2 == 1) goto L144;
        if (this.mc.field_1761 != null) goto L145;
          L144:
        return;
          L145:
        if (i2 != 40) goto L176;
        this.mc.field_1761.method_2919(o1, net/minecraft/class_1268.field_5810);
        o1.method_6104(net/minecraft/class_1268.field_5810);
        goto L208;
          L176:
        dev/sober/modules/elytrafly/ElytraFlyInventory.swap(i2, 1);
        this.mc.field_1761.method_2919(o1, net/minecraft/class_1268.field_5808);
        o1.method_6104(net/minecraft/class_1268.field_5808);
        dev/sober/modules/elytrafly/ElytraFlyInventory.swapBack();
          L208:
        this.ticksLeft = this.ticksLeft - 1.0;
          L218:
        return;
    }
    
     void handleHorizontalSpeed(PlayerMoveEvent playerMoveEvent) {
            // stack=7 locals=6 len=164
        i2 = 0;
        i3 = 0;
        if (this.mc.field_1690.field_1894.method_1434() == 0) goto L75;
        this.velX = this.velX + this.forward.field_1352 * this.getSpeed() * 10.0;
        this.velZ = this.velZ + this.forward.field_1350 * this.getSpeed() * 10.0;
        i2 = 1;
        goto L143;
          L75:
        if (this.mc.field_1690.field_1881.method_1434() == 0) goto L143;
        this.velX = this.velX - this.forward.field_1352 * this.getSpeed() * 10.0;
        this.velZ = this.velZ - this.forward.field_1350 * this.getSpeed() * 10.0;
        i2 = 1;
          L143:
        if (this.mc.field_1690.field_1849.method_1434() == 0) goto L214;
        this.velX = this.velX + this.right.field_1352 * this.getSpeed() * 10.0;
        this.velZ = this.velZ + this.right.field_1350 * this.getSpeed() * 10.0;
        i3 = 1;
        goto L282;
          L214:
        if (this.mc.field_1690.field_1913.method_1434() == 0) goto L282;
        this.velX = this.velX - this.right.field_1352 * this.getSpeed() * 10.0;
        this.velZ = this.velZ - this.right.field_1350 * this.getSpeed() * 10.0;
        i3 = 1;
          L282:
        if (i2 == 0) goto L322;
        if (i3 == 0) goto L322;
        d4 = 1.0 / java/lang/Math.sqrt(2.0);
        this.velX = this.velX * d4;
        this.velZ = this.velZ * d4;
          L322:
        return;
    }
    
     void handleVerticalSpeed(PlayerMoveEvent playerMoveEvent) {
            // stack=7 locals=2 len=38
        if (this.mc.field_1690.field_1903.method_1434() == 0) goto L43;
        this.velY = this.velY + 0.5 * (double) this.elytraFly.verticalSpeed.get();
        goto L83;
          L43:
        if (this.mc.field_1690.field_1832.method_1434() == 0) goto L83;
        this.velY = this.velY - 0.5 * (double) this.elytraFly.verticalSpeed.get();
          L83:
        return;
    }
    
     void handleFallMultiplier() {
            // stack=5 locals=1 len=25
        if (Double.compare(this.velY, 0.0) >= 0) goto L32;
        this.velY = this.velY * (double) this.elytraFly.fallMultiplier.get();
        goto L46;
          L32:
        if (Double.compare(this.velY, 0.0) <= 0) goto L46;
        this.velY = 0.0;
          L46:
        return;
    }
    
     void handleAcceleration() {
            // stack=7 locals=1 len=40
        if (this.elytraFly.acceleration.get() == 0) goto L78;
        if (this.isMoving() != 0) goto L25;
        this.acceleration = 0.0;
          L25:
        this.acceleration = java/lang/Math.min(this.acceleration + (double) this.elytraFly.accelerationMin.get() + (double) this.elytraFly.accelerationStep.get() * 0.1, (double) this.elytraFly.horizontalSpeed.get());
        goto L83;
          L78:
        this.acceleration = 0.0;
          L83:
        return;
    }
    
     void zeroAcceleration() {
            // stack=3 locals=1 len=4
        this.acceleration = 0.0;
        return;
    }
    
    protected double getSpeed() {
            // stack=2 locals=1 len=14
        if (this.elytraFly.acceleration.get() == 0) goto L20;
        goto L31;
          L20:
          L31:
        return (double) this.elytraFly.horizontalSpeed.get();
    }
    
    private boolean isMoving() {
            // stack=2 locals=2 len=18
        o1 = this.mc.field_1724;
        if (Float.compare(o1.field_6250, 0.0f) != 0) goto L26;
        if (Float.compare(o1.field_6212, 0.0f) == 0) goto L30;
          L26:
        goto L31;
          L30:
          L31:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$handleAutopilot$2(class_1799 class_1799) {
            // stack=2 locals=1 len=8
        if (class_1799.method_7909() != net/minecraft/class_1802.field_8639) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$onTick$1(int int, class_1799 class_1799) {
            // stack=2 locals=2 len=15
        if (class_1799.method_7936() - class_1799.method_7919() <= int) goto L27;
        if (class_1799.method_7909() != net/minecraft/class_1802.field_8833) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$onTick$0(class_1799 class_1799) {
            // stack=2 locals=1 len=8
        if (class_1799.method_7909() != net/minecraft/class_1802.field_8639) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
}
