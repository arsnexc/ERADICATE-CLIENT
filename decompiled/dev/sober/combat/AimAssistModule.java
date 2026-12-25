// === dev/sober/combat/AimAssistModule   (dev/sober/combat/AimAssistModule.class)
final class AimAssistModule extends dev/sober/combat/SoberModule {
    private final BoolSetting onlySlot;
    private final BoolSetting onlyItem;
    private final BoolSetting onLeftClick;
    private final BoolSetting stopVertical;
    private final BoolSetting stopHorizontal;
    private final BoolSetting filterFov;
    private final BoolSetting visibleOnly;
    private final BoolSetting horizontal;
    private final BoolSetting vertical;
    private final SoberModule$NumberOption slot;
    private final SoberModule$NumberOption radius;
    private final SoberModule$NumberOption fov;
    private final ItemSetting item;
    private final EnumSetting aimAt;
    private final SoberModule$RangeOption verticalSpeed;
    private final SoberModule$RangeOption horizontalSpeed;
    private float sampledVertical;
    private float sampledHorizontal;
    
     void <init>() {
            // stack=11 locals=1 len=125
        super('Aim Assist', 'Track a nearby player with separate yaw and pitch speeds');
        this.group('Options');
        this.onlySlot = this.flag('Only slot', 0);
        this.slot = this.number('Slot', 1.0, 9.0, 1.0, 1.0);
        this.onlyItem = this.flag('Only item', 0);
        this.item = this.item('Item', net/minecraft/class_1802.field_8802);
        this.onLeftClick = this.flag('On left click', 0);
        this.aimAt = this.choice('Aim at', dev/sober/combat/AimAssistModule$AimAt.Chest);
        this.stopVertical = this.flag('Stop vertical', 1);
        this.stopHorizontal = this.flag('Stop horizontal', 0);
        this.radius = this.number('Radius', 0.1, 64.0, 32.0, 0.1);
        this.fov = this.number('Fov', 5.0, 360.0, 180.0, 1.0);
        this.group('Timing');
        this.verticalSpeed = this.range('Vertical speed', 10.0, 0.1, 2.0, 4.0);
        this.horizontalSpeed = this.range('Horizontal speed', 10.0, 0.1, 2.0, 4.0);
        this.group('Options');
        this.filterFov = this.flag('Filter FOV', 0);
        this.visibleOnly = this.flag('Visible only', 0);
        this.horizontal = this.flag('Horizontal', 1);
        this.vertical = this.flag('Vertical', 1);
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=13
        this.sampledVertical = (float) this.verticalSpeed.sampleDouble();
        this.sampledHorizontal = (float) this.horizontalSpeed.sampleDouble();
        return;
    }
    
     void frame(Action action) {
            // stack=8 locals=9 len=173
        if (dev/sober/combat/AimAssistModule.mc.field_1724 == null) goto L27;
        if (dev/sober/combat/AimAssistModule.mc.field_1687 == null) goto L27;
        if (dev/sober/combat/AimAssistModule.mc.field_1755 == null) goto L28;
          L27:
        return;
          L28:
        if (((java/lang/Boolean) this.onlySlot.get()).booleanValue() == 0) goto L69;
        if (dev/sober/combat/AimAssistModule.mc.field_1724.method_31548().method_67532() == this.slot.getIntValue() - 1) goto L69;
        return;
          L69:
        if (((java/lang/Boolean) this.onlyItem.get()).booleanValue() == 0) goto L108;
        if (dev/sober/combat/AimAssistModule.mc.field_1724.method_6047().method_7909() == this.item.get()) goto L108;
        return;
          L108:
        if (((java/lang/Boolean) this.onLeftClick.get()).booleanValue() == 0) goto L142;
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(dev/sober/combat/AimAssistModule.mc.method_22683().method_4490(), 0) == 1) goto L142;
        return;
          L142:
        o2 = this.findTarget();
        if (o2 != null) goto L152;
        return;
          L152:
        if (this.aimAt.get() != dev/sober/combat/AimAssistModule$AimAt.Head) goto L171;
        goto L191;
          L171:
        if (this.aimAt.get() != dev/sober/combat/AimAssistModule$AimAt.Chest) goto L188;
        goto L191;
          L188:
          L191:
        d3 = 0.5;
        o5 = this.anglesTo(o2.method_73189().method_1031(0.0, d3, 0.0));
        if (Double.compare(this.angleDistance(o5), (double) this.fov.getIntValue() / 2.0) <= 0) goto L231;
        return;
          L231:
        o8 = dev/sober/combat/AimAssistModule.mc.field_1765;
        if ((o8 instanceof net/minecraft/class_3966) == 0) goto L267;
        o7 = ((net/minecraft/class_3966) o8);
        if (o7.method_17782() != o2) goto L267;
        goto L268;
          L267:
          L268:
        i6 = 0;
        if (((java/lang/Boolean) this.horizontal.get()).booleanValue() == 0) goto L340;
        if (((java/lang/Boolean) this.stopHorizontal.get()).booleanValue() == 0) goto L307;
        if (i6 != 0) goto L340;
          L307:
        dev/sober/combat/AimAssistModule.mc.field_1724.method_36456(dev/sober/combat/AimAssistModule.interpolateAngle(dev/sober/combat/AimAssistModule.mc.field_1724.method_36454(), o5[0], this.sampledHorizontal / 50.0));
          L340:
        if (((java/lang/Boolean) this.vertical.get()).booleanValue() == 0) goto L410;
        if (((java/lang/Boolean) this.stopVertical.get()).booleanValue() == 0) goto L377;
        if (i6 != 0) goto L410;
          L377:
        dev/sober/combat/AimAssistModule.mc.field_1724.method_36457(dev/sober/combat/AimAssistModule.interpolateAngle(dev/sober/combat/AimAssistModule.mc.field_1724.method_36455(), o5[1], this.sampledVertical / 50.0));
          L410:
        return;
    }
    
    private class_1657 findTarget() {
            // stack=9 locals=8 len=91
        o1 = null;
        d2 = this.radius.getDoubleValue();
        o4 = dev/sober/combat/AimAssistModule.mc.field_1687.method_18456().iterator();
          L26:
        if (o4.hasNext() == 0) goto L208;
        o5 = ((net/minecraft/class_1657) o4.next());
        if (o5 == dev/sober/combat/AimAssistModule.mc.field_1724) goto L26;
        if (o5.method_29504() != 0) goto L26;
        if (Float.compare(o5.method_6032(), 0.0f) > 0) goto L80;
        goto L26;
          L80:
        d6 = (double) dev/sober/combat/AimAssistModule.mc.field_1724.method_5739(o5);
        if (Double.compare(d6, this.radius.getDoubleValue()) <= 0) goto L110;
        goto L26;
          L110:
        if (((java/lang/Boolean) this.filterFov.get()).booleanValue() == 0) goto L164;
        if (Double.compare(this.angleDistance(this.anglesTo(o5.method_73189().method_1031(0.0, 1.0, 0.0))), (double) this.fov.getIntValue() / 2.0) <= 0) goto L164;
        goto L26;
          L164:
        if (((java/lang/Boolean) this.visibleOnly.get()).booleanValue() == 0) goto L192;
        if (this.visible(o5) != 0) goto L192;
        goto L26;
          L192:
        if (Double.compare(d6, d2) >= 0) goto L205;
        d2 = d6;
        o1 = o5;
          L205:
        goto L26;
          L208:
        return o1;
    }
    
    private boolean visible(class_1657 class_1657) {
            // stack=8 locals=2 len=23
        if (this.clearRay(class_1657.method_33571()) != 0) goto L39;
        if (this.clearRay(class_1657.method_73189().method_1031(0.0, 1.0, 0.0)) != 0) goto L39;
        if (this.clearRay(class_1657.method_73189()) == 0) goto L43;
          L39:
        goto L44;
          L43:
          L44:
        return 0;
    }
    
    private boolean clearRay(class_243 class_243) {
            // stack=8 locals=2 len=21
        new net/minecraft/class_3959(dev/sober/combat/AimAssistModule.mc.field_1724.method_33571(), class_243, net/minecraft/class_3959$class_3960.field_17558, net/minecraft/class_3959$class_242.field_1348, dev/sober/combat/AimAssistModule.mc.field_1724);
        if (dev/sober/combat/AimAssistModule.mc.field_1687.method_17742(new net/minecraft/class_3959(dev/sober/combat/AimAssistModule.mc.field_1724.method_33571(), class_243, net/minecraft/class_3959$class_3960.field_17558, net/minecraft/class_3959$class_242.field_1348, dev/sober/combat/AimAssistModule.mc.field_1724)).method_17783() != net/minecraft/class_239$class_240.field_1333) goto L51;
        goto L52;
          L51:
          L52:
        return 0;
    }
    
    private float[] anglesTo(class_243 class_243) {
            // stack=11 locals=3 len=42
        o2 = class_243.method_1020(dev/sober/combat/AimAssistModule.mc.field_1724.method_33571());
        new prim array[0] = (float) java/lang/Math.toDegrees(java/lang/Math.atan2(o2.field_1350, o2.field_1352)) - 90.0;
        new prim array[1] = (float) (-java/lang/Math.toDegrees(java/lang/Math.atan2(o2.field_1351, java/lang/Math.sqrt(o2.field_1352 * o2.field_1352 + o2.field_1350 * o2.field_1350))));
        return new prim array;
    }
    
    private double angleDistance(float[] floatArr) {
            // stack=3 locals=4 len=27
        f2 = net/minecraft/class_3532.method_15393(floatArr[0] - dev/sober/combat/AimAssistModule.mc.field_1724.method_36454());
        f3 = floatArr[1] - dev/sober/combat/AimAssistModule.mc.field_1724.method_36455();
        return java/lang/Math.sqrt((double) f2 * f2 + f3 * f3);
    }
    
    private static float interpolateAngle(float float, float float2, float float3) {
            // stack=3 locals=3 len=9
        return float + net/minecraft/class_3532.method_15393(float2 - float) * float3;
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
