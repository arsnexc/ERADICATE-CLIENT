// === dev/sober/gui/Smooth   (dev/sober/gui/Smooth.class)
final class Smooth extends java/lang/Object {
    private static final int CIRCLE_SIZE;
    private static final class_2960 CIRCLE;
    private static final class_2960 GLOW;
    private static final int[] LOGO_SIZES;
    private static final class_2960[] LOGOS;
    private static final class_2960 WAVE;
    private static final int WAVE_SIZE;
    private static final class_2960 TRIANGLE;
    private static final int TRIANGLE_SIZE;
    private static final Map RINGS;
    private static final Map DISCS;
    private static final Map LENSES;
    private static final Map BRANDS;
    private static class_1011 brandSource;
    private static boolean brandFailed;
    private static boolean created;
    static final int TOP_LEFT;
    static final int TOP_RIGHT;
    static final int BOTTOM_LEFT;
    static final int BOTTOM_RIGHT;
    static final int ALL;
    private static final GuiBatch BATCH;
    private static final RenderPipeline SDF;
    private static final GuiBatch SDF_BATCH;
    private static int sdfState;
    private static final GuiQuads LINES;
    private static final float[] CENTER_UV;
    private static final int[] BRAND_STEPS;
    private static final Map BRAND_WHITE;
    private static final Map BRAND_STEP;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void register(class_2960 class_2960, class_1011 class_1011) {
            // stack=6 locals=2 len=14
        java/util/Objects.requireNonNull(class_2960);
        new dev/sober/gui/Smooth$LinearTexture([lambda: get(class_2960)], class_1011);
        net/minecraft/class_310.method_1551().method_1531().method_4616(class_2960, new dev/sober/gui/Smooth$LinearTexture([lambda: get(class_2960)], class_1011));
        return;
    }
    
    static float pixelScale() {
            // stack=1 locals=0 len=5
        return (float) net/minecraft/class_310.method_1551().method_22683().method_4495();
    }
    
    private static void ensureCreated() {
            // stack=5 locals=23 len=398
        if (dev/sober/gui/Smooth.created != 0) goto L761;
        dev/sober/gui/Smooth.created = 1;
        new net/minecraft/class_1011(128, 128, 0);
        o0 = new net/minecraft/class_1011(128, 128, 0);
        new net/minecraft/class_1011(128, 128, 0);
        o1 = new net/minecraft/class_1011(128, 128, 0);
        f2 = 64.0;
        i3 = 0;
          L45:
        if (i3 >= 128) goto L186;
        i4 = 0;
          L55:
        if (i4 >= 128) goto L180;
        f5 = (float) i3 + 0.5 - f2;
        f6 = (float) i4 + 0.5 - f2;
        f7 = (float) java/lang/Math.sqrt((double) f5 * f5 + f6 * f6);
        f8 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f2 - f7));
        o0.method_61941(i3, i4, java/lang/Math.round(f8 * 255.0) << 24 | 16777215);
        f9 = java/lang/Math.max(0.0f, 1.0f - f7 / f2);
        o1.method_61941(i3, i4, java/lang/Math.round(f9 * f9 * f9 * 255.0) << 24 | 16777215);
        i4 += 1;
        goto L55;
          L180:
        i3 += 1;
        goto L45;
          L186:
        dev/sober/gui/Smooth.register(dev/sober/gui/Smooth.CIRCLE, o0);
        dev/sober/gui/Smooth.register(dev/sober/gui/Smooth.GLOW, o1);
        new net/minecraft/class_1011(256, 256, 0);
        i3 = new net/minecraft/class_1011(256, 256, 0);
        i4 = 128.0;
        f5 = 0;
          L222:
        if (f5 >= 256) goto L352;
        f6 = 0;
          L233:
        if (f6 >= 256) goto L346;
        f7 = (float) f5 + 0.5 - i4;
        f8 = (float) f6 + 0.5 - i4;
        f9 = (float) java/lang/Math.sqrt((double) f7 * f7 + f8 * f8) / i4;
        f10 = f9 - 0.8999999761581421 / 0.05000000074505806;
        if (Float.compare(f9, 1.0f) <= 0) goto L305;
        goto L316;
          L305:
          L316:
        f11 = (float) java/lang/Math.exp((double) (-f10) * f10);
        i3.method_61941(f5, f6, java/lang/Math.round(f11 * 255.0) << 24 | 16777215);
        f6 += 1;
        goto L233;
          L346:
        f5 += 1;
        goto L222;
          L352:
        dev/sober/gui/Smooth.register(dev/sober/gui/Smooth.WAVE, i3);
        new net/minecraft/class_1011(128, 128, 0);
        f5 = new net/minecraft/class_1011(128, 128, 0);
        f6 = 7.679999828338623;
        f7 = 64.0;
        f8 = f6;
        f9 = 128.0 - f6;
        f10 = 128.0 - f6;
        f11 = f6;
        f12 = 128.0 - f6;
        i13 = 0;
          L415:
        if (i13 >= 128) goto L635;
        i14 = 0;
          L426:
        if (i14 >= 128) goto L629;
        i15 = 0;
        i16 = 0;
          L440:
        if (i16 >= 4) goto L596;
        i17 = 0;
          L449:
        if (i17 >= 4) goto L590;
        f18 = (float) i13 + (float) i16 + 0.5 / 4.0;
        f19 = (float) i14 + (float) i17 + 0.5 / 4.0;
        f20 = f9 - f7 * f19 - f8 - f10 - f8 * f18 - f7;
        f21 = f11 - f9 * f19 - f10 - f12 - f10 * f18 - f9;
        f22 = f7 - f11 * f19 - f12 - f8 - f12 * f18 - f11;
        if (Float.compare(f20, 0.0f) < 0) goto L584;
        if (Float.compare(f21, 0.0f) < 0) goto L584;
        if (Float.compare(f22, 0.0f) < 0) goto L584;
        i15 += 1;
          L584:
        i17 += 1;
        goto L449;
          L590:
        i16 += 1;
        goto L440;
          L596:
        f5.method_61941(i13, i14, java/lang/Math.round((float) i15 * 255.0 / 16.0) << 24 | 16777215);
        i14 += 1;
        goto L426;
          L629:
        i13 += 1;
        goto L415;
          L635:
        dev/sober/gui/Smooth.register(dev/sober/gui/Smooth.TRIANGLE, f5);
        i13 = 0;
          L646:
        if (i13 >= dev/sober/gui/Smooth.LOGO_SIZES.length) goto L761;
        i14 = net/minecraft/class_310.method_1551().method_1478().open(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/gui/Smooth.LOGO_SIZES[i13])]));
        dev/sober/gui/Smooth.register(dev/sober/gui/Smooth.LOGOS[i13], net/minecraft/class_1011.method_4309(i14));
        if (i14 == null) goto L738;
        i14.close();
        goto L738;
        i15 = 0.0f;
        if (i14 == null) goto L735;
        i14.close();
        goto L735;
        i16 = <stack-empty>;
        i15.addSuppressed(i16);
          L735:
        throw i15;
          L738:
        goto L755;
        i14 = <stack-empty>;
        dev/sober/SoberClient.LOG.error('Could not load logo', i14);
          L755:
        i13 += 1;
        goto L646;
          L761:
        return;
    }
    
    private static int logoIndex(int int) {
            // stack=2 locals=3 len=27
        i1 = (int) java/lang/Math.ceil((double) int * net/minecraft/class_310.method_1551().method_22683().method_4495());
        i2 = dev/sober/gui/Smooth.LOGO_SIZES.length - 1;
          L24:
        if (i2 < 0) goto L45;
        if (dev/sober/gui/Smooth.LOGO_SIZES[i2] < i1) goto L39;
        return i2;
          L39:
        i2 += 255;
        goto L24;
          L45:
        return 0;
    }
    
    private static int scale(class_332 class_332) {
            // stack=6 locals=7 len=62
        o1 = class_332.method_51448();
        d2 = java/lang/Math.max(java/lang/Math.sqrt((double) o1.m00() * o1.m00() + o1.m01() * o1.m01()), java/lang/Math.sqrt((double) o1.m10() * o1.m10() + o1.m11() * o1.m11()));
        if (Double.compare(d2, 0.01) > 0) goto L65;
        d2 = 1.0;
          L65:
        o4 = net/minecraft/class_310.method_1551().method_22683();
        d5 = (double) o4.method_4506() / (double) java/lang/Math.max(1, o4.method_4502());
        return java/lang/Math.max(2, java/lang/Math.min(24, (int) java/lang/Math.ceil(d5 * d2 * 3.0)));
    }
    
    private static class_2960 disc(int int, int int2, boolean boolean) {
            // stack=6 locals=5 len=40
        i3 = java/lang/Math.max(1, java/lang/Math.min(int2, 1024 / java/lang/Math.max(1, int * 2)));
        if (boolean == 0) goto L37;
        goto L38;
          L37:
          L38:
        i4 = 1 + 0;
        if (boolean == 0) goto L51;
        goto L54;
          L51:
          L54:
        return ((net/minecraft/class_2960) dev/sober/gui/Smooth.DISCS.computeIfAbsent(java/lang/Integer.valueOf(i4), [lambda: apply(int, i3, boolean)]));
    }
    
    private static void solid(GuiBatch guiBatch, int int, int int2, int int3, int int4) {
            // stack=9 locals=5 len=11
        guiBatch.quad(int, int2, int3, int4, 0.5, 0.5, 0.5, 0.5);
        return;
    }
    
    private static void corners(GuiBatch guiBatch, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=9 locals=7 len=89
        if (int6 & 1 == 0) goto L27;
        guiBatch.quad(int, int2, int + int5, int2 + int5, 0.0f, 0.0f, 0.5, 0.5);
          L27:
        if (int6 & 2 == 0) goto L58;
        guiBatch.quad(int + int3 - int5, int2, int + int3, int2 + int5, 0.5, 0.0f, 1.0f, 0.5);
          L58:
        if (int6 & 4 == 0) goto L91;
        guiBatch.quad(int, int2 + int4 - int5, int + int5, int2 + int4, 0.0f, 0.5, 0.5, 1.0f);
          L91:
        if (int6 & 8 == 0) goto L129;
        guiBatch.quad(int + int3 - int5, int2 + int4 - int5, int + int3, int2 + int4, 0.5, 0.5, 1.0f, 1.0f);
          L129:
        return;
    }
    
    static void rect(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, int int7) {
            // stack=7 locals=14 len=171
        if (int6 >>> 24 == 0) goto L305;
        if (int3 <= 0) goto L305;
        if (int4 <= 0) goto L305;
        dev/sober/gui/Smooth.ensureCreated();
        if (int7 & 1 == 0) goto L34;
        if (int7 & 4 != 0) goto L49;
          L34:
        if (int7 & 2 == 0) goto L53;
        if (int7 & 8 == 0) goto L53;
          L49:
        goto L54;
          L53:
          L54:
        i8 = 0;
        if (i8 == 0) goto L74;
        goto L76;
          L74:
          L76:
        int5 = java/lang/Math.max(int5, java/lang/Math.min(int3 / 2, java/lang/Math.min(int4 / 2, int4)));
        if (int5 == 0) goto L290;
        if (int7 == 0) goto L290;
        o9 = dev/sober/gui/Smooth.BATCH.reset();
        dev/sober/gui/Smooth.solid(o9, int + int5, int2, int + int3 - int5, int2 + int4);
        if (int7 & 1 == 0) goto L139;
        goto L140;
          L139:
          L140:
        i10 = int2;
        if (int7 & 4 == 0) goto L159;
        goto L163;
          L159:
          L163:
        i11 = int2 + int4;
        if (int7 & 2 == 0) goto L179;
        goto L180;
          L179:
          L180:
        i12 = int2;
        if (int7 & 8 == 0) goto L200;
        goto L204;
          L200:
          L204:
        i13 = int2 + int4;
        if (i11 <= i10) goto L227;
        dev/sober/gui/Smooth.solid(o9, int, i10, int + int5, i11);
          L227:
        if (i13 <= i12) goto L252;
        dev/sober/gui/Smooth.solid(o9, int + int3 - int5, i12, int + int3, i13);
          L252:
        dev/sober/gui/Smooth.corners(o9, int, int2, int3, int4, int5, int7);
        o9.submitTextured(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.disc(int5, dev/sober/gui/Smooth.scale(class_332), 0), int6);
        goto L305;
          L290:
        class_332.method_25294(int, int2, int + int3, int2 + int4, int6);
          L305:
        return;
    }
    
    static void circle(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=7 locals=5 len=17
        dev/sober/gui/Smooth.rect(class_332, int - int3, int2 - int3, int3 * 2, int3 * 2, int3, int4);
        return;
    }
    
    static void ring(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=7 locals=5 len=17
        dev/sober/gui/Smooth.outline(class_332, int - int3, int2 - int3, int3 * 2, int3 * 2, int3, int4);
        return;
    }
    
    static void orb(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=5 locals=5 len=49
        dev/sober/gui/Smooth.circle(class_332, int, int2 + 1, int3 + 1, 805306368);
        dev/sober/gui/Smooth.circle(class_332, int, int2 + 2, int3 + 2, 335544320);
        dev/sober/gui/Smooth.circle(class_332, int, int2, int3, int4);
        dev/sober/gui/Smooth.glow(class_332, int, int2 - java/lang/Math.round((float) int3 * 0.44999998807907104), java/lang/Math.round((float) int3 * 0.7200000286102295), 486539263);
        dev/sober/gui/Smooth.ring(class_332, int, int2, int3, 587202559);
        return;
    }
    
    static void triangle(class_332 class_332, float float, float float2, float float3, int int) {
            // stack=14 locals=7 len=48
        if (int >>> 24 == 0) goto L93;
        if (Float.compare(float3, 0.0f) <= 0) goto L93;
        dev/sober/gui/Smooth.ensureCreated();
        o5 = class_332.method_51448();
        o5.pushMatrix();
        o5.translate(float, float2);
        f6 = float3 / 16.0;
        o5.scale(f6, f6);
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.TRIANGLE, -8, -8, 0.0f, 0.0f, 16, 16, 128, 128, 128, 128, int);
        o5.popMatrix();
          L93:
        return;
    }
    
    private static boolean sdfReady() {
            // stack=2 locals=1 len=26
        if (dev/sober/gui/Smooth.sdfState != 0) goto L58;
        if (com/mojang/blaze3d/systems/RenderSystem.getDevice().precompilePipeline(dev/sober/gui/Smooth.SDF).isValid() == 0) goto L29;
        goto L30;
          L29:
          L30:
        dev/sober/gui/Smooth.sdfState = 1;
        goto L41;
        o0 = 1;
        dev/sober/gui/Smooth.sdfState = 1;
          L41:
        if (dev/sober/gui/Smooth.sdfState >= 0) goto L58;
        dev/sober/SoberClient.LOG.warn('SDF GUI shader is not available, using texture shapes');
          L58:
        if (dev/sober/gui/Smooth.sdfState <= 0) goto L68;
        goto L69;
          L68:
          L69:
        return 0;
    }
    
    private static boolean sdf(class_332 class_332, int int, int int2, int int3, int int4, float float, int int5, float float2, int int6) {
            // stack=10 locals=15 len=96
        if (int3 <= 0) goto L23;
        if (int4 <= 0) goto L23;
        if (int6 >>> 24 == 0) goto L23;
        if (dev/sober/gui/Smooth.sdfReady() != 0) goto L52;
          L23:
        if (int3 <= 0) goto L50;
        if (int4 <= 0) goto L50;
        if (int6 >>> 24 != 0) goto L50;
        if (dev/sober/gui/Smooth.sdfState <= 0) goto L50;
        goto L51;
          L50:
          L51:
        return 0;
          L52:
        dev/sober/gui/Smooth.ensureCreated();
        f9 = java/lang/Math.max(0.25, dev/sober/gui/Smooth.pixelsPerUnit(class_332));
        i10 = java/lang/Math.max(0, java/lang/Math.round(float * f9));
        if (int5 != 0) goto L90;
        goto L91;
          L90:
          L91:
        i11 = java/lang/Math.max(1, java/lang/Math.round(float2 * f9));
        f12 = (float) i10 * 4.0 + 1.5;
        f13 = (float) int5 + 4.0 * (float) i11 * 4.0 + 1.5;
        o14 = dev/sober/gui/Smooth.SDF_BATCH.reset();
        o14.quad(int, int2, int + int3, int2 + int4, f12, f13, f12 + 1.0f, f13 + 1.0f);
        o14.submitTextured(class_332, dev/sober/gui/Smooth.SDF, dev/sober/gui/Smooth.CIRCLE, int6);
        return 1;
    }
    
    static void shadow(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, int int7, int int8) {
            // stack=9 locals=9 len=49
        if (dev/sober/gui/Smooth.sdf(class_332, int - int6, int2 - int6 + int7, int3 + int6 * 2, int4 + int6 * 2, (float) int5 + (float) int6 * 0.4000000059604645, 2, (float) int6, int8) != 0) goto L78;
        if (int8 >>> 24 == 0) goto L78;
        dev/sober/gui/Smooth.rect(class_332, int, int2 + int7, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(int8, 0.6000000238418579));
          L78:
        return;
    }
    
    static void rect(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=9 locals=8 len=102
        if (int6 >>> 24 == 0) goto L180;
        if (int3 <= 0) goto L180;
        if (int4 <= 0) goto L180;
        if (int5 <= 0) goto L54;
        if (dev/sober/gui/Smooth.sdf(class_332, int, int2, int3, int4, java/lang/Math.min((float) int5, (float) java/lang/Math.min(int3, int4) / 2.0f), 0, 0.0f, int6) == 0) goto L54;
        return;
          L54:
        dev/sober/gui/Smooth.ensureCreated();
        int5 = java/lang/Math.max(0, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        if (int5 != 0) goto L99;
        class_332.method_25294(int, int2, int + int3, int2 + int4, int6);
        goto L180;
          L99:
        o7 = dev/sober/gui/Smooth.BATCH.reset();
        dev/sober/gui/Smooth.solid(o7, int + int5, int2 + int5, int + int3 - int5, int2 + int4 - int5);
        dev/sober/gui/Smooth.edges(o7, int, int2, int3, int4, int5);
        dev/sober/gui/Smooth.corners(o7, int, int2, int3, int4, int5, 15);
        o7.submitTextured(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.disc(int5, dev/sober/gui/Smooth.scale(class_332), 0), int6);
          L180:
        return;
    }
    
    private static void edges(GuiBatch guiBatch, int int, int int2, int int3, int int4, int int5) {
            // stack=9 locals=6 len=81
        guiBatch.quad(int + int5, int2, int + int3 - int5, int2 + int5, 0.5, 0.0f, 0.5, 0.5);
        guiBatch.quad(int + int5, int2 + int4 - int5, int + int3 - int5, int2 + int4, 0.5, 0.5, 0.5, 1.0f);
        guiBatch.quad(int, int2 + int5, int + int5, int2 + int4 - int5, 0.0f, 0.5, 0.5, 0.5);
        guiBatch.quad(int + int3 - int5, int2 + int5, int + int3, int2 + int4 - int5, 0.5, 0.5, 1.0f, 0.5);
        return;
    }
    
    static void outline(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=9 locals=8 len=70
        if (int6 >>> 24 == 0) goto L133;
        if (int3 <= 0) goto L133;
        if (int4 <= 0) goto L133;
        if (int5 <= 0) goto L56;
        if (dev/sober/gui/Smooth.sdf(class_332, int, int2, int3, int4, java/lang/Math.min((float) int5, (float) java/lang/Math.min(int3, int4) / 2.0f), 1, 0.75, int6) == 0) goto L56;
        return;
          L56:
        dev/sober/gui/Smooth.ensureCreated();
        int5 = java/lang/Math.max(1, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        o7 = dev/sober/gui/Smooth.BATCH.reset();
        dev/sober/gui/Smooth.edges(o7, int, int2, int3, int4, int5);
        dev/sober/gui/Smooth.corners(o7, int, int2, int3, int4, int5, 15);
        o7.submitTextured(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.disc(int5, dev/sober/gui/Smooth.scale(class_332), 1), int6);
          L133:
        return;
    }
    
    static void glass(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=8 locals=7 len=10
        dev/sober/gui/Smooth.glass(class_332, int, int2, int3, int4, int5, int6, 1.0f);
        return;
    }
    
    static void glass(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, float float) {
            // stack=8 locals=8 len=81
        if (int3 <= 0) goto L143;
        if (int4 <= 0) goto L143;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L143;
        int5 = java/lang/Math.max(0, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        dev/sober/gui/Smooth.rect(class_332, int, int2 + 1, int3, int4 + 1, int5, dev/sober/gui/Smooth.alphaOf(704643072, float));
        dev/sober/gui/Smooth.rect(class_332, int + 1, int2 + 2, int3 - 2, int4 + 2, int5, dev/sober/gui/Smooth.alphaOf(335544320, float));
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(int6, float));
        dev/sober/gui/Smooth.sheen(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(352321535, float));
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(520093695, float));
          L143:
        return;
    }
    
    private static class_2960 lens(int int, int int2, int int3) {
            // stack=6 locals=5 len=32
        i3 = java/lang/Math.max(1, java/lang/Math.min(int2, 1024 / java/lang/Math.max(1, int * 2)));
        i4 = int * 100 + i3 * 4 + int3;
        return ((net/minecraft/class_2960) dev/sober/gui/Smooth.LENSES.computeIfAbsent(java/lang/Integer.valueOf(i4), [lambda: apply(int, i3, int3)]));
    }
    
    private static float clamp(float float) {
            // stack=3 locals=1 len=6
        return java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
    }
    
    private static void lens(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=9 locals=9 len=130
        if (int6 >>> 24 == 0) goto L201;
        i7 = java/lang/Math.max(1, java/lang/Math.min(int3, int4) / 2);
        o8 = dev/sober/gui/Smooth.BATCH.reset();
        if (int3 < int4) goto L109;
        o8.quad(int, int2, int + i7, int2 + int4, 0.0f, 0.0f, 0.5, 1.0f);
        o8.quad(int + i7, int2, int + int3 - i7, int2 + int4, 0.5, 0.0f, 0.5, 1.0f);
        o8.quad(int + int3 - i7, int2, int + int3, int2 + int4, 0.5, 0.0f, 1.0f, 1.0f);
        goto L179;
          L109:
        o8.quad(int, int2, int + int3, int2 + i7, 0.0f, 0.0f, 1.0f, 0.5);
        o8.quad(int, int2 + i7, int + int3, int2 + int4 - i7, 0.0f, 0.5, 1.0f, 0.5);
        o8.quad(int, int2 + int4 - i7, int + int3, int2 + int4, 0.0f, 0.5, 1.0f, 1.0f);
          L179:
        o8.submitTextured(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.lens(i7, dev/sober/gui/Smooth.scale(class_332), int5), int6);
          L201:
        return;
    }
    
    private static float bend(int int, int int2) {
            // stack=4 locals=2 len=11
        return java/lang/Math.max(2.0f, java/lang/Math.min(13.0, (float) java/lang/Math.min(int, int2) * 0.12999999523162842));
    }
    
    private static void liquidRound(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, boolean boolean) {
            // stack=9 locals=8 len=71
        dev/sober/gui/Backdrop.draw(class_332, int, int2, int3, int4, int5, float, dev/sober/gui/Smooth.bend(int3, int4));
        if (boolean == 0) goto L39;
        goto L42;
          L39:
          L42:
        dev/sober/gui/Smooth.rect(int, int2, int3, int4, int5, 1543503872, dev/sober/gui/Smooth.alphaOf(1677721600 | dev/sober/gui/Theme.glassTint(), float));
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(150994943, float));
        dev/sober/gui/Smooth.lens(class_332, int, int2, int3, int4, 2, dev/sober/gui/Smooth.alphaOf(-16777216, float));
        dev/sober/gui/Smooth.lens(class_332, int, int2, int3, int4, 0, dev/sober/gui/Smooth.alphaOf(1, float));
        dev/sober/gui/Smooth.lens(class_332, int, int2, int3, int4, 1, dev/sober/gui/Smooth.alphaOf(-16777216 | dev/sober/gui/Theme.glassRim(), float));
        return;
    }
    
    static void frost(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, int int6) {
            // stack=9 locals=10 len=60
        if (int3 <= 0) goto L113;
        if (int4 <= 0) goto L113;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L113;
        int5 = java/lang/Math.max(0, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        i8 = dev/sober/gui/Backdrop.draw(class_332, int, int2, int3, int4, int5, float);
        i9 = int6 >>> 24;
        if (i8 != 0) goto L86;
        i9 = java/lang/Math.min(255, java/lang/Math.round((float) i9 * 1.350000023841858 + 30.0));
          L86:
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(i9 << 24 | int6 & 16777215, float));
          L113:
        return;
    }
    
    static void rim(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float) {
            // stack=10 locals=9 len=97
        if (int3 <= 2) goto L171;
        if (int4 <= 2) goto L171;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L171;
        int5 = java/lang/Math.max(1, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        if (dev/sober/gui/Smooth.sdf(class_332, int, int2, int3, int4, (float) int5, 3, 0.8500000238418579, dev/sober/gui/Smooth.alphaOf(-1627389953, float)) == 0) goto L67;
        return;
          L67:
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(822083583, float));
        i7 = int + int3 / 2;
        i8 = java/lang/Math.max(2, int5);
        if (int3 <= i8 * 2 + 4) goto L171;
        dev/sober/gui/Smooth.horizontalGradient(class_332, int + i8, int2, i7, int2 + 1, dev/sober/gui/Smooth.alphaOf(16777215, float), dev/sober/gui/Smooth.alphaOf(1811939327, float));
        dev/sober/gui/Smooth.horizontalGradient(class_332, i7, int2, int + int3 - i8, int2 + 1, dev/sober/gui/Smooth.alphaOf(1811939327, float), dev/sober/gui/Smooth.alphaOf(16777215, float));
          L171:
        return;
    }
    
    static void frostHeavy(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, int int6) {
            // stack=9 locals=10 len=60
        if (int3 <= 0) goto L113;
        if (int4 <= 0) goto L113;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L113;
        int5 = java/lang/Math.max(0, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        i8 = dev/sober/gui/Backdrop.drawHeavy(class_332, int, int2, int3, int4, int5, float);
        i9 = int6 >>> 24;
        if (i8 != 0) goto L86;
        i9 = java/lang/Math.min(255, java/lang/Math.round((float) i9 * 1.350000023841858 + 30.0));
          L86:
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(i9 << 24 | int6 & 16777215, float));
          L113:
        return;
    }
    
    static void liquid(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, boolean boolean) {
            // stack=9 locals=8 len=11
        dev/sober/gui/Smooth.liquid(class_332, int, int2, int3, int4, int5, float, boolean, 1);
        return;
    }
    
    static void liquid(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, boolean boolean, boolean boolean2) {
            // stack=8 locals=9 len=39
        if (int3 <= 0) goto L74;
        if (int4 <= 0) goto L74;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L74;
        int5 = java/lang/Math.max(0, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        dev/sober/gui/Smooth.liquidBody(class_332, int, int2, int3, int4, int5, float, boolean);
        if (boolean2 == 0) goto L74;
        if (dev/sober/gui/Theme.shimmer() == 0) goto L74;
        dev/sober/gui/Smooth.shimmer(class_332, int, int2, int3, int4, float);
          L74:
        return;
    }
    
    static void shimmer(class_332 class_332, int int, int int2, int int3, int int4, float float) {
            // stack=8 locals=20 len=251
        if (int3 <= 6) goto L380;
        if (int4 <= 6) goto L380;
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L380;
        d6 = (double) java/lang/System.nanoTime() / 1000000000.0;
        f8 = 4.599999904632568;
        f9 = 1.5;
        f10 = (float) d6 + (double) int * 0.003 + (double) int2 * 0.0015 % (double) f8;
        if (Float.compare(f10, f9) > 0) goto L380;
        f11 = f10 / f9;
        f12 = f11 * f11 * 3.0 - 2.0f * f11;
        f13 = (float) int4 * 0.6000000238418579;
        f14 = (float) int3 + f13 * 2.0f + 24.0;
        f15 = (float) int - f13 - 12.0 + f14 * f12;
        f16 = float * (float) java/lang/Math.sin((double) f11 * 3.141592653589793);
        i17 = dev/sober/gui/Smooth.alphaOf(587202559, f16);
        i18 = dev/sober/gui/Smooth.alphaOf(1191182335, f16);
        f19 = java/lang/Math.max(6.0, java/lang/Math.min((float) int4 * 0.5, 22.0));
        class_332.method_44379(int + 1, int2 + 1, int + int3 - 1, int2 + int4 - 1);
        new prim array[0] = f15 - f13 / 2.0f;
        new prim array[1] = f15 + f13 / 2.0f;
        new prim array[0] = (float) int2 + int4 + 2.0f;
        new prim array[1] = (float) int2 - 2.0f;
        new prim array[0] = f19;
        new prim array[1] = f19;
        new prim array[0] = i17;
        new prim array[1] = i17;
        dev/sober/gui/Smooth.polyline(new prim array, 2, new prim array, 2, new prim array, 2);
        new prim array[0] = f15 - f13 / 2.0f + f19 * 0.699999988079071;
        new prim array[1] = f15 + f13 / 2.0f + f19 * 0.699999988079071;
        new prim array[0] = (float) int2 + int4 + 2.0f;
        new prim array[1] = (float) int2 - 2.0f;
        new prim array[0] = 1.399999976158142;
        new prim array[1] = 1.399999976158142;
        new prim array[0] = i18;
        new prim array[1] = i18;
        dev/sober/gui/Smooth.polyline(new prim array, 2, new prim array, 2, new prim array, 2);
        class_332.method_44380();
          L380:
        return;
    }
    
    private static void liquidBody(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, boolean boolean) {
            // stack=9 locals=19 len=456
        if (dev/sober/gui/Backdrop.glass(class_332, int, int2, int3, int4, int5, float, dev/sober/gui/Smooth.bend(int3, int4), dev/sober/gui/Theme.glassTint()) != 0) goto L757;
        if (int5 <= 2) goto L64;
        if (int5 * 2 < java/lang/Math.min(int3, int4) - 1) goto L64;
        dev/sober/gui/Smooth.liquidRound(class_332, int, int2, int3, int4, int5, float, boolean);
        goto L757;
          L64:
        f8 = dev/sober/gui/Smooth.bend(int3, int4);
        dev/sober/gui/Backdrop.draw(class_332, int, int2, int3, int4, int5, float, f8);
        if (boolean == 0) goto L107;
        goto L110;
          L107:
          L110:
        dev/sober/gui/Smooth.rect(int, int2, int3, int4, int5, 1543503872, dev/sober/gui/Smooth.alphaOf(1677721600 | dev/sober/gui/Theme.glassTint(), float));
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(117440511, float));
        dev/sober/gui/Smooth.sheen(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(251658239, float));
        i9 = java/lang/Math.max(2, int4 * 2 / 5);
        i10 = java/lang/Math.max(1, int5 / 2);
        if (int4 <= int5 * 2 + 2) goto L249;
        if (int3 <= i10 * 2) goto L249;
        class_332.method_25296(int + i10, int2 + int4 - i9, int + int3 - i10, int2 + int4 - java/lang/Math.max(1, int5 / 2), dev/sober/gui/Smooth.alphaOf(0, float), dev/sober/gui/Smooth.alphaOf(369098752, float));
          L249:
        i11 = java/lang/Math.max(1, java/lang/Math.round(f8 / 2.5));
        i12 = 0;
          L267:
        if (i12 >= i11) goto L380;
        i13 = 3 + i12 * 2;
        if (int3 <= i13 * 2 + 2) goto L380;
        if (int4 > i13 * 2 + 2) goto L306;
        goto L380;
          L306:
        f14 = 1.0f - (float) i12 / (float) i11;
        dev/sober/gui/Smooth.outline(class_332, int + i13, int2 + i13, int3 - i13 * 2, int4 - i13 * 2, java/lang/Math.max(1, int5 - i13), dev/sober/gui/Smooth.alphaOf(java/lang/Math.round(12.0 * f14 * f14) << 24 | 16777215, float));
        i12 += 1;
        goto L267;
          L380:
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(1090519039, float));
        if (int3 <= 4) goto L443;
        if (int4 <= 4) goto L443;
        dev/sober/gui/Smooth.outline(class_332, int + 1, int2 + 1, int3 - 2, int4 - 2, java/lang/Math.max(1, int5 - 1), dev/sober/gui/Smooth.alphaOf(704643072, float));
          L443:
        if (int3 <= 6) goto L489;
        if (int4 <= 6) goto L489;
        dev/sober/gui/Smooth.outline(class_332, int + 2, int2 + 2, int3 - 4, int4 - 4, java/lang/Math.max(1, int5 - 2), dev/sober/gui/Smooth.alphaOf(352321535, float));
          L489:
        i12 = dev/sober/gui/Smooth.alphaOf(-1090519041, float);
        i13 = dev/sober/gui/Smooth.alphaOf(2046820352 | dev/sober/gui/Theme.glassRim(), float);
        f14 = dev/sober/gui/Smooth.alphaOf(16777215, float);
        dev/sober/gui/Smooth.arcs(class_332, int, int2, int3, int4, int5, i12, 1);
        dev/sober/gui/Smooth.arcs(class_332, int, int2, int3, int4, int5, i13, 8);
        i15 = int3 - int5 * 2;
        i16 = int4 - int5 * 2;
        if (i15 <= 2) goto L624;
        dev/sober/gui/Smooth.horizontalGradient(class_332, int + int5, int2, int + int3 - int5, int2 + 1, i12, f14);
        dev/sober/gui/Smooth.horizontalGradient(class_332, int + int5, int2 + int4 - 1, int + int3 - int5, int2 + int4, f14, i13);
          L624:
        if (i15 <= 8) goto L701;
        if (int4 <= 6) goto L701;
        i17 = int + int5 + i15 / 2;
        i18 = dev/sober/gui/Smooth.alphaOf(788529151, float);
        dev/sober/gui/Smooth.horizontalGradient(class_332, int + int5, int2 + 1, i17, int2 + 2, f14, i18);
        dev/sober/gui/Smooth.horizontalGradient(class_332, i17, int2 + 1, int + int3 - int5, int2 + 2, i18, f14);
          L701:
        if (i16 <= 2) goto L757;
        class_332.method_25296(int, int2 + int5, int + 1, int2 + int4 - int5, i12, f14);
        class_332.method_25296(int + int3 - 1, int2 + int5, int + int3, int2 + int4 - int5, f14, i13);
          L757:
        return;
    }
    
    static void chip(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, float float2) {
            // stack=9 locals=12 len=182
        if (int3 <= 0) goto L317;
        if (int4 <= 0) goto L317;
        if (Float.compare(float2, 0.009999999776482582) <= 0) goto L317;
        int5 = java/lang/Math.max(1, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(872415232, float2));
        if (Float.compare(float, 0.009999999776482582) <= 0) goto L96;
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(java/lang/Math.round(14.0 * float) << 24 | 16777215, float2));
          L96:
        i8 = int3 - int5 * 2;
        if (i8 <= 4) goto L173;
        if (int4 <= 8) goto L173;
        i9 = java/lang/Math.max(2, java/lang/Math.min(6, int4 / 5));
        class_332.method_25296(int + int5 / 2, int2 + 1, int + int3 - int5 / 2, int2 + 1 + i9, dev/sober/gui/Smooth.alphaOf(738197504, float2), dev/sober/gui/Smooth.alphaOf(0, float2));
          L173:
        dev/sober/gui/Smooth.outline(class_332, int, int2, int3, int4, int5, dev/sober/gui/Smooth.alphaOf(java/lang/Math.round(22.0 + 38.0 * float) << 24 | 16777215, float2));
        if (i8 <= 4) goto L317;
        if (int4 <= 6) goto L317;
        i9 = int + int5 + i8 / 2;
        i10 = dev/sober/gui/Smooth.alphaOf(16777215, float2);
        i11 = dev/sober/gui/Smooth.alphaOf(java/lang/Math.round(38.0 + 42.0 * float) << 24 | 16777215, float2);
        dev/sober/gui/Smooth.horizontalGradient(class_332, int + int5, int2 + int4 - 1, i9, int2 + int4, i10, i11);
        dev/sober/gui/Smooth.horizontalGradient(class_332, i9, int2 + int4 - 1, int + int3 - int5, int2 + int4, i11, i10);
          L317:
        return;
    }
    
    private static void arcs(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, int int7) {
            // stack=7 locals=9 len=41
        if (int6 >>> 24 == 0) goto L82;
        if (int3 <= 0) goto L82;
        if (int4 <= 0) goto L82;
        dev/sober/gui/Smooth.ensureCreated();
        int5 = java/lang/Math.max(1, java/lang/Math.min(int5, java/lang/Math.min(int3, int4) / 2));
        o8 = dev/sober/gui/Smooth.BATCH.reset();
        dev/sober/gui/Smooth.corners(o8, int, int2, int3, int4, int5, int7);
        o8.submitTextured(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.disc(int5, dev/sober/gui/Smooth.scale(class_332), 1), int6);
          L82:
        return;
    }
    
    static void sheen(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=8 locals=9 len=55
        if (int6 >>> 24 == 0) goto L92;
        if (int3 <= 0) goto L92;
        if (int4 <= 0) goto L92;
        i7 = java/lang/Math.max(1, int5);
        dev/sober/gui/Smooth.rect(class_332, int, int2, int3, i7, i7, int6, 3);
        i8 = java/lang/Math.min(int4 - int5, java/lang/Math.max(i7 + 2, int4 * 3 / 5));
        if (i8 <= i7) goto L92;
        class_332.method_25296(int, int2 + i7, int + int3, int2 + i8, int6, int6 & 16777215);
          L92:
        return;
    }
    
    private static int alphaOf(int int, float float) {
            // stack=4 locals=3 len=20
        i2 = java/lang/Math.round((float) int >>> 24 * java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)));
        return i2 << 24 | int & 16777215;
    }
    
    static void polygon(class_332 class_332, float[] floatArr, int int) {
            // stack=6 locals=3 len=26
        if (int >>> 24 == 0) goto L31;
        new prim array[0] = int;
        new prim array[1] = int;
        new prim array[2] = int;
        new prim array[3] = int;
        dev/sober/gui/Smooth.polygon(floatArr, 4, new prim array);
          L31:
        return;
    }
    
    static void polygon(class_332 class_332, float[] floatArr, int[] intArr) {
            // stack=4 locals=4 len=23
        if (floatArr.length < 8) goto L43;
        if (intArr.length < 4) goto L43;
        dev/sober/gui/Smooth.ensureCreated();
        o3 = dev/sober/gui/Smooth.LINES.reset();
        o3.quad(floatArr, dev/sober/gui/Smooth.CENTER_UV, intArr);
        o3.submit(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.CIRCLE);
          L43:
        return;
    }
    
    static void fan(class_332 class_332, float float, float float2, float[] floatArr, float[] floatArr2, int int, int int2, int int3) {
            // stack=7 locals=23 len=237
        if (int < 3) goto L376;
        if (int2 >>> 24 != 0) goto L22;
        if (int3 >>> 24 == 0) goto L376;
          L22:
        dev/sober/gui/Smooth.ensureCreated();
        f8 = 1.100000023841858 / java/lang/Math.max(0.5, dev/sober/gui/Smooth.pixelsPerUnit(class_332));
        i9 = int3 & 16777215;
        o10 = dev/sober/gui/Smooth.LINES.reset();
        i11 = 0;
          L58:
        if (i11 >= int) goto L364;
        i12 = i11 + 1 % int;
        f13 = floatArr[i11];
        f14 = floatArr2[i11];
        f15 = floatArr[i12];
        f16 = floatArr2[i12];
        new prim array[0] = float;
        new prim array[1] = float2;
        new prim array[2] = float;
        new prim array[3] = float2;
        new prim array[4] = f15;
        new prim array[5] = f16;
        new prim array[6] = f13;
        new prim array[7] = f14;
        new prim array[0] = int2;
        new prim array[1] = int2;
        new prim array[2] = int3;
        new prim array[3] = int3;
        new prim array.quad(dev/sober/gui/Smooth.CENTER_UV, 4, new prim array);
        f17 = f13 - float;
        f18 = f14 - float2;
        f19 = java/lang/Math.max(9.999999747378752e-05, (float) java/lang/Math.sqrt((double) f17 * f17 + f18 * f18));
        f20 = f15 - float;
        f21 = f16 - float2;
        f22 = java/lang/Math.max(9.999999747378752e-05, (float) java/lang/Math.sqrt((double) f20 * f20 + f21 * f21));
        new prim array[0] = f13;
        new prim array[1] = f14;
        new prim array[2] = f15;
        new prim array[3] = f16;
        new prim array[4] = f15 + f20 / f22 * f8;
        new prim array[5] = f16 + f21 / f22 * f8;
        new prim array[6] = f13 + f17 / f19 * f8;
        new prim array[7] = f14 + f18 / f19 * f8;
        new prim array[0] = int3;
        new prim array[1] = int3;
        new prim array[2] = i9;
        new prim array[3] = i9;
        new prim array.quad(dev/sober/gui/Smooth.CENTER_UV, 4, new prim array);
        i11 += 1;
        goto L58;
          L364:
        o10.submit(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.CIRCLE);
          L376:
        return;
    }
    
    static void polyline(class_332 class_332, float[] floatArr, float[] floatArr2, float[] floatArr3, int[] intArr, int int) {
            // stack=7 locals=26 len=390
        if (int < 2) goto L599;
        dev/sober/gui/Smooth.ensureCreated();
        f6 = 1.100000023841858 / java/lang/Math.max(0.5, dev/sober/gui/Smooth.pixelsPerUnit(class_332));
        o7 = dev/sober/gui/Smooth.LINES.reset();
        i8 = 0;
          L35:
        if (i8 + 1 >= int) goto L587;
        f9 = floatArr[i8];
        f10 = floatArr2[i8];
        f11 = floatArr[i8 + 1];
        f12 = floatArr2[i8 + 1];
        f13 = f11 - f9;
        f14 = f12 - f10;
        f15 = (float) java/lang/Math.sqrt((double) f13 * f13 + f14 * f14);
        if (Float.compare(f15, 9.999999747378752e-05) < 0) goto L581;
        f16 = (-f14) / f15;
        f17 = f13 / f15;
        f18 = floatArr3[i8] / 2.0f;
        f19 = floatArr3[i8 + 1] / 2.0f;
        i20 = intArr[i8];
        i21 = intArr[i8 + 1];
        i22 = i20 & 16777215;
        i23 = i21 & 16777215;
        if (i20 >>> 24 != 0) goto L192;
        if (i21 >>> 24 == 0) goto L581;
          L192:
        new prim array[0] = f9 + f16 * f18;
        new prim array[1] = f10 + f17 * f18;
        new prim array[2] = f11 + f16 * f19;
        new prim array[3] = f12 + f17 * f19;
        new prim array[4] = f11 - f16 * f19;
        new prim array[5] = f12 - f17 * f19;
        new prim array[6] = f9 - f16 * f18;
        new prim array[7] = f10 - f17 * f18;
        new prim array[0] = i20;
        new prim array[1] = i21;
        new prim array[2] = i21;
        new prim array[3] = i20;
        new prim array.quad(dev/sober/gui/Smooth.CENTER_UV, 4, new prim array);
        f24 = f18 + f6;
        f25 = f19 + f6;
        new prim array[0] = f9 + f16 * f24;
        new prim array[1] = f10 + f17 * f24;
        new prim array[2] = f11 + f16 * f25;
        new prim array[3] = f12 + f17 * f25;
        new prim array[4] = f11 + f16 * f19;
        new prim array[5] = f12 + f17 * f19;
        new prim array[6] = f9 + f16 * f18;
        new prim array[7] = f10 + f17 * f18;
        new prim array[0] = i22;
        new prim array[1] = i23;
        new prim array[2] = i21;
        new prim array[3] = i20;
        new prim array.quad(dev/sober/gui/Smooth.CENTER_UV, 4, new prim array);
        new prim array[0] = f9 - f16 * f18;
        new prim array[1] = f10 - f17 * f18;
        new prim array[2] = f11 - f16 * f19;
        new prim array[3] = f12 - f17 * f19;
        new prim array[4] = f11 - f16 * f25;
        new prim array[5] = f12 - f17 * f25;
        new prim array[6] = f9 - f16 * f24;
        new prim array[7] = f10 - f17 * f24;
        new prim array[0] = i20;
        new prim array[1] = i21;
        new prim array[2] = i23;
        new prim array[3] = i22;
        new prim array.quad(dev/sober/gui/Smooth.CENTER_UV, 4, new prim array);
          L581:
        i8 += 1;
        goto L35;
          L587:
        o7.submit(class_332, net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.CIRCLE);
          L599:
        return;
    }
    
    static void glow(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=14 locals=5 len=31
        if (int4 >>> 24 == 0) goto L53;
        if (int3 <= 0) goto L53;
        dev/sober/gui/Smooth.ensureCreated();
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.GLOW, int - int3, int2 - int3, 0.0f, 0.0f, int3 * 2, int3 * 2, 128, 128, 128, 128, int4);
          L53:
        return;
    }
    
    static void softDot(class_332 class_332, float float, float float2, float float3, int int) {
            // stack=14 locals=7 len=48
        if (int >>> 24 == 0) goto L93;
        if (Float.compare(float3, 0.0f) <= 0) goto L93;
        dev/sober/gui/Smooth.ensureCreated();
        o5 = class_332.method_51448();
        o5.pushMatrix();
        o5.translate(float, float2);
        f6 = float3 / 16.0;
        o5.scale(f6, f6);
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.GLOW, -16, -16, 0.0f, 0.0f, 32, 32, 128, 128, 128, 128, int);
        o5.popMatrix();
          L93:
        return;
    }
    
    static void horizontalGradient(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=7 locals=8 len=39
        if (int3 <= int) goto L66;
        if (int4 <= int2) goto L66;
        o7 = class_332.method_51448();
        o7.pushMatrix();
        o7.translate((float) int, (float) int4);
        o7.rotate(-1.5707963705062866);
        class_332.method_25296(0, 0, int4 - int2, int3 - int, int5, int6);
        o7.popMatrix();
          L66:
        return;
    }
    
    static void wave(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=14 locals=5 len=31
        if (int4 >>> 24 == 0) goto L53;
        if (int3 <= 0) goto L53;
        dev/sober/gui/Smooth.ensureCreated();
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.WAVE, int - int3, int2 - int3, 0.0f, 0.0f, int3 * 2, int3 * 2, 256, 256, 256, 256, int4);
          L53:
        return;
    }
    
    static void logo(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=14 locals=7 len=30
        if (int4 >>> 24 == 0) goto L54;
        dev/sober/gui/Smooth.ensureCreated();
        i5 = dev/sober/gui/Smooth.logoIndex(int3);
        i6 = dev/sober/gui/Smooth.LOGO_SIZES[i5];
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/Smooth.LOGOS[i5], int, int2, 0.0f, 0.0f, int3, int3, i6, i6, i6, i6, int4);
          L54:
        return;
    }
    
    static void brand(class_332 class_332, int int, int int2, int int3, float float, int int4) {
            // stack=14 locals=8 len=37
        if (int4 >>> 24 == 0) goto L70;
        i6 = java/lang/Math.max(8, java/lang/Math.min(384, java/lang/Math.round((float) int3 * float * dev/sober/gui/Smooth.pixelScale())));
        o7 = dev/sober/gui/Smooth.brandTexture(i6);
        if (o7 == null) goto L70;
        class_332.method_25293(net/minecraft/class_10799.field_56883, o7, int, int2, 0.0f, 0.0f, int3, int3, i6, i6, i6, i6, int4);
          L70:
        return;
    }
    
    private static class_2960 brandTexture(int int) {
            // stack=4 locals=5 len=90
        o1 = ((net/minecraft/class_2960) dev/sober/gui/Smooth.BRANDS.get(java/lang/Integer.valueOf(int)));
        if (o1 == null) goto L22;
        return o1;
          L22:
        if (dev/sober/gui/Smooth.brandSource != null) goto L118;
        if (dev/sober/gui/Smooth.brandFailed == 0) goto L36;
        return null;
          L36:
        o2 = net/minecraft/class_310.method_1551().method_1478().open(net/minecraft/class_2960.method_60655('sober', 'textures/gui/brand.png'));
        dev/sober/gui/Smooth.brandSource = net/minecraft/class_1011.method_4309(o2);
        if (o2 == null) goto L96;
        o2.close();
        goto L96;
        o3 = <stack-empty>;
        if (o2 == null) goto L94;
        o2.close();
        goto L94;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L94:
        throw o3;
          L96:
        goto L118;
        o2 = <stack-empty>;
        dev/sober/gui/Smooth.brandFailed = 1;
        dev/sober/SoberClient.LOG.error('Could not load brand logo', o2);
        return null;
          L118:
        if (dev/sober/gui/Smooth.BRANDS.size() < 12) goto L177;
        o2 = dev/sober/gui/Smooth.BRANDS.entrySet().iterator();
        net/minecraft/class_310.method_1551().method_1531().method_4615(((net/minecraft/class_2960) ((java/util/Map$Entry) o2.next()).getValue()));
        o2.remove();
          L177:
        o2 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(int)]);
        dev/sober/gui/Smooth.register(o2, dev/sober/gui/Smooth.downscale(dev/sober/gui/Smooth.brandSource, int, 1.7000000476837158));
        dev/sober/gui/Smooth.BRANDS.put(java/lang/Integer.valueOf(int), o2);
        return o2;
    }
    
    static void brandCrisp(class_332 class_332, float float, float float2, float float3, int int) {
            // stack=14 locals=13 len=93
        if (int >>> 24 == 0) goto L184;
        if (Float.compare(float3, 0.0f) <= 0) goto L184;
        i5 = java/lang/Math.max(8, java/lang/Math.min(384, java/lang/Math.round(float3 * dev/sober/gui/Smooth.pixelsPerUnit(class_332))));
        o6 = dev/sober/gui/Smooth.brandTexture(i5);
        if (o6 == null) goto L184;
        o7 = net/minecraft/class_310.method_1551().method_22683();
        f8 = (float) o7.method_4506() / (float) java/lang/Math.max(1, o7.method_4502());
        o9 = class_332.method_51448();
        new org/joml/Vector2f();
        o10 = o9.transformPosition(float, float2, new org/joml/Vector2f());
        i11 = java/lang/Math.round(o10.x * f8);
        i12 = java/lang/Math.round(o10.y * f8);
        o9.pushMatrix();
        o9.identity();
        o9.scale(1.0f / f8, 1.0f / f8);
        class_332.method_25293(net/minecraft/class_10799.field_56883, o6, i11, i12, 0.0f, 0.0f, i5, i5, i5, i5, i5, i5, int);
        o9.popMatrix();
          L184:
        return;
    }
    
    static float pixelsPerUnit(class_332 class_332) {
            // stack=5 locals=5 len=53
        o1 = class_332.method_51448();
        d2 = java/lang/Math.max(java/lang/Math.sqrt((double) o1.m00() * o1.m00() + o1.m01() * o1.m01()), java/lang/Math.sqrt((double) o1.m10() * o1.m10() + o1.m11() * o1.m11()));
        if (Double.compare(d2, 0.01) > 0) goto L65;
        d2 = 1.0;
          L65:
        o4 = net/minecraft/class_310.method_1551().method_22683();
        return (float) d2 * (double) o4.method_4506() / (double) java/lang/Math.max(1, o4.method_4502());
    }
    
    static class_2960 brandStep(float float, boolean boolean) {
            // stack=4 locals=7 len=53
        i2 = dev/sober/gui/Smooth.BRAND_STEPS[dev/sober/gui/Smooth.BRAND_STEPS.length - 1];
        o3 = dev/sober/gui/Smooth.BRAND_STEPS;
        i4 = o3.length;
        i5 = 0;
          L22:
        if (i5 >= i4) goto L55;
        i6 = o3[i5];
        if (Float.compare((float) i6, float) < 0) goto L49;
        i2 = i6;
        goto L55;
          L49:
        i5 += 1;
        goto L22;
          L55:
        if (dev/sober/gui/Smooth.brandSource != null) goto L70;
        if (dev/sober/gui/Smooth.brandTexture(i2) != null) goto L70;
        return null;
          L70:
        o3 = i2;
        if (boolean == 0) goto L82;
        goto L85;
          L82:
          L85:
        return ((net/minecraft/class_2960) dev/sober/gui/Smooth.BRAND_STEP.computeIfAbsent(java/lang/Integer.valueOf(o3), [lambda: apply(o3, boolean)]));
    }
    
    private static class_1011 downscale(class_1011 class_1011, int int, float float) {
            // stack=8 locals=31 len=232
        i3 = class_1011.method_4307();
        i4 = class_1011.method_4323();
        f5 = (float) i3 / (float) int;
        f6 = (float) i4 / (float) int;
        new net/minecraft/class_1011(int, int, 0);
        o7 = new net/minecraft/class_1011(int, int, 0);
        i8 = 0;
          L41:
        if (i8 >= int) goto L404;
        f9 = (float) i8 * f6;
        f10 = f9 + f6;
        i11 = 0;
          L65:
        if (i11 >= int) goto L398;
        f12 = (float) i11 * f5;
        f13 = f12 + f5;
        d14 = 0.0;
        d16 = 0.0;
        d18 = 0.0;
        d20 = 0.0;
        d22 = 0.0;
        i24 = (int) f9;
          L106:
        if (i24 >= java/lang/Math.min(i4, (int) java/lang/Math.ceil((double) f10))) goto L293;
        f25 = java/lang/Math.min(f10, (float) i24 + 1) - java/lang/Math.max(f9, (float) i24);
        i26 = (int) f12;
          L149:
        if (i26 >= java/lang/Math.min(i3, (int) java/lang/Math.ceil((double) f13))) goto L287;
        f27 = f25 * java/lang/Math.min(f13, (float) i26 + 1) - java/lang/Math.max(f12, (float) i26);
        i28 = class_1011.method_61940(i26, i24);
        d29 = (double) i28 >>> 24 / 255.0 * (double) f27;
        d14 = d14 + d29;
        d16 = d16 + (double) i28 >> 16 & 255 * d29;
        d18 = d18 + (double) i28 >> 8 & 255 * d29;
        d20 = d20 + (double) i28 & 255 * d29;
        d22 = d22 + (double) f27;
        i26 += 1;
        goto L149;
          L287:
        i24 += 1;
        goto L106;
          L293:
        if (Double.compare(d14, 0.0) <= 0) goto L382;
        if (Double.compare(d22, 0.0) <= 0) goto L382;
        i24 = (int) java/lang/Math.round(java/lang/Math.min(1.0, d14 / d22 * (double) float) * 255.0);
        o7.method_61941(i11, i8, i24 << 24 | (int) java/lang/Math.round(d16 / d14) << 16 | (int) java/lang/Math.round(d18 / d14) << 8 | (int) java/lang/Math.round(d20 / d14));
        goto L392;
          L382:
        o7.method_61941(i11, i8, 0);
          L392:
        i11 += 1;
        goto L65;
          L398:
        i8 += 1;
        goto L41;
          L404:
        return o7;
    }
    
    private static /*syn*/ class_2960 lambda$brandStep$2(int int, boolean boolean, Integer integer) {
            // stack=6 locals=6 len=48
        o3 = dev/sober/gui/Smooth.downscale(dev/sober/gui/Smooth.brandSource, int, 1.7000000476837158);
        if (boolean == 0) goto L68;
        i4 = 0;
          L18:
        if (i4 >= int) goto L68;
        i5 = 0;
          L27:
        if (i5 >= int) goto L62;
        o3.method_61941(i5, i4, o3.method_61940(i5, i4) & -16777216 | 16777215);
        i5 += 1;
        goto L27;
          L62:
        i4 += 1;
        goto L18;
          L68:
        if (boolean == 0) goto L80;
        goto L83;
          L80:
          L83:
        i4 = net/minecraft/class_2960.method_60655('white_', [lambda: makeConcatWithConstants('step_', int)]);
        dev/sober/gui/Smooth.register(i4, o3);
        return i4;
    }
    
    private static /*syn*/ class_2960 lambda$lens$1(int int, int int2, int int3, Integer integer) {
            // stack=7 locals=22 len=236
        i4 = int * 2 * int2;
        new net/minecraft/class_1011(i4, i4, 0);
        o5 = new net/minecraft/class_1011(i4, i4, 0);
        f6 = (float) i4 / 2.0f;
        f7 = (float) int2;
        i8 = 0;
          L35:
        if (i8 >= i4) goto L406;
        i9 = 0;
          L45:
        if (i9 >= i4) goto L400;
        f10 = (float) i8 + 0.5 - f6;
        f11 = (float) i9 + 0.5 - f6;
        f12 = (float) java/lang/Math.sqrt((double) f10 * f10 + f11 * f11);
        f13 = dev/sober/gui/Smooth.clamp(f6 - f12 + 0.5);
        f14 = 0.0f;
        if (Float.compare(f13, 0.0f) <= 0) goto L368;
        f15 = java/lang/Math.min(f13, dev/sober/gui/Smooth.clamp(f12 - f6 - f7 + 0.5));
        f16 = java/lang/Math.min(dev/sober/gui/Smooth.clamp(f6 - f7 - f12 + 0.5), dev/sober/gui/Smooth.clamp(f12 - f6 - f7 * 2.0f + 0.5));
        if (Float.compare(f12, 0.0010000000474974513) <= 0) goto L196;
        goto L197;
          L196:
          L197:
        f17 = 0.0f;
        f18 = f11 / f6;
        if (int3 != 0) goto L307;
        f19 = f15 * 0.1599999964237213 + 0.6200000047683716 * (float) java/lang/Math.pow((double) java/lang/Math.max(0.0f, f17), 2.2);
        f20 = f16 * 0.03999999910593033 + 0.10000000149011612 * java/lang/Math.max(0.0f, f17);
        f21 = f13 * 0.08500000089406967 * (float) java/lang/Math.pow((double) dev/sober/gui/Smooth.clamp(0.30000001192092896 - f18 / 1.2999999523162842), 1.7);
        f14 = 1.0f - 1.0f - f19 * 1.0f - f20 * 1.0f - f21;
        goto L368;
          L307:
        if (int3 != 1) goto L339;
        f14 = f15 * 0.550000011920929 * (float) java/lang/Math.pow((double) java/lang/Math.max(0.0f, (-f17)), 2.0);
        goto L368;
          L339:
        f14 = f13 * 0.10999999940395355 * (float) java/lang/Math.pow((double) dev/sober/gui/Smooth.clamp(f18 - 0.10000000149011612 / 0.8999999761581421), 2.0);
          L368:
        o5.method_61941(i8, i9, java/lang/Math.round(dev/sober/gui/Smooth.clamp(f14) * 255.0) << 24 | 16777215);
        i9 += 1;
        goto L45;
          L400:
        i8 += 1;
        goto L35;
          L406:
        i8 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(int3, int, int2)]);
        dev/sober/gui/Smooth.register(i8, o5);
        return i8;
    }
    
    private static /*syn*/ class_2960 lambda$disc$0(int int, int int2, boolean boolean, Integer integer) {
            // stack=5 locals=14 len=114
        i4 = int * 2 * int2;
        new net/minecraft/class_1011(i4, i4, 0);
        o5 = new net/minecraft/class_1011(i4, i4, 0);
        f6 = (float) i4 / 2.0f;
        f7 = f6 - (float) int2;
        i8 = 0;
          L38:
        if (i8 >= i4) goto L175;
        i9 = 0;
          L48:
        if (i9 >= i4) goto L169;
        f10 = (float) i8 + 0.5 - f6;
        f11 = (float) i9 + 0.5 - f6;
        f12 = (float) java/lang/Math.sqrt((double) f10 * f10 + f11 * f11);
        f13 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f6 - f12 + 0.5));
        if (boolean == 0) goto L140;
        f13 = java/lang/Math.min(f13, java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f12 - f7 + 0.5)));
          L140:
        o5.method_61941(i8, i9, java/lang/Math.round(f13 * 255.0) << 24 | 16777215);
        i9 += 1;
        goto L48;
          L169:
        i8 += 1;
        goto L38;
          L175:
        if (boolean == 0) goto L187;
        goto L190;
          L187:
          L190:
        i8 = net/minecraft/class_2960.method_60655('ring_', [lambda: makeConcatWithConstants('disc_', int, int2)]);
        dev/sober/gui/Smooth.register(i8, o5);
        return i8;
    }
    
    static void <clinit>() {
            // stack=5 locals=1 len=188
        dev/sober/gui/Smooth.CIRCLE = net/minecraft/class_2960.method_60655('sober', 'dynamic/circle');
        dev/sober/gui/Smooth.GLOW = net/minecraft/class_2960.method_60655('sober', 'dynamic/glow');
        new prim array[0] = 512;
        new prim array[1] = 256;
        new prim array[2] = 128;
        new prim array[3] = 64;
        new prim array[4] = 32;
        new prim array[5] = 16;
        dev/sober/gui/Smooth.LOGO_SIZES = new prim array;
        /* new net/minecraft/class_2960[] */
        dev/sober/gui/Smooth.LOGOS = new array;
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        new array[0] = net/minecraft/class_10799.field_56864;
        dev/sober/gui/Smooth.SDF = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'pipeline/sdf_shape')).withFragmentShader(net/minecraft/class_2960.method_60655('sober', 'core/sdf_shape')).build();
        new dev/sober/gui/GuiBatch();
        dev/sober/gui/Smooth.SDF_BATCH = new dev/sober/gui/GuiBatch();
        i0 = 0;
          L125:
        if (i0 >= dev/sober/gui/Smooth.LOGO_SIZES.length) goto L159;
        dev/sober/gui/Smooth.LOGOS[i0] = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/gui/Smooth.LOGO_SIZES[i0])]);
        i0 += 1;
        goto L125;
          L159:
        dev/sober/gui/Smooth.WAVE = net/minecraft/class_2960.method_60655('sober', 'dynamic/wave');
        dev/sober/gui/Smooth.TRIANGLE = net/minecraft/class_2960.method_60655('sober', 'dynamic/triangle');
        new java/util/HashMap();
        dev/sober/gui/Smooth.RINGS = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/Smooth.DISCS = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/Smooth.LENSES = new java/util/HashMap();
        new java/util/LinkedHashMap();
        dev/sober/gui/Smooth.BRANDS = new java/util/LinkedHashMap();
        new dev/sober/gui/GuiBatch();
        dev/sober/gui/Smooth.BATCH = new dev/sober/gui/GuiBatch();
        new dev/sober/gui/GuiQuads();
        dev/sober/gui/Smooth.LINES = new dev/sober/gui/GuiQuads();
        new prim array[0] = 0.5;
        new prim array[1] = 0.5;
        new prim array[2] = 0.5;
        new prim array[3] = 0.5;
        new prim array[4] = 0.5;
        new prim array[5] = 0.5;
        new prim array[6] = 0.5;
        new prim array[7] = 0.5;
        dev/sober/gui/Smooth.CENTER_UV = new prim array;
        new prim array[0] = 32;
        new prim array[1] = 48;
        new prim array[2] = 64;
        new prim array[3] = 96;
        new prim array[4] = 128;
        new prim array[5] = 192;
        new prim array[6] = 256;
        new prim array[7] = 384;
        dev/sober/gui/Smooth.BRAND_STEPS = new prim array;
        new java/util/HashMap();
        dev/sober/gui/Smooth.BRAND_WHITE = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/Smooth.BRAND_STEP = new java/util/HashMap();
        return;
    }
}
