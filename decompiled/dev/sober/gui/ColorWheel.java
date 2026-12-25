// === dev/sober/gui/ColorWheel   (dev/sober/gui/ColorWheel.class)
final class ColorWheel extends java/lang/Object {
    private static final class_2960 TEXTURE;
    private static final int SIZE;
    private static boolean created;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static void ensureCreated() {
            // stack=5 locals=12 len=116
        if (dev/sober/gui/ColorWheel.created != 0) goto L207;
        dev/sober/gui/ColorWheel.created = 1;
        new net/minecraft/class_1011(256, 256, 0);
        o0 = new net/minecraft/class_1011(256, 256, 0);
        f1 = 128.0;
        f2 = 126.0;
        i3 = 0;
          L33:
        if (i3 >= 256) goto L200;
        i4 = 0;
          L43:
        if (i4 >= 256) goto L194;
        f5 = (float) i3 + 0.5 - f1;
        f6 = (float) i4 + 0.5 - f1;
        f7 = (float) java/lang/Math.sqrt((double) f5 * f5 + f6 * f6);
        if (Float.compare(f7, f2 + 1.5) <= 0) goto L109;
        o0.method_61941(i3, i4, 0);
        goto L188;
          L109:
        f8 = (float) java/lang/Math.atan2((double) f6, (double) f5) / 6.283185307179586 + 1.0 % 1.0;
        f9 = java/lang/Math.min(1.0f, f7 / f2);
        f10 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f2 + 1.5 - f7 / 2.0f));
        o11 = dev/sober/render/Color.fromHsv(f8, f9, 1.0f, java/lang/Math.round(255.0 * f10));
        o0.method_61941(i3, i4, o11.packed());
          L188:
        i4 += 1;
        goto L43;
          L194:
        i3 += 1;
        goto L33;
          L200:
        dev/sober/gui/Smooth.register(dev/sober/gui/ColorWheel.TEXTURE, o0);
          L207:
        return;
    }
    
    static void draw(class_332 class_332, int int, int int2, int int3, float float, float float2) {
            // stack=14 locals=8 len=41
        dev/sober/gui/ColorWheel.ensureCreated();
        i6 = java/lang/Math.round(255.0 * java/lang/Math.max(0.15000000596046448, float));
        i7 = java/lang/Math.round(255.0 * float2) << 24 | i6 << 16 | i6 << 8 | i6;
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/ColorWheel.TEXTURE, int, int2, 0.0f, 0.0f, int3, int3, 256, 256, 256, 256, i7);
        return;
    }
    
    static float[] pick(double double, double double2, int int, int int2, int int3) {
            // stack=8 locals=17 len=57
        d7 = (double) int3 / 2.0;
        d9 = double - (double) int + d7;
        d11 = double2 - (double) int2 + d7;
        d13 = java/lang/Math.min(d7, java/lang/Math.sqrt(d9 * d9 + d11 * d11));
        f15 = (float) java/lang/Math.atan2(d11, d9) / 6.283185307179586 + 1.0 % 1.0;
        f16 = (float) d13 / d7;
        new prim array[0] = f15;
        new prim array[1] = f16;
        return new prim array;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        dev/sober/gui/ColorWheel.TEXTURE = net/minecraft/class_2960.method_60655('sober', 'dynamic/color_wheel');
        return;
    }
}
