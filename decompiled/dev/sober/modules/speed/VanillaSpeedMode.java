// === dev/sober/modules/speed/VanillaSpeedMode   (dev/sober/modules/speed/VanillaSpeedMode.class)
final class VanillaSpeedMode extends dev/sober/modules/speed/SpeedMode {
    private static final double DIAGONAL;
    
     void <init>(Speed speed) {
            // stack=2 locals=2 len=4
        super(speed);
        return;
    }
    
     class_243 onMove(class_746 class_746, class_243 class_243) {
            // stack=8 locals=11 len=46
        o3 = dev/sober/modules/speed/VanillaSpeedMode.horizontalVelocity(class_746, this.settings.vanillaSpeed());
        d4 = o3.field_1352;
        d6 = o3.field_1350;
        o8 = class_746.method_6112(net/minecraft/class_1294.field_5904);
        if (o8 == null) goto L72;
        d9 = (double) o8.method_5578() + 1 * 0.205;
        d4 = d4 + d4 * d9;
        d6 = d6 + d6 * d9;
          L72:
        new net/minecraft/class_243(d4, class_243.field_1351, d6);
        return new net/minecraft/class_243(d4, class_243.field_1351, d6);
    }
    
    private static class_243 horizontalVelocity(class_746 class_746, double double) {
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
        d7 = d7 * dev/sober/modules/speed/VanillaSpeedMode.DIAGONAL;
        d9 = d9 * dev/sober/modules/speed/VanillaSpeedMode.DIAGONAL;
          L241:
        new net/minecraft/class_243(d7, 0.0, d9);
        return new net/minecraft/class_243(d7, 0.0, d9);
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=6
        dev/sober/modules/speed/VanillaSpeedMode.DIAGONAL = 1.0 / java/lang/Math.sqrt(2.0);
        return;
    }
}
