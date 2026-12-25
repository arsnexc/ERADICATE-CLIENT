// === dusk/wave/i   (dusk/wave/i.class)
final class i extends java/lang/Object {
    static final int MAX_WAVES;
    static final int GRID;
    private static final double FALL_LEAST;
    private static final double FALL_MOST;
    private static final double STEP_DISTANCE;
    private static final double OTHERS_RANGE;
    static final List waves;
    private static final v GROUND;
    private static final Int2ObjectMap footings;
    private static class_638 lastLevel;
    static double clock;
    private static long lastFrame;
    private static boolean framed;
    static final Matrix4f viewProj;
    static final Matrix4f inverse;
    static float focal;
    static double camX;
    static double camY;
    static double camZ;
    static GpuBufferSlice fog;
    static boolean shaders;
    static int originX;
    static int originZ;
    static int baseY;
    static final float[] tops;
    static final float[] sinks;
    static final float[] shines;
    static final float[] hues;
    private static final float[] weights;
    static int boxX0;
    static int boxZ0;
    static int boxX1;
    static int boxZ1;
    static float deepest;
    static float highest;
    static boolean moving;
    private static double frozenAge;
    private static boolean demo;
    private static double lastDemo;
    private static float demoFall;
    private static boolean watchAll;
    private static String lastError;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void onLand(class_1297 class_1297, double double) {
            // stack=8 locals=4 len=22
        o3 = net/minecraft/class_310.method_1551();
        if (class_1297 != o3.field_1724) goto L28;
        if (dusk/Wave.SHOCKWAVE.enabled() == 0) goto L28;
        if (class_1297.method_7325() == 0) goto L29;
          L28:
        return;
          L29:
        dusk/wave/i.land(class_1297.method_23317(), class_1297.method_23318(), class_1297.method_23321(), double);
        return;
    }
    
    static void onStep(class_1297 class_1297) {
            // stack=6 locals=2 len=28
        o1 = net/minecraft/class_310.method_1551();
        if (class_1297 != o1.field_1724) goto L47;
        if (class_1297.method_24828() == 0) goto L47;
        if (dusk/Wave.SHOCKWAVE.enabled() == 0) goto L47;
        if (dusk/Wave.SHOCKWAVE.steps.enabled() == 0) goto L47;
        if (class_1297.method_7325() == 0) goto L48;
          L47:
        return;
          L48:
        dusk/wave/i.step(class_1297.method_23317(), class_1297.method_23318(), class_1297.method_23321());
        return;
    }
    
    static void onBlast(class_243 class_243, float float) {
            // stack=15 locals=7 len=77
        o2 = net/minecraft/class_310.method_1551();
        o3 = dusk/Wave.SHOCKWAVE;
        if (o3.enabled() == 0) goto L57;
        if (o3.blasts.enabled() == 0) goto L57;
        if (o2.field_1687 == null) goto L57;
        if (o2.field_1724 == null) goto L57;
        if (Double.compare(o2.field_1724.method_73189().method_1025(class_243), 2304.0) <= 0) goto L58;
          L57:
        return;
          L58:
        d4 = dusk/wave/i.ground(o2.field_1687, class_243, (double) float + 2.0);
        if (java/lang/Double.isNaN(d4) == 0) goto L83;
        return;
          L83:
        f6 = java/lang/Math.clamp(float / 4.0, 0.5, 1.600000023841858);
        new dusk/wave/d$h(class_243.field_1352, class_243.field_1350, d4, dusk/wave/i.clock, o3.size.floatValue() * 5.0 + 5.0 * f6, o3.strength.floatValue() * 0.20000000298023224 + 0.09000000357627869 * f6, dusk/wave/i.hue(), 2);
        dusk/wave/i.spawn(new dusk/wave/d$h(class_243.field_1352, class_243.field_1350, d4, dusk/wave/i.clock, o3.size.floatValue() * 5.0 + 5.0 * f6, o3.strength.floatValue() * 0.20000000298023224 + 0.09000000357627869 * f6, dusk/wave/i.hue(), 2));
        return;
    }
    
    static void land(double double, double double2, double double3, double double4) {
            // stack=14 locals=12 len=50
        if (Double.compare(double4, 0.6) >= 0) goto L10;
        return;
          L10:
        o8 = dusk/Wave.SHOCKWAVE;
        f9 = (float) java/lang/Math.clamp(double4 - 0.6 / 5.4, 0.0, 1.0);
        f10 = o8.size.floatValue() * 3.4000000953674316 + 7.0 * f9;
        f11 = o8.strength.floatValue() * 0.1599999964237213 + 0.14000000059604645 * f9;
        new dusk/wave/d$h(double, double3, double2, dusk/wave/i.clock, f10, f11, dusk/wave/i.hue(), 0);
        dusk/wave/i.spawn(new dusk/wave/d$h(double, double3, double2, dusk/wave/i.clock, f10, f11, dusk/wave/i.hue(), 0));
        return;
    }
    
    static void step(double double, double double2, double double3) {
            // stack=14 locals=6 len=17
        new dusk/wave/d$h(double, double3, double2, dusk/wave/i.clock, 1.25, dusk/Wave.SHOCKWAVE.strength.floatValue() * 0.07000000029802322, dusk/wave/i.hue(), 1);
        dusk/wave/i.spawn(new dusk/wave/d$h(double, double3, double2, dusk/wave/i.clock, 1.25, dusk/Wave.SHOCKWAVE.strength.floatValue() * 0.07000000029802322, dusk/wave/i.hue(), 1));
        return;
    }
    
    static void previewLand(class_1309 class_1309, double double) {
            // stack=8 locals=3 len=9
        dusk/wave/i.land(class_1309.method_23317(), class_1309.method_23318(), class_1309.method_23321(), double);
        return;
    }
    
    static void previewStep(class_1309 class_1309, double double, double double2) {
            // stack=8 locals=5 len=12
        dusk/wave/i.step(class_1309.method_23317() + double, class_1309.method_23318(), class_1309.method_23321() + double2);
        return;
    }
    
    static void previewBlast(class_1309 class_1309, double double, double double2) {
            // stack=14 locals=6 len=30
        o5 = dusk/Wave.SHOCKWAVE;
        new dusk/wave/d$h(class_1309.method_23317() + double, class_1309.method_23321() + double2, class_1309.method_23318(), dusk/wave/i.clock, o5.size.floatValue() * 10.0, o5.strength.floatValue() * 0.28999999165534973, dusk/wave/i.hue(), 2);
        dusk/wave/i.spawn(new dusk/wave/d$h(class_1309.method_23317() + double, class_1309.method_23321() + double2, class_1309.method_23318(), dusk/wave/i.clock, o5.size.floatValue() * 10.0, o5.strength.floatValue() * 0.28999999165534973, dusk/wave/i.hue(), 2));
        return;
    }
    
    private static void spawn(d$h dh) {
            // stack=2 locals=1 len=12
        if (dusk/wave/i.waves.size() < 48) goto L22;
        dusk/wave/i.waves.removeFirst();
          L22:
        dusk/wave/i.waves.add(dh);
        return;
    }
    
    private static float hue() {
            // stack=1 locals=0 len=3
        return java/util/concurrent/ThreadLocalRandom.current().nextFloat();
    }
    
    private static double ground(class_638 class_638, class_243 class_243, double double) {
            // stack=11 locals=5 len=30
        new net/minecraft/class_3959(class_243, class_243.method_1031(0.0, (-double), 0.0), net/minecraft/class_3959$class_3960.field_17558, net/minecraft/class_3959$class_242.field_1347, net/minecraft/class_3726.method_16194());
        o4 = class_638.method_17742(new net/minecraft/class_3959(class_243, class_243.method_1031(0.0, (-double), 0.0), net/minecraft/class_3959$class_3960.field_17558, net/minecraft/class_3959$class_242.field_1347, net/minecraft/class_3726.method_16194()));
        if (o4.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L53;
        if (o4.method_17780() == net/minecraft/class_2350.field_11036) goto L57;
          L53:
        return nan;
          L57:
        return o4.method_17784().field_1351;
    }
    
    private static void watchOthers(class_310 class_310, class_638 class_638) {
            // stack=3 locals=7 len=98
        o2 = dusk/Wave.SHOCKWAVE;
        if (o2.others.enabled() != 0) goto L20;
        if (dusk/wave/i.watchAll == 0) goto L27;
          L20:
        if (class_310.field_1724 != null) goto L36;
          L27:
        dusk/wave/i.footings.clear();
        return;
          L36:
        i3 = 0;
        if (dusk/wave/i.watchAll == 0) goto L126;
        o4 = class_638.method_18112().iterator();
          L55:
        if (o4.hasNext() == 0) goto L123;
        o5 = ((net/minecraft/class_1297) o4.next());
        if ((o5 instanceof net/minecraft/class_1309) == 0) goto L120;
        o6 = ((net/minecraft/class_1309) o5);
        if (o5 == class_310.field_1724) goto L120;
        dusk/wave/i.watch(class_310.field_1724, o6, o2.steps.enabled());
        i3 += 1;
          L120:
        goto L55;
          L123:
        goto L190;
          L126:
        o4 = class_638.method_18456().iterator();
          L137:
        if (o4.hasNext() == 0) goto L190;
        o5 = ((net/minecraft/class_742) o4.next());
        if (o5 == class_310.field_1724) goto L187;
        dusk/wave/i.watch(class_310.field_1724, o5, o2.steps.enabled());
        i3 += 1;
          L187:
        goto L137;
          L190:
        if (dusk/wave/i.footings.size() <= i3) goto L221;
        dusk/wave/i.footings.values().removeIf([lambda: test()]);
          L221:
        o4 = dusk/wave/i.footings.values().iterator();
          L236:
        if (o4.hasNext() == 0) goto L267;
        o5 = ((dusk/wave/i$f) o4.next());
        o5.seen = 0;
        goto L236;
          L267:
        return;
    }
    
    private static void watch(class_746 class_746, class_1309 class_1309, boolean boolean) {
            // stack=10 locals=16 len=155
        o3 = ((dusk/wave/i$f) dusk/wave/i.footings.get(class_1309.method_5628()));
        if (o3 != null) goto L42;
        new dusk/wave/i$f(class_1309);
        dusk/wave/i.footings.put(class_1309.method_5628(), new dusk/wave/i$f(class_1309));
        return;
          L42:
        o3.seen = 1;
        if (class_1309.field_6012 != o3.tick) goto L59;
        return;
          L59:
        o3.tick = class_1309.field_6012;
        d4 = class_1309.method_23317();
        d6 = class_1309.method_23318();
        d8 = class_1309.method_23321();
        i10 = class_1309.method_24828();
        if (class_1309.method_5756(class_746) != 0) goto L139;
        if (class_1309.method_7325() != 0) goto L139;
        if (class_1309.method_5765() != 0) goto L139;
        if (class_1309.method_5799() != 0) goto L139;
        if (class_1309.method_6128() != 0) goto L139;
        if (Double.compare(class_1309.method_5858(class_746), 2304.0) <= 0) goto L143;
          L139:
        goto L144;
          L143:
          L144:
        i11 = 0;
        if (i10 != 0) goto L184;
        if (o3.grounded == 0) goto L164;
        goto L173;
          L164:
          L173:
        d6.peak = java/lang/Math.max(o3.peak, d6);
        o3.walked = 0.0;
        goto L302;
          L184:
        if (o3.grounded != 0) goto L220;
        if (i11 != 0) goto L212;
        dusk/wave/i.land(d4, d6, d8, o3.peak - d6);
          L212:
        o3.walked = 0.0;
        goto L302;
          L220:
        d12 = d4 - o3.x;
        d14 = d8 - o3.z;
        o3.walked = o3.walked + java/lang/Math.sqrt(d12 * d12 + d14 * d14);
        if (Double.compare(o3.walked, 1.6666666666666667) <= 0) goto L302;
        o3.walked = o3.walked - 1.6666666666666667;
        if (boolean == 0) goto L302;
        if (i11 != 0) goto L302;
        dusk/wave/i.step(d4, d6, d8);
          L302:
        o3.grounded = i10;
        o3.x = d4;
        o3.z = d8;
        return;
    }
    
    static void clear() {
            // stack=1 locals=0 len=9
        dusk/wave/i.waves.clear();
        dusk/wave/i.footings.clear();
        dusk/wave/i.GROUND.clear();
        dusk/wave/i.moving = 0;
        return;
    }
    
    static void beginFrame(class_4184 class_4184, Matrix4fc matrix4fc, Matrix4fc matrix4fc2, GpuBufferSlice gpuBufferSlice) {
            // stack=2 locals=5 len=41
        dusk/wave/i.framed = dusk/Wave.SHOCKWAVE.enabled();
        if (dusk/wave/i.framed != 0) goto L16;
        return;
          L16:
        dusk/wave/i.viewProj.set(matrix4fc2).mul(matrix4fc);
        dusk/wave/i.viewProj.invert(dusk/wave/i.inverse);
        dusk/wave/i.focal = matrix4fc2.m11();
        o4 = class_4184.method_71156();
        dusk/wave/i.camX = o4.field_1352;
        dusk/wave/i.camY = o4.field_1351;
        dusk/wave/i.camZ = o4.field_1350;
        dusk/wave/i.fog = gpuBufferSlice;
        dusk/wave/i.shaders = 0;
        if (dusk/wave/i.shaders == 0) goto L102;
        if (dusk/wave/i.waves.isEmpty() != 0) goto L102;
          L102:
        return;
    }
    
    static void render(boolean boolean) {
            // stack=8 locals=11 len=137
        if (boolean != dusk/wave/i.cyberspace()) goto L11;
        if (0 == 0) goto L12;
          L11:
        return;
          L12:
        i1 = dusk/wave/i.framed;
        dusk/wave/i.framed = 0;
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1687;
        if (o3 == dusk/wave/i.lastLevel) goto L43;
        dusk/wave/i.lastLevel = o3;
        dusk/wave/i.clear();
          L43:
        if (i1 == 0) goto L51;
        if (o3 != null) goto L81;
          L51:
        if (dusk/wave/i.waves.isEmpty() == 0) goto L73;
        if (dusk/wave/i.footings.isEmpty() != 0) goto L76;
          L73:
        dusk/wave/i.clear();
          L76:
        dusk/wave/i.lastFrame = 0L;
        return;
          L81:
        l4 = java/lang/System.nanoTime();
        // lcmp dusk/wave/i.lastFrame <=> 0L
        if (cmp != 0) goto L98;
        goto L115;
          L98:
          L115:
        f6 = java/lang/Math.min((float) l4 - dusk/wave/i.lastFrame / 1000000000.0, 0.10000000149011612);
        dusk/wave/i.lastFrame = l4;
        if (Double.compare(dusk/wave/i.frozenAge, 0.0) >= 0) goto L147;
        if (o2.method_1493() != 0) goto L147;
        dusk/wave/i.clock = dusk/wave/i.clock + (double) f6;
          L147:
        dusk/wave/i.watchOthers(o2, o3);
        if (dusk/wave/i.demo == 0) goto L221;
        if (o2.field_1724 == null) goto L221;
        if (Double.compare(dusk/wave/i.frozenAge, 0.0) >= 0) goto L221;
        if (Double.compare(dusk/wave/i.clock - dusk/wave/i.lastDemo, 2.4) <= 0) goto L221;
        dusk/wave/i.lastDemo = dusk/wave/i.clock;
        dusk/wave/i.land(o2.field_1724.method_23317(), o2.field_1724.method_23318(), o2.field_1724.method_23321(), (double) dusk/wave/i.demoFall);
          L221:
        d7 = dusk/wave/i.clock;
        dusk/wave/i.waves.removeIf([lambda: test(d7)]);
        if (dusk/wave/i.waves.isEmpty() == 0) goto L258;
        dusk/wave/i.moving = 0;
        return;
          L258:
        dusk/wave/i.GROUND.tick(l4);
        dusk/wave/i.build(o3, d7);
        if (dusk/wave/i.moving == 0) goto L282;
        dusk/wave/f.draw(o2);
          L282:
        goto L323;
        o9 = 0.0f;
        o10 = o9.toString();
        if (o10.equals(dusk/wave/i.lastError) != 0) goto L323;
        dusk/wave/i.lastError = o10;
        dusk/Wave.LOGGER.error('Sober shockwave failed', o9);
          L323:
        return;
    }
    
    private static boolean cyberspace() {
            // stack=1 locals=0 len=2
        return 0;
    }
    
    static void build(class_638 class_638, double double) {
            // stack=9 locals=25 len=368
        i3 = (int) java/lang/Math.floor(dusk/wave/i.camX);
        i4 = (int) java/lang/Math.floor(dusk/wave/i.camZ);
        dusk/wave/i.originX = i3 - 32;
        dusk/wave/i.originZ = i4 - 32;
        dusk/wave/i.baseY = (int) java/lang/Math.floor(dusk/wave/i.camY);
        i5 = dusk/wave/i.boxZ0;
          L47:
        if (i5 > dusk/wave/i.boxZ1) goto L175;
        i6 = i5 * 64;
        java/util/Arrays.fill(dusk/wave/i.tops, i6 + dusk/wave/i.boxX0, i6 + dusk/wave/i.boxX1 + 1, nan);
        java/util/Arrays.fill(dusk/wave/i.sinks, i6 + dusk/wave/i.boxX0, i6 + dusk/wave/i.boxX1 + 1, 0.0f);
        java/util/Arrays.fill(dusk/wave/i.shines, i6 + dusk/wave/i.boxX0, i6 + dusk/wave/i.boxX1 + 1, 0.0f);
        java/util/Arrays.fill(dusk/wave/i.hues, i6 + dusk/wave/i.boxX0, i6 + dusk/wave/i.boxX1 + 1, 0.0f);
        java/util/Arrays.fill(dusk/wave/i.weights, i6 + dusk/wave/i.boxX0, i6 + dusk/wave/i.boxX1 + 1, 0.0f);
        i5 += 1;
        goto L47;
          L175:
        dusk/wave/i.boxZ0 = 64;
        dusk/wave/i.boxX0 = 64;
        dusk/wave/i.boxZ1 = 1;
        dusk/wave/i.boxX1 = 1;
        i5 = dusk/wave/i.waves.iterator();
          L202:
        if (i5.hasNext() == 0) goto L623;
        i6 = ((dusk/wave/d$h) i5.next());
        f7 = i6.extent() + 1.0f;
        i8 = java/lang/Math.max((int) java/lang/Math.floor(i6.x - (double) f7) - dusk/wave/i.originX, 0);
        i9 = java/lang/Math.min((int) java/lang/Math.floor(i6.x + (double) f7) - dusk/wave/i.originX, 63);
        i10 = java/lang/Math.max((int) java/lang/Math.floor(i6.z - (double) f7) - dusk/wave/i.originZ, 0);
        i11 = java/lang/Math.min((int) java/lang/Math.floor(i6.z + (double) f7) - dusk/wave/i.originZ, 63);
        if (i8 > i9) goto L202;
        if (i10 <= i11) goto L344;
        goto L202;
          L344:
        dusk/wave/i.boxX0 = java/lang/Math.min(dusk/wave/i.boxX0, i8);
        dusk/wave/i.boxZ0 = java/lang/Math.min(dusk/wave/i.boxZ0, i10);
        dusk/wave/i.boxX1 = java/lang/Math.max(dusk/wave/i.boxX1, i9);
        dusk/wave/i.boxZ1 = java/lang/Math.max(dusk/wave/i.boxZ1, i11);
        i12 = i10;
          L392:
        if (i12 > i11) goto L620;
        i13 = dusk/wave/i.originZ + i12;
        i14 = i8;
          L411:
        if (i14 > i9) goto L614;
        i15 = dusk/wave/i.originX + i14;
        i16 = i12 * 64 + i14;
        f17 = dusk/wave/i.tops[i16];
        if (java/lang/Float.isNaN(f17) == 0) goto L489;
        f17 = dusk/wave/i.GROUND.top(class_638, i15, i13, i6.floor);
        if (java/lang/Float.isNaN(f17) == 0) goto L481;
        goto L608;
          L481:
        dusk/wave/i.tops[i16] = f17;
          L489:
        d18 = (double) i15 + 0.5;
        d20 = (double) i13 + 0.5;
        f22 = dusk/wave/d.sink(i6, d18, d20, (double) f17, double);
        f23 = dusk/wave/d.shine(i6, d18, d20, (double) f17, double);
        dusk/wave/i.sinks[i16] = dusk/wave/i.sinks[i16] + f22;
        dusk/wave/i.shines[i16] = dusk/wave/i.shines[i16] + f23;
        f24 = java/lang/Math.abs(f22) + f23 * 0.05000000074505806;
        if (Float.compare(f24, dusk/wave/i.weights[i16]) <= 0) goto L608;
        dusk/wave/i.weights[i16] = f24;
        dusk/wave/i.hues[i16] = dusk/wave/d.turn(i6, d18, d20);
          L608:
        i14 += 1;
        goto L411;
          L614:
        i12 += 1;
        goto L392;
          L620:
        goto L202;
          L623:
        dusk/wave/i.deepest = 0.0f;
        dusk/wave/i.highest = 0.0f;
        dusk/wave/i.moving = 0;
        if (dusk/wave/i.boxX1 >= dusk/wave/i.boxX0) goto L645;
        return;
          L645:
        i5 = dusk/wave/i.boxZ0;
          L650:
        if (i5 > dusk/wave/i.boxZ1) goto L786;
        i6 = dusk/wave/i.boxX0;
          L663:
        if (i6 > dusk/wave/i.boxX1) goto L780;
        f7 = i5 * 64 + i6;
        i8 = java/lang/Math.clamp(dusk/wave/i.sinks[f7], -0.25, 0.44999998807907104);
        dusk/wave/i.sinks[f7] = i8;
        dusk/wave/i.shines[f7] = java/lang/Math.min(dusk/wave/i.shines[f7], 1.0f);
        dusk/wave/i.deepest = java/lang/Math.max(dusk/wave/i.deepest, i8);
        dusk/wave/i.highest = java/lang/Math.max(dusk/wave/i.highest, (-i8));
        if (Float.compare(java/lang/Math.abs(i8), 0.001500000013038516) > 0) goto L770;
        if (Float.compare(dusk/wave/i.shines[f7], 0.009999999776482582) <= 0) goto L774;
          L770:
        dusk/wave/i.moving = 1;
          L774:
        i6 += 1;
        goto L663;
          L780:
        i5 += 1;
        goto L650;
          L786:
        return;
    }
    
    private static /*syn*/ boolean lambda$render$1(double double, d$h dh) {
            // stack=3 locals=3 len=8
        if (dh.alive(double) != 0) goto L12;
        goto L13;
          L12:
          L13:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$watchOthers$0(i$f if) {
            // stack=1 locals=1 len=7
        if (if.seen != 0) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=51
        new java/util/ArrayList();
        dusk/wave/i.waves = new java/util/ArrayList();
        new dusk/wave/v();
        dusk/wave/i.GROUND = new dusk/wave/v();
        new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap();
        dusk/wave/i.footings = new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap();
        new org/joml/Matrix4f();
        dusk/wave/i.viewProj = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/wave/i.inverse = new org/joml/Matrix4f();
        dusk/wave/i.tops = new prim array;
        dusk/wave/i.sinks = new prim array;
        dusk/wave/i.shines = new prim array;
        dusk/wave/i.hues = new prim array;
        dusk/wave/i.weights = new prim array;
        dusk/wave/i.boxX0 = 64;
        dusk/wave/i.boxZ0 = 64;
        dusk/wave/i.boxX1 = 1;
        dusk/wave/i.boxZ1 = 1;
        java/util/Arrays.fill(dusk/wave/i.tops, nan);
        dusk/wave/i.frozenAge = -1.0;
        dusk/wave/i.demoFall = 3.0;
        return;
    }
}
