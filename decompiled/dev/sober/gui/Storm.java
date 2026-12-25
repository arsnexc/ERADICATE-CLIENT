// === dev/sober/gui/Storm   (dev/sober/gui/Storm.class)
final class Storm extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void draw(class_332 class_332, int int, int int2, int int3, int int4, float float, double double) {
            // stack=9 locals=17 len=292
        f8 = java/lang/Math.min((float) int3 / 672.0, (float) int4 / 314.0);
        d9 = double % 3.7;
        if (Double.compare(d9, 1.45) >= 0) goto L325;
        f11 = (float) d9 / 1.45;
        f12 = float * (float) java/lang/Math.sin((double) f11 * 3.141592653589793);
        f13 = (float) int + (float) int3 * 0.8600000143051147 - 0.41999998688697815 * f11;
        f14 = (float) int2 + (float) int4 * 0.10499999672174454 + 0.18000000715255737 * f11;
        i15 = 0;
          L94:
        if (i15 >= 14) goto L283;
        f16 = (float) i15 / 14.0;
        new prim array[0] = f13 + (float) i15 * 4 * f8;
        new prim array[1] = f14 - (float) i15 * 1.600000023841858 * f8;
        new prim array[2] = f13 + (float) i15 + 1 * 4 * f8;
        new prim array[3] = f14 - (float) i15 + 1 * 1.600000023841858 * f8;
        new prim array[4] = f13 + (float) i15 + 1 * 4 * f8;
        new prim array[5] = f14 - (float) i15 + 1 * 1.600000023841858 * f8 + f8 * 1.0f - f16;
        new prim array[6] = f13 + (float) i15 * 4 * f8;
        new prim array[7] = f14 - (float) i15 * 1.600000023841858 * f8 + f8 * 1.0f - f16;
        dev/sober/gui/Smooth.polygon(8, new prim array, dev/sober/gui/Silver.white(180.0 * f12 * 1.0f - f16 * 1.0f - f16));
        i15 += 1;
        goto L94;
          L283:
        dev/sober/gui/Smooth.softDot(class_332, f13, f14, 5.0 * f8, dev/sober/gui/Silver.white(100.0 * f12));
        dev/sober/gui/Smooth.softDot(class_332, f13, f14, 1.7000000476837158 * f8, dev/sober/gui/Silver.white(245.0 * f12));
          L325:
        f11 = double + 4.8 % 7.6;
        if (Double.compare(f11, 0.85) <= 0) goto L347;
        return;
          L347:
        f13 = float * (float) java/lang/Math.min(1.0, f11 * 22.0) * java/lang/Math.pow(1.0 - f11 / 0.85, 2.0);
        f14 = (int) double + 4.8 / 7.6;
        if (f14 % 2 != 0) goto L407;
        goto L409;
          L407:
          L409:
        i15 = (float) int3 + 0.8220000267028809 * 0.5400000214576721;
        f16 = (float) int2 + (float) int4 * 0.054999999701976776;
        dev/sober/gui/Smooth.softDot(class_332, i15, f16, 15.0 * f8, dev/sober/gui/Silver.white(38.0 * f13));
        dev/sober/gui/Storm.bolt(class_332, i15, f16, f8, f13, f14, 16, -1.2000000476837158);
        return;
    }
    
    static void bolt(class_332 class_332, float float, float float2, float float3, float float4, int int, int int2, float float5) {
            // stack=10 locals=14 len=145
        i8 = 0;
          L3:
        if (i8 >= int2) goto L232;
        f9 = float + float3 * float5 + 3.5999999046325684 * (float) java/lang/Math.sin((double) i8 * 14.65 + (double) int * 5.1);
        f10 = float2 + float3 * 3.200000047683716;
        f11 = 1.0f - (float) i8 / (float) int2;
        i12 = 1;
          L63:
        if (i12 > 2) goto L177;
        f13 = float3 * 0.2199999988079071 + 0.3799999952316284 * f11 * (float) i12 * (float) i12;
        new prim array[0] = float - f13;
        new prim array[1] = float2;
        new prim array[2] = float + f13;
        new prim array[3] = float2;
        new prim array[4] = f9 + f13;
        new prim array[5] = f10;
        new prim array[6] = f9 - f13;
        new prim array[7] = f10;
        if (i12 != 1) goto L161;
        goto L163;
          L161:
          L163:
        dev/sober/gui/Smooth.polygon(new prim array, float4 * f11, dev/sober/gui/Silver.white(160 * (float) 24));
        i12 += 1;
        goto L63;
          L177:
        if (int2 != 16) goto L220;
        if (i8 == 3) goto L197;
        if (i8 != 8) goto L220;
          L197:
        dev/sober/gui/Storm.bolt(class_332, f9, f10, float3, float4 * 0.6499999761581421, int + i8, 6, 3.0);
          L220:
        float = f9;
        float2 = f10;
        i8 += 1;
        goto L3;
          L232:
        return;
    }
}
