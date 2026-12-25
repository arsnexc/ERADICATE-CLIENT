// === dev/sober/util/netherite/HiddenDebrisScanner   (dev/sober/util/netherite/HiddenDebrisScanner.class)
final class HiddenDebrisScanner extends java/lang/Object {
    private static final int BLOCK_VALUES;
    private static final int BIOME_VALUES;
    private static final int BLOCK_PALETTE_BITS;
    private static final int BIOME_PALETTE_BITS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static List findHiddenSections(class_6603 class_6603, int int, int int2, int int3) {
            // stack=4 locals=9 len=47
        java/util/Objects.requireNonNull(class_6603, 'data');
        if (int3 >= 0) goto L21;
        new java/lang/IllegalArgumentException('targetStateId must be non-negative');
        throw new java/lang/IllegalArgumentException('targetStateId must be non-negative');
          L21:
        o4 = class_6603.method_38586();
        o6 = dev/sober/util/netherite/HiddenDebrisScanner.scanSections(o4, int, int2, int3);
        if (o4.readableBytes() != 0) goto L50;
        goto L53;
          L50:
          L53:
        o7 = java/util/List.of();
        o4.release();
        return o7;
        o6 = o6;
        o5 = java/util/List.of();
        o4.release();
        goto L91;
        o8 = <stack-empty>;
        o4.release();
        throw o8;
          L91:
        return o5;
    }
    
    static List scanSections(class_2540 class_2540, int int, int int2, int int3) {
            // stack=5 locals=8 len=56
        java/util/Objects.requireNonNull(class_2540, 'buf');
        if (int < 0) goto L102;
        if (int3 < 0) goto L102;
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
        i5 = 0;
          L27:
        if (i5 >= int) goto L96;
        i6 = class_2540.readUnsignedShort();
        o7 = dev/sober/util/netherite/HiddenDebrisScanner.readPalette(class_2540, 4096, 8, 4, int3);
        dev/sober/util/netherite/HiddenDebrisScanner.readPalette(class_2540, 64, 3, 1, 1);
        if (i6 <= 0) goto L90;
        if (o7.hiddenTarget() == 0) goto L90;
        o4.add(java/lang/Integer.valueOf(int2 + i5));
          L90:
        i5 += 1;
        goto L27;
          L96:
        return java/util/List.copyOf(o4);
          L102:
        new java/lang/IllegalArgumentException('invalid section scan arguments');
        throw new java/lang/IllegalArgumentException('invalid section scan arguments');
    }
    
    private static HiddenDebrisScanner$PaletteRead readPalette(class_2540 class_2540, int int, int int2, int int3, int int4) {
            // stack=4 locals=22 len=214
        i5 = class_2540.readUnsignedByte();
        if (i5 != 0) goto L29;
        i6 = 0;
        new prim array[0] = class_2540.method_10816();
        o7 = new prim array;
        goto L131;
          L29:
        if (i5 > int2) goto L107;
        i6 = java/lang/Math.max(int3, i5);
        i8 = class_2540.method_10816();
        if (i8 <= 0) goto L63;
        if (i8 <= 1 << i6) goto L73;
          L63:
        new java/lang/IllegalArgumentException('invalid local palette size');
        throw new java/lang/IllegalArgumentException('invalid local palette size');
          L73:
        o7 = new prim array;
        i9 = 0;
          L82:
        if (i9 >= i8) goto L104;
        o7[i9] = class_2540.method_10816();
        i9 += 1;
        goto L82;
          L104:
        goto L131;
          L107:
        i6 = i5;
        if (i5 <= 30) goto L128;
        new java/lang/IllegalArgumentException('direct palette is too wide');
        throw new java/lang/IllegalArgumentException('direct palette is too wide');
          L128:
        o7 = null;
          L131:
        if (i6 != 0) goto L140;
        goto L145;
          L140:
          L145:
        i8 = 64 / i6;
        if (i6 <= 0) goto L167;
        if (i8 != 0) goto L167;
        new java/lang/IllegalArgumentException('invalid palette storage width');
        throw new java/lang/IllegalArgumentException('invalid palette storage width');
          L167:
        if (i6 != 0) goto L176;
        goto L185;
          L176:
          L185:
        i9 = int + i8 - 1 / i8;
        l10 = (long) i9 * 8;
        // lcmp l10 <=> (long) class_2540.readableBytes()
        if (cmp <= 0) goto L217;
        new java/lang/IndexOutOfBoundsException('truncated palette data');
        throw new java/lang/IndexOutOfBoundsException('truncated palette data');
          L217:
        if (o7 == null) goto L236;
        if (dev/sober/util/netherite/HiddenDebrisScanner.contains(o7, int4) == 0) goto L236;
        goto L237;
          L236:
          L237:
        i12 = 0;
        if (i12 != 0) goto L262;
        class_2540.method_52994((int) l10);
        new dev/sober/util/netherite/HiddenDebrisScanner$PaletteRead(0, 1);
        return new dev/sober/util/netherite/HiddenDebrisScanner$PaletteRead(0, 1);
          L262:
        i13 = 0;
        if (i6 != 0) goto L285;
        if (o7[0] != int4) goto L384;
        i13 = int;
        goto L384;
          L285:
        i14 = class_2540.readerIndex();
        l15 = 1L << i6 - 1L;
        i17 = 0;
          L302:
        if (i17 >= int) goto L384;
        i18 = i17 / i8;
        i19 = i17 - i18 * i8;
        i20 = (int) class_2540.getLong(i14 + i18 * 8) >>> i19 * i6 & l15;
        if (o7 != null) goto L359;
        goto L366;
          L359:
          L366:
        i21 = dev/sober/util/netherite/HiddenDebrisScanner.paletteValue(o7, i20);
        if (i21 != int4) goto L378;
        i13 += 1;
          L378:
        i17 += 1;
        goto L302;
          L384:
        class_2540.method_52994((int) l10);
        if (i13 != 0) goto L407;
        goto L408;
          L407:
          L408:
        i12 = new dev/sober/util/netherite/HiddenDebrisScanner$PaletteRead(1, 0);
        return new dev/sober/util/netherite/HiddenDebrisScanner$PaletteRead{};
    }
    
    private static int paletteValue(int[] intArr, int int) {
            // stack=3 locals=2 len=15
        if (int < 0) goto L14;
        if (int >= intArr.length) goto L14;
        return intArr[int];
          L14:
        new java/lang/IllegalArgumentException('packed palette index is invalid');
        throw new java/lang/IllegalArgumentException('packed palette index is invalid');
    }
    
    private static boolean contains(int[] intArr, int int) {
            // stack=2 locals=6 len=23
        o2 = intArr;
        i3 = o2.length;
        i4 = 0;
          L8:
        if (i4 >= i3) goto L34;
        i5 = o2[i4];
        if (i5 != int) goto L28;
        return 1;
          L28:
        i4 += 1;
        goto L8;
          L34:
        return 0;
    }
}
