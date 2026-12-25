// === dusk/air/Powder   (dusk/air/Powder.class)
final class Powder extends java/lang/Object {
    static final int N;
    static final Powder$Cap[] caps;
    static final Powder$Puff[] dust;
    static final Random rng;
    static float now;
    static float scan;
    static int index;
    static class_638 world;
    static float variant;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void reset() {
            // stack=2 locals=0 len=11
        java/util/Arrays.fill(dusk/air/Powder.caps, null);
        java/util/Arrays.fill(dusk/air/Powder.dust, null);
        dusk/air/Powder.world = null;
        dusk/air/Powder.scan = -1.0;
        return;
    }
    
    static float rand() {
            // stack=1 locals=0 len=3
        return dusk/air/Powder.rng.nextFloat();
    }
    
    static float clamp(float float) {
            // stack=3 locals=1 len=6
        return java/lang/Math.min(1.0f, java/lang/Math.max(0.0f, float));
    }
    
    static float growth(Powder$Cap powderCap, float float) {
            // stack=4 locals=2 len=19
        return dusk/air/Powder.clamp(dusk/air/Powder.now - powderCap.born * 0.07999999821186066 + 0.14000000059604645 * float * 0.75 + powderCap.seed * 0.550000011920929);
    }
    
    static void burst(Powder$Cap powderCap, double double, double double2, boolean boolean) {
            // stack=18 locals=11 len=165
        f6 = (float) java/lang/Math.atan2((double) powderCap.z + 0.5 - double2, (double) powderCap.x + 0.5 - double);
        i7 = 0;
          L31:
        if (boolean == 0) goto L43;
        goto L45;
          L43:
          L45:
        if (8 >= 23) goto L315;
        if (boolean == 0) goto L68;
        goto L74;
          L68:
          L74:
        f8 = dusk/air/Powder.rand() * 6.2829999923706055;
        if (i7 % 3 != 0) goto L87;
        goto L88;
          L87:
          L88:
        i9 = 0;
        if (boolean == 0) goto L109;
        goto L110;
          L109:
          L110:
        if (i9 == 0) goto L121;
        goto L122;
          L121:
          L122:
        f10 = 0.41999998688697815 * 1.0f;
        dusk/air/Powder.index = dusk/air/Powder.index + 1;
        if (i9 == 0) goto L218;
        goto L227;
          L218:
          L227:
        if (i9 == 0) goto L257;
        goto L266;
          L257:
          L266:
        if (i9 == 0) goto L283;
        goto L292;
          L283:
          L292:
        (double) powderCap.z + 0.18 + (double) dusk/air/Powder.rand() * 0.64 = new dusk/air/Powder$Puff((float) java/lang/Math.cos((double) f8) * f10, 0.23999999463558197 + dusk/air/Powder.rand() * 0.5199999809265137, 0.6000000238418579 + dusk/air/Powder.rand() * 2.5999999046325684, (float) java/lang/Math.sin((double) f8) * f10, dusk/air/Powder.now, 1.0499999523162842 + dusk/air/Powder.rand() * 0.6000000238418579, 0.41999998688697815 + dusk/air/Powder.rand() * 0.4399999976158142, 0.3199999928474426 + dusk/air/Powder.rand() * 0.3499999940395355, 0.02500000037252903 + dusk/air/Powder.rand() * 0.06499999761581421, i9);
        new dusk/air/Powder$Puff{}[(double) powderCap.x + 0.18 + (double) dusk/air/Powder.rand() * 0.64] = (double) powderCap.y + 0.06;
        dusk/air/Powder.index = dusk/air/Powder.index % dusk/air/Powder.dust.length;
        i7 += 1;
        goto L31;
          L315:
        return;
    }
    
    static void blast(double double, double double2, double double3, float float) {
            // stack=8 locals=19 len=86
        if (dusk/air/Powder.world != null) goto L7;
        return;
          L7:
        d7 = java/lang/Math.min(5.0, java/lang/Math.max(2.4, (double) float * 0.8));
        o9 = dusk/air/Powder.caps;
        i10 = o9.length;
        i11 = 0;
          L41:
        if (i11 >= i10) goto L166;
        o12 = o9[i11];
        if (o12 == null) goto L160;
        if (Float.compare(dusk/air/Powder.now - o12.born, 0.25) <= 0) goto L160;
        d13 = (double) o12.x + 0.5 - double;
        d15 = (double) o12.z + 0.5 - double3;
        d17 = (double) o12.y - double2;
        if (Double.compare(d13 * d13 + d17 * d17 + d15 * d15, d7 * d7) >= 0) goto L160;
        dusk/air/Powder.burst(o12, double, double3, 1);
        o12.born = dusk/air/Powder.now + 0.550000011920929;
          L160:
        i11 += 1;
        goto L41;
          L166:
        return;
    }
    
    static int hash(int int, int int2) {
            // stack=3 locals=3 len=24
        i2 = int * 73856093 + int2 * 19349663 + 931547;
        i2 = i2 ^ i2 >>> 16 * 73244475;
        return i2 ^ i2 >>> 16;
    }
    
    static boolean peak(int int, int int2) {
            // stack=3 locals=5 len=40
        i2 = dusk/air/Powder.hash(int, int2);
        i3 = -2;
          L9:
        if (i3 > 2) goto L65;
        i4 = -2;
          L18:
        if (i4 > 2) goto L59;
        if (i3 * i3 + i4 * i4 > 5) goto L53;
        if (dusk/air/Powder.hash(int + i3, int2 + i4) <= i2) goto L53;
        return 0;
          L53:
        i4 += 1;
        goto L18;
          L59:
        i3 += 1;
        goto L9;
          L65:
        return 1;
    }
    
    static void sample(int int, int int2, float float) {
            // stack=6 locals=11 len=245
        i3 = java/lang/Math.floorMod(int, 21) * 21 + java/lang/Math.floorMod(int2, 21);
        o4 = dusk/air/Powder.caps[i3];
        if (o4 == null) goto L56;
        if (o4.x != int) goto L47;
        if (o4.z == int2) goto L56;
          L47:
        o4 = null;
        dusk/air/Powder.caps[i3] = null;
          L56:
        if (dusk/air/Powder.world.method_33598(int, int2) != 0) goto L74;
        dusk/air/Powder.caps[i3] = null;
        return;
          L74:
        i5 = dusk/air/Powder.world.method_8624(net/minecraft/class_2902$class_2903.field_13197, int, int2);
        new net/minecraft/class_2338(int, i5, int2);
        o6 = new net/minecraft/class_2338(int, i5, int2);
        o7 = dusk/air/Powder.world.method_8320(o6);
        if (o7.method_26204() == net/minecraft/class_2246.field_10477) goto L147;
        i5 += 255;
        new net/minecraft/class_2338(int, i5, int2);
        o6 = new net/minecraft/class_2338(int, i5, int2);
        o7 = dusk/air/Powder.world.method_8320(o6);
          L147:
        if (o7.method_26204() != net/minecraft/class_2246.field_10477) goto L162;
        goto L163;
          L162:
          L163:
        i8 = 0;
        if (i8 == 0) goto L195;
        goto L200;
          L195:
          L200:
        f9 = (float) i5 + 1;
        if (o4 == null) goto L284;
        if (Float.compare(f9, o4.y) != 0) goto L228;
        if (i8 == o4.real) goto L284;
          L228:
        if (Float.compare(f9, o4.y) < 0) goto L252;
        if (o4.real == 0) goto L275;
        if (i8 != 0) goto L275;
          L252:
        if (Float.compare(dusk/air/Powder.now, o4.born + 0.18000000715255737) <= 0) goto L275;
        dusk/air/Powder.burst(o4, 0.0, 0.0, 0);
          L275:
        o4 = null;
        dusk/air/Powder.caps[i3] = null;
          L284:
        i10 = int * 73856093 ^ int2 * 19349663;
        i10 = i10 ^ i10 >>> 16 * 73244475;
        i10 = i10 ^ i10 >>> 16;
        if (i8 != 0) goto L396;
        if (Float.compare((float) i10 & 65535 / 65536.0, float) >= 0) goto L353;
        if (o7.method_26206(dusk/air/Powder.world, o6, net/minecraft/class_2350.field_11036) != 0) goto L396;
          L353:
        if (o4 == null) goto L389;
        if (o7.method_26215() == 0) goto L389;
        if (Float.compare(dusk/air/Powder.now, o4.born + 0.18000000715255737) <= 0) goto L389;
        dusk/air/Powder.burst(o4, 0.0, 0.0, 0);
          L389:
        dusk/air/Powder.caps[i3] = null;
        return;
          L396:
        if (o4 != null) goto L486;
        new dusk/air/Powder$Cap();
        o4 = new dusk/air/Powder$Cap();
        dusk/air/Powder.caps[i3] = new dusk/air/Powder$Cap();
        o4.x = int;
        o4.z = int2;
        o4.y = f9;
        o4.real = i8;
        o4.pile = dusk/air/Powder.peak(int, int2);
        o4.seed = (float) i10 >>> 16 / 65536.0;
        if (i8 == 0) goto L481;
        goto L482;
          L481:
          L482:
        dusk/air/Powder.now.born = 1.7999999523162842 - 0.0f;
          L486:
        return;
    }
    
    static void emit(float float, float float2, float float3, float float4, int int, float float5, float float6, float float7) {
            // stack=20 locals=8 len=31
        if (int != 7) goto L21;
        goto L22;
          L21:
          L22:
        dusk/air/u.emit(float2, float3, float4, int, float5, dusk/air/Powder.variant, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.9100000262260437 * float7, 0.9649999737739563 * float7, float7, float6, 0.0f, 0.0f, 0.0f, 0.0f);
        return;
    }
    
    static void draw(class_638 class_638, double double, double double2, double double3, float float, float float2) {
            // stack=8 locals=23 len=306
        o9 = dusk/Atmosphere.WEATHER;
        if (o9.enabled() == 0) goto L41;
        if (o9.ground.enabled() == 0) goto L41;
        if ('Snow'.equals(o9.mode.get()) != 0) goto L51;
          L41:
        if (dusk/air/Powder.world == null) goto L50;
        dusk/air/Powder.reset();
          L50:
        return;
          L51:
        if (dusk/air/Powder.world != class_638) goto L67;
        if (Float.compare(float, dusk/air/Powder.now) >= 0) goto L74;
          L67:
        dusk/air/Powder.reset();
        dusk/air/Powder.world = class_638;
          L74:
        dusk/air/Powder.now = float;
        f10 = o9.coverage.floatValue();
        f11 = o9.intensity.floatValue();
        if (Float.compare(float, dusk/air/Powder.scan) < 0) goto L173;
        dusk/air/Powder.scan = float + 0.05000000074505806;
        i12 = -10;
          L121:
        if (i12 > 10) goto L173;
        i13 = -10;
          L132:
        if (i13 > 10) goto L167;
        dusk/air/Powder.sample((int) java/lang/Math.floor(double) + i12, (int) java/lang/Math.floor(double3) + i13, f10);
        i13 += 1;
        goto L132;
          L167:
        i12 += 1;
        goto L121;
          L173:
        i12 = dusk/air/Powder.dust;
        i13 = i12.length;
        i14 = 0;
          L186:
        if (i14 >= i13) goto L392;
        o15 = i12[i14];
        if (o15 == null) goto L386;
        f16 = float - o15.born;
        f17 = f16 / o15.life;
        if (Float.compare(f17, 1.0f) < 0) goto L235;
        goto L386;
          L235:
        if (o15.cloud == 0) goto L257;
        goto L260;
          L257:
          L260:
        f18 = 0.20999999344348907 - 5.800000190734863 * f16 * f16;
        if (o15.cloud == 0) goto L337;
        goto L344;
          L337:
          L344:
        if (o15.cloud == 0) goto L358;
        goto L360;
          L358:
          L360:
        if (o15.cloud == 0) goto L379;
        goto L380;
          L379:
          L380:
        dusk/air/Powder.emit(o15.radius, 0.3400000035762787 + f17 * 1.0f - f17 * f17, 8, 9, 0.0f, 1.0f - f17, 0.3100000023841858 * 1.0f, float2);
          L386:
        i14 += 1;
        goto L186;
          L392:
        i12 = dusk/air/Powder.caps;
        i13 = i12.length;
        i14 = 0;
          L405:
        if (i14 >= i13) goto L635;
        o15 = i12[i14];
        if (o15 == null) goto L629;
        f16 = (float) (double) o15.x + 0.5 - double;
        f17 = (float) (double) o15.z + 0.5 - double3;
        f18 = (float) (double) o15.y - double2 + 0.004000000189989805;
        f19 = dusk/air/Powder.clamp(100.0 - f16 * f16 - f17 * f17 - f18 * f18 / 32.0);
        if (Float.compare(f19, 0.0f) == 0) goto L629;
        if (Float.compare(f18, 0.11999999731779099) <= 0) goto L519;
        goto L629;
          L519:
        if (o15.pile != 0) goto L530;
        goto L629;
          L530:
        f20 = dusk/air/Powder.clamp(dusk/air/Powder.now - o15.born - 0.949999988079071 * 0.054999999701976776 + 0.07500000298023224 * f11);
        if (Float.compare(f20, 0.02500000037252903) >= 0) goto L570;
        goto L629;
          L570:
        f21 = 0.125 + 0.11999999731779099 * o15.seed * f20;
        f22 = f19 * dusk/air/Powder.clamp(f20 * 4.0);
        dusk/air/Powder.variant = o15.seed;
        dusk/air/Powder.emit(f16, f18, f17, 0.4950000047683716, 7, f21, f22, float2);
          L629:
        i14 += 1;
        goto L405;
          L635:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=11
        /* new dusk/air/Powder$Cap[] */
        dusk/air/Powder.caps = new array;
        /* new dusk/air/Powder$Puff[] */
        dusk/air/Powder.dust = new array;
        new java/util/Random();
        dusk/air/Powder.rng = new java/util/Random();
        return;
    }
}
