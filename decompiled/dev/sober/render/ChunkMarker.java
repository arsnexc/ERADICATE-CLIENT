// === dev/sober/render/ChunkMarker   (dev/sober/render/ChunkMarker.class)
final class ChunkMarker extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static double top(int int, int int2) {
            // stack=7 locals=6 len=46
        o2 = net/minecraft/class_310.method_1551();
        i3 = o2.field_1687.method_31607();
        i4 = 0;
          L15:
        if (i4 > 16) goto L83;
        i5 = 0;
          L25:
        if (i5 > 16) goto L77;
        i3 = java/lang/Math.max(i3, o2.field_1687.method_8624(net/minecraft/class_2902$class_2903.field_13203, int * 16 + java/lang/Math.min(15, i4), int2 * 16 + java/lang/Math.min(15, i5)));
        i5 += 4;
        goto L25;
          L77:
        i4 += 4;
        goto L15;
          L83:
        return (double) i3 + 0.25;
    }
    
    static void draw(Render3D render3D, int int, int int2, double double, int int3, float float, float float2) {
            // stack=8 locals=19 len=282
        o8 = net/minecraft/class_310.method_1551();
        if (o8.field_1687 == null) goto L29;
        if (o8.field_1687.method_2935().method_12123(int, int2) != 0) goto L30;
          L29:
        return;
          L30:
        f9 = (float) int * 16.0;
        f10 = (float) int2 * 16.0;
        f11 = f9 + 16.0;
        f12 = f10 + 16.0;
        f13 = (float) double;
        if (Float.compare(float, 0.003000000026077032) <= 0) goto L237;
        new prim array[0] = f9;
        new prim array[1] = f13;
        new prim array[2] = f10;
        new prim array[3] = f11;
        new prim array[4] = f13;
        new prim array[5] = f10;
        new prim array[6] = f11;
        new prim array[7] = f13;
        new prim array[8] = f12;
        new prim array[9] = f9;
        new prim array[10] = f13;
        new prim array[11] = f12;
        o14 = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 2;
        new prim array[3] = 3;
        o15 = new prim array;
        i16 = dev/sober/render/Glow.argb(int3, java/lang/Math.min(1.0f, float));
        new prim array[0] = i16;
        new prim array[1] = i16;
        new prim array[2] = i16;
        new prim array[3] = i16;
        o17 = new prim array;
        dev/sober/render/Glow.body = 1.0f;
        f18 = dev/sober/render/Glow.lightScale;
        dev/sober/render/Glow.lightScale = 0.3499999940395355;
        dev/sober/render/Glow.mesh(render3D, o14, o15, 1, o17, 1);
        dev/sober/render/Glow.lightScale = f18;
        dev/sober/render/Glow.body = 0.5;
          L237:
        if (Float.compare(float2, 0.003000000026077032) <= 0) goto L430;
        new prim array[0] = f9;
        new prim array[1] = f13;
        new prim array[2] = f10;
        new prim array[3] = f11;
        new prim array[4] = f13;
        new prim array[5] = f10;
        new prim array[6] = f11;
        new prim array[7] = f13;
        new prim array[8] = f10;
        new prim array[9] = f11;
        new prim array[10] = f13;
        new prim array[11] = f12;
        new prim array[12] = f11;
        new prim array[13] = f13;
        new prim array[14] = f12;
        new prim array[15] = f9;
        new prim array[16] = f13;
        new prim array[17] = f12;
        new prim array[18] = f9;
        new prim array[19] = f13;
        new prim array[20] = f12;
        new prim array[21] = f9;
        new prim array[22] = f13;
        new prim array[23] = f10;
        o14 = new prim array;
        new prim array[0] = float2;
        new prim array[1] = float2;
        new prim array[2] = float2;
        new prim array[3] = float2;
        o15 = new prim array;
        dev/sober/render/Glow.segments(render3D, o14, o15, 4, int3, 0.2199999988079071, 0.012000000104308128, 1);
          L430:
        return;
    }
}
