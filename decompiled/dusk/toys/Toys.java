// === dusk/toys/Toys   (dusk/toys/Toys.class)
final class Toys extends java/lang/Object {
    private static final int INK;
    private static final int CREAM;
    private static final int GOLD;
    private static final int RED;
    private static final int ICE;
    private static final int[] MAIN;
    private static final int[] TRIM;
    private static final int[] ACCENT;
    private static final int[] SIDES;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static float sin(float float) {
            // stack=2 locals=1 len=5
        return (float) java/lang/Math.sin((double) float);
    }
    
    static void draw(Toys$Mesh toysMesh, int int, float float, float float2, float float3, float float4) {
            // stack=11 locals=18 len=854
        if (int < 6) goto L28;
        if (int != 7) goto L17;
        goto L18;
          L17:
          L18:
        dusk/toys/Toys.holiday(1, 0, float, float2, float3, float4);
        return;
          L28:
        i6 = dusk/toys/Toys.MAIN[int];
        i7 = dusk/toys/Toys.TRIM[int];
        i8 = dusk/toys/Toys.ACCENT[int];
        f9 = dusk/toys/Toys.sin(float2) * float3 * 1.0f - float4;
        f10 = dusk/toys/Toys.sin(float * 2.700000047683716 + (float) int);
        if (int != 3) goto L87;
        goto L109;
          L87:
        if (int != 4) goto L97;
        goto L109;
          L97:
        if (int != 5) goto L107;
        goto L109;
          L107:
          L109:
        f11 = 0.9599999785423279 * 0.7799999713897705;
        f12 = (float) 8.0 * java/lang/Math.cos((double) f11) + 4.56 * java/lang/Math.abs(java/lang/Math.sin((double) f11)) - 8.0 * 1.0f - float4 + float4 * 1.3600000143051147;
        toysMesh.pivot(0.0f, f12, 0.0f, 0.0f, 0.0f, 0.0f);
        o13 = dusk/toys/Toys.SIDES;
        i14 = o13.length;
        i15 = 0;
          L180:
        if (i15 >= i14) goto L336;
        i16 = o13[i15];
        if (i16 != 1) goto L221;
        goto L223;
          L221:
          L223:
        (float) i16 * 2.8499999046325684.pivot(8.0, 0.0f, (float) i16 * f11, -0.8600000143051147 + 0.47999998927116394 * float4, 0.0f, (float) i16 * float4 * 0.18000000715255737);
        if (int != 0) goto L262;
        goto L264;
          L262:
          L264:
        0.0f.box(-3.0, 0.0f, 4.599999904632568, 6.0, 4.800000190734863, i6, i7);
        toysMesh.box(0.0f, -6.349999904632568, 1.0f, 5.0, 3.299999952316284, 7.0, i6);
        toysMesh.box(0.0f, -7.449999809265137, 1.0f, 5.150000095367432, 1.100000023841858, 7.119999885559082, i7);
        toysMesh.box(0.0f, -6.0, 4.550000190734863, 3.4000000953674316, 1.4500000476837158, 0.5, i8);
        toysMesh.end();
        i15 += 1;
        goto L180;
          L336:
        if (int != 5) goto L365;
        goto L367;
          L365:
          L367:
        0.0f.pivot(8.0 + 0.18000000715255737 * f10, 0.0f, 0.0f, f9 * 0.12999999523162842, f9, 0.20000000298023224 * 0.05000000074505806);
        toysMesh.box(0.0f, 4.0, 0.0f, 11.0, 10.0, 8.0, i6);
        toysMesh.box(0.0f, 3.0, 4.0, 7.0, 6.0, 1.0f, i8);
        if (int != 0) goto L434;
        toysMesh.box(0.0f, 2.0f, -4.5, 4.0, 4.0, 3.0, i8);
        goto L553;
          L434:
        toysMesh.pivot(0.0f, 2.0f, -4.0, 0.44999998807907104 + 0.20000000298023224 * f10 + 0.30000001192092896 * float4, 0.5 * dusk/toys/Toys.sin(float * 3.0) + 0.4000000059604645 * f9, 0.0f);
        if (int != 4) goto L519;
        toysMesh.box(0.0f, 0.0f, -4.0, 5.0, 5.0, 9.0, i6);
        toysMesh.box(0.0f, 1.0f, -10.0, 4.0, 4.0, 4.0, 16772555);
        goto L547;
          L519:
        if (int != 3) goto L540;
        goto L542;
          L540:
          L542:
        0.0f.box(0.0f, -1.0, 4.0, 4.0, 4.0, i7, 16772555);
          L547:
        toysMesh.end();
          L553:
        o13 = dusk/toys/Toys.SIDES;
        i14 = o13.length;
        i15 = 0;
          L566:
        if (i15 >= i14) goto L744;
        i16 = o13[i15];
        if (int != 5) goto L621;
        goto L623;
          L621:
          L623:
        if (int != 5) goto L637;
        goto L639;
          L637:
          L639:
        7.0.pivot(0.0f, (float) (-i16) * f11 - 0.2800000011920929 * float4, 0.0f, (float) i16, 0.10000000149011612, float4 + 1.5499999523162842 * 1.0299999713897705 * f10 + 0.25 * 0.05000000074505806);
        if (int != 5) goto L662;
        goto L664;
          L662:
          L664:
        if (int != 3) goto L678;
        goto L680;
          L678:
          L680:
        -3.0.box(0.0f, 3.0, 4.0, 8.0, 5.0, i7, i6);
        if (int != 3) goto L706;
        goto L708;
          L706:
          L708:
        0.0f.box(-6.0, 0.0f, 4.400000095367432, 3.700000047683716, 5.400000095367432, i7, i6);
        toysMesh.box(0.0f, -6.0, 2.75, 2.5, 2.200000047683716, 0.5, i8);
        toysMesh.end();
        i15 += 1;
        goto L566;
          L744:
        toysMesh.pivot(0.0f, 9.0, 0.0f, 0.04500000178813934 * f10 - 0.12999999523162842 * float4, 0.11500000208616257 * dusk/toys/Toys.sin(float * 1.7000000476837158), -0.07999999821186066 * f9);
        toysMesh.box(0.0f, 6.0, 0.0f, 15.0, 11.0, 12.0, i6);
        toysMesh.box(0.0f, 11.0, 0.0f, 13.0, 2.0f, 10.0, i6);
        o13 = dusk/toys/Toys.SIDES;
        i14 = o13.length;
        i15 = 0;
          L828:
        if (i15 >= i14) goto L1373;
        i16 = o13[i15];
        toysMesh.pivot((float) i16 * 5, 11.0, 0.0f, 0.15000000596046448 * f9, 0.0f, (float) (-i16) * 0.18000000715255737 + 0.09000000357627869 * f10 + 0.28999999165534973 * float4);
        if (int != 1) goto L941;
        toysMesh.box(0.0f, 4.0, 0.0f, 4.0, 10.0, 3.0, i6);
        toysMesh.box(0.0f, 4.0, 1.5499999523162842, 2.0f, 7.0, 1.0f, i8);
        toysMesh.box(0.0f, 9.0, 0.0f, 3.0, 1.0f, 3.0, i6);
        goto L1189;
          L941:
        if (int != 2) goto L1052;
        toysMesh.box(0.0f, 3.0, 0.0f, 1.7999999523162842, 7.0, 2.0f, i7);
        toysMesh.box((float) i16 * 1.5, 3.0, 0.0f, 4.0, 1.7000000476837158, 2.0f, i7);
        toysMesh.box((float) i16 * 3, 4.0, 0.0f, 1.5, 3.0, 2.0f, i7);
        toysMesh.box((float) i16 * 3, -2.0, 0.0f, 5.0, 3.0, 3.0, i6);
        toysMesh.box((float) i16 * 3, -2.0, 1.5, 3.0, 1.0f, 1.0f, i8);
        goto L1189;
          L1052:
        if (int != 4) goto L1127;
        i17 = 0;
          L1060:
        if (i17 >= 3) goto L1109;
        if (i17 != 2) goto L1096;
        goto L1098;
          L1096:
          L1098:
        0.0f.box((float) 2 * i17, 0.0f, (float) 6 - i17 * 2, 2.0f, 4.0, i7, i6);
        i17 += 1;
        goto L1060;
          L1109:
        toysMesh.box(0.0f, 1.0f, 2.0f, 3.0, 2.0f, 1.0f, 16772555);
        goto L1189;
          L1127:
        if (int == 5) goto L1189;
        if (int != 3) goto L1154;
        goto L1156;
          L1154:
          L1156:
        (float) i16.box(0.0f, 0.0f, 5.0, 5.0, 4.0, i7, i6);
        if (int != 3) goto L1182;
        goto L1184;
          L1182:
          L1184:
        (float) i16.box(0.0f, 2.0f, 3.0, 3.0, 1.0f, 2432820, 15901571);
          L1189:
        toysMesh.end();
        if (int == 3) goto L1205;
        if (int != 5) goto L1238;
          L1205:
        if (int != 3) goto L1231;
        goto L1233;
          L1231:
          L1233:
        (float) i16 * 3.450000047683716.box(5.0, 6.0, 6.0, 7.0, 1.0f, i7, 16772555);
          L1238:
        if (int != 4) goto L1265;
        toysMesh.box((float) i16 * 4, 3.0, 6.0, 6.0, 4.0, 1.0f, 16772555);
          L1265:
        toysMesh.box((float) i16 * 5, 4.0, 6.699999809265137, 2.0f, 1.0f, 1.0f, 15962515);
        if (Float.compare(dusk/toys/Toys.sin(float * 3.0 + (float) int), 0.9909999966621399) <= 0) goto L1306;
        goto L1308;
          L1306:
          L1308:
        i17 = 2.700000047683716;
        toysMesh.box((float) i16 * 3.6500000953674316, 6.5, 7.0, 2.25, i17, 1.0f, 2432820);
        if (Float.compare(i17, 1.0f) <= 0) goto L1367;
        toysMesh.box((float) i16 * 3.6500000953674316 - 0.4000000059604645, 7.099999904632568, 7.550000190734863, 0.8500000238418579, 0.8500000238418579, 0.4000000059604645, 16777215);
          L1367:
        i15 += 1;
        goto L828;
          L1373:
        if (int != 5) goto L1416;
        toysMesh.box(0.0f, 5.0, 7.599999904632568, 4.0, 2.0f, 3.0, 16759877);
        toysMesh.box(0.0f, 4.0, 8.0, 3.0, 1.0f, 2.0f, i7);
        goto L1590;
          L1416:
        if (int != 0) goto L1437;
        goto L1439;
          L1437:
          L1439:
        0.0f.box(3.5999999046325684, 7.0, 6.0, 4.0, 3.0, i8, 16772555);
        if (int != 2) goto L1462;
        goto L1463;
          L1462:
          L1463:
        if (int != 2) goto L1473;
        goto L1485;
          L1473:
        if (int != 1) goto L1483;
        goto L1485;
          L1483:
          L1485:
        8.699999809265137.box(3.0, 2.0f, 2.0f, 1.0f, 14829894, i7, 2432820);
        toysMesh.box(0.0f, 3.5, 8.600000381469727, 0.6000000238418579, 1.399999976158142, 0.44999998807907104, 2432820);
        o13 = dusk/toys/Toys.SIDES;
        i14 = o13.length;
        i15 = 0;
          L1522:
        if (i15 >= i14) goto L1566;
        i16 = o13[i15];
        toysMesh.box((float) i16 * 0.800000011920929, 2.9000000953674316, 8.600000381469727, 1.399999976158142, 0.5, 0.44999998807907104, 2432820);
        i15 += 1;
        goto L1522;
          L1566:
        if (int != 1) goto L1590;
        toysMesh.box(0.0f, 2.0999999046325684, 8.600000381469727, 1.600000023841858, 1.100000023841858, 0.699999988079071, 16777215);
          L1590:
        toysMesh.end();
        toysMesh.end();
        toysMesh.end();
        return;
    }
    
    private static void holiday(Toys$Mesh toysMesh, boolean boolean, float float, float float2, float float3, float float4) {
            // stack=10 locals=19 len=678
        if (boolean == 0) goto L9;
        goto L11;
          L9:
          L11:
        i6 = 13118777;
        if (boolean == 0) goto L22;
        goto L24;
          L22:
          L24:
        i7 = 16775146;
        i8 = 16760721;
        i9 = 3548728;
        f10 = dusk/toys/Toys.sin(float * 3.0);
        f11 = dusk/toys/Toys.sin(float2) * float3 * 1.0f - float4;
        if (boolean == 0) goto L68;
        goto L70;
          L68:
          L70:
        f12 = 0.8899999856948853 * 0.7200000286102295;
        f13 = (float) 8.0 * java/lang/Math.cos((double) f12) + 4.56 * java/lang/Math.abs(java/lang/Math.sin((double) f12)) - 8.0 * 1.0f - float4 + float4 * 1.3600000143051147;
        toysMesh.pivot(0.0f, f13, 0.0f, 0.0f, 0.0f, 0.0f);
        o14 = dusk/toys/Toys.SIDES;
        i15 = o14.length;
        i16 = 0;
          L141:
        if (i16 >= i15) goto L352;
        i17 = o14[i16];
        if (i17 != 1) goto L182;
        goto L184;
          L182:
          L184:
        (float) i17 * 2.8499999046325684.pivot(8.0, 0.0f, (float) i17 * f12, -0.8600000143051147 + 0.47999998927116394 * float4, 0.0f, (float) i17 * float4 * 0.18000000715255737);
        if (boolean == 0) goto L223;
        goto L225;
          L223:
          L225:
        0.0f.box(-3.0, 0.0f, 4.599999904632568, 6.0, 5.0, 16772555, i6);
        if (boolean == 0) goto L272;
        i18 = 1;
          L237:
        if (i18 >= 4) goto L272;
        toysMesh.box(0.0f, (float) (-i18) * 1.5, 0.0f, 4.699999809265137, 0.800000011920929, 5.099999904632568, 14829894);
        i18 += 1;
        goto L237;
          L272:
        toysMesh.box(0.0f, -6.400000095367432, 1.0f, 5.0, 3.200000047683716, 7.119999885559082, i9);
        if (boolean == 0) goto L310;
        goto L312;
          L310:
          L312:
        0.0f.box(-5.0, 0.0f, 5.199999809265137, 1.100000023841858, 5.599999904632568, i6, i7);
        if (boolean == 0) goto L340;
        toysMesh.box(0.0f, -5.800000190734863, 4.300000190734863, 1.600000023841858, 1.600000023841858, 1.600000023841858, 16759877);
          L340:
        toysMesh.end();
        i16 += 1;
        goto L141;
          L352:
        toysMesh.pivot(0.0f, 8.0 + 0.1599999964237213 * f10, 0.0f, 0.0f, f11 * 0.12999999523162842, f11 * 0.05999999865889549);
        if (boolean == 0) goto L388;
        goto L390;
          L388:
          L390:
        o14 = 13.0;
        toysMesh.box(0.0f, 4.0, 0.0f, o14, 10.0, 9.0, i6);
        toysMesh.box(0.0f, 0.0f, 0.0f, o14 + 0.4000000059604645, 1.7999999523162842, 9.399999618530273, i7);
        toysMesh.box(0.0f, 4.0, 4.599999904632568, 1.600000023841858, 8.0, 1.0f, i7);
        toysMesh.box(0.0f, 2.5, 0.0f, o14 + 0.6000000238418579, 2.0f, 10.0, i9);
        toysMesh.box(0.0f, 2.5, 5.300000190734863, 3.799999952316284, 2.799999952316284, 1.0f, 16759877);
        toysMesh.box(0.0f, 2.5, 5.900000095367432, 2.0f, 1.399999976158142, 0.30000001192092896, i9);
        i15 = dusk/toys/Toys.SIDES;
        i16 = i15.length;
        i17 = 0;
          L517:
        if (i17 >= i16) goto L666;
        i18 = i15[i17];
        if (boolean == 0) goto L582;
        goto L584;
          L582:
          L584:
        (float) i18 * o14 / 2.0f + 1.600000023841858.pivot(7.0, 0.0f, (float) (-i18) * f12 - 0.3400000035762787 * float4, 0.0f, (float) i18, 0.11999999731779099 + 0.07000000029802322 * f10 * float4 + 1.4800000190734863 * 1.100000023841858);
        toysMesh.box(0.0f, -2.0, 0.0f, 4.0, 7.0, 5.0, i6);
        toysMesh.box(0.0f, -5.0, 0.0f, 4.5, 2.0f, 5.5, i7);
        if (boolean == 0) goto L647;
        goto L649;
          L647:
          L649:
        0.0f.box(-7.0, 0.0f, 4.0, 3.0, 4.0, 14829894, i9);
        toysMesh.end();
        i17 += 1;
        goto L517;
          L666:
        toysMesh.pivot(0.0f, 9.0, 0.0f, 0.03999999910593033 * f10 - 0.12999999523162842 * float4, 0.10000000149011612 * dusk/toys/Toys.sin(float * 2.0f), -0.09000000357627869 * f11);
        toysMesh.box(0.0f, 6.0, 0.0f, 15.0, 11.0, 12.0, i8);
        if (boolean == 0) goto L740;
        goto L742;
          L740:
          L742:
        0.0f.box(7.0, -4.0, 15.399999618530273, 9.0, 5.0, 10242341, i7);
        i15 = dusk/toys/Toys.SIDES;
        i16 = i15.length;
        i17 = 0;
          L760:
        if (i17 >= i16) goto L998;
        i18 = i15[i17];
        if (boolean == 0) goto L877;
        toysMesh.pivot((float) i18 * 7, 6.0, 0.0f, 0.0f, 0.0f, (float) i18 * 0.4699999988079071 + f10 * 0.07999999821186066);
        toysMesh.box((float) i18 * 1.5, 0.0f, 0.0f, 4.0, 3.0, 2.0f, i8);
        toysMesh.box((float) i18 * 4, 0.0f, 0.0f, 2.0f, 1.600000023841858, 2.0f, i8);
        toysMesh.end();
        toysMesh.box((float) i18 * 5, 9.0, 6.0, 4.0, 2.0f, 1.0f, 10242341);
        goto L922;
          L877:
        toysMesh.box((float) i18 * 6, 3.0, 6.0, 3.0, 5.0, 2.0f, i7);
        toysMesh.box((float) i18 * 3.5999999046325684, 8.0, 6.0, 3.5, 1.0f, 1.0f, i7);
          L922:
        toysMesh.box((float) i18 * 3.5999999046325684, 6.400000095367432, 6.5, 2.0f, 2.200000047683716, 1.0f, 2432820);
        toysMesh.box((float) i18 * 3.5999999046325684 - 0.4000000059604645, 7.0, 7.099999904632568, 0.800000011920929, 0.800000011920929, 0.4000000059604645, 16777215);
        toysMesh.box((float) i18 * 4.800000190734863, 4.599999904632568, 7.0, 2.0f, 1.0f, 1.0f, 15892856);
        i17 += 1;
        goto L760;
          L998:
        if (boolean != 0) goto L1064;
        i15 = 0;
          L1005:
        if (i15 >= 3) goto L1047;
        toysMesh.box(0.0f, (float) 2 - 2 * i15, 6.0, (float) 13 - 3 * i15, 2.4000000953674316, 3.0, i7);
        i15 += 1;
        goto L1005;
          L1047:
        toysMesh.box(0.0f, 3.5, 7.0, 10.0, 2.0f, 2.0f, 16777215);
          L1064:
        toysMesh.box(0.0f, 4.800000190734863, 7.0, 2.5999999046325684, 1.7999999523162842, 2.5999999046325684, 15566692);
        if (boolean == 0) goto L1096;
        goto L1098;
          L1096:
          L1098:
        0.0f.box(2.5, 6.199999809265137, 7.699999809265137, 2.799999952316284, 0.699999988079071, 0.6000000238418579, 8533043);
        toysMesh.box(0.0f, 10.800000190734863, 0.0f, 16.0, 2.5999999046325684, 13.0, i7);
        toysMesh.box(0.0f, 13.0, 0.0f, 13.0, 3.0, 11.0, i6);
        toysMesh.pivot(0.0f, 14.0, 0.0f, 0.20000000298023224 * f11, 0.0f, 0.10000000149011612 * f10 + 0.25 * float4);
        i15 = 0;
          L1177:
        if (i15 >= 4) goto L1227;
        toysMesh.box((float) i15 * 1.7000000476837158, (float) i15 * 1.2999999523162842, 0.0f, (float) 10 - i15 * 2, 2.0f, (float) 9 - i15 * 2, i6);
        i15 += 1;
        goto L1177;
          L1227:
        if (boolean == 0) goto L1248;
        goto L1250;
          L1248:
          L1250:
        8.0.box(3.0, 0.0f, 3.5, 3.5, 3.5, 16759877, i7);
        toysMesh.end();
        toysMesh.end();
        toysMesh.end();
        toysMesh.end();
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=93
        new prim array[0] = 12349509;
        new prim array[1] = 16771308;
        new prim array[2] = 12286288;
        new prim array[3] = 16774884;
        new prim array[4] = 15234871;
        new prim array[5] = 3556456;
        dusk/toys/Toys.MAIN = new prim array;
        new prim array[0] = 8929830;
        new prim array[1] = 14981548;
        new prim array[2] = 7750445;
        new prim array[3] = 3617091;
        new prim array[4] = 7484717;
        new prim array[5] = 16755778;
        dusk/toys/Toys.TRIM = new prim array;
        new prim array[0] = 16171659;
        new prim array[1] = 16756423;
        new prim array[2] = 16770238;
        new prim array[3] = 10478781;
        new prim array[4] = 16772046;
        new prim array[5] = 16315369;
        dusk/toys/Toys.ACCENT = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 1;
        dusk/toys/Toys.SIDES = new prim array;
        return;
    }
}
