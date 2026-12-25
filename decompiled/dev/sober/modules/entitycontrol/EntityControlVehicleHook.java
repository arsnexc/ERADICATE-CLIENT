// === dev/sober/modules/entitycontrol/EntityControlVehicleHook   (dev/sober/modules/entitycontrol/EntityControlVehicleHook.class)
final class EntityControlVehicleHook extends java/lang/Object {
    private static final double DIAGONAL;
    static boolean anyActive;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void refresh() {
            // stack=1 locals=0 len=11
        if (dev/sober/modules/EntityControl.active != null) goto L18;
        if (dev/sober/modules/EntitySpeed.active != null) goto L18;
        if (dev/sober/modules/BoatNoclip.active == null) goto L22;
          L18:
        goto L23;
          L22:
          L23:
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.anyActive = 0;
        return;
    }
    
    static class_243 onEntityMove(class_1297 class_1297, class_1313 class_1313, class_243 class_243) {
            // stack=8 locals=17 len=117
        if (class_1313 != net/minecraft/class_1313.field_6308) goto L243;
        if (class_1297.method_73183().method_8608() == 0) goto L243;
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if (o3 == null) goto L241;
        if (o3.method_5854() != class_1297) goto L241;
        if (class_1297.method_5642() != o3) goto L241;
        o4 = class_1297.method_18798();
        o5 = dev/sober/modules/BoatNoclip.active;
        if (o5 == null) goto L106;
        if ((class_1297 instanceof net/minecraft/class_10255) == 0) goto L106;
        o6 = ((net/minecraft/class_10255) class_1297);
        o7 = o5.boatMovement(o6, o3);
        class_1297.method_36456(o3.method_36454());
        if (class_243 != o4) goto L103;
        class_1297.method_18799(o7);
          L103:
        return o7;
          L106:
        o7 = dev/sober/modules/EntityControl.active;
        o8 = dev/sober/modules/EntitySpeed.active;
        d9 = o4.field_1352;
        d11 = o4.field_1351;
        d13 = o4.field_1350;
        i15 = 0;
        if (o8 == null) goto L182;
        if (o8.appliesTo(class_1297) == 0) goto L182;
        o16 = dev/sober/modules/entitycontrol/EntityControlVehicleHook.horizontalVelocity(o3, o8.horizontalSpeed());
        d9 = o16.field_1352;
        d13 = o16.field_1350;
        i15 = 1;
          L182:
        if (o7 == null) goto L204;
        if (o7.locksYaw(class_1297) == 0) goto L204;
        class_1297.method_36456(o3.method_36454());
          L204:
        if (i15 != 0) goto L211;
        return class_243;
          L211:
        new net/minecraft/class_243(d9, d11, d13);
        o16 = new net/minecraft/class_243(d9, d11, d13);
        if (class_243 != o4) goto L238;
        class_1297.method_18799(o16);
          L238:
        return o16;
          L241:
        return class_243;
          L243:
        return class_243;
    }
    
    static boolean locksBoatTurning(class_10255 class_10255) {
            // stack=2 locals=2 len=24
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.anyActive == 0) goto L16;
        if (class_10255.method_73183().method_8608() != 0) goto L18;
          L16:
        return 0;
          L18:
        if (dev/sober/modules/BoatNoclip.active == null) goto L26;
        return 1;
          L26:
        o1 = dev/sober/modules/EntityControl.active;
        if (o1 == null) goto L46;
        if (o1.locksYaw(class_10255) == 0) goto L46;
        goto L47;
          L46:
          L47:
        return 0;
    }
    
    static class_243 horizontalVelocity(class_746 class_746, double double) {
            // stack=8 locals=13 len=136
        f3 = class_746.method_36454();
        o4 = net/minecraft/class_243.method_1030(0.0f, f3);
        o5 = net/minecraft/class_243.method_1030(0.0f, f3 + 90.0);
        o6 = class_746.field_3913.field_54155;
        d7 = 0.0;
        d9 = 0.0;
        i11 = 0;
        if (o6.comp_3159() == 0) goto L83;
        d7 = d7 + o4.field_1352 / 20.0 * double;
        d9 = d9 + o4.field_1350 / 20.0 * double;
        i11 = 1;
          L83:
        if (o6.comp_3160() == 0) goto L126;
        d7 = d7 - o4.field_1352 / 20.0 * double;
        d9 = d9 - o4.field_1350 / 20.0 * double;
        i11 = 1;
          L126:
        i12 = 0;
        if (o6.comp_3162() == 0) goto L172;
        d7 = d7 + o5.field_1352 / 20.0 * double;
        d9 = d9 + o5.field_1350 / 20.0 * double;
        i12 = 1;
          L172:
        if (o6.comp_3161() == 0) goto L215;
        d7 = d7 - o5.field_1352 / 20.0 * double;
        d9 = d9 - o5.field_1350 / 20.0 * double;
        i12 = 1;
          L215:
        if (i11 == 0) goto L241;
        if (i12 == 0) goto L241;
        d7 = d7 * dev/sober/modules/entitycontrol/EntityControlVehicleHook.DIAGONAL;
        d9 = d9 * dev/sober/modules/entitycontrol/EntityControlVehicleHook.DIAGONAL;
          L241:
        new net/minecraft/class_243(d7, 0.0, d9);
        return new net/minecraft/class_243(d7, 0.0, d9);
    }
    
    static boolean isPhysicallyDown(class_304 class_304) {
            // stack=3 locals=4 len=45
        o1 = net/minecraft/class_310.method_1551();
        if (o1.field_1755 != null) goto L91;
        if (class_304.method_1415() != 0) goto L91;
        if (dev/sober/modules/entitycontrol/EntityControlVehicleHook.isFreecamActive() != 0) goto L91;
        o2 = net/fabricmc/fabric/api/client/keybinding/v1/KeyBindingHelper.getBoundKeyOf(class_304);
        o3 = o2.method_1442();
        if (o3 != net/minecraft/class_3675$class_307.field_1668) goto L53;
        return net/minecraft/class_3675.method_15987(o1.method_22683(), o2.method_1444());
          L53:
        if (o3 != net/minecraft/class_3675$class_307.field_1672) goto L86;
        if (org/lwjgl/glfw/GLFW.glfwGetMouseButton(o1.method_22683().method_4490(), o2.method_1444()) != 1) goto L82;
        goto L90;
          L82:
        goto L90;
          L86:
          L90:
        return class_304.method_1434();
          L91:
        return 0;
    }
    
    static boolean isOnAir(class_1297 class_1297) {
            // stack=8 locals=1 len=14
        return class_1297.method_73183().method_29546(class_1297.method_5829().method_1014(0.0625).method_1012(0.0, -0.55, 0.0)).allMatch([lambda: test()]);
    }
    
    private static boolean isFreecamActive() {
            // stack=1 locals=1 len=13
        o0 = ((dev/sober/modules/Freecam) dev/sober/module/ModuleRegistry.get(class dev/sober/modules/Freecam));
        if (o0 == null) goto L25;
        if (o0.isActive() == 0) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=6
        dev/sober/modules/entitycontrol/EntityControlVehicleHook.DIAGONAL = 1.0 / java/lang/Math.sqrt(2.0);
        return;
    }
}
