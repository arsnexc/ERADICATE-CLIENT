// === dev/sober/render/Glow   (dev/sober/render/Glow.class)
final class Glow extends java/lang/Object {
    static final int DOT;
    static final int SPARK;
    static final int RIBBON;
    static final int RING;
    static final int PUFF;
    static final int FLAKE;
    private static final int SIZE;
    static float body;
    static float lightScale;
    private static float pass;
    private static boolean tintPass;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static class_1011 texture(String s) {
            // stack=18 locals=37 len=477
        new net/minecraft/class_1011(128, 128, 0);
        o1 = new net/minecraft/class_1011(128, 128, 0);
        i2 = 0;
          L17:
        if (i2 >= 128) goto L1006;
        i3 = 0;
          L26:
        if (i3 >= 128) goto L1000;
        d4 = (double) i3 + 0.5 / 128.0 * 2.0 - 1.0;
        d6 = (double) i2 + 0.5 / 128.0 * 2.0 - 1.0;
        d8 = java/lang/Math.sqrt(d4 * d4 + d6 * d6);
        o12 = s;
        i13 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o12.equals('dot') == 0) goto L225;
        i13 = 0;
        goto L225;
        if (o12.equals('spark') == 0) goto L225;
        i13 = 1;
        goto L225;
        if (o12.equals('ribbon') == 0) goto L225;
        i13 = 2;
        goto L225;
        if (o12.equals('ring') == 0) goto L225;
        i13 = 3;
        goto L225;
        if (o12.equals('flake') == 0) goto L225;
        i13 = 4;
          L225:
        switch (i13) {
          // (switch bodies unparsed)
        }
          L260:
        d10 = java/lang/Math.exp((-d8) * d8 * 9.0) * 0.75 + java/lang/Math.exp((-d8) * d8 * 40.0) * 0.6 + java/lang/Math.exp((-d8) * d8 * 3.2) * 0.22 * dev/sober/render/Glow.edge(d8);
        goto L960;
          L324:
        d14 = java/lang/Math.abs(d4);
        d16 = java/lang/Math.abs(d6);
        d18 = java/lang/Math.exp((-d14) * 26.0) * java/lang/Math.exp((-d16) * 3.2) + java/lang/Math.exp((-d16) * 26.0) * java/lang/Math.exp((-d14) * 3.2);
        d10 = d18 * 0.9 + java/lang/Math.exp((-d8) * d8 * 60.0) * 0.9 + java/lang/Math.exp((-d8) * d8 * 9.0) * 0.3 * dev/sober/render/Glow.edge(d8);
        goto L960;
          L436:
        d14 = java/lang/Math.abs(d6);
        d10 = java/lang/Math.exp((-d14) * d14 * 7.0) * 0.55 + java/lang/Math.exp((-d14) * d14 * 60.0) * 0.6;
        d10 = d10 * java/lang/Math.min(1.0, 1.0 - d14 * 6.0);
        goto L960;
          L500:
        d14 = d8 - 0.78;
        if (Double.compare(d8, 0.78) >= 0) goto L561;
        goto L562;
          L561:
          L562:
        d10 = 0.06 * d8 + 0.0 * dev/sober/render/Glow.edge(d8);
        goto L960;
          L574:
        d14 = 9.0;
        d16 = 0;
          L582:
        if (d16 >= 6) goto L800;
        d17 = (double) d16 * 3.141592653589793 / 3.0;
        d19 = java/lang/Math.cos(d17);
        d21 = java/lang/Math.sin(d17);
        d14 = java/lang/Math.min(d14, dev/sober/render/Glow.segment(d4, d6, 0.0, 0.0, d19 * 0.86, d21 * 0.86));
        new prim array[0] = 0.42;
        new prim array[1] = 0.64;
        o23 = new prim array;
        i24 = o23.length;
        i25 = 0;
          L669:
        if (i25 >= i24) goto L794;
        d26 = o23[i25];
        d28 = d19 * d26;
        d30 = d21 * d26;
        if (Double.compare(d26, 0.5) >= 0) goto L712;
        goto L715;
          L712:
          L715:
        d32 = 0.16;
        i34 = 1;
          L720:
        if (i34 > 1) goto L788;
        d35 = d17 + (double) i34 * 3.141592653589793 / 4.0;
        d14 = java/lang/Math.min(d14, dev/sober/render/Glow.segment(d4, d6, d28, d30, d28 + java/lang/Math.cos(d35) * d32, d30 + java/lang/Math.sin(d35) * d32));
        i34 += 2;
        goto L720;
          L788:
        i25 += 1;
        goto L669;
          L794:
        d16 += 1;
        goto L582;
          L800:
        d10 = java/lang/Math.exp((-d14) * d14 / 0.0012) * 0.95 + java/lang/Math.exp((-d14) * d14 / 0.012) * 0.35 + java/lang/Math.exp((-d8) * d8 * 12.0) * 0.25 * dev/sober/render/Glow.edge(d8);
        goto L960;
          L864:
        d14 = 0.5 + 0.25 * java/lang/Math.sin(d4 * 7.1 + d6 * 3.3) * java/lang/Math.sin(d6 * 5.7 - d4 * 2.1) + 0.12 * java/lang/Math.sin(d4 * 17.0 + d6 * 13.0);
        d10 = java/lang/Math.exp((-d8) * d8 * 3.5) * 0.55 + 0.45 * d14 * dev/sober/render/Glow.edge(d8);
          L960:
        o12 = (int) java/lang/Math.round(java/lang/Math.max(0.0, java/lang/Math.min(1.0, d10)) * 255.0);
        o1.method_61941(i3, i2, o12 << 24 | 16777215);
        i3 += 1;
        goto L26;
          L1000:
        i2 += 1;
        goto L17;
          L1006:
        return o1;
    }
    
    private static double segment(double double, double double2, double double3, double double4, double double5, double double6) {
            // stack=12 locals=22 len=57
        d12 = double5 - double3;
        d14 = double6 - double4;
        d16 = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double - double3 * d12 + double2 - double4 * d14 / d12 * d12 + d14 * d14));
        d18 = double - double3 - d12 * d16;
        d20 = double2 - double4 - d14 * d16;
        return java/lang/Math.sqrt(d18 * d18 + d20 * d20);
    }
    
    private static double edge(double double) {
            // stack=6 locals=2 len=14
        if (Double.compare(double, 1.0) < 0) goto L10;
        goto L21;
          L10:
          L21:
        return java/lang/Math.min(1.0, 1.0 - double * 8.0);
    }
    
    static int argb(int int, float float) {
            // stack=3 locals=3 len=17
        i2 = java/lang/Math.round(java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)) * 255.0);
        return i2 << 24 | int & 16777215;
    }
    
    static int mix(int int, int int2, float float) {
            // stack=4 locals=7 len=100
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        i3 = java/lang/Math.round((float) int >> 16 & 255 + (float) int2 >> 16 & 255 - int >> 16 & 255 * float);
        i4 = java/lang/Math.round((float) int >> 8 & 255 + (float) int2 >> 8 & 255 - int >> 8 & 255 * float);
        i5 = java/lang/Math.round((float) int & 255 + (float) int2 & 255 - int & 255 * float);
        i6 = java/lang/Math.round((float) int >>> 24 + (float) int2 >>> 24 - int >>> 24 * float);
        return i6 << 24 | i3 << 16 | i4 << 8 | i5;
    }
    
    private static int fade(Render3D render3D, int int) {
            // stack=3 locals=3 len=25
        f2 = render3D.alpha() * dev/sober/render/Glow.pass;
        if (Float.compare(f2, 1.0f) < 0) goto L19;
        goto L37;
          L19:
          L37:
        return java/lang/Math.round((float) int >>> 24 * f2) << 24 | int & 16777215;
    }
    
    private static class_4588 buf(Render3D render3D, int int, boolean boolean) {
            // stack=4 locals=3 len=6
        return render3D.glow(int, boolean, dev/sober/render/Glow.tintPass);
    }
    
    private static void twice(Glow$Draw glowDraw) {
            // stack=2 locals=3 len=35
        if (Float.compare(dev/sober/render/Glow.body, 0.0f) <= 0) goto L46;
        dev/sober/render/Glow.tintPass = 1;
        dev/sober/render/Glow.pass = dev/sober/render/Glow.body;
        glowDraw.run();
        dev/sober/render/Glow.tintPass = 0;
        dev/sober/render/Glow.pass = 1.0f;
        goto L46;
        o1 = <stack-empty>;
        dev/sober/render/Glow.tintPass = 0;
        dev/sober/render/Glow.pass = 1.0f;
        throw o1;
          L46:
        dev/sober/render/Glow.pass = dev/sober/render/Glow.lightScale;
        glowDraw.run();
        dev/sober/render/Glow.pass = 1.0f;
        goto L72;
        o2 = <stack-empty>;
        dev/sober/render/Glow.pass = 1.0f;
        throw o2;
          L72:
        return;
    }
    
    static void sprite(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, int int2, boolean boolean) {
            // stack=14 locals=14 len=12
        dev/sober/render/Glow.twice([lambda: run(render3D, int, double, double2, double3, double4, double5, int2, boolean)]);
        return;
    }
    
    private static void sprite0(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, int int2, boolean boolean) {
            // stack=12 locals=25 len=118
        int2 = dev/sober/render/Glow.fade(render3D, int2);
        if (int2 >>> 24 == 0) goto L23;
        if (Double.compare(double4, 0.0) > 0) goto L24;
          L23:
        return;
          L24:
        o14 = render3D.billboardBasis();
        d15 = double4 / 2.0;
        d17 = java/lang/Math.cos(double5) * d15;
        d19 = java/lang/Math.sin(double5) * d15;
        o21 = dev/sober/render/Glow.buf(render3D, int, boolean);
        f22 = (float) double - render3D.camX();
        f23 = (float) double2 - render3D.camY();
        f24 = (float) double3 - render3D.camZ();
        dev/sober/render/Glow.corner(o21, o14, f22, f23, f24, (-d17) + d19, (-d19) - d17, 0.0f, 1.0f, int2);
        dev/sober/render/Glow.corner(o21, o14, f22, f23, f24, (-d17) - d19, (-d19) + d17, 0.0f, 0.0f, int2);
        dev/sober/render/Glow.corner(o21, o14, f22, f23, f24, d17 - d19, d19 + d17, 1.0f, 0.0f, int2);
        dev/sober/render/Glow.corner(o21, o14, f22, f23, f24, d17 + d19, d19 - d17, 1.0f, 1.0f, int2);
        return;
    }
    
    private static void corner(class_4588 class_4588, double[] doubleArr, float float, float float2, float float3, double double, double double2, float float4, float float5, int int) {
            // stack=9 locals=12 len=54
        class_4588.method_22912((float) (double) float + doubleArr[0] * double + doubleArr[3] * double2, (float) (double) float2 + doubleArr[1] * double + doubleArr[4] * double2, (float) (double) float3 + doubleArr[2] * double + doubleArr[5] * double2).method_22913(float4, float5).method_39415(int);
        return;
    }
    
    static void dot(Render3D render3D, double double, double double2, double double3, double double4, int int) {
            // stack=14 locals=10 len=11
        dev/sober/render/Glow.sprite(render3D, 0, double, double2, double3, double4, 0.0, int, 0);
        return;
    }
    
    static void flat(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, int int2, boolean boolean) {
            // stack=24 locals=24 len=17
        dev/sober/render/Glow.twice([lambda: run(render3D, int, double, double2, double3, double4, double5, double6, double7, double8, double9, double10, int2, boolean)]);
        return;
    }
    
    private static void flat0(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, int int2, boolean boolean) {
            // stack=9 locals=30 len=187
        int2 = dev/sober/render/Glow.fade(render3D, int2);
        if (int2 >>> 24 == 0) goto L23;
        if (Double.compare(double4, 0.0) > 0) goto L24;
          L23:
        return;
          L24:
        d24 = double4 / 2.0;
        o26 = dev/sober/render/Glow.buf(render3D, int, boolean);
        f27 = (float) double - render3D.camX();
        f28 = (float) double2 - render3D.camY();
        f29 = (float) double3 - render3D.camZ();
        o26.method_22912((float) (double) f27 + (-double5) - double8 * d24, (float) (double) f28 + (-double6) - double9 * d24, (float) (double) f29 + (-double7) - double10 * d24).method_22913(0.0f, 0.0f).method_39415(int2);
        o26.method_22912((float) (double) f27 + (-double5) + double8 * d24, (float) (double) f28 + (-double6) + double9 * d24, (float) (double) f29 + (-double7) + double10 * d24).method_22913(0.0f, 1.0f).method_39415(int2);
        o26.method_22912((float) (double) f27 + double5 + double8 * d24, (float) (double) f28 + double6 + double9 * d24, (float) (double) f29 + double7 + double10 * d24).method_22913(1.0f, 1.0f).method_39415(int2);
        o26.method_22912((float) (double) f27 + double5 - double8 * d24, (float) (double) f28 + double6 - double9 * d24, (float) (double) f29 + double7 - double10 * d24).method_22913(1.0f, 0.0f).method_39415(int2);
        return;
    }
    
    static void floor(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, int int2) {
            // stack=24 locals=17 len=23
        d13 = java/lang/Math.cos(double5);
        d15 = java/lang/Math.sin(double5);
        dev/sober/render/Glow.flat(render3D, int, double, double2, double3, double4, d13, 0.0, d15, (-d15), 0.0, d13, int2, 0);
        return;
    }
    
    static void mesh(Render3D render3D, float[] floatArr, int[] intArr, int int, int[] intArr2, boolean boolean) {
            // stack=6 locals=6 len=9
        dev/sober/render/Glow.twice([lambda: run(render3D, floatArr, intArr, int, intArr2, boolean)]);
        return;
    }
    
    private static void mesh0(Render3D render3D, float[] floatArr, int[] intArr, int int, int[] intArr2, boolean boolean) {
            // stack=6 locals=20 len=221
        if (int > 0) goto L5;
        return;
          L5:
        o6 = dev/sober/render/Glow.buf(render3D, 2, boolean);
        f7 = (float) render3D.camX();
        f8 = (float) render3D.camY();
        f9 = (float) render3D.camZ();
        i10 = 0;
          L38:
        if (i10 >= int) goto L378;
        i11 = i10 * 4;
        i12 = intArr[i11];
        i13 = intArr[i11 + 1];
        i14 = intArr[i11 + 2];
        i15 = intArr[i11 + 3];
        i16 = intArr2[i12];
        i17 = intArr2[i13];
        i18 = intArr2[i14];
        i19 = intArr2[i15];
        if (i16 | i17 | i18 | i19 >>> 24 != 0) goto L128;
        goto L372;
          L128:
        o6.method_22912(floatArr[i12 * 3] - f7, floatArr[i12 * 3 + 1] - f8, floatArr[i12 * 3 + 2] - f9).method_22913(0.5, 0.5).method_39415(dev/sober/render/Glow.fade(render3D, i16));
        o6.method_22912(floatArr[i13 * 3] - f7, floatArr[i13 * 3 + 1] - f8, floatArr[i13 * 3 + 2] - f9).method_22913(0.5, 0.5).method_39415(dev/sober/render/Glow.fade(render3D, i17));
        o6.method_22912(floatArr[i14 * 3] - f7, floatArr[i14 * 3 + 1] - f8, floatArr[i14 * 3 + 2] - f9).method_22913(0.5, 0.5).method_39415(dev/sober/render/Glow.fade(render3D, i18));
        o6.method_22912(floatArr[i15 * 3] - f7, floatArr[i15 * 3 + 1] - f8, floatArr[i15 * 3 + 2] - f9).method_22913(0.5, 0.5).method_39415(dev/sober/render/Glow.fade(render3D, i19));
          L372:
        i10 += 1;
        goto L38;
          L378:
        return;
    }
    
    static void segments(Render3D render3D, float[] floatArr, float[] floatArr2, int int, int int2, float float, float float2, boolean boolean) {
            // stack=8 locals=8 len=11
        dev/sober/render/Glow.twice([lambda: run(render3D, floatArr, floatArr2, int, int2, float, float2, boolean)]);
        return;
    }
    
    static void segments(Render3D render3D, float[] floatArr, float[] floatArr2, int int, int int2, float[] floatArr3, float float, float float2, boolean boolean) {
            // stack=9 locals=9 len=12
        dev/sober/render/Glow.twice([lambda: run(render3D, floatArr, floatArr2, int, int2, float2, boolean, floatArr3, float)]);
        return;
    }
    
    private static void segments0(Render3D render3D, float[] floatArr, float[] floatArr2, int int, int int2, float float, float float2, boolean boolean, float[] floatArr3, float float3) {
            // stack=5 locals=39 len=300
        if (int > 0) goto L5;
        return;
          L5:
        o10 = dev/sober/render/Glow.buf(render3D, 2, boolean);
        d11 = render3D.camX();
        d13 = render3D.camY();
        d15 = render3D.camZ();
        i17 = 0;
          L35:
        if (i17 >= int) goto L540;
        f18 = floatArr2[i17];
        if (Float.compare(f18, 0.004000000189989805) > 0) goto L59;
        goto L534;
          L59:
        i19 = i17 * 6;
        f20 = (float) (double) floatArr[i19] - d11;
        f21 = (float) (double) floatArr[i19 + 1] - d13;
        f22 = (float) (double) floatArr[i19 + 2] - d15;
        f23 = (float) (double) floatArr[i19 + 3] - d11;
        f24 = (float) (double) floatArr[i19 + 4] - d13;
        f25 = (float) (double) floatArr[i19 + 5] - d15;
        f26 = f23 - f20;
        f27 = f24 - f21;
        f28 = f25 - f22;
        f29 = f20 + f23 * 0.5;
        f30 = f21 + f24 * 0.5;
        f31 = f22 + f25 * 0.5;
        f32 = f27 * f31 - f28 * f30;
        f33 = f28 * f29 - f26 * f31;
        f34 = f26 * f30 - f27 * f29;
        f35 = (float) java/lang/Math.sqrt((double) f32 * f32 + f33 * f33 + f34 * f34);
        if (Float.compare(f35, 9.999999974752427e-07) >= 0) goto L271;
        goto L534;
          L271:
        f36 = (float) java/lang/Math.sqrt((double) f29 * f29 + f30 * f30 + f31 * f31);
        if (floatArr3 == null) goto L311;
        goto L313;
          L311:
          L313:
        f37 = float + float2 * f36 / 2.0f / f35;
        f32 = f32 * f37;
        f33 = f33 * f37;
        f34 = f34 * f37;
        i38 = dev/sober/render/Glow.fade(render3D, java/lang/Math.round(java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f18)) * 255.0) << 24 | int2 & 16777215);
        o10.method_22912(f20 - f32, f21 - f33, f22 - f34).method_22913(0.5, 0.0f).method_39415(i38);
        o10.method_22912(f20 + f32, f21 + f33, f22 + f34).method_22913(0.5, 1.0f).method_39415(i38);
        o10.method_22912(f23 + f32, f24 + f33, f25 + f34).method_22913(0.5, 1.0f).method_39415(i38);
        o10.method_22912(f23 - f32, f24 - f33, f25 - f34).method_22913(0.5, 0.0f).method_39415(i38);
          L534:
        i17 += 1;
        goto L35;
          L540:
        return;
    }
    
    static void ribbon(Render3D render3D, double[] doubleArr, int int, float[] floatArr, int[] intArr, boolean boolean) {
            // stack=6 locals=6 len=9
        dev/sober/render/Glow.twice([lambda: run(render3D, doubleArr, int, floatArr, intArr, boolean)]);
        return;
    }
    
    private static void ribbon0(Render3D render3D, double[] doubleArr, int int, float[] floatArr, int[] intArr, boolean boolean) {
            // stack=7 locals=39 len=438
        if (int >= 2) goto L6;
        return;
          L6:
        o6 = dev/sober/render/Glow.buf(render3D, 2, boolean);
        d7 = render3D.camX();
        d9 = render3D.camY();
        d11 = render3D.camZ();
        o13 = new prim array;
        i14 = 0;
          L43:
        if (i14 >= int) goto L306;
        i15 = java/lang/Math.max(0, i14 - 1);
        i16 = java/lang/Math.min(int - 1, i14 + 1);
        d17 = doubleArr[i16 * 3] - doubleArr[i15 * 3];
        d19 = doubleArr[i16 * 3 + 1] - doubleArr[i15 * 3 + 1];
        d21 = doubleArr[i16 * 3 + 2] - doubleArr[i15 * 3 + 2];
        d23 = doubleArr[i14 * 3] - d7;
        d25 = doubleArr[i14 * 3 + 1] - d9;
        d27 = doubleArr[i14 * 3 + 2] - d11;
        d29 = d19 * d27 - d21 * d25;
        d31 = d21 * d23 - d17 * d27;
        d33 = d17 * d25 - d19 * d23;
        d35 = java/lang/Math.sqrt(d29 * d29 + d31 * d31 + d33 * d33);
        if (Double.compare(d35, 1e-09) >= 0) goto L243;
        d29 = 0.0;
        d31 = 1.0;
        d33 = 0.0;
        d35 = 1.0;
          L243:
        d37 = (double) floatArr[i14] / 2.0 / d35;
        o13[i14 * 3] = (float) d29 * d37;
        o13[i14 * 3 + 1] = (float) d31 * d37;
        o13[i14 * 3 + 2] = (float) d33 * d37;
        i14 += 1;
        goto L43;
          L306:
        i14 = 0;
          L309:
        if (i14 >= int - 1) goto L686;
        i15 = dev/sober/render/Glow.fade(render3D, intArr[i14]);
        i16 = dev/sober/render/Glow.fade(render3D, intArr[i14 + 1]);
        if (i15 >>> 24 != 0) goto L360;
        if (i16 >>> 24 != 0) goto L360;
        goto L680;
          L360:
        d17 = (float) doubleArr[i14 * 3] - d7;
        f18 = (float) doubleArr[i14 * 3 + 1] - d9;
        d19 = (float) doubleArr[i14 * 3 + 2] - d11;
        f20 = (float) doubleArr[i14 * 3 + 3] - d7;
        d21 = (float) doubleArr[i14 * 3 + 4] - d9;
        f22 = (float) doubleArr[i14 * 3 + 5] - d11;
        d23 = i14 + 1;
        o6.method_22912(d17 - o13[i14 * 3], f18 - o13[i14 * 3 + 1], d19 - o13[i14 * 3 + 2]).method_22913(0.5, 0.0f).method_39415(i15);
        o6.method_22912(d17 + o13[i14 * 3], f18 + o13[i14 * 3 + 1], d19 + o13[i14 * 3 + 2]).method_22913(0.5, 1.0f).method_39415(i15);
        o6.method_22912(f20 + o13[d23 * 3], d21 + o13[d23 * 3 + 1], f22 + o13[d23 * 3 + 2]).method_22913(0.5, 1.0f).method_39415(i16);
        o6.method_22912(f20 - o13[d23 * 3], d21 - o13[d23 * 3 + 1], f22 - o13[d23 * 3 + 2]).method_22913(0.5, 0.0f).method_39415(i16);
          L680:
        i14 += 1;
        goto L309;
          L686:
        return;
    }
    
    static void band(Render3D render3D, double[] doubleArr, int int, double double, double double2, double double3, float[] floatArr, int[] intArr, boolean boolean) {
            // stack=12 locals=12 len=12
        dev/sober/render/Glow.twice([lambda: run(render3D, doubleArr, int, double, double2, double3, floatArr, intArr, boolean)]);
        return;
    }
    
    private static void band0(Render3D render3D, double[] doubleArr, int int, double double, double double2, double double3, float[] floatArr, int[] intArr, boolean boolean) {
            // stack=9 locals=30 len=257
        if (int >= 2) goto L6;
        return;
          L6:
        o12 = dev/sober/render/Glow.buf(render3D, 2, boolean);
        d13 = render3D.camX();
        d15 = render3D.camY();
        d17 = render3D.camZ();
        i19 = 0;
          L36:
        if (i19 >= int - 1) goto L419;
        i20 = dev/sober/render/Glow.fade(render3D, intArr[i19]);
        i21 = dev/sober/render/Glow.fade(render3D, intArr[i19 + 1]);
        if (i20 >>> 24 != 0) goto L87;
        if (i21 >>> 24 != 0) goto L87;
        goto L413;
          L87:
        f22 = floatArr[i19] / 2.0f;
        f23 = floatArr[i19 + 1] / 2.0f;
        f24 = (float) doubleArr[i19 * 3] - d13;
        f25 = (float) doubleArr[i19 * 3 + 1] - d15;
        f26 = (float) doubleArr[i19 * 3 + 2] - d17;
        f27 = (float) doubleArr[i19 * 3 + 3] - d13;
        f28 = (float) doubleArr[i19 * 3 + 4] - d15;
        f29 = (float) doubleArr[i19 * 3 + 5] - d17;
        o12.method_22912((float) (double) f24 - double * (double) f22, (float) (double) f25 - double2 * (double) f22, (float) (double) f26 - double3 * (double) f22).method_22913(0.5, 0.0f).method_39415(i20);
        o12.method_22912((float) (double) f24 + double * (double) f22, (float) (double) f25 + double2 * (double) f22, (float) (double) f26 + double3 * (double) f22).method_22913(0.5, 1.0f).method_39415(i20);
        o12.method_22912((float) (double) f27 + double * (double) f23, (float) (double) f28 + double2 * (double) f23, (float) (double) f29 + double3 * (double) f23).method_22913(0.5, 1.0f).method_39415(i21);
        o12.method_22912((float) (double) f27 - double * (double) f23, (float) (double) f28 - double2 * (double) f23, (float) (double) f29 - double3 * (double) f23).method_22913(0.5, 0.0f).method_39415(i21);
          L413:
        i19 += 1;
        goto L36;
          L419:
        return;
    }
    
    static void cube(Render3D render3D, double double, double double2, double double3, double double4, double double5, int int, boolean boolean) {
            // stack=15 locals=37 len=363
        /* new [[D[] */
        o13 = new array;
        d14 = java/lang/Math.cos(double5);
        d16 = java/lang/Math.sin(double5);
        d18 = java/lang/Math.cos(double5 * 0.7 + 0.6);
        d20 = java/lang/Math.sin(double5 * 0.7 + 0.6);
        i22 = 0;
          L56:
        if (i22 >= 8) goto L206;
        if (i22 & 1 != 0) goto L76;
        goto L78;
          L76:
          L78:
        d23 = double4;
        if (i22 & 2 != 0) goto L93;
        goto L95;
          L93:
          L95:
        d25 = double4;
        if (i22 & 4 != 0) goto L110;
        goto L112;
          L110:
          L112:
        d27 = double4;
        d29 = d23 * d14 - d27 * d16;
        d31 = d23 * d16 + d27 * d14;
        d33 = d25 * d18 - d31 * d20;
        d35 = d25 * d20 + d31 * d18;
        o13[i22][0] = double + d29;
        o13[i22][1] = double2 + d33;
        o13[i22][2] = double3 + d35;
        i22 += 1;
        goto L56;
          L206:
        /* new [I[] */
        new prim array[0] = 0;
        new prim array[1] = 1;
        0[2] = new prim array;
        new prim array[0] = 2;
        new prim array[1] = 3;
        1[2] = new prim array;
        new prim array[0] = 4;
        new prim array[1] = 5;
        2[2] = new prim array;
        new prim array[0] = 6;
        new prim array[1] = 7;
        3[2] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 2;
        4[2] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 3;
        5[2] = new prim array;
        new prim array[0] = 4;
        new prim array[1] = 6;
        6[2] = new prim array;
        new prim array[0] = 5;
        new prim array[1] = 7;
        7[2] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 4;
        8[2] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 5;
        9[2] = new prim array;
        new prim array[0] = 2;
        new prim array[1] = 6;
        10[2] = new prim array;
        new prim array[0] = 3;
        new prim array[1] = 7;
        11[2] = new prim array;
        i22 = new array;
        new prim array[0] = 0.03500000014901161;
        new prim array[1] = 0.03500000014901161;
        d23 = new prim array;
        new prim array[0] = int;
        new prim array[1] = int;
        o24 = new prim array;
        d25 = new prim array;
        o26 = i22;
        d27 = o26.length;
        i28 = 0;
          L443:
        if (i28 >= d27) goto L506;
        d29 = o26[i28];
        java/lang/System.arraycopy(o13[d29[0]], 0, d25, 0, 3);
        java/lang/System.arraycopy(o13[d29[1]], 0, d25, 3, 3);
        dev/sober/render/Glow.ribbon(render3D, d25, 2, d23, o24, boolean);
        i28 += 1;
        goto L443;
          L506:
        dev/sober/render/Glow.sprite(render3D, 0, double, double2, double3, double4 * 5.0, 0.0, dev/sober/render/Glow.argb(int, (float) int >>> 24 / 255.0 * 0.3499999940395355), boolean);
        return;
    }
    
    private static /*syn*/ void lambda$band$6(Render3D render3D, double[] doubleArr, int int, double double, double double2, double double3, float[] floatArr, int[] intArr, boolean boolean) {
            // stack=12 locals=12 len=11
        dev/sober/render/Glow.band0(render3D, doubleArr, int, double, double2, double3, floatArr, intArr, boolean);
        return;
    }
    
    private static /*syn*/ void lambda$ribbon$5(Render3D render3D, double[] doubleArr, int int, float[] floatArr, int[] intArr, boolean boolean) {
            // stack=6 locals=6 len=8
        dev/sober/render/Glow.ribbon0(render3D, doubleArr, int, floatArr, intArr, boolean);
        return;
    }
    
    private static /*syn*/ void lambda$segments$4(Render3D render3D, float[] floatArr, float[] floatArr2, int int, int int2, float float, boolean boolean, float[] floatArr3, float float2) {
            // stack=10 locals=9 len=12
        dev/sober/render/Glow.segments0(render3D, floatArr, floatArr2, int, int2, 0.0f, float, boolean, floatArr3, float2);
        return;
    }
    
    private static /*syn*/ void lambda$segments$3(Render3D render3D, float[] floatArr, float[] floatArr2, int int, int int2, float float, float float2, boolean boolean) {
            // stack=10 locals=8 len=12
        dev/sober/render/Glow.segments0(render3D, floatArr, floatArr2, int, int2, float, float2, boolean, null, 1.0f);
        return;
    }
    
    private static /*syn*/ void lambda$mesh$2(Render3D render3D, float[] floatArr, int[] intArr, int int, int[] intArr2, boolean boolean) {
            // stack=6 locals=6 len=8
        dev/sober/render/Glow.mesh0(render3D, floatArr, intArr, int, intArr2, boolean);
        return;
    }
    
    private static /*syn*/ void lambda$flat$1(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, int int2, boolean boolean) {
            // stack=24 locals=24 len=16
        dev/sober/render/Glow.flat0(render3D, int, double, double2, double3, double4, double5, double6, double7, double8, double9, double10, int2, boolean);
        return;
    }
    
    private static /*syn*/ void lambda$sprite$0(Render3D render3D, int int, double double, double double2, double double3, double double4, double double5, int int2, boolean boolean) {
            // stack=14 locals=14 len=11
        dev/sober/render/Glow.sprite0(render3D, int, double, double2, double3, double4, double5, int2, boolean);
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=5
        dev/sober/render/Glow.lightScale = 1.0f;
        dev/sober/render/Glow.pass = 1.0f;
        return;
    }
}
