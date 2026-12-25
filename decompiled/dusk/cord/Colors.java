// === dusk/cord/Colors   (dusk/cord/Colors.class)
final class Colors extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int a(int int) {
            // stack=2 locals=1 len=4
        return int >>> 24;
    }
    
    static int r(int int) {
            // stack=2 locals=1 len=6
        return int >> 16 & 255;
    }
    
    static int g(int int) {
            // stack=2 locals=1 len=6
        return int >> 8 & 255;
    }
    
    static int b(int int) {
            // stack=2 locals=1 len=4
        return int & 255;
    }
    
    static int argb(int int, int int2, int int3, int int4) {
            // stack=3 locals=4 len=18
        return dusk/cord/Colors.clamp255(int) << 24 | dusk/cord/Colors.clamp255(int2) << 16 | dusk/cord/Colors.clamp255(int3) << 8 | dusk/cord/Colors.clamp255(int4);
    }
    
    static int withAlpha(int int, int int2) {
            // stack=3 locals=2 len=9
        return dusk/cord/Colors.clamp255(int2) << 24 | int & 16777215;
    }
    
    static int withAlpha(int int, float float) {
            // stack=3 locals=2 len=7
        return dusk/cord/Colors.withAlpha(int, java/lang/Math.round(float * 255.0));
    }
    
    static int lerp(int int, int int2, float float) {
            // stack=6 locals=3 len=60
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        return dusk/cord/Colors.argb(java/lang/Math.round((float) dusk/cord/Colors.a(int) + (float) dusk/cord/Colors.a(int2) - dusk/cord/Colors.a(int) * float), java/lang/Math.round((float) dusk/cord/Colors.r(int) + (float) dusk/cord/Colors.r(int2) - dusk/cord/Colors.r(int) * float), java/lang/Math.round((float) dusk/cord/Colors.g(int) + (float) dusk/cord/Colors.g(int2) - dusk/cord/Colors.g(int) * float), java/lang/Math.round((float) dusk/cord/Colors.b(int) + (float) dusk/cord/Colors.b(int2) - dusk/cord/Colors.b(int) * float));
    }
    
    static int scale(int int, float float) {
            // stack=5 locals=2 len=22
        return dusk/cord/Colors.argb(dusk/cord/Colors.a(int), java/lang/Math.round((float) dusk/cord/Colors.r(int) * float), java/lang/Math.round((float) dusk/cord/Colors.g(int) * float), java/lang/Math.round((float) dusk/cord/Colors.b(int) * float));
    }
    
    static float luma(int int) {
            // stack=3 locals=1 len=20
        return 0.2125999927520752 * (float) dusk/cord/Colors.r(int) + 0.7152000069618225 * (float) dusk/cord/Colors.g(int) + 0.0722000002861023 * (float) dusk/cord/Colors.b(int) / 255.0;
    }
    
    static int hsv(float float, float float2, float float3) {
            // stack=5 locals=9 len=111
        float = float % 360.0 + 360.0 % 360.0;
        f3 = float3 * float2;
        f4 = f3 * 1.0f - java/lang/Math.abs(float / 60.0 % 2.0f - 1.0f);
        f5 = float3 - f3;
        if (Float.compare(float, 60.0) >= 0) goto L57;
        f6 = f3;
        f7 = f4;
        f8 = 0.0f;
        goto L147;
          L57:
        if (Float.compare(float, 120.0) >= 0) goto L77;
        f6 = f4;
        f7 = f3;
        f8 = 0.0f;
        goto L147;
          L77:
        if (Float.compare(float, 180.0) >= 0) goto L97;
        f6 = 0.0f;
        f7 = f3;
        f8 = f4;
        goto L147;
          L97:
        if (Float.compare(float, 240.0) >= 0) goto L117;
        f6 = 0.0f;
        f7 = f4;
        f8 = f3;
        goto L147;
          L117:
        if (Float.compare(float, 300.0) >= 0) goto L137;
        f6 = f4;
        f7 = 0.0f;
        f8 = f3;
        goto L147;
          L137:
        f6 = f3;
        f7 = 0.0f;
        f8 = f4;
          L147:
        return dusk/cord/Colors.argb(255, java/lang/Math.round(f6 + f5 * 255.0), java/lang/Math.round(f7 + f5 * 255.0), java/lang/Math.round(f8 + f5 * 255.0));
    }
    
    static int shiftHue(int int, float float) {
            // stack=3 locals=10 len=107
        if (Float.compare(float, 0.0f) != 0) goto L8;
        return int;
          L8:
        f2 = (float) dusk/cord/Colors.r(int) / 255.0;
        f3 = (float) dusk/cord/Colors.g(int) / 255.0;
        f4 = (float) dusk/cord/Colors.b(int) / 255.0;
        f5 = java/lang/Math.max(f2, java/lang/Math.max(f3, f4));
        f6 = java/lang/Math.min(f2, java/lang/Math.min(f3, f4));
        f7 = f5 - f6;
        if (Float.compare(f7, 0.0f) != 0) goto L80;
        f8 = 0.0f;
        goto L143;
          L80:
        if (Float.compare(f5, f2) != 0) goto L105;
        f8 = 60.0 * f3 - f4 / f7 % 6.0;
        goto L143;
          L105:
        if (Float.compare(f5, f3) != 0) goto L129;
        f8 = 60.0 * f4 - f2 / f7 + 2.0f;
        goto L143;
          L129:
        f8 = 60.0 * f2 - f3 / f7 + 4.0;
          L143:
        if (Float.compare(f5, 0.0f) != 0) goto L154;
        goto L159;
          L154:
          L159:
        f9 = f7 / f5;
        return dusk/cord/Colors.withAlpha(dusk/cord/Colors.hsv(f8 + float, f9, f5), dusk/cord/Colors.a(int));
    }
    
    private static int clamp255(int int) {
            // stack=2 locals=1 len=8
        if (int >= 0) goto L8;
        goto L15;
          L8:
          L15:
        return java/lang/Math.min(255, int);
    }
}
