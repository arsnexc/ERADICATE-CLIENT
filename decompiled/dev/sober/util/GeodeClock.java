// === dev/sober/util/GeodeClock   (dev/sober/util/GeodeClock.class)
final class GeodeClock extends java/lang/Object {
    static final double STEPS_PER_HOUR;
    private static final double[] HOURS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static GeodeClock$Measure measure(SeedGeodes$Geode seedGeodesGeode, class_638 class_638) {
            // stack=4 locals=2 len=5
        return dev/sober/util/GeodeClock.measure(seedGeodesGeode, class_638, -9223372036854775808);
    }
    
    static Long2ObjectOpenHashMap byChunk(SeedGeodes$Geode seedGeodesGeode, class_638 class_638) {
            // stack=7 locals=8 len=65
        new it/unimi/dsi/fastutil/longs/LongOpenHashSet();
        o2 = new it/unimi/dsi/fastutil/longs/LongOpenHashSet();
        o3 = seedGeodesGeode.buddingBlocks();
        i4 = o3.length;
        i5 = 0;
          L20:
        if (i5 >= i4) goto L61;
        l6 = o3[i5];
        o2.add(net/minecraft/class_1923.method_8331(net/minecraft/class_2338.method_10061(l6) >> 4, net/minecraft/class_2338.method_10083(l6) >> 4));
        i5 += 1;
        goto L20;
          L61:
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        o3 = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        if (o2.size() >= 2) goto L79;
        return o3;
          L79:
        i4 = o2.iterator();
          L85:
        if (i4.hasNext() == 0) goto L127;
        i5 = ((java/lang/Long) i4.next()).longValue();
        o3.put(i5, dev/sober/util/GeodeClock.measure(seedGeodesGeode, class_638, i5));
        goto L85;
          L127:
        return o3;
    }
    
    private static long parentChunk(SeedGeodes$Geode seedGeodesGeode, LongOpenHashSet longOpenHashSet, class_2680 class_2680, int int, int int2, int int3) {
            // stack=4 locals=12 len=83
        if (class_2680.method_28498(net/minecraft/class_2741.field_12525) == 0) goto L77;
        o6 = ((net/minecraft/class_2350) class_2680.method_11654(net/minecraft/class_2741.field_12525));
        l7 = net/minecraft/class_2338.method_10064(int - o6.method_10148(), int2 - o6.method_10164(), int3 - o6.method_10165());
        if (longOpenHashSet.contains(l7) == 0) goto L77;
        return net/minecraft/class_1923.method_8331(net/minecraft/class_2338.method_10061(l7) >> 4, net/minecraft/class_2338.method_10083(l7) >> 4);
          L77:
        o6 = net/minecraft/class_2350.values();
        l7 = o6.length;
        i8 = 0;
          L90:
        if (i8 >= l7) goto L165;
        o9 = o6[i8];
        l10 = net/minecraft/class_2338.method_10064(int + o9.method_10148(), int2 + o9.method_10164(), int3 + o9.method_10165());
        if (longOpenHashSet.contains(l10) == 0) goto L159;
        return net/minecraft/class_1923.method_8331(net/minecraft/class_2338.method_10061(l10) >> 4, net/minecraft/class_2338.method_10083(l10) >> 4);
          L159:
        i8 += 1;
        goto L90;
          L165:
        return -9223372036854775807;
    }
    
    static GeodeClock$Measure measure(SeedGeodes$Geode seedGeodesGeode, class_638 class_638, long long) {
            // stack=16 locals=32 len=451
        new net/minecraft/class_2338$class_2339();
        o4 = new net/minecraft/class_2338$class_2339();
        i5 = 0;
        i6 = 0;
        // lcmp long <=> -9223372036854775808
        if (cmp != 0) goto L27;
        goto L38;
          L27:
        new it/unimi/dsi/fastutil/longs/LongOpenHashSet(seedGeodesGeode.buddingBlocks());
          L38:
        o7 = new it/unimi/dsi/fastutil/longs/LongOpenHashSet(seedGeodesGeode.buddingBlocks());
        o8 = seedGeodesGeode.buddingBlocks();
        i9 = o8.length;
        i10 = 0;
          L54:
        if (i10 >= i9) goto L204;
        l11 = o8[i10];
        i13 = net/minecraft/class_2338.method_10061(l11);
        i14 = net/minecraft/class_2338.method_10071(l11);
        i15 = net/minecraft/class_2338.method_10083(l11);
        if (class_638.method_2935().method_12123(i13 >> 4, i15 >> 4) != 0) goto L110;
        goto L198;
          L110:
        // lcmp long <=> -9223372036854775808
        if (cmp == 0) goto L137;
        // lcmp net/minecraft/class_1923.method_8331(i13 >> 4, i15 >> 4) <=> long
        if (cmp == 0) goto L137;
        goto L198;
          L137:
        o16 = class_638.method_8320(o4.method_10103(i13, i14, i15));
        if (o16.method_27852(net/minecraft/class_2246.field_27160) == 0) goto L171;
        i5 += 1;
        goto L198;
          L171:
        if (o16.method_26215() == 0) goto L198;
        if (i14 >= 16) goto L195;
        if (dev/sober/util/GeodeClock.neighbourShown(class_638, o4) == 0) goto L198;
          L195:
        i6 += 1;
          L198:
        i10 += 1;
        goto L54;
          L204:
        o8 = seedGeodesGeode.faceBlocks().length;
        i9 = 0;
        i10 = 0;
        l11 = 0;
        o12 = new prim array;
        i13 = new prim array;
        i14 = new prim array;
        i15 = 0;
        o16 = 0;
        i17 = 0;
        i18 = 0;
        i19 = 0;
          L253:
        if (i19 >= o8) goto L545;
        l20 = seedGeodesGeode.faceBlocks()[i19];
        i22 = net/minecraft/class_2338.method_10061(l20);
        i23 = net/minecraft/class_2338.method_10071(l20);
        i24 = net/minecraft/class_2338.method_10083(l20);
        if (class_638.method_2935().method_12123(i22 >> 4, i24 >> 4) != 0) goto L311;
        goto L539;
          L311:
        o25 = class_638.method_8320(o4.method_10103(i22, i23, i24));
        if (o7 == null) goto L355;
        // lcmp dev/sober/util/GeodeClock.parentChunk(seedGeodesGeode, o7, o25, i22, i23, i24) <=> long
        if (cmp == 0) goto L355;
        goto L539;
          L355:
        i26 = dev/sober/util/SeedGeodes.stage(o25);
        if (i23 >= 16) goto L411;
        if (i26 > 0) goto L411;
        if (dev/sober/util/GeodeClock.buddingNext(class_638, o4) != 0) goto L411;
        i27 = dev/sober/util/GeodeClock.lightStage(i22, i23, i24);
        if (i27 != -2) goto L404;
        goto L539;
          L404:
        i26 = i27;
        l11 += 1;
          L411:
        if (i26 >= 0) goto L432;
        if (i23 < 16) goto L539;
        i18 += 1;
        o16 += 1;
        goto L539;
          L432:
        o16 += 1;
        i27 = seedGeodesGeode.faceStart()[i19];
        if (i26 != 4) goto L453;
        i17 += 1;
          L453:
        if (i26 >= i27) goto L471;
        if (i26 != 0) goto L539;
        i6 += 1;
        goto L539;
          L471:
        if (i27 < 4) goto L480;
        goto L539;
          L480:
        if (i27 != 0) goto L496;
        if (i26 != 0) goto L496;
        i10 += 1;
        goto L539;
          L496:
        if (i26 <= i27) goto L506;
        i9 += 1;
          L506:
        o12[i15] = i27;
        i13[i15] = i26;
        i14[i15] = java/lang/Math.max(1, seedGeodesGeode.faceSides()[i19]);
        i15 += 1;
          L539:
        i19 += 1;
        goto L253;
          L545:
        if (l11 < 3) goto L559;
        i5 = java/lang/Math.max(i5, 2);
          L559:
        if (i15 != 0) goto L592;
        new dev/sober/util/GeodeClock$Measure(o16, 0, i17, i6, i5, i18, 0.0, 0.0, inf, i9, i10);
        return new dev/sober/util/GeodeClock$Measure(o16, 0, i17, i6, i5, i18, 0.0, 0.0, inf, i9, i10);
          L592:
        i19 = new prim array;
        l20 = -inf;
        i22 = 0;
        i23 = 0;
          L611:
        if (i23 >= dev/sober/util/GeodeClock.HOURS.length) goto L791;
        i24 = 0.0;
        i26 = 0;
          L626:
        if (i26 >= i15) goto L762;
        if (o12[i26] != 0) goto L668;
        goto L669;
          L668:
          L669:
        i27 = 1.0 + (double) i14[i26] - 1 * 0.25 * 1.0;
        i29 = i13[i26] - o12[i26];
        if (i13[i26] != 4) goto L704;
        goto L711;
          L704:
          L711:
        d30 = dev/sober/util/GeodeClock.exactly(i29, i27);
        if (o12[i26] != 0) goto L740;
        d30 = d30 / java/lang/Math.max(1e-12, 1.0 - dev/sober/util/GeodeClock.exactly(0, i27));
          L740:
        i24 = i24 + java/lang/Math.log(java/lang/Math.max(d30, 1e-300));
        i26 += 1;
        goto L626;
          L762:
        i19[i23] = i24;
        if (Double.compare(i24, l20) <= 0) goto L785;
        l20 = i24;
        i22 = i23;
          L785:
        i23 += 1;
        goto L611;
          L791:
        i23 = i22;
          L795:
        if (i23 <= 0) goto L823;
        if (Double.compare(i19[i23 - 1], l20 - 1.35) < 0) goto L823;
        i23 += 255;
        goto L795;
          L823:
        i24 = i22;
          L827:
        if (i24 >= dev/sober/util/GeodeClock.HOURS.length - 1) goto L861;
        if (Double.compare(i19[i24 + 1], l20 - 1.35) < 0) goto L861;
        i24 += 1;
        goto L827;
          L861:
        if (i24 != dev/sober/util/GeodeClock.HOURS.length - 1) goto L878;
        goto L884;
          L878:
          L884:
        o25 = dev/sober/util/GeodeClock.HOURS[i24];
        new dev/sober/util/GeodeClock$Measure(o16, i15, i17, i6, i5, i18, dev/sober/util/GeodeClock.HOURS[i22], dev/sober/util/GeodeClock.HOURS[i23], o25, i9, i10);
        return new dev/sober/util/GeodeClock$Measure(o16, i15, i17, i6, i5, i18, dev/sober/util/GeodeClock.HOURS[i22], dev/sober/util/GeodeClock.HOURS[i23], o25, i9, i10);
    }
    
    static int lightStage(int int, int int2, int int3) {
            // stack=7 locals=10 len=182
        i3 = dev/sober/util/LightLeak.block(int, int2, int3);
        if (i3 >= 0) goto L14;
        return -2;
          L14:
        if (i3 != 0) goto L20;
        return 0;
          L20:
        i4 = 0;
        /* new [I[] */
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        0[3] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        1[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        2[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        3[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        4[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        5[3] = new prim array;
        o5 = new array;
        o6 = o5;
        i7 = o6.length;
        i8 = 0;
          L150:
        if (i8 >= i7) goto L198;
        o9 = o6[i8];
        i4 = java/lang/Math.max(i4, dev/sober/util/LightLeak.block(int + o9[0], int2 + o9[1], int3 + o9[2]));
        i8 += 1;
        goto L150;
          L198:
        if (i3 >= i4) goto L207;
        return -2;
          L207:
        if (i3 < 7) goto L217;
        goto L245;
          L217:
        if (i3 < 4) goto L235;
        if (i3 < 5) goto L231;
        goto L245;
          L231:
        goto L245;
          L235:
        if (i3 < 2) goto L244;
        goto L245;
          L244:
          L245:
        return 1;
    }
    
    private static boolean buddingNext(class_638 class_638, class_2338$class_2339 class_2338class_2339) {
            // stack=7 locals=10 len=163
        i2 = class_2338class_2339.method_10263();
        i3 = class_2338class_2339.method_10264();
        i4 = class_2338class_2339.method_10260();
        i5 = 0;
        /* new [I[] */
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        0[3] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        1[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        2[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        3[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        4[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        5[3] = new prim array;
        o6 = new array;
        i7 = o6.length;
        i8 = 0;
          L142:
        if (i8 >= i7) goto L204;
        o9 = o6[i8];
        if (class_638.method_8320(class_2338class_2339.method_10103(i2 + o9[0], i3 + o9[1], i4 + o9[2])).method_27852(net/minecraft/class_2246.field_27160) == 0) goto L198;
        i5 = 1;
        goto L204;
          L198:
        i8 += 1;
        goto L142;
          L204:
        class_2338class_2339.method_10103(i2, i3, i4);
        return i5;
    }
    
    private static boolean neighbourShown(class_638 class_638, class_2338$class_2339 class_2338class_2339) {
            // stack=7 locals=11 len=176
        i2 = class_2338class_2339.method_10263();
        i3 = class_2338class_2339.method_10264();
        i4 = class_2338class_2339.method_10260();
        i5 = 0;
        /* new [I[] */
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        0[3] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 0;
        1[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        2[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 0;
        3[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        4[3] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 0;
        new prim array[2] = 1;
        5[3] = new prim array;
        o6 = new array;
        i7 = o6.length;
        i8 = 0;
          L142:
        if (i8 >= i7) goto L238;
        o9 = o6[i8];
        o10 = class_638.method_8320(class_2338class_2339.method_10103(i2 + o9[0], i3 + o9[1], i4 + o9[2]));
        if (o10.method_27852(net/minecraft/class_2246.field_27159) != 0) goto L226;
        if (o10.method_27852(net/minecraft/class_2246.field_27160) != 0) goto L226;
        if (o10.method_27852(net/minecraft/class_2246.field_27114) != 0) goto L226;
        if (dev/sober/util/SeedGeodes.stage(o10) <= 0) goto L232;
          L226:
        i5 = 1;
        goto L238;
          L232:
        i8 += 1;
        goto L142;
          L238:
        class_2338class_2339.method_10103(i2, i3, i4);
        return i5;
    }
    
    private static double exactly(int int, double double) {
            // stack=6 locals=6 len=35
        if (Double.compare(double, 0.0) > 0) goto L16;
        if (int != 0) goto L14;
        goto L15;
          L14:
          L15:
        return 0.0;
          L16:
        d3 = (-double) + (double) int * java/lang/Math.log(double);
        i5 = 2;
          L30:
        if (i5 > int) goto L51;
        d3 = d3 - java/lang/Math.log((double) i5);
        i5 += 1;
        goto L30;
          L51:
        return java/lang/Math.exp(d3);
    }
    
    private static double atLeast(int int, double double) {
            // stack=6 locals=6 len=25
        if (int > 0) goto L6;
        return 1.0;
          L6:
        d3 = 0.0;
        i5 = 0;
          L11:
        if (i5 >= int) goto L32;
        d3 = d3 + dev/sober/util/GeodeClock.exactly(i5, double);
        i5 += 1;
        goto L11;
          L32:
        return java/lang/Math.max(0.0, 1.0 - d3);
    }
    
    static void <clinit>() {
            // stack=4 locals=3 len=26
        dev/sober/util/GeodeClock.HOURS = new prim array;
        dev/sober/util/GeodeClock.HOURS[0] = 0.0;
        d0 = 0.02;
        i2 = 1;
          L20:
        if (i2 >= dev/sober/util/GeodeClock.HOURS.length) goto L46;
        dev/sober/util/GeodeClock.HOURS[i2] = d0;
        d0 = d0 * 1.075;
        i2 += 1;
        goto L20;
          L46:
        return;
    }
}
