// === dusk/air/u   (dusk/air/u.class)
final class u extends java/lang/Object {
    private static final int CAPACITY;
    private static final int IMPACTS;
    private static final int MAX_QUADS;
    private static final int RAIN;
    private static final int SNOW;
    private static final int FIRE;
    private static final int RING;
    private static final int SNOW_REST;
    private static final int SPARK;
    private static final int BOLT;
    private static final int VERTEX;
    private static final int QUAD;
    private static final float TAU;
    private static final Random RANDOM;
    private static final u$r[] PARTICLES;
    private static final u$l[] IMPACT_POOL;
    private static final u$o TERRAIN;
    private static final float[] WEIGHTS;
    private static final float[] GEOMETRY;
    private static final int[] COLORS;
    private static final long[] ORDER;
    private static final long[] SORTED;
    private static final int[] BUCKETS;
    private static final float[] LIGHTNING;
    private static class_638 lastLevel;
    private static long lastNanos;
    private static float time;
    private static float fade;
    private static float air;
    private static float size;
    private static float range;
    private static float wind;
    private static float intensity;
    private static float lit;
    private static float boltAge;
    private static float strikeAfter;
    private static float flash;
    private static double camX;
    private static double camY;
    private static double camZ;
    private static double boltX;
    private static double boltY;
    private static double boltZ;
    private static float forwardX;
    private static float forwardY;
    private static float forwardZ;
    private static int count;
    private static int impactCursor;
    private static int quads;
    private static int boltSegments;
    private static int flashCount;
    private static boolean initialized;
    private static boolean devStrike;
    private static ByteBuffer vertices;
    private static ByteBuffer staging;
    private static GpuBuffer vertexBuffer;
    private static GpuBuffer uniforms;
    private static String lastError;
    private static final Matrix4f levelView;
    private static boolean afterLevel;
    private static int waiting;
    private static GpuBufferSlice waitingFog;
    private static GpuBuffer projection;
    private static ByteBuffer projectionStaging;
    private static final Matrix4f levelProjection;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void capture(Matrix4fc matrix4fc, Matrix4fc matrix4fc2) {
            // stack=2 locals=2 len=21
        if (0 == 0) goto L5;
        return;
          L5:
        dusk/air/u.levelView.set(matrix4fc);
        dusk/air/u.levelProjection.set(matrix4fc2);
        dusk/air/u.afterLevel = 0;
        dusk/air/u.waiting = 0;
        if (dusk/air/u.afterLevel == 0) goto L44;
        if (dusk/Atmosphere.WEATHER.enabled() == 0) goto L44;
          L44:
        return;
    }
    
    static void renderAfterLevel() {
            // stack=4 locals=2 len=22
        i0 = dusk/air/u.waiting;
        dusk/air/u.waiting = 0;
        if (i0 == 0) goto L22;
        if (dusk/air/u.waitingFog == null) goto L22;
        if (0 == 0) goto L23;
          L22:
        return;
          L23:
        o1 = net/minecraft/class_310.method_1551().method_1522();
        com/mojang/blaze3d/systems/RenderSystem.setShaderFog(dusk/air/u.waitingFog);
        dusk/air/u.draw(o1, o1, i0, null);
        return;
    }
    
    static float flash() {
            // stack=1 locals=0 len=2
        return dusk/air/u.flash;
    }
    
    static int precipitationCount() {
            // stack=2 locals=2 len=17
        i0 = 0;
        i1 = 0;
          L4:
        if (i1 >= dusk/air/u.count) goto L31;
        if (dusk/air/u.PARTICLES[i1].alive == 0) goto L25;
        i0 += 1;
          L25:
        i1 += 1;
        goto L4;
          L31:
        return i0;
    }
    
    static int impactCount() {
            // stack=2 locals=5 len=26
        i0 = 0;
        o1 = dusk/air/u.IMPACT_POOL;
        i2 = o1.length;
        i3 = 0;
          L11:
        if (i3 >= i2) goto L40;
        o4 = o1[i3];
        if (Float.compare(o4.life, 0.0f) <= 0) goto L34;
        i0 += 1;
          L34:
        i3 += 1;
        goto L11;
          L40:
        return i0;
    }
    
    static int flashCount() {
            // stack=1 locals=0 len=2
        return dusk/air/u.flashCount;
    }
    
    static String lastError() {
            // stack=1 locals=0 len=2
        return dusk/air/u.lastError;
    }
    
    static void devFlash() {
            // stack=1 locals=0 len=8
        if (java/lang/Boolean.getBoolean('soberair.dev') == 0) goto L16;
        dusk/air/u.strikeAfter = 0.0f;
        dusk/air/u.devStrike = 1;
          L16:
        return;
    }
    
    static void addPass(class_9909 class_9909, class_9960 class_9960, GpuBufferSlice gpuBufferSlice) {
            // stack=9 locals=19 len=375
        if (0 == 0) goto L5;
        return;
          L5:
        o3 = net/minecraft/class_310.method_1551();
        o4 = o3.field_1687;
        l5 = java/lang/System.nanoTime();
        // lcmp dusk/air/u.lastNanos <=> 0L
        if (cmp != 0) goto L32;
        goto L47;
          L32:
          L47:
        f7 = java/lang/Math.min(0.07500000298023224, (float) l5 - dusk/air/u.lastNanos / 1000000000.0);
        dusk/air/u.lastNanos = l5;
        if (o4 == dusk/air/u.lastLevel) goto L70;
        dusk/air/u.reset();
        dusk/air/u.lastLevel = o4;
          L70:
        if (o4 != null) goto L76;
        return;
          L76:
        if (o3.method_1493() == 0) goto L86;
        f7 = 0.0f;
          L86:
        o8 = dusk/Atmosphere.WEATHER;
        o9 = o3.field_1773.method_19418();
        o10 = o9.method_71156();
        if (dusk/air/u.initialized == 0) goto L149;
        new net/minecraft/class_243(dusk/air/u.camX, dusk/air/u.camY, dusk/air/u.camZ);
        if (Double.compare(o10.method_1025(new net/minecraft/class_243(dusk/air/u.camX, dusk/air/u.camY, dusk/air/u.camZ)), (double) dusk/air/u.range * dusk/air/u.range) <= 0) goto L149;
        dusk/air/u.reset();
          L149:
        dusk/air/u.camX = o10.field_1352;
        dusk/air/u.camY = o10.field_1351;
        dusk/air/u.camZ = o10.field_1350;
        o11 = o9.method_19335();
        dusk/air/u.forwardX = o11.x();
        dusk/air/u.forwardY = o11.y();
        dusk/air/u.forwardZ = o11.z();
        dusk/air/u.time = dusk/air/u.time + f7;
        if (o8.enabled() == 0) goto L234;
        goto L235;
          L234:
          L235:
        dusk/air/u.fade = dusk/air/u.approach(1.0f, 0.0f, f7 / 1.2000000476837158);
        if (Float.compare(dusk/air/u.fade, 0.0f) != 0) goto L267;
        if (o8.enabled() != 0) goto L267;
        dusk/air/u.clearField();
        return;
          L267:
        if (dusk/air/u.initialized == 0) goto L290;
        goto L291;
          L290:
          L291:
        f12 = 1.0f;
        dusk/air/u.size = dusk/air/u.size + o8.size.floatValue() - dusk/air/u.size * f12;
        dusk/air/u.range = dusk/air/u.range + o8.range.floatValue() - dusk/air/u.range * f12;
        dusk/air/u.wind = dusk/air/u.wind + o8.wind.floatValue() - dusk/air/u.wind * f12;
        dusk/air/u.intensity = dusk/air/u.intensity + o8.intensity.floatValue() - dusk/air/u.intensity * f12;
        if (o9.method_19334() != net/minecraft/class_5636.field_27888) goto L399;
        goto L400;
          L399:
          L400:
        dusk/air/u.air = dusk/air/u.approach(1.0f, 0.0f, f7 * 3.0);
        if (o4.method_8597().comp_642() == 0) goto L461;
        goto L464;
          L461:
          L464:
        dusk/air/u.lit = 0.550000011920929;
        if (o8.mode.is('Snow') == 0) goto L485;
        goto L504;
          L485:
        if (o8.mode.is('Fire') == 0) goto L503;
        goto L504;
          L503:
          L504:
        i13 = 0;
        i14 = 0;
          L509:
        if (i14 >= 3) goto L553;
        if (i14 != i13) goto L533;
        goto L534;
          L533:
          L534:
        i14[dusk/air/u.WEIGHTS[i14]] = 1 + (float) 0 - dusk/air/u.WEIGHTS[i14] * f12;
        i14 += 1;
        goto L509;
          L553:
        if (i13 != 0) goto L570;
        goto L583;
          L570:
        if (i13 != 1) goto L581;
        goto L583;
          L581:
          L583:
        i14 = java/lang/Math.clamp((long) java/lang/Math.round(29 * (float) 17), 40, 2600);
        i15 = dusk/air/u.count;
          L604:
        if (i15 >= i14) goto L631;
        dusk/air/u.spawn(dusk/air/u.PARTICLES[i15], o4, i13, 1);
        i15 += 1;
        goto L604;
          L631:
        dusk/air/u.count = i14;
        dusk/air/u.update(o4, i13, f7);
        dusk/air/u.lightning(o4, o8, i13, f7);
        dusk/air/u.initialized = 1;
        dusk/air/u.quads = 0;
        if (Float.compare(dusk/air/u.air, 0.0010000000474974513) <= 0) goto L698;
        dusk/air/u.build();
        dusk/air/Powder.draw(dusk/air/u.lastLevel, dusk/air/u.camX, dusk/air/u.camY, dusk/air/u.camZ, dusk/air/u.time, dusk/air/u.lit);
          L698:
        if (dusk/air/u.quads != 0) goto L705;
        return;
          L705:
        if (com/mojang/blaze3d/systems/RenderSystem.getDevice().precompilePipeline(dusk/air/d.PARTICLES).isValid() != 0) goto L738;
        new java/lang/IllegalStateException('Weather particle shader compilation failed');
        dusk/air/u.report(new java/lang/IllegalStateException('Weather particle shader compilation failed'));
        return;
          L738:
        dusk/air/u.pack();
        if (dusk/air/u.afterLevel == 0) goto L758;
        dusk/air/u.waiting = dusk/air/u.quads;
        dusk/air/u.waitingFog = gpuBufferSlice;
        return;
          L758:
        i15 = class_9909.method_61911('soberair_weather_particles');
        if (class_9960.field_53094 == null) goto L809;
        class_9960.field_53094 = i15.method_61933(class_9960.field_53094);
        i15.method_61928(class_9960.field_53091);
        o16 = class_9960.field_53094;
        goto L830;
          L809:
        class_9960.field_53091 = i15.method_61933(class_9960.field_53091);
        o16 = class_9960.field_53091;
          L830:
        o17 = class_9960.field_53091;
        i18 = dusk/air/u.quads;
        i15.method_61929([lambda: run(gpuBufferSlice, o16, o17, i18)]);
        goto L870;
        i15 = 34;
        dusk/air/u.report(i15);
          L870:
        return;
    }
    
    private static void update(class_638 class_638, int int, float float) {
            // stack=7 locals=15 len=351
        f3 = net/minecraft/class_3532.method_15362((double) dusk/air/u.time * 0.04500000178813934 + 0.4000000059604645) * dusk/air/u.wind;
        f4 = net/minecraft/class_3532.method_15374((double) dusk/air/u.time * 0.035999998450279236 + 1.2999999523162842) * dusk/air/u.wind;
        i5 = 0;
          L44:
        if (i5 >= dusk/air/u.count) goto L649;
        o6 = dusk/air/u.PARTICLES[i5];
        if (o6.alive != 0) goto L106;
        o6.age = o6.age - float;
        if (Float.compare(o6.age, 0.0f) > 0) goto L643;
        if (Float.compare(float, 0.0f) <= 0) goto L643;
        dusk/air/u.spawn(o6, class_638, int, 1);
        goto L643;
          L106:
        if (o6.kind == int) goto L142;
        if (Float.compare(dusk/air/u.WEIGHTS[o6.kind], 0.05999999865889549) >= 0) goto L142;
        dusk/air/u.spawn(o6, class_638, int, 1);
        goto L643;
          L142:
        o6.age = o6.age + float;
        d7 = o6.y;
        if (o6.kind != 1) goto L264;
        o6.vx = f3 * 1.2000000476837158 + net/minecraft/class_3532.method_15374((double) dusk/air/u.time * 1.600000023841858 + o6.seed * 24.0) * 0.3799999952316284;
        o6.vz = f4 * 1.2000000476837158 + net/minecraft/class_3532.method_15362((double) dusk/air/u.time * 1.2000000476837158 + o6.seed * 32.0) * 0.3199999928474426;
        o6.vy = (-0.800000011920929 + o6.seed * 0.8500000238418579);
        goto L357;
          L264:
        if (o6.kind != 0) goto L281;
        goto L284;
          L281:
          L284:
        f3.vx = 2.0999999046325684 * 1.2999999523162842;
        if (o6.kind != 0) goto L306;
        goto L309;
          L306:
          L309:
        f4.vz = 2.0999999046325684 * 1.2999999523162842;
        if (o6.kind != 0) goto L340;
        goto L354;
          L340:
          L354:
        (-12.0 + o6.seed * 7.0).vy = (-6.0 + o6.seed * 6.0);
          L357:
        o6.x = o6.x + (double) o6.vx * float;
        o6.y = o6.y + (double) o6.vy * float;
        o6.z = o6.z + (double) o6.vz * float;
        d9 = o6.x - dusk/air/u.camX;
        d11 = o6.z - dusk/air/u.camZ;
        if (Double.compare(d9 * d9 + d11 * d11, (double) dusk/air/u.range * dusk/air/u.range) > 0) goto L488;
        if (Double.compare(o6.y, dusk/air/u.camY - 11.0) < 0) goto L488;
        if (Double.compare(o6.y, dusk/air/u.camY + 17.0) <= 0) goto L499;
          L488:
        dusk/air/u.spawn(o6, class_638, int, 0);
        goto L643;
          L499:
        f13 = dusk/air/u.top(o6, class_638);
        if (java/lang/Float.isFinite(f13) != 0) goto L532;
        o6.alive = 0;
        o6.age = 0.4000000059604645;
        goto L643;
          L532:
        if (Double.compare(o6.y, (double) f13) > 0) goto L643;
        if (Double.compare(d7, (double) f13 - 2.0f) < 0) goto L635;
        if (Double.compare((double) f13, dusk/air/u.camY - 11.0) < 0) goto L635;
        if (Double.compare((double) f13, dusk/air/u.camY + 16.0) > 0) goto L635;
        f14 = dusk/air/u.TERRAIN.exact(class_638, o6.x, f13, o6.z);
        if (Double.compare(o6.y, (double) f14) <= 0) goto L619;
        goto L643;
          L619:
        if (Double.compare(d7, (double) f14) < 0) goto L635;
        dusk/air/u.land(o6, f14);
          L635:
        dusk/air/u.spawn(o6, class_638, int, 0);
          L643:
        i5 += 1;
        goto L44;
          L649:
        i5 = dusk/air/u.IMPACT_POOL;
        o6 = i5.length;
        d7 = 0;
          L662:
        if (d7 >= o6) goto L723;
        o8 = i5[d7];
        if (Float.compare(o8.life, 0.0f) <= 0) goto L717;
        o8.age = o8.age + float;
        if (Float.compare(o8.age, o8.life) < 0) goto L717;
        o8.life = 0.0f;
          L717:
        d7 += 1;
        goto L662;
          L723:
        return;
    }
    
    private static void spawn(u$r ur, class_638 class_638, int int, boolean boolean) {
            // stack=7 locals=7 len=144
        ur.kind = int;
        ur.seed = dusk/air/u.RANDOM.nextFloat();
        f4 = dusk/air/u.RANDOM.nextFloat() * 6.2831854820251465;
        f5 = 1.2999999523162842 + dusk/air/u.RANDOM.nextFloat() * java/lang/Math.max(1.0f, dusk/air/u.range - 1.2999999523162842);
        ur.x = dusk/air/u.camX + (double) net/minecraft/class_3532.method_15362((double) f4) * f5;
        ur.z = dusk/air/u.camZ + (double) net/minecraft/class_3532.method_15374((double) f4) * f5;
        if (boolean == 0) goto L111;
        goto L125;
          L111:
          L125:
        dusk/air/u.camY.y = -10.0 + dusk/air/u.RANDOM.nextFloat() * 25.0 + (double) 12.0 + dusk/air/u.RANDOM.nextFloat() * 3.0;
        f6 = dusk/air/u.top(ur, class_638);
        if (java/lang/Float.isFinite(f6) == 0) goto L165;
        if (Double.compare(ur.y, (double) f6 + 0.04) <= 0) goto L165;
        goto L166;
          L165:
          L166:
        1.alive = 0;
        if (ur.alive == 0) goto L197;
        if (boolean == 0) goto L193;
        if (dusk/air/u.initialized != 0) goto L193;
        goto L211;
          L193:
        goto L211;
          L197:
          L211:
        0.0f.age = 0.18000000715255737 + dusk/air/u.RANDOM.nextFloat() * 0.4000000059604645;
        ur.vx = 0.0f;
        ur.vz = 0.0f;
        if (int != 1) goto L236;
        goto L239;
          L236:
          L239:
        -1.2000000476837158.vy = -14.0;
        if (int != 0) goto L262;
        goto L294;
          L262:
        if (int != 1) goto L282;
        goto L294;
          L282:
          L294:
        0.03500000014901161 + ur.seed * 0.05000000074505806.radius = 0.017999999225139618 + ur.seed * 0.024000000208616257;
        return;
    }
    
    private static void land(u$r ur, float float) {
            // stack=6 locals=7 len=77
        d2 = ur.x - dusk/air/u.camX;
        d4 = ur.z - dusk/air/u.camZ;
        if (Double.compare(d2 * d2 + d4 * d4, (double) java/lang/Math.min(dusk/air/u.range * dusk/air/u.range, 529.0)) <= 0) goto L47;
        return;
          L47:
        dusk/air/u.impactCursor = dusk/air/u.impactCursor + 1;
        o6 = dusk/air/u.IMPACT_POOL[dusk/air/u.impactCursor % 400];
        o6.x = ur.x;
        o6.y = (double) float + 0.018;
        o6.z = ur.z;
        o6.kind = ur.kind;
        o6.seed = ur.seed;
        o6.age = 0.0f;
        if (o6.kind != 1) goto L136;
        goto L154;
          L136:
        if (o6.kind != 2) goto L151;
        goto L154;
          L151:
          L154:
        0.949999988079071.life = 0.6499999761581421;
        return;
    }
    
    private static void build() {
            // stack=22 locals=10 len=593
        f0 = dusk/air/u.smooth(dusk/air/u.fade) * dusk/air/u.air;
        i1 = 0;
          L13:
        if (i1 >= dusk/air/u.count) goto L452;
        o2 = dusk/air/u.PARTICLES[i1];
        if (o2.alive != 0) goto L36;
        goto L446;
          L36:
        f3 = (float) o2.x - dusk/air/u.camX;
        f4 = (float) o2.y - dusk/air/u.camY;
        f5 = (float) o2.z - dusk/air/u.camZ;
        f6 = (float) java/lang/Math.sqrt((double) f3 * f3 + f4 * f4 + f5 * f5);
        f7 = 1.0f - dusk/air/u.smoothstep(dusk/air/u.range * 0.7599999904632568, dusk/air/u.range, (float) java/lang/Math.sqrt((double) f3 * f3 + f5 * f5));
        if (o2.kind != 0) goto L160;
        goto L163;
          L160:
          L163:
        f8 = 0.0f * dusk/air/u.smoothstep(0.11999999731779099, 0.3499999940395355, o2.age);
        if (Float.compare(f8, 0.0020000000949949026) >= 0) goto L185;
        goto L446;
          L185:
        if (o2.kind != 0) goto L279;
        dusk/air/u.emit(f3, f4, f5, o2.radius * dusk/air/u.size, 0, 0.11999999731779099 + o2.seed * 0.17000000178813934 * dusk/air/u.size, o2.seed, 0.0f, (-o2.vx), (-o2.vy), (-o2.vz), 0.0f, 0.6399999856948853, 0.7900000214576721, 0.9100000262260437, f8 * 0.5199999809265137, 0.36000001430511475, 0.6200000047683716, 0.9100000262260437, f8 * 0.07000000029802322);
        goto L446;
          L279:
        if (o2.kind != 1) goto L366;
        dusk/air/u.emit(f3, f4, f5, o2.radius * dusk/air/u.size, 1, dusk/air/u.time * 0.3499999940395355 + o2.seed * 0.6000000238418579 + o2.seed * 6.2831854820251465, o2.seed, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.8999999761581421, 0.949999988079071, 1.0f, f8 * 0.8700000047683716, 0.5, 0.6899999976158142, 1.0f, f8 * 0.054999999701976776);
        goto L446;
          L366:
        dusk/air/u.emit(f3, f4, f5, o2.radius * dusk/air/u.size, 2, 0.18000000715255737 + o2.seed * 0.23999999463558197 * dusk/air/u.size, o2.seed, 0.0f, (-o2.vx), (-o2.vy), (-o2.vz), 0.0f, 1.0f, 0.7799999713897705, 0.36000001430511475, f8 * 0.8500000238418579, 1.0f, 0.2199999988079071, 0.03500000014901161, f8 * 0.699999988079071);
          L446:
        i1 += 1;
        goto L13;
          L452:
        i1 = dusk/air/u.IMPACT_POOL;
        o2 = i1.length;
        f3 = 0;
          L461:
        if (f3 >= o2) goto L867;
        f4 = i1[f3];
        if (Float.compare(f4.life, 0.0f) > 0) goto L484;
        goto L861;
          L484:
        f5 = (float) f4.x - dusk/air/u.camX;
        f6 = (float) f4.y - dusk/air/u.camY;
        f7 = (float) f4.z - dusk/air/u.camZ;
        f8 = f4.age / f4.life;
        f9 = f0 * dusk/air/u.WEIGHTS[f4.kind] * 1.0f - dusk/air/u.smoothstep(dusk/air/u.range * 0.7200000286102295, dusk/air/u.range, (float) java/lang/Math.sqrt((double) f5 * f5 + f7 * f7));
        if (f4.kind != 0) goto L689;
        dusk/air/u.emit(f5, f6, f7, 0.03999999910593033 + f8 * 0.3400000035762787 * dusk/air/u.size, 3, f8, f4.seed, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.6499999761581421, 0.8299999833106995, 0.9399999976158142, f9 * 1.0f - f8 * 0.3799999952316284, 0.5, 0.7400000095367432, 1.0f, f9 * 1.0f - f8 * 0.04500000178813934);
        if (Float.compare(f4.age, 0.3499999940395355) >= 0) goto L861;
        dusk/air/u.spray(f4, f5, f6, f7, f9, 0);
        goto L861;
          L689:
        if (f4.kind != 1) goto L775;
        dusk/air/u.emit(f5, f6, f7, 0.03999999910593033 + f4.seed * 0.03999999910593033 * dusk/air/u.size * 1.0f - f8 * 0.550000011920929, 4, f8, f4.seed, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.9300000071525574, 0.9700000286102295, 1.0f, f9 * 1.0f - f8 * 0.7799999713897705, 0.6000000238418579, 0.7799999713897705, 1.0f, 0.0f);
        goto L861;
          L775:
        dusk/air/u.emit(f5, f6, f7, 0.10000000149011612 + f8 * 0.46000000834465027 * dusk/air/u.size, 3, f8, f4.seed, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.6299999952316284, 0.18000000715255737, f9 * 1.0f - f8 * 0.30000001192092896, 1.0f, 0.1899999976158142, 0.017999999225139618, f9 * 1.0f - f8 * 0.699999988079071);
        dusk/air/u.spray(f4, f5, f6, f7, f9, 1);
          L861:
        f3 += 1;
        goto L461;
          L867:
        if (Float.compare(dusk/air/u.boltAge, 0.6000000238418579) >= 0) goto L1104;
        if (Float.compare(dusk/air/u.flash, 0.0010000000474974513) <= 0) goto L1104;
        i1 = 0;
          L889:
        if (i1 >= dusk/air/u.boltSegments) goto L1104;
        o2 = i1 * 7;
        f3 = dusk/air/u.LIGHTNING[o2];
        f4 = dusk/air/u.LIGHTNING[o2 + 1];
        f5 = dusk/air/u.LIGHTNING[o2 + 2];
        f6 = dusk/air/u.LIGHTNING[o2 + 3] - f3;
        f7 = dusk/air/u.LIGHTNING[o2 + 4] - f4;
        f8 = dusk/air/u.LIGHTNING[o2 + 5] - f5;
        f9 = (float) java/lang/Math.sqrt((double) f6 * f6 + f7 * f7 + f8 * f8);
        dusk/air/u.emit((float) dusk/air/u.boltX - dusk/air/u.camX + f3 + f6 * 0.5, (float) dusk/air/u.boltY - dusk/air/u.camY + f4 + f7 * 0.5, (float) dusk/air/u.boltZ - dusk/air/u.camZ + f5 + f8 * 0.5, dusk/air/u.LIGHTNING[o2 + 6], 6, f9 * 0.5299999713897705, (float) i1 * 0.029999999329447746, 0.0f, f6, f7, f8, 0.0f, 0.8799999952316284, 0.9399999976158142, 1.0f, f0 * dusk/air/u.flash, 0.3700000047683716, 0.5799999833106995, 1.0f, f0 * dusk/air/u.flash * 0.8799999952316284);
        i1 += 1;
        goto L889;
          L1104:
        return;
    }
    
    private static void spray(u$l ul, float float, float float2, float float3, float float4, boolean boolean) {
            // stack=21 locals=14 len=184
        if (boolean == 0) goto L9;
        goto L10;
          L9:
          L10:
        i6 = 3;
        i7 = 0;
          L15:
        if (i7 >= i6) goto L390;
        f8 = ul.age;
        f9 = ul.seed * 28.0 + (float) i7 * 6.2831854820251465 / (float) i6;
        if (boolean == 0) goto L60;
        goto L63;
          L60:
          L63:
        f10 = 0.3199999928474426 + ul.seed * 0.3499999940395355;
        if (boolean == 0) goto L85;
        goto L88;
          L85:
          L88:
        if (boolean == 0) goto L99;
        goto L102;
          L99:
          L102:
        f11 = 4.199999809265137 - 7.199999809265137 * f8;
        if (boolean == 0) goto L119;
        goto L122;
          L119:
          L122:
        if (boolean == 0) goto L136;
        goto L139;
          L136:
          L139:
        f12 = 2.0999999046325684 - 3.5999999046325684 * f8 * f8;
        if (Float.compare(f12, 0.0f) > 0) goto L158;
        goto L384;
          L158:
        if (boolean == 0) goto L174;
        goto L177;
          L174:
          L177:
        f13 = 1.0f * f8 - 0.949999988079071 / 0.3499999940395355;
        if (boolean == 0) goto L225;
        goto L228;
          L225:
          L228:
        if (boolean == 0) goto L241;
        goto L242;
          L241:
          L242:
        if (boolean == 0) goto L253;
        goto L256;
          L253:
          L256:
        if (boolean == 0) goto L291;
        goto L294;
          L291:
          L294:
        if (boolean == 0) goto L305;
        goto L308;
          L305:
          L308:
        if (boolean == 0) goto L319;
        goto L320;
          L319:
          L320:
        if (boolean == 0) goto L335;
        goto L338;
          L335:
          L338:
        if (boolean == 0) goto L349;
        goto L352;
          L349:
          L352:
        if (boolean == 0) goto L363;
        goto L364;
          L363:
          L364:
        if (boolean == 0) goto L377;
        goto L380;
          L377:
          L380:
        dusk/air/u.emit(0.0f, net/minecraft/class_3532.method_15362((double) f9) * f10, f11, net/minecraft/class_3532.method_15374((double) f9) * f10, 0.0f, 1.0f, 0.7300000190734863, 0.800000011920929, 0.8700000047683716, 0.36000001430511475, 1.0f, f13 * 0.699999988079071, 1.0f, 0.5, 0.23000000417232513, 0.7200000286102295, 0.03500000014901161, 1.0f, f13, 0.6000000238418579 * 0.019999999552965164);
          L384:
        i7 += 1;
        goto L15;
          L390:
        return;
    }
    
    private static void lightning(class_638 class_638, Atmosphere atmosphere, int int, float float) {
            // stack=8 locals=8 len=203
        dusk/air/u.boltAge = dusk/air/u.boltAge + float;
        if (atmosphere.enabled() == 0) goto L45;
        if (int != 0) goto L45;
        if (atmosphere.storm.enabled() == 0) goto L45;
        if (Float.compare(atmosphere.lightning.floatValue(), 0.0f) <= 0) goto L45;
        goto L46;
          L45:
          L46:
        i4 = 0;
        if (i4 != 0) goto L68;
        dusk/air/u.flash = 0.0f;
        dusk/air/u.boltAge = 10.0;
        dusk/air/u.devStrike = 0;
        return;
          L68:
        dusk/air/u.strikeAfter = dusk/air/u.strikeAfter - float;
        if (Float.compare(dusk/air/u.strikeAfter, 0.0f) > 0) goto L340;
        if (Float.compare(dusk/air/u.fade, 0.699999988079071) <= 0) goto L340;
        if (Float.compare(dusk/air/u.air, 0.5) <= 0) goto L340;
        if (dusk/air/u.devStrike == 0) goto L128;
        goto L142;
          L128:
          L142:
        f5 = 0.1599999964237213 + dusk/air/u.RANDOM.nextFloat() - 0.5 * 1.600000023841858;
        if (dusk/air/u.devStrike == 0) goto L157;
        goto L171;
          L157:
          L171:
        f6 = 18.0 + dusk/air/u.RANDOM.nextFloat() * 25.0;
        dusk/air/u.devStrike = 0;
        dusk/air/u.boltX = dusk/air/u.camX + (double) net/minecraft/class_3532.method_15362((double) f5) * f6;
        dusk/air/u.boltZ = dusk/air/u.camZ + (double) net/minecraft/class_3532.method_15374((double) f5) * f6;
        f7 = dusk/air/u.TERRAIN.height(class_638, dusk/air/u.boltX, dusk/air/u.boltZ, dusk/air/u.time);
        if (java/lang/Float.isFinite(f7) == 0) goto L311;
        dusk/air/u.boltY = (double) f7;
        dusk/air/u.makeBolt();
        dusk/air/u.boltAge = 0.0f;
        dusk/air/u.flashCount = dusk/air/u.flashCount + 1;
        dusk/air/o.thunder(java/lang/Math.sqrt(dusk/air/u.boltX - dusk/air/u.camX * dusk/air/u.boltX - dusk/air/u.camX + dusk/air/u.boltY - dusk/air/u.camY * dusk/air/u.boltY - dusk/air/u.camY + dusk/air/u.boltZ - dusk/air/u.camZ * dusk/air/u.boltZ - dusk/air/u.camZ));
          L311:
        dusk/air/u.strikeAfter = 5.5 + dusk/air/u.RANDOM.nextFloat() * 9.5 / 0.6499999761581421 + dusk/air/u.intensity * 0.3499999940395355;
          L340:
        dusk/air/u.flash = (float) java/lang/Math.exp((double) (-dusk/air/u.boltAge) * 13.0) + 0.6 * java/lang/Math.exp((-java/lang/Math.pow((double) dusk/air/u.boltAge - 0.13 / 0.03, 2.0))) + 0.28 * java/lang/Math.exp((-java/lang/Math.pow((double) dusk/air/u.boltAge - 0.255 / 0.035, 2.0))) * dusk/air/u.smooth(dusk/air/u.fade) * atmosphere.lightning.floatValue();
        if (Float.compare(dusk/air/u.boltAge, 0.6000000238418579) < 0) goto L439;
        dusk/air/u.flash = 0.0f;
          L439:
        return;
    }
    
    private static void makeBolt() {
            // stack=10 locals=21 len=225
        dusk/air/u.boltSegments = 0;
        f0 = java/lang/Math.max(32.0, (float) dusk/air/u.camY - dusk/air/u.boltY + 34.0 + dusk/air/u.RANDOM.nextFloat() * 16.0);
        f1 = 0.0f;
        f2 = 0.0f;
        f3 = 0.0f;
        i4 = 0;
          L43:
        if (i4 >= 22) goto L434;
        f5 = f0 * (float) i4 + 1 / 22.0;
        f6 = f1 + dusk/air/u.RANDOM.nextFloat() - 0.5 * 3.0;
        f7 = f3 + dusk/air/u.RANDOM.nextFloat() - 0.5 * 3.0;
        f8 = 0.0729999989271164 + 1.0f - (float) i4 / 22.0 * 0.04699999839067459;
        f9 = f1 + f6 * 0.5 + dusk/air/u.RANDOM.nextFloat() - 0.5 * 0.41999998688697815;
        f10 = f2 + f5 * 0.5;
        f11 = f3 + f7 * 0.5 + dusk/air/u.RANDOM.nextFloat() - 0.5 * 0.41999998688697815;
        dusk/air/u.segment(f1, f2, f3, f9, f10, f11, f8);
        dusk/air/u.segment(f9, f10, f11, f6, f5, f7, f8);
        if (i4 <= 4) goto L419;
        if (i4 >= 19) goto L419;
        if (Float.compare(dusk/air/u.RANDOM.nextFloat(), 0.3400000035762787) >= 0) goto L419;
        f12 = f6;
        f13 = f5;
        f14 = f7;
        f15 = dusk/air/u.RANDOM.nextFloat() * 6.2831854820251465;
        i16 = 3 + dusk/air/u.RANDOM.nextInt(4);
        i17 = 0;
          L272:
        if (i17 >= i16) goto L419;
        f18 = f12 + net/minecraft/class_3532.method_15362((double) f15) * 1.2000000476837158 + dusk/air/u.RANDOM.nextFloat() * 1.2999999523162842;
        f19 = f13 - 1.2000000476837158 - dusk/air/u.RANDOM.nextFloat() * 1.5;
        f20 = f14 + net/minecraft/class_3532.method_15374((double) f15) * 1.2000000476837158 + dusk/air/u.RANDOM.nextFloat() * 1.2999999523162842;
        dusk/air/u.segment(f12, f13, f14, f18, f19, f20, 0.04500000178813934 * 1.0f - (float) i17 / (float) i16 + 0.014000000432133675);
        f12 = f18;
        f13 = f19;
        f14 = f20;
        f15 = f15 + dusk/air/u.RANDOM.nextFloat() - 0.5 * 0.699999988079071;
        i17 += 1;
        goto L272;
          L419:
        f1 = f6;
        f2 = f5;
        f3 = f7;
        i4 += 1;
        goto L43;
          L434:
        return;
    }
    
    private static void segment(float float, float float2, float float3, float float4, float float5, float float6, float float7) {
            // stack=3 locals=8 len=56
        if (dusk/air/u.boltSegments != dusk/air/u.LIGHTNING.length / 7) goto L14;
        return;
          L14:
        dusk/air/u.boltSegments = dusk/air/u.boltSegments + 1;
        i7 = dusk/air/u.boltSegments * 7;
        dusk/air/u.LIGHTNING[i7] = float;
        dusk/air/u.LIGHTNING[i7 + 1] = float2;
        dusk/air/u.LIGHTNING[i7 + 2] = float3;
        dusk/air/u.LIGHTNING[i7 + 3] = float4;
        dusk/air/u.LIGHTNING[i7 + 4] = float5;
        dusk/air/u.LIGHTNING[i7 + 5] = float6;
        dusk/air/u.LIGHTNING[i7 + 6] = float7;
        return;
    }
    
    static void emit(float float, float float2, float float3, float float4, int int, float float5, float float6, float float7, float float8, float float9, float float10, float float11, float float12, float float13, float float14, float float15, float float16, float float17, float float18, float float19) {
            // stack=6 locals=22 len=188
        if (dusk/air/u.quads == 6200) goto L27;
        if (Float.compare(float15, 0.0020000000949949026) >= 0) goto L28;
        if (Float.compare(float19, 0.0020000000949949026) >= 0) goto L28;
          L27:
        return;
          L28:
        if (int == 0) goto L60;
        if (int == 1) goto L60;
        if (int == 4) goto L60;
        if (int != 3) goto L108;
        if (Float.compare(float7, 0.5) >= 0) goto L108;
          L60:
        float12 = float12 * dusk/air/u.lit;
        float13 = float13 * dusk/air/u.lit;
        float14 = float14 * dusk/air/u.lit;
        float16 = float16 * dusk/air/u.lit;
        float17 = float17 * dusk/air/u.lit;
        float18 = float18 * dusk/air/u.lit;
          L108:
        f20 = float * dusk/air/u.forwardX + float2 * dusk/air/u.forwardY + float3 * dusk/air/u.forwardZ;
        if (Float.compare(f20, (-java/lang/Math.max(float5, float4)) - 0.5) >= 0) goto L145;
        return;
          L145:
        i21 = dusk/air/u.quads * 12;
        dusk/air/u.GEOMETRY[i21] = float;
        dusk/air/u.GEOMETRY[i21 + 1] = float2;
        dusk/air/u.GEOMETRY[i21 + 2] = float3;
        dusk/air/u.GEOMETRY[i21 + 3] = float4;
        dusk/air/u.GEOMETRY[i21 + 4] = (float) int;
        dusk/air/u.GEOMETRY[i21 + 5] = float5;
        dusk/air/u.GEOMETRY[i21 + 6] = float6;
        dusk/air/u.GEOMETRY[i21 + 7] = float7;
        dusk/air/u.GEOMETRY[i21 + 8] = float8;
        dusk/air/u.GEOMETRY[i21 + 9] = float9;
        dusk/air/u.GEOMETRY[i21 + 10] = float10;
        dusk/air/u.GEOMETRY[i21 + 11] = float11;
        dusk/air/u.COLORS[dusk/air/u.quads * 2] = dusk/air/u.rgba(float12, float13, float14, float15);
        dusk/air/u.COLORS[dusk/air/u.quads * 2 + 1] = dusk/air/u.rgba(float16, float17, float18, float19);
        dusk/air/u.ORDER[dusk/air/u.quads] = (long) java/lang/Float.floatToRawIntBits(java/lang/Math.max(0.0f, f20)) << 32 | (long) dusk/air/u.quads;
        dusk/air/u.quads = dusk/air/u.quads + 1;
        return;
    }
    
    private static int rgba(float float, float float2, float float3, float float4) {
            // stack=3 locals=4 len=18
        return dusk/air/u.channel(float) | dusk/air/u.channel(float2) << 8 | dusk/air/u.channel(float3) << 16 | dusk/air/u.channel(float4) << 24;
    }
    
    private static int channel(float float) {
            // stack=3 locals=1 len=11
        return (int) java/lang/Math.min(1.0f, java/lang/Math.max(0.0f, float)) * 255.0 + 0.5;
    }
    
    private static void pack() {
            // stack=8 locals=9 len=131
        i0 = dusk/air/u.quads * dusk/air/u.QUAD;
        if (dusk/air/u.vertices == null) goto L24;
        if (dusk/air/u.vertices.capacity() >= i0) goto L86;
          L24:
        if (dusk/air/u.vertices != null) goto L48;
        goto L56;
          L48:
          L56:
        i1 = java/lang/Math.min(i0, java/lang/Math.max(1024 * dusk/air/u.QUAD, dusk/air/u.vertices.capacity() * 2));
        if (dusk/air/u.vertices != null) goto L76;
        goto L83;
          L76:
          L83:
        dusk/air/u.vertices = org/lwjgl/system/MemoryUtil.memRealloc(dusk/air/u.vertices, i1);
          L86:
        i1 = dusk/air/u.sortByDepth(dusk/air/u.quads);
        l2 = org/lwjgl/system/MemoryUtil.memAddress(dusk/air/u.vertices);
        i4 = 0;
          L103:
        if (i4 >= dusk/air/u.quads) goto L254;
        i5 = (int) i1[dusk/air/u.quads - 1 - i4];
        l6 = l2 + (long) i4 * (long) dusk/air/u.QUAD;
        i8 = 0;
          L139:
        if (i8 >= 12) goto L177;
        org/lwjgl/system/MemoryUtil.memPutFloat(l6 + (long) i8 * 4, dusk/air/u.GEOMETRY[i5 * 12 + i8]);
        i8 += 1;
        goto L139;
          L177:
        org/lwjgl/system/MemoryUtil.memPutInt(l6 + 48, dusk/air/u.COLORS[i5 * 2]);
        org/lwjgl/system/MemoryUtil.memPutInt(l6 + 52, dusk/air/u.COLORS[i5 * 2 + 1]);
        i8 = 1;
          L216:
        if (i8 >= 4) goto L248;
        org/lwjgl/system/MemoryUtil.memCopy(l6, l6 + (long) dusk/air/u.VERTEX * (long) i8, (long) dusk/air/u.VERTEX);
        i8 += 1;
        goto L216;
          L248:
        i4 += 1;
        goto L103;
          L254:
        dusk/air/u.vertices.clear().limit(i0);
        return;
    }
    
    private static long[] sortByDepth(int int) {
            // stack=6 locals=8 len=91
        o1 = dusk/air/u.ORDER;
        o2 = dusk/air/u.SORTED;
        i3 = 40;
          L11:
        if (i3 >= 64) goto L158;
        java/util/Arrays.fill(dusk/air/u.BUCKETS, 0);
        i4 = 0;
          L27:
        if (i4 >= int) goto L58;
        dusk/air/u.BUCKETS[(int) o1[i4] >>> i3 & 255] = dusk/air/u.BUCKETS[(int) o1[i4] >>> i3 & 255] + 1;
        i4 += 1;
        goto L27;
          L58:
        i4 = 0;
        i5 = 0;
          L64:
        if (i5 >= 256) goto L101;
        i6 = dusk/air/u.BUCKETS[i5];
        dusk/air/u.BUCKETS[i5] = i4;
        i4 = i4 + i6;
        i5 += 1;
        goto L64;
          L101:
        i5 = 0;
          L104:
        if (i5 >= int) goto L144;
        i6 = o1[i5];
        (int) i6 >>> i3 & 255[dusk/air/u.BUCKETS[(int) i6 >>> i3 & 255]] = dusk/air/u.BUCKETS[(int) i6 >>> i3 & 255] + 1;
        o2[dusk/air/u.BUCKETS] = i6;
        i5 += 1;
        goto L104;
          L144:
        i5 = o1;
        o1 = o2;
        o2 = i5;
        i3 += 8;
        goto L11;
          L158:
        return o1;
    }
    
    private static void draw(class_276 class_276, class_276 class_2762, int int, GpuTextureView gpuTextureView) {
            // stack=7 locals=16 len=264
        o4 = class_276.method_71639();
        o5 = class_2762.method_71640();
        if (o4 == null) goto L22;
        if (o5 != null) goto L23;
          L22:
        return;
          L23:
        o6 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (gpuTextureView == null) goto L38;
        goto L41;
          L38:
          L41:
        o7 = dusk/air/d.PARTICLES;
        if (o6.precompilePipeline(o7).isValid() != 0) goto L61;
        return;
          L61:
        o8 = o6.createCommandEncoder();
        i9 = int * dusk/air/u.QUAD;
        if (dusk/air/u.uniforms == null) goto L92;
        if (dusk/air/u.uniforms.isClosed() == 0) goto L127;
          L92:
        dusk/air/u.uniforms = o6.createBuffer([lambda: get()], 136, 48);
        if (dusk/air/u.staging != null) goto L127;
        dusk/air/u.staging = org/lwjgl/system/MemoryUtil.memAlloc(48);
          L127:
        if (dusk/air/u.vertexBuffer == null) goto L155;
        if (dusk/air/u.vertexBuffer.isClosed() != 0) goto L155;
        // lcmp dusk/air/u.vertexBuffer.size() <=> (long) i9
        if (cmp >= 0) goto L220;
          L155:
        if (dusk/air/u.vertexBuffer == null) goto L167;
        dusk/air/u.vertexBuffer.close();
          L167:
        l10 = 65536;
          L172:
        // lcmp l10 <=> (long) i9
        if (cmp >= 0) goto L190;
        l10 = l10 << 1;
        goto L172;
          L190:
        dusk/air/u.vertexBuffer = o6.createBuffer([lambda: get()], 40, java/lang/Math.min(6200 * (long) dusk/air/u.QUAD, l10));
          L220:
        o8.writeToBuffer(dusk/air/u.vertexBuffer.slice(0L, (long) i9), dusk/air/u.vertices);
        o8.writeToBuffer(dusk/air/u.uniforms.slice(), com/mojang/blaze3d/buffers/Std140Builder.intoBuffer(dusk/air/u.staging.clear()).putVec4(0.05000000074505806, net/minecraft/class_310.method_1551().field_1773.method_32796(), 0.14000000059604645, 0.0f).putVec4((float) o4.getWidth(0), (float) o4.getHeight(0), dusk/air/u.time, dusk/air/u.flash).putVec4(0.0f, 0.0f, 0.0f, 0.0f).get());
        if (dusk/air/u.afterLevel == 0) goto L329;
        goto L332;
          L329:
          L332:
        new org/joml/Vector4f(1.0f);
        new org/joml/Vector3f();
        new org/joml/Matrix4f();
        l10 = dusk/air/u.levelView.method_71106(com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix(), new org/joml/Vector4f(1.0f), new org/joml/Vector3f(), new org/joml/Matrix4f());
        if (dusk/air/u.afterLevel == 0) goto L446;
        if (dusk/air/u.projection == null) goto L380;
        if (dusk/air/u.projection.isClosed() == 0) goto L415;
          L380:
        dusk/air/u.projection = o6.createBuffer([lambda: get()], 136, 64);
        if (dusk/air/u.projectionStaging != null) goto L415;
        dusk/air/u.projectionStaging = org/lwjgl/system/MemoryUtil.memAlloc(64);
          L415:
        o8.writeToBuffer(dusk/air/u.projection.slice(), com/mojang/blaze3d/buffers/Std140Builder.intoBuffer(dusk/air/u.projectionStaging.clear()).putMat4f(dusk/air/u.levelProjection).get());
          L446:
        o11 = com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer(com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382);
        o12 = o11.method_68274(int * 6);
        o13 = o8.createRenderPass([lambda: get()], o4, java/util/OptionalInt.empty());
        o13.setPipeline(o7);
        com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms(o13);
        if (dusk/air/u.afterLevel == 0) goto L530;
        o13.setUniform('Projection', dusk/air/u.projection);
        o13.setUniform('Fog', dusk/air/u.waitingFog);
          L530:
        if (gpuTextureView == null) goto L554;
        o13.bindTexture('HandMaskSampler', gpuTextureView, com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST));
          L554:
        o13.setUniform('DynamicTransforms', l10);
        o13.setUniform('SoberWeatherParticles', dusk/air/u.uniforms);
        o13.bindTexture('DepthSampler', o5, com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST));
        o13.setVertexBuffer(0, dusk/air/u.vertexBuffer);
        o13.setIndexBuffer(o12, o11.method_31924());
        o13.drawIndexed(0, 0, int * 6, 1);
        if (o13 == null) goto L683;
        o13.close();
        goto L683;
        o14 = com/mojang/blaze3d/systems/RenderSystem.getDynamicUniforms();
        if (o13 == null) goto L680;
        o13.close();
        goto L680;
        o15 = dusk/air/d.PARTICLES_MASKED;
        o14.addSuppressed(o15);
          L680:
        throw o14;
          L683:
        goto L693;
        o4 = <stack-empty>;
        dusk/air/u.report(o4);
          L693:
        return;
    }
    
    private static void report(Throwable throwable) {
            // stack=3 locals=1 len=13
        if (throwable.toString().equals(dusk/air/u.lastError) != 0) goto L32;
        dusk/air/u.lastError = throwable.toString();
        dusk/Atmosphere.LOGGER.error('Custom weather rendering failed', throwable);
          L32:
        return;
    }
    
    private static void clearField() {
            // stack=2 locals=4 len=29
        dusk/air/Powder.reset();
        dusk/air/u.count = 0;
        dusk/air/u.initialized = 0;
        dusk/air/u.flash = 0.0f;
        dusk/air/u.boltAge = 10.0;
        o0 = dusk/air/u.IMPACT_POOL;
        i1 = o0.length;
        i2 = 0;
          L30:
        if (i2 >= i1) goto L50;
        o3 = o0[i2];
        o3.life = 0.0f;
        i2 += 1;
        goto L30;
          L50:
        return;
    }
    
    private static void reset() {
            // stack=2 locals=4 len=40
        dusk/air/u.clearField();
        dusk/air/u.TERRAIN.clear();
        java/util/Arrays.fill(dusk/air/u.WEIGHTS, 0.0f);
        o0 = dusk/air/u.PARTICLES;
        i1 = o0.length;
        i2 = 0;
          L25:
        if (i2 >= i1) goto L45;
        o3 = o0[i2];
        o3.topUntil = 0.0f;
        i2 += 1;
        goto L25;
          L45:
        dusk/air/u.fade = 0.0f;
        dusk/air/u.air = 1.0f;
        dusk/air/u.time = 0.0f;
        dusk/air/u.strikeAfter = 3.5;
        dusk/air/u.boltSegments = 0;
        dusk/air/u.flashCount = 0;
        dusk/air/u.devStrike = 0;
        return;
    }
    
    static void close() {
            // stack=2 locals=0 len=46
        dusk/air/u.reset();
        dusk/air/u.lastLevel = null;
        dusk/air/u.lastNanos = 0L;
        if (dusk/air/u.vertexBuffer == null) goto L27;
        dusk/air/u.vertexBuffer.close();
        dusk/air/u.vertexBuffer = null;
          L27:
        if (dusk/air/u.uniforms == null) goto L43;
        dusk/air/u.uniforms.close();
        dusk/air/u.uniforms = null;
          L43:
        if (dusk/air/u.vertices == null) goto L59;
        org/lwjgl/system/MemoryUtil.memFree(dusk/air/u.vertices);
        dusk/air/u.vertices = null;
          L59:
        if (dusk/air/u.staging == null) goto L75;
        org/lwjgl/system/MemoryUtil.memFree(dusk/air/u.staging);
        dusk/air/u.staging = null;
          L75:
        if (dusk/air/u.projection == null) goto L91;
        dusk/air/u.projection.close();
        dusk/air/u.projection = null;
          L91:
        if (dusk/air/u.projectionStaging == null) goto L107;
        org/lwjgl/system/MemoryUtil.memFree(dusk/air/u.projectionStaging);
        dusk/air/u.projectionStaging = null;
          L107:
        dusk/air/u.waiting = 0;
        dusk/air/u.lastError = null;
        return;
    }
    
    private static float approach(float float, float float2, float float3) {
            // stack=3 locals=3 len=16
        if (Float.compare(float, float2) >= 0) goto L16;
        goto L23;
          L16:
          L23:
        return java/lang/Math.max(float2, float - float3);
    }
    
    private static float smooth(float float) {
            // stack=4 locals=1 len=10
        return float * float * 3.0 - 2.0f * float;
    }
    
    private static float smoothstep(float float, float float2, float float3) {
            // stack=3 locals=3 len=12
        return dusk/air/u.smooth(java/lang/Math.clamp(float3 - float / float2 - float, 0.0f, 1.0f));
    }
    
    private static float top(u$r ur, class_638 class_638) {
            // stack=6 locals=4 len=48
        i2 = net/minecraft/class_3532.method_15357(ur.x);
        i3 = net/minecraft/class_3532.method_15357(ur.z);
        if (i2 != ur.cellX) goto L43;
        if (i3 != ur.cellZ) goto L43;
        if (Float.compare(dusk/air/u.time, ur.topUntil) < 0) goto L89;
          L43:
        ur.cellX = i2;
        ur.cellZ = i3;
        ur.top = dusk/air/u.TERRAIN.read(class_638, i2, i3, dusk/air/u.time);
        ur.topUntil = dusk/air/u.time + 0.3499999940395355 + ur.seed * 0.23000000417232513;
          L89:
        return ur.top;
    }
    
    private static /*syn*/ String lambda$draw$4() {
            // stack=1 locals=0 len=2
        return 'Sober custom weather';
    }
    
    private static /*syn*/ String lambda$draw$3() {
            // stack=1 locals=0 len=2
        return 'Sober weather projection';
    }
    
    private static /*syn*/ String lambda$draw$2() {
            // stack=1 locals=0 len=2
        return 'Sober weather vertices';
    }
    
    private static /*syn*/ String lambda$draw$1() {
            // stack=1 locals=0 len=2
        return 'Sober weather uniforms';
    }
    
    private static /*syn*/ void lambda$addPass$0(GpuBufferSlice gpuBufferSlice, class_9925 class_9925, class_9925 class_99252, int int) {
            // stack=4 locals=4 len=12
        com/mojang/blaze3d/systems/RenderSystem.setShaderFog(gpuBufferSlice);
        dusk/air/u.draw(((net/minecraft/class_276) class_9925.get()), ((net/minecraft/class_276) class_99252.get()), int, null);
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=1 len=93
        dusk/air/u.VERTEX = dusk/air/Format.AMBIENCE_VERTEX_SIZE;
        dusk/air/u.QUAD = dusk/air/u.VERTEX * 4;
        new java/util/Random(1985171525);
        dusk/air/u.RANDOM = new java/util/Random(1985171525);
        /* new dusk/air/u$r[] */
        dusk/air/u.PARTICLES = new array;
        /* new dusk/air/u$l[] */
        dusk/air/u.IMPACT_POOL = new array;
        new dusk/air/u$o();
        dusk/air/u.TERRAIN = new dusk/air/u$o();
        dusk/air/u.WEIGHTS = new prim array;
        dusk/air/u.GEOMETRY = new prim array;
        dusk/air/u.COLORS = new prim array;
        dusk/air/u.ORDER = new prim array;
        dusk/air/u.SORTED = new prim array;
        dusk/air/u.BUCKETS = new prim array;
        dusk/air/u.LIGHTNING = new prim array;
        dusk/air/u.air = 1.0f;
        dusk/air/u.size = 1.0f;
        dusk/air/u.range = 24.0;
        dusk/air/u.wind = 0.5;
        dusk/air/u.intensity = 1.0f;
        dusk/air/u.lit = 1.0f;
        dusk/air/u.boltAge = 10.0;
        dusk/air/u.strikeAfter = 3.5;
        new org/joml/Matrix4f();
        dusk/air/u.levelView = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/air/u.levelProjection = new org/joml/Matrix4f();
        i0 = 0;
          L171:
        if (i0 >= 2600) goto L196;
        new dusk/air/u$r();
        dusk/air/u.PARTICLES[i0] = new dusk/air/u$r();
        i0 += 1;
        goto L171;
          L196:
        i0 = 0;
          L198:
        if (i0 >= 400) goto L223;
        new dusk/air/u$l();
        dusk/air/u.IMPACT_POOL[i0] = new dusk/air/u$l();
        i0 += 1;
        goto L198;
          L223:
        return;
    }
}
