// === dev/sober/util/FoglessLines   (dev/sober/util/FoglessLines.class)
final class FoglessLines extends java/lang/Object {
    private static final double NEAR;
    private final class_243 eye;
    private final Vector3fc forward;
    private final double pixelPerDepth;
    private class_12179 lastFill;
    private int lastArgb;
    
    private void <init>(class_243 class_243, Vector3fc vector3fc, double double) {
            // stack=3 locals=5 len=12
        super();
        this.eye = class_243;
        this.forward = vector3fc;
        this.pixelPerDepth = double;
        return;
    }
    
    static FoglessLines forFrame(float float) {
            // stack=6 locals=2 len=14
        o1 = net/minecraft/class_310.method_1551().field_1773.method_19418();
        new dev/sober/util/FoglessLines(o1.method_71156(), o1.method_19335(), dev/sober/util/FoglessLines.pixelScale(float));
        return new dev/sober/util/FoglessLines(o1.method_71156(), o1.method_19335(), dev/sober/util/FoglessLines.pixelScale(float));
    }
    
    static double pixelScale(float float) {
            // stack=6 locals=4 len=30
        o1 = net/minecraft/class_310.method_1551();
        o2 = o1.field_1773.method_19418();
        f3 = ((dev/sober/mixin/GameRendererAccessor) o1.field_1773).sober$getFov(o2, float, 1);
        return 2.0 * java/lang/Math.tan(java/lang/Math.toRadians((double) f3) * 0.5) / (double) java/lang/Math.max(1, o1.method_22683().method_4506());
    }
    
    static FoglessLines forView(class_243 class_243, Vector3fc vector3fc, double double) {
            // stack=6 locals=4 len=7
        new dev/sober/util/FoglessLines(class_243, vector3fc, double);
        return new dev/sober/util/FoglessLines(class_243, vector3fc, double);
    }
    
     void line(class_243 class_243, class_243 class_2432, int int, float float) {
            // stack=15 locals=16 len=126
        if (dev/sober/util/MobilePerformance.active() == 0) goto L40;
        this.scalarLine(class_243.field_1352, class_243.field_1351, class_243.field_1350, class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, int, float);
        goto L251;
          L40:
        d5 = this.depth(class_243);
        d7 = this.depth(class_2432);
        if (Double.compare(d5, 0.05) >= 0) goto L72;
        if (Double.compare(d7, 0.05) < 0) goto L251;
          L72:
        if (Double.compare(d5, 0.05) >= 0) goto L107;
        class_243 = class_243.method_35590(class_2432, 0.05 - d5 / d7 - d5);
        d5 = 0.05;
        goto L139;
          L107:
        if (Double.compare(d7, 0.05) >= 0) goto L139;
        class_2432 = class_2432.method_35590(class_243, 0.05 - d7 / d5 - d7);
        d7 = 0.05;
          L139:
        o9 = class_243.method_1020(this.eye).method_1036(class_2432.method_1020(class_243));
        d10 = o9.method_1033();
        if (Double.compare(d10, 1e-09) < 0) goto L251;
        d12 = (double) float * 0.5 * this.pixelPerDepth / d10;
        o14 = o9.method_1021(d12 * d5);
        o15 = o9.method_1021(d12 * d7);
        net/minecraft/class_12180.method_75547(class_243.method_1019(o14), class_2432.method_1019(o15), class_2432.method_1020(o15), class_243.method_1020(o14), net/minecraft/class_12179.method_75539(int)).method_75533();
          L251:
        return;
    }
    
     void line(double double, double double2, double double3, double double4, double double5, double double6, int int, float float) {
            // stack=15 locals=15 len=30
        if (dev/sober/util/MobilePerformance.active() == 0) goto L27;
        this.scalarLine(double, double2, double3, double4, double5, double6, int, float);
        goto L59;
          L27:
        new net/minecraft/class_243(double, double2, double3);
        new net/minecraft/class_243(double4, double5, double6);
        this.line(new net/minecraft/class_243(double, double2, double3), new net/minecraft/class_243(double4, double5, double6), int, float);
          L59:
        return;
    }
    
    private void scalarLine(double double, double double2, double double3, double double4, double double5, double double6, int int, float float) {
            // stack=13 locals=57 len=260
        d15 = this.depth(double, double2, double3);
        d17 = this.depth(double4, double5, double6);
        if (Double.compare(d15, 0.05) >= 0) goto L40;
        if (Double.compare(d17, 0.05) < 0) goto L483;
          L40:
        if (Double.compare(d15, 0.05) >= 0) goto L100;
        d19 = 0.05 - d15 / d17 - d15;
        double = net/minecraft/class_3532.method_16436(d19, double, double4);
        double2 = net/minecraft/class_3532.method_16436(d19, double2, double5);
        double3 = net/minecraft/class_3532.method_16436(d19, double3, double6);
        d15 = 0.05;
        goto L159;
          L100:
        if (Double.compare(d17, 0.05) >= 0) goto L159;
        d19 = 0.05 - d17 / d15 - d17;
        double4 = net/minecraft/class_3532.method_16436(d19, double4, double);
        double5 = net/minecraft/class_3532.method_16436(d19, double5, double2);
        double6 = net/minecraft/class_3532.method_16436(d19, double6, double3);
        d17 = 0.05;
          L159:
        d19 = double - this.eye.field_1352;
        d21 = double2 - this.eye.field_1351;
        d23 = double3 - this.eye.field_1350;
        d25 = double4 - double;
        d27 = double5 - double2;
        d29 = double6 - double3;
        d31 = d21 * d29 - d23 * d27;
        d33 = d23 * d25 - d19 * d29;
        d35 = d19 * d27 - d21 * d25;
        d37 = java/lang/Math.sqrt(d31 * d31 + d33 * d33 + d35 * d35);
        if (Double.compare(d37, 1e-09) < 0) goto L483;
        d39 = (double) float * 0.5 * this.pixelPerDepth / d37;
        d41 = d39 * d15;
        d43 = d39 * d17;
        d45 = d31 * d41;
        d47 = d33 * d41;
        d49 = d35 * d41;
        d51 = d31 * d43;
        d53 = d33 * d43;
        d55 = d35 * d43;
        if (this.lastFill == null) goto L371;
        if (this.lastArgb == int) goto L386;
          L371:
        this.lastFill = net/minecraft/class_12179.method_75539(int);
        this.lastArgb = int;
          L386:
        new net/minecraft/class_243(double + d45, double2 + d47, double3 + d49);
        new net/minecraft/class_243(double4 + d51, double5 + d53, double6 + d55);
        new net/minecraft/class_243(double4 - d51, double5 - d53, double6 - d55);
        new net/minecraft/class_243(double - d45, double2 - d47, double3 - d49);
        net/minecraft/class_12180.method_75547(new net/minecraft/class_243(double + d45, double2 + d47, double3 + d49), new net/minecraft/class_243(double4 + d51, double5 + d53, double6 + d55), new net/minecraft/class_243(double4 - d51, double5 - d53, double6 - d55), new net/minecraft/class_243(double - d45, double2 - d47, double3 - d49), this.lastFill).method_75533();
          L483:
        return;
    }
    
     void box(class_238 class_238, int int, float float) {
            // stack=15 locals=21 len=268
        d4 = class_238.field_1323;
        d6 = class_238.field_1322;
        d8 = class_238.field_1321;
        d10 = class_238.field_1320;
        d12 = class_238.field_1325;
        d14 = class_238.field_1324;
        if (dev/sober/util/MobilePerformance.active() == 0) goto L218;
        i16 = 0;
          L45:
        if (i16 >= 2) goto L143;
        if (i16 != 0) goto L61;
        goto L63;
          L61:
          L63:
        d17 = d12;
        this.scalarLine(d4, d17, d8, d10, d17, d8, int, float);
        this.scalarLine(d10, d17, d8, d10, d17, d14, int, float);
        this.scalarLine(d10, d17, d14, d4, d17, d14, int, float);
        this.scalarLine(d4, d17, d14, d4, d17, d8, int, float);
        i16 += 1;
        goto L45;
          L143:
        this.scalarLine(d4, d6, d8, d4, d12, d8, int, float);
        this.scalarLine(d10, d6, d8, d10, d12, d8, int, float);
        this.scalarLine(d10, d6, d14, d10, d12, d14, int, float);
        this.scalarLine(d4, d6, d14, d4, d12, d14, int, float);
        goto L517;
          L218:
        new prim array[0] = d6;
        new prim array[1] = d12;
        i16 = new prim array;
        d17 = i16.length;
        i18 = 0;
          L241:
        if (i18 >= d17) goto L389;
        d19 = i16[i18];
        new net/minecraft/class_243(d4, d19, d8);
        new net/minecraft/class_243(d10, d19, d8);
        this.line(new net/minecraft/class_243(d4, d19, d8), new net/minecraft/class_243(d10, d19, d8), int, float);
        new net/minecraft/class_243(d10, d19, d8);
        new net/minecraft/class_243(d10, d19, d14);
        this.line(new net/minecraft/class_243(d10, d19, d8), new net/minecraft/class_243(d10, d19, d14), int, float);
        new net/minecraft/class_243(d10, d19, d14);
        new net/minecraft/class_243(d4, d19, d14);
        this.line(new net/minecraft/class_243(d10, d19, d14), new net/minecraft/class_243(d4, d19, d14), int, float);
        new net/minecraft/class_243(d4, d19, d14);
        new net/minecraft/class_243(d4, d19, d8);
        this.line(new net/minecraft/class_243(d4, d19, d14), new net/minecraft/class_243(d4, d19, d8), int, float);
        i18 += 1;
        goto L241;
          L389:
        new net/minecraft/class_243(d4, d6, d8);
        new net/minecraft/class_243(d4, d12, d8);
        this.line(new net/minecraft/class_243(d4, d6, d8), new net/minecraft/class_243(d4, d12, d8), int, float);
        new net/minecraft/class_243(d10, d6, d8);
        new net/minecraft/class_243(d10, d12, d8);
        this.line(new net/minecraft/class_243(d10, d6, d8), new net/minecraft/class_243(d10, d12, d8), int, float);
        new net/minecraft/class_243(d10, d6, d14);
        new net/minecraft/class_243(d10, d12, d14);
        this.line(new net/minecraft/class_243(d10, d6, d14), new net/minecraft/class_243(d10, d12, d14), int, float);
        new net/minecraft/class_243(d4, d6, d14);
        new net/minecraft/class_243(d4, d12, d14);
        this.line(new net/minecraft/class_243(d4, d6, d14), new net/minecraft/class_243(d4, d12, d14), int, float);
          L517:
        return;
    }
    
    private double depth(class_243 class_243) {
            // stack=6 locals=2 len=36
        return class_243.field_1352 - this.eye.field_1352 * (double) this.forward.x() + class_243.field_1351 - this.eye.field_1351 * (double) this.forward.y() + class_243.field_1350 - this.eye.field_1350 * (double) this.forward.z();
    }
    
    private double depth(double double, double double2, double double3) {
            // stack=6 locals=7 len=33
        return double - this.eye.field_1352 * (double) this.forward.x() + double2 - this.eye.field_1351 * (double) this.forward.y() + double3 - this.eye.field_1350 * (double) this.forward.z();
    }
}
