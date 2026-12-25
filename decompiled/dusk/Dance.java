// === dusk/Dance   (dusk/Dance.class)
final class Dance extends dev/sober/module/Module {
    static final Dance kick;
    static final Dance bounce;
    static final Dance wave;
    static final Dance slide;
    static Dance live;
     long start;
    
     void <init>(String s, String s2) {
            // stack=4 locals=3 len=6
        super(s, s2, dev/sober/module/Category.EMODES);
        return;
    }
    
     void onEnable() {
            // stack=3 locals=1 len=14
        if (dusk/Dance.live == null) goto L20;
        if (dusk/Dance.live == this) goto L20;
        dusk/Dance.live.setEnabled(0);
          L20:
        dusk/Dance.live = this;
        this.start = java/lang/System.nanoTime();
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=6
        if (dusk/Dance.live != this) goto L11;
        dusk/Dance.live = null;
          L11:
        return;
    }
    
     void onGameLeft() {
            // stack=2 locals=1 len=4
        this.setEnabled(0);
        return;
    }
    
    static void pose(class_591 class_591, class_10055 class_10055) {
            // stack=6 locals=4 len=44
        o2 = dusk/Dance.live;
        if (o2 == null) goto L15;
        if (o2.isActive() != 0) goto L16;
          L15:
        return;
          L16:
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if (o3 == null) goto L59;
        if (class_10055.field_53528 != o3.method_5628()) goto L59;
        if (o3.method_5765() != 0) goto L59;
        if (o3.method_5854() != null) goto L59;
        if (o3.method_5805() != 0) goto L60;
          L59:
        return;
          L60:
        if (o2 != dusk/Dance.kick) goto L72;
        goto L73;
          L72:
          L73:
        dusk/Choreo.animate(1, 0, (double) java/lang/System.nanoTime() - o2.start * 1e-09);
        return;
    }
    
    static float smooth(double double) {
            // stack=6 locals=3 len=17
        f2 = (float) java/lang/Math.max(0.0, java/lang/Math.min(1.0, double));
        return f2 * f2 * 3.0 - 2.0f * f2;
    }
    
    static void turn(class_630 class_630, float float, float float2, float float3, float float4) {
            // stack=4 locals=5 len=34
        class_630.field_3654 = class_630.field_3654 + float - class_630.field_3654 * float4;
        class_630.field_3675 = class_630.field_3675 + float2 - class_630.field_3675 * float4;
        class_630.field_3674 = class_630.field_3674 + float3 - class_630.field_3674 * float4;
        return;
    }
    
    static void lStep(class_591 class_591, double double) {
            // stack=8 locals=19 len=274
        d3 = double * 2.35;
        d5 = d3 - java/lang/Math.floor(d3);
        // lcmp (long) d3 & 1L <=> 0L
        if (cmp != 0) goto L27;
        goto L28;
          L27:
          L28:
        i7 = 1;
        f8 = dusk/Dance.smooth(double / 0.19);
        f9 = dusk/Dance.smooth(d5 - 0.09 / 0.34) * 1.0f - dusk/Dance.smooth(d5 - 0.53 / 0.41);
        f10 = (float) java/lang/Math.max(0.0, 1.0 - java/lang/Math.pow(d5 - 0.48 / 0.42, 2.0));
        f11 = (float) java/lang/Math.sin(d3 * 3.141592653589793);
        f12 = (float) java/lang/Math.cos(6.283185307179586 * d5);
        f13 = 1.3600000143051147 * f11;
        f14 = -1.5199999809265137 * f10;
        /* new net/minecraft/class_630[] */
        new array[0] = class_591.field_3398;
        new array[1] = class_591.field_3391;
        new array[2] = class_591.field_3401;
        new array[3] = class_591.field_27433;
        new array[4] = class_591.field_3392;
        new array[5] = class_591.field_3397;
        o15 = new array;
        i16 = o15.length;
        i17 = 0;
          L190:
        if (i17 >= i16) goto L240;
        o18 = o15[i17];
        o18.field_3657 = o18.field_3657 + f13 * f8;
        o18.field_3656 = o18.field_3656 + f14 * f8;
        i17 += 1;
        goto L190;
          L240:
        dusk/Dance.turn(class_591.field_3398, 0.05000000074505806 + 0.08500000089406967 * f12, 0.09000000357627869 * f11, -0.0820000022649765 * f11, f8);
        dusk/Dance.turn(class_591.field_3391, -0.054999999701976776 * f10, 0.1599999964237213 * f11, 0.052000001072883606 * f11, f8);
        o15 = class_591.field_3401;
        o15.field_3657 = o15.field_3657 - 1.100000023841858 * f8;
        o15.field_3655 = o15.field_3655 - 1.7000000476837158 * f8;
        dusk/Dance.turn(o15, -2.390000104904175 + 0.04500000178813934 * f12, -0.12999999523162842 + 0.06499999761581421 * f11, 0.5600000023841858 - 0.052000001072883606 * f11, f8);
        dusk/Dance.turn(class_591.field_27433, -0.20999999344348907 + 0.25999999046325684 * f11, 0.11999999731779099, -0.27000001072883606 - 0.23999999463558197 * f10 + 0.09000000357627869 * f11, f8);
        i16 = 1;
          L394:
        if (i16 > 1) goto L486;
        if (i16 >= 0) goto L412;
        goto L416;
          L412:
          L416:
        i17 = class_591.field_3397;
        if (i16 != i7) goto L430;
        goto L431;
          L430:
          L431:
        o18 = 0.0f;
        dusk/Dance.turn(i17, 0.10999999940395355 * f10 - 1.309999942779541 * o18, (float) (-i16) * 0.7799999713897705 * o18, (float) (-i16) * 0.07000000029802322 + 0.36000001430511475 * o18 + 0.08500000089406967 * f11, f8);
        i16 += 2;
        goto L394;
          L486:
        return;
    }
    
    static void animate(class_591 class_591, boolean boolean, double double) {
            // stack=7 locals=22 len=374
        if (boolean == 0) goto L10;
        dusk/Dance.lStep(class_591, double);
        return;
          L10:
        d4 = double * 3.141592653589793 * 2.08;
        f6 = (float) java/lang/Math.sin(d4);
        f7 = (float) java/lang/Math.cos(d4);
        f8 = f6 * f6;
        if (dusk/Dance.live != dusk/Dance.wave) goto L57;
        goto L58;
          L57:
          L58:
        i9 = 0;
        if (dusk/Dance.live != dusk/Dance.slide) goto L73;
        goto L74;
          L73:
          L74:
        i10 = 0;
        f11 = java/lang/Math.min(1.0f, (float) double * 6.0);
        f12 = 1.5499999523162842 * 1.0f - f8 - 0.25999999046325684 * f8;
        if (i10 == 0) goto L114;
        f12 = 0.699999988079071 * f8;
          L114:
        /* new net/minecraft/class_630[] */
        new array[0] = class_591.field_3398;
        new array[1] = class_591.field_3391;
        new array[2] = class_591.field_3401;
        new array[3] = class_591.field_27433;
        new array[4] = class_591.field_3392;
        new array[5] = class_591.field_3397;
        o13 = new array;
        i14 = o13.length;
        i15 = 0;
          L171:
        if (i15 >= i14) goto L234;
        o16 = o13[i15];
        o16.field_3656 = o16.field_3656 + f12 * f11;
        if (i10 == 0) goto L221;
        goto L223;
          L221:
          L223:
        o16.field_3657.field_3657 = f6 * f11 + 3.0 * 1.2999999523162842;
        i15 += 1;
        goto L171;
          L234:
        class_591.field_3398.field_3654 = class_591.field_3398.field_3654 + f11 * 0.23000000417232513 * 1.0f - f8;
        class_591.field_3398.field_3674 = class_591.field_3398.field_3674 + f11 * 0.15000000596046448 * f6;
        class_591.field_3391.field_3675 = class_591.field_3391.field_3675 + f11 * f6 * 0.23000000417232513;
        new prim array[0] = 1;
        new prim array[1] = 1;
        o13 = new prim array;
        i14 = o13.length;
        i15 = 0;
          L317:
        if (i15 >= i14) goto L659;
        o16 = o13[i15];
        if (o16 >= 0) goto L343;
        goto L347;
          L343:
          L347:
        o17 = class_591.field_3397;
        if (o16 >= 0) goto L361;
        goto L365;
          L361:
          L365:
        o18 = class_591.field_27433;
        f19 = java/lang/Math.max(0.0f, (float) o16 * f6);
        f19 = f19 * f19;
        o17.field_3654 = o17.field_3654 + f11 * 0.46000000834465027 * f19 - 0.3100000023841858 * (float) o16 * f7 - o17.field_3654;
        o17.field_3674 = o17.field_3674 + f11 * (float) (-o16) * 0.05999999865889549 + 0.23999999463558197 * f19 - o17.field_3674;
        o17.field_3656 = o17.field_3656 - f11 * 1.350000023841858 * f19;
        f20 = -0.44999998807907104 + 0.8299999833106995 * f7 * (float) o16;
        f21 = (float) (-o16) * 0.2199999988079071 + 0.44999998807907104 * f8;
        if (i9 == 0) goto L532;
        f20 = -2.7699999809265137 + 0.3199999928474426 * (float) o16 * f7;
        f21 = 0.6899999976158142 * f6 - (float) o16 * 0.3400000035762787;
          L532:
        if (i10 == 0) goto L593;
        f21 = (float) (-o16) * 1.159999966621399 + 0.23000000417232513 * f6;
        f20 = -0.20999999344348907;
        o17.field_3674 = f11 * f6 * 0.46000000834465027 - (float) o16 * 0.12999999523162842;
        o17.field_3654 = f11 * (float) o16 * 0.17000000178813934 * f7;
          L593:
        o18.field_3654 = o18.field_3654 + f11 * f20 - o18.field_3654;
        o18.field_3674 = o18.field_3674 + f11 * f21 - o18.field_3674;
        o18.field_3675 = o18.field_3675 + f11 * 0.3799999952316284 * f6;
        i15 += 1;
        goto L317;
          L659:
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=25
        new dusk/Dance('L-Step', 'Side kicks with a raised arm and a shoulder swing.');
        dusk/Dance.kick = new dusk/Dance('L-Step', 'Side kicks with a raised arm and a shoulder swing.');
        new dusk/Dance('Billy Bounce Remix', 'Double bounce with heel lifts and swinging arms.');
        dusk/Dance.bounce = new dusk/Dance('Billy Bounce Remix', 'Double bounce with heel lifts and swinging arms.');
        new dusk/Dance('Sky Wave', 'Reach overhead with alternating arm waves.');
        dusk/Dance.wave = new dusk/Dance('Sky Wave', 'Reach overhead with alternating arm waves.');
        new dusk/Dance('Side Glide', 'Glide sideways with a heel sweep.');
        dusk/Dance.slide = new dusk/Dance('Side Glide', 'Glide sideways with a heel sweep.');
        return;
    }
}
