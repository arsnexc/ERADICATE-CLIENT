// === dev/sober/gui/OverlayCanvas   (dev/sober/gui/OverlayCanvas.class)
final class OverlayCanvas extends java/lang/Object {
    private static final float FONT_PX;
    private static long lastFrame;
    private static float deltaTime;
    private final class_332 context;
    
    private void <init>(class_332 class_332) {
            // stack=2 locals=2 len=6
        super();
        this.context = class_332;
        return;
    }
    
    static void renderProviders(class_332 class_332) {
            // stack=5 locals=14 len=107
        o1 = net/minecraft/class_310.method_1551();
        l2 = java/lang/System.nanoTime();
        // lcmp dev/sober/gui/OverlayCanvas.lastFrame <=> 0L
        if (cmp != 0) goto L20;
        goto L34;
          L20:
          L34:
        dev/sober/gui/OverlayCanvas.deltaTime = java/lang/Math.min(0.10000000149011612, (float) l2 - dev/sober/gui/OverlayCanvas.lastFrame / 1000000000.0);
        dev/sober/gui/OverlayCanvas.lastFrame = l2;
        f4 = (float) o1.method_22683().method_4489();
        f5 = (float) o1.method_22683().method_4506();
        f6 = (float) 1.0 / (double) o1.method_22683().method_4495();
        o7 = null;
        o8 = dev/sober/SoberClient.MODULES.all().iterator();
          L90:
        if (o8.hasNext() == 0) goto L238;
        o9 = ((dev/sober/module/Module) o8.next());
        if ((o9 instanceof dev/sober/module/HudOverlayProvider) == 0) goto L235;
        o10 = ((dev/sober/module/HudOverlayProvider) o9);
        if (o10.isHudOverlayEnabled() == 0) goto L235;
        if (o7 != null) goto L152;
        new dev/sober/gui/OverlayCanvas(class_332);
        o7 = new dev/sober/gui/OverlayCanvas(class_332);
          L152:
        o11 = class_332.method_51448();
        o11.pushMatrix();
        o11.scale(f6, f6);
        o10.renderHudOverlay(o7, f4, f5);
        o11.popMatrix();
        goto L235;
        o12 = 0.0f;
        dev/sober/SoberClient.LOG.debug('Overlay of {} failed', o9.name, o12);
        o11.popMatrix();
        goto L235;
        o13 = <stack-empty>;
        o11.popMatrix();
        throw o13;
          L235:
        goto L90;
          L238:
        return;
    }
    
    static float deltaTime() {
            // stack=1 locals=0 len=2
        return dev/sober/gui/OverlayCanvas.deltaTime;
    }
    
    static int argb(int int) {
            // stack=3 locals=1 len=16
        return int & -16711936 | int >> 16 & 255 | int & 255 << 16;
    }
    
     class_332 context() {
            // stack=1 locals=1 len=3
        return this.context;
    }
    
    static OverlayCanvas of(class_332 class_332) {
            // stack=3 locals=1 len=5
        new dev/sober/gui/OverlayCanvas(class_332);
        return new dev/sober/gui/OverlayCanvas(class_332);
    }
    
     void addImage(class_2960 class_2960, float float, float float2, float float3, float float4, int int) {
            // stack=14 locals=11 len=44
        i7 = java/lang/Math.round(java/lang/Math.min(float, float3));
        i8 = java/lang/Math.round(java/lang/Math.min(float2, float4));
        i9 = java/lang/Math.max(1, java/lang/Math.round(java/lang/Math.abs(float3 - float)));
        i10 = java/lang/Math.max(1, java/lang/Math.round(java/lang/Math.abs(float4 - float2)));
        this.context.method_25293(net/minecraft/class_10799.field_56883, class_2960, i7, i8, 0.0f, 0.0f, i9, i10, i9, i10, i9, i10, dev/sober/gui/OverlayCanvas.argb(int));
        return;
    }
    
     void pushClipRect(float float, float float2, float float3, float float4, boolean boolean) {
            // stack=8 locals=10 len=45
        i6 = (int) java/lang/Math.floor((double) float);
        i7 = (int) java/lang/Math.floor((double) float2);
        i8 = java/lang/Math.max(i6, (int) java/lang/Math.ceil((double) float3));
        i9 = java/lang/Math.max(i7, (int) java/lang/Math.ceil((double) float4));
        new net/minecraft/class_8030(i6, i7, i8 - i6, i9 - i7);
        this.context.field_44659.method_49700(new net/minecraft/class_8030(i6, i7, i8 - i6, i9 - i7).method_65185(this.context.method_51448()));
        return;
    }
    
     void popClipRect() {
            // stack=1 locals=1 len=6
        this.context.field_44659.method_49699();
        return;
    }
    
     void addRectFilled(float float, float float2, float float3, float float4, int int) {
            // stack=7 locals=6 len=9
        this.addRectFilled(float, float2, float3, float4, int, 0.0f);
        return;
    }
    
     void addRectFilled(float float, float float2, float float3, float float4, int int, float float5) {
            // stack=7 locals=11 len=42
        i7 = java/lang/Math.round(java/lang/Math.min(float, float3));
        i8 = java/lang/Math.round(java/lang/Math.min(float2, float4));
        i9 = java/lang/Math.round(java/lang/Math.max(float, float3));
        i10 = java/lang/Math.round(java/lang/Math.max(float2, float4));
        if (i9 <= i7) goto L87;
        if (i10 <= i8) goto L87;
        dev/sober/gui/Smooth.rect(this.context, i7, i8, i9 - i7, i10 - i8, java/lang/Math.round(float5), dev/sober/gui/OverlayCanvas.argb(int));
          L87:
        return;
    }
    
     void addRectFilled(float float, float float2, float float3, float float4, int int, float float5, int int2) {
            // stack=7 locals=8 len=9
        this.addRectFilled(float, float2, float3, float4, int, float5);
        return;
    }
    
     void addRect(float float, float float2, float float3, float float4, int int) {
            // stack=9 locals=6 len=11
        this.addRect(float, float2, float3, float4, int, 0.0f, 0, 1.0f);
        return;
    }
    
     void addRect(float float, float float2, float float3, float float4, int int, float float5) {
            // stack=9 locals=7 len=11
        this.addRect(float, float2, float3, float4, int, float5, 0, 1.0f);
        return;
    }
    
     void addRect(float float, float float2, float float3, float float4, int int, float float5, int int2, float float6) {
            // stack=6 locals=10 len=49
        f9 = java/lang/Math.max(1.0f, float6);
        this.addRectFilled(float, float2, float3, float2 + f9, int);
        this.addRectFilled(float, float4 - f9, float3, float4, int);
        this.addRectFilled(float, float2 + f9, float + f9, float4 - f9, int);
        this.addRectFilled(float3 - f9, float2 + f9, float3, float4 - f9, int);
        return;
    }
    
     void addRectFilledMultiColor(float float, float float2, float float3, float float4, int int, int int2, int int3, int int4) {
            // stack=9 locals=18 len=110
        i9 = java/lang/Math.round(java/lang/Math.min(float, float3));
        i10 = java/lang/Math.round(java/lang/Math.min(float2, float4));
        i11 = java/lang/Math.round(java/lang/Math.max(float, float3));
        i12 = java/lang/Math.round(java/lang/Math.max(float2, float4));
        if (i11 <= i9) goto L223;
        if (i12 <= i10) goto L223;
        if (int != int2) goto L98;
        if (int4 != int3) goto L98;
        this.context.method_25296(i9, i10, i11, i12, dev/sober/gui/OverlayCanvas.argb(int), dev/sober/gui/OverlayCanvas.argb(int4));
        goto L223;
          L98:
        i13 = java/lang/Math.max(1, java/lang/Math.min(96, i11 - i9));
        i14 = 0;
          L117:
        if (i14 >= i13) goto L223;
        f15 = (float) i14 + 0.5 / (float) i13;
        i16 = i9 + i11 - i9 * i14 / i13;
        i17 = i9 + i11 - i9 * i14 + 1 / i13;
        if (i17 <= i16) goto L217;
        this.context.method_25296(i16, i10, i17, i12, dev/sober/gui/OverlayCanvas.argb(dev/sober/gui/OverlayCanvas.mix(int, int2, f15)), dev/sober/gui/OverlayCanvas.argb(dev/sober/gui/OverlayCanvas.mix(int4, int3, f15)));
          L217:
        i14 += 1;
        goto L117;
          L223:
        return;
    }
    
     void addLine(float float, float float2, float float3, float float4, int int) {
            // stack=7 locals=6 len=9
        this.addLine(float, float2, float3, float4, int, 1.0f);
        return;
    }
    
     void addLine(float float, float float2, float float3, float float4, int int, float float5) {
            // stack=7 locals=13 len=97
        f7 = float3 - float;
        f8 = float4 - float2;
        f9 = (float) java/lang/Math.sqrt((double) f7 * f7 + f8 * f8);
        if (Float.compare(f9, 0.0010000000474974513) < 0) goto L146;
        f10 = java/lang/Math.max(0.5, float5 * 0.5);
        f11 = (-f8) / f9 * f10;
        f12 = f7 / f9 * f10;
        new prim array[0] = float + f11;
        new prim array[1] = float2 + f12;
        new prim array[2] = float3 + f11;
        new prim array[3] = float4 + f12;
        new prim array[4] = float3 - f11;
        new prim array[5] = float4 - f12;
        new prim array[6] = float - f11;
        new prim array[7] = float2 - f12;
        dev/sober/gui/OverlayCanvas.argb(int).fillPolygon(8, new prim array);
          L146:
        return;
    }
    
     void addTriangleFilled(float float, float float2, float float3, float float4, float float5, float float6, int int) {
            // stack=6 locals=8 len=31
        new prim array[0] = float;
        new prim array[1] = float2;
        new prim array[2] = float3;
        new prim array[3] = float4;
        new prim array[4] = float5;
        new prim array[5] = float6;
        dev/sober/gui/OverlayCanvas.argb(int).fillPolygon(6, new prim array);
        return;
    }
    
     void addTriangle(float float, float float2, float float3, float float4, float float5, float float6, int int, float float7) {
            // stack=7 locals=9 len=25
        this.addLine(float, float2, float3, float4, int, float7);
        this.addLine(float3, float4, float5, float6, int, float7);
        this.addLine(float5, float6, float, float2, int, float7);
        return;
    }
    
     void addCircleFilled(float float, float float2, float float3, int int) {
            // stack=5 locals=6 len=16
        i5 = java/lang/Math.max(1, java/lang/Math.round(float3));
        dev/sober/gui/Smooth.circle(this.context, java/lang/Math.round(float), java/lang/Math.round(float2), i5, dev/sober/gui/OverlayCanvas.argb(int));
        return;
    }
    
     void addCircleFilled(float float, float float2, float float3, int int, int int2) {
            // stack=5 locals=6 len=7
        this.addCircleFilled(float, float2, float3, int);
        return;
    }
    
     void addCircle(float float, float float2, float float3, int int, int int2, float float4) {
            // stack=7 locals=13 len=62
        i7 = java/lang/Math.max(12, int2);
        i8 = 0;
          L12:
        if (i8 >= i7) goto L101;
        d9 = 6.283185307179586 * (double) i8 / (double) i7;
        d11 = 6.283185307179586 * (double) i8 + 1 / (double) i7;
        this.addLine(float + (float) java/lang/Math.cos(d9) * float3, float2 + (float) java/lang/Math.sin(d9) * float3, float + (float) java/lang/Math.cos(d11) * float3, float2 + (float) java/lang/Math.sin(d11) * float3, int, float4);
        i8 += 1;
        goto L12;
          L101:
        return;
    }
    
     void addText(float float, float float2, int int, String s) {
            // stack=7 locals=5 len=9
        this.addText(13.0, float, float2, int, s, 1);
        return;
    }
    
     void addText(float float, float float2, float float3, int int, String s, boolean boolean) {
            // stack=7 locals=10 len=47
        if (s == null) goto L94;
        if (s.isEmpty() != 0) goto L94;
        if (int >>> 24 == 0) goto L94;
        o7 = net/minecraft/class_310.method_1551().field_1772;
        f8 = float / 9.0;
        o9 = this.context.method_51448();
        o9.pushMatrix();
        o9.translate(float2, float3);
        o9.scale(f8, f8);
        this.context.method_51433(o7, s, 0, 0, dev/sober/gui/OverlayCanvas.argb(int), boolean);
        o9.popMatrix();
          L94:
        return;
    }
    
    static float textWidth(String s, float float) {
            // stack=2 locals=2 len=17
        if (s == null) goto L30;
        if (s.isEmpty() != 0) goto L30;
        goto L31;
          L30:
          L31:
        return 0.0f;
    }
    
    private /*vararg*/ void fillPolygon(int int, float[] floatArr) {
            // stack=6 locals=16 len=160
        if (int >>> 24 == 0) goto L276;
        i3 = floatArr.length / 2;
        f4 = 3.4028234663852886e+38;
        f5 = -3.4028234663852886e+38;
        i6 = 0;
          L25:
        if (i6 >= i3) goto L67;
        f4 = java/lang/Math.min(f4, floatArr[i6 * 2 + 1]);
        f5 = java/lang/Math.max(f5, floatArr[i6 * 2 + 1]);
        i6 += 1;
        goto L25;
          L67:
        i6 = (int) java/lang/Math.floor((double) f4);
          L76:
        if (i6 >= (int) java/lang/Math.ceil((double) f5)) goto L276;
        f7 = (float) i6 + 0.5;
        f8 = 3.4028234663852886e+38;
        f9 = -3.4028234663852886e+38;
        i10 = 0;
          L110:
        if (i10 >= i3) goto L238;
        f11 = floatArr[i10 * 2];
        f12 = floatArr[i10 * 2 + 1];
        f13 = floatArr[i10 + 1 % i3 * 2];
        f14 = floatArr[i10 + 1 % i3 * 2 + 1];
        if (Float.compare(f12, f7) > 0) goto L176;
        if (Float.compare(f14, f7) > 0) goto L192;
          L176:
        if (Float.compare(f14, f7) > 0) goto L232;
        if (Float.compare(f12, f7) <= 0) goto L232;
          L192:
        f15 = f11 + f7 - f12 / f14 - f12 * f13 - f11;
        f8 = java/lang/Math.min(f8, f15);
        f9 = java/lang/Math.max(f9, f15);
          L232:
        i10 += 1;
        goto L110;
          L238:
        if (Float.compare(f9, f8) <= 0) goto L270;
        this.context.method_25294(java/lang/Math.round(f8), i6, java/lang/Math.round(f9), i6 + 1, int);
          L270:
        i6 += 1;
        goto L76;
          L276:
        return;
    }
    
    private static int mix(int int, int int2, float float) {
            // stack=4 locals=7 len=94
        i3 = java/lang/Math.round((float) int >>> 24 + (float) int2 >>> 24 - int >>> 24 * float);
        i4 = java/lang/Math.round((float) int >> 16 & 255 + (float) int2 >> 16 & 255 - int >> 16 & 255 * float);
        i5 = java/lang/Math.round((float) int >> 8 & 255 + (float) int2 >> 8 & 255 - int >> 8 & 255 * float);
        i6 = java/lang/Math.round((float) int & 255 + (float) int2 & 255 - int & 255 * float);
        return i3 << 24 | i4 << 16 | i5 << 8 | i6;
    }
}
