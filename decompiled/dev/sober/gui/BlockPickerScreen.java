// === dev/sober/gui/BlockPickerScreen   (dev/sober/gui/BlockPickerScreen.class)
 class BlockPickerScreen extends net/minecraft/class_437 {
    private static final int CELL;
    private static final int PAD;
    private static final int HEADER;
    private static final int FOOTER;
    private static final int SWATCH;
    private static final int[] PALETTE;
    private static List allBlocks;
    private final class_437 parent;
    private final BlockListSetting setting;
    private final List shown;
    private String search;
    private boolean onlySelected;
    private class_2248 focused;
    private float scroll;
    private float shownScroll;
    private long opened;
    private long lastFrame;
    private int px;
    private int py;
    private int pw;
    private int ph;
    private int columns;
    private int rows;
    
     void <init>(class_437 class_437, BlockListSetting blockListSetting) {
            // stack=3 locals=5 len=57
        super(net/minecraft/class_2561.method_43470('Select blocks'));
        new java/util/ArrayList();
        this.shown = new java/util/ArrayList();
        this.search = '';
        this.opened = java/lang/System.nanoTime();
        this.lastFrame = this.opened;
        this.parent = class_437;
        this.setting = blockListSetting;
        if (dev/sober/gui/BlockPickerScreen.allBlocks != null) goto L137;
        new java/util/ArrayList();
        dev/sober/gui/BlockPickerScreen.allBlocks = new java/util/ArrayList();
        o3 = net/minecraft/class_7923.field_41175.iterator();
          L76:
        if (o3.hasNext() == 0) goto L121;
        o4 = ((net/minecraft/class_2248) o3.next());
        if (o4.method_8389() == net/minecraft/class_1802.field_8162) goto L118;
        dev/sober/gui/BlockPickerScreen.allBlocks.add(o4);
          L118:
        goto L76;
          L121:
        dev/sober/gui/BlockPickerScreen.allBlocks.sort(java/util/Comparator.comparing([lambda: apply()]));
          L137:
        this.filter();
        return;
    }
    
     boolean method_25421() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private void filter() {
            // stack=4 locals=6 len=66
        this.shown.clear();
        o1 = this.search.toLowerCase(java/util/Locale.ROOT);
        o2 = dev/sober/gui/BlockPickerScreen.allBlocks.iterator();
          L29:
        if (o2.hasNext() == 0) goto L144;
        o3 = ((net/minecraft/class_2248) o2.next());
        if (this.onlySelected == 0) goto L66;
        if (this.setting.contains(o3) == 0) goto L141;
          L66:
        if (o1.isEmpty() != 0) goto L130;
        o4 = o3.method_9518().getString().toLowerCase(java/util/Locale.ROOT);
        o5 = net/minecraft/class_7923.field_41175.method_10221(o3).method_12832();
        if (o4.contains(o1) != 0) goto L130;
        if (o5.contains(o1.replace(32, 95)) != 0) goto L130;
        goto L29;
          L130:
        this.shown.add(o3);
          L141:
        goto L29;
          L144:
        this.scroll = java/lang/Math.min(this.scroll, this.maxScroll());
        return;
    }
    
    private void layout() {
            // stack=4 locals=1 len=57
        this.pw = java/lang/Math.min(this.field_22789 - 40, 376);
        this.ph = java/lang/Math.min(this.field_22790 - 30, 420);
        this.px = this.field_22789 - this.pw / 2;
        this.py = this.field_22790 - this.ph / 2;
        this.columns = java/lang/Math.max(1, this.pw - 24 / 22);
        this.rows = java/lang/Math.max(1, this.ph - 54 - 54 / 22);
        return;
    }
    
    private float maxScroll() {
            // stack=3 locals=2 len=26
        i1 = this.shown.size() + java/lang/Math.max(1, this.columns) - 1 / java/lang/Math.max(1, this.columns);
        return (float) java/lang/Math.max(0, i1 - this.rows * 22);
    }
    
     void method_25420(class_332 class_332, int int, int int2, float float) {
            // stack=7 locals=5 len=11
        class_332.method_25296(0, 0, this.field_22789, this.field_22790, 1342177280, -1879048192);
        return;
    }
    
     void method_25394(class_332 class_332, int int, int int2, float float) {
            // stack=10 locals=42 len=1291
        this.layout();
        l5 = java/lang/System.nanoTime();
        f7 = java/lang/Math.min(0.10000000149011612, (float) l5 - this.lastFrame / 1000000000.0);
        this.lastFrame = l5;
        f8 = java/lang/Math.min(1.0f, (float) l5 - this.opened / 260000000.0);
        f9 = 1.0f - 1.0f - f8 * 1.0f - f8 * 1.0f - f8 * 1.0f - f8;
        this.shownScroll = dev/sober/gui/MenuKit.approach(this.shownScroll, this.scroll, 16.0, f7);
        i10 = dev/sober/gui/Theme.accent();
        o11 = class_332.method_51448();
        o11.pushMatrix();
        f12 = 0.9599999785423279 + 0.03999999910593033 * f9;
        o11.translate((float) this.field_22789 / 2.0f, (float) this.field_22790 / 2.0f + 1.0f - f9 * 6.0);
        o11.scale(f12, f12);
        o11.translate((float) (-this.field_22789) / 2.0f, (float) (-this.field_22790) / 2.0f);
        i13 = java/lang/Math.round(255.0 * f9);
        i14 = 0;
          L200:
        if (i14 >= 4) goto L300;
        i15 = 7 - i14 * 2;
        new prim array[0] = 12;
        new prim array[1] = 20;
        new prim array[2] = 30;
        new prim array[3] = 42;
        dev/sober/gui/Smooth.rect(this.px - i15, this.py - i15 + 3, this.pw + i15 * 2, this.ph + i15 * 2, 12 + i15, 4, new prim array[i14] * i13 / 255 << 24);
        i14 += 1;
        goto L200;
          L300:
        dev/sober/gui/Smooth.rect(class_332, this.px, this.py, this.pw, this.ph, 12, dev/sober/gui/BlockPickerScreen.withAlpha(dev/sober/gui/Theme.panelSolid(242), i13));
        dev/sober/gui/Smooth.outline(class_332, this.px, this.py, this.pw, this.ph, 12, dev/sober/gui/BlockPickerScreen.withAlpha(352321535, i13));
        class_332.method_51439(this.field_22793, dev/sober/gui/Theme.bold(dev/sober/gui/Theme.label(this.setting.name)), this.px + 12, this.py + 10, dev/sober/gui/BlockPickerScreen.withAlpha(dev/sober/gui/Theme.text(), i13), 0);
        i14 = [lambda: makeConcatWithConstants(((java/util/Set) this.setting.get()).size())];
        class_332.method_51439(this.field_22793, dev/sober/gui/Theme.text(dev/sober/gui/Theme.label(i14)), this.px + this.pw - 12 - this.field_22793.method_27525(dev/sober/gui/Theme.text(dev/sober/gui/Theme.label(i14))), this.py + 10, dev/sober/gui/BlockPickerScreen.withAlpha(dev/sober/gui/BlockPickerScreen.lerp(-6383190, i10, 0.6000000238418579), i13), 0);
        i15 = this.px + 12;
        i16 = this.py + 26;
        i17 = this.pw - 24 - 74;
        i18 = 18;
        dev/sober/gui/Smooth.rect(class_332, i15, i16, i17, i18, 9, dev/sober/gui/BlockPickerScreen.withAlpha(452984831, i13));
        if (this.search.isEmpty() == 0) goto L580;
        goto L590;
          L580:
          L590:
        dev/sober/gui/Smooth.outline(i15, i16, i17, i18, 9, 318767103, dev/sober/gui/BlockPickerScreen.withAlpha(i10 & 16777215 | -1610612736, i13));
        if (this.search.isEmpty() == 0) goto L620;
        goto L633;
          L620:
          L633:
        o19 = net/minecraft/class_2561.method_43470(this.search).method_10862(dev/sober/gui/Theme.style());
        if (this.search.isEmpty() == 0) goto L667;
        goto L670;
          L667:
          L670:
        this.field_22793.method_51439(o19, i15 + 9, i16 + 5, -8618872, dev/sober/gui/BlockPickerScreen.withAlpha(dev/sober/gui/Theme.text(), i13), 0);
        if (this.search.isEmpty() != 0) goto L749;
        // lcmp java/lang/System.currentTimeMillis() / 530 % 2 <=> 0L
        if (cmp != 0) goto L749;
        i20 = i15 + 10 + this.field_22793.method_27525(o19);
        class_332.method_25294(i20, i16 + 4, i20 + 1, i16 + 13, dev/sober/gui/BlockPickerScreen.withAlpha(dev/sober/gui/Theme.text(), i13));
          L749:
        i20 = i15 + i17 + 6;
        i21 = 68;
        if (int < i20) goto L797;
        if (int >= i20 + i21) goto L797;
        if (int2 < i16) goto L797;
        if (int2 >= i16 + i18) goto L797;
        goto L798;
          L797:
          L798:
        i22 = 0;
        if (this.onlySelected == 0) goto L831;
        goto L845;
          L831:
        if (i22 == 0) goto L842;
        goto L845;
          L842:
          L845:
        dev/sober/gui/Smooth.rect(i16, i21, i18, 9, i10 & 16777215 | 1342177280, 620756991, dev/sober/gui/BlockPickerScreen.withAlpha(452984831, i13));
        o23 = dev/sober/gui/Theme.text(dev/sober/gui/Theme.label('Selected'));
        if (this.onlySelected == 0) goto L903;
        goto L906;
          L903:
          L906:
        this.field_22793.method_51439(o23, i20 + i21 - this.field_22793.method_27525(o23) / 2, i16 + 5, 1, dev/sober/gui/BlockPickerScreen.withAlpha(-4934466, i13), 0);
        i24 = this.px + 12 + this.pw - 24 - this.columns * 22 / 2;
        i25 = this.py + 54;
        i26 = this.rows * 22;
        class_332.method_44379(this.px + 2, i25 - 2, this.px + this.pw - 2, i25 + i26 + 2);
        o27 = null;
        i28 = java/lang/Math.max(0, (int) this.shownScroll / 22.0 * this.columns);
        i29 = i28;
          L1019:
        if (i29 >= this.shown.size()) goto L1445;
        i30 = i29 % this.columns;
        i31 = i29 / this.columns;
        i32 = i24 + i30 * 22;
        i33 = i25 + i31 * 22 - java/lang/Math.round(this.shownScroll);
        if (i33 <= i25 + i26) goto L1092;
        goto L1445;
          L1092:
        o34 = ((net/minecraft/class_2248) this.shown.get(i29));
        i35 = this.setting.contains(o34);
        if (int < i32) goto L1168;
        if (int >= i32 + 22) goto L1168;
        if (int2 < i33) goto L1168;
        if (int2 >= i33 + 22) goto L1168;
        if (int2 < i25) goto L1168;
        if (int2 >= i25 + i26) goto L1168;
        goto L1169;
          L1168:
          L1169:
        i36 = 0;
        if (i36 == 0) goto L1180;
        o27 = o34;
          L1180:
        if (i35 == 0) goto L1254;
        dev/sober/gui/Smooth.rect(class_332, i32 + 1, i33 + 1, 20, 20, 6, dev/sober/gui/BlockPickerScreen.withAlpha(i10 & 16777215 | 1426063360, i13));
        dev/sober/gui/Smooth.outline(class_332, i32 + 1, i33 + 1, 20, 20, 6, dev/sober/gui/BlockPickerScreen.withAlpha(i10 & 16777215 | -1073741824, i13));
        goto L1285;
          L1254:
        if (i36 == 0) goto L1285;
        dev/sober/gui/Smooth.rect(class_332, i32 + 1, i33 + 1, 20, 20, 6, dev/sober/gui/BlockPickerScreen.withAlpha(486539263, i13));
          L1285:
        if (i13 <= 150) goto L1317;
        new net/minecraft/class_1799(o34.method_8389());
        class_332.method_51427(new net/minecraft/class_1799(o34.method_8389()), i32 + 3, i33 + 3);
          L1317:
        o37 = this.setting.color(o34);
        if (i35 == 0) goto L1410;
        if (o37 == null) goto L1410;
        dev/sober/gui/Smooth.rect(class_332, i32 + 22 - 8, i33 + 22 - 8, 6, 6, 3, dev/sober/gui/BlockPickerScreen.withAlpha(-16777216 | o37.intValue(), i13));
        dev/sober/gui/Smooth.outline(class_332, i32 + 22 - 8, i33 + 22 - 8, 6, 6, 3, dev/sober/gui/BlockPickerScreen.withAlpha(-1056964609, i13));
          L1410:
        if (o34 != this.focused) goto L1439;
        dev/sober/gui/Smooth.outline(class_332, i32, i33, 22, 22, 7, dev/sober/gui/BlockPickerScreen.withAlpha(1, i13));
          L1439:
        i29 += 1;
        goto L1019;
          L1445:
        class_332.method_44380();
        if (this.shown.isEmpty() == 0) goto L1534;
        if (this.onlySelected == 0) goto L1474;
        goto L1477;
          L1474:
          L1477:
        i29 = dev/sober/gui/Theme.text(dev/sober/gui/Theme.label('Nothing found'));
        class_332.method_51439(this.field_22793, i29, this.px + this.pw - this.field_22793.method_27525(i29) / 2, i25 + i26 / 2 - 4, dev/sober/gui/BlockPickerScreen.withAlpha(-8618872, i13), 0);
          L1534:
        i29 = this.maxScroll();
        if (Float.compare(i29, 0.0f) <= 0) goto L1627;
        i30 = i26;
        i31 = java/lang/Math.max(18, java/lang/Math.round((float) i30 * (float) i26 / (float) i26 + i29));
        i32 = i25 + java/lang/Math.round((float) i30 - i31 * this.shownScroll / i29);
        dev/sober/gui/Smooth.rect(class_332, this.px + this.pw - 7, i32, 3, i31, 1, dev/sober/gui/BlockPickerScreen.withAlpha(1090519039, i13));
          L1627:
        i30 = this.py + this.ph - 54 + 4;
        if (this.focused == null) goto L2111;
        if (this.setting.contains(this.focused) == 0) goto L2111;
        i31 = this.focused.method_9518().getString();
        i32 = this.paletteX(1) - this.px - 12 - 6;
          L1694:
        if (i31.length() <= 1) goto L1743;
        if (this.field_22793.method_27525(dev/sober/gui/Theme.text(i31)) <= i32) goto L1743;
        i31 = [lambda: makeConcatWithConstants(i31.substring(0, i31.length() - 2))];
        goto L1694;
          L1743:
        class_332.method_51439(this.field_22793, dev/sober/gui/Theme.text(i31), this.px + 12, i30 + 4, dev/sober/gui/BlockPickerScreen.withAlpha(dev/sober/gui/Theme.text(), i13), 0);
        i33 = this.setting.color(this.focused);
        o34 = this.paletteX(1);
        i35 = 30;
        if (int < o34) goto L1836;
        if (int >= o34 + i35) goto L1836;
        if (int2 < i30) goto L1836;
        if (int2 >= i30 + 14 + 2) goto L1836;
        goto L1837;
          L1836:
          L1837:
        i36 = 0;
        if (i33 != null) goto L1868;
        goto L1882;
          L1868:
        if (i36 == 0) goto L1879;
        goto L1882;
          L1879:
          L1882:
        dev/sober/gui/Smooth.rect(i30, i35, 16, 7, i10 & 16777215 | 1879048192, 822083583, dev/sober/gui/BlockPickerScreen.withAlpha(452984831, i13));
        o37 = dev/sober/gui/Theme.text(dev/sober/gui/Theme.label('Auto'));
        class_332.method_51439(this.field_22793, o37, o34 + i35 - this.field_22793.method_27525(o37) / 2, i30 + 4, dev/sober/gui/BlockPickerScreen.withAlpha(1, i13), 0);
        i38 = 0;
          L1942:
        if (i38 >= dev/sober/gui/BlockPickerScreen.PALETTE.length) goto L2108;
        i39 = this.paletteX(i38);
        if (i33 == null) goto L1982;
        if (i33.intValue() != dev/sober/gui/BlockPickerScreen.PALETTE[i38]) goto L1982;
        goto L1983;
          L1982:
          L1983:
        i40 = 0;
        if (int < i39) goto L2023;
        if (int >= i39 + 14) goto L2023;
        if (int2 < i30 + 1) goto L2023;
        if (int2 >= i30 + 1 + 14) goto L2023;
        goto L2024;
          L2023:
          L2024:
        i41 = 0;
        dev/sober/gui/Smooth.rect(class_332, i39, i30 + 1, 14, 14, 7, dev/sober/gui/BlockPickerScreen.withAlpha(-16777216 | dev/sober/gui/BlockPickerScreen.PALETTE[i38], i13));
        if (i40 != 0) goto L2067;
        if (i41 == 0) goto L2102;
          L2067:
        if (i40 == 0) goto L2091;
        goto L2094;
          L2091:
          L2094:
        dev/sober/gui/Smooth.outline(i39 - 2, i30 - 1, 18, 18, 9, 1, dev/sober/gui/BlockPickerScreen.withAlpha(-1862270977, i13));
          L2102:
        i38 += 1;
        goto L1942;
          L2108:
        goto L2152;
          L2111:
        i31 = dev/sober/gui/Theme.text(dev/sober/gui/Theme.label('Right click a block to give it its own color'));
        class_332.method_51439(this.field_22793, i31, this.px + 12, i30 + 4, dev/sober/gui/BlockPickerScreen.withAlpha(-8618872, i13), 0);
          L2152:
        i31 = this.py + this.ph - 24;
        if (o27 == null) goto L2185;
        goto L2194;
          L2185:
          L2194:
        i32 = dev/sober/gui/Theme.text(dev/sober/gui/Theme.label('Click to select'));
        if (o27 == null) goto L2225;
        goto L2228;
          L2225:
          L2228:
        this.field_22793.method_51439(i32, this.px + 12, i31 + 5, dev/sober/gui/Theme.text(), dev/sober/gui/BlockPickerScreen.withAlpha(-8618872, i13), 0);
        i33 = 54;
        o34 = this.px + this.pw - 12 - i33;
        if (int < o34) goto L2292;
        if (int >= o34 + i33) goto L2292;
        if (int2 < i31) goto L2292;
        if (int2 >= i31 + 18) goto L2292;
        goto L2293;
          L2292:
          L2293:
        i35 = 0;
        if (i35 == 0) goto L2323;
        goto L2326;
          L2323:
          L2326:
        dev/sober/gui/Smooth.rect(o34, i31, i33, 18, 9, i10 & 16777215, dev/sober/gui/BlockPickerScreen.withAlpha(-805306368 | -1879048192, i13));
        i36 = dev/sober/gui/Theme.bold(dev/sober/gui/Theme.label('Done'));
        class_332.method_51439(this.field_22793, i36, o34 + i33 - this.field_22793.method_27525(i36) / 2, i31 + 5, dev/sober/gui/BlockPickerScreen.withAlpha(1, i13), 0);
        o37 = 50;
        i38 = o34 - o37 - 6;
        if (int < i38) goto L2432;
        if (int >= i38 + o37) goto L2432;
        if (int2 < i31) goto L2432;
        if (int2 >= i31 + 18) goto L2432;
        goto L2433;
          L2432:
          L2433:
        i39 = 0;
        if (i39 == 0) goto L2457;
        goto L2460;
          L2457:
          L2460:
        dev/sober/gui/Smooth.rect(i38, i31, o37, 18, 9, 822083583, dev/sober/gui/BlockPickerScreen.withAlpha(452984831, i13));
        i40 = dev/sober/gui/Theme.text(dev/sober/gui/Theme.label('Clear'));
        class_332.method_51439(this.field_22793, i40, i38 + o37 - this.field_22793.method_27525(i40) / 2, i31 + 5, dev/sober/gui/BlockPickerScreen.withAlpha(-1775634, i13), 0);
        o11.popMatrix();
        return;
    }
    
    private int paletteX(int int) {
            // stack=3 locals=4 len=29
        i2 = this.px + this.pw - 12;
        i3 = i2 - dev/sober/gui/BlockPickerScreen.PALETTE.length * 18 - 34;
        if (int >= 0) goto L34;
        goto L43;
          L34:
          L43:
        return i3 + 34 + int * 18;
    }
    
    private static int withAlpha(int int, int int2) {
            // stack=4 locals=3 len=20
        i2 = int >>> 24 * java/lang/Math.max(0, java/lang/Math.min(255, int2)) / 255;
        return i2 << 24 | int & 16777215;
    }
    
    private static int lerp(int int, int int2, float float) {
            // stack=4 locals=9 len=71
        i3 = int >> 16 & 255;
        i4 = int >> 8 & 255;
        i5 = int & 255;
        i6 = int2 >> 16 & 255;
        i7 = int2 >> 8 & 255;
        i8 = int2 & 255;
        return -16777216 | (int) (float) i3 + (float) i6 - i3 * float << 16 | (int) (float) i4 + (float) i7 - i4 * float << 8 | (int) (float) i5 + (float) i8 - i5 * float;
    }
    
     boolean method_25402(class_11909 class_11909, boolean boolean) {
            // stack=5 locals=21 len=431
        this.layout();
        d3 = class_11909.comp_4798();
        d5 = class_11909.comp_4799();
        i7 = this.py + 26;
        i8 = this.pw - 24 - 74;
        i9 = this.px + 12 + i8 + 6;
        if (Double.compare(d3, (double) i9) < 0) goto L121;
        if (Double.compare(d3, (double) i9 + 68) >= 0) goto L121;
        if (Double.compare(d5, (double) i7) < 0) goto L121;
        if (Double.compare(d5, (double) i7 + 18) >= 0) goto L121;
        if (this.onlySelected != 0) goto L103;
        goto L104;
          L103:
          L104:
        1.onlySelected = 0;
        this.scroll = 0.0f;
        this.filter();
        dev/sober/gui/UiSounds.click();
        return 1;
          L121:
        i10 = this.py + this.ph - 24;
        i11 = this.px + this.pw - 12 - 54;
        i12 = i11 - 56;
        if (Double.compare(d3, (double) i11) < 0) goto L205;
        if (Double.compare(d3, (double) i11 + 54) >= 0) goto L205;
        if (Double.compare(d5, (double) i10) < 0) goto L205;
        if (Double.compare(d5, (double) i10 + 18) >= 0) goto L205;
        this.method_25419();
        return 1;
          L205:
        if (Double.compare(d3, (double) i12) < 0) goto L266;
        if (Double.compare(d3, (double) i12 + 50) >= 0) goto L266;
        if (Double.compare(d5, (double) i10) < 0) goto L266;
        if (Double.compare(d5, (double) i10 + 18) >= 0) goto L266;
        this.setting.clear();
        this.focused = null;
        this.filter();
        dev/sober/gui/UiSounds.click();
        return 1;
          L266:
        i13 = this.py + this.ph - 54 + 4;
        if (this.focused == null) goto L445;
        if (this.setting.contains(this.focused) == 0) goto L445;
        if (Double.compare(d5, (double) i13 - 1) < 0) goto L445;
        if (Double.compare(d5, (double) i13 + 14 + 3) >= 0) goto L445;
        i14 = this.paletteX(1);
        if (Double.compare(d3, (double) i14) < 0) goto L371;
        if (Double.compare(d3, (double) i14 + 30) >= 0) goto L371;
        this.setting.setColor(this.focused, null);
        dev/sober/gui/UiSounds.click();
        return 1;
          L371:
        i15 = 0;
          L374:
        if (i15 >= dev/sober/gui/BlockPickerScreen.PALETTE.length) goto L445;
        i16 = this.paletteX(i15);
        if (Double.compare(d3, (double) i16 - 1) < 0) goto L439;
        if (Double.compare(d3, (double) i16 + 14 + 1) >= 0) goto L439;
        this.setting.setColor(this.focused, java/lang/Integer.valueOf(dev/sober/gui/BlockPickerScreen.PALETTE[i15]));
        dev/sober/gui/UiSounds.click();
        return 1;
          L439:
        i15 += 1;
        goto L374;
          L445:
        i14 = this.px + 12 + this.pw - 24 - this.columns * 22 / 2;
        i15 = this.py + 54;
        i16 = this.rows * 22;
        if (Double.compare(d5, (double) i15) < 0) goto L710;
        if (Double.compare(d5, (double) i15 + i16) >= 0) goto L710;
        if (Double.compare(d3, (double) i14) < 0) goto L710;
        if (Double.compare(d3, (double) i14 + this.columns * 22) >= 0) goto L710;
        i17 = (int) d3 - (double) i14 / 22.0;
        i18 = (int) d5 - (double) i15 + (double) this.shownScroll / 22.0;
        i19 = i18 * this.columns + i17;
        if (i19 < 0) goto L708;
        if (i19 >= this.shown.size()) goto L708;
        o20 = ((net/minecraft/class_2248) this.shown.get(i19));
        if (class_11909.method_74245() != 1) goto L654;
        if (this.setting.contains(o20) != 0) goto L642;
        this.setting.toggle(o20);
          L642:
        this.focused = o20;
        dev/sober/gui/UiSounds.click();
        goto L708;
          L654:
        this.setting.toggle(o20);
        if (this.setting.contains(o20) == 0) goto L681;
        goto L682;
          L681:
          L682:
        o20.focused = null;
        dev/sober/gui/UiSounds.toggle(this.setting.contains(o20));
        if (this.onlySelected == 0) goto L708;
        this.filter();
          L708:
        return 1;
          L710:
        if (Double.compare(d3, (double) this.px) < 0) goto L769;
        if (Double.compare(d3, (double) this.px + this.pw) > 0) goto L769;
        if (Double.compare(d5, (double) this.py) < 0) goto L769;
        if (Double.compare(d5, (double) this.py + this.ph) > 0) goto L769;
        return this.method_25402(class_11909, boolean);
          L769:
        this.method_25419();
        return 1;
    }
    
     boolean method_25401(double double, double double2, double double3, double double4) {
            // stack=6 locals=9 len=18
        this.scroll = java/lang/Math.max(0.0f, java/lang/Math.min(this.maxScroll(), this.scroll - (float) double4 * 22.0 * 2.0f));
        return 1;
    }
    
     boolean method_25404(class_11908 class_11908) {
            // stack=5 locals=3 len=49
        i2 = class_11908.comp_4795();
        if (i2 != 256) goto L41;
        if (this.search.isEmpty() != 0) goto L35;
        this.search = '';
        this.filter();
        goto L39;
          L35:
        this.method_25419();
          L39:
        return 1;
          L41:
        if (i2 != 259) goto L90;
        if (this.search.isEmpty() != 0) goto L90;
        this.search = this.search.substring(0, this.search.length() - 1);
        this.scroll = 0.0f;
        this.filter();
        return 1;
          L90:
        return this.method_25404(class_11908);
    }
    
     boolean method_25400(class_11905 class_11905) {
            // stack=3 locals=2 len=24
        if (class_11905.method_74227() == 0) goto L47;
        if (this.search.length() >= 32) goto L47;
        this.search = [lambda: makeConcatWithConstants(this.search, class_11905.method_74226())];
        this.scroll = 0.0f;
        this.filter();
        return 1;
          L47:
        return 1;
    }
    
     void method_25419() {
            // stack=2 locals=1 len=8
        dev/sober/SoberClient.CONFIG.save();
        this.field_22787.method_1507(this.parent);
        return;
    }
    
    private static /*syn*/ String lambda$new$0(class_2248 class_2248) {
            // stack=1 locals=1 len=4
        return class_2248.method_9518().getString();
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=60
        new prim array[0] = 15022416;
        new prim array[1] = 16747069;
        new prim array[2] = 16765514;
        new prim array[3] = 10215773;
        new prim array[4] = 4183707;
        new prim array[5] = 4186342;
        new prim array[6] = 5219327;
        new prim array[7] = 5793266;
        new prim array[8] = 10975743;
        new prim array[9] = 16740277;
        new prim array[10] = 16053496;
        new prim array[11] = 10133678;
        new prim array[12] = 11565642;
        new prim array[13] = 3158845;
        dev/sober/gui/BlockPickerScreen.PALETTE = new prim array;
        return;
    }
}
