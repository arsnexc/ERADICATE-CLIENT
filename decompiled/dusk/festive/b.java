// === dusk/festive/b   (dusk/festive/b.class)
final class b extends java/lang/Object {
    private static final int WHITE;
    private static final int SANTA_RED;
    private static final int ELF_GREEN;
    private static final int ELF_RED;
    private static final int GOLD;
    private static final int ICE;
    private static final int FROST_FELT;
    private static final int ANTLER;
    private static final int BAND;
    private static final int NOSE;
    private static final int NOSE_GLOW;
    private static final int STRIPE;
    private static final float[] SANTA_LENGTHS;
    private static final float[] SANTA_WIDTHS;
    private static final float[] SANTA_SHARE;
    private static final float[] ELF_LENGTHS;
    private static final float[] ELF_WIDTHS;
    private static final float[] ELF_SHARE;
    private static final Matrix4f BASE;
    private static final Matrix4f T;
    private static final Matrix4f A;
    private static final Vector3f P;
    private static final Vector3f N;
    private static final float[][] CORNER;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void build(b$r br, i i, float[] floatArr, w w, int int) {
            // stack=7 locals=13 len=159
        f5 = floatArr[0] + floatArr[3] / 2.0f;
        f6 = floatArr[2] + floatArr[5] / 2.0f;
        f7 = floatArr[3] - floatArr[0] / 2.0f;
        f8 = floatArr[5] - floatArr[2] / 2.0f;
        f9 = java/lang/Math.max(0.800000011920929, java/lang/Math.min(1.4500000476837158, java/lang/Math.min(f7, f8) / 4.5));
        f10 = f7 / f9;
        f11 = f8 / f9;
        dusk/festive/b.BASE.identity().translate(f5, floatArr[1], f6).scale(f9);
        i12 = -16777216 | int & 16777215;
        switch (dusk/festive/b$g.$SwitchMap$dev$sober$christmas$HatDesign[i.ordinal()]) {
          // (switch bodies unparsed)
        }
          L156:
        dusk/festive/b.brim(br, f10, f11, 1, f9);
        dusk/festive/b.cone(br, w, dusk/festive/b.SANTA_LENGTHS, dusk/festive/b.SANTA_WIDTHS, dusk/festive/b.SANTA_SHARE, -2939345, f9);
        dusk/festive/b.tip(br, 1.350000023841858, 1, 0, f9);
        goto L317;
          L198:
        dusk/festive/b.brim(br, f10, f11, i12, f9);
        dusk/festive/b.cone(br, w, dusk/festive/b.SANTA_LENGTHS, dusk/festive/b.SANTA_WIDTHS, dusk/festive/b.SANTA_SHARE, -1806, f9);
        dusk/festive/b.tip(br, 1.2999999523162842, -1640705, dusk/festive/b.glow(i12), f9);
        goto L317;
          L247:
        dusk/festive/b.brim(br, f10, f11, -2604225, f9);
        dusk/festive/b.cone(br, w, dusk/festive/b.ELF_LENGTHS, dusk/festive/b.ELF_WIDTHS, dusk/festive/b.ELF_SHARE, -13657531, f9);
        dusk/festive/b.tip(br, 0.8500000238418579, -736189, 0, f9);
        goto L317;
          L291:
        dusk/festive/b.reindeer(br, w, floatArr, f10, f9);
        goto L317;
          L304:
        dusk/festive/b.beanie(br, w, f10, f11, i12, f9);
          L317:
        return;
    }
    
    private static void brim(b$r br, float float, float float2, int int, float float3) {
            // stack=12 locals=5 len=24
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.44999998807907104, -1.5, (-float2) - 0.44999998807907104, float + 0.44999998807907104, 1.0f, float2 + 0.44999998807907104, int, 0, 0, float3);
        return;
    }
    
    private static void cone(b$r br, w w, float[] floatArr, float[] floatArr2, float[] floatArr3, int int, float float) {
            // stack=12 locals=10 len=67
        dusk/festive/b.T.set(dusk/festive/b.BASE).translate(0.0f, -1.5, 0.0f);
        i7 = 0;
          L20:
        if (i7 >= floatArr.length) goto L119;
        dusk/festive/b.T.rotateX((-w.leanZ) * floatArr3[i7]).rotateZ(w.leanX * floatArr3[i7]);
        f8 = floatArr2[i7];
        f9 = floatArr[i7];
        dusk/festive/b.box(br, dusk/festive/b.T, (-f8), (-f9), (-f8), f8, 0.3499999940395355, f8, int, 0, i7 + 1, float);
        dusk/festive/b.T.translate(0.0f, (-f9), 0.0f);
        i7 += 1;
        goto L20;
          L119:
        return;
    }
    
    private static void tip(b$r br, float float, int int, int int2, float float2) {
            // stack=12 locals=5 len=21
        dusk/festive/b.box(br, dusk/festive/b.T, (-float), (-float) * 1.2999999523162842, (-float), float, float * 0.699999988079071, float, int, int2, 11, float2);
        return;
    }
    
    private static void reindeer(b$r br, w w, float[] floatArr, float float, float float2) {
            // stack=12 locals=12 len=278
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.6000000238418579, -0.6000000238418579, -0.699999988079071, float + 0.6000000238418579, 0.0f, 0.699999988079071, -6411467, 0, 0, float2);
        dusk/festive/b.box(br, dusk/festive/b.BASE, float, 0.0f, -0.699999988079071, float + 0.6000000238418579, 3.200000047683716, 0.699999988079071, -6411467, 0, 1, float2);
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.6000000238418579, 0.0f, -0.699999988079071, (-float), 3.200000047683716, 0.699999988079071, -6411467, 0, 2, float2);
        f5 = (float) java/lang/Math.sin((double) w.time * 1.7000000476837158) * 0.029999999329447746;
        i6 = 1;
          L101:
        if (i6 > 1) goto L428;
        dusk/festive/b.A.set(dusk/festive/b.BASE).translate((float) i6 * 2.299999952316284, -0.6000000238418579, 0.0f).rotateX((-w.leanZ) * 0.6000000238418579 - 0.11999999731779099 + f5).rotateZ((float) i6 * 0.30000001192092896 + w.leanX * 0.5);
        new prim array[0] = 2.4000000953674316;
        new prim array[1] = 2.1500000953674316;
        new prim array[2] = 1.899999976158142;
        o7 = new prim array;
        new prim array[0] = 0.699999988079071;
        new prim array[1] = 0.6000000238418579;
        new prim array[2] = 0.5199999809265137;
        o8 = new prim array;
        i9 = 0;
          L206:
        if (i9 >= 3) goto L422;
        dusk/festive/b.box(br, dusk/festive/b.A, (-o8[i9]), (-o7[i9]), (-o8[i9]), o8[i9], 0.30000001192092896, o8[i9], -3695509, 0, 3 + i9, float2);
        if (i9 == 0) goto L269;
        if (i9 != 1) goto L392;
          L269:
        dusk/festive/b.T.set(dusk/festive/b.A).translate(0.0f, (-o7[i9]) * 0.800000011920929, 0.0f);
        if (i9 != 0) goto L318;
        dusk/festive/b.T.rotateX(1.0f).rotateZ((float) i6 * 0.3499999940395355);
        goto L332;
          L318:
        dusk/festive/b.T.rotateZ((float) (-i6) * 0.75);
          L332:
        if (i9 != 0) goto L342;
        goto L344;
          L342:
          L344:
        f10 = 1.75;
        if (i9 != 0) goto L356;
        goto L358;
          L356:
          L358:
        f11 = 0.4399999976158142;
        dusk/festive/b.box(br, dusk/festive/b.T, (-f11), (-f10), (-f11), f11, 0.20000000298023224, f11, -3695509, 0, 7 + i9, float2);
          L392:
        dusk/festive/b.A.translate(0.0f, (-o7[i9]), 0.0f).rotateZ((float) i6 * 0.2199999988079071);
        i9 += 1;
        goto L206;
          L422:
        i6 += 2;
        goto L101;
          L428:
        dusk/festive/b.T.identity().translate(floatArr[0] + floatArr[3] / 2.0f, -2.5999999046325684, floatArr[2]).scale(float2);
        dusk/festive/b.box(br, dusk/festive/b.T, -0.75, -0.75, -1.2000000476837158, 0.75, 0.75, 0.05000000074505806, -1890771, -4709604, 9, float2);
        return;
    }
    
    private static void beanie(b$r br, w w, float float, float float2, int int, float float3) {
            // stack=12 locals=9 len=167
        i6 = dusk/festive/b.darker(int, 0.8199999928474426);
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.30000001192092896, -2.200000047683716, (-float2) - 0.30000001192092896, float + 0.30000001192092896, -1.2000000476837158, float2 + 0.30000001192092896, int, 0, 0, float3);
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.30000001192092896, -1.2000000476837158, (-float2) - 0.30000001192092896, float + 0.30000001192092896, -0.44999998807907104, float2 + 0.30000001192092896, -724502, 0, 1, float3);
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.30000001192092896, -0.44999998807907104, (-float2) - 0.30000001192092896, float + 0.30000001192092896, 0.25, float2 + 0.30000001192092896, int, 0, 2, float3);
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) - 0.6200000047683716, 0.25, (-float2) - 0.6200000047683716, float + 0.6200000047683716, 1.899999976158142, float2 + 0.6200000047683716, i6, 0, 3, float3);
        dusk/festive/b.box(br, dusk/festive/b.BASE, (-float) + 0.800000011920929, -2.8499999046325684, (-float2) + 0.800000011920929, float - 0.800000011920929, -2.200000047683716, float2 - 0.800000011920929, int, 0, 4, float3);
        dusk/festive/b.T.set(dusk/festive/b.BASE).translate(0.0f, -2.8499999046325684, 0.0f).rotateX((-w.leanZ) * 0.8999999761581421).rotateZ(w.leanX * 0.8999999761581421);
        f7 = 1.5499999523162842;
        f8 = w.bob;
        dusk/festive/b.box(br, dusk/festive/b.T, (-f7), -2.0 * f7 + 0.20000000298023224 + f8, (-f7), f7, 0.20000000298023224 + f8, f7, -724502, 0, 5, float3);
        return;
    }
    
    private static int glow(int int) {
            // stack=3 locals=4 len=61
        i1 = int >> 16 & 255;
        i2 = int >> 8 & 255;
        i3 = int & 255;
        i1 = (int) (float) i1 + (float) 255 - i1 * 0.25;
        i2 = (int) (float) i2 + (float) 255 - i2 * 0.25;
        i3 = (int) (float) i3 + (float) 255 - i3 * 0.25;
        return -16777216 | i1 << 16 | i2 << 8 | i3;
    }
    
    private static int darker(int int, float float) {
            // stack=3 locals=5 len=42
        i2 = (int) (float) int >> 16 & 255 * float;
        i3 = (int) (float) int >> 8 & 255 * float;
        i4 = (int) (float) int & 255 * float;
        return int & -16777216 | i2 << 16 | i3 << 8 | i4;
    }
    
    private static void box(b$r br, Matrix4f mat, float float, float float2, float float3, float float4, float float5, float float6, int int, int int2, int int3, float float7) {
            // stack=13 locals=12 len=371
        new prim array[0] = float;
        new prim array[1] = float2;
        new prim array[2] = float3;
        new prim array[3] = float;
        new prim array[4] = float5;
        new prim array[5] = float3;
        new prim array[6] = float;
        new prim array[7] = float5;
        new prim array[8] = float6;
        new prim array[9] = float;
        new prim array[10] = float2;
        new prim array[11] = float6;
        dusk/festive/b.face(mat, int, int2, int3, float7, -1.0, 0.0f, 0.0f, 12, new prim array);
        new prim array[0] = float4;
        new prim array[1] = float2;
        new prim array[2] = float6;
        new prim array[3] = float4;
        new prim array[4] = float5;
        new prim array[5] = float6;
        new prim array[6] = float4;
        new prim array[7] = float5;
        new prim array[8] = float3;
        new prim array[9] = float4;
        new prim array[10] = float2;
        new prim array[11] = float3;
        dusk/festive/b.face(mat, int, int2, int3 + 1, float7, 1.0f, 0.0f, 0.0f, 12, new prim array);
        new prim array[0] = float;
        new prim array[1] = float2;
        new prim array[2] = float6;
        new prim array[3] = float4;
        new prim array[4] = float2;
        new prim array[5] = float6;
        new prim array[6] = float4;
        new prim array[7] = float2;
        new prim array[8] = float3;
        new prim array[9] = float;
        new prim array[10] = float2;
        new prim array[11] = float3;
        dusk/festive/b.face(mat, int, int2, int3 + 2, float7, 0.0f, -1.0, 0.0f, 12, new prim array);
        new prim array[0] = float;
        new prim array[1] = float5;
        new prim array[2] = float3;
        new prim array[3] = float4;
        new prim array[4] = float5;
        new prim array[5] = float3;
        new prim array[6] = float4;
        new prim array[7] = float5;
        new prim array[8] = float6;
        new prim array[9] = float;
        new prim array[10] = float5;
        new prim array[11] = float6;
        dusk/festive/b.face(mat, int, int2, int3 + 3, float7, 0.0f, 1.0f, 0.0f, 12, new prim array);
        new prim array[0] = float4;
        new prim array[1] = float2;
        new prim array[2] = float3;
        new prim array[3] = float4;
        new prim array[4] = float5;
        new prim array[5] = float3;
        new prim array[6] = float;
        new prim array[7] = float5;
        new prim array[8] = float3;
        new prim array[9] = float;
        new prim array[10] = float2;
        new prim array[11] = float3;
        dusk/festive/b.face(mat, int, int2, int3 + 4, float7, 0.0f, 0.0f, -1.0, 12, new prim array);
        new prim array[0] = float;
        new prim array[1] = float2;
        new prim array[2] = float6;
        new prim array[3] = float;
        new prim array[4] = float5;
        new prim array[5] = float6;
        new prim array[6] = float4;
        new prim array[7] = float5;
        new prim array[8] = float6;
        new prim array[9] = float4;
        new prim array[10] = float2;
        new prim array[11] = float6;
        dusk/festive/b.face(mat, int, int2, int3 + 5, float7, 0.0f, 0.0f, 1.0f, 12, new prim array);
        return;
    }
    
    private static /*vararg*/ void face(b$r br, Matrix4f mat, int int, int int2, int int3, float float, float float2, float float3, float float4, float[] floatArr) {
            // stack=8 locals=16 len=219
        i10 = 0;
          L3:
        if (i10 >= 4) goto L64;
        dusk/festive/b.CORNER[i10][0] = floatArr[i10 * 3];
        dusk/festive/b.CORNER[i10][1] = floatArr[i10 * 3 + 1];
        dusk/festive/b.CORNER[i10][2] = floatArr[i10 * 3 + 2];
        i10 += 1;
        goto L3;
          L64:
        i10 = dusk/festive/b.distance(dusk/festive/b.CORNER[0], dusk/festive/b.CORNER[1]) * float / 16.0;
        f11 = dusk/festive/b.distance(dusk/festive/b.CORNER[1], dusk/festive/b.CORNER[2]) * float / 16.0;
        f12 = (float) int3 * 5 % 7 / 16.0;
        f13 = (float) int3 * 3 % 7 / 16.0;
        f11 = java/lang/Math.min(f11, 1.0f - f12);
        i10 = java/lang/Math.min(i10, 1.0f - f13);
        /* new [F[] */
        new prim array[0] = f12;
        new prim array[1] = f13;
        0[2] = new prim array;
        new prim array[0] = f12;
        new prim array[1] = f13 + i10;
        1[2] = new prim array;
        new prim array[0] = f12 + f11;
        new prim array[1] = f13 + i10;
        2[2] = new prim array;
        new prim array[0] = f12 + f11;
        new prim array[1] = f13;
        3[2] = new prim array;
        o14 = new array;
        mat.transformDirection(dusk/festive/b.N.set(float2, float3, float4)).normalize();
        i15 = 0;
          L259:
        if (i15 >= 4) goto L345;
        mat.transformPosition(dusk/festive/b.P.set(dusk/festive/b.CORNER[i15][0], dusk/festive/b.CORNER[i15][1], dusk/festive/b.CORNER[i15][2]));
        br.vertex(dusk/festive/b.P, dusk/festive/b.N, o14[i15][0], o14[i15][1], int, int2);
        if (int2 >>> 24 <= 2) goto L339;
        br.glows = 1;
          L339:
        i15 += 1;
        goto L259;
          L345:
        return;
    }
    
    private static float distance(float[] floatArr, float[] floatArr2) {
            // stack=3 locals=5 len=39
        f2 = floatArr[0] - floatArr2[0];
        f3 = floatArr[1] - floatArr2[1];
        f4 = floatArr[2] - floatArr2[2];
        return (float) java/lang/Math.sqrt((double) f2 * f2 + f3 * f3 + f4 * f4);
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=199
        new prim array[0] = 1.899999976158142;
        new prim array[1] = 1.850000023841858;
        new prim array[2] = 1.75;
        new prim array[3] = 1.649999976158142;
        new prim array[4] = 1.5499999523162842;
        new prim array[5] = 1.4500000476837158;
        dusk/festive/b.SANTA_LENGTHS = new prim array;
        new prim array[0] = 4.0;
        new prim array[1] = 3.450000047683716;
        new prim array[2] = 2.8499999046325684;
        new prim array[3] = 2.25;
        new prim array[4] = 1.7000000476837158;
        new prim array[5] = 1.2000000476837158;
        dusk/festive/b.SANTA_WIDTHS = new prim array;
        new prim array[0] = 0.019999999552965164;
        new prim array[1] = 0.07000000029802322;
        new prim array[2] = 0.12999999523162842;
        new prim array[3] = 0.20000000298023224;
        new prim array[4] = 0.25999999046325684;
        new prim array[5] = 0.3199999928474426;
        dusk/festive/b.SANTA_SHARE = new prim array;
        new prim array[0] = 2.0f;
        new prim array[1] = 2.0f;
        new prim array[2] = 1.9500000476837158;
        new prim array[3] = 1.899999976158142;
        new prim array[4] = 1.7999999523162842;
        new prim array[5] = 1.7000000476837158;
        new prim array[6] = 1.600000023841858;
        dusk/festive/b.ELF_LENGTHS = new prim array;
        new prim array[0] = 3.9000000953674316;
        new prim array[1] = 3.299999952316284;
        new prim array[2] = 2.700000047683716;
        new prim array[3] = 2.1500000953674316;
        new prim array[4] = 1.600000023841858;
        new prim array[5] = 1.100000023841858;
        new prim array[6] = 0.699999988079071;
        dusk/festive/b.ELF_WIDTHS = new prim array;
        new prim array[0] = 0.019999999552965164;
        new prim array[1] = 0.05999999865889549;
        new prim array[2] = 0.10000000149011612;
        new prim array[3] = 0.15000000596046448;
        new prim array[4] = 0.20000000298023224;
        new prim array[5] = 0.2199999988079071;
        new prim array[6] = 0.25;
        dusk/festive/b.ELF_SHARE = new prim array;
        new org/joml/Matrix4f();
        dusk/festive/b.BASE = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/festive/b.T = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/festive/b.A = new org/joml/Matrix4f();
        new org/joml/Vector3f();
        dusk/festive/b.P = new org/joml/Vector3f();
        new org/joml/Vector3f();
        dusk/festive/b.N = new org/joml/Vector3f();
        /* new [[F[] */
        dusk/festive/b.CORNER = new array;
        return;
    }
}
