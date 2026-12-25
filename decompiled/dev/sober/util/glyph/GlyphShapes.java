// === dev/sober/util/glyph/GlyphShapes   (dev/sober/util/glyph/GlyphShapes.class)
final class GlyphShapes extends java/lang/Object {
    static final float[] ANKH;
    static final float[] SCARAB;
    static final float[] SPARK;
    static final float[] GRAIN;
    static final float[] DIAMOND;
    static final float[] DISK;
    static final float[] OCTAGON;
    static final float[] HALO;
    static final float[] EYE;
    static final float[] EYE_PUPIL;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static float[] ankh() {
            // stack=10 locals=1 len=63
        new dev/sober/util/glyph/GlyphShapes$Builder();
        o0 = new dev/sober/util/glyph/GlyphShapes$Builder();
        o0.quad(-0.17000000178813934, -1.0, 0.17000000178813934, -1.0, 0.09000000357627869, 0.05999999865889549, -0.09000000357627869, 0.05999999865889549);
        o0.quad(-0.5600000023841858, -0.019999999552965164, -0.09000000357627869, 0.03999999910593033, -0.09000000357627869, 0.20000000298023224, -0.5600000023841858, 0.25999999046325684);
        o0.quad(-0.09000000357627869, 0.03999999910593033, 0.09000000357627869, 0.03999999910593033, 0.09000000357627869, 0.20000000298023224, -0.09000000357627869, 0.20000000298023224);
        o0.quad(0.09000000357627869, 0.03999999910593033, 0.5600000023841858, -0.019999999552965164, 0.5600000023841858, 0.25999999046325684, 0.09000000357627869, 0.20000000298023224);
        o0.arc(0.0f, 0.6000000238418579, 0.1899999976158142, 0.2800000011920929, 0.30000001192092896, 0.41999998688697815, -1.5707963705062866, 4.71238899230957, 10);
        return o0.build();
    }
    
    private static float[] scarab() {
            // stack=11 locals=15 len=326
        new dev/sober/util/glyph/GlyphShapes$Builder();
        o0 = new dev/sober/util/glyph/GlyphShapes$Builder();
        f1 = 0.03500000014901161;
        f2 = -0.11999999731779099;
        f3 = 0.5600000023841858;
        f4 = 0.7799999713897705;
        i5 = 5;
        i6 = 0;
          L27:
        if (i6 >= i5) goto L188;
        d7 = 1.5707963267948966 + 3.141592653589793 * (double) i6 / (double) i5;
        d9 = 1.5707963267948966 + 3.141592653589793 * (double) i6 + 1 / (double) i5;
        f11 = f2 + (float) java/lang/Math.sin(d7) * f4;
        f12 = f2 + (float) java/lang/Math.sin(d9) * f4;
        f13 = (float) java/lang/Math.cos(d7) * f3 - f1;
        f14 = (float) java/lang/Math.cos(d9) * f3 - f1;
        o0.quad((-f1), f11, f13, f11, f14, f12, (-f1), f12);
        o0.quad(f1, (-f11) + 2.0f * f2, (-f13), (-f11) + 2.0f * f2, (-f14), (-f12) + 2.0f * f2, f1, (-f12) + 2.0f * f2);
        i6 += 1;
        goto L27;
          L188:
        o0.quad(-0.4399999976158142, 0.6200000047683716, 0.4399999976158142, 0.6200000047683716, 0.33000001311302185, 0.8600000143051147, -0.33000001311302185, 0.8600000143051147);
        o0.quad(-0.23999999463558197, 0.8600000143051147, 0.23999999463558197, 0.8600000143051147, 0.12999999523162842, 1.0f, -0.12999999523162842, 1.0f);
        new prim array[0] = -0.3400000035762787;
        new prim array[1] = 0.699999988079071;
        new prim array[2] = -0.6200000047683716;
        new prim array[3] = 0.800000011920929;
        new prim array[4] = -0.7400000095367432;
        new prim array[5] = 0.9800000190734863;
        0.054999999701976776.stroke(6, new prim array);
        new prim array[0] = 0.3400000035762787;
        new prim array[1] = 0.699999988079071;
        new prim array[2] = 0.6200000047683716;
        new prim array[3] = 0.800000011920929;
        new prim array[4] = 0.7400000095367432;
        new prim array[5] = 0.9800000190734863;
        0.054999999701976776.stroke(6, new prim array);
        new prim array[0] = -0.5;
        new prim array[1] = 0.11999999731779099;
        new prim array[2] = -0.8199999928474426;
        new prim array[3] = 0.20000000298023224;
        new prim array[4] = -0.9200000166893005;
        new prim array[5] = 0.03999999910593033;
        0.054999999701976776.stroke(6, new prim array);
        new prim array[0] = 0.5;
        new prim array[1] = 0.11999999731779099;
        new prim array[2] = 0.8199999928474426;
        new prim array[3] = 0.20000000298023224;
        new prim array[4] = 0.9200000166893005;
        new prim array[5] = 0.03999999910593033;
        0.054999999701976776.stroke(6, new prim array);
        new prim array[0] = -0.4399999976158142;
        new prim array[1] = -0.5199999809265137;
        new prim array[2] = -0.7400000095367432;
        new prim array[3] = -0.7200000286102295;
        new prim array[4] = -0.800000011920929;
        new prim array[5] = -0.9599999785423279;
        0.054999999701976776.stroke(6, new prim array);
        new prim array[0] = 0.4399999976158142;
        new prim array[1] = -0.5199999809265137;
        new prim array[2] = 0.7400000095367432;
        new prim array[3] = -0.7200000286102295;
        new prim array[4] = 0.800000011920929;
        new prim array[5] = -0.9599999785423279;
        0.054999999701976776.stroke(6, new prim array);
        return o0.build();
    }
    
    private static float[] spark() {
            // stack=9 locals=1 len=29
        new dev/sober/util/glyph/GlyphShapes$Builder();
        o0 = new dev/sober/util/glyph/GlyphShapes$Builder();
        o0.quad(0.0f, -1.0, 0.15000000596046448, 0.0f, 0.0f, 1.0f, -0.15000000596046448, 0.0f);
        o0.quad(-0.6200000047683716, 0.0f, 0.0f, -0.12999999523162842, 0.6200000047683716, 0.0f, 0.0f, 0.12999999523162842);
        return o0.build();
    }
    
    private static float[] grain() {
            // stack=9 locals=0 len=14
        new dev/sober/util/glyph/GlyphShapes$Builder();
        return new dev/sober/util/glyph/GlyphShapes$Builder().quad(-0.800000011920929, -0.6200000047683716, 0.7200000286102295, -0.8799999952316284, 0.8999999761581421, 0.46000000834465027, -0.5199999809265137, 0.8199999928474426).build();
    }
    
    private static float[] diamond() {
            // stack=9 locals=0 len=14
        new dev/sober/util/glyph/GlyphShapes$Builder();
        return new dev/sober/util/glyph/GlyphShapes$Builder().quad(0.0f, -1.0, 1.0f, 0.0f, 0.0f, 1.0f, -1.0, 0.0f).build();
    }
    
    private static float[] horusEye() {
            // stack=9 locals=2 len=167
        new dev/sober/util/glyph/GlyphShapes$Builder();
        o0 = new dev/sober/util/glyph/GlyphShapes$Builder().offset(-0.14000000059604645, 0.03999999910593033);
        o1 = dev/sober/util/glyph/GlyphShapes.curve(-0.9599999785423279, 0.0f, -0.07999999821186066, 0.6399999856948853, 0.7599999904632568, 0.019999999552965164, 9);
        o0.stroke(0.10000000149011612, dev/sober/util/glyph/GlyphShapes.append(o1, 1.2999999523162842, 0.019999999552965164));
        o0.stroke(0.07999999821186066, dev/sober/util/glyph/GlyphShapes.curve(-0.9599999785423279, 0.0f, -0.05999999865889549, -0.46000000834465027, 0.7599999904632568, 0.019999999552965164, 8));
        o0.stroke(0.11999999731779099, dev/sober/util/glyph/GlyphShapes.curve(-1.0, 0.46000000834465027, 0.019999999552965164, 0.9800000190734863, 1.2799999713897705, 0.5199999809265137, 9));
        new prim array[0] = -0.36000001430511475;
        new prim array[1] = -0.23999999463558197;
        new prim array[2] = -0.3799999952316284;
        new prim array[3] = -0.6000000238418579;
        new prim array[4] = -0.4399999976158142;
        new prim array[5] = -0.9599999785423279;
        0.09000000357627869.stroke(6, new prim array);
        new prim array[0] = 0.05999999865889549;
        new prim array[1] = -0.2199999988079071;
        new prim array[2] = 0.30000001192092896;
        new prim array[3] = -0.4399999976158142;
        new prim array[4] = 0.6000000238418579;
        new prim array[5] = -0.6000000238418579;
        new prim array[6] = 0.8500000238418579;
        new prim array[7] = -0.7200000286102295;
        new prim array[8] = 0.9800000190734863;
        new prim array[9] = -0.8600000143051147;
        new prim array[10] = 0.949999988079071;
        new prim array[11] = -0.9900000095367432;
        new prim array[12] = 0.8299999833106995;
        new prim array[13] = -1.0299999713897705;
        new prim array[14] = 0.7400000095367432;
        new prim array[15] = -0.9599999785423279;
        new prim array[16] = 0.7599999904632568;
        new prim array[17] = -0.8700000047683716;
        new prim array[18] = 0.8500000238418579;
        new prim array[19] = -0.8500000238418579;
        0.07999999821186066.stroke(20, new prim array);
        return o0.build();
    }
    
    private static float[] curve(float float, float float2, float float3, float float4, float float5, float float6, int int) {
            // stack=5 locals=11 len=76
        o7 = new prim array;
        i8 = 0;
          L13:
        if (i8 > int) goto L109;
        f9 = (float) i8 / (float) int;
        f10 = 1.0f - f9;
        o7[i8 * 2] = f10 * f10 * float + 2.0f * f10 * f9 * float3 + f9 * f9 * float5;
        o7[i8 * 2 + 1] = f10 * f10 * float2 + 2.0f * f10 * f9 * float4 + f9 * f9 * float6;
        i8 += 1;
        goto L13;
          L109:
        return o7;
    }
    
    private static float[] append(float[] floatArr, float float, float float2) {
            // stack=3 locals=4 len=21
        o3 = java/util/Arrays.copyOf(floatArr, floatArr.length + 2);
        o3[floatArr.length] = float;
        o3[floatArr.length + 1] = float2;
        return o3;
    }
    
    static void <clinit>() {
            // stack=10 locals=0 len=64
        dev/sober/util/glyph/GlyphShapes.ANKH = dev/sober/util/glyph/GlyphShapes.ankh();
        dev/sober/util/glyph/GlyphShapes.SCARAB = dev/sober/util/glyph/GlyphShapes.scarab();
        dev/sober/util/glyph/GlyphShapes.SPARK = dev/sober/util/glyph/GlyphShapes.spark();
        dev/sober/util/glyph/GlyphShapes.GRAIN = dev/sober/util/glyph/GlyphShapes.grain();
        dev/sober/util/glyph/GlyphShapes.DIAMOND = dev/sober/util/glyph/GlyphShapes.diamond();
        new dev/sober/util/glyph/GlyphShapes$Builder();
        dev/sober/util/glyph/GlyphShapes.DISK = new dev/sober/util/glyph/GlyphShapes$Builder().disk(0.0f, 0.0f, 1.0f, 1.0f, 12).build();
        new dev/sober/util/glyph/GlyphShapes$Builder();
        dev/sober/util/glyph/GlyphShapes.OCTAGON = new dev/sober/util/glyph/GlyphShapes$Builder().disk(0.0f, 0.0f, 1.0f, 1.0f, 8).build();
        new dev/sober/util/glyph/GlyphShapes$Builder();
        dev/sober/util/glyph/GlyphShapes.HALO = new dev/sober/util/glyph/GlyphShapes$Builder().arc(0.0f, 0.0f, 0.8399999737739563, 0.8399999737739563, 1.0f, 1.0f, 0.0f, 6.2831854820251465, 20).build();
        dev/sober/util/glyph/GlyphShapes.EYE = dev/sober/util/glyph/GlyphShapes.horusEye();
        new dev/sober/util/glyph/GlyphShapes$Builder();
        dev/sober/util/glyph/GlyphShapes.EYE_PUPIL = new dev/sober/util/glyph/GlyphShapes$Builder().offset(-0.14000000059604645, 0.03999999910593033).disk(-0.07999999821186066, 0.07000000029802322, 0.1899999976158142, 0.1899999976158142, 8).build();
        return;
    }
}
