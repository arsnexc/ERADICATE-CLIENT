// === dev/sober/gui/TypedText   (dev/sober/gui/TypedText.class)
final class TypedText extends java/lang/Object {
    private static final float IN;
    private static final float OUT;
    private static final float RISE;
    private final List glyphs;
    private final List ghosts;
    private String value;
    private float caretX;
    private float placeholder;
    private long lastFrame;
    private long typedAt;
    
     void <init>() {
            // stack=3 locals=1 len=25
        super();
        new java/util/ArrayList();
        this.glyphs = new java/util/ArrayList();
        new java/util/ArrayList();
        this.ghosts = new java/util/ArrayList();
        this.value = '';
        this.caretX = nan;
        this.placeholder = 1.0f;
        this.lastFrame = java/lang/System.nanoTime();
        return;
    }
    
     void sync(String s, TypedText$Measure typedTextMeasure) {
            // stack=8 locals=9 len=154
        if (s.equals(this.value) != 0) goto L332;
        i3 = 0;
          L13:
        if (i3 >= this.value.length()) goto L54;
        if (i3 >= s.length()) goto L54;
        if (this.value.charAt(i3) != s.charAt(i3)) goto L54;
        i3 += 1;
        goto L13;
          L54:
        i4 = 0;
          L57:
        if (i4 >= this.value.length() - i3) goto L123;
        if (i4 >= s.length() - i3) goto L123;
        if (this.value.charAt(this.value.length() - 1 - i4) != s.charAt(s.length() - 1 - i4)) goto L123;
        i4 += 1;
        goto L57;
          L123:
        l5 = java/lang/System.nanoTime();
        i7 = i3;
          L131:
        if (i7 >= this.value.length() - i4) goto L199;
        new dev/sober/gui/TypedText$Ghost(java/lang/String.valueOf(this.value.charAt(i7)), typedTextMeasure.width(this.value.substring(0, i7)), l5);
        this.ghosts.add(new dev/sober/gui/TypedText$Ghost(java/lang/String.valueOf(this.value.charAt(i7)), typedTextMeasure.width(this.value.substring(0, i7)), l5));
        i7 += 1;
        goto L131;
          L199:
        new java/util/ArrayList(this.glyphs.subList(0, i3));
        i7 = new java/util/ArrayList(this.glyphs.subList(0, i3));
        i8 = i3;
          L222:
        if (i8 >= s.length() - i4) goto L266;
        new dev/sober/gui/TypedText$Glyph(java/lang/String.valueOf(s.charAt(i8)), l5);
        i7.add(new dev/sober/gui/TypedText$Glyph(java/lang/String.valueOf(s.charAt(i8)), l5));
        i8 += 1;
        goto L222;
          L266:
        i7.addAll(this.glyphs.subList(this.value.length() - i4, this.value.length()));
        this.glyphs.clear();
        this.glyphs.addAll(i7);
        this.value = s;
        this.typedAt = l5;
          L332:
        return;
    }
    
    private static int fade(int int, float float) {
            // stack=4 locals=2 len=8
        return dev/sober/gui/MenuKit.alpha(int, java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)));
    }
    
    private static float out(float float) {
            // stack=4 locals=1 len=20
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        return 1.0f - 1.0f - float * 1.0f - float * 1.0f - float;
    }
    
     void draw(class_332 class_332, float float, float float2, float float3, float float4, boolean boolean, String s, int int, int int2, int int3, float float5, TypedText$Measure typedTextMeasure, TypedText$Draw typedTextDraw) {
            // stack=8 locals=23 len=277
        l14 = java/lang/System.nanoTime();
        f16 = java/lang/Math.min(0.05999999865889549, (float) l14 - this.lastFrame / 1000000000.0);
        this.lastFrame = l14;
        f17 = typedTextMeasure.width(this.value);
        f18 = java/lang/Math.max(0.0f, f17 - float3);
        if (this.value.isEmpty() == 0) goto L72;
        goto L73;
          L72:
          L73:
        this.placeholder.placeholder = dev/sober/gui/MenuKit.approach(1.0f, 0.0f, 18.0, f16);
        if (Float.compare(this.placeholder, 0.009999999776482582) <= 0) goto L137;
        if (s == null) goto L137;
        if (s.isEmpty() != 0) goto L137;
        typedTextDraw.text(class_332, s, float + 1.0f - this.placeholder * 6.0, float2, dev/sober/gui/TypedText.fade(int2, this.placeholder));
          L137:
        i19 = 0;
          L140:
        if (i19 >= this.glyphs.size()) goto L259;
        o20 = ((dev/sober/gui/TypedText$Glyph) this.glyphs.get(i19));
        f21 = typedTextMeasure.width(this.value.substring(0, i19)) - f18;
        if (Float.compare(f21, -0.5) < 0) goto L253;
        f22 = dev/sober/gui/TypedText.out((float) l14 - o20.born() / 1000000000.0 / 0.1599999964237213);
        typedTextDraw.text(class_332, o20.value(), float + f21, float2 + 1.0f - f22 * 3.0, dev/sober/gui/TypedText.fade(int, f22));
          L253:
        i19 += 1;
        goto L140;
          L259:
        i19 = this.ghosts.size() - 1;
          L272:
        if (i19 < 0) goto L391;
        o20 = ((dev/sober/gui/TypedText$Ghost) this.ghosts.get(i19));
        f21 = (float) l14 - o20.died() / 1000000000.0 / 0.14000000059604645;
        if (Float.compare(f21, 1.0f) < 0) goto L332;
        this.ghosts.remove(i19);
        goto L385;
          L332:
        f22 = o20.x() - f18;
        if (Float.compare(f22, -0.5) < 0) goto L385;
        typedTextDraw.text(class_332, o20.value(), float + f22, float2 + f21 * 2.0f, dev/sober/gui/TypedText.fade(int, 1.0f - dev/sober/gui/TypedText.out(f21)));
          L385:
        i19 += 255;
        goto L272;
          L391:
        i19 = float + f17 - f18;
        if (java/lang/Float.isNaN(this.caretX) == 0) goto L416;
        goto L442;
          L416:
          L442:
        i19.caretX = this.caretX + i19 - this.caretX * 1.0f - (float) java/lang/Math.exp((double) (-f16) * 30.0);
        if (boolean == 0) goto L548;
        o20 = (float) l14 - this.typedAt / 1000000000.0;
        if (Float.compare(o20, 0.5) >= 0) goto L475;
        goto L499;
          L475:
          L499:
        f21 = 0.5 + 0.5 * (float) java/lang/Math.cos((double) o20 - 0.5 * 3.141592653589793 / 0.550000011920929);
        f22 = java/lang/Math.round(this.caretX + 0.5);
        class_332.method_25294(f22, java/lang/Math.round(float2 - 1.0f), f22 + 1, java/lang/Math.round(float2 + float4), dev/sober/gui/MenuKit.alpha(dev/sober/gui/TypedText.fade(int3, f21), float5));
          L548:
        return;
    }
}
