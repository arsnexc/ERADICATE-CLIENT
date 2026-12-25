// === dev/sober/render/Color   (dev/sober/render/Color.class)
final class Color extends java/lang/Record {
    private final int r;
    private final int g;
    private final int b;
    private final int a;
    static final Color WHITE;
    
     void <init>(int int, int int2, int int3, int int4) {
            // stack=2 locals=5 len=15
        super();
        this.r = int;
        this.g = int2;
        this.b = int3;
        this.a = int4;
        return;
    }
    
     Color withAlpha(int int) {
            // stack=8 locals=2 len=15
        new dev/sober/render/Color(this.r, this.g, this.b, java/lang/Math.max(0, java/lang/Math.min(255, int)));
        return new dev/sober/render/Color(this.r, this.g, this.b, java/lang/Math.max(0, java/lang/Math.min(255, int)));
    }
    
     Color scaleAlpha(double double) {
            // stack=9 locals=3 len=13
        return this.withAlpha((int) (double) this.a * java/lang/Math.max(0.0, java/lang/Math.min(1.0, double)));
    }
    
     Color lerp(Color color, double double) {
            // stack=11 locals=4 len=56
        new dev/sober/render/Color((int) (double) this.r + (double) color.r - this.r * double, (int) (double) this.g + (double) color.g - this.g * double, (int) (double) this.b + (double) color.b - this.b * double, (int) (double) this.a + (double) color.a - this.a * double);
        return new dev/sober/render/Color((int) (double) this.r + (double) color.r - this.r * double, (int) (double) this.g + (double) color.g - this.g * double, (int) (double) this.b + (double) color.b - this.b * double, (int) (double) this.a + (double) color.a - this.a * double);
    }
    
     int packed() {
            // stack=3 locals=1 len=26
        return this.a & 255 << 24 | this.r & 255 << 16 | this.g & 255 << 8 | this.b & 255;
    }
    
    static Color fromPacked(int int) {
            // stack=7 locals=1 len=20
        new dev/sober/render/Color(int >> 16 & 255, int >> 8 & 255, int & 255, int >>> 24);
        return new dev/sober/render/Color(int >> 16 & 255, int >> 8 & 255, int & 255, int >>> 24);
    }
    
     Color scaleRgb(double double) {
            // stack=8 locals=3 len=24
        new dev/sober/render/Color(dev/sober/render/Color.clamp((double) this.r * double), dev/sober/render/Color.clamp((double) this.g * double), dev/sober/render/Color.clamp((double) this.b * double), this.a);
        return new dev/sober/render/Color(dev/sober/render/Color.clamp((double) this.r * double), dev/sober/render/Color.clamp((double) this.g * double), dev/sober/render/Color.clamp((double) this.b * double), this.a);
    }
    
     float[] toHsv() {
            // stack=4 locals=9 len=112
        f1 = (float) this.r / 255.0;
        f2 = (float) this.g / 255.0;
        f3 = (float) this.b / 255.0;
        f4 = java/lang/Math.max(f1, java/lang/Math.max(f2, f3));
        f5 = java/lang/Math.min(f1, java/lang/Math.min(f2, f3));
        f6 = f4 - f5;
        if (Float.compare(f6, 0.0f) != 0) goto L69;
        f7 = 0.0f;
        goto L121;
          L69:
        if (Float.compare(f4, f1) != 0) goto L90;
        f7 = f2 - f3 / f6 % 6.0;
        goto L121;
          L90:
        if (Float.compare(f4, f2) != 0) goto L110;
        f7 = f3 - f1 / f6 + 2.0f;
        goto L121;
          L110:
        f7 = f1 - f2 / f6 + 4.0;
          L121:
        f7 = f7 / 6.0;
        if (Float.compare(f7, 0.0f) >= 0) goto L141;
        f7 = f7 + 1.0f;
          L141:
        if (Float.compare(f4, 0.0f) != 0) goto L152;
        goto L157;
          L152:
          L157:
        f8 = f6 / f4;
        new prim array[0] = f7;
        new prim array[1] = f8;
        new prim array[2] = f4;
        return new prim array;
    }
    
    static Color fromHsv(float float, float float2, float float3, int int) {
            // stack=6 locals=15 len=117
        f4 = float - (float) java/lang/Math.floor((double) float) * 6.0;
        f5 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float2));
        f6 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float3));
        i7 = (int) java/lang/Math.floor((double) f4);
        f8 = f4 - (float) i7;
        f9 = f6 * 1.0f - f5;
        f10 = f6 * 1.0f - f5 * f8;
        f11 = f6 * 1.0f - f5 * 1.0f - f8;
        switch (i7 % 6) {
          // (switch bodies unparsed)
        }
          L128:
        f12 = f6;
        f13 = f11;
        f14 = f9;
        goto L215;
          L143:
        f12 = f10;
        f13 = f6;
        f14 = f9;
        goto L215;
          L158:
        f12 = f9;
        f13 = f6;
        f14 = f11;
        goto L215;
          L173:
        f12 = f9;
        f13 = f10;
        f14 = f6;
        goto L215;
          L188:
        f12 = f11;
        f13 = f9;
        f14 = f6;
        goto L215;
          L203:
        f12 = f6;
        f13 = f9;
        f14 = f10;
          L215:
        new dev/sober/render/Color(java/lang/Math.round(f12 * 255.0), java/lang/Math.round(f13 * 255.0), java/lang/Math.round(f14 * 255.0), int);
        return new dev/sober/render/Color(java/lang/Math.round(f12 * 255.0), java/lang/Math.round(f13 * 255.0), java/lang/Math.round(f14 * 255.0), int);
    }
    
    static Color rainbow(double double, double double2, float float, float float2, int int) {
            // stack=4 locals=9 len=19
        d7 = (double) java/lang/System.currentTimeMillis() / 1000.0 * double2 + double;
        return dev/sober/render/Color.fromHsv((float) d7 - java/lang/Math.floor(d7), float, float2, int);
    }
    
    private static int clamp(double double) {
            // stack=6 locals=2 len=7
        return (int) java/lang/Math.max(0.0, java/lang/Math.min(255.0, double));
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     int r() {
            // stack=1 locals=1 len=3
        return this.r;
    }
    
     int g() {
            // stack=1 locals=1 len=3
        return this.g;
    }
    
     int b() {
            // stack=1 locals=1 len=3
        return this.b;
    }
    
     int a() {
            // stack=1 locals=1 len=3
        return this.a;
    }
    
    static void <clinit>() {
            // stack=6 locals=0 len=9
        new dev/sober/render/Color(255, 255, 255, 255);
        dev/sober/render/Color.WHITE = new dev/sober/render/Color(255, 255, 255, 255);
        return;
    }
}
