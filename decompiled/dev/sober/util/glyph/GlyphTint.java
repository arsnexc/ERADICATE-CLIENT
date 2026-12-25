// === dev/sober/util/glyph/GlyphTint   (dev/sober/util/glyph/GlyphTint.class)
final class GlyphTint extends java/lang/Object {
    static final String THEME;
    static final String MANUAL;
    private static final float WARM;
    private static final float COOL;
    private static final float COMPANION_TURN;
    private int primary;
    private int secondary;
    private int highlight;
    private int companion;
    private int dust;
    private int flash;
    private float hue;
    private float saturation;
    private float value;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     GlyphTint resolve(String s, int int, int int2, int int3) {
            // stack=6 locals=6 len=110
        i5 = 'Manual'.equals(s);
        if (i5 == 0) goto L18;
        goto L19;
          L18:
          L19:
        int2.primary = net/minecraft/class_9848.method_61334(int);
        this.split(this.primary);
        if (i5 == 0) goto L67;
        this.secondary = net/minecraft/class_9848.method_61334(int3);
        this.companion = dev/sober/util/glyph/GlyphTint.mix(this.primary, this.secondary, 0.5);
        goto L127;
          L67:
        this.secondary = dev/sober/util/glyph/GlyphTint.hsv(dev/sober/util/glyph/GlyphTint.toward(this.hue, 0.6666666865348816, 0.02500000037252903), this.saturation * 1.0499999523162842, this.value * 0.6600000262260437);
        this.companion = dev/sober/util/glyph/GlyphTint.hsv(this.hue + -0.09000000357627869, this.saturation * 0.8999999761581421, this.value * 0.9399999976158142);
          L127:
        this.highlight = dev/sober/util/glyph/GlyphTint.hsv(dev/sober/util/glyph/GlyphTint.toward(this.hue, 0.1666666716337204, 0.029999999329447746), this.saturation * 0.5, this.value + 1.0f - this.value * 0.8500000238418579);
        this.dust = dev/sober/util/glyph/GlyphTint.hsv(dev/sober/util/glyph/GlyphTint.toward(this.hue, 0.1666666716337204, 0.019999999552965164), this.saturation * 0.3400000035762787, 0.5 + this.value * 0.4000000059604645);
        this.flash = dev/sober/util/glyph/GlyphTint.mix(this.highlight, 1, 0.6000000238418579);
        return this;
    }
    
    private void split(int int) {
            // stack=4 locals=8 len=94
        i2 = net/minecraft/class_9848.method_61327(int);
        i3 = net/minecraft/class_9848.method_61329(int);
        i4 = net/minecraft/class_9848.method_61331(int);
        i5 = java/lang/Math.max(i2, java/lang/Math.max(i3, i4));
        i6 = java/lang/Math.min(i2, java/lang/Math.min(i3, i4));
        f7 = (float) i5 - i6;
        this.value = (float) i5 / 255.0;
        if (i5 != 0) goto L68;
        goto L74;
          L68:
          L74:
        0.0f.saturation = f7 / (float) i5;
        if (Float.compare(f7, 0.0f) != 0) goto L92;
        this.hue = 0.0f;
        goto L162;
          L92:
        if (i5 != i2) goto L119;
        this.hue = net/minecraft/class_3532.method_22450((float) i3 - i4 / f7 / 6.0);
        goto L162;
          L119:
        if (i5 != i3) goto L145;
        this.hue = 2.0f + (float) i4 - i2 / f7 / 6.0;
        goto L162;
          L145:
        this.hue = 4.0 + (float) i2 - i3 / f7 / 6.0;
          L162:
        return;
    }
    
    private static float toward(float float, float float2, float float3) {
            // stack=3 locals=4 len=25
        f3 = float2 - float;
        f3 = f3 - (float) net/minecraft/class_3532.method_15375(f3 + 0.5);
        if (Float.compare(java/lang/Math.abs(f3), float3) > 0) goto L28;
        goto L35;
          L28:
          L35:
        return float + java/lang/Math.copySign(float3, f3);
    }
    
    private static int hsv(float float, float float2, float float3) {
            // stack=5 locals=4 len=21
        f3 = net/minecraft/class_3532.method_22450(float);
        if (Float.compare(f3, 1.0f) < 0) goto L13;
        f3 = 0.0f;
          L13:
        return net/minecraft/class_3532.method_60599(f3, net/minecraft/class_3532.method_15363(float2, 0.0f, 1.0f), net/minecraft/class_3532.method_15363(float3, 0.0f, 1.0f), 255);
    }
    
     int primary() {
            // stack=1 locals=1 len=3
        return this.primary;
    }
    
     int secondary() {
            // stack=1 locals=1 len=3
        return this.secondary;
    }
    
     int highlight() {
            // stack=1 locals=1 len=3
        return this.highlight;
    }
    
     int companion() {
            // stack=1 locals=1 len=3
        return this.companion;
    }
    
     int dust() {
            // stack=1 locals=1 len=3
        return this.dust;
    }
    
     int flash() {
            // stack=1 locals=1 len=3
        return this.flash;
    }
    
    static int alpha(int int, float float) {
            // stack=3 locals=3 len=23
        if (Float.compare(float, 0.0f) > 0) goto L10;
        goto L15;
          L10:
          L15:
        f2 = java/lang/Math.min(1.0f, float);
        return (int) f2 * 255.0 + 0.5 << 24 | int & 16777215;
    }
    
    static int mix(int int, int int2, float float) {
            // stack=3 locals=3 len=9
        return net/minecraft/class_9848.method_61319(java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)), int, int2);
    }
    
    static int lift(int int, float float) {
            // stack=3 locals=2 len=6
        return dev/sober/util/glyph/GlyphTint.mix(net/minecraft/class_9848.method_61334(int), 1, float);
    }
}
