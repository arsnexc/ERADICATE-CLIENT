// === dev/sober/gui/Silver   (dev/sober/gui/Silver.class)
 class Silver extends java/lang/Object {
    static final SharpTexture bg;
    static final long start;
    static final SharpTexture mistA;
    static final SharpTexture mistB;
    static final SharpTexture stream;
    static final SharpTexture lake;
    static final SharpTexture saturn;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static double coord(double double, Object object, float float) {
            // stack=4 locals=4 len=9
        if (object != null) goto L11;
        goto L12;
          L11:
          L12:
        return double;
    }
    
    static int minutes() {
            // stack=4 locals=0 len=7
        return (int) java/lang/System.nanoTime() - dev/sober/gui/Silver.start / 60000000000;
    }
    
    static String elapsed() {
            // stack=3 locals=1 len=16
        i0 = dev/sober/gui/Silver.minutes();
        if (i0 <= 59) goto L26;
        goto L32;
          L26:
          L32:
        return [lambda: makeConcatWithConstants(i0)];
    }
    
    static int fps() {
            // stack=1 locals=0 len=3
        return net/minecraft/class_310.method_1551().method_47599();
    }
    
    static int align(int int, float float) {
            // stack=4 locals=2 len=12
        return java/lang/Math.min(int, java/lang/Math.round(0.13600000739097595 * (float) int + 132.0 * float));
    }
    
    static float scale(int int, int int2) {
            // stack=3 locals=2 len=10
        return java/lang/Math.min((float) int / 770.0, (float) int2 / 358.0);
    }
    
    static void launch(class_332 class_332, int int, int int2) {
            // stack=8 locals=6 len=56
        f3 = 1.776833176612854;
        f4 = java/lang/Math.max((float) int, (float) int2 * f3);
        f5 = f4 / f3;
        dev/sober/gui/Silver.bg.draw(class_332, (float) int - f4 * 0.550000011920929, (float) int2 - f5 * 0.25, f4, f5, 1);
        dev/sober/gui/Silver.motion(class_332, (float) int - f4 * 0.550000011920929, (float) int2 - f5 * 0.25, f4 / 1672.0, (double) java/lang/System.nanoTime() - dev/sober/gui/Silver.start * 1e-09);
        return;
    }
    
    static int white(float float) {
            // stack=3 locals=1 len=11
        return java/lang/Math.min(255, java/lang/Math.max(0, (int) float)) << 24 | 16777215;
    }
    
    static double cycle(double double) {
            // stack=4 locals=2 len=5
        return double - java/lang/Math.floor(double);
    }
    
    static void motion(class_332 class_332, float float, float float2, float float3, double double) {
            // stack=12 locals=20 len=534
        i6 = 0;
          L3:
        if (i6 >= 5) goto L149;
        f7 = (float) dev/sober/gui/Silver.cycle(double * 0.009 + (double) i6 * 0.0017 + (double) i6 * 0.217);
        f8 = 360.0 + f7 * 1460.0;
        f9 = (float) 735 + 73 * i6 % 3 + 18.0 * (float) java/lang/Math.sin(double * 0.25 + (double) i6);
        if (i6 % 2 != 0) goto L92;
        goto L95;
          L92:
          L95:
        dev/sober/gui/Silver.mistB.draw(class_332, float + f8 - 310.0 * float3, float2 + f9 - 85.0 * float3, 620.0 * float3, 182.0 * float3, dev/sober/gui/Silver.white((float) 118.0 * java/lang/Math.sin(3.141592653589793 * (double) f7)));
        i6 += 1;
        goto L3;
          L149:
        dev/sober/gui/Silver.mistB.draw(class_332, float + 609.0 + 55.0 * (float) java/lang/Math.sin(double * 0.13) * float3, float2 + 522.0 * float3, 356.0 * float3, 121.0 * float3, 1660944383);
        i6 = 0;
          L195:
        if (i6 >= 4) goto L429;
        f7 = double * 0.235 + (double) i6 * 3.141592653589793 / 2.0;
        f9 = 0;
          L224:
        if (f9 >= 12) goto L423;
        d10 = f7 - (double) f9 * 0.009;
        d12 = java/lang/Math.cos(d10);
        d14 = java/lang/Math.sin(d10);
        f16 = (float) 1196.0 + 429.0 * d12 + 19.0 * d14;
        f17 = (float) 210.0 - 163.0 * d12 + 50.0 * d14;
        if (Double.compare(d14, 0.0) >= 0) goto L320;
        if (Float.compare(f16, 951.0) <= 0) goto L320;
        if (Float.compare(f16, 1407.0) < 0) goto L417;
          L320:
        if (Float.compare(f16, 1200.0) <= 0) goto L347;
        if (Float.compare(f16, 1510.0) >= 0) goto L347;
        if (Float.compare(f17, 135.0) <= 0) goto L347;
        goto L417;
          L347:
        f18 = float + f16 * float3;
        f19 = float2 + f17 * float3;
        if (f9 != 0) goto L379;
        goto L380;
          L379:
          L380:
        dev/sober/gui/Smooth.softDot(f18, f19, float3, 6 * (float) 2, dev/sober/gui/Silver.white((float) 220 - f9 * 17));
        if (f9 != 0) goto L417;
        dev/sober/gui/Smooth.softDot(class_332, f18, f19, 16.0 * float3, 1778384895);
          L417:
        f9 += 1;
        goto L224;
          L423:
        i6 += 1;
        goto L195;
          L429:
        i6 = 0;
          L432:
        if (i6 >= 48) goto L632;
        f7 = dev/sober/gui/Silver.cycle((double) i6 * 0.61803399 + double * 0.59 + 0.039 * (double) i6 % 7);
        f9 = (float) 0.32 * f7 + 0.68 * f7 * f7;
        d10 = 565.0 + 313.0 * f9;
        f11 = (float) 1252 + i6 * 23 % 57 - 12.0 * (float) 1.0 - java/lang/Math.exp((double) (-f9) * 15.0) + 2.0f * (float) java/lang/Math.sin(double * 3.0 + (double) i6);
        d12 = 15.0 + 54.0 * f9 * 1.0f + (float) i6 % 4 * 0.1599999964237213;
        dev/sober/gui/Silver.stream.draw(class_332, float + f11 - 3.0 * float3, float2 + d10 - d12 * 0.5 * float3, (float) 5 + i6 % 5 * float3, d12 * float3, dev/sober/gui/Silver.white((float) 166.0 * java/lang/Math.sin(3.141592653589793 * f7)));
        i6 += 1;
        goto L432;
          L632:
        i6 = 0;
          L635:
        if (i6 >= 17) goto L744;
        f7 = (float) dev/sober/gui/Silver.cycle(double * 0.54 + (double) i6 * 0.371);
        if (i6 % 2 != 0) goto L677;
        goto L678;
          L677:
          L678:
        dev/sober/gui/Smooth.softDot(float, 1267.0 + 1 + (float) 1 * 15 + i6 * 3 * f7 * float3, float2 + 865.0 - 49.0 * f7 + 19.0 * f7 * f7 * float3, 6.0 + 20.0 * f7 * float3, dev/sober/gui/Silver.white(97.0 * 1.0f - f7));
        i6 += 1;
        goto L635;
          L744:
        i6 = 0;
          L747:
        if (i6 >= 64) goto L907;
        f7 = (float) dev/sober/gui/Silver.cycle(double * 0.012 + 0.002 * (double) i6 % 6 + (double) i6 * 0.75487766);
        f8 = float + float3 * (float) 1672.0 * dev/sober/gui/Silver.cycle((double) i6 * 0.618034) + 19.0 * java/lang/Math.sin(double * 0.29 + (double) i6) + (double) f7 * 23.0;
        f9 = float2 + 941.0 * float3 * 1.0f - f7;
        d10 = (float) 85.0 + 56.0 * java/lang/Math.sin(double * 0.71 + (double) i6) * java/lang/Math.sin((double) f7 * 3.141592653589793);
        dev/sober/gui/Smooth.softDot(class_332, f8, f9, float3 * (float) 2 + i6 % 4, dev/sober/gui/Silver.white(d10));
        i6 += 1;
        goto L747;
          L907:
        return;
    }
    
    static void card(class_332 class_332, float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=10 locals=14 len=187
        i7 = java/lang/Math.round(float) + 3;
        i8 = java/lang/Math.round(float2) - 1;
        i9 = java/lang/Math.round(float3) - 6;
        f10 = java/lang/Math.max(float4, float5 * 0.550000011920929);
        d11 = (double) java/lang/System.nanoTime() * 1e-09;
        dev/sober/gui/Smooth.rect(class_332, i7, i8, i9, 26, 10, (int) float6 * 82.0 << 24 | 394760);
        dev/sober/gui/Smooth.rect(class_332, i7 + 1, i8 + 1, i9 - 2, 24, 9, dev/sober/gui/Silver.white(float6 * 6.0 + float5 * 11.0 + float4 * 18.0));
        dev/sober/gui/Smooth.outline(class_332, i7, i8, i9, 26, 10, dev/sober/gui/Silver.white(float6 * 28.0 + 48.0 * float5 + float4 * 99.0));
        dev/sober/gui/Smooth.softDot(class_332, (float) i7 + 14, (float) i8 + 13, 12.0, dev/sober/gui/Silver.white(float6 * 19.0 + float5 * 35.0 + float4 * 42.0));
        if (Float.compare(f10, 0.019999999552965164) <= 0) goto L327;
        f13 = (float) i7 + 14 + (float) i9 - 28 * 0.5 + 0.47999998927116394 * (float) java/lang/Math.sin(0.91 * d11 + (double) float * 0.01 + (double) float2 * 0.025);
        dev/sober/gui/Smooth.softDot(class_332, f13, (float) i8 + 1, 8.0, dev/sober/gui/Silver.white(float6 * f10 * 78.0));
        dev/sober/gui/Smooth.rect(class_332, (int) f13 - 7, i8, 14, 1, 0, dev/sober/gui/Silver.white(float6 * f10 * 167.0));
        dev/sober/gui/Smooth.softDot(class_332, (float) i7 + i9 - 19, (float) i8 + 13, 13.0, 1459617791);
          L327:
        return;
    }
    
    static void landscape(class_332 class_332, int int, int int2, float float) {
            // stack=10 locals=10 len=148
        f4 = java/lang/Math.max((float) int / 1672.0, (float) int2 / 941.0);
        dev/sober/gui/Silver.lake.draw(class_332, (float) int - 1672.0 * f4 / 2.0f, (float) int2 - 941.0 * f4 * 0.2800000011920929, 1672.0 * f4, 941.0 * f4, dev/sober/gui/Silver.white(float * 255.0));
        dev/sober/gui/Smooth.rect(class_332, 0, 0, int, int2, 0, (int) float * 91.0 << 24 | 264208);
        d5 = (double) java/lang/System.nanoTime() * 1e-09;
        i7 = 0;
          L97:
        if (i7 >= 36) goto L244;
        f8 = (float) dev/sober/gui/Silver.cycle((double) i7 * 0.618 + d5 * 0.016 + (double) i7 % 4 * 0.004);
        f9 = (float) 0.025 + 0.16 * dev/sober/gui/Silver.cycle((double) i7 * 0.4142) + 0.012 * java/lang/Math.sin(d5 * 0.3 + (double) i7);
        if (i7 % 2 != 0) goto L188;
        goto L192;
          L188:
          L192:
        dev/sober/gui/Smooth.softDot((float) int, f9 * 1.0f - f9, (float) int2 * 1.0f - f8, java/lang/Math.max(1.0f, f4 * (float) 3 + i7 % 4), dev/sober/gui/Silver.white((float) (double) float * 159.0 * java/lang/Math.sin(3.141592653589793 * (double) f8)));
        i7 += 1;
        goto L97;
          L244:
        return;
    }
    
    static void glass(class_332 class_332, int int, int int2, int int3, int int4, float float) {
            // stack=10 locals=6 len=24
        if (int3 < 100) goto L43;
        if (int4 < 80) goto L43;
        if (Float.compare(float, 0.0f) <= 0) goto L43;
        dev/sober/gui/Silver.sky(class_332, int, int2, int3, int4, float, (double) java/lang/System.nanoTime() - dev/sober/gui/Silver.start * 1e-09);
          L43:
        return;
    }
    
    static void sky(class_332 class_332, int int, int int2, int int3, int int4, float float, double double) {
            // stack=13 locals=18 len=478
        f8 = java/lang/Math.min((float) int3 / 672.0, (float) int4 / 314.0);
        i9 = 0;
          L21:
        if (i9 >= 68) goto L256;
        f10 = (float) int + (float) int3 * 0.04500000178813934 + 0.9100000262260437 * (float) dev/sober/gui/Silver.cycle((double) i9 * 0.618034);
        f11 = (float) int2 + (float) int4 * 0.05000000074505806 + 0.8999999761581421 * (float) dev/sober/gui/Silver.cycle((double) i9 * 0.754878 + 0.15);
        f12 = float * (float) 0.67 + 0.33 * java/lang/Math.sin(double * 1.0 + (double) i9 % 4 * 0.27 + (double) i9 * 7.8);
        if (Double.compare((double) f10, (double) int + (double) int3 * 0.29) <= 0) goto L184;
        if (Double.compare((double) f11, (double) int2 + (double) int4 * 0.28) <= 0) goto L184;
        if (Double.compare((double) f11, (double) int2 + (double) int4 * 0.92) >= 0) goto L184;
        f12 = f12 * 0.23999999463558197;
          L184:
        if (i9 % 6 != 0) goto L204;
        goto L207;
          L204:
          L207:
        dev/sober/gui/Smooth.softDot(f10, f11, f8, 3.0 * 1.399999976158142, dev/sober/gui/Silver.white(f12 * 214.0));
        if (i9 % 9 != 0) goto L250;
        dev/sober/gui/Smooth.softDot(class_332, f10, f11, 6.0 * f8, dev/sober/gui/Silver.white(f12 * 70.0));
          L250:
        i9 += 1;
        goto L21;
          L256:
        i9 = 45.0 * f8;
        f10 = (float) int + (float) int3 * 0.17499999701976776;
        f11 = (float) int2 + (float) int4 * 0.12600000202655792 + 3.0 * f8 * (float) java/lang/Math.sin(double * 0.44);
        dev/sober/gui/Silver.saturn.draw(class_332, f10 - i9, f11 - i9 * 7.0 / 12.0, i9 * 2.0f, i9 * 7.0 / 6.0, dev/sober/gui/Silver.white(218.0 * float));
        f12 = double * 0.49;
        dev/sober/gui/Smooth.softDot(class_332, f10 + 36.0 * f8 * (float) java/lang/Math.cos(f12), f11 + f8 * (float) 7.0 * java/lang/Math.sin(f12) - 10.0 * java/lang/Math.cos(f12), 3.0 * f8, dev/sober/gui/Silver.white(224.0 * float));
        i14 = 0;
          L421:
        if (i14 >= 5) goto L622;
        f15 = (float) dev/sober/gui/Silver.cycle(double * 0.019 + 0.004 * (double) i14 + (double) i14 * 0.371 + 0.18);
        if (i14 % 2 != 0) goto L480;
        goto L484;
          L480:
          L484:
        f16 = (float) int3 + 0.03200000151991844 * 0.550000011920929 + f15 * 1.0f - f15;
        if (i14 % 2 != 0) goto L508;
        goto L511;
          L508:
          L511:
        f17 = (float) int4 + 0.7099999785423279 * 0.017999999225139618 + 0.026000000536441803 * (float) java/lang/Math.sin(double * 0.34 + (double) i14);
        if (i14 % 2 != 0) goto L547;
        goto L550;
          L547:
          L550:
        if (i14 % 2 != 0) goto L593;
        goto L595;
          L593:
          L595:
        class_332.draw(f16, java/lang/Math.max((float) int2 + 2.0f * f8, f17), (float) int3 * 0.38499999046325684, (float) int4 * 0.23499999940395355, float, dev/sober/gui/Silver.white((float) (double) 166 * (float) 113 * java/lang/Math.sin((double) f15 * 3.141592653589793)));
        i14 += 1;
        goto L421;
          L622:
        i14 = (float) dev/sober/gui/Silver.cycle(double + 0.28 / 4.6) * 3.6;
        if (Float.compare(i14, 1.0f) >= 0) goto L820;
        f15 = (float) int + (float) int3 * 0.8349999785423279 - 0.36000001430511475 * i14;
        f16 = (float) int2 + (float) int4 * 0.08699999749660492 + 0.1550000011920929 * i14;
        f17 = float * (float) java/lang/Math.sin((double) i14 * 3.141592653589793);
        new prim array[0] = f15;
        new prim array[1] = f16 - f8 * 0.6499999761581421;
        new prim array[2] = f15 + 68.0 * f8;
        new prim array[3] = f16 - 14.0 * f8;
        new prim array[4] = f15;
        new prim array[5] = f16 + f8 * 0.6499999761581421;
        dev/sober/gui/Smooth.polygon(6, new prim array, dev/sober/gui/Silver.white(164.0 * f17));
        dev/sober/gui/Smooth.softDot(class_332, f15, f16, 6.0 * f8, dev/sober/gui/Silver.white(108.0 * f17));
        dev/sober/gui/Smooth.softDot(class_332, f15, f16, 2.0f * f8, dev/sober/gui/Silver.white(255.0 * f17));
          L820:
        dev/sober/gui/Storm.draw(class_332, int, int2, int3, int4, float, double);
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=33
        new dev/sober/gui/SharpTexture('textures/brand/eclipse.png');
        dev/sober/gui/Silver.bg = new dev/sober/gui/SharpTexture('textures/brand/eclipse.png');
        dev/sober/gui/Silver.start = java/lang/System.nanoTime();
        new dev/sober/gui/SharpTexture('textures/brand/veil0.png');
        dev/sober/gui/Silver.mistA = new dev/sober/gui/SharpTexture('textures/brand/veil0.png');
        new dev/sober/gui/SharpTexture('textures/brand/veil1.png');
        dev/sober/gui/Silver.mistB = new dev/sober/gui/SharpTexture('textures/brand/veil1.png');
        new dev/sober/gui/SharpTexture('textures/brand/veil2.png');
        dev/sober/gui/Silver.stream = new dev/sober/gui/SharpTexture('textures/brand/veil2.png');
        new dev/sober/gui/SharpTexture('textures/brand/valley.png');
        dev/sober/gui/Silver.lake = new dev/sober/gui/SharpTexture('textures/brand/valley.png');
        new dev/sober/gui/SharpTexture('textures/brand/saturn.png');
        dev/sober/gui/Silver.saturn = new dev/sober/gui/SharpTexture('textures/brand/saturn.png');
        return;
    }
}
