// === dusk/feather/t   (dusk/feather/t.class)
final class t extends java/lang/Object {
    private static final float DEG;
    private static final float STEP;
    private static final float TAU;
    private static final t$v TAKE_OFF;
    private static final t$v HOVER;
    private static final t$v CLIMB;
    private static final t$v LAZY;
    private static final t$v FLUTTER;
    private final t$p raise;
    private final t$p stroke;
    private final t$p twist;
    private final t$p fold;
    private final t$p sweep;
    private final t$p fan;
    private final t$p curl;
    private final t$p elbowBend;
    private final t$p wristBend;
    private final t$p billow;
    private final t$p turn;
    private final t$p lagRaise;
    private final t$p lagStroke;
    private float time;
    private float breath;
    private float still;
    private float airTime;
    private float nextShake;
    private float nextStretch;
    private float nextLazy;
    private float shake;
    private float stretch;
    private float phase;
    private float amp;
    private float beatsLeft;
    private t$v beat;
    private boolean wasGround;
    private boolean wasHurt;
    private boolean settled;
    private float lastSpeed;
    private float lastRaise;
    private float lastStroke;
    private t$b action;
    private float actionLeft;
    private long lastNanos;
    private n held;
    private float frozen;
    private int seed;
    final n left;
    final n right;
    
     void <init>() {
            // stack=6 locals=1 len=138
        super();
        new dusk/feather/t$p(8.5, 0.6200000047683716, 0.06981316953897476);
        this.raise = new dusk/feather/t$p(8.5, 0.6200000047683716, 0.06981316953897476);
        new dusk/feather/t$p(7.5, 0.7200000286102295, 0.06981316953897476);
        this.stroke = new dusk/feather/t$p(7.5, 0.7200000286102295, 0.06981316953897476);
        new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        this.twist = new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        new dusk/feather/t$p(8.800000190734863, 0.8600000143051147, 1.0f);
        this.fold = new dusk/feather/t$p(8.800000190734863, 0.8600000143051147, 1.0f);
        new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        this.sweep = new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        new dusk/feather/t$p(9.0, 0.800000011920929, 0.0f);
        this.fan = new dusk/feather/t$p(9.0, 0.800000011920929, 0.0f);
        new dusk/feather/t$p(9.0, 0.550000011920929, 0.0f);
        this.curl = new dusk/feather/t$p(9.0, 0.550000011920929, 0.0f);
        new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        this.elbowBend = new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        this.wristBend = new dusk/feather/t$p(8.0, 0.800000011920929, 0.0f);
        new dusk/feather/t$p(10.0, 0.5, 0.0f);
        this.billow = new dusk/feather/t$p(10.0, 0.5, 0.0f);
        new dusk/feather/t$p(6.0, 0.6000000238418579, 0.0f);
        this.turn = new dusk/feather/t$p(6.0, 0.6000000238418579, 0.0f);
        new dusk/feather/t$p(22.0, 0.8999999761581421, 0.0f);
        this.lagRaise = new dusk/feather/t$p(22.0, 0.8999999761581421, 0.0f);
        new dusk/feather/t$p(22.0, 0.8999999761581421, 0.0f);
        this.lagStroke = new dusk/feather/t$p(22.0, 0.8999999761581421, 0.0f);
        this.nextShake = 9.0;
        this.nextStretch = 28.0;
        this.nextLazy = 10.0;
        this.phase = 0.75;
        this.wasGround = 1;
        this.frozen = -1.0;
        this.seed = 1;
        new dusk/feather/n();
        this.left = new dusk/feather/n();
        new dusk/feather/n();
        this.right = new dusk/feather/n();
        return;
    }
    
     float time() {
            // stack=2 locals=1 len=11
        if (Float.compare(this.frozen, 0.0f) < 0) goto L16;
        goto L20;
          L16:
          L20:
        return this.time;
    }
    
     void act(t$b tb, float float) {
            // stack=5 locals=3 len=20
        this.action = tb;
        this.actionLeft = float;
        if (tb != dusk/feather/t$b.FLAP) goto L39;
        this.beat(dusk/feather/t.TAKE_OFF, java/lang/Math.max(1, java/lang/Math.round(float * dusk/feather/t.TAKE_OFF.hz)));
          L39:
        return;
    }
    
     void hold(n n) {
            // stack=2 locals=2 len=4
        this.held = n;
        return;
    }
    
     void freeze(float float) {
            // stack=2 locals=2 len=4
        this.frozen = float;
        return;
    }
    
     boolean advance(t$u tu) {
            // stack=4 locals=5 len=39
        l2 = java/lang/System.nanoTime();
        // lcmp this.lastNanos <=> 0L
        if (cmp != 0) goto L18;
        goto L28;
          L18:
          L28:
        f4 = (float) l2 - this.lastNanos / 1000000000.0;
        // lcmp this.lastNanos <=> 0L
        if (cmp == 0) goto L49;
        if (Float.compare(f4, 0.0005000000237487257) >= 0) goto L49;
        return 0;
          L49:
        this.lastNanos = l2;
        tu.dt = f4;
        this.update(tu);
        return 1;
    }
    
     void update(t$u tu) {
            // stack=7 locals=37 len=1487
        if (this.settled == 0) goto L17;
        if (Float.compare(tu.dt, 0.5) <= 0) goto L21;
          L17:
        goto L22;
          L21:
          L22:
        i2 = 0;
        f3 = java/lang/Math.min(tu.dt, 0.10000000149011612);
        this.settled = 1;
        this.time = this.time + f3;
        if (tu.kind != dusk/feather/f$b.BUTTERFLY) goto L62;
        goto L63;
          L62:
          L63:
        i4 = 0;
        if (tu.kind != dusk/feather/f$b.MEMBRANE) goto L79;
        goto L80;
          L79:
          L80:
        i5 = 0;
        if (tu.ground != 0) goto L121;
        if (tu.elytra != 0) goto L121;
        if (tu.water != 0) goto L121;
        if (tu.flying != 0) goto L121;
        if (tu.seated != 0) goto L121;
        goto L122;
          L121:
          L122:
        i6 = 0;
        if (i6 == 0) goto L201;
        if (this.wasGround == 0) goto L188;
        if (Float.compare(tu.vy, 0.20000000298023224) <= 0) goto L188;
        if (tu.flapOnJump == 0) goto L188;
        if (i4 == 0) goto L165;
        goto L168;
          L165:
          L168:
        if (i4 == 0) goto L178;
        goto L179;
          L178:
          L179:
        dusk/feather/t.TAKE_OFF.beat(6, 2);
        this.phase = 0.7200000286102295;
          L188:
        this.airTime = this.airTime + f3;
        goto L273;
          L201:
        if (this.wasGround != 0) goto L268;
        if (tu.ground == 0) goto L268;
        if (Float.compare(this.airTime, 0.3499999940395355) <= 0) goto L268;
        this.raise.speed = this.raise.speed + 2.5999999046325684;
        this.fold.speed = this.fold.speed - 1.7999999523162842;
        this.shake = java/lang/Math.max(this.shake, 0.550000011920929);
          L268:
        this.airTime = 0.0f;
          L273:
        this.wasGround = tu.ground;
        if (tu.hurt == 0) goto L339;
        if (this.wasHurt != 0) goto L339;
        this.fold.speed = this.fold.speed + 3.200000047683716;
        this.raise.speed = this.raise.speed - 1.5;
        this.shake = java/lang/Math.max(this.shake, 0.699999988079071);
          L339:
        this.wasHurt = tu.hurt;
        if (tu.ground == 0) goto L390;
        if (Float.compare(tu.speed, 0.019999999552965164) >= 0) goto L390;
        if (tu.crouch != 0) goto L390;
        if (tu.seated != 0) goto L390;
        if (tu.water != 0) goto L390;
        goto L391;
          L390:
          L391:
        i7 = 0;
        if (i7 == 0) goto L408;
        goto L409;
          L408:
          L409:
        this.still + f3.still = 0.0f;
        if (i7 == 0) goto L615;
        if (Float.compare(this.still, 2.0f) <= 0) goto L615;
        this.nextShake = this.nextShake - f3;
        this.nextStretch = this.nextStretch - f3;
        this.nextLazy = this.nextLazy - f3;
        if (Float.compare(this.nextShake, 0.0f) > 0) goto L513;
        this.shake = 1.0f;
        this.raise.speed = this.raise.speed + 0.8999999761581421;
        this.fold.speed = this.fold.speed - 0.6000000238418579;
        this.nextShake = 7.0 + 8.0 * this.rand();
          L513:
        if (Float.compare(this.nextStretch, 0.0f) > 0) goto L550;
        if (tu.restOpen != 0) goto L550;
        this.stretch = 1.0f;
        this.nextStretch = 26.0 + 18.0 * this.rand();
          L550:
        if (Float.compare(this.nextLazy, 0.0f) > 0) goto L615;
        if (tu.restOpen == 0) goto L615;
        if (i4 == 0) goto L578;
        goto L581;
          L578:
          L581:
        if (i4 == 0) goto L590;
        goto L591;
          L590:
          L591:
        dusk/feather/t.LAZY.beat(4, 1);
        this.phase = 0.6000000238418579;
        this.nextLazy = 7.0 + 8.0 * this.rand();
          L615:
        this.shake = java/lang/Math.max(0.0f, this.shake - f3 * 1.25);
        this.stretch = java/lang/Math.max(0.0f, this.stretch - f3 / 2.200000047683716);
        f10 = 0.0f;
        f12 = 0.0f;
        f13 = 0.0f;
        f14 = 0.0f;
        f15 = 0.0f;
        f16 = 0.0f;
        i17 = tu.restOpen;
        if (Float.compare(this.actionLeft, 0.0f) <= 0) goto L691;
        goto L692;
          L691:
          L692:
        o18 = null;
        this.actionLeft = this.actionLeft - f3;
        if (o18 != dusk/feather/t$b.SPREAD) goto L715;
        i17 = 1;
          L715:
        if (tu.elytra != 0) goto L730;
        if (o18 != dusk/feather/t$b.GLIDE) goto L908;
          L730:
        if (tu.elytra == 0) goto L753;
        goto L754;
          L753:
          L754:
        f19 = 0.0f;
        f8 = dusk/feather/t.lerp(6.0, -14.0, f19) * 0.01745329238474369;
        f9 = dusk/feather/t.lerp(7.0, 12.0, f19) * 0.01745329238474369;
        f10 = -0.13962633907794952;
        f11 = dusk/feather/t.lerp(0.03999999910593033, 0.550000011920929, f19);
        f13 = 0.3499999940395355 * 1.0f - f19;
        f14 = 0.07999999821186066;
        f16 = -0.10471975803375244;
        if (tu.elytra == 0) goto L905;
        f20 = java/lang/Math.max(0.0f, tu.vy) * 8.0 + java/lang/Math.max(0.0f, tu.speed - this.lastSpeed) * 25.0;
        if (Float.compare(f20, 0.11999999731779099) <= 0) goto L905;
        if (this.beat == null) goto L886;
        if (Float.compare(this.beatsLeft, 1.0f) >= 0) goto L905;
          L886:
        if (i4 == 0) goto L898;
        goto L901;
          L898:
          L901:
        dusk/feather/t.FLUTTER.beat(dusk/feather/t.CLIMB, 2);
          L905:
        goto L1321;
          L908:
        if (tu.flying == 0) goto L989;
        f8 = 0.24434609711170197;
        f9 = 2.0f + java/lang/Math.min(20.0, tu.speed * 30.0) * 0.01745329238474369;
        f11 = 0.07999999821186066;
        f13 = 0.30000001192092896;
        if (this.beat == null) goto L967;
        if (Float.compare(this.beatsLeft, 1.0f) >= 0) goto L1321;
          L967:
        if (i4 == 0) goto L979;
        goto L982;
          L979:
          L982:
        dusk/feather/t.FLUTTER.beat(dusk/feather/t.HOVER, 3);
        goto L1321;
          L989:
        if (i6 == 0) goto L1109;
        if (Float.compare(this.airTime, 0.2199999988079071) <= 0) goto L1109;
        f19 = dusk/feather/t.smooth(0.5, 1.399999976158142, (-tu.vy));
        f8 = dusk/feather/t.lerp(20.0, 46.0, f19) * 0.01745329238474369;
        f9 = dusk/feather/t.lerp(10.0, 26.0, f19) * 0.01745329238474369;
        f10 = dusk/feather/t.lerp(0.0f, 8.0, f19) * 0.01745329238474369;
        f11 = dusk/feather/t.lerp(0.10000000149011612, 0.03999999910593033, f19);
        f13 = dusk/feather/t.lerp(0.4000000059604645, 0.800000011920929, f19);
        f14 = dusk/feather/t.lerp(0.05000000074505806, 0.14000000059604645, f19);
        f16 = -0.13962633907794952;
        goto L1321;
          L1109:
        if (tu.water != 0) goto L1123;
        if (tu.seated == 0) goto L1137;
          L1123:
        f8 = 0.0f;
        f9 = 0.10471975803375244;
        f11 = 1.0f;
        goto L1321;
          L1137:
        if (tu.crouch == 0) goto L1165;
        f8 = -0.05235987901687622;
        f9 = 0.03490658476948738;
        f10 = -0.0872664600610733;
        f11 = 1.0f;
        goto L1321;
          L1165:
        if (i17 == 0) goto L1269;
        if (o18 == dusk/feather/t$b.FOLD) goto L1269;
        f19 = java/lang/Math.min(1.0f, tu.speed * 6.0);
        f8 = dusk/feather/t.lerp(24.0, 12.0, f19) * 0.01745329238474369;
        f9 = dusk/feather/t.lerp(14.0, 22.0, f19) * 0.01745329238474369;
        f11 = dusk/feather/t.lerp(0.05999999865889549, 0.3799999952316284, f19);
        f12 = 0.03490658476948738;
        f13 = dusk/feather/t.lerp(0.25, 0.0f, f19);
        f14 = 0.019999999552965164;
        f15 = 0.10471975803375244;
        f16 = -0.1745329201221466;
        goto L1321;
          L1269:
        if (tu.sprint == 0) goto L1281;
        goto L1283;
          L1281:
          L1283:
        f8 = (float) -6 * 0.01745329238474369;
        if (tu.sprint == 0) goto L1301;
        goto L1302;
          L1301:
          L1302:
        f9 = (float) 4 * 0.01745329238474369;
        f10 = -0.06981316953897476;
        f11 = 1.0f;
        f13 = -0.20000000298023224;
          L1321:
        if (i4 == 0) goto L1439;
        if (tu.elytra != 0) goto L1439;
        if (tu.flying != 0) goto L1439;
        if (i6 != 0) goto L1439;
        f19 = 0.5 + 0.5 * (float) java/lang/Math.sin((double) this.time * 0.5);
        if (i17 == 0) goto L1404;
        f8 = dusk/feather/t.lerp(28.0, 36.0, f19) * 0.01745329238474369;
        f9 = dusk/feather/t.lerp(16.0, 34.0, f19) * 0.01745329238474369;
        goto L1436;
          L1404:
        f8 = dusk/feather/t.lerp(62.0, 48.0, f19) * 0.01745329238474369;
        f9 = dusk/feather/t.lerp(72.0, 52.0, f19) * 0.01745329238474369;
          L1436:
        f11 = 0.0f;
          L1439:
        if (Float.compare(this.stretch, 0.0f) <= 0) goto L1522;
        if (i4 != 0) goto L1522;
        f19 = (float) java/lang/Math.sin(3.141592653589793 * (double) java/lang/Math.min(1.0f, 1.0f - this.stretch * 1.149999976158142));
        f11 = dusk/feather/t.lerp(f11, 0.30000001192092896, f19);
        f8 = f8 + 0.3839724361896515 * f19;
        f9 = f9 + 0.1745329201221466 * f19;
        f13 = f13 + 0.6000000238418579 * f19;
          L1522:
        this.breath = this.breath + f3 * 0.23000000417232513;
        f19 = (float) java/lang/Math.sin((double) this.breath * 6.2831854820251465);
        if (i17 == 0) goto L1563;
        goto L1566;
          L1563:
          L1566:
        f8 = 2.4000000953674316 + 1.100000023841858 * 0.01745329238474369 * f19;
        if (i17 == 0) goto L1588;
        goto L1591;
          L1588:
          L1591:
        f11 = 0.019999999552965164 - 0.012000000104308128 * f19 + 1.0f;
        if (tu.ground == 0) goto L1665;
        if (Float.compare(tu.walkSpeed, 0.05000000074505806) <= 0) goto L1665;
        f20 = (float) java/lang/Math.sin((double) tu.walk * 0.6661999821662903 * 2.0f) * java/lang/Math.min(1.0f, tu.walkSpeed);
        f8 = f8 + 0.03839724510908127 * f20;
        f9 = f9 + 0.02617993950843811 * f20;
          L1665:
        f20 = this.beat;
        if (f20 == null) goto L1689;
        if (Float.compare(this.beatsLeft, 0.0f) <= 0) goto L1689;
        goto L1690;
          L1689:
          L1690:
        f21 = 0.0f;
        if (Float.compare(f21, this.amp) <= 0) goto L1721;
        goto L1724;
          L1721:
          L1724:
        this.amp.amp = f21 - this.amp + 1.0f * java/lang/Math.min(f3, 9.0 * 3.5);
        if (f20 == null) goto L1762;
        if (i4 != 0) goto L1762;
        f11 = dusk/feather/t.lerp(f11, 0.05000000074505806, java/lang/Math.max(f21, this.amp));
          L1762:
        f22 = dusk/feather/t.clamp(tu.yawRate * 0.05999999865889549, -0.3799999952316284, 0.3799999952316284);
        if (i2 == 0) goto L1824;
        this.raise.value = f8;
        this.stroke.value = f9;
        this.twist.value = f10;
        this.fold.value = dusk/feather/t.clamp01(f11);
          L1824:
        f23 = 0.0f;
          L1827:
        if (Float.compare(f23, f3) >= 0) goto L1968;
        f24 = java/lang/Math.min(0.004166666883975267, f3 - f23);
        this.raise.step(f8, f24);
        this.stroke.step(f9, f24);
        this.twist.step(f10, f24);
        this.fold.step(dusk/feather/t.clamp01(f11), f24);
        this.sweep.step(f12, f24);
        this.fan.step(f13, f24);
        this.curl.step(f14, f24);
        this.elbowBend.step(f15, f24);
        this.wristBend.step(f16, f24);
        this.turn.step(f22, f24);
        f23 = f23 + 0.004166666883975267;
        goto L1827;
          L1968:
        f23 = 0.0f;
        f24 = 0.0f;
        f25 = 0.0f;
        f26 = 0.0f;
        f27 = 0.0f;
        f28 = 0.0f;
        if (f20 == null) goto L2360;
        if (Float.compare(this.amp, 0.0020000000949949026) <= 0) goto L2360;
        this.phase = this.phase + f3 * f20.hz;
        if (Float.compare(this.phase, 1.0f) < 0) goto L2047;
        this.phase = this.phase - 1.0f;
        this.beatsLeft = this.beatsLeft - 1.0f;
          L2047:
        if (Float.compare(this.phase, f20.down) >= 0) goto L2064;
        goto L2065;
          L2064:
          L2065:
        i31 = 0;
        if (i31 == 0) goto L2100;
        f30 = this.phase / f20.down;
        f29 = (float) java/lang/Math.cos(3.141592653589793 * (double) f30);
        goto L2134;
          L2100:
        f30 = this.phase - f20.down / 1.0f - f20.down;
        f29 = (-(float) java/lang/Math.cos(3.141592653589793 * (double) f30));
          L2134:
        f32 = (float) java/lang/Math.sin(3.141592653589793 * (double) f30);
        f33 = this.amp;
        f23 = f33 * f20.raise * f29 + f20.raiseAt * 0.01745329238474369;
        if (i31 == 0) goto L2198;
        goto L2201;
          L2198:
          L2201:
        f24 = f20.stroke * 0.800000011920929 * f29 * -0.4000000059604645 + 0.4000000059604645 * f32 + f20.strokeAt * 0.01745329238474369;
        if (i31 == 0) goto L2227;
        goto L2238;
          L2227:
          L2238:
        f25 = f33 * f20.fold * f32;
        if (i31 == 0) goto L2256;
        goto L2264;
          L2256:
          L2264:
        f26 = -0.30000001192092896 * f32 * f20.fan * f32;
        if (i31 == 0) goto L2285;
        goto L2288;
          L2285:
          L2288:
        f27 = f32 * (-f32) * 0.01745329238474369;
        if (i31 == 0) goto L2312;
        goto L2318;
          L2312:
          L2318:
        f28 = f32 * -0.5 * f32;
        f23 = f23 - f33 * this.raise.value * 0.6000000238418579;
        f24 = f24 - f33 * this.stroke.value * 0.6000000238418579;
        goto L2382;
          L2360:
        if (Float.compare(this.amp, 0.0020000000949949026) > 0) goto L2382;
        this.beat = null;
        this.phase = 0.7200000286102295;
          L2382:
        if (Float.compare(this.shake, 0.0f) <= 0) goto L2407;
        goto L2408;
          L2407:
          L2408:
        f29 = 0.0f;
        f30 = this.raise.value + f23;
        i31 = this.stroke.value + f24;
        if (i2 != 0) goto L2585;
        if (Float.compare(f3, 0.0f) <= 0) goto L2585;
        f32 = f30 - this.lastRaise / f3;
        f33 = i31 - this.lastStroke / f3;
        f34 = 0.0f;
          L2469:
        if (Float.compare(f34, f3) >= 0) goto L2585;
        f35 = java/lang/Math.min(0.004166666883975267, f3 - f34);
        this.lagRaise.step(dusk/feather/t.clamp(f32 * 0.03500000014901161, -0.44999998807907104, 0.44999998807907104), f35);
        this.lagStroke.step(dusk/feather/t.clamp((-f33) * 0.029999999329447746, -0.4000000059604645, 0.4000000059604645), f35);
        if (tu.elytra == 0) goto L2568;
        goto L2569;
          L2568:
          L2569:
        dusk/feather/t.clamp((-f33) * 0.05999999865889549, -0.800000011920929, 0.800000011920929).step(0.25 + 0.0f, f35);
        f34 = f34 + 0.004166666883975267;
        goto L2469;
          L2585:
        this.lastRaise = f30;
        this.lastStroke = i31;
        this.lastSpeed = tu.speed;
        f32 = 0;
          L2608:
        if (f32 >= 2) goto L3042;
        if (f32 != 0) goto L2626;
        goto L2630;
          L2626:
          L2630:
        f33 = this.right;
        if (f32 != 0) goto L2641;
        goto L2643;
          L2641:
          L2643:
        f34 = -1.0;
        f35 = (float) java/lang/Math.sin((double) this.time * 0.3700000047683716 + (float) f32 * 2.0999999046325684) * 0.8999999761581421 * 0.01745329238474369;
        f33.raise = f30 + f35;
        f33.stroke = i31 + f34 * this.turn.value + f35 * 0.6000000238418579;
        f33.twist = this.twist.value + f27;
        f33.fold = dusk/feather/t.clamp01(this.fold.value + f25 - f29 * 0.07999999821186066);
        f33.sweep = this.sweep.value;
        f33.fan = this.fan.value + f26 + f29 * 0.30000001192092896;
        f33.curl = this.curl.value + f28;
        f33.elbowBend = this.elbowBend.value;
        f33.wristBend = this.wristBend.value;
        f33.lagRaise = this.lagRaise.value;
        f33.lagStroke = this.lagStroke.value;
        if (f32 != 0) goto L2858;
        goto L2860;
          L2858:
          L2860:
        f29.ruffle = 1.0f * 0.8999999761581421;
        if (tu.elytra != 0) goto L2878;
        if (i6 == 0) goto L2906;
          L2878:
        goto L2920;
          L2906:
        if (tu.flying == 0) goto L2919;
        goto L2920;
          L2919:
          L2920:
        0.30000001192092896.flutter = 0.0f;
        if (i5 == 0) goto L2940;
        goto L2960;
          L2940:
        if (i4 == 0) goto L2959;
        goto L2960;
          L2959:
          L2960:
        this.billow.value * 0.4000000059604645.billow = 0.0f;
        f33.clock = this.time + (float) f32 * 0.3700000047683716;
        if (this.held == null) goto L3010;
        f36 = f33.clock;
        f33.set(this.held);
        f33.clock = f36;
          L3010:
        if (Float.compare(this.frozen, 0.0f) < 0) goto L3036;
        f33.clock = this.frozen + (float) f32 * 0.3700000047683716;
          L3036:
        f32 += 1;
        goto L2608;
          L3042:
        return;
    }
    
    private void beat(t$v tv, int int) {
            // stack=3 locals=3 len=23
        if (this.beat != tv) goto L19;
        if (Float.compare(this.amp, 0.05000000074505806) >= 0) goto L25;
          L19:
        this.phase = 0.7200000286102295;
          L25:
        this.beat = tv;
        this.beatsLeft = java/lang/Math.max(this.beatsLeft, (float) int);
        return;
    }
    
    private float rand() {
            // stack=3 locals=1 len=18
        this.seed = this.seed * 1103515245 + 12345;
        return (float) this.seed >>> 8 & 65535 / 65535.0;
    }
    
    private static float smooth(float float, float float2, float float3) {
            // stack=4 locals=4 len=19
        f3 = dusk/feather/t.clamp01(float3 - float / float2 - float);
        return f3 * f3 * 3.0 - 2.0f * f3;
    }
    
    private static float clamp(float float, float float2, float float3) {
            // stack=2 locals=3 len=10
        if (Float.compare(float, float2) >= 0) goto L10;
        goto L15;
          L10:
          L15:
        return java/lang/Math.min(float, float3);
    }
    
    private static float clamp01(float float) {
            // stack=2 locals=1 len=10
        if (Float.compare(float, 0.0f) >= 0) goto L10;
        goto L15;
          L10:
          L15:
        return java/lang/Math.min(float, 1.0f);
    }
    
    private static float lerp(float float, float float2, float float3) {
            // stack=3 locals=3 len=8
        return float + float2 - float * float3;
    }
    
    static void <clinit>() {
            // stack=12 locals=0 len=71
        new dusk/feather/t$v(2.299999952316284, 36.0, 16.0, 20.0, 2.0f, 0.3199999928474426, 0.8999999761581421, 14.0, 0.11999999731779099, 0.4399999976158142);
        dusk/feather/t.TAKE_OFF = new dusk/feather/t$v(2.299999952316284, 36.0, 16.0, 20.0, 2.0f, 0.3199999928474426, 0.8999999761581421, 14.0, 0.11999999731779099, 0.4399999976158142);
        new dusk/feather/t$v(1.4500000476837158, 32.0, 16.0, 22.0, 0.0f, 0.30000001192092896, 0.800000011920929, 12.0, 0.10000000149011612, 0.46000000834465027);
        dusk/feather/t.HOVER = new dusk/feather/t$v(1.4500000476837158, 32.0, 16.0, 22.0, 0.0f, 0.30000001192092896, 0.800000011920929, 12.0, 0.10000000149011612, 0.46000000834465027);
        new dusk/feather/t$v(1.7999999523162842, 7.0, 6.0, 30.0, 6.0, 0.30000001192092896, 0.800000011920929, 10.0, 0.11999999731779099, 0.44999998807907104);
        dusk/feather/t.CLIMB = new dusk/feather/t$v(1.7999999523162842, 7.0, 6.0, 30.0, 6.0, 0.30000001192092896, 0.800000011920929, 10.0, 0.11999999731779099, 0.44999998807907104);
        new dusk/feather/t$v(1.0499999523162842, 16.0, 24.0, 10.0, 14.0, 0.11999999731779099, 0.5, 6.0, 0.05000000074505806, 0.5);
        dusk/feather/t.LAZY = new dusk/feather/t$v(1.0499999523162842, 16.0, 24.0, 10.0, 14.0, 0.11999999731779099, 0.5, 6.0, 0.05000000074505806, 0.5);
        new dusk/feather/t$v(6.5, 10.0, 30.0, 42.0, 30.0, 0.0f, 0.0f, 8.0, 0.05000000074505806, 0.5);
        dusk/feather/t.FLUTTER = new dusk/feather/t$v(6.5, 10.0, 30.0, 42.0, 30.0, 0.0f, 0.0f, 8.0, 0.05000000074505806, 0.5);
        return;
    }
}
