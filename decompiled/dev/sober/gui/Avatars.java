// === dev/sober/gui/Avatars   (dev/sober/gui/Avatars.class)
final class Avatars extends java/lang/Object {
    private static final int SIZE;
    private static final Map CACHE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void draw(class_332 class_332, class_8685 class_8685, int int, int int2, int int3) {
            // stack=14 locals=6 len=30
        o5 = dev/sober/gui/Avatars.face(class_8685.comp_1626().comp_3627());
        if (o5 != null) goto L31;
        net/minecraft/class_7532.method_52722(class_332, class_8685, int, int2, int3);
        goto L57;
          L31:
        class_332.method_25293(net/minecraft/class_10799.field_56883, o5, int, int2, 0.0f, 0.0f, int3, int3, 64, 64, 64, 64, 1);
          L57:
        return;
    }
    
    private static class_2960 face(class_2960 class_2960) {
            // stack=6 locals=12 len=220
        if (dev/sober/gui/Avatars.CACHE.containsKey(class_2960) == 0) goto L25;
        return ((net/minecraft/class_2960) dev/sober/gui/Avatars.CACHE.get(class_2960));
          L25:
        o1 = null;
        o2 = null;
        i3 = 0;
        o4 = net/minecraft/class_310.method_1551();
        o6 = o4.method_1531().method_4619(class_2960);
        if ((o6 instanceof net/minecraft/class_1043) == 0) goto L68;
        o5 = ((net/minecraft/class_1043) o6);
        o2 = o5.method_4525();
          L68:
        if (o2 != null) goto L133;
        o5 = o4.method_1478().open(class_2960);
        o2 = net/minecraft/class_1011.method_4309(o5);
        i3 = 1;
        if (o5 == null) goto L133;
        o5.close();
        goto L133;
        o6 = <stack-empty>;
        if (o5 == null) goto L130;
        o5.close();
        goto L130;
        o7 = <stack-empty>;
        o6.addSuppressed(o7);
          L130:
        throw o6;
          L133:
        if (o2 == null) goto L381;
        if (o2.method_4307() < 64) goto L381;
        o5 = o2.method_4307() / 64;
        o6 = new prim array;
        o7 = 0;
          L164:
        if (o7 >= 8) goto L258;
        i8 = 0;
          L174:
        if (i8 >= 8) goto L252;
        i9 = o2.method_61940(8 + i8 * o5, 8 + o7 * o5) | -16777216;
        i10 = o2.method_61940(40 + i8 * o5, 8 + o7 * o5);
        o6[o7 * 8 + i8] = dev/sober/gui/Avatars.blend(i9, i10);
        i8 += 1;
        goto L174;
          L252:
        o7 += 1;
        goto L164;
          L258:
        o7 = o6;
        i8 = 8;
          L266:
        if (i8 >= 64) goto L291;
        o7 = dev/sober/gui/Avatars.scale2x(o7, i8);
        i8 = i8 * 2;
        goto L266;
          L291:
        new net/minecraft/class_1011(64, 64, 0);
        i8 = new net/minecraft/class_1011(64, 64, 0);
        i9 = 0;
          L308:
        if (i9 >= 64) goto L357;
        i10 = 0;
          L318:
        if (i10 >= 64) goto L351;
        i8.method_61941(i10, i9, o7[i9 * 64 + i10]);
        i10 += 1;
        goto L318;
          L351:
        i9 += 1;
        goto L308;
          L357:
        o1 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(java/lang/Integer.toHexString(class_2960.hashCode()))]);
        dev/sober/gui/Smooth.register(o1, i8);
          L381:
        if (i3 == 0) goto L443;
        if (o2 == null) goto L443;
        o2.close();
        goto L443;
        o4 = 64;
        dev/sober/SoberClient.LOG.debug('Could not build avatar for {}', class_2960, o4);
        if (i3 == 0) goto L443;
        if (o2 == null) goto L443;
        o2.close();
        goto L443;
        o11 = <stack-empty>;
        if (i3 == 0) goto L440;
        if (o2 == null) goto L440;
        o2.close();
          L440:
        throw o11;
          L443:
        dev/sober/gui/Avatars.CACHE.put(class_2960, o1);
        return o1;
    }
    
    private static int blend(int int, int int2) {
            // stack=4 locals=6 len=81
        i2 = int2 >>> 24;
        if (i2 != 0) goto L11;
        return int;
          L11:
        if (i2 != 255) goto L20;
        return int2;
          L20:
        i3 = int2 >> 16 & 255 * i2 + int >> 16 & 255 * 255 - i2 / 255;
        i4 = int2 >> 8 & 255 * i2 + int >> 8 & 255 * 255 - i2 / 255;
        i5 = int2 & 255 * i2 + int & 255 * 255 - i2 / 255;
        return -16777216 | i3 << 16 | i4 << 8 | i5;
    }
    
    private static int[] scale2x(int[] intArr, int int) {
            // stack=5 locals=11 len=185
        i2 = int * 2;
        o3 = new prim array;
        i4 = 0;
          L13:
        if (i4 >= int) goto L295;
        i5 = 0;
          L22:
        if (i5 >= int) goto L289;
        i6 = intArr[i4 * int + i5];
        i7 = intArr[java/lang/Math.max(0, i4 - 1) * int + i5];
        i8 = intArr[i4 * int + java/lang/Math.min(int - 1, i5 + 1)];
        i9 = intArr[i4 * int + java/lang/Math.max(0, i5 - 1)];
        i10 = intArr[java/lang/Math.min(int - 1, i4 + 1) * int + i5];
        if (i9 != i7) goto L149;
        if (i9 == i10) goto L149;
        if (i7 == i8) goto L149;
        goto L151;
          L149:
          L151:
        i4 * 2 * i2 + i5 * 2[i7] = i6;
        if (i7 != i8) goto L192;
        if (i7 == i9) goto L192;
        if (i8 == i10) goto L192;
        goto L194;
          L192:
          L194:
        i4 * 2 * i2 + i5 * 2 + 1[i8] = i6;
        if (i10 != i9) goto L235;
        if (i10 == i8) goto L235;
        if (i9 == i7) goto L235;
        goto L237;
          L235:
          L237:
        i4 * 2 + 1 * i2 + i5 * 2[i9] = i6;
        if (i8 != i10) goto L280;
        if (i8 == i7) goto L280;
        if (i10 == i9) goto L280;
        goto L282;
          L280:
          L282:
        i4 * 2 + 1 * i2 + i5 * 2 + 1[i10] = i6;
        i5 += 1;
        goto L22;
          L289:
        i4 += 1;
        goto L13;
          L295:
        return o3;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/HashMap();
        dev/sober/gui/Avatars.CACHE = new java/util/HashMap();
        return;
    }
}
