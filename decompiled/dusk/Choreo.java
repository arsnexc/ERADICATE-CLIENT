// === dusk/Choreo   (dusk/Choreo.class)
final class Choreo extends java/lang/Object {
    static final Dance[] moves;
    static final int[] bpm;
    static int wait;
    static long start;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=5 len=20
        o1 = dusk/Choreo.moves;
        i2 = o1.length;
        i3 = 0;
          L9:
        if (i3 >= i2) goto L31;
        o4 = o1[i3];
        moduleManager.add(o4);
        i3 += 1;
        goto L9;
          L31:
        return;
    }
    
    static int index(Dance dance) {
            // stack=2 locals=2 len=17
        i1 = 0;
          L2:
        if (i1 >= dusk/Choreo.moves.length) goto L27;
        if (dusk/Choreo.moves[i1] != dance) goto L21;
        return i1;
          L21:
        i1 += 1;
        goto L2;
          L27:
        return 1;
    }
    
    static String song(Dance dance) {
            // stack=2 locals=2 len=25
        i1 = dusk/Choreo.index(dance);
        if (i1 < 0) goto L16;
        return [lambda: makeConcatWithConstants(i1)];
          L16:
        if (dance != dusk/Dance.kick) goto L28;
        goto L54;
          L28:
        if (dance != dusk/Dance.bounce) goto L40;
        goto L54;
          L40:
        if (dance != dusk/Dance.wave) goto L52;
        goto L54;
          L52:
          L54:
        return 'duo_dance';
    }
    
    static void tick(class_310 class_310) {
            // stack=17 locals=3 len=93
        o1 = dusk/Dance.live;
        if (o1 == null) goto L22;
        if (class_310.field_1724 != null) goto L22;
        o1.setEnabled(0);
        o1 = null;
          L22:
        if (o1 == null) goto L35;
        if (o1.isActive() != 0) goto L35;
        o1 = null;
          L35:
        if (o1 != null) goto L52;
        if (dusk/StreamHud.last != null) goto L52;
        if (dusk/StreamHud.sound != null) goto L52;
        return;
          L52:
        o2 = class_310.method_1483();
        if (o1 != dusk/StreamHud.last) goto L108;
        if (o1 == null) goto L108;
        // lcmp dusk/Choreo.start <=> o1.start
        if (cmp != 0) goto L108;
        if (dusk/StreamHud.sound == null) goto L108;
        dusk/Choreo.wait = dusk/Choreo.wait - 1;
        if (dusk/Choreo.wait > 0) goto L107;
        if (o2.method_4877(dusk/StreamHud.sound) == 0) goto L108;
          L107:
        return;
          L108:
        if (dusk/StreamHud.sound == null) goto L121;
        o2.method_4870(dusk/StreamHud.sound);
          L121:
        dusk/StreamHud.sound = null;
        dusk/StreamHud.last = o1;
        if (o1 != null) goto L134;
        return;
          L134:
        dusk/Choreo.start = o1.start;
        dusk/Choreo.wait = 60;
        new net/minecraft/class_1109(net/minecraft/class_2960.method_60655('soberbeats', dusk/Choreo.song(o1)), net/minecraft/class_3419.field_15247, 0.6800000071525574, 1.0f, net/minecraft/class_5819.method_43047(), 1, 0, net/minecraft/class_1113$class_1114.field_5478, 0.0, 0.0, 0.0, 1);
        dusk/StreamHud.sound = new net/minecraft/class_1109(net/minecraft/class_2960.method_60655('soberbeats', dusk/Choreo.song(o1)), net/minecraft/class_3419.field_15247, 0.6800000071525574, 1.0f, net/minecraft/class_5819.method_43047(), 1, 0, net/minecraft/class_1113$class_1114.field_5478, 0.0, 0.0, 0.0, 1);
        o2.method_4873(dusk/StreamHud.sound);
        return;
    }
    
    static float s(double double) {
            // stack=2 locals=2 len=4
        return (float) java/lang/Math.sin(double);
    }
    
    static float lock(double double) {
            // stack=4 locals=2 len=7
        return (float) java/lang/Math.tanh(5.0 * java/lang/Math.sin(double));
    }
    
    static void animate(class_591 class_591, boolean boolean, double double) {
            // stack=4 locals=5 len=15
        i4 = dusk/Choreo.index(dusk/Dance.live);
        if (i4 >= 0) goto L20;
        dusk/Dance.animate(class_591, boolean, double);
        return;
          L20:
        dusk/Choreo.perform(class_591, i4, double);
        return;
    }
    
    static void perform(class_591 class_591, int int, double double) {
            // stack=6 locals=40 len=938
        d4 = 3.141592653589793 * double * (double) dusk/Choreo.bpm[int] / 60.0;
        f6 = dusk/Dance.smooth(double * 6.0);
        f7 = dusk/Choreo.s(d4);
        f8 = dusk/Choreo.s(d4 + 1.5707963267948966);
        f9 = dusk/Choreo.s(2.0 * d4);
        f10 = 0.5 + 0.5 * dusk/Choreo.s(2.0 * d4 - 1.5707963267948966);
        f11 = dusk/Choreo.s(0.5 * d4);
        f12 = java/lang/Math.max(0.0f, f7);
        f13 = java/lang/Math.max(0.0f, (-f7));
        f14 = dusk/Choreo.pow4(java/lang/Math.max(0.0f, dusk/Choreo.s(d4 * 0.5 - 0.7853981633974483)));
        f15 = f7 * 0.5199999809265137;
        f16 = 0.0f;
        f17 = 0.07000000029802322;
        f18 = 0.20000000298023224 * f8;
        f19 = -0.07500000298023224 * f7;
        f20 = 0.10000000149011612 * f9;
        f21 = -0.30000001192092896;
        f22 = -0.30000001192092896;
        f23 = 0.20000000298023224;
        f24 = -0.20000000298023224;
        f25 = 0.0f;
        f26 = 0.0f;
        f27 = -0.2800000011920929 * f12;
        f28 = -0.2800000011920929 * f13;
        f29 = 0.10000000149011612;
        f30 = -0.10000000149011612;
        switch (int) {
          // (switch bodies unparsed)
        }
          L264:
        f31 = dusk/Choreo.lock(d4 + 0.28);
        f15 = 1.0399999618530273 * f7;
        f17 = 0.03999999910593033 + 0.28999999165534973 * f10;
        f18 = 0.3400000035762787 * f31;
        f21 = -0.6600000262260437 - 0.7300000190734863 * f8 - 1.5499999523162842 * f14;
        f22 = -0.6600000262260437 + 0.7300000190734863 * f8 - 1.5499999523162842 * f14;
        f23 = 0.6899999976158142 + 0.7799999713897705 * f9;
        f24 = (-f23);
        f29 = 0.2199999988079071 + 0.27000001072883606 * f10;
        f30 = (-f29);
        f27 = f27 - 0.3100000023841858 * f10;
        f28 = f28 - 0.3100000023841858 * f10;
        goto L1403;
          L384:
        f31 = dusk/Choreo.s(d4 * 2.0 + 0.3);
        f15 = -1.1799999475479126 * f31;
        f18 = 0.41999998688697815 * f8;
        f19 = 0.14000000059604645 * f31;
        f23 = 0.18000000715255737 + 0.9399999976158142 * f31;
        f24 = -0.18000000715255737 + 0.9399999976158142 * f31;
        f21 = -0.28999999165534973 - 0.6299999952316284 * f8;
        f22 = -0.28999999165534973 + 0.6299999952316284 * f8;
        f27 = -0.2199999988079071 * f10;
        f28 = -0.2199999988079071 * 1.0f - f10;
        f29 = 0.20999999344348907;
        f30 = (-f29);
        goto L1403;
          L488:
        f15 = 1.25 * f11;
        f18 = 0.36000001430511475 * f9;
        f21 = -0.6499999761581421 + 0.5400000214576721 * f7;
        f22 = -0.6499999761581421 - 0.5400000214576721 * f7;
        f25 = 0.6700000166893005 * f12;
        f26 = -0.6700000166893005 * f13;
        f27 = -0.8799999952316284 * f12 + 0.25999999046325684 * f13;
        f28 = -0.8799999952316284 * f13 + 0.25999999046325684 * f12;
        f29 = 0.05999999865889549 + 0.33000001311302185 * f8;
        f30 = -0.05999999865889549 + 0.33000001311302185 * f8;
        f16 = -0.6499999761581421 * java/lang/Math.abs(f9);
        goto L1403;
          L595:
        f31 = dusk/Choreo.lock(d4);
        f32 = dusk/Choreo.lock(d4 * 2.0);
        f15 = 0.7200000286102295 * f31;
        f18 = 0.3499999940395355 * f32;
        f19 = 0.1599999964237213 * f31;
        f20 = 0.18000000715255737 * dusk/Choreo.lock(0.5 * d4);
        f21 = -1.3799999952316284 - 0.8500000238418579 * f31;
        f22 = -1.3799999952316284 + 0.8500000238418579 * f31;
        f23 = 0.6800000071525574 + 0.5299999713897705 * f32;
        f24 = -0.6800000071525574 + 0.5299999713897705 * f32;
        f27 = -0.41999998688697815 * java/lang/Math.max(0.0f, f31);
        f28 = -0.41999998688697815 * java/lang/Math.max(0.0f, (-f31));
        goto L1403;
          L714:
        f31 = java/lang/Math.max(0.0f, f10 - 0.18000000715255737 / 0.8199999928474426);
        f16 = -3.5999999046325684 * f31;
        f15 = 0.3799999952316284 * f7;
        f17 = 0.2199999988079071 * 1.0f - f31;
        f23 = 0.3400000035762787 + 2.0799999237060547 * f31;
        f24 = (-f23);
        f29 = 0.10000000149011612 + 0.5799999833106995 * f31;
        f30 = (-f29);
        f27 = -0.6399999856948853 * f12;
        f28 = -0.6399999856948853 * f13;
        f20 = -0.2199999988079071 * f31;
        goto L1403;
          L805:
        f15 = 1.2000000476837158 * f11;
        f19 = 0.25999999046325684 * f7;
        f18 = 0.47999998927116394 * f8;
        f17 = 0.14000000059604645 + 0.1599999964237213 * dusk/Choreo.s(d4 + 0.8);
        f21 = -0.9399999976158142 - 0.8600000143051147 * dusk/Choreo.s(d4 - 0.4);
        f22 = -0.9399999976158142 - 0.8600000143051147 * dusk/Choreo.s(d4 + 1.65);
        f23 = 0.8299999833106995 + 0.6000000238418579 * f8;
        f24 = -0.8299999833106995 - 0.6000000238418579 * f7;
        f25 = 0.4000000059604645 * f11;
        f26 = (-f25);
        goto L1403;
          L922:
        f31 = dusk/Choreo.lock(d4 * 0.5);
        f32 = 0.5 + 0.5 * f31;
        f15 = 0.8600000143051147 * f31;
        f19 = 0.20999999344348907 * f31;
        f18 = 0.27000001072883606 * f8;
        f21 = -0.47999998927116394 - 1.9800000190734863 * f32;
        f22 = -0.47999998927116394 - 1.9800000190734863 * 1.0f - f32;
        f23 = 0.3799999952316284 + 0.47999998927116394 * f32;
        f24 = -0.8600000143051147 + 0.47999998927116394 * f32;
        f29 = f29 + 0.41999998688697815 * f13;
        f30 = f30 - 0.41999998688697815 * f12;
        f20 = -0.23999999463558197 * f10;
        goto L1403;
          L1045:
        f15 = 1.4600000381469727 * f11;
        f17 = 0.2800000011920929 + 0.14000000059604645 * f9;
        f18 = 0.550000011920929 + 0.23000000417232513 * f7;
        f19 = 0.25999999046325684 * f11;
        f23 = 1.350000023841858 + 0.4099999964237213 * f11;
        f24 = -1.350000023841858 + 0.4099999964237213 * f11;
        f21 = -0.33000001311302185 - 0.28999999165534973 * f8;
        f22 = 0.23000000417232513 + 0.27000001072883606 * f7;
        f29 = 0.4099999964237213;
        f30 = -0.4099999964237213;
        f27 = -0.23000000417232513 - 0.23999999463558197 * f10;
        f28 = 0.2199999988079071;
        f20 = 0.10000000149011612 * f8;
        goto L1403;
          L1165:
        f31 = dusk/Choreo.pow4(f12);
        f32 = dusk/Choreo.pow4(f13);
        f15 = 0.8700000047683716 * f8;
        f17 = 0.10000000149011612 + 0.41999998688697815 * f14;
        f18 = 0.5899999737739563 * f31 - f32;
        f21 = -1.0499999523162842 - 0.6399999856948853 * f31;
        f22 = -1.0499999523162842 - 0.6399999856948853 * f32;
        f25 = -0.41999998688697815 + 0.33000001311302185 * f31;
        f26 = 0.41999998688697815 - 0.33000001311302185 * f32;
        f23 = 0.11999999731779099;
        f24 = -0.11999999731779099;
        f27 = -0.3499999940395355;
        f28 = 0.25;
        f19 = 0.17000000178813934 * f8;
        goto L1403;
          L1283:
        f31 = dusk/Choreo.s(d4 + 0.4);
        f23 = 1.5 + 1.2899999618530273 * f31;
        f24 = -1.5 + 1.2899999618530273 * f31;
        f21 = -0.6000000238418579 - 0.8999999761581421 * f8;
        f22 = -0.6000000238418579 + 0.8999999761581421 * f8;
        f18 = 0.3499999940395355 * f7;
        f19 = 0.17000000178813934 * f8;
        f16 = -1.4800000190734863 * f10;
        f27 = -0.800000011920929 * f13;
        f28 = -0.800000011920929 * f12;
        f29 = f29 + f12 * 0.3199999928474426;
        f30 = f30 - f13 * 0.3199999928474426;
          L1403:
        f31 = class_591.field_3398;
        f32 = class_591.field_3391;
        o33 = class_591.field_3401;
        o34 = class_591.field_27433;
        o35 = class_591.field_3392;
        o36 = class_591.field_3397;
        dusk/Dance.turn(f31, f20, (-f18) * 0.550000011920929, f19 * 0.6000000238418579, f6);
        dusk/Dance.turn(f32, f17, f18, f19, f6);
        dusk/Dance.turn(o33, f21, f25 + f18, f23, f6);
        dusk/Dance.turn(o34, f22, f26 + f18, f24, f6);
        dusk/Dance.turn(o35, f27, f18 * 0.25999999046325684, f29, f6);
        dusk/Dance.turn(o36, f28, f18 * 0.25999999046325684, f30, f6);
        f37 = f16 - 0.5400000214576721 * f10;
        f31.field_3657 = f31.field_3657 + f15 * f6;
        f31.field_3656 = f31.field_3656 + f37 * f6;
        f32.field_3657 = f32.field_3657 + f15 * f6;
        f32.field_3656 = f32.field_3656 + f37 * f6;
        f38 = 5.0 * 1.0f - (float) java/lang/Math.cos((double) f18);
        f39 = 5.0 * dusk/Choreo.s((double) f18);
        o33.field_3657 = o33.field_3657 + f15 + f38 * f6;
        o34.field_3657 = o34.field_3657 + f15 - f38 * f6;
        o33.field_3655 = o33.field_3655 + f39 * f6;
        o34.field_3655 = o34.field_3655 - f39 * f6;
        o33.field_3656 = o33.field_3656 + f37 - 5.0 * f19 * f6;
        o34.field_3656 = o34.field_3656 + f37 + 5.0 * f19 * f6;
        o35.field_3657 = o35.field_3657 + f15 * f6;
        o36.field_3657 = o36.field_3657 + f15 * f6;
        o35.field_3656 = o35.field_3656 + f16 * f6;
        o36.field_3656 = o36.field_3656 + f16 * f6;
        return;
    }
    
    static float pow4(float float) {
            // stack=2 locals=1 len=8
        return float * float * float * float;
    }
    
    static void <clinit>() {
            // stack=7 locals=0 len=127
        /* new dusk/Dance[] */
        new dusk/Dance('Citrus Rush', 'Quick knee drops, wide arm sweeps and a high double punch.');
        new array[0] = new dusk/Dance('Citrus Rush', 'Quick knee drops, wide arm sweeps and a high double punch.');
        new dusk/Dance('Ribbon Swing', 'Swing both hands past the hips and switch the leading shoulder.');
        new array[1] = new dusk/Dance('Ribbon Swing', 'Swing both hands past the hips and switch the leading shoulder.');
        new dusk/Dance('Neon Shuffle', 'Heel switches with a double cross-step.');
        new array[2] = new dusk/Dance('Neon Shuffle', 'Heel switches with a double cross-step.');
        new dusk/Dance('Clockwork', 'Sharp mechanical stops and alternating arm locks.');
        new array[3] = new dusk/Dance('Clockwork', 'Sharp mechanical stops and alternating arm locks.');
        new dusk/Dance('Comet Hop', 'Spring up with a star jump and alternate knee lifts.');
        new array[4] = new dusk/Dance('Comet Hop', 'Spring up with a star jump and alternate knee lifts.');
        new dusk/Dance('Velvet Roll', 'Slow shoulder rolls over a shifting two-step.');
        new array[5] = new dusk/Dance('Velvet Roll', 'Slow shoulder rolls over a shifting two-step.');
        new dusk/Dance('Laser Point', 'Diagonal overhead points with a toe tap.');
        new array[6] = new dusk/Dance('Laser Point', 'Diagonal overhead points with a toe tap.');
        new dusk/Dance('Wave Rider', 'Lean into a surf stance and carve to the rhythm.');
        new array[7] = new dusk/Dance('Wave Rider', 'Lean into a surf stance and carve to the rhythm.');
        new dusk/Dance('Box Beat', 'Quick alternating jabs and a low duck.');
        new array[8] = new dusk/Dance('Box Beat', 'Quick alternating jabs and a low duck.');
        new dusk/Dance('Windmill Pop', 'Opposing arm circles and skipping feet.');
        new array[9] = new dusk/Dance('Windmill Pop', 'Opposing arm circles and skipping feet.');
        dusk/Choreo.moves = new array;
        new prim array[0] = 132;
        new prim array[1] = 116;
        new prim array[2] = 124;
        new prim array[3] = 108;
        new prim array[4] = 140;
        new prim array[5] = 98;
        new prim array[6] = 126;
        new prim array[7] = 120;
        new prim array[8] = 112;
        new prim array[9] = 134;
        dusk/Choreo.bpm = new prim array;
        return;
    }
}
