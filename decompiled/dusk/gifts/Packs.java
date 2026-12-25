// === dusk/gifts/Packs   (dusk/gifts/Packs.class)
final class Packs extends java/lang/Object {
    private static final String[] names;
    private double soundAt;
    private final double[] tears;
    private int previous;
    private static final class_2960 glass;
    private static final class_2960[] box;
    private static final int[] color;
    private static final Packs pane;
    private static final class_2960[] lids;
    private static final class_2960[] open;
    private static class_437 owner;
    private static float left;
    private static float top;
    private static float right;
    private static float bottom;
    private final ArrayList scraps;
    private final Random random;
    
     void <init>() {
            // stack=3 locals=1 len=20
        super();
        16.tears = new prim array;
        this.previous = 1;
        new java/util/ArrayList();
        this.scraps = new java/util/ArrayList();
        new java/util/Random();
        this.random = new java/util/Random();
        return;
    }
    
    private static void sound(class_3414 class_3414, float float, float float2) {
            // stack=4 locals=3 len=9
        net/minecraft/class_310.method_1551().method_1483().method_4873(net/minecraft/class_1109.method_4757(class_3414, float, float2));
        return;
    }
    
    static void reset() {
            // stack=1 locals=0 len=3
        dusk/gifts/Packs.owner = null;
        return;
    }
    
    static boolean press(class_437 class_437, class_11909 class_11909) {
            // stack=4 locals=2 len=47
        if (class_437 != dusk/gifts/Packs.owner) goto L62;
        if (class_11909.method_74245() != 0) goto L62;
        if (Double.compare(class_11909.comp_4798(), (double) dusk/gifts/Packs.left) < 0) goto L62;
        if (Double.compare(class_11909.comp_4798(), (double) dusk/gifts/Packs.right) >= 0) goto L62;
        if (Double.compare(class_11909.comp_4799(), (double) dusk/gifts/Packs.top) < 0) goto L62;
        if (Double.compare(class_11909.comp_4799(), (double) dusk/gifts/Packs.bottom) < 0) goto L64;
          L62:
        return 0;
          L64:
        if (dusk/gifts/PackLoot.reel.phase == 1) goto L84;
        if (dusk/gifts/PackLoot.reel.phase != 2) goto L86;
          L84:
        return 0;
          L86:
        dusk/gifts/PackLoot.reel.spin(dusk/gifts/Packs.clock());
        return 1;
    }
    
    private static double clock() {
            // stack=4 locals=0 len=5
        return (double) java/lang/System.nanoTime() * 1e-09;
    }
    
    private static boolean in(double double, double double2, int int, int int2, int int3, int int4) {
            // stack=4 locals=8 len=28
        if (Double.compare(double, (double) int) < 0) goto L42;
        if (Double.compare(double, (double) int + int3) >= 0) goto L42;
        if (Double.compare(double2, (double) int2) < 0) goto L42;
        if (Double.compare(double2, (double) int2 + int4) >= 0) goto L42;
        goto L43;
          L42:
          L43:
        return 0;
    }
    
    private static void label(class_332 class_332, String s, int int, int int2, int int3) {
            // stack=5 locals=5 len=7
        dev/sober/gui/MenuFace.centered(class_332, s, int, int2, int3);
        return;
    }
    
    private static void card(class_332 class_332, int int, int int2, int int3, int int4, boolean boolean) {
            // stack=14 locals=13 len=136
        if (int4 <= 25) goto L60;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) int, (float) int2);
        class_332.method_51448().scale((float) int3 / 240.0, 1.0f);
        dusk/cord/LobbyGlass.lens(class_332, 0, 0, 240, int4);
        class_332.method_51448().popMatrix();
          L60:
        i6 = java/lang/Math.min(9, int4 / 2);
        i7 = 0;
          L74:
        if (i7 >= 3) goto L256;
        i8 = 0;
          L83:
        if (i8 >= 3) goto L250;
        if (i8 != 0) goto L98;
        goto L113;
          L98:
        if (i8 != 1) goto L109;
        goto L113;
          L109:
          L113:
        i9 = int3 - i6;
        if (i7 != 0) goto L124;
        goto L140;
          L124:
        if (i7 != 1) goto L135;
        goto L140;
          L135:
          L140:
        i10 = int4 - i6;
        if (i8 != 1) goto L157;
        goto L159;
          L157:
          L159:
        i11 = i6;
        if (i7 != 1) goto L177;
        goto L179;
          L177:
          L179:
        i12 = i6;
        if (i11 <= 0) goto L244;
        if (i12 <= 0) goto L244;
        if (boolean == 0) goto L239;
        goto L241;
          L239:
          L241:
        net/minecraft/class_10799.field_56883.method_25293(dusk/gifts/Packs.glass, int + i9, int2 + i10, (float) i8 * 40.0, (float) i7 * 40.0, i11, i12, 40, 40, 120, 120, 1, -813135736);
          L244:
        i8 += 1;
        goto L83;
          L250:
        i7 += 1;
        goto L74;
          L256:
        return;
    }
    
    private static void chip(class_332 class_332, String s, int int, int int2, int int3, boolean boolean) {
            // stack=6 locals=6 len=24
        dusk/gifts/Packs.card(class_332, int, int2, int3, 19, boolean);
        if (boolean == 0) goto L33;
        goto L35;
          L33:
          L35:
        dusk/gifts/Packs.label(s, int + int3 / 2, int2 + 6, 1, -2171170);
        return;
    }
    
    private void spray(double double, float float, float float2, int int, int int2) {
            // stack=11 locals=8 len=35
        i7 = 0;
          L3:
        if (i7 >= int) goto L72;
        if (i7 % 5 != 0) goto L57;
        goto L59;
          L57:
          L59:
        double = new dusk/gifts/Packs$Scrap(float, float2, this.random.nextFloat(-100.0, 100.0), this.random.nextFloat(-148.0, -32.0), -10121, int2);
        i7 += 1;
        goto L3;
          L72:
        return;
    }
    
    private void particles(class_332 class_332, double double) {
            // stack=6 locals=7 len=82
        this.scraps.removeIf([lambda: test(double)]);
        o4 = this.scraps.iterator();
          L23:
        if (o4.hasNext() == 0) goto L166;
        o5 = ((dusk/gifts/Packs$Scrap) o4.next());
        f6 = (float) double - o5.time;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(o5.x + o5.vx * f6, o5.y + o5.vy * f6 + 180.0 * f6 * f6);
        class_332.method_51448().rotate(f6 * 12.0 + o5.vx);
        class_332.method_25294(-2, 1, 3, 2, o5.tint);
        class_332.method_25294(-2, 1, 2, 0, 2013265919);
        class_332.method_51448().popMatrix();
        goto L23;
          L166:
        return;
    }
    
    private void prize(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=14 locals=9 len=50
        if (dusk/gifts/Reel.foil(int) == 0) goto L13;
        goto L16;
          L13:
          L16:
        i7 = 2048;
        if (i7 != 128) goto L32;
        goto L35;
          L32:
          L35:
        i8 = 1024;
        class_332.method_25294(int2 - 1, int3 - 1, int2 + int4 + 1, int3 + int5 + 1, 1);
        class_332.method_25293(net/minecraft/class_10799.field_56883, dusk/gifts/PackLoot.tex(int), int2, int3, 0.0f, 0.0f, int4, int5, i7, i8, i7, i8, 1);
        return;
    }
    
    private void present(class_332 class_332, int int, float float, float float2, float float3, int int2) {
            // stack=11 locals=14 len=342
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(float, float2);
        class_332.method_51448().scale(float3 / 96.0, float3 / 96.0);
        if (int2 != 0) goto L214;
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.box[int], -48, -48, 0.0f, 0.0f, 96, 96, 96, 96);
        d7 = dusk/gifts/Packs.clock() * 2.9 + (double) int * 2;
        i9 = 0;
          L87:
        if (i9 >= 3) goto L211;
        if (i9 != 0) goto L103;
        goto L115;
          L103:
        if (i9 != 1) goto L114;
        goto L115;
          L114:
          L115:
        i10 = 0;
        if (i9 != 2) goto L128;
        goto L130;
          L128:
          L130:
        i11 = 9;
        i12 = (int) 3.7 * java/lang/Math.max(0.0, java/lang/Math.sin(d7 + (double) i9 * 2));
        if (i12 <= 0) goto L205;
        class_332.method_25294(i10 - i12, i11, i10 + i12 + 1, i11 + 1, 1);
        class_332.method_25294(i10, i11 - i12, i10 + 1, i11 + i12 + 1, 1);
          L205:
        i9 += 1;
        goto L87;
          L211:
        goto L622;
          L214:
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.open[int], -48, -48, 0.0f, 0.0f, 96, 96, 96, 96);
        d7 = 0;
          L243:
        if (d7 >= 16) goto L622;
        i8 = d7 * 6 - 48;
        if (int2 & 1 << d7 != 0) goto L305;
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.box[int], i8, -48, (float) d7 * 6.0, 0.0f, 6, 96, 96, 96);
        goto L616;
          L305:
        if (d7 <= 0) goto L616;
        if (d7 >= 15) goto L616;
        i9 = 13 + d7 * 7 % 12;
        i10 = (float) dusk/gifts/Packs.clock() - this.tears[d7] / 0.19;
        if (Float.compare(i10, 0.0f) < 0) goto L514;
        if (Float.compare(i10, 1.0f) >= 0) goto L514;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate((float) i8 + 3.0, -9.0);
        if (d7 >= 8) goto L403;
        goto L404;
          L403:
          L404:
        1.translate((float) 1 * i10 * 13.0, (-i10) * 18.0);
        if (d7 >= 8) goto L438;
        goto L439;
          L438:
          L439:
        1.rotate((float) 1 * i10 * 0.699999988079071);
        class_332.method_51448().scale(1.0f - i10 * 0.7799999713897705, 1.0f - i10);
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.box[int], -3, -39, (float) i8 + 48.0, 0.0f, 6, i9 + 48, 96, 96);
        class_332.method_51448().popMatrix();
          L514:
        i11 = 0;
          L517:
        if (i11 >= 3) goto L616;
        i12 = i8 + i11 * 2;
        if (i11 != 1) goto L545;
        goto L546;
          L545:
          L546:
        i13 = -2 + 1;
        class_332.method_25294(i12, i13, i12 + 2, i13 + 3, -4129);
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.box[int], i12, i13 + 3, (float) i12 + 48.0, (float) i13 + 51.0, 2, 45 - i13, 96, 96);
        i11 += 1;
        goto L517;
          L616:
        d7 += 1;
        goto L243;
          L622:
        class_332.method_51448().popMatrix();
        return;
    }
    
    static void draw(class_437 class_437, class_332 class_332, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=6 locals=12 len=128
        if (int3 <= 0) goto L10;
        if (int4 > 0) goto L11;
          L10:
        return;
          L11:
        f8 = java/lang/Math.min((float) int3 / 330.0, (float) int4 / 180.0);
        f9 = (float) int + (float) int3 * 0.5;
        f10 = (float) int2 + (float) int4 * 0.5;
        class_332.method_44379(int, int2, int + int3, int2 + int4);
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(f9, f10);
        class_332.method_51448().scale(f8, f8);
        class_332.method_51448().translate(-165.0, -90.0);
        o11 = class_332.method_51448();
        dusk/gifts/Packs.left = o11.m20() + 110.0 * o11.m00();
        dusk/gifts/Packs.right = o11.m20() + 220.0 * o11.m00();
        dusk/gifts/Packs.top = o11.m21() + 153.0 * o11.m11();
        dusk/gifts/Packs.bottom = o11.m21() + 172.0 * o11.m11();
        dusk/gifts/Packs.owner = class_437;
        dusk/gifts/Packs.pane.paint(class_332, (double) (float) int5 - f9 / f8 + 165.0, (double) (float) int6 - f10 / f8 + 90.0);
        class_332.method_51448().popMatrix();
        class_332.method_44380();
        return;
    }
    
    private void paint(class_332 class_332, double double, double double2) {
            // stack=13 locals=25 len=709
        d6 = dusk/gifts/Packs.clock();
        d8 = dusk/gifts/PackLoot.reel.offset(d6);
        i10 = dusk/gifts/PackLoot.reel.stop % 3;
        dusk/gifts/Packs.card(class_332, 1, 1, 328, 178, 0);
        if (this.previous == dusk/gifts/PackLoot.reel.phase) goto L83;
        if (dusk/gifts/PackLoot.reel.phase != 2) goto L73;
        dusk/gifts/Packs.sound(net/minecraft/class_3417.field_26980, 1.25, 0.44999998807907104);
          L73:
        this.previous = dusk/gifts/PackLoot.reel.phase;
          L83:
        if (dusk/gifts/PackLoot.reel.phase != 2) goto L322;
        i11 = dusk/gifts/PackLoot.reel.wrap.torn;
        i12 = dusk/gifts/PackLoot.reel.tear(d6, double - 165.0 * 0.89, double2 - 82.0 * 0.89);
        if (i12 <= 0) goto L251;
        i13 = 0;
          L141:
        if (i13 >= 16) goto L183;
        if (i11 ^ dusk/gifts/PackLoot.reel.wrap.torn & 1 << i13 == 0) goto L177;
        this.tears[i13] = d6;
          L177:
        i13 += 1;
        goto L141;
          L183:
        this.spray(d6, (float) double, (float) double2, i12 * 5, dusk/gifts/Packs.color[i10]);
        if (Double.compare(d6, this.soundAt) <= 0) goto L251;
        dusk/gifts/Packs.sound(net/minecraft/class_3417.field_14983, 1.149999976158142 + (float) dusk/gifts/PackLoot.reel.wrap.progress() * 0.03999999910593033, 0.3199999928474426);
        this.soundAt = d6 + 0.085;
          L251:
        if (dusk/gifts/PackLoot.reel.phase != 3) goto L322;
        this.spray(d6, 165.0, 88.0, 54, dusk/gifts/Packs.color[i10]);
        this.spray(d6, 165.0, 80.0, 17, -5458);
        dusk/gifts/Packs.sound(net/minecraft/class_3417.field_34375, 1.2999999523162842, 0.6000000238418579);
        dusk/gifts/Packs.sound(net/minecraft/class_3417.field_14627, 1.5499999523162842, 0.3799999952316284);
          L322:
        i11 = d6 - dusk/gifts/PackLoot.reel.start;
        if (dusk/gifts/PackLoot.reel.phase != 3) goto L357;
        goto L360;
          L357:
          L360:
        dusk/gifts/Packs.label(dusk/gifts/Packs.names[dusk/gifts/PackLoot.reel.won], 'Packs', 165, 10, 1);
        class_332.method_44379(6, 21, 324, 134);
        if (dusk/gifts/PackLoot.reel.phase >= 3) goto L884;
        if (dusk/gifts/PackLoot.reel.phase != 2) goto L427;
        goto L428;
          L427:
          L428:
        i13 = 0.0f;
        i14 = (int) java/lang/Math.floor(d8) - 3;
          L440:
        if (i14 > (int) java/lang/Math.floor(d8) + 3) goto L779;
        d15 = (double) i14 - d8;
        d17 = java/lang/Math.abs(d15);
        if (Double.compare(d17, 3.1) <= 0) goto L480;
        goto L773;
          L480:
        if (Float.compare(i13, 0.0f) <= 0) goto L502;
        if (i14 != dusk/gifts/PackLoot.reel.stop) goto L502;
        goto L503;
          L502:
          L503:
        i19 = 0;
        f20 = 165.0 + (float) d15 * 65.0 + i13 * 34.0;
        f21 = 79.0 + (float) java/lang/Math.sin(2.7 * d6 + (double) i14) * 2.0 * (double) 1.0f - i13 + 3.0 * i13;
        if (i19 == 0) goto L593;
        goto L595;
          L593:
          L595:
        f22 = 27 + (float) -16 * i13;
        d23 = d6 - dusk/gifts/PackLoot.reel.lastTear;
        if (i19 == 0) goto L647;
        f20 = f20 + 5.0 * (float) java/lang/Math.sin(95.0 * d23) * java/lang/Math.exp(-13.0 * d23);
          L647:
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(f20, f21);
        if (i19 == 0) goto L725;
        goto L726;
          L725:
          L726:
        0.07 * java/lang/Math.sin(d6 * 3.0 + (double) i14) * (double) 1.0f - i13.rotate((float) 0.15 * java/lang/Math.sin(90.0 * d23) * java/lang/Math.exp(-12.0 * d23) + 0.0);
        if (i19 == 0) goto L761;
        goto L762;
          L761:
          L762:
        class_332.present(java/lang/Math.floorMod(i14, 3), 0.0f, 0.0f, f22, dusk/gifts/PackLoot.reel.wrap.torn, 0);
        class_332.method_51448().popMatrix();
          L773:
        i14 += 1;
        goto L440;
          L779:
        if (dusk/gifts/PackLoot.reel.phase >= 2) goto L881;
        i14 = 0;
          L792:
        if (i14 >= 6) goto L834;
        class_332.method_25294(159 + i14, 25 + i14, 172 - i14, 26 + i14, -328966);
        i14 += 1;
        goto L792;
          L834:
        i14 = 0;
          L837:
        if (i14 >= 6) goto L881;
        class_332.method_25294(159 + i14, 131 - i14, 172 - i14, 132 - i14, -328966);
        i14 += 1;
        goto L837;
          L881:
        goto L1297;
          L884:
        i13 = (float) 1.0 - java/lang/Math.pow(1.0 - java/lang/Math.min(1.0, i11 / 0.68), 3.0);
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(165.0, 82.0 + 12.0 * i13);
        i14 = 1.0800000429153442 - 0.25999999046325684 * i13;
        class_332.method_51448().scale(i14, i14);
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.open[i10], -48, -48, 0.0f, 0.0f, 96, 96, 96, 96);
        class_332.method_51448().popMatrix();
        if (Double.compare(i11, 0.8) >= 0) goto L1126;
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(165.0 - 124.0 * i13, 82.0 - (float) 40.0 * java/lang/Math.sin(i11 * 5.0));
        class_332.method_51448().rotate((float) (-i11) * 6.0);
        d15 = (float) 1.08 * 1.0 - i11 / 0.8;
        class_332.method_51448().scale(d15, d15);
        class_332.method_25290(net/minecraft/class_10799.field_56883, dusk/gifts/Packs.lids[i10], -48, -48, 0.0f, 0.0f, 96, 96, 96, 96);
        class_332.method_51448().popMatrix();
          L1126:
        class_332.method_51448().pushMatrix();
        class_332.method_51448().translate(165.0, 90.0 - 37.0 * i13 + (float) java/lang/Math.sin(i11 * 3.0) * 2.0f);
        d15 = i13 + 0.11999999731779099 * (float) java/lang/Math.sin(10.0 * i11) * (float) java/lang/Math.exp(-2.0 * i11);
        class_332.method_51448().scale(d15, d15);
        if (dusk/gifts/Reel.foil(dusk/gifts/PackLoot.reel.won) == 0) goto L1270;
        class_332.method_51448().rotate(0.7853999733924866 + 0.07000000029802322 * (float) java/lang/Math.sin(i11 * 2.0));
        this.prize(class_332, dusk/gifts/PackLoot.reel.won, -18, -18, 36, 36);
        goto L1289;
          L1270:
        this.prize(class_332, dusk/gifts/PackLoot.reel.won, -49, -24, 98, 48);
          L1289:
        class_332.method_51448().popMatrix();
          L1297:
        this.particles(class_332, d6);
        class_332.method_44380();
        switch (dusk/gifts/PackLoot.reel.phase) {
          // (switch bodies unparsed)
        }
          L1340:
        goto L1379;
          L1346:
        goto L1379;
          L1352:
        goto L1379;
          L1358:
        if (dusk/gifts/Reel.foil(dusk/gifts/PackLoot.reel.won) == 0) goto L1376;
        goto L1379;
          L1376:
          L1379:
        dusk/gifts/Packs.label('Saved to Custom Glint', 'Saved to Custom Sky', 165, 138, 1);
        if (dusk/gifts/PackLoot.reel.phase != 2) goto L1451;
        class_332.method_25294(110, 160, 220, 163, 1358954495);
        class_332.method_25294(110, 160, 110 + dusk/gifts/PackLoot.reel.wrap.progress() * 110 / 14, 163, 1);
        goto L1506;
          L1451:
        if (dusk/gifts/PackLoot.reel.phase == 1) goto L1506;
        if (dusk/gifts/PackLoot.reel.phase != 3) goto L1478;
        goto L1481;
          L1478:
          L1481:
        dusk/gifts/Packs.chip('Spin again', 'Spin', 110, 153, 110, dusk/gifts/Packs.in(double, double2, 110, 153, 110, 19));
          L1506:
        return;
    }
    
    private static /*syn*/ boolean lambda$particles$0(double double, Packs$Scrap packsScrap) {
            // stack=4 locals=3 len=11
        if (Double.compare(double - packsScrap.time, 0.8) <= 0) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    static void <clinit>() {
            // stack=4 locals=1 len=70
        dusk/gifts/Packs.names = dusk/gifts/PackLoot.names;
        dusk/gifts/Packs.glass = net/minecraft/class_2960.method_60655('sobercord', 'textures/toys/dark.png');
        /* new net/minecraft/class_2960[] */
        dusk/gifts/Packs.box = new array;
        i0 = 0;
          L27:
        if (i0 >= 3) goto L55;
        dusk/gifts/Packs.box[i0] = net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(i0)]);
        i0 += 1;
        goto L27;
          L55:
        new prim array[0] = -48056;
        new prim array[1] = -6497482;
        new prim array[2] = -11297793;
        dusk/gifts/Packs.color = new prim array;
        new dusk/gifts/Packs();
        dusk/gifts/Packs.pane = new dusk/gifts/Packs();
        /* new net/minecraft/class_2960[] */
        dusk/gifts/Packs.lids = new array;
        /* new net/minecraft/class_2960[] */
        dusk/gifts/Packs.open = new array;
        i0 = 0;
          L105:
        if (i0 >= 3) goto L150;
        dusk/gifts/Packs.lids[i0] = net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(i0)]);
        dusk/gifts/Packs.open[i0] = net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(i0)]);
        i0 += 1;
        goto L105;
          L150:
        return;
    }
}
