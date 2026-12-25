// === dev/sober/gui/SkinTab   (dev/sober/gui/SkinTab.class)
final class SkinTab extends java/lang/Object {
    private final ArrayList hits;
    private String draft;
    private int mode;
    private int mx;
    private int my;
    private double last;
    private boolean turning;
    private float yaw;
    private static final int TEXT;
    private static final int MUTED;
    private static final class_2960 PANE;
    private static final class_2960 DARK;
    private static final class_2960 LIGHT;
    
     void <init>() {
            // stack=3 locals=1 len=14
        super();
        new java/util/ArrayList();
        this.hits = new java/util/ArrayList();
        this.mode = 1;
        this.yaw = -22.0;
        return;
    }
    
     void reset() {
            // stack=2 locals=1 len=13
        this.draft = null;
        this.turning = 0;
        this.hits.clear();
        this.yaw = -22.0;
        return;
    }
    
     boolean searching() {
            // stack=1 locals=1 len=7
        if (this.draft == null) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
    private void card(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=14 locals=15 len=139
        if (int4 <= 35) goto L17;
        dusk/cord/LobbyGlass.lens(class_332, int, int2, int3, int4);
          L17:
        o7 = dev/sober/gui/SkinTab.PANE;
        if (int5 == -401269455) goto L50;
        if (int5 == -720101064) goto L50;
        if (int5 == -348961186) goto L50;
        if (int5 != -383766454) goto L65;
          L50:
        o7 = dev/sober/gui/SkinTab.DARK;
        int5 = int5 & -16777216 | 16777215;
          L65:
        if (int4 <= 35) goto L88;
        goto L90;
          L88:
          L90:
        i8 = java/lang/Math.min(11, 6);
        i9 = 0;
          L98:
        if (i9 >= 3) goto L275;
        i10 = 0;
          L107:
        if (i10 >= 3) goto L269;
        if (i10 != 0) goto L122;
        goto L138;
          L122:
        if (i10 != 1) goto L133;
        goto L138;
          L133:
          L138:
        i11 = int3 - i8;
        if (i9 != 0) goto L149;
        goto L165;
          L149:
        if (i9 != 1) goto L160;
        goto L165;
          L160:
          L165:
        i12 = int4 - i8;
        if (i10 != 1) goto L183;
        goto L185;
          L183:
          L185:
        i13 = i8;
        if (i9 != 1) goto L203;
        goto L205;
          L203:
          L205:
        i14 = i8;
        if (i13 <= 0) goto L263;
        if (i14 > 0) goto L220;
        goto L263;
          L220:
        class_332.method_25293(net/minecraft/class_10799.field_56883, o7, int + i11, int2 + i12, (float) i10 * 40.0, (float) i9 * 40.0, i13, i14, 40, 40, 120, 120, int5);
          L263:
        i10 += 1;
        goto L107;
          L269:
        i9 += 1;
        goto L98;
          L275:
        return;
    }
    
    private void text(class_332 class_332, String s, int int, int int2, int int3, int int4, boolean boolean) {
            // stack=7 locals=8 len=9
        dev/sober/gui/MenuFace.skin(class_332, s, int, int2, int3, int4, boolean);
        return;
    }
    
    private void button(class_332 class_332, int int, int int2, int int3, int int4, int int5, String s, boolean boolean) {
            // stack=11 locals=10 len=61
        new dev/sober/gui/SkinTab$Hit(int, int2, int3, int4, int5);
        o9 = new dev/sober/gui/SkinTab$Hit(int, int2, int3, int4, int5);
        this.hits.add(o9);
        if (boolean == 0) goto L45;
        goto L70;
          L45:
        if (o9.has((double) this.mx, (double) this.my) == 0) goto L68;
        goto L70;
          L68:
          L70:
        int2.card(int3, int4, int5, 1, -2130706433, -348961186);
        if (boolean == 0) goto L104;
        goto L105;
          L104:
          L105:
        class_332.text(s, int2 + 2, int3 + int5 - 8 / 2, int4 - 4, -15724528, 1, 1);
        return;
    }
    
     void render(class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6, float float, float float2, float float3) {
            // stack=14 locals=24 len=524
        this.hits.clear();
        this.mx = int5;
        this.my = int6;
        if (int3 < 210) goto L42;
        if (int4 < 125) goto L42;
        if (Float.compare(float, 0.05000000074505806) >= 0) goto L43;
          L42:
        return;
          L43:
        i11 = int + 7;
        i12 = int2 + 5;
        i13 = java/lang/Math.min(130, int3 * 36 / 100);
        i14 = i11 + i13 + 5;
        i15 = int3 - i13 - 19;
        i16 = int2 + int4 - 24;
        i17 = i16 - 21;
        i18 = i17 - i12 - 3;
        this.card(class_332, i11, i12, i13, i16 - i12 - 3, -401269455);
        this.text(class_332, '3D SKINS', i11 + 7, i12 + 6, i13 - 12, -1118482, 0);
        i19 = i16 - i12 - 24 / dusk/toys/Wardrobe.names.length;
        i20 = 0;
          L177:
        if (i20 >= dusk/toys/Wardrobe.names.length) goto L393;
        i21 = i12 + 18 + i20 * i19;
        new dev/sober/gui/SkinTab$Hit(100 + i20, i11 + 3, i21, i13 - 6, i19 - 1);
        o22 = new dev/sober/gui/SkinTab$Hit(100 + i20, i11 + 3, i21, i13 - 6, i19 - 1);
        this.hits.add(o22);
        if (i20 == dusk/toys/Wardrobe.selected) goto L264;
        if (o22.has((double) this.mx, (double) this.my) == 0) goto L299;
          L264:
        if (i20 != dusk/toys/Wardrobe.selected) goto L294;
        goto L296;
          L294:
          L296:
        class_332.card(i11 + 3, i21, i13 - 6, i19 - 1, 1493172223, 1073741823);
          L299:
        i23 = i21 + i19 - 1 / 2;
        if (i20 != dusk/toys/Wardrobe.selected) goto L344;
        goto L346;
          L344:
          L346:
        class_332.text(dusk/toys/Wardrobe.names[i20], i11 + 9, i23 - 4, i13 - 21, 1, -1118482, 0);
        if (i20 != dusk/toys/Wardrobe.worn) goto L387;
        class_332.method_25294(i11 + i13 - 9, i23 - 2, i11 + i13 - 6, i23 + 2, 1);
          L387:
        i20 += 1;
        goto L177;
          L393:
        this.card(class_332, i14, i12, i15, i18, -720101064);
        class_332.method_25293(net/minecraft/class_10799.field_56883, dev/sober/gui/SkinTab.LIGHT, i14 + 2, i12 + 2, 0.0f, 0.0f, i15 - 4, i18 - 4, 128, 128, 128, 128, 1174405119);
        this.text(class_332, dusk/toys/Wardrobe.titles[dusk/toys/Wardrobe.selected], i14 + 9, i12 + 6, i15 - 19, 1, 0);
        if (i15 < 180) goto L512;
        this.text(class_332, 'Drag to turn', i14 + i15 - 79, i12 + 6, 74, -1118482, 1);
          L512:
        new dev/sober/gui/SkinTab$Hit(16, i14, i12 + 15, i15, i18 - 15);
        this.hits.add(new dev/sober/gui/SkinTab$Hit(16, i14, i12 + 15, i15, i18 - 15));
        dusk/toys/ToyRenderer.preview(class_332, i14 + 1, i12 + 13, i15 - 2, i18 - 14, dusk/toys/Wardrobe.selected, this.yaw, this.mode);
        this.button(class_332, 14, i14 + 4, i12 + i18 / 2 - 8, 16, 17, '<', 0);
        this.button(class_332, 15, i14 + i15 - 20, i12 + i18 / 2 - 8, 16, 17, '>', 0);
        i20 = i15 - 4 / 3;
        if (this.mode != 0) goto L669;
        goto L670;
          L669:
          L670:
        class_332.button(6, i14, i17, i20, 18, 'Idle', 1, 0);
        if (this.mode != 1) goto L704;
        goto L705;
          L704:
          L705:
        class_332.button(7, i14 + i20 + 2, i17, i20, 18, 'Walk', 1, 0);
        if (this.mode != 2) goto L748;
        goto L749;
          L748:
          L749:
        class_332.button(8, i14 + i20 * 2 + 4, i17, i15 - i20 * 2 - 4, 18, 'Jump', 1, 0);
        if (this.draft != null) goto L776;
        goto L785;
          L776:
          L785:
        if (this.draft == null) goto L796;
        goto L797;
          L796:
          L797:
        9.button(i11, i16, i13, 19, 'Rename', [lambda: makeConcatWithConstants(this.draft)], 1, 0);
        this.button(class_332, 10, i14, i16, 16, 19, '-', 0);
        this.card(class_332, i14 + 16, i16, 30, 19, -383766454);
        this.text(class_332, [lambda: makeConcatWithConstants(dusk/toys/Wardrobe.sizes[dusk/toys/Wardrobe.selected])], i14 + 16, i16 + 5, 30, 1, 1);
        this.button(class_332, 11, i14 + 46, i16, 16, 19, '+', 0);
        if (dusk/toys/Wardrobe.worn != dusk/toys/Wardrobe.selected) goto L919;
        goto L921;
          L919:
          L921:
        if (dusk/toys/Wardrobe.worn != dusk/toys/Wardrobe.selected) goto L934;
        goto L935;
          L934:
          L935:
        12.button(i14 + 65, i16, i15 - 65, 19, 'On', 'Off', 1, 0);
        return;
    }
    
    private void commit() {
            // stack=4 locals=1 len=23
        if (this.draft != null) goto L8;
        return;
          L8:
        if (this.draft.isBlank() == 0) goto L34;
        goto L41;
          L34:
          L41:
        dusk/toys/Wardrobe.selected[dusk/toys/Wardrobe.titles[dusk/toys/Wardrobe.selected]] = this.draft.strip();
        this.draft = null;
        dusk/toys/Wardrobe.save();
        return;
    }
    
     boolean click(double double, double double2, int int) {
            // stack=5 locals=9 len=114
        if (int == 0) goto L7;
        return 0;
          L7:
        this.turning = 0;
        i6 = this.hits.size() - 1;
          L23:
        if (i6 < 0) goto L243;
        o7 = ((dev/sober/gui/SkinTab$Hit) this.hits.get(i6));
        if (o7.has(double, double2) != 0) goto L55;
        goto L237;
          L55:
        i8 = o7.id;
        if (i8 != 9) goto L92;
        if (this.draft != null) goto L86;
        this.draft = '';
        goto L90;
          L86:
        this.commit();
          L90:
        return 1;
          L92:
        this.commit();
        if (i8 < 100) goto L117;
        dusk/toys/Wardrobe.selected = i8 - 100;
        dusk/toys/Wardrobe.save();
        goto L235;
          L117:
        if (i8 >= 9) goto L136;
        this.mode = i8 - 6;
        goto L235;
          L136:
        if (i8 == 10) goto L150;
        if (i8 != 11) goto L170;
          L150:
        if (i8 != 10) goto L163;
        goto L164;
          L163:
          L164:
        -5.size(5);
        goto L235;
          L170:
        if (i8 != 12) goto L183;
        dusk/toys/Wardrobe.toggle();
        goto L235;
          L183:
        if (i8 == 14) goto L197;
        if (i8 != 15) goto L225;
          L197:
        if (i8 != 14) goto L215;
        goto L218;
          L215:
          L218:
        this.yaw.yaw = -30.0 + 30.0;
        goto L235;
          L225:
        this.turning = 1;
        this.last = double;
          L235:
        return 1;
          L237:
        i6 += 255;
        goto L23;
          L243:
        return 0;
    }
    
     boolean drag(double double) {
            // stack=6 locals=3 len=22
        if (this.turning != 0) goto L9;
        return 0;
          L9:
        this.yaw = this.yaw + (float) double - this.last * 1.7000000476837158;
        this.last = double;
        return 1;
    }
    
     boolean release() {
            // stack=2 locals=2 len=8
        i1 = this.turning;
        this.turning = 0;
        return i1;
    }
    
    private void size(int int) {
            // stack=6 locals=2 len=14
        dusk/toys/Wardrobe.sizes[dusk/toys/Wardrobe.selected] = java/lang/Math.clamp((long) dusk/toys/Wardrobe.sizes[dusk/toys/Wardrobe.selected] + int, 50, 150);
        dusk/toys/Wardrobe.save();
        return;
    }
    
     void scroll(double double) {
            // stack=5 locals=3 len=17
        if (Double.compare(double, 0.0) == 0) goto L29;
        if (this.draft != null) goto L29;
        if (Double.compare(double, 0.0) <= 0) goto L24;
        goto L26;
          L24:
          L26:
        5.size(-5);
          L29:
        return;
    }
    
     boolean key(int int) {
            // stack=6 locals=2 len=43
        if (this.draft != null) goto L9;
        return 0;
          L9:
        if (int != 256) goto L24;
        this.draft = null;
        goto L89;
          L24:
        if (int == 257) goto L38;
        if (int != 335) goto L45;
          L38:
        this.commit();
        goto L89;
          L45:
        if (int != 259) goto L89;
        if (this.draft.isEmpty() != 0) goto L89;
        this.draft = this.draft.substring(0, this.draft.offsetByCodePoints(this.draft.length(), 1));
          L89:
        return 1;
    }
    
     void typed(String s) {
            // stack=4 locals=2 len=32
        if (this.draft == null) goto L76;
        if (s.isEmpty() != 0) goto L76;
        if (s.codePoints().allMatch([lambda: test()]) == 0) goto L76;
        if ([lambda: makeConcatWithConstants(this.draft, s)].codePointCount(0, this.draft.length() + s.length()) > 18) goto L76;
        this.draft = [lambda: makeConcatWithConstants(this.draft, s)];
          L76:
        return;
    }
    
    private static /*syn*/ boolean lambda$typed$0(int int) {
            // stack=2 locals=1 len=10
        if (int == 167) goto L18;
        if (java/lang/Character.isISOControl(int) != 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=13
        dev/sober/gui/SkinTab.PANE = net/minecraft/class_2960.method_60655('sobercord', 'textures/toys/glass.png');
        dev/sober/gui/SkinTab.DARK = net/minecraft/class_2960.method_60655('sobercord', 'textures/toys/dark.png');
        dev/sober/gui/SkinTab.LIGHT = net/minecraft/class_2960.method_60655('sobercord', 'textures/toys/light.png');
        return;
    }
}
