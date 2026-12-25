// === dusk/feather/y   (dusk/feather/y.class)
final class y extends java/lang/Object {
     int root;
     int middle;
     int tip;
     int covert;
     int covertTip;
     int sheen;
     int glow;
     int bone;
     int claw;
     int spots;
    private int colour;
    private f design;
    
     void <init>() {
            // stack=2 locals=1 len=6
        super();
        this.colour = 1;
        return;
    }
    
     y of(f f, int int) {
            // stack=5 locals=9 len=555
        i3 = int & 16777215;
        if (i3 != this.colour) goto L23;
        if (f != this.design) goto L23;
        return this;
          L23:
        this.colour = i3;
        this.design = f;
        o4 = new prim array;
        dusk/feather/y.toLab(i3, o4);
        f5 = o4[0];
        f6 = (float) java/lang/Math.hypot((double) o4[1], (double) o4[2]);
        f7 = (float) java/lang/Math.atan2((double) o4[2], (double) o4[1]);
        switch (dusk/feather/y$j.$SwitchMap$dev$sober$wings$WingDesign[f.ordinal()]) {
          // (switch bodies unparsed)
        }
          L124:
        this.covert = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.41999998688697815), f6 * 0.550000011920929, f7);
        this.covertTip = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.2199999988079071), f6 * 0.7799999713897705, f7);
        this.root = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.30000001192092896), f6 * 0.699999988079071, f7);
        this.middle = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.05999999865889549), f6 * 0.949999988079071, f7);
        this.tip = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.10000000149011612), f6 * 1.0800000429153442, f7);
        this.sheen = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.550000011920929), f6 * 0.44999998807907104, f7);
        this.glow = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.4000000059604645), f6 * 1.0499999523162842 + 0.019999999552965164, f7);
        this.bone = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.30000001192092896), f6 * 0.6000000238418579, f7);
        this.spots = this.glow;
        this.claw = this.covert;
        goto L1109;
          L314:
        f8 = 0.15000000596046448 + 0.2800000011920929 * f5;
        this.root = dusk/feather/y.lch(f8 + 0.029999999329447746, f6 * 0.3400000035762787 + 0.006000000052154064, f7);
        this.middle = dusk/feather/y.lch(f8, f6 * 0.41999998688697815 + 0.00800000037997961, f7);
        this.tip = dusk/feather/y.lch(f8 - 0.03500000014901161, f6 * 0.46000000834465027 + 0.009999999776482582, f7 + 0.11999999731779099);
        this.covert = dusk/feather/y.lch(f8 + 0.05000000074505806, f6 * 0.5 + 0.009999999776482582, f7 + 0.18000000715255737);
        this.covertTip = dusk/feather/y.lch(f8 + 0.014999999664723873, f6 * 0.550000011920929 + 0.009999999776482582, f7 + 0.25);
        this.sheen = dusk/feather/y.lch(0.36000001430511475 + 0.41999998688697815 * f5, f6 * 0.949999988079071 + 0.03500000014901161, f7 + 0.3499999940395355);
        this.glow = dusk/feather/y.lch(0.550000011920929 + 0.3499999940395355 * f5, f6 * 0.8999999761581421 + 0.029999999329447746, f7 + 0.3499999940395355);
        this.bone = this.middle;
        this.spots = this.sheen;
        this.claw = this.covert;
        goto L1109;
          L523:
        this.root = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.7200000286102295), f6 * 0.5, f7 + 0.44999998807907104);
        this.middle = dusk/feather/y.lch(f5, f6, f7 + 0.07999999821186066);
        this.tip = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.2199999988079071), f6 * 1.1799999475479126, f7 - 0.550000011920929);
        this.covert = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.550000011920929), f6 * 0.6800000071525574, f7 + 0.3499999940395355);
        this.covertTip = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.18000000715255737), f6 * 0.949999988079071, f7 + 0.15000000596046448);
        this.sheen = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.8500000238418579), f6 * 0.3499999940395355, f7 + 0.5);
        this.glow = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.44999998807907104), f6 * 1.0499999523162842, f7 + 0.20000000298023224);
        this.spots = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.800000011920929), f6 * 0.800000011920929, f7 + 0.6000000238418579);
        this.bone = this.covert;
        this.claw = this.covert;
        goto L1109;
          L726:
        this.root = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.11999999731779099), f6 * 0.9200000166893005, f7);
        this.middle = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.2800000011920929), f6, f7 - 0.05999999865889549);
        this.tip = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.5199999809265137), f6 * 1.0199999809265137, f7 - 0.14000000059604645);
        this.bone = dusk/feather/y.lch(0.17000000178813934 + 0.23999999463558197 * f5, f6 * 0.44999998807907104, f7);
        this.covert = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.4000000059604645), f6 * 0.800000011920929, f7);
        this.covertTip = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.550000011920929), f6 * 0.75, f7);
        this.claw = dusk/feather/y.lch(0.8600000143051147, 0.02199999988079071, f7 + 0.8999999761581421);
        this.sheen = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.20000000298023224), f6 * 0.800000011920929, f7);
        this.glow = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.5), f6 * 1.100000023841858 + 0.019999999552965164, f7 + 0.10000000149011612);
        this.spots = this.glow;
        goto L1109;
          L931:
        this.root = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.4000000059604645), f6 * 0.6800000071525574, f7 - 0.30000001192092896);
        this.middle = dusk/feather/y.lch(f5, f6, f7);
        this.tip = dusk/feather/y.lch(dusk/feather/y.darker(f5, 0.05999999865889549), f6 * 1.149999976158142, f7 + 0.3499999940395355);
        this.bone = dusk/feather/y.lch(0.11999999731779099 + 0.10000000149011612 * f5, f6 * 0.25, f7);
        this.spots = dusk/feather/y.lch(0.9700000286102295, 0.012000000104308128, f7);
        this.covert = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.15000000596046448), f6 * 1.0499999523162842, f7 + 3.1415927410125732);
        this.covertTip = this.covert;
        this.sheen = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.5), f6 * 0.6000000238418579, f7);
        this.glow = dusk/feather/y.lch(dusk/feather/y.lighter(f5, 0.550000011920929), f6 * 0.949999988079071, f7);
        this.claw = this.bone;
          L1109:
        return this;
    }
    
    private static float lighter(float float, float float2) {
            // stack=5 locals=2 len=14
        return float + 1.0f - float * float2 * 0.3499999940395355 + 0.6499999761581421 * float;
    }
    
    private static float darker(float float, float float2) {
            // stack=3 locals=2 len=6
        return float * 1.0f - float2;
    }
    
    static void toLab(int int, float[] floatArr) {
            // stack=8 locals=14 len=104
        d2 = dusk/feather/y.linear(int >> 16 & 255);
        d4 = dusk/feather/y.linear(int >> 8 & 255);
        d6 = dusk/feather/y.linear(int & 255);
        d8 = java/lang/Math.cbrt(0.4122214708 * d2 + 0.5363325363 * d4 + 0.0514459929 * d6);
        d10 = java/lang/Math.cbrt(0.2119034982 * d2 + 0.6806995451 * d4 + 0.1073969566 * d6);
        d12 = java/lang/Math.cbrt(0.0883024619 * d2 + 0.2817188376 * d4 + 0.6299787005 * d6);
        floatArr[0] = (float) 0.2104542553 * d8 + 0.793617785 * d10 - 0.0040720468 * d12;
        floatArr[1] = (float) 1.9779984951 * d8 - 2.428592205 * d10 + 0.4505937099 * d12;
        floatArr[2] = (float) 0.0259040371 * d8 + 0.7827717662 * d10 - 0.808675766 * d12;
        return;
    }
    
    static int lch(float float, float float2, float float3) {
            // stack=8 locals=17 len=100
        f3 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        f4 = java/lang/Math.max(0.0f, float2);
        d5 = java/lang/Math.cos((double) float3);
        d7 = java/lang/Math.sin((double) float3);
        o9 = new prim array;
        if (dusk/feather/y.rgb((double) f3, (double) f4 * d5, (double) f4 * d7, o9) != 0) goto L142;
        d10 = 0.0;
        d12 = (double) f4;
        i14 = 0;
          L69:
        if (i14 >= 14) goto L124;
        d15 = d10 + d12 / 2.0;
        if (dusk/feather/y.rgb((double) f3, d15 * d5, d15 * d7, o9) == 0) goto L114;
        d10 = d15;
        goto L118;
          L114:
        d12 = d15;
          L118:
        i14 += 1;
        goto L69;
          L124:
        dusk/feather/y.rgb((double) f3, d10 * d5, d10 * d7, o9);
          L142:
        return -16777216 | dusk/feather/y.encode(o9[0]) << 16 | dusk/feather/y.encode(o9[1]) << 8 | dusk/feather/y.encode(o9[2]);
    }
    
    private static boolean rgb(double double, double double2, double double3, double[] doubleArr) {
            // stack=8 locals=15 len=141
        d7 = double + 0.3963377774 * double2 + 0.2158037573 * double3;
        d9 = double - 0.1055613458 * double2 - 0.0638541728 * double3;
        d11 = double - 0.0894841775 * double2 - 1.291485548 * double3;
        d7 = d7 * d7 * d7;
        d9 = d9 * d9 * d9;
        d11 = d11 * d11 * d11;
        doubleArr[0] = 4.0767416621 * d7 - 3.3077115913 * d9 + 0.2309699292 * d11;
        doubleArr[1] = -1.2684380046 * d7 + 2.6097574011 * d9 - 0.3413193965 * d11;
        doubleArr[2] = -0.0041960863 * d7 - 0.7034186147 * d9 + 1.707614701 * d11;
        d13 = 0.0005;
        if (Double.compare(doubleArr[0], (-d13)) < 0) goto L228;
        if (Double.compare(doubleArr[0], 1.0 + d13) > 0) goto L228;
        if (Double.compare(doubleArr[1], (-d13)) < 0) goto L228;
        if (Double.compare(doubleArr[1], 1.0 + d13) > 0) goto L228;
        if (Double.compare(doubleArr[2], (-d13)) < 0) goto L228;
        if (Double.compare(doubleArr[2], 1.0 + d13) > 0) goto L228;
        goto L229;
          L228:
          L229:
        return 0;
    }
    
    private static double linear(int int) {
            // stack=4 locals=3 len=21
        d1 = (double) int / 255.0;
        if (Double.compare(d1, 0.04045) > 0) goto L23;
        goto L38;
          L23:
          L38:
        return java/lang/Math.pow(d1 + 0.055 / 1.055, 2.4);
    }
    
    private static int encode(double double) {
            // stack=6 locals=4 len=28
        d2 = java/lang/Math.max(0.0, java/lang/Math.min(1.0, double));
        if (Double.compare(d2, 0.0031308) > 0) goto L26;
        goto L41;
          L26:
          L41:
        d2 = 1.055 * java/lang/Math.pow(d2, 0.4166666666666667) - 0.055;
        return (int) java/lang/Math.round(d2 * 255.0);
    }
    
    static int scale(int int, float float) {
            // stack=3 locals=5 len=48
        i2 = java/lang/Math.min(255, java/lang/Math.round((float) int >> 16 & 255 * float));
        i3 = java/lang/Math.min(255, java/lang/Math.round((float) int >> 8 & 255 * float));
        i4 = java/lang/Math.min(255, java/lang/Math.round((float) int & 255 * float));
        return int & -16777216 | i2 << 16 | i3 << 8 | i4;
    }
    
    static int mix(int int, int int2, float float) {
            // stack=4 locals=11 len=96
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        i3 = int >> 16 & 255;
        i4 = int >> 8 & 255;
        i5 = int & 255;
        i6 = int >>> 24;
        i7 = int2 >> 16 & 255;
        i8 = int2 >> 8 & 255;
        i9 = int2 & 255;
        i10 = int2 >>> 24;
        return java/lang/Math.round((float) i6 + (float) i10 - i6 * float) << 24 | java/lang/Math.round((float) i3 + (float) i7 - i3 * float) << 16 | java/lang/Math.round((float) i4 + (float) i8 - i4 * float) << 8 | java/lang/Math.round((float) i5 + (float) i9 - i5 * float);
    }
    
    static int along(int int, int int2, int int3, float float) {
            // stack=4 locals=4 len=20
        if (Float.compare(float, 0.5) >= 0) goto L18;
        goto L28;
          L18:
          L28:
        return dusk/feather/y.mix(int2, int3, float * 2.0f - 1.0f);
    }
}
