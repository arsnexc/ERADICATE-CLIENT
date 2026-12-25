// === dev/sober/gui/Icons   (dev/sober/gui/Icons.class)
final class Icons extends java/lang/Object {
    private static final int SAMPLES;
    private static final float UNITS;
    private static final Map CACHE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void draw(class_332 class_332, Icons$Icon iconsIcon, int int, int int2, int int3, int int4) {
            // stack=14 locals=8 len=48
        if (int4 >>> 24 == 0) goto L100;
        if (int3 <= 0) goto L100;
        i6 = java/lang/Math.max(8, java/lang/Math.min(256, (int) java/lang/Math.ceil((double) (float) int3 * dev/sober/gui/Smooth.pixelScale())));
        o7 = ((net/minecraft/class_2960) dev/sober/gui/Icons.CACHE.computeIfAbsent(java/lang/Integer.valueOf(iconsIcon.ordinal() * 1000 + i6), [lambda: apply(iconsIcon, i6)]));
        class_332.method_25293(net/minecraft/class_10799.field_56883, o7, int, int2, 0.0f, 0.0f, int3, int3, i6, i6, i6, i6, int4);
          L100:
        return;
    }
    
    private static class_2960 build(Icons$Icon iconsIcon, int int) {
            // stack=5 locals=11 len=102
        new net/minecraft/class_1011(int, int, 0);
        o2 = new net/minecraft/class_1011(int, int, 0);
        f3 = 12.0 / (float) int;
        i4 = 0;
          L20:
        if (i4 >= int) goto L156;
        i5 = 0;
          L29:
        if (i5 >= int) goto L150;
        i6 = 0;
        i7 = 0;
          L41:
        if (i7 >= 5) goto L118;
        i8 = 0;
          L50:
        if (i8 >= 5) goto L112;
        f9 = (float) i4 + (float) i7 + 0.5 / 5.0 * f3;
        f10 = (float) i5 + (float) i8 + 0.5 / 5.0 * f3;
        if (Float.compare(dev/sober/gui/Icons.distance(iconsIcon, f9, f10), 0.0f) > 0) goto L106;
        i6 += 1;
          L106:
        i8 += 1;
        goto L50;
          L112:
        i7 += 1;
        goto L41;
          L118:
        o2.method_61941(i4, i5, java/lang/Math.round((float) i6 * 255.0 / 25.0) << 24 | 16777215);
        i5 += 1;
        goto L29;
          L150:
        i4 += 1;
        goto L20;
          L156:
        i4 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(iconsIcon.name().toLowerCase(), int)]);
        dev/sober/gui/Smooth.register(i4, o2);
        return i4;
    }
    
    private static float length(float float, float float2) {
            // stack=3 locals=2 len=11
        return (float) java/lang/Math.sqrt((double) float * float + float2 * float2);
    }
    
    private static float circle(float float, float float2, float float3, float float4, float float5) {
            // stack=3 locals=5 len=10
        return dev/sober/gui/Icons.length(float - float3, float2 - float4) - float5;
    }
    
    private static float ring(float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=3 locals=6 len=15
        return java/lang/Math.abs(dev/sober/gui/Icons.length(float - float3, float2 - float4) - float5) - float6 / 2.0f;
    }
    
    private static float segment(float float, float float2, float float3, float float4, float float5, float float6, float float7) {
            // stack=6 locals=12 len=52
        f7 = float5 - float3;
        f8 = float6 - float4;
        f9 = float - float3;
        f10 = float2 - float4;
        f11 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f9 * f7 + f10 * f8 / f7 * f7 + f8 * f8));
        return dev/sober/gui/Icons.length(f9 - f7 * f11, f10 - f8 * f11) - float7 / 2.0f;
    }
    
    private static float box(float float, float float2, float float3, float float4, float float5, float float6, float float7) {
            // stack=3 locals=13 len=58
        f7 = float3 + float5 / 2.0f;
        f8 = float4 + float6 / 2.0f;
        f9 = float5 - float3 / 2.0f;
        f10 = float6 - float4 / 2.0f;
        f11 = java/lang/Math.abs(float - f7) - f9 + float7;
        f12 = java/lang/Math.abs(float2 - f8) - f10 + float7;
        return dev/sober/gui/Icons.length(java/lang/Math.max(f11, 0.0f), java/lang/Math.max(f12, 0.0f)) + java/lang/Math.min(java/lang/Math.max(f11, f12), 0.0f) - float7;
    }
    
    private static /*vararg*/ float polyline(float float, float float2, float float3, float[] floatArr) {
            // stack=9 locals=6 len=39
        f4 = 3.4028234663852886e+38;
        i5 = 0;
          L7:
        if (i5 + 3 >= floatArr.length) goto L57;
        f4 = java/lang/Math.min(f4, dev/sober/gui/Icons.segment(float, float2, floatArr[i5], floatArr[i5 + 1], floatArr[i5 + 2], floatArr[i5 + 3], float3));
        i5 += 2;
        goto L7;
          L57:
        return f4;
    }
    
    private static /*vararg*/ float shape(float float, float float2, float[] floatArr) {
            // stack=8 locals=12 len=105
        i3 = floatArr.length / 2;
        i4 = 0;
        f5 = 3.4028234663852886e+38;
        i6 = 0;
        i7 = i3 - 1;
          L20:
        if (i6 >= i3) goto L156;
        f8 = floatArr[i6 * 2];
        f9 = floatArr[i6 * 2 + 1];
        f10 = floatArr[i7 * 2];
        f11 = floatArr[i7 * 2 + 1];
        if (Float.compare(f9, float2) <= 0) goto L73;
        goto L74;
          L73:
          L74:
        if (Float.compare(f11, float2) <= 0) goto L85;
        goto L86;
          L85:
          L86:
        if (1 == 0) goto L125;
        if (Float.compare(float, f10 - f8 * float2 - f9 / f11 - f9 + f8) >= 0) goto L125;
        if (i4 != 0) goto L122;
        goto L123;
          L122:
          L123:
        i4 = 0;
          L125:
        f5 = java/lang/Math.min(f5, dev/sober/gui/Icons.segment(float, float2, f10, f11, f8, f9, 0.0f));
        i6 += 1;
        i7 = i6;
        goto L20;
          L156:
        if (i4 == 0) goto L167;
        goto L169;
          L167:
          L169:
        return f5;
    }
    
    private static float heart(float float, float float2) {
            // stack=7 locals=2 len=44
        new prim array[0] = 1.5499999523162842;
        new prim array[1] = 5.599999904632568;
        new prim array[2] = 10.449999809265137;
        new prim array[3] = 5.599999904632568;
        new prim array[4] = 6.0;
        new prim array[5] = 10.600000381469727;
        return java/lang/Math.min(float, dev/sober/gui/Icons.shape(float2, 6, new prim array));
    }
    
    private static float distance(Icons$Icon iconsIcon, float float, float float2) {
            // stack=10 locals=16 len=1737
        switch (iconsIcon.ordinal()) {
          // (switch bodies unparsed)
        }
          L168:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L178:
        goto L3314;
          L212:
        goto L3314;
          L228:
        f3 = java/lang/Math.max(dev/sober/gui/Icons.circle(float, float2, 6.0, 10.600000381469727, 7.400000095367432), dev/sober/gui/Icons.circle(float, float2, 6.0, 1.399999976158142, 7.400000095367432));
        goto L3314;
          L278:
        f3 = java/lang/Math.abs(float - 5.400000095367432);
        f4 = java/lang/Math.abs(float2 - 6.400000095367432);
        f5 = (float) java/lang/Math.sqrt((double) f3) + java/lang/Math.sqrt((double) f4) - java/lang/Math.sqrt(5.2);
        f6 = java/lang/Math.abs(float - 10.0);
        f7 = java/lang/Math.abs(float2 - 2.200000047683716);
        f8 = (float) java/lang/Math.sqrt((double) f6) + java/lang/Math.sqrt((double) f7) - java/lang/Math.sqrt(1.9);
        goto L3314;
          L368:
        new prim array[0] = 6.0;
        new prim array[1] = 1.0f;
        new prim array[2] = 10.600000381469727;
        new prim array[3] = 3.5999999046325684;
        new prim array[4] = 10.600000381469727;
        new prim array[5] = 8.399999618530273;
        new prim array[6] = 6.0;
        new prim array[7] = 11.0;
        new prim array[8] = 1.399999976158142;
        new prim array[9] = 8.399999618530273;
        new prim array[10] = 1.399999976158142;
        new prim array[11] = 3.5999999046325684;
        new prim array[12] = 6.0;
        new prim array[13] = 1.0f;
        goto L3314;
          L512:
        goto L3314;
          L572:
        f3 = dev/sober/gui/Icons.segment(float, float2, 1.600000023841858, 10.600000381469727, 8.199999809265137, 4.0, 1.600000023841858);
        f4 = 2.5;
        f5 = 9.5;
        f6 = 8.25;
        f7 = java/lang/Math.atan2((double) float2 - f5, (double) float - f4);
        d9 = java/lang/Math.atan2(-8.0, 2.0);
        d11 = java/lang/Math.atan2(-2.0, 8.0);
        if (Double.compare(f7, d9) < 0) goto L722;
        if (Double.compare(f7, d11) > 0) goto L722;
        f14 = (float) f7 - d9 / d11 - d9;
        f15 = 1.0f - java/lang/Math.abs(f14 - 0.5) * 2.0f;
        f13 = java/lang/Math.abs(dev/sober/gui/Icons.length(float - f4, float2 - f5) - f6) - 0.3499999940395355 + 1.0499999523162842 * (float) java/lang/Math.pow((double) f15, 0.6);
        goto L791;
          L722:
        f13 = java/lang/Math.min(dev/sober/gui/Icons.circle(float, float2, f4 + f6 * (float) java/lang/Math.cos(d9), f5 + f6 * (float) java/lang/Math.sin(d9), 0.3499999940395355), dev/sober/gui/Icons.circle(float, float2, f4 + f6 * (float) java/lang/Math.cos(d11), f5 + f6 * (float) java/lang/Math.sin(d11), 0.3499999940395355));
          L791:
        goto L3314;
          L800:
        new prim array[0] = 0.8999999761581421;
        new prim array[1] = 6.599999904632568;
        new prim array[2] = 3.200000047683716;
        new prim array[3] = 6.599999904632568;
        new prim array[4] = 4.599999904632568;
        new prim array[5] = 2.5999999046325684;
        new prim array[6] = 6.800000190734863;
        new prim array[7] = 10.199999809265137;
        new prim array[8] = 8.399999618530273;
        new prim array[9] = 4.800000190734863;
        new prim array[10] = 9.300000190734863;
        new prim array[11] = 6.599999904632568;
        new prim array[12] = 11.100000381469727;
        new prim array[13] = 6.599999904632568;
        goto L3314;
          L905:
        goto L3314;
          L962:
        goto L3314;
          L1007:
        goto L3314;
          L1083:
        new prim array[0] = 2.0f;
        new prim array[1] = 6.400000095367432;
        new prim array[2] = 6.0;
        new prim array[3] = 2.4000000953674316;
        new prim array[4] = 10.0;
        new prim array[5] = 6.400000095367432;
        new prim array[0] = 2.0f;
        new prim array[1] = 10.399999618530273;
        new prim array[2] = 6.0;
        new prim array[3] = 6.400000095367432;
        new prim array[4] = 10.0;
        new prim array[5] = 10.399999618530273;
        goto L3314;
          L1169:
        goto L3314;
          L1209:
        goto L3314;
          L1241:
        new prim array[0] = 1.399999976158142;
        new prim array[1] = 9.600000381469727;
        new prim array[2] = 1.399999976158142;
        new prim array[3] = 3.5999999046325684;
        new prim array[4] = 4.0;
        new prim array[5] = 6.400000095367432;
        new prim array[6] = 6.0;
        new prim array[7] = 2.4000000953674316;
        new prim array[8] = 8.0;
        new prim array[9] = 6.400000095367432;
        new prim array[10] = 10.600000381469727;
        new prim array[11] = 3.5999999046325684;
        new prim array[12] = 10.600000381469727;
        new prim array[13] = 9.600000381469727;
        new prim array[14] = 1.399999976158142;
        new prim array[15] = 9.600000381469727;
        goto L3314;
          L1350:
        goto L3314;
          L1411:
        goto L3314;
          L1475:
        f3 = dev/sober/gui/Icons.length(float - 6.0 / 5.0, float2 - 6.599999904632568 / 2.4000000953674316) - 1.0f * 2.4000000953674316;
        f4 = dev/sober/gui/Icons.length(float - 6.0 / 2.5, float2 - 6.599999904632568 / 1.100000023841858) - 1.0f * 1.100000023841858;
        goto L3314;
          L1549:
        new prim array[0] = 1.399999976158142;
        new prim array[1] = 3.4000000953674316;
        new prim array[2] = 7.400000095367432;
        new prim array[3] = 3.4000000953674316;
        new prim array[4] = 10.600000381469727;
        new prim array[5] = 6.0;
        new prim array[6] = 7.400000095367432;
        new prim array[7] = 8.600000381469727;
        new prim array[8] = 1.399999976158142;
        new prim array[9] = 8.600000381469727;
        new prim array[10] = 1.399999976158142;
        new prim array[11] = 3.4000000953674316;
        goto L3314;
          L1650:
        goto L3314;
          L1751:
        goto L3314;
          L1789:
        new prim array[0] = 1.7999999523162842;
        new prim array[1] = 7.0;
        new prim array[2] = 2.359999895095825;
        new prim array[3] = 4.900000095367432;
        new prim array[4] = 3.9000000953674316;
        new prim array[5] = 3.359999895095825;
        new prim array[6] = 6.0;
        new prim array[7] = 2.799999952316284;
        new prim array[8] = 8.100000381469727;
        new prim array[9] = 3.359999895095825;
        new prim array[10] = 9.640000343322754;
        new prim array[11] = 4.900000095367432;
        new prim array[12] = 10.199999809265137;
        new prim array[13] = 7.199999809265137;
        goto L3314;
          L1935:
        f3 = java/lang/Math.min(java/lang/Math.min(dev/sober/gui/Icons.circle(float, float2, 4.199999809265137, 7.0, 2.5999999046325684), dev/sober/gui/Icons.circle(float, float2, 6.599999904632568, 5.199999809265137, 3.0999999046325684)), java/lang/Math.min(dev/sober/gui/Icons.circle(float, float2, 8.800000190734863, 7.300000190734863, 2.299999952316284), dev/sober/gui/Icons.box(float, float2, 2.200000047683716, 7.199999809265137, 10.199999809265137, 9.600000381469727, 1.2000000476837158)));
        goto L3314;
          L2015:
        goto L3314;
          L2094:
        goto L3314;
          L2150:
        f3 = 3.4028234663852886e+38;
        f4 = 0;
          L2156:
        if (f4 >= 6) goto L2245;
        f5 = (double) f4 * 3.141592653589793 / 3.0;
        f7 = (float) java/lang/Math.cos(f5);
        f8 = (float) java/lang/Math.sin(f5);
        f3 = java/lang/Math.min(f3, dev/sober/gui/Icons.segment(float, float2, 6.0 + f7 * 3.4000000953674316, 6.0 + f8 * 3.4000000953674316, 6.0 + f7 * 5.0, 6.0 + f8 * 5.0, 1.7000000476837158));
        f4 += 1;
        goto L2156;
          L2245:
        goto L3314;
          L2266:
        new prim array[0] = 4.400000095367432;
        new prim array[1] = 2.0f;
        new prim array[2] = 8.399999618530273;
        new prim array[3] = 6.0;
        new prim array[4] = 4.400000095367432;
        new prim array[5] = 10.0;
        goto L3314;
          L2310:
        goto L3314;
          L2348:
        goto L3314;
          L2367:
        f3 = new prim array;
        f4 = 0;
          L2375:
        if (f4 >= 10) goto L2460;
        f5 = -1.5707963267948966 + (double) f4 * 3.141592653589793 / 5.0;
        if (f4 % 2 != 0) goto L2411;
        goto L2414;
          L2411:
          L2414:
        f7 = 2.299999952316284;
        f3[f4 * 2] = 6.0 + (float) java/lang/Math.cos(f5) * f7;
        f3[f4 * 2 + 1] = 6.400000095367432 + (float) java/lang/Math.sin(f5) * f7;
        f4 += 1;
        goto L2375;
          L2460:
        f4 = 0;
        f5 = 0;
        f6 = 9;
          L2470:
        if (f5 >= 10) goto L2586;
        f7 = f3[f5 * 2];
        f8 = f3[f5 * 2 + 1];
        d9 = f3[f6 * 2];
        f10 = f3[f6 * 2 + 1];
        if (Float.compare(f8, float2) <= 0) goto L2524;
        goto L2525;
          L2524:
          L2525:
        if (Float.compare(f10, float2) <= 0) goto L2536;
        goto L2537;
          L2536:
          L2537:
        if (1 == 0) goto L2576;
        if (Float.compare(float, d9 - f7 * float2 - f8 / f10 - f8 + f7) >= 0) goto L2576;
        if (f4 != 0) goto L2573;
        goto L2574;
          L2573:
          L2574:
        f4 = 0;
          L2576:
        f5 += 1;
        f6 = f5;
        goto L2470;
          L2586:
        f6 = 3.4028234663852886e+38;
        f5 = 0;
        f7 = 9;
          L2597:
        if (f5 >= 10) goto L2655;
        f6 = java/lang/Math.min(f6, dev/sober/gui/Icons.segment(float, float2, f3[f7 * 2], f3[f7 * 2 + 1], f3[f5 * 2], f3[f5 * 2 + 1], 0.0f));
        f5 += 1;
        f7 = f5;
        goto L2597;
          L2655:
        if (f4 == 0) goto L2666;
        goto L2668;
          L2666:
          L2668:
        goto L3314;
          L2675:
        goto L3314;
          L2690:
        new prim array[0] = 2.75;
        new prim array[1] = 7.400000095367432;
        new prim array[2] = 9.25;
        new prim array[3] = 7.400000095367432;
        new prim array[4] = 7.099999904632568;
        new prim array[5] = 3.5999999046325684;
        new prim array[6] = 6.400000095367432;
        new prim array[7] = 0.8999999761581421;
        new prim array[8] = 4.599999904632568;
        new prim array[9] = 3.4000000953674316;
        f3 = java/lang/Math.min(float, dev/sober/gui/Icons.shape(float2, 10, new prim array));
        goto L3314;
          L2795:
        goto L3314;
          L2872:
        new prim array[0] = 1.2999999523162842;
        new prim array[1] = 9.399999618530273;
        new prim array[2] = 4.599999904632568;
        new prim array[3] = 6.099999904632568;
        new prim array[4] = 6.900000095367432;
        new prim array[5] = 8.199999809265137;
        new prim array[6] = 10.5;
        new prim array[7] = 3.5999999046325684;
        new prim array[0] = 7.300000190734863;
        new prim array[1] = 3.299999952316284;
        new prim array[2] = 10.699999809265137;
        new prim array[3] = 3.299999952316284;
        new prim array[4] = 10.699999809265137;
        new prim array[5] = 6.699999809265137;
        goto L3314;
          L2984:
        new prim array[0] = 1.2999999523162842;
        new prim array[1] = 2.5999999046325684;
        new prim array[2] = 4.599999904632568;
        new prim array[3] = 5.900000095367432;
        new prim array[4] = 6.900000095367432;
        new prim array[5] = 3.799999952316284;
        new prim array[6] = 10.5;
        new prim array[7] = 8.399999618530273;
        new prim array[0] = 7.300000190734863;
        new prim array[1] = 8.699999809265137;
        new prim array[2] = 10.699999809265137;
        new prim array[3] = 8.699999809265137;
        new prim array[4] = 10.699999809265137;
        new prim array[5] = 5.300000190734863;
        goto L3314;
          L3096:
        f3 = java/lang/Math.min(dev/sober/gui/Icons.circle(float, float2, 6.0, 5.300000190734863, 4.300000190734863), dev/sober/gui/Icons.box(float, float2, 3.5, 7.199999809265137, 8.5, 10.800000190734863, 1.100000023841858));
        f4 = java/lang/Math.min(dev/sober/gui/Icons.circle(float, float2, 4.400000095367432, 5.699999809265137, 1.2000000476837158), dev/sober/gui/Icons.circle(float, float2, 7.599999904632568, 5.699999809265137, 1.2000000476837158));
        new prim array[0] = 5.300000190734863;
        new prim array[1] = 8.600000381469727;
        new prim array[2] = 6.699999809265137;
        new prim array[3] = 8.600000381469727;
        new prim array[4] = 6.0;
        new prim array[5] = 7.300000190734863;
        goto L3314;
          L3218:
        new prim array[0] = 2.299999952316284;
        new prim array[1] = 2.4000000953674316;
        new prim array[2] = 9.699999809265137;
        new prim array[3] = 2.4000000953674316;
        new prim array[4] = 9.699999809265137;
        new prim array[5] = 6.099999904632568;
        new prim array[6] = 6.0;
        new prim array[7] = 10.5;
        new prim array[8] = 2.299999952316284;
        new prim array[9] = 6.099999904632568;
          L3314:
        return java/lang/Math.min(java/lang/Math.abs(dev/sober/gui/Icons.shape(float2, 10, new prim array)) - 0.6000000238418579, dev/sober/gui/Icons.segment(float, float2, 1.600000023841858, 1.600000023841858, 10.399999618530273, 10.399999618530273, 1.2999999523162842));
    }
    
    private static /*syn*/ class_2960 lambda$draw$0(Icons$Icon iconsIcon, int int, Integer integer) {
            // stack=2 locals=3 len=4
        return dev/sober/gui/Icons.build(iconsIcon, int);
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/HashMap();
        dev/sober/gui/Icons.CACHE = new java/util/HashMap();
        return;
    }
}
