// === dusk/feather/m   (dusk/feather/m.class)
final class m extends java/lang/Object {
    static final int WIDTH;
    static final int HEIGHT;
    static final int GLOW_WIDTH;
    static final int GLOW_HEIGHT;
    static final int GLOW_EDGE;
    static final int GLOW_FLAME;
    static final int GLOW_TIP;
    static final int GLOW_SOFT;
    static final m$w SERAPH_PRIMARY;
    static final m$w SERAPH_SECONDARY;
    static final m$w SERAPH_COVERT;
    static final m$w SERAPH_DOWN;
    static final m$w RAVEN_PRIMARY;
    static final m$w RAVEN_SECONDARY;
    static final m$w RAVEN_COVERT;
    static final m$w RAVEN_DOWN;
    static final m$w PHOENIX_PRIMARY;
    static final m$w PHOENIX_SECONDARY;
    static final m$w PHOENIX_COVERT;
    static final m$w PHOENIX_DOWN;
    static final m$w CLAW;
    static final m$w EMBER;
    static final m$w DRAGON_SCALE;
    static final m$w SERAPH_TERTIAL;
    static final m$w RAVEN_TERTIAL;
    static final m$w PHOENIX_TERTIAL;
    static final m$w ALULA;
    static final m$w MEMBRANE;
    static final m$w FORE;
    static final m$w HIND;
    static final m$w FORE_SPOTS;
    static final m$w HIND_SPOTS;
    static final m$w LIMB;
    static final m$w BLANKET;
    static final m$w BONE;
    static final m$v SERAPH_P;
    static final m$v SERAPH_S;
    static final m$v SERAPH_T;
    static final m$v SERAPH_C;
    static final m$v SERAPH_D;
    static final m$v RAVEN_P;
    static final m$v RAVEN_S;
    static final m$v RAVEN_T;
    static final m$v RAVEN_C;
    static final m$v RAVEN_D;
    static final m$v PHOENIX_P;
    static final m$v PHOENIX_S;
    static final m$v PHOENIX_T;
    static final m$v PHOENIX_C;
    static final m$v PHOENIX_D;
    static final m$v ALULA_F;
    static final float[] D_SHOULDER;
    static final float[] D_ELBOW;
    static final float[] D_WRIST;
    static final float[] D_BODY;
    static final float[][] D_TIPS;
    static final float D_MIN_A;
    static final float D_MIN_B;
    static final float D_SIZE;
    static final float D_SCALLOP;
    static final float[][] FORE_POINTS;
    static final float[][] HIND_POINTS;
    static final float FORE_MIN_A;
    static final float FORE_MIN_B;
    static final float FORE_SIZE;
    static final float HIND_MIN_A;
    static final float HIND_MIN_B;
    static final float HIND_SIZE;
    static final float[] EYE;
    static final float[][] APEX_SPOTS;
    private static final float[][] FORE_OUTLINE;
    private static final float[][] HIND_OUTLINE;
    private static final float[][] FORE_DOTS;
    private static final float[][] HIND_DOTS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int[][] paint() {
            // stack=5 locals=3 len=183
        o0 = new prim array;
        o1 = new prim array;
        java/util/Arrays.fill(o0, 14211288);
        java/util/Arrays.fill(o1, 16777215);
        /* new java/lang/Runnable[] */
        new array[0] = [lambda: run(o0, o1)];
        new array[1] = [lambda: run(o0, o1)];
        new array[2] = [lambda: run(o0, o1)];
        new array[3] = [lambda: run(o0, o1)];
        new array[4] = [lambda: run(o0, o1)];
        new array[5] = [lambda: run(o0, o1)];
        new array[6] = [lambda: run(o0, o1)];
        new array[7] = [lambda: run(o0, o1)];
        new array[8] = [lambda: run(o0, o1)];
        new array[9] = [lambda: run(o0, o1)];
        new array[10] = [lambda: run(o0, o1)];
        new array[11] = [lambda: run(o0, o1)];
        new array[12] = [lambda: run(o0, o1)];
        new array[13] = [lambda: run(o0, o1)];
        new array[14] = [lambda: run(o0, o1)];
        new array[15] = [lambda: run(o0, o1)];
        new array[16] = [lambda: run(o0, o1)];
        new array[17] = [lambda: run(o1)];
        new array[18] = [lambda: run(o0, o1)];
        new array[19] = [lambda: run(o0, o1)];
        new array[20] = [lambda: run(o0, o1)];
        new array[21] = [lambda: run(o0, o1)];
        new array[22] = [lambda: run(o0, o1)];
        new array[23] = [lambda: run(o0, o1)];
        new array[24] = [lambda: run(o0, o1)];
        o2 = new array;
        java/util/stream/IntStream.range(0, o2.length).parallel().forEach([lambda: accept(o2)]);
        /* new [I[] */
        new array[0] = o0;
        new array[1] = o1;
        return new array;
    }
    
    private static void vane(m$v mv, float float, float[] floatArr) {
            // stack=9 locals=7 len=182
        f3 = 0.0f;
        if (Float.compare(float, mv.base) <= 0) goto L118;
        f4 = dusk/feather/m.clamp01(float - mv.base / mv.rise);
        f3 = (float) java/lang/Math.sqrt((double) f4 * 2.0f - f4);
        f3 = f3 * 1.0f - mv.taper * dusk/feather/m.smooth(0.10000000149011612, 1.0f, float);
        f5 = 1.0f - mv.cap;
        if (Float.compare(float, f5) <= 0) goto L118;
        f6 = dusk/feather/m.clamp01(float - f5 / mv.cap);
        f3 = f3 * (float) java/lang/Math.pow(java/lang/Math.max(0.0, 1.0 - java/lang/Math.pow((double) f6, (double) mv.round)), (double) 1.0f / mv.round);
          L118:
        if (Float.compare(mv.wave, 0.0f) != 0) goto L131;
        goto L163;
          L131:
          L163:
        f4 = mv.wave * (float) java/lang/Math.sin((double) float * 19.0 + (float) mv.seed) * dusk/feather/m.smooth(0.15000000596046448, 0.44999998807907104, float);
        f5 = mv.outer * f3 * 1.0f + f4;
        f6 = mv.inner * f3 * 1.0f - f4 * 0.800000011920929;
        if (Float.compare(mv.notch, 0.0f) <= 0) goto L268;
        f5 = f5 * 1.0f - mv.notchOuter * dusk/feather/m.smooth(mv.notch - 0.019999999552965164, mv.notch + 0.07000000029802322, float);
        f6 = f6 * 1.0f - mv.notchInner * dusk/feather/m.smooth(mv.notch - 0.07999999821186066, mv.notch + 0.05000000074505806, float);
          L268:
        floatArr[0] = f5;
        floatArr[1] = f6;
        floatArr[2] = mv.shaft + mv.bend * float * float;
        return;
    }
    
    private static float barb(float float, float float2, float float3, float float4, float float5) {
            // stack=3 locals=5 len=13
        return float * float4 - java/lang/Math.abs(float2) * float3 * 1.0499999523162842 / float5;
    }
    
    private static boolean inFeather(m$v mv, float float, float float2, float[] floatArr, float float3, float float4) {
            // stack=7 locals=18 len=220
        if (Float.compare(float2, 0.012000000104308128) < 0) goto L16;
        if (Float.compare(float2, 0.996999979019165) <= 0) goto L18;
          L16:
        return 0;
          L18:
        f6 = float - floatArr[2];
        f7 = 0.017999999225139618 * 1.0f - 0.6000000238418579 * float2;
        if (Float.compare(float2, mv.base + 0.11999999731779099) >= 0) goto L64;
        if (Float.compare(java/lang/Math.abs(f6), f7) >= 0) goto L64;
        return 1;
          L64:
        if (Float.compare(f6, 0.0f) >= 0) goto L77;
        goto L80;
          L77:
          L80:
        f8 = floatArr[1];
        f9 = java/lang/Math.abs(f6);
        if (Float.compare(f9, f8) < 0) goto L99;
        return 0;
          L99:
        f10 = f9 / f8;
        f11 = float4 / 64.0;
        f12 = dusk/feather/m.barb(float2, f6, float3, float4, f11);
        if (Float.compare(mv.splits, 0.0f) <= 0) goto L287;
        if (Float.compare(float2, mv.base + 0.07999999821186066) <= 0) goto L287;
        i13 = (int) java/lang/Math.floor((double) f12);
        if (Float.compare(f6, 0.0f) >= 0) goto L170;
        goto L171;
          L170:
          L171:
        i14 = 1;
        if (Float.compare(dusk/feather/m.hash(i13 * 2 + i14, mv.seed), mv.splits) >= 0) goto L287;
        f15 = 1.0f - mv.splitDepth * 0.3499999940395355 + 0.6499999761581421 * dusk/feather/m.hash(i13 * 2 + i14, mv.seed + 7);
        if (Float.compare(f10, f15) <= 0) goto L287;
        f16 = java/lang/Math.abs(dusk/feather/m.fract(f12) - 0.5);
        f17 = f10 - f15 / java/lang/Math.max(0.05000000074505806, 1.0f - f15);
        if (Float.compare(f16, 0.05000000074505806 + 0.20000000298023224 * f17) >= 0) goto L287;
        return 0;
          L287:
        if (Float.compare(mv.fluff, 0.0f) <= 0) goto L386;
        if (Float.compare(float2, mv.base + mv.fluff) >= 0) goto L386;
        i13 = float2 - mv.base / mv.fluff;
        if (Float.compare(f6, 0.0f) >= 0) goto L347;
        goto L348;
          L347:
          L348:
        i14 = dusk/feather/m.hash(0 + 1, mv.seed + 13);
        if (Float.compare(f10, 0.44999998807907104 + 0.550000011920929 * i13 + 0.25 * i14) <= 0) goto L386;
        return 0;
          L386:
        return 1;
    }
    
    private static void feather(int[] intArr, int[] intArr2, m$w mw, m$v mv) {
            // stack=7 locals=29 len=612
        i4 = mw.w;
        i5 = mw.h;
        /* new [[F[] */
        o6 = new array;
        i7 = 0;
          L26:
        if (i7 >= o6.length) goto L70;
        f8 = 1.0f - (float) i7 + 0.5 / (float) i5 * 3.0;
        dusk/feather/m.vane(mv, f8, o6[i7]);
        i7 += 1;
        goto L26;
          L70:
        i7 = new prim array;
        f8 = new prim array;
        o9 = new prim array;
        i10 = 0;
          L88:
        if (i10 >= i5) goto L707;
        f11 = 1.0f - (float) i10 + 0.5 / (float) i5;
        dusk/feather/m.vane(mv, f11, i7);
        dusk/feather/m.vane(mv, java/lang/Math.min(1.0f, f11 + 0.004000000189989805), f8);
        dusk/feather/m.vane(mv, java/lang/Math.max(0.0f, f11 - 0.004000000189989805), o9);
        i12 = 0;
          L153:
        if (i12 >= i4) goto L701;
        f13 = (float) i12 + 0.5 / (float) i4;
        i14 = 0;
        i15 = 0;
          L179:
        if (i15 >= 3) goto L281;
        o16 = o6[i10 * 3 + i15];
        f17 = 1.0f - (float) i10 * 3 + i15 + 0.5 / (float) i5 * 3.0;
        i18 = 0;
          L224:
        if (i18 >= 3) goto L275;
        if (dusk/feather/m.inFeather(mv, (float) i12 + (float) i18 + 0.5 / 3.0 / (float) i4, f17, o16, (float) i4, (float) i5) == 0) goto L269;
        i14 += 1;
          L269:
        i18 += 1;
        goto L224;
          L275:
        i15 += 1;
        goto L179;
          L281:
        i15 = (float) i14 / 9.0;
        o16 = f13 - i7[2];
        if (Float.compare(o16, 0.0f) >= 0) goto L316;
        goto L320;
          L316:
          L320:
        f17 = java/lang/Math.max(i7[0], i7[1]);
        i18 = java/lang/Math.abs(o16);
        f19 = java/lang/Math.min(1.0f, i18 / f17);
        if (Float.compare(o16, 0.0f) >= 0) goto L354;
        goto L355;
          L354:
          L355:
        i20 = 1;
        f21 = f8[i20] - o9[i20] / 0.00800000037997961 * (float) i4 / (float) i5;
        f22 = f17 - i18 * (float) i4 / (float) java/lang/Math.sqrt((double) 1.0f + f21 * f21);
        f23 = dusk/feather/m.barb(f11, o16, (float) i4, (float) i5, (float) i5 / 64.0);
        f24 = 0.5 + 0.5 * (float) java/lang/Math.cos(6.283185307179586 * (double) f23);
        f24 = f24 * f24;
        f24 = f24 * f24;
        f25 = 0.9300000071525574 + 0.04500000178813934 * (float) java/lang/Math.sin(3.141592653589793 * (double) f19) - 0.07000000029802322 * f19 * f19 * f19 - 0.05000000074505806 * f24;
        f25 = f25 - 0.07500000298023224 * 1.0f - dusk/feather/m.smooth(0.0f, 2.4000000953674316, f22);
        f26 = 0.024000000208616257 - 0.01600000075995922 * f11;
        if (Float.compare(i18, f26) >= 0) goto L557;
        if (Float.compare(f11, 0.009999999776482582) <= 0) goto L557;
        goto L558;
          L557:
          L558:
        i27 = 0;
        if (i27 == 0) goto L587;
        f28 = i18 / f26;
        f25 = 0.9900000095367432 - 0.2199999988079071 * f28 * f28;
          L587:
        if (Float.compare(f11, mv.base + mv.fluff) >= 0) goto L639;
        f25 = dusk/feather/m.lerp(f25, 0.9700000286102295, 0.5 * 1.0f - dusk/feather/m.clamp01(f11 - mv.base / java/lang/Math.max(0.009999999776482582, mv.fluff)));
          L639:
        f25 = f25 - 0.03500000014901161 * dusk/feather/m.smooth(0.8600000143051147, 1.0f, f11);
        if (Float.compare(i15, 0.0f) <= 0) goto L687;
        goto L690;
          L687:
          L690:
        dusk/feather/m.put(2048, mw.x + i12, mw.y + i10, f25, 0.8500000238418579, i15);
        i12 += 1;
        goto L153;
          L701:
        i10 += 1;
        goto L88;
          L707:
        i10 = i4 / 2;
        f11 = i5 / 2;
        i12 = mw.x / 2;
        f13 = mw.y / 2;
        i14 = new prim array;
        i15 = 0;
          L743:
        if (i15 >= f11) goto L1162;
        o16 = 0;
          L753:
        if (o16 >= i10) goto L1156;
        f17 = 0;
        i18 = 0.0f;
        f19 = 0;
          L769:
        if (f19 >= 2) goto L1113;
        i20 = 1.0f - (float) i15 * 2 + f19 + 0.5 / (float) i5;
        dusk/feather/m.vane(mv, i20, i14);
        f21 = 0;
          L806:
        if (f21 >= 2) goto L1107;
        f22 = (float) o16 * 2 + f21 + 0.5 / (float) i4;
        if (dusk/feather/m.inFeather(mv, f22, i20, i14, (float) i4, (float) i5) != 0) goto L852;
        goto L1101;
          L852:
        f17 += 1;
        f23 = f22 - i14[2];
        if (Float.compare(f23, 0.0f) >= 0) goto L881;
        goto L885;
          L881:
          L885:
        f24 = java/lang/Math.max(i14[0], i14[1]);
        f25 = java/lang/Math.min(1.0f, java/lang/Math.abs(f23) / f24);
        if (Float.compare(java/lang/Math.abs(f23), 0.029999999329447746) >= 0) goto L930;
        goto L931;
          L930:
          L931:
        f26 = 0.0f;
        switch (mv.glow) {
          // (switch bodies unparsed)
        }
          L964:
        goto L1089;
          L999:
        goto L1089;
          L1041:
        goto L1089;
          L1076:
          L1089:
        i27 = 0.30000001192092896 * dusk/feather/m.smooth(0.20000000298023224, 1.0f, f25);
        i18 = i18 + dusk/feather/m.clamp01(i27);
          L1101:
        f21 += 1;
        goto L806;
          L1107:
        f19 += 1;
        goto L769;
          L1113:
        if (f17 != 0) goto L1122;
        goto L1128;
          L1122:
          L1128:
        f19 = i18 / 4.0;
        dusk/feather/m.put(intArr2, 1024, i12 + o16, f13 + i15, 1.0f, f19);
        o16 += 1;
        goto L753;
          L1156:
        i15 += 1;
        goto L743;
          L1162:
        return;
    }
    
    private static void scales(int[] intArr, int[] intArr2, m$w mw, float float, float float2, boolean boolean) {
            // stack=9 locals=13 len=156
        i6 = 0;
          L3:
        if (i6 >= mw.h) goto L178;
        i7 = 0;
          L15:
        if (i7 >= mw.w) goto L172;
        f8 = (float) i6 + 0.5 / (float) mw.h;
        if (boolean == 0) goto L70;
        goto L71;
          L70:
          L71:
        o9 = dusk/feather/m.scale((float) i6 + 0.5, float, 1.0f + 0.6000000238418579 * f8 * 1.0f, float2);
        f10 = 1.0f;
        if (boolean == 0) goto L139;
        f11 = float * 1.600000023841858 * 0.75;
        f12 = (float) mw.h - f11 * 0.550000011920929 - f11 * 0.44999998807907104 * o9[2];
        f10 = dusk/feather/m.clamp01(f12 - (float) i6 + 0.5);
          L139:
        dusk/feather/m.put(intArr, 2048, mw.x + i7, mw.y + i6, o9[0], f10);
        i7 += 1;
        goto L15;
          L172:
        i6 += 1;
        goto L3;
          L178:
        i6 = 0;
          L181:
        if (i6 >= mw.h / 2) goto L278;
        i7 = 0;
          L195:
        if (i7 >= mw.w / 2) goto L272;
        f8 = dusk/feather/m.scale((float) i7 * 2 + 1, (float) i6 * 2 + 1, float, float2);
        dusk/feather/m.put(intArr2, 1024, mw.x / 2 + i7, mw.y / 2 + i6, 1.0f, 0.07999999821186066 + 0.5 * f8[1]);
        i7 += 1;
        goto L195;
          L272:
        i6 += 1;
        goto L181;
          L278:
        return;
    }
    
    private static float[] scale(float float, float float2, float float3, float float4) {
            // stack=6 locals=15 len=118
        f4 = float3 * 2.0f * float4;
        f5 = float3 * 1.600000023841858 * 0.75;
        f6 = (float) java/lang/Math.floor((double) float2 / f5);
        if ((int) f6 & 1 != 0) goto L45;
        goto L48;
          L45:
          L48:
        f7 = 0.0f + 0.5;
        f8 = dusk/feather/m.fract(f7) - 0.5;
        f9 = dusk/feather/m.fract(float2 / f5);
        f10 = 1.0f - 4.0 * f8 * f8;
        f11 = 0.6200000047683716 + 0.3799999952316284 * f10;
        f12 = f9 / java/lang/Math.max(0.20000000298023224, f11);
        f13 = 0.9399999976158142 - 0.10000000149011612 * dusk/feather/m.smooth(0.550000011920929, 1.0f, f12) + 0.029999999329447746 * 1.0f - java/lang/Math.abs(f8) * 2.0f - 0.05000000074505806 * 1.0f - dusk/feather/m.smooth(0.0f, 0.20000000298023224, f9);
        if (Float.compare(f12, 1.0800000429153442) >= 0) goto L180;
        goto L181;
          L180:
          L181:
        f14 = 1 * (float) 0;
        new prim array[0] = f13;
        new prim array[1] = f14;
        new prim array[2] = f10;
        return new prim array;
    }
    
    private static void limb(int[] intArr, int[] intArr2) {
            // stack=10 locals=8 len=127
        o2 = dusk/feather/m.LIMB;
        i3 = 0;
          L6:
        if (i3 >= o2.h) goto L123;
        f4 = (float) i3 + 0.5 / (float) o2.h;
        i5 = 0;
          L31:
        if (i5 >= o2.w) goto L117;
        o6 = dusk/feather/m.scale((float) i5 + 0.5, (float) i3 + 0.5, 3.5999999046325684, 1.0f);
        f7 = o6[0] * 0.9200000166893005 + 0.07999999821186066 * (float) java/lang/Math.sin(3.141592653589793 * (double) f4);
        dusk/feather/m.put(intArr, 2048, o2.x + i5, o2.y + i3, f7, 1.0f);
        i5 += 1;
        goto L31;
          L117:
        i3 += 1;
        goto L6;
          L123:
        i3 = 0;
          L125:
        if (i3 >= o2.h / 2) goto L221;
        f4 = 0;
          L138:
        if (f4 >= o2.w / 2) goto L215;
        i5 = (float) i3 * 2 + 1.0f / (float) o2.h;
        dusk/feather/m.put(intArr2, 1024, o2.x / 2 + f4, o2.y / 2 + i3, 1.0f, 0.25 + 0.44999998807907104 * 1.0f - java/lang/Math.abs(i5 - 0.5) * 2.0f);
        f4 += 1;
        goto L138;
          L215:
        i3 += 1;
        goto L125;
          L221:
        return;
    }
    
    private static void bone(int[] intArr, int[] intArr2) {
            // stack=6 locals=13 len=165
        o2 = dusk/feather/m.BONE;
        i3 = 0;
          L6:
        if (i3 >= o2.h) goto L230;
        f4 = (float) i3 + 0.5 / (float) o2.h;
        i5 = 0;
          L31:
        if (i5 >= o2.w) goto L224;
        f6 = (float) i5 + 0.5 / (float) o2.w;
        f7 = 0.0f;
        new prim array[0] = 0.2199999988079071;
        new prim array[1] = 0.5;
        new prim array[2] = 0.7400000095367432;
        o8 = new prim array;
        i9 = o8.length;
        i10 = 0;
          L89:
        if (i10 >= i9) goto L141;
        f11 = o8[i10];
        f12 = java/lang/Math.abs(f6 - f11) * 40.0;
        f7 = java/lang/Math.max(f7, (float) java/lang/Math.exp((double) (-f12) * f12));
        i10 += 1;
        goto L89;
          L141:
        o8 = 0.6200000047683716 + 0.36000001430511475 * (float) java/lang/Math.sin(3.141592653589793 * (double) f4) - 0.1599999964237213 * f7 + 0.03999999910593033 * dusk/feather/m.noise((float) i5 * 0.07999999821186066, (float) i3 * 0.30000001192092896, 5) - 0.5;
        dusk/feather/m.put(intArr, 2048, o2.x + i5, o2.y + i3, o8, 1.0f);
        i5 += 1;
        goto L31;
          L224:
        i3 += 1;
        goto L6;
          L230:
        i3 = 0;
          L232:
        if (i3 >= o2.h / 2) goto L294;
        f4 = 0;
          L245:
        if (f4 >= o2.w / 2) goto L288;
        dusk/feather/m.put(intArr2, 1024, o2.x / 2 + f4, o2.y / 2 + i3, 1.0f, 0.0f);
        f4 += 1;
        goto L245;
          L288:
        i3 += 1;
        goto L232;
          L294:
        return;
    }
    
    private static void claw(int[] intArr, int[] intArr2) {
            // stack=7 locals=12 len=230
        o2 = dusk/feather/m.CLAW;
        i3 = 0;
          L6:
        if (i3 >= o2.h) goto L349;
        i4 = 0;
          L17:
        if (i4 >= o2.w) goto L343;
        i5 = 0;
        i6 = 0;
          L32:
        if (i6 >= 3) goto L171;
        i7 = 0;
          L41:
        if (i7 >= 3) goto L165;
        f8 = 1.0f - (float) i3 + (float) i6 + 0.5 / 3.0 / (float) o2.h;
        f9 = (float) i4 + (float) i7 + 0.5 / 3.0 / (float) o2.w;
        f10 = 0.41999998688697815 * (float) java/lang/Math.pow((double) java/lang/Math.max(0.0f, 1.0f - f8), 0.85);
        f11 = 0.3799999952316284 + 0.30000001192092896 * f8 * f8;
        if (Float.compare(f8, 0.019999999552965164) <= 0) goto L159;
        if (Float.compare(java/lang/Math.abs(f9 - f11), f10 / 2.0f) >= 0) goto L159;
        i5 += 1;
          L159:
        i7 += 1;
        goto L41;
          L165:
        i6 += 1;
        goto L32;
          L171:
        i6 = 1.0f - (float) i3 + 0.5 / (float) o2.h;
        i7 = (float) i4 + 0.5 / (float) o2.w;
        f8 = java/lang/Math.max(0.009999999776482582, 0.41999998688697815 * (float) java/lang/Math.pow((double) java/lang/Math.max(0.0f, 1.0f - i6), 0.85));
        f9 = i7 - 0.3799999952316284 + 0.30000001192092896 * i6 * i6 / f8 / 2.0f;
        f10 = 0.9700000286102295 - 0.25 * f9 * f9 - 0.18000000715255737 * 1.0f - dusk/feather/m.smooth(0.0f, 0.30000001192092896, i6) - 0.05000000074505806 * 0.5 + 0.5 * (float) java/lang/Math.cos((double) i6 * 70.0);
        dusk/feather/m.put(intArr, 2048, o2.x + i4, o2.y + i3, f10, (float) i5 / 9.0);
        i4 += 1;
        goto L17;
          L343:
        i3 += 1;
        goto L6;
          L349:
        i3 = 0;
          L351:
        if (i3 >= o2.h / 2) goto L413;
        i4 = 0;
          L364:
        if (i4 >= o2.w / 2) goto L407;
        dusk/feather/m.put(intArr2, 1024, o2.x / 2 + i4, o2.y / 2 + i3, 1.0f, 0.0f);
        i4 += 1;
        goto L364;
          L407:
        i3 += 1;
        goto L351;
          L413:
        return;
    }
    
    private static void ember(int[] intArr) {
            // stack=9 locals=8 len=94
        o1 = dusk/feather/m.EMBER;
        i2 = 0;
          L6:
        if (i2 >= o1.h / 2) goto L147;
        i3 = 0;
          L18:
        if (i3 >= o1.w / 2) goto L141;
        f4 = (float) i3 + 0.5 / (float) o1.w / 2.0f * 2.0f - 1.0f;
        f5 = (float) i2 + 0.5 / (float) o1.h / 2.0f * 2.0f - 1.0f;
        f6 = (float) java/lang/Math.sqrt((double) f4 * f4 + f5 * f5);
        f7 = dusk/feather/m.clamp01(1.0f - f6);
        dusk/feather/m.put(intArr, 1024, o1.x / 2 + i3, o1.y / 2 + i2, 1.0f, f7 * f7 * 0.6000000238418579 + 0.4000000059604645 * f7);
        i3 += 1;
        goto L18;
          L141:
        i2 += 1;
        goto L6;
          L147:
        return;
    }
    
    private static void membrane(int[] intArr, int[] intArr2) {
            // stack=8 locals=22 len=303
        o2 = dusk/feather/m.MEMBRANE;
        o3 = dusk/feather/m.dragonOutline();
        o4 = dusk/feather/m.dragonVeins();
        i5 = 0;
          L16:
        if (i5 >= 2) goto L582;
        if (i5 != 0) goto L34;
        goto L40;
          L34:
          L40:
        i6 = o2.w / 2;
        if (i5 != 0) goto L54;
        goto L60;
          L54:
          L60:
        i7 = o2.h / 2;
        if (i5 != 0) goto L74;
        goto L80;
          L74:
          L80:
        i8 = o2.x / 2;
        if (i5 != 0) goto L94;
        goto L100;
          L94:
          L100:
        i9 = o2.y / 2;
        f10 = 38.5 / (float) i6;
        i11 = 0;
          L113:
        if (i11 >= i7) goto L576;
        i12 = 0;
          L123:
        if (i12 >= i6) goto L570;
        f13 = -2.5 + (float) i12 + 0.5 * f10;
        f14 = -9.5 + (float) i11 + 0.5 * f10;
        f15 = dusk/feather/m.dragonDistance(f13, f14, o3);
        f16 = dusk/feather/m.clamp01(0.5 + f15 / f10);
        if (Float.compare(f16, 0.0f) > 0) goto L242;
        if (i5 != 0) goto L220;
        dusk/feather/m.put(intArr, 2048, i8 + i12, i9 + i11, 0.800000011920929, 0.0f);
        goto L564;
          L220:
        dusk/feather/m.put(intArr2, 1024, i8 + i12, i9 + i11, 1.0f, 0.0f);
        goto L564;
          L242:
        f17 = 99.0;
        o18 = o4;
        i19 = o18.length;
        i20 = 0;
          L259:
        if (i20 >= i19) goto L314;
        o21 = o18[i20];
        f17 = java/lang/Math.min(f17, dusk/feather/m.segment(f13, f14, o21[0], o21[1], o21[2], o21[3]) - o21[4]);
        i20 += 1;
        goto L259;
          L314:
        o18 = dusk/feather/m.trailingDistance(f13, f14);
        if (i5 != 0) goto L505;
        i19 = dusk/feather/m.noise(f13 * 1.399999976158142, f14 * 1.399999976158142, 3) * 0.6000000238418579 + dusk/feather/m.noise(f13 * 3.0999999046325684, f14 * 3.0999999046325684, 4) * 0.4000000059604645;
        i20 = 0.8600000143051147 + 0.07999999821186066 * i19 - 0.5;
        i20 = i20 - 0.02500000037252903 * 0.5 + 0.5 * (float) java/lang/Math.sin((double) o18 * 9.0);
        i20 = i20 - 0.30000001192092896 * 1.0f - dusk/feather/m.smooth(0.0f, 0.1599999964237213, f17);
        i20 = i20 + 0.05000000074505806 * 1.0f - dusk/feather/m.smooth(0.0f, 0.5, f17 + 0.10000000149011612);
        i20 = i20 * 0.7799999713897705 + 0.2199999988079071 * dusk/feather/m.smooth(0.0f, 1.100000023841858, o18);
        dusk/feather/m.put(intArr, 2048, i8 + i12, i9 + i11, i20, f16);
        goto L564;
          L505:
        i19 = 0.8999999761581421 * 1.0f - dusk/feather/m.smooth(0.0f, 0.41999998688697815, f17) + 0.25 * 1.0f - dusk/feather/m.smooth(0.0f, 0.44999998807907104, o18);
        dusk/feather/m.put(intArr2, 1024, i8 + i12, i9 + i11, 1.0f, f16 * dusk/feather/m.clamp01(i19));
          L564:
        i12 += 1;
        goto L123;
          L570:
        i11 += 1;
        goto L113;
          L576:
        i5 += 1;
        goto L16;
          L582:
        return;
    }
    
    static float[][] dragonOutline() {
            // stack=5 locals=0 len=43
        /* new [F[] */
        new array[0] = dusk/feather/m.D_SHOULDER;
        new array[1] = dusk/feather/m.D_ELBOW;
        new array[2] = dusk/feather/m.D_WRIST;
        new array[3] = dusk/feather/m.D_TIPS[0];
        new array[4] = dusk/feather/m.D_TIPS[1];
        new array[5] = dusk/feather/m.D_TIPS[2];
        new array[6] = dusk/feather/m.D_TIPS[3];
        new array[7] = dusk/feather/m.D_BODY;
        return new array;
    }
    
    private static float dragonDistance(float float, float float2, float[][] floatArrArr) {
            // stack=6 locals=9 len=55
        f3 = dusk/feather/m.polygonDistance(float, float2, floatArrArr);
        i4 = 3;
          L10:
        if (i4 >= 7) goto L82;
        o5 = floatArrArr[i4];
        o6 = floatArrArr[i4 + 1 % floatArrArr.length];
        o7 = dusk/feather/m.scallop(o5, o6);
        f8 = o7[2] - (float) java/lang/Math.hypot((double) float - o7[0], (double) float2 - o7[1]);
        f3 = java/lang/Math.min(f3, (-f8));
        i4 += 1;
        goto L10;
          L82:
        return f3;
    }
    
    private static float trailingDistance(float float, float float2) {
            // stack=6 locals=6 len=48
        f2 = 99.0;
        o3 = dusk/feather/m.dragonOutline();
        i4 = 3;
          L11:
        if (i4 >= 7) goto L73;
        o5 = dusk/feather/m.scallop(o3[i4], o3[i4 + 1 % o3.length]);
        f2 = java/lang/Math.min(f2, java/lang/Math.abs((float) java/lang/Math.hypot((double) float - o5[0], (double) float2 - o5[1]) - o5[2]));
        i4 += 1;
        goto L11;
          L73:
        return f2;
    }
    
    static float[] scallop(float[] floatArr, float[] floatArr2) {
            // stack=6 locals=13 len=160
        f2 = floatArr[0] + floatArr2[0] / 2.0f;
        f3 = floatArr[1] + floatArr2[1] / 2.0f;
        f4 = floatArr2[0] - floatArr[0];
        f5 = floatArr2[1] - floatArr[1];
        f6 = (float) java/lang/Math.hypot((double) f4, (double) f5);
        f7 = 0.17000000178813934 * f6;
        f8 = f6 * f6 / 4.0 + f7 * f7 / 2.0f * f7;
        f9 = f5 / f6;
        f10 = (-f4) / f6;
        new prim array[0] = dusk/feather/m.D_WRIST[0] + dusk/feather/m.D_SHOULDER[0] + dusk/feather/m.D_TIPS[2][0] / 3.0;
        new prim array[1] = dusk/feather/m.D_WRIST[1] + dusk/feather/m.D_SHOULDER[1] + dusk/feather/m.D_TIPS[2][1] / 3.0;
        o11 = new prim array;
        if (Float.compare(o11[0] - f2 * f9 + o11[1] - f3 * f10, 0.0f) <= 0) goto L185;
        f9 = (-f9);
        f10 = (-f10);
          L185:
        f12 = f8 - f7;
        new prim array[0] = f2 + f9 * f12;
        new prim array[1] = f3 + f10 * f12;
        new prim array[2] = f8;
        return new prim array;
    }
    
    private static float[][] dragonVeins() {
            // stack=8 locals=13 len=328
        new java/util/ArrayList();
        o0 = new java/util/ArrayList();
        o1 = dusk/feather/m.D_WRIST;
        i2 = 0;
          L14:
        if (i2 >= 3) goto L211;
        o3 = dusk/feather/m.D_TIPS[i2];
        o4 = dusk/feather/m.D_TIPS[i2 + 1];
        new prim array[0] = 0.30000001192092896;
        new prim array[1] = 0.6200000047683716;
        o5 = new prim array;
        i6 = o5.length;
        i7 = 0;
          L59:
        if (i7 >= i6) goto L205;
        f8 = o5[i7];
        f9 = o3[0] + o4[0] - o3[0] * f8;
        f10 = o3[1] + o4[1] - o3[1] * f8;
        f11 = o1[0] + f9 - o1[0] * 0.8600000143051147;
        f12 = o1[1] + f10 - o1[1] * 0.8600000143051147;
        new prim array[0] = o1[0] + f9 - o1[0] * 0.11999999731779099;
        new prim array[1] = o1[1] + f10 - o1[1] * 0.11999999731779099;
        new prim array[2] = f11;
        new prim array[3] = f12;
        new prim array[4] = 0.05000000074505806;
        5.add(new prim array);
        i7 += 1;
        goto L59;
          L205:
        i2 += 1;
        goto L14;
          L211:
        new prim array[0] = 0.25;
        new prim array[1] = 0.5;
        new prim array[2] = 0.75;
        i2 = new prim array;
        o3 = i2.length;
        o4 = 0;
          L239:
        if (o4 >= o3) goto L425;
        o5 = i2[o4];
        i6 = dusk/feather/m.D_ELBOW[0] + dusk/feather/m.D_WRIST[0] - dusk/feather/m.D_ELBOW[0] * o5;
        i7 = dusk/feather/m.D_ELBOW[1] + dusk/feather/m.D_WRIST[1] - dusk/feather/m.D_ELBOW[1] * o5;
        f8 = dusk/feather/m.D_BODY[0] + dusk/feather/m.D_TIPS[3][0] - dusk/feather/m.D_BODY[0] * 0.3499999940395355 + 0.5 * o5;
        f9 = dusk/feather/m.D_BODY[1] + dusk/feather/m.D_TIPS[3][1] - dusk/feather/m.D_BODY[1] * 0.3499999940395355 + 0.5 * o5;
        new prim array[0] = i6;
        new prim array[1] = i7 + 0.6000000238418579;
        new prim array[2] = i6 + f8 - i6 * 0.8199999928474426;
        new prim array[3] = i7 + f9 - i7 * 0.8199999928474426;
        new prim array[4] = 0.05000000074505806;
        5.add(new prim array);
        o4 += 1;
        goto L239;
          L425:
        new prim array[0] = dusk/feather/m.D_SHOULDER[0] + 1.2000000476837158;
        new prim array[1] = dusk/feather/m.D_SHOULDER[1] + 1.0f;
        new prim array[2] = dusk/feather/m.D_BODY[0] + 3.0;
        new prim array[3] = dusk/feather/m.D_BODY[1] - 3.0;
        new prim array[4] = 0.05000000074505806;
        5.add(new prim array);
        /* new [F[] */
        return (([[F) 0.toArray(new array));
    }
    
    private static void butterfly(int[] intArr, int[] intArr2, boolean boolean) {
            // stack=8 locals=31 len=393
        if (boolean == 0) goto L10;
        goto L13;
          L10:
          L13:
        o3 = dusk/feather/m.HIND;
        if (boolean == 0) goto L24;
        goto L27;
          L24:
          L27:
        o4 = dusk/feather/m.HIND_SPOTS;
        if (boolean == 0) goto L39;
        goto L42;
          L39:
          L42:
        o5 = dusk/feather/m.HIND_OUTLINE;
        if (boolean == 0) goto L53;
        goto L55;
          L53:
          L55:
        f6 = -1.0;
        if (boolean == 0) goto L66;
        goto L68;
          L66:
          L68:
        f7 = -0.6000000238418579;
        if (boolean == 0) goto L79;
        goto L81;
          L79:
          L81:
        f8 = 15.399999618530273;
        f9 = 0.0f;
        o10 = o5;
        i11 = o10.length;
        i12 = 0;
          L98:
        if (i12 >= i11) goto L139;
        o13 = o10[i12];
        f9 = java/lang/Math.max(f9, (float) java/lang/Math.hypot((double) o13[0], (double) o13[1]));
        i12 += 1;
        goto L98;
          L139:
        o10 = dusk/feather/m.rays(o5, boolean);
        i11 = 0;
          L150:
        if (i11 >= 3) goto L773;
        if (i11 != 2) goto L167;
        goto L168;
          L167:
          L168:
        i12 = o3;
        if (i11 != 1) goto L185;
        goto L190;
          L185:
          L190:
        o13 = i12.w;
        if (i11 != 1) goto L207;
        goto L212;
          L207:
          L212:
        i14 = i12.h;
        if (i11 != 1) goto L229;
        goto L234;
          L229:
          L234:
        i15 = i12.x;
        if (i11 != 1) goto L251;
        goto L256;
          L251:
          L256:
        i16 = i12.y;
        f17 = f8 / (float) o13;
        i18 = 0;
          L269:
        if (i18 >= i14) goto L767;
        i19 = 0;
          L279:
        if (i19 >= o13) goto L761;
        f20 = f6 + (float) i19 + 0.5 * f17;
        f21 = f7 + (float) i18 + 0.5 * f17;
        f22 = dusk/feather/m.polygonDistance(f20, f21, o5);
        f23 = dusk/feather/m.clamp01(0.5 + f22 / f17);
        f24 = dusk/feather/m.smooth(0.41999998688697815, 0.6200000047683716, (float) java/lang/Math.hypot((double) f20, (double) f21) / f9);
        f25 = f24 * 1.0f - dusk/feather/m.smooth(1.149999976158142, 1.4500000476837158, f22);
        f26 = 99.0;
        o27 = o10;
        i28 = o27.length;
        i29 = 0;
          L400:
        if (i29 >= i28) goto L454;
        o30 = o27[i29];
        f26 = java/lang/Math.min(f26, dusk/feather/m.segment(f20, f21, o30[0], o30[1], o30[2], o30[3]) - 0.07000000029802322);
        i29 += 1;
        goto L400;
          L454:
        o27 = dusk/feather/m.spot(f20, f21, f22, f24, boolean, o5);
        if (i11 != 0) goto L645;
        i28 = 0.5 + 0.5 * (float) java/lang/Math.sin((double) f20 * 9.0) * (float) java/lang/Math.sin((double) f21 * 9.0);
        i29 = 0.949999988079071 + 0.029999999329447746 * i28 - 0.5;
        i29 = dusk/feather/m.lerp(i29, 0.30000001192092896, 1.0f - dusk/feather/m.smooth(0.0f, 0.09000000357627869, f26));
        i29 = dusk/feather/m.lerp(i29, 0.08500000089406967, f25);
        if (boolean != 0) goto L608;
        o30 = (float) java/lang/Math.hypot((double) f20 - dusk/feather/m.EYE[0], (double) f21 - dusk/feather/m.EYE[1]);
        i29 = dusk/feather/m.lerp(i29, 0.07000000029802322, 1.0f - dusk/feather/m.smooth(1.4500000476837158, 1.600000023841858, o30));
          L608:
        if (Float.compare(f23, 0.0f) <= 0) goto L634;
        goto L637;
          L634:
          L637:
        dusk/feather/m.put(2048, i15 + i19, i16 + i18, i29, 0.8999999761581421, f23);
        goto L755;
          L645:
        if (i11 != 1) goto L732;
        i28 = 1.0f - dusk/feather/m.smooth(0.05000000074505806, 0.3499999940395355, f22);
        i29 = java/lang/Math.max(o27, 0.550000011920929 * i28 * f24) + 0.11999999731779099 * 1.0f - dusk/feather/m.smooth(0.0f, 0.11999999731779099, f26) * 1.0f - f25;
        dusk/feather/m.put(intArr2, 1024, i15 + i19, i16 + i18, 1.0f, f23 * dusk/feather/m.clamp01(i29));
        goto L755;
          L732:
        dusk/feather/m.put(intArr, 2048, i15 + i19, i16 + i18, 1.0f, f23 * o27);
          L755:
        i19 += 1;
        goto L279;
          L761:
        i18 += 1;
        goto L269;
          L767:
        i11 += 1;
        goto L150;
          L773:
        return;
    }
    
    private static float spot(float float, float float2, float float3, float float4, boolean boolean, float[][] floatArrArr) {
            // stack=7 locals=13 len=154
        f6 = 0.0f;
        if (boolean == 0) goto L14;
        goto L17;
          L14:
          L17:
        o7 = dusk/feather/m.HIND_DOTS;
        o8 = o7;
        i9 = o8.length;
        i10 = 0;
          L31:
        if (i10 >= i9) goto L92;
        o11 = o8[i10];
        f12 = (float) java/lang/Math.hypot((double) float - o11[0], (double) float2 - o11[1]);
        f6 = java/lang/Math.max(f6, dusk/feather/m.clamp01(o11[2] - f12 * 9.0));
        i10 += 1;
        goto L31;
          L92:
        if (boolean == 0) goto L174;
        o8 = dusk/feather/m.APEX_SPOTS;
        i9 = o8.length;
        i10 = 0;
          L110:
        if (i10 >= i9) goto L171;
        o11 = o8[i10];
        f12 = (float) java/lang/Math.hypot((double) float - o11[0], (double) float2 - o11[1]);
        f6 = java/lang/Math.max(f6, dusk/feather/m.clamp01(o11[2] - f12 * 10.0));
        i10 += 1;
        goto L110;
          L171:
        goto L276;
          L174:
        o8 = (float) java/lang/Math.hypot((double) float - dusk/feather/m.EYE[0], (double) float2 - dusk/feather/m.EYE[1]);
        f6 = java/lang/Math.max(f6, dusk/feather/m.clamp01(o8 - 1.5 * 12.0) * dusk/feather/m.clamp01(2.049999952316284 - o8 * 12.0));
        f6 = java/lang/Math.max(f6, dusk/feather/m.clamp01(0.41999998688697815 - (float) java/lang/Math.hypot((double) float - dusk/feather/m.EYE[0] + 0.3499999940395355, (double) float2 - dusk/feather/m.EYE[1] + 0.3499999940395355) * 12.0));
          L276:
        return f6;
    }
    
    private static float[][] dots(float[][] floatArrArr, float float, float float2, int int) {
            // stack=8 locals=20 len=196
        i4 = floatArrArr.length;
        f5 = 0.0f;
        f6 = 0.0f;
        o7 = floatArrArr;
        i8 = o7.length;
        i9 = 0;
          L21:
        if (i9 >= i8) goto L67;
        o10 = o7[i9];
        f5 = f5 + o10[0] / (float) i4;
        f6 = f6 + o10[1] / (float) i4;
        i9 += 1;
        goto L21;
          L67:
        /* new [F[] */
        o7 = new array;
        i8 = 0;
          L76:
        if (i8 >= int) goto L303;
        i9 = float + float2 - float * (float) i8 + 0.5 / (float) int;
        o10 = java/lang/Math.min(i4 - 1, java/lang/Math.round(i9 * (float) i4));
        o11 = floatArrArr[o10];
        o12 = floatArrArr[o10 + 1 % i4];
        o13 = floatArrArr[o10 - 1 + i4 % i4];
        f14 = o12[0] - o13[0];
        f15 = o12[1] - o13[1];
        f16 = (float) java/lang/Math.hypot((double) f14, (double) f15);
        f17 = (-f15) / f16;
        f18 = f14 / f16;
        if (Float.compare(f5 - o11[0] * f17 + f6 - o11[1] * f18, 0.0f) >= 0) goto L234;
        f17 = (-f17);
        f18 = (-f18);
          L234:
        f19 = 0.25999999046325684 + 0.10000000149011612 * (float) java/lang/Math.sin((double) (float) i8 * 2.4000000953674316);
        new prim array[0] = o11[0] + f17 * 0.7200000286102295;
        new prim array[1] = o11[1] + f18 * 0.7200000286102295;
        new prim array[2] = f19;
        i8[3] = new prim array;
        i8 += 1;
        goto L76;
          L303:
        return o7;
    }
    
    private static float[][] rays(float[][] floatArrArr, boolean boolean) {
            // stack=7 locals=11 len=180
        if (boolean == 0) goto L9;
        goto L11;
          L9:
          L11:
        i2 = 7;
        /* new [F[] */
        o3 = new array;
        i4 = floatArrArr.length;
        if (boolean == 0) goto L38;
        goto L46;
          L38:
          L46:
        i5 = i4 * 10 / 96;
        if (boolean == 0) goto L63;
        goto L71;
          L63:
          L71:
        i6 = i4 * 82 / 96;
        i7 = 0;
          L76:
        if (i7 >= i2) goto L172;
        o8 = floatArrArr[i5 + i6 - i5 * i7 / i2 - 1];
        f9 = o8[0] * 0.18000000715255737;
        if (boolean == 0) goto L129;
        goto L132;
          L129:
          L132:
        f10 = -0.10000000149011612 + 1.399999976158142;
        new prim array[0] = f9;
        new prim array[1] = f10;
        new prim array[2] = o8[0];
        new prim array[3] = o8[1];
        i7[4] = new prim array;
        i7 += 1;
        goto L76;
          L172:
        if (boolean == 0) goto L182;
        goto L185;
          L182:
          L185:
        i7 = 5.0;
        if (boolean == 0) goto L197;
        goto L200;
          L197:
          L200:
        o8 = 5.400000095367432;
        new prim array[0] = i7 - 1.2999999523162842;
        new prim array[1] = o8 - 1.399999976158142;
        new prim array[2] = i7 + 1.399999976158142;
        new prim array[3] = o8 + 0.8999999761581421;
        i2[4] = new prim array;
        if (boolean == 0) goto L263;
        goto L266;
          L263:
          L266:
        0[0.6000000238418579] = 0.5;
        if (boolean == 0) goto L279;
        goto L282;
          L279:
          L282:
        1[-0.20000000298023224] = 1.7999999523162842;
        new prim array[2] = i7;
        new prim array[3] = o8;
        new prim array[new prim array] = new prim array;
        return o3;
    }
    
    private static float[][] spline(float[][] floatArrArr, int int) {
            // stack=8 locals=13 len=149
        i2 = floatArrArr.length;
        /* new [[F[] */
        o3 = new array;
        i4 = 0;
          L13:
        if (i4 >= int) goto L223;
        f5 = (float) i4 * i2 / (float) int;
        i6 = (int) java/lang/Math.floor((double) f5);
        f7 = f5 - (float) i6;
        o8 = floatArrArr[i6 - 1 + i2 % i2];
        o9 = floatArrArr[i6 % i2];
        o10 = floatArrArr[i6 + 1 % i2];
        o11 = floatArrArr[i6 + 2 % i2];
        i12 = 0;
          L89:
        if (i12 >= 2) goto L217;
        o3[i4][i12] = 0.5 * 2.0f * o9[i12] + (-o8[i12]) + o10[i12] * f7 + 2.0f * o8[i12] - 5.0 * o9[i12] + 4.0 * o10[i12] - o11[i12] * f7 * f7 + (-o8[i12]) + 3.0 * o9[i12] - 3.0 * o10[i12] + o11[i12] * f7 * f7 * f7;
        i12 += 1;
        goto L89;
          L217:
        i4 += 1;
        goto L13;
          L223:
        return o3;
    }
    
    static float polygonDistance(float float, float float2, float[][] floatArrArr) {
            // stack=8 locals=10 len=106
        f3 = 3.4028234663852886e+38;
        i4 = 0;
        i5 = floatArrArr.length;
        i6 = 0;
        i7 = i5 - 1;
          L20:
        if (i6 >= i5) goto L154;
        o8 = floatArrArr[i6];
        o9 = floatArrArr[i7];
        f3 = java/lang/Math.min(f3, dusk/feather/m.segment(float, float2, o8[0], o8[1], o9[0], o9[1]));
        if (Float.compare(o8[1], float2) <= 0) goto L78;
        goto L79;
          L78:
          L79:
        if (Float.compare(o9[1], float2) <= 0) goto L92;
        goto L93;
          L92:
          L93:
        if (1 == 0) goto L144;
        if (Float.compare(float, o9[0] - o8[0] * float2 - o8[1] / o9[1] - o8[1] + o8[0]) >= 0) goto L144;
        if (i4 != 0) goto L141;
        goto L142;
          L141:
          L142:
        i4 = 0;
          L144:
        i6 += 1;
        i7 = i6;
        goto L20;
          L154:
        if (i4 == 0) goto L163;
        goto L165;
          L163:
          L165:
        return (-f3);
    }
    
    static float segment(float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=5 locals=10 len=56
        f6 = float5 - float3;
        f7 = float6 - float4;
        f8 = f6 * f6 + f7 * f7;
        if (Float.compare(f8, 0.0f) != 0) goto L36;
        goto L55;
          L36:
          L55:
        f9 = dusk/feather/m.clamp01(float - float3 * f6 + float2 - float4 * f7 / f8);
        return (float) java/lang/Math.hypot((double) float - float3 - f6 * f9, (double) float2 - float4 - f7 * f9);
    }
    
    private static void put(int[] intArr, int int, int int2, int int3, float float, float float2) {
            // stack=5 locals=8 len=33
        i6 = java/lang/Math.round(dusk/feather/m.clamp01(float) * 255.0);
        i7 = java/lang/Math.round(dusk/feather/m.clamp01(float2) * 255.0);
        intArr[int3 * int + int2] = i7 << 24 | i6 << 16 | i6 << 8 | i6;
        return;
    }
    
    static int[] halve(int[] intArr, int int, int int2) {
            // stack=5 locals=21 len=203
        i3 = java/lang/Math.max(1, int / 2);
        i4 = java/lang/Math.max(1, int2 / 2);
        o5 = new prim array;
        i6 = 0;
          L28:
        if (i6 >= i4) goto L342;
        i7 = 0;
          L38:
        if (i7 >= i3) goto L336;
        i8 = 0;
        i9 = 0;
        i10 = 0;
        i11 = 0;
        i12 = 0;
        i13 = 0;
        i14 = 0;
        i15 = 0;
        i16 = 0;
          L71:
        if (i16 >= 4) goto L232;
        i17 = java/lang/Math.min(int - 1, i7 * 2 + i16 & 1);
        i18 = java/lang/Math.min(int2 - 1, i6 * 2 + i16 >> 1);
        i19 = intArr[i18 * int + i17];
        i20 = i19 >>> 24;
        i8 = i8 + i20;
        i9 = i9 + i19 >> 16 & 255 * i20;
        i10 = i10 + i19 >> 8 & 255 * i20;
        i11 = i11 + i19 & 255 * i20;
        i13 = i13 + i19 >> 16 & 255;
        i14 = i14 + i19 >> 8 & 255;
        i15 = i15 + i19 & 255;
        i12 += 1;
        i16 += 1;
        goto L71;
          L232:
        i16 = i8 + 2 / 4;
        if (i8 <= 0) goto L253;
        goto L258;
          L253:
          L258:
        i17 = i13 / i12;
        if (i8 <= 0) goto L273;
        goto L278;
          L273:
          L278:
        i18 = i14 / i12;
        if (i8 <= 0) goto L293;
        goto L298;
          L293:
          L298:
        i19 = i15 / i12;
        o5[i6 * i3 + i7] = i16 << 24 | i17 << 16 | i18 << 8 | i19;
        i7 += 1;
        goto L38;
          L336:
        i6 += 1;
        goto L28;
          L342:
        return o5;
    }
    
    static float noise(float float, float float2, int int) {
            // stack=4 locals=11 len=91
        i3 = (int) java/lang/Math.floor((double) float);
        i4 = (int) java/lang/Math.floor((double) float2);
        f5 = float - (float) i3;
        f6 = float2 - (float) i4;
        f5 = f5 * f5 * 3.0 - 2.0f * f5;
        f6 = f6 * f6 * 3.0 - 2.0f * f6;
        f7 = dusk/feather/m.hash(i3 + i4 * 7919, int);
        f8 = dusk/feather/m.hash(i3 + 1 + i4 * 7919, int);
        f9 = dusk/feather/m.hash(i3 + i4 + 1 * 7919, int);
        f10 = dusk/feather/m.hash(i3 + 1 + i4 + 1 * 7919, int);
        return dusk/feather/m.lerp(dusk/feather/m.lerp(f7, f8, f5), dusk/feather/m.lerp(f9, f10, f5), f6);
    }
    
    static float hash(int int, int int2) {
            // stack=3 locals=3 len=41
        i2 = int * 668265261 ^ int2 * 374761393;
        i2 = i2 ^ i2 >>> 15;
        i2 = i2 * -2048144789;
        i2 = i2 ^ i2 >>> 13;
        i2 = i2 * -1028477387;
        i2 = i2 ^ i2 >>> 16;
        return (float) i2 & 16777215 / 16777216.0;
    }
    
    static float fract(float float) {
            // stack=3 locals=1 len=7
        return float - (float) java/lang/Math.floor((double) float);
    }
    
    static float clamp01(float float) {
            // stack=2 locals=1 len=10
        if (Float.compare(float, 0.0f) >= 0) goto L10;
        goto L15;
          L10:
          L15:
        return java/lang/Math.min(float, 1.0f);
    }
    
    static float smooth(float float, float float2, float float3) {
            // stack=4 locals=4 len=19
        f3 = dusk/feather/m.clamp01(float3 - float / float2 - float);
        return f3 * f3 * 3.0 - 2.0f * f3;
    }
    
    static float lerp(float float, float float2, float float3) {
            // stack=3 locals=3 len=8
        return float + float2 - float * float3;
    }
    
    private static /*syn*/ void lambda$paint$25(Runnable[] runnableArr, int int) {
            // stack=2 locals=2 len=5
        runnableArr[int].run();
        return;
    }
    
    private static /*syn*/ void lambda$paint$24(int[] intArr, int[] intArr2) {
            // stack=3 locals=2 len=5
        dusk/feather/m.butterfly(intArr, intArr2, 0);
        return;
    }
    
    private static /*syn*/ void lambda$paint$23(int[] intArr, int[] intArr2) {
            // stack=3 locals=2 len=5
        dusk/feather/m.butterfly(intArr, intArr2, 1);
        return;
    }
    
    private static /*syn*/ void lambda$paint$22(int[] intArr, int[] intArr2) {
            // stack=2 locals=2 len=4
        dusk/feather/m.membrane(intArr, intArr2);
        return;
    }
    
    private static /*syn*/ void lambda$paint$21(int[] intArr, int[] intArr2) {
            // stack=2 locals=2 len=4
        dusk/feather/m.bone(intArr, intArr2);
        return;
    }
    
    private static /*syn*/ void lambda$paint$20(int[] intArr, int[] intArr2) {
            // stack=6 locals=2 len=8
        dusk/feather/m.scales(intArr, intArr2, dusk/feather/m.BLANKET, 7.5, 0.8999999761581421, 1);
        return;
    }
    
    private static /*syn*/ void lambda$paint$19(int[] intArr, int[] intArr2) {
            // stack=2 locals=2 len=4
        dusk/feather/m.limb(intArr, intArr2);
        return;
    }
    
    private static /*syn*/ void lambda$paint$18(int[] intArr, int[] intArr2) {
            // stack=6 locals=2 len=8
        dusk/feather/m.scales(intArr, intArr2, dusk/feather/m.DRAGON_SCALE, 3.200000047683716, 1.0f, 0);
        return;
    }
    
    private static /*syn*/ void lambda$paint$17(int[] intArr) {
            // stack=1 locals=1 len=3
        dusk/feather/m.ember(intArr);
        return;
    }
    
    private static /*syn*/ void lambda$paint$16(int[] intArr, int[] intArr2) {
            // stack=2 locals=2 len=4
        dusk/feather/m.claw(intArr, intArr2);
        return;
    }
    
    private static /*syn*/ void lambda$paint$15(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.ALULA, dusk/feather/m.ALULA_F);
        return;
    }
    
    private static /*syn*/ void lambda$paint$14(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.PHOENIX_DOWN, dusk/feather/m.PHOENIX_D);
        return;
    }
    
    private static /*syn*/ void lambda$paint$13(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.PHOENIX_COVERT, dusk/feather/m.PHOENIX_C);
        return;
    }
    
    private static /*syn*/ void lambda$paint$12(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.PHOENIX_TERTIAL, dusk/feather/m.PHOENIX_T);
        return;
    }
    
    private static /*syn*/ void lambda$paint$11(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.PHOENIX_SECONDARY, dusk/feather/m.PHOENIX_S);
        return;
    }
    
    private static /*syn*/ void lambda$paint$10(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.PHOENIX_PRIMARY, dusk/feather/m.PHOENIX_P);
        return;
    }
    
    private static /*syn*/ void lambda$paint$9(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.RAVEN_DOWN, dusk/feather/m.RAVEN_D);
        return;
    }
    
    private static /*syn*/ void lambda$paint$8(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.RAVEN_COVERT, dusk/feather/m.RAVEN_C);
        return;
    }
    
    private static /*syn*/ void lambda$paint$7(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.RAVEN_TERTIAL, dusk/feather/m.RAVEN_T);
        return;
    }
    
    private static /*syn*/ void lambda$paint$6(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.RAVEN_SECONDARY, dusk/feather/m.RAVEN_S);
        return;
    }
    
    private static /*syn*/ void lambda$paint$5(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.RAVEN_PRIMARY, dusk/feather/m.RAVEN_P);
        return;
    }
    
    private static /*syn*/ void lambda$paint$4(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.SERAPH_DOWN, dusk/feather/m.SERAPH_D);
        return;
    }
    
    private static /*syn*/ void lambda$paint$3(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.SERAPH_COVERT, dusk/feather/m.SERAPH_C);
        return;
    }
    
    private static /*syn*/ void lambda$paint$2(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.SERAPH_TERTIAL, dusk/feather/m.SERAPH_T);
        return;
    }
    
    private static /*syn*/ void lambda$paint$1(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.SERAPH_SECONDARY, dusk/feather/m.SERAPH_S);
        return;
    }
    
    private static /*syn*/ void lambda$paint$0(int[] intArr, int[] intArr2) {
            // stack=4 locals=2 len=6
        dusk/feather/m.feather(intArr, intArr2, dusk/feather/m.SERAPH_PRIMARY, dusk/feather/m.SERAPH_P);
        return;
    }
    
    static void <clinit>() {
            // stack=20 locals=0 len=1097
        new dusk/feather/m$w(0, 0, 128, 512);
        dusk/feather/m.SERAPH_PRIMARY = new dusk/feather/m$w(0, 0, 128, 512);
        new dusk/feather/m$w(128, 0, 128, 512);
        dusk/feather/m.SERAPH_SECONDARY = new dusk/feather/m$w(128, 0, 128, 512);
        new dusk/feather/m$w(256, 0, 128, 256);
        dusk/feather/m.SERAPH_COVERT = new dusk/feather/m$w(256, 0, 128, 256);
        new dusk/feather/m$w(256, 256, 128, 256);
        dusk/feather/m.SERAPH_DOWN = new dusk/feather/m$w(256, 256, 128, 256);
        new dusk/feather/m$w(384, 0, 128, 512);
        dusk/feather/m.RAVEN_PRIMARY = new dusk/feather/m$w(384, 0, 128, 512);
        new dusk/feather/m$w(512, 0, 128, 512);
        dusk/feather/m.RAVEN_SECONDARY = new dusk/feather/m$w(512, 0, 128, 512);
        new dusk/feather/m$w(640, 0, 128, 256);
        dusk/feather/m.RAVEN_COVERT = new dusk/feather/m$w(640, 0, 128, 256);
        new dusk/feather/m$w(640, 256, 128, 256);
        dusk/feather/m.RAVEN_DOWN = new dusk/feather/m$w(640, 256, 128, 256);
        new dusk/feather/m$w(768, 0, 128, 512);
        dusk/feather/m.PHOENIX_PRIMARY = new dusk/feather/m$w(768, 0, 128, 512);
        new dusk/feather/m$w(896, 0, 128, 512);
        dusk/feather/m.PHOENIX_SECONDARY = new dusk/feather/m$w(896, 0, 128, 512);
        new dusk/feather/m$w(1024, 0, 128, 256);
        dusk/feather/m.PHOENIX_COVERT = new dusk/feather/m$w(1024, 0, 128, 256);
        new dusk/feather/m$w(1024, 256, 128, 256);
        dusk/feather/m.PHOENIX_DOWN = new dusk/feather/m$w(1024, 256, 128, 256);
        new dusk/feather/m$w(1152, 0, 128, 256);
        dusk/feather/m.CLAW = new dusk/feather/m$w(1152, 0, 128, 256);
        new dusk/feather/m$w(1152, 256, 128, 128);
        dusk/feather/m.EMBER = new dusk/feather/m$w(1152, 256, 128, 128);
        new dusk/feather/m$w(1152, 384, 128, 128);
        dusk/feather/m.DRAGON_SCALE = new dusk/feather/m$w(1152, 384, 128, 128);
        new dusk/feather/m$w(1280, 0, 128, 512);
        dusk/feather/m.SERAPH_TERTIAL = new dusk/feather/m$w(1280, 0, 128, 512);
        new dusk/feather/m$w(1408, 0, 128, 512);
        dusk/feather/m.RAVEN_TERTIAL = new dusk/feather/m$w(1408, 0, 128, 512);
        new dusk/feather/m$w(1536, 0, 128, 512);
        dusk/feather/m.PHOENIX_TERTIAL = new dusk/feather/m$w(1536, 0, 128, 512);
        new dusk/feather/m$w(1664, 0, 128, 256);
        dusk/feather/m.ALULA = new dusk/feather/m$w(1664, 0, 128, 256);
        new dusk/feather/m$w(0, 512, 512, 512);
        dusk/feather/m.MEMBRANE = new dusk/feather/m$w(0, 512, 512, 512);
        new dusk/feather/m$w(512, 512, 512, 512);
        dusk/feather/m.FORE = new dusk/feather/m$w(512, 512, 512, 512);
        new dusk/feather/m$w(1024, 512, 512, 512);
        dusk/feather/m.HIND = new dusk/feather/m$w(1024, 512, 512, 512);
        new dusk/feather/m$w(1536, 512, 256, 256);
        dusk/feather/m.FORE_SPOTS = new dusk/feather/m$w(1536, 512, 256, 256);
        new dusk/feather/m$w(1792, 512, 256, 256);
        dusk/feather/m.HIND_SPOTS = new dusk/feather/m$w(1792, 512, 256, 256);
        new dusk/feather/m$w(1536, 768, 512, 64);
        dusk/feather/m.LIMB = new dusk/feather/m$w(1536, 768, 512, 64);
        new dusk/feather/m$w(1536, 832, 512, 128);
        dusk/feather/m.BLANKET = new dusk/feather/m$w(1536, 832, 512, 128);
        new dusk/feather/m$w(1536, 960, 512, 64);
        dusk/feather/m.BONE = new dusk/feather/m$w(1536, 960, 512, 64);
        new dusk/feather/m$v(0.4000000059604645, 0.25, 0.5, 0.07000000029802322, 0.12999999523162842, 0.10000000149011612, 0.30000001192092896, 2.0999999046325684, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05000000074505806, 0.3499999940395355, 0.05000000074505806, 0, 11);
        dusk/feather/m.SERAPH_P = new dusk/feather/m$v(0.4000000059604645, 0.25, 0.5, 0.07000000029802322, 0.12999999523162842, 0.10000000149011612, 0.30000001192092896, 2.0999999046325684, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05000000074505806, 0.3499999940395355, 0.05000000074505806, 0, 11);
        new dusk/feather/m$v(0.4399999976158142, 0.36000001430511475, 0.5, 0.05999999865889549, 0.11999999731779099, 0.029999999329447746, 0.2199999988079071, 2.5999999046325684, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05000000074505806, 0.30000001192092896, 0.05000000074505806, 0, 23);
        dusk/feather/m.SERAPH_S = new dusk/feather/m$v(0.4399999976158142, 0.36000001430511475, 0.5, 0.05999999865889549, 0.11999999731779099, 0.029999999329447746, 0.2199999988079071, 2.5999999046325684, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05000000074505806, 0.30000001192092896, 0.05000000074505806, 0, 23);
        new dusk/feather/m$v(0.4699999988079071, 0.4000000059604645, 0.47999998927116394, 0.05999999865889549, 0.14000000059604645, 0.019999999552965164, 0.30000001192092896, 2.200000047683716, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.03999999910593033, 0.30000001192092896, 0.07999999821186066, 0, 37);
        dusk/feather/m.SERAPH_T = new dusk/feather/m$v(0.4699999988079071, 0.4000000059604645, 0.47999998927116394, 0.05999999865889549, 0.14000000059604645, 0.019999999552965164, 0.30000001192092896, 2.200000047683716, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.03999999910593033, 0.30000001192092896, 0.07999999821186066, 0, 37);
        new dusk/feather/m$v(0.47999998927116394, 0.4099999964237213, 0.4399999976158142, 0.05000000074505806, 0.20000000298023224, 0.03999999910593033, 0.47999998927116394, 2.299999952316284, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.019999999552965164, 0.25, 0.11999999731779099, 0, 41);
        dusk/feather/m.SERAPH_C = new dusk/feather/m$v(0.47999998927116394, 0.4099999964237213, 0.4399999976158142, 0.05000000074505806, 0.20000000298023224, 0.03999999910593033, 0.47999998927116394, 2.299999952316284, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.019999999552965164, 0.25, 0.11999999731779099, 0, 41);
        new dusk/feather/m$v(0.5, 0.41999998688697815, 0.41999998688697815, 0.03999999910593033, 0.23999999463558197, 0.0f, 0.550000011920929, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.30000001192092896, 0.44999998807907104, 0.44999998807907104, 3, 53);
        dusk/feather/m.SERAPH_D = new dusk/feather/m$v(0.5, 0.41999998688697815, 0.41999998688697815, 0.03999999910593033, 0.23999999463558197, 0.0f, 0.550000011920929, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.30000001192092896, 0.44999998807907104, 0.44999998807907104, 3, 53);
        new dusk/feather/m$v(0.4000000059604645, 0.25999999046325684, 0.5, 0.07000000029802322, 0.10999999940395355, 0.07999999821186066, 0.20000000298023224, 1.7000000476837158, 0.5600000023841858, 0.550000011920929, 0.4000000059604645, 0.0f, 0.0f, 0.07000000029802322, 0.3499999940395355, 0.03999999910593033, 2, 61);
        dusk/feather/m.RAVEN_P = new dusk/feather/m$v(0.4000000059604645, 0.25999999046325684, 0.5, 0.07000000029802322, 0.10999999940395355, 0.07999999821186066, 0.20000000298023224, 1.7000000476837158, 0.5600000023841858, 0.550000011920929, 0.4000000059604645, 0.0f, 0.0f, 0.07000000029802322, 0.3499999940395355, 0.03999999910593033, 2, 61);
        new dusk/feather/m$v(0.4399999976158142, 0.36000001430511475, 0.5, 0.05999999865889549, 0.11999999731779099, 0.03999999910593033, 0.23999999463558197, 1.7999999523162842, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.07000000029802322, 0.3499999940395355, 0.05000000074505806, 2, 67);
        dusk/feather/m.RAVEN_S = new dusk/feather/m$v(0.4399999976158142, 0.36000001430511475, 0.5, 0.05999999865889549, 0.11999999731779099, 0.03999999910593033, 0.23999999463558197, 1.7999999523162842, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.07000000029802322, 0.3499999940395355, 0.05000000074505806, 2, 67);
        new dusk/feather/m$v(0.46000000834465027, 0.4000000059604645, 0.47999998927116394, 0.05999999865889549, 0.12999999523162842, 0.03999999910593033, 0.30000001192092896, 1.7999999523162842, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05999999865889549, 0.30000001192092896, 0.07999999821186066, 2, 71);
        dusk/feather/m.RAVEN_T = new dusk/feather/m$v(0.46000000834465027, 0.4000000059604645, 0.47999998927116394, 0.05999999865889549, 0.12999999523162842, 0.03999999910593033, 0.30000001192092896, 1.7999999523162842, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05999999865889549, 0.30000001192092896, 0.07999999821186066, 2, 71);
        new dusk/feather/m$v(0.47999998927116394, 0.4099999964237213, 0.4399999976158142, 0.05000000074505806, 0.20000000298023224, 0.05999999865889549, 0.44999998807907104, 1.899999976158142, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.029999999329447746, 0.25, 0.11999999731779099, 2, 73);
        dusk/feather/m.RAVEN_C = new dusk/feather/m$v(0.47999998927116394, 0.4099999964237213, 0.4399999976158142, 0.05000000074505806, 0.20000000298023224, 0.05999999865889549, 0.44999998807907104, 1.899999976158142, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.029999999329447746, 0.25, 0.11999999731779099, 2, 73);
        new dusk/feather/m$v(0.5, 0.41999998688697815, 0.41999998688697815, 0.03999999910593033, 0.23999999463558197, 0.0f, 0.550000011920929, 1.899999976158142, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.30000001192092896, 0.44999998807907104, 0.44999998807907104, 3, 79);
        dusk/feather/m.RAVEN_D = new dusk/feather/m$v(0.5, 0.41999998688697815, 0.41999998688697815, 0.03999999910593033, 0.23999999463558197, 0.0f, 0.550000011920929, 1.899999976158142, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.30000001192092896, 0.44999998807907104, 0.44999998807907104, 3, 79);
        new dusk/feather/m$v(0.46000000834465027, 0.3400000035762787, 0.41999998688697815, 0.05000000074505806, 0.20000000298023224, 0.5, 0.5, 1.25, 0.0f, 0.0f, 0.0f, 0.11999999731779099, 0.11999999731779099, 0.30000001192092896, 0.75, 0.07999999821186066, 1, 83);
        dusk/feather/m.PHOENIX_P = new dusk/feather/m$v(0.46000000834465027, 0.3400000035762787, 0.41999998688697815, 0.05000000074505806, 0.20000000298023224, 0.5, 0.5, 1.25, 0.0f, 0.0f, 0.0f, 0.11999999731779099, 0.11999999731779099, 0.30000001192092896, 0.75, 0.07999999821186066, 1, 83);
        new dusk/feather/m$v(0.46000000834465027, 0.3799999952316284, 0.4399999976158142, 0.05000000074505806, 0.18000000715255737, 0.4000000059604645, 0.44999998807907104, 1.350000023841858, 0.0f, 0.0f, 0.0f, 0.14000000059604645, 0.10000000149011612, 0.30000001192092896, 0.699999988079071, 0.07999999821186066, 1, 89);
        dusk/feather/m.PHOENIX_S = new dusk/feather/m$v(0.46000000834465027, 0.3799999952316284, 0.4399999976158142, 0.05000000074505806, 0.18000000715255737, 0.4000000059604645, 0.44999998807907104, 1.350000023841858, 0.0f, 0.0f, 0.0f, 0.14000000059604645, 0.10000000149011612, 0.30000001192092896, 0.699999988079071, 0.07999999821186066, 1, 89);
        new dusk/feather/m$v(0.4699999988079071, 0.4000000059604645, 0.4399999976158142, 0.05000000074505806, 0.20000000298023224, 0.4000000059604645, 0.5, 1.2999999523162842, 0.0f, 0.0f, 0.0f, 0.1599999964237213, -0.07999999821186066, 0.2800000011920929, 0.699999988079071, 0.10000000149011612, 1, 97);
        dusk/feather/m.PHOENIX_T = new dusk/feather/m$v(0.4699999988079071, 0.4000000059604645, 0.4399999976158142, 0.05000000074505806, 0.20000000298023224, 0.4000000059604645, 0.5, 1.2999999523162842, 0.0f, 0.0f, 0.0f, 0.1599999964237213, -0.07999999821186066, 0.2800000011920929, 0.699999988079071, 0.10000000149011612, 1, 97);
        new dusk/feather/m$v(0.47999998927116394, 0.4000000059604645, 0.4399999976158142, 0.05000000074505806, 0.2199999988079071, 0.3499999940395355, 0.6000000238418579, 1.2999999523162842, 0.0f, 0.0f, 0.0f, 0.11999999731779099, 0.05999999865889549, 0.25, 0.6499999761581421, 0.11999999731779099, 1, 101);
        dusk/feather/m.PHOENIX_C = new dusk/feather/m$v(0.47999998927116394, 0.4000000059604645, 0.4399999976158142, 0.05000000074505806, 0.2199999988079071, 0.3499999940395355, 0.6000000238418579, 1.2999999523162842, 0.0f, 0.0f, 0.0f, 0.11999999731779099, 0.05999999865889549, 0.25, 0.6499999761581421, 0.11999999731779099, 1, 101);
        new dusk/feather/m$v(0.5, 0.4000000059604645, 0.4000000059604645, 0.03999999910593033, 0.25, 0.30000001192092896, 0.6000000238418579, 1.2999999523162842, 0.0f, 0.0f, 0.0f, 0.15000000596046448, 0.07999999821186066, 0.4000000059604645, 0.699999988079071, 0.4000000059604645, 1, 103);
        dusk/feather/m.PHOENIX_D = new dusk/feather/m$v(0.5, 0.4000000059604645, 0.4000000059604645, 0.03999999910593033, 0.25, 0.30000001192092896, 0.6000000238418579, 1.2999999523162842, 0.0f, 0.0f, 0.0f, 0.15000000596046448, 0.07999999821186066, 0.4000000059604645, 0.699999988079071, 0.4000000059604645, 1, 103);
        new dusk/feather/m$v(0.41999998688697815, 0.30000001192092896, 0.46000000834465027, 0.05999999865889549, 0.1599999964237213, 0.11999999731779099, 0.3499999940395355, 1.899999976158142, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.30000001192092896, 0.05999999865889549, 0, 107);
        dusk/feather/m.ALULA_F = new dusk/feather/m$v(0.41999998688697815, 0.30000001192092896, 0.46000000834465027, 0.05999999865889549, 0.1599999964237213, 0.11999999731779099, 0.3499999940395355, 1.899999976158142, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.30000001192092896, 0.05999999865889549, 0, 107);
        new prim array[0] = 0.0f;
        new prim array[1] = 0.0f;
        dusk/feather/m.D_SHOULDER = new prim array;
        new prim array[0] = 7.5;
        new prim array[1] = -1.2000000476837158;
        dusk/feather/m.D_ELBOW = new prim array;
        new prim array[0] = 16.5;
        new prim array[1] = -3.5999999046325684;
        dusk/feather/m.D_WRIST = new prim array;
        new prim array[0] = 1.2000000476837158;
        new prim array[1] = 15.0;
        dusk/feather/m.D_BODY = new prim array;
        /* new [F[] */
        new prim array[0] = 33.5;
        new prim array[1] = -1.2000000476837158;
        0[2] = new prim array;
        new prim array[0] = 30.799999237060547;
        new prim array[1] = 10.199999809265137;
        1[2] = new prim array;
        new prim array[0] = 23.799999237060547;
        new prim array[1] = 17.600000381469727;
        2[2] = new prim array;
        new prim array[0] = 13.800000190734863;
        new prim array[1] = 20.600000381469727;
        3[2] = new prim array;
        dusk/feather/m.D_TIPS = new array;
        /* new [F[] */
        new prim array[0] = 0.0f;
        new prim array[1] = 0.699999988079071;
        0[2] = new prim array;
        new prim array[0] = 0.20000000298023224;
        new prim array[1] = -0.8999999761581421;
        1[2] = new prim array;
        new prim array[0] = 2.5;
        new prim array[1] = -3.700000047683716;
        2[2] = new prim array;
        new prim array[0] = 6.0;
        new prim array[1] = -7.5;
        3[2] = new prim array;
        new prim array[0] = 10.0;
        new prim array[1] = -10.699999809265137;
        4[2] = new prim array;
        new prim array[0] = 12.899999618530273;
        new prim array[1] = -12.100000381469727;
        5[2] = new prim array;
        new prim array[0] = 14.699999809265137;
        new prim array[1] = -11.300000190734863;
        6[2] = new prim array;
        new prim array[0] = 15.100000381469727;
        new prim array[1] = -8.699999809265137;
        7[2] = new prim array;
        new prim array[0] = 14.100000381469727;
        new prim array[1] = -4.900000095367432;
        8[2] = new prim array;
        new prim array[0] = 12.699999809265137;
        new prim array[1] = -1.5;
        9[2] = new prim array;
        new prim array[0] = 10.899999618530273;
        new prim array[1] = 1.2000000476837158;
        10[2] = new prim array;
        new prim array[0] = 7.0;
        new prim array[1] = 2.299999952316284;
        11[2] = new prim array;
        new prim array[0] = 3.200000047683716;
        new prim array[1] = 2.0999999046325684;
        12[2] = new prim array;
        new prim array[0] = 1.0f;
        new prim array[1] = 1.5;
        13[2] = new prim array;
        dusk/feather/m.FORE_POINTS = new array;
        /* new [F[] */
        new prim array[0] = 0.20000000298023224;
        new prim array[1] = 0.8999999761581421;
        0[2] = new prim array;
        new prim array[0] = 3.799999952316284;
        new prim array[1] = 1.600000023841858;
        1[2] = new prim array;
        new prim array[0] = 8.199999809265137;
        new prim array[1] = 2.799999952316284;
        2[2] = new prim array;
        new prim array[0] = 11.199999809265137;
        new prim array[1] = 5.0;
        3[2] = new prim array;
        new prim array[0] = 11.899999618530273;
        new prim array[1] = 8.199999809265137;
        4[2] = new prim array;
        new prim array[0] = 10.699999809265137;
        new prim array[1] = 11.100000381469727;
        5[2] = new prim array;
        new prim array[0] = 8.300000190734863;
        new prim array[1] = 13.300000190734863;
        6[2] = new prim array;
        new prim array[0] = 5.199999809265137;
        new prim array[1] = 13.699999809265137;
        7[2] = new prim array;
        new prim array[0] = 3.0;
        new prim array[1] = 11.699999809265137;
        8[2] = new prim array;
        new prim array[0] = 1.600000023841858;
        new prim array[1] = 8.399999618530273;
        9[2] = new prim array;
        new prim array[0] = 0.6000000238418579;
        new prim array[1] = 4.599999904632568;
        10[2] = new prim array;
        new prim array[0] = 0.0f;
        new prim array[1] = 2.299999952316284;
        11[2] = new prim array;
        dusk/feather/m.HIND_POINTS = new array;
        new prim array[0] = 7.400000095367432;
        new prim array[1] = 8.399999618530273;
        dusk/feather/m.EYE = new prim array;
        /* new [F[] */
        new prim array[0] = 11.300000190734863;
        new prim array[1] = -9.399999618530273;
        new prim array[2] = 0.6200000047683716;
        0[3] = new prim array;
        new prim array[0] = 12.5;
        new prim array[1] = -7.699999809265137;
        new prim array[2] = 0.7200000286102295;
        1[3] = new prim array;
        new prim array[0] = 12.899999618530273;
        new prim array[1] = -5.699999809265137;
        new prim array[2] = 0.6000000238418579;
        2[3] = new prim array;
        dusk/feather/m.APEX_SPOTS = new array;
        dusk/feather/m.FORE_OUTLINE = dusk/feather/m.spline(dusk/feather/m.FORE_POINTS, 96);
        dusk/feather/m.HIND_OUTLINE = dusk/feather/m.spline(dusk/feather/m.HIND_POINTS, 96);
        dusk/feather/m.FORE_DOTS = dusk/feather/m.dots(dusk/feather/m.FORE_OUTLINE, 0.30000001192092896, 0.800000011920929, 13);
        dusk/feather/m.HIND_DOTS = dusk/feather/m.dots(dusk/feather/m.HIND_OUTLINE, 0.07999999821186066, 0.8600000143051147, 11);
        return;
    }
}
