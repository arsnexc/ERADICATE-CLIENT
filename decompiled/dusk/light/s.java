// === dusk/light/s   (dusk/light/s.class)
final class s extends java/lang/Object {
    static final int MAX_SLOTS;
    private static final int MAX_RECTS;
    private static final int SLOT_FLOATS;
    private static final int UBO_SIZE;
    private static final int SLOTS_SIZE;
    private static final int MAX_STEPS;
    private static final int MAX_REACH;
    private static final int ARM;
    private static final int HELD;
    private static final int FIRST_ENTITY;
    private static final int MARKER;
    private static final float FADE_SECONDS;
    private static final float REVEAL_SECONDS;
    private static final float RIPPLE_SECONDS;
    private static final float HAND_GONE_SECONDS;
    private static final long FORGET_NANOS;
    private static final int ROSE;
    private static final int[] RARITY;
    private static final RenderStateDataKey MARK;
    private static final q WORLD;
    private static final q HAND;
    private static final Int2ObjectOpenHashMap TRACKS;
    private static final s$h ARM_TRACK;
    private static final s$h HELD_TRACK;
    private static long lastNanos;
    private static long frame;
    private static float dt;
    private static float flow;
    private static float fadeLinear;
    private static float fade;
    private static boolean active;
    private static boolean inLevel;
    private static class_638 lastLevel;
    private static final Matrix4f levelViewProjection;
    private static final Matrix4f hudProjection;
    private static final Matrix4f handMatrix;
    private static final Vector4f corner;
    private static int width;
    private static int height;
    private static float px;
    private static final float[] slots;
    private static int slotCount;
    private static boolean maskStarted;
    private static boolean handDrawn;
    private static long handSeen;
    private static final class_1792[] heldNow;
    private static final class_1792[] heldLast;
    private static boolean submittingItem;
    private static final float[] armBounds;
    private static final float[] heldBounds;
    private static float line;
    private static float halo;
    private static float wisps;
    private static float lineWidth;
    private static float glow;
    private static float fill;
    private static float sparkles;
    private static final float[] palette;
    private static final float[] paletteTarget;
    private static boolean settled;
    private static final j TARGETS;
    private static GpuBuffer uniforms;
    private static GpuBuffer slotUniforms;
    private static GpuBuffer stepUniforms;
    private static ByteBuffer staging;
    private static ByteBuffer slotStaging;
    private static ByteBuffer stepStaging;
    private static int stepStride;
    private static final float[] rects;
    private static int rectCount;
    private static String lastError;
    private static boolean timing;
    private static GpuQuery pendingQuery;
    private static double timingGpu;
    private static double timingCpu;
    private static int timingFrames;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void beginFrame(Matrix4f mat, Matrix4f mat2) {
            // stack=4 locals=8 len=179
        if (0 == 0) goto L9;
        dusk/light/s.inLevel = 0;
        return;
          L9:
        l2 = java/lang/System.nanoTime();
        // lcmp dusk/light/s.lastNanos <=> 0L
        if (cmp == 0) goto L37;
        // lcmp l2 - dusk/light/s.lastNanos <=> 500000000
        if (cmp >= 0) goto L37;
        goto L38;
          L37:
          L38:
        i4 = 0;
        if (i4 == 0) goto L62;
        goto L63;
          L62:
          L63:
        dusk/light/s.dt = 0.0f;
        dusk/light/s.lastNanos = l2;
        dusk/light/s.frame = dusk/light/s.frame + 1L;
        o5 = net/minecraft/class_310.method_1551();
        o6 = dusk/ItemGlow.RADIANCE;
        if (o5.field_1687 == dusk/light/s.lastLevel) goto L129;
        dusk/light/s.lastLevel = o5.field_1687;
        dusk/light/s.TRACKS.clear();
        dusk/light/s.ARM_TRACK.restart();
        dusk/light/s.HELD_TRACK.restart();
        dusk/light/s.settled = 0;
          L129:
        if (i4 == 0) goto L162;
        if (o6.enabled() == 0) goto L149;
        goto L150;
          L149:
          L150:
        goto L175;
          L162:
        if (o6.enabled() == 0) goto L174;
        goto L175;
          L174:
          L175:
        dusk/light/s.fadeLinear = 0.0f;
        dusk/light/s.fade = dusk/light/s.fadeLinear * dusk/light/s.fadeLinear * 3.0 - 2.0f * dusk/light/s.fadeLinear;
        dusk/light/s.WORLD.reset();
        dusk/light/s.HAND.reset();
        dusk/light/s.slotCount = 3;
        dusk/light/s.maskStarted = 0;
        dusk/light/s.handDrawn = 0;
        if (Float.compare(dusk/light/s.fade, 0.0f) <= 0) goto L266;
        if (o5.field_1687 == null) goto L266;
        if (o5.field_1724 == null) goto L266;
        if (o5.field_1773.method_35765() != 0) goto L266;
        if (dusk/light/s.ready() == 0) goto L266;
        goto L267;
          L266:
          L267:
        dusk/light/s.active = 0;
        if (dusk/light/s.active != 0) goto L285;
        dusk/light/s.settled = 0;
        dusk/light/s.inLevel = 0;
        return;
          L285:
        dusk/light/s.inLevel = 1;
        dusk/light/s.ease(o6);
        dusk/light/s.flow = dusk/light/s.flow + dusk/light/s.dt * o6.speed.floatValue();
        if (Float.compare(dusk/light/s.flow, 3600.0) <= 0) goto L333;
        dusk/light/s.flow = dusk/light/s.flow - 3600.0;
          L333:
        dusk/light/s.levelViewProjection.set(mat2).mul(mat);
        o7 = o5.method_1522();
        dusk/light/s.width = o7.field_1482;
        dusk/light/s.height = o7.field_1481;
        dusk/light/s.px = java/lang/Math.max(0.75, (float) dusk/light/s.height / 1080.0);
        if (dusk/light/s.TRACKS.isEmpty() != 0) goto L412;
        dusk/light/s.TRACKS.values().removeIf([lambda: test(l2)]);
          L412:
        return;
    }
    
    static void endLevel() {
            // stack=1 locals=0 len=3
        dusk/light/s.inLevel = 0;
        return;
    }
    
    private static void ease(ItemGlow itemGlow) {
            // stack=6 locals=6 len=161
        o1 = dusk/Wave$Palette.resolve(((java/lang/String) itemGlow.palette.get()), itemGlow.color.argb());
        dusk/light/s.set(dusk/light/s.paletteTarget, 0, o1.first);
        dusk/light/s.set(dusk/light/s.paletteTarget, 3, o1.second);
        dusk/light/s.set(dusk/light/s.paletteTarget, 6, o1.accent);
        if (dusk/light/s.settled == 0) goto L79;
        goto L80;
          L79:
          L80:
        f2 = 1.0f;
        i3 = 0;
          L83:
        if (i3 >= dusk/light/s.palette.length) goto L118;
        dusk/light/s.palette[i3] = dusk/light/s.palette[i3] + dusk/light/s.paletteTarget[i3] - dusk/light/s.palette[i3] * f2;
        i3 += 1;
        goto L83;
          L118:
        i3 = ((java/lang/String) itemGlow.style.get());
        i4 = i3.equals('Aura');
        i5 = i3.equals('Outline');
        if (i4 == 0) goto L161;
        goto L162;
          L161:
          L162:
        dusk/light/s.line = 0.5 + 1.0f - dusk/light/s.line * f2;
        if (i4 == 0) goto L186;
        goto L198;
          L186:
        if (i5 == 0) goto L197;
        goto L198;
          L197:
          L198:
        dusk/light/s.halo = 0.14000000059604645 + 1.0f - dusk/light/s.halo * f2;
        if (i4 == 0) goto L220;
        goto L221;
          L220:
          L221:
        dusk/light/s.wisps = 1.0f + 0.0f - dusk/light/s.wisps * f2;
        dusk/light/s.lineWidth = dusk/light/s.lineWidth + itemGlow.width.floatValue() - dusk/light/s.lineWidth * f2;
        dusk/light/s.glow = dusk/light/s.glow + itemGlow.glow.floatValue() - dusk/light/s.glow * f2;
        dusk/light/s.fill = dusk/light/s.fill + itemGlow.fill.floatValue() - dusk/light/s.fill * f2;
        if (itemGlow.sparkles.enabled() == 0) goto L308;
        goto L309;
          L308:
          L309:
        dusk/light/s.sparkles = 1.0f + 0.0f - dusk/light/s.sparkles * f2;
        dusk/light/s.settled = 1;
        return;
    }
    
    static void extract(class_1297 class_1297, class_10017 class_10017) {
            // stack=8 locals=20 len=280
        if (dusk/light/s.active == 0) goto L19;
        if (dusk/light/s.inLevel == 0) goto L19;
        if (class_10017.field_53333 == 0) goto L20;
          L19:
        return;
          L20:
        o2 = dusk/ItemGlow.RADIANCE;
        o3 = net/minecraft/class_310.method_1551();
        if (dusk/light/s.radiates(class_1297, o2, o3) == 0) goto L46;
        if (dusk/light/s.slotCount < 128) goto L47;
          L46:
        return;
          L47:
        d4 = java/lang/Math.sqrt(class_10017.field_53332);
        f6 = o2.range.floatValue();
        if (Double.compare(d4, (double) f6) <= 0) goto L75;
        return;
          L75:
        o7 = ((dusk/light/s$h) dusk/light/s.TRACKS.get(class_1297.method_5628()));
        l8 = java/lang/System.nanoTime();
        if (o7 != null) goto L129;
        new dusk/light/s$h(dusk/light/s.hash(class_1297.method_5628()));
        o7 = new dusk/light/s$h(dusk/light/s.hash(class_1297.method_5628()));
        dusk/light/s.TRACKS.put(class_1297.method_5628(), o7);
          L129:
        o7.seen = l8;
        f10 = 1.0f - dusk/light/s.smoothstep(f6 * 0.800000011920929, f6, (float) d4);
        f10 = f10 * dusk/light/s.visibility(o3, (float) d4);
        if ((class_1297 instanceof net/minecraft/class_1309) == 0) goto L208;
        o11 = ((net/minecraft/class_1309) class_1297);
        if (o11.method_29504() == 0) goto L208;
        f10 = f10 * 1.0f - java/lang/Math.min(1.0f, (float) o11.field_6213 / 10.0);
          L208:
        o11 = 0;
        f12 = 0.0f;
        if (o2.health.enabled() == 0) goto L288;
        if ((class_1297 instanceof net/minecraft/class_1309) == 0) goto L288;
        o13 = ((net/minecraft/class_1309) class_1297);
        if (Float.compare(o13.method_6063(), 0.0f) <= 0) goto L288;
        f14 = java/lang/Math.clamp(o13.method_6032() / o13.method_6063(), 0.0f, 1.0f);
        o11 = 16740252;
        f12 = 0.8999999761581421 * 1.0f - dusk/light/s.smoothstep(0.30000001192092896, 0.949999988079071, f14);
          L288:
        if (o2.rarity.enabled() == 0) goto L342;
        if ((class_1297 instanceof net/minecraft/class_1542) == 0) goto L342;
        o13 = ((net/minecraft/class_1542) class_1297);
        f14 = dusk/light/s.RARITY[o13.method_6983().method_7932().ordinal()];
        if (f14 == 0) goto L342;
        o11 = f14;
        f12 = 0.800000011920929;
          L342:
        if (class_1297 != o3.field_1692) goto L358;
        goto L359;
          L358:
          L359:
        dusk/light/s.step(f10, 1, 0, o11, f12);
        dusk/light/s.slotCount = dusk/light/s.slotCount + 1;
        o13 = dusk/light/s.slotCount;
        f14 = o13 * 16;
        f15 = java/lang/Math.max(0.6000000238418579, 0.3499999940395355 * java/lang/Math.max(class_10017.field_53329, class_10017.field_53330));
        f16 = class_10017.field_53329 * 0.5 + f15;
        o17 = o3.field_1773.method_19418().method_71156();
        dusk/light/s.project(dusk/light/s.levelViewProjection, (float) class_10017.field_53325 - o17.field_1352, (float) class_10017.field_53326 - o17.field_1351, (float) class_10017.field_53327 - o17.field_1350, f16, (-f15), class_10017.field_53330 + f15, f14);
        f18 = dusk/light/s.slots[f14 + 3] - dusk/light/s.slots[f14 + 1];
        if ((class_1297 instanceof net/minecraft/class_1542) == 0) goto L524;
        goto L527;
          L524:
          L527:
        f19 = java/lang/Math.clamp(0.6000000238418579, 0.5, 1.0f);
        dusk/light/s.clampToScreen(f14);
        dusk/light/s.fillSlot(f14, o7, f19, (float) d4);
        new dusk/light/s$k(dusk/light/s.frame, o13);
        class_10017.setData(dusk/light/s.MARK, new dusk/light/s$k(dusk/light/s.frame, o13));
        goto L577;
        o2 = f18 / 150.0 * dusk/light/s.px;
        dusk/light/s.fail(o2);
          L577:
        return;
    }
    
    private static boolean radiates(class_1297 class_1297, ItemGlow itemGlow, class_310 class_310) {
            // stack=2 locals=5 len=67
        if ((class_1297 instanceof net/minecraft/class_1657) == 0) goto L44;
        if (itemGlow.players.enabled() == 0) goto L42;
        if (class_1297 != class_310.field_1724) goto L38;
        if (class_310.field_1690.method_31044().method_31034() != 0) goto L42;
          L38:
        goto L43;
          L42:
          L43:
        return 0;
          L44:
        if ((class_1297 instanceof net/minecraft/class_1542) == 0) goto L59;
        return itemGlow.drops.enabled();
          L59:
        if ((class_1297 instanceof net/minecraft/class_1531) != 0) goto L73;
        if ((class_1297 instanceof net/minecraft/class_1309) != 0) goto L75;
          L73:
        return 0;
          L75:
        o3 = ((java/lang/String) itemGlow.mobs.get());
        i4 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o3.equals('Monsters') == 0) goto L149;
        i4 = 0;
        goto L149;
        if (o3.equals('All') == 0) goto L149;
        i4 = 1;
          L149:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L188;
        goto L188;
          L187:
          L188:
        return 0;
    }
    
    static class_11659 collector(class_10017 class_10017, class_11659 class_11659) {
            // stack=5 locals=4 len=37
        if (0 == 0) goto L6;
        return class_11659;
          L6:
        o2 = ((dusk/light/s$k) class_10017.getData(dusk/light/s.MARK));
        if (o2 == null) goto L44;
        // lcmp o2.frame <=> dusk/light/s.frame
        if (cmp != 0) goto L44;
        if (dusk/light/s.active == 0) goto L44;
        if (0 == 0) goto L46;
          L44:
        return class_11659;
          L46:
        i3 = 1006632960 | o2.slot;
        new dusk/light/w(class_11659, class_11659, [lambda: marker(i3)]);
        return new dusk/light/w(class_11659, class_11659, [lambda: marker(i3)]);
    }
    
    static void onDamage(class_1297 class_1297, int int, int int2) {
            // stack=2 locals=5 len=35
        if (class_1297 == null) goto L33;
        if (int >= 0) goto L12;
        if (int2 < 0) goto L33;
          L12:
        if (dusk/ItemGlow.RADIANCE.enabled() == 0) goto L33;
        if (dusk/ItemGlow.RADIANCE.hits.enabled() != 0) goto L34;
          L33:
        return;
          L34:
        o3 = net/minecraft/class_310.method_1551();
        if (class_1297 != o3.field_1724) goto L58;
        dusk/light/s.hit(dusk/light/s.ARM_TRACK);
        dusk/light/s.hit(dusk/light/s.HELD_TRACK);
          L58:
        o4 = ((dusk/light/s$h) dusk/light/s.TRACKS.get(class_1297.method_5628()));
        if (o4 == null) goto L83;
        dusk/light/s.hit(o4);
          L83:
        return;
    }
    
    private static void hit(s$h sh) {
            // stack=2 locals=1 len=7
        sh.flash = 1.0f;
        sh.ripple = 0.0f;
        return;
    }
    
    static class_4588 maskBuffer(int int, class_1921 class_1921) {
            // stack=3 locals=4 len=43
        if (int & -16777216 == 1006632960) goto L12;
        return null;
          L12:
        i2 = int & 255;
        if (class_1921.method_24295() == 0) goto L29;
        goto L40;
          L29:
          L40:
        o3 = ((net/minecraft/class_1921) class_1921.method_23289().orElse(null));
        if (dusk/light/s.active == 0) goto L62;
        if (o3 == null) goto L62;
        if (i2 <= 0) goto L62;
        if (i2 < 128) goto L66;
          L62:
        return dusk/light/s$n.INSTANCE;
          L66:
        if (i2 >= 3) goto L77;
        goto L80;
          L77:
          L80:
        return dusk/light/s.WORLD.consumer(i2, o3);
    }
    
    static void drawWorldMask() {
            // stack=4 locals=2 len=46
        if (0 == 0) goto L5;
        return;
          L5:
        if (dusk/light/s.active != 0) goto L12;
        return;
          L12:
        if (dusk/light/s.WORLD.isEmpty() == 0) goto L22;
        return;
          L22:
        o0 = net/minecraft/class_310.method_1551().method_1522();
        o1 = o0.method_71640();
        if (o1 != null) goto L45;
        dusk/light/s.WORLD.reset();
        return;
          L45:
        dusk/light/s.TARGETS.ensure(o0.field_1482, o0.field_1481);
        if (dusk/light/s.maskStarted != 0) goto L79;
        goto L80;
          L79:
          L80:
        dusk/light/s.TARGETS.maskView.draw(o1, 1, 0);
        dusk/light/s.maskStarted = 1;
        goto L101;
        o0 = dusk/light/s.WORLD;
        dusk/light/s.WORLD.reset();
        dusk/light/s.fail(o0);
          L101:
        return;
    }
    
    static void hudProjection(int int, int int2, float float) {
            // stack=5 locals=3 len=14
        dusk/light/s.hudProjection.setPerspective(float * 0.01745329238474369, (float) int / (float) int2, 0.05000000074505806, 100.0);
        return;
    }
    
    static float handLight(float[] floatArr) {
            // stack=5 locals=2 len=23
        java/lang/System.arraycopy(dusk/light/s.palette, 0, floatArr, 0, dusk/light/s.palette.length);
        o1 = dusk/ItemGlow.RADIANCE;
        if (dusk/light/s.active == 0) goto L49;
        if (o1.hand.enabled() != 0) goto L43;
        if (o1.items.enabled() == 0) goto L49;
          L43:
        goto L50;
          L49:
          L50:
        return 0.0f;
    }
    
    static class_11659 handCollector(class_11659 class_11659) {
            // stack=8 locals=4 len=51
        if (dusk/light/s.active != 0) goto L8;
        return class_11659;
          L8:
        o1 = dusk/ItemGlow.RADIANCE;
        i2 = o1.hand.enabled();
        i3 = o1.items.enabled();
        if (i2 != 0) goto L38;
        if (i3 != 0) goto L38;
        return class_11659;
          L38:
        dusk/light/s.handMatrix.set(dusk/light/s.hudProjection).mul(com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix());
        dusk/light/s.reset(dusk/light/s.armBounds);
        dusk/light/s.reset(dusk/light/s.heldBounds);
        dusk/light/s.submittingItem = 0;
        1[null] = null;
        dusk/light/s.heldNow[0] = dusk/light/s.heldNow;
        new dusk/light/s$i(i2, i3);
        new dusk/light/w(class_11659, class_11659, new dusk/light/s$i(i2, i3));
        return new dusk/light/w(class_11659, class_11659, new dusk/light/s$i(i2, i3));
    }
    
    static void submittingItem(class_1799 class_1799) {
            // stack=3 locals=1 len=23
        if (class_1799 == null) goto L8;
        goto L9;
          L8:
          L9:
        dusk/light/s.submittingItem = 0;
        if (class_1799 == null) goto L44;
        if (class_1799.method_7960() != 0) goto L44;
        if (dusk/light/s.heldNow[0] != null) goto L38;
        goto L39;
          L38:
          L39:
        0[1] = class_1799.method_7909();
          L44:
        return;
    }
    
    static void drawHandMask() {
            // stack=5 locals=12 len=186
        if (dusk/light/s.active != 0) goto L7;
        return;
          L7:
        if (dusk/light/s.HAND.isEmpty() == 0) goto L17;
        return;
          L17:
        o0 = net/minecraft/class_310.method_1551();
        o1 = o0.field_1724;
        l2 = java/lang/System.nanoTime();
        if (Float.compare((float) l2 - dusk/light/s.handSeen, 250000000.0) <= 0) goto L55;
        dusk/light/s.ARM_TRACK.restart();
        dusk/light/s.HELD_TRACK.restart();
          L55:
        dusk/light/s.handSeen = l2;
        if (dusk/light/s.heldNow[0] != dusk/light/s.heldLast[0]) goto L85;
        if (dusk/light/s.heldNow[1] == dusk/light/s.heldLast[1]) goto L92;
          L85:
        dusk/light/s.HELD_TRACK.reveal = 0.0f;
          L92:
        dusk/light/s.heldLast[0] = dusk/light/s.heldNow[0];
        dusk/light/s.heldLast[1] = dusk/light/s.heldNow[1];
        o4 = dusk/ItemGlow.RADIANCE;
        if (o1 != null) goto L125;
        goto L143;
          L125:
          L143:
        f5 = java/lang/Math.clamp(o1.method_6032() / java/lang/Math.max(o1.method_6063(), 1.0f), 0.0f, 1.0f);
        if (o4.health.enabled() == 0) goto L161;
        goto L162;
          L161:
          L162:
        i6 = 0;
        if (o4.health.enabled() == 0) goto L195;
        goto L196;
          L195:
          L196:
        f7 = 0.0f;
        dusk/light/s.step(dusk/light/s.ARM_TRACK, 1.0f, 0, i6, f7);
        i8 = i6;
        f9 = f7;
        if (o4.rarity.enabled() == 0) goto L285;
        if (o1 == null) goto L285;
        i10 = dusk/light/s.RARITY[java/lang/Math.max(o1.method_6047().method_7932().ordinal(), o1.method_6079().method_7932().ordinal())];
        if (i10 == 0) goto L285;
        if (Float.compare(f9, 0.5) >= 0) goto L285;
        i8 = i10;
        f9 = 0.800000011920929;
          L285:
        dusk/light/s.step(dusk/light/s.HELD_TRACK, 1.0f, 0, i8, f9);
        dusk/light/s.handSlot(1, dusk/light/s.ARM_TRACK, dusk/light/s.armBounds);
        dusk/light/s.handSlot(2, dusk/light/s.HELD_TRACK, dusk/light/s.heldBounds);
        i10 = o0.method_1522();
        o11 = i10.method_71640();
        if (o11 != null) goto L342;
        dusk/light/s.HAND.reset();
        return;
          L342:
        dusk/light/s.TARGETS.ensure(i10.field_1482, i10.field_1481);
        if (dusk/light/s.maskStarted != 0) goto L379;
        goto L380;
          L379:
          L380:
        dusk/light/s.TARGETS.maskView.draw(o11, 1, 0);
        dusk/light/s.maskStarted = 1;
        dusk/light/s.handDrawn = 1;
        goto L405;
        o0 = dusk/light/s.HAND;
        dusk/light/s.HAND.reset();
        dusk/light/s.fail(o0);
          L405:
        return;
    }
    
    private static void handSlot(int int, s$h sh, float[] floatArr) {
            // stack=6 locals=4 len=62
        i3 = int * 16;
        java/lang/System.arraycopy(floatArr, 0, dusk/light/s.slots, i3, 4);
        dusk/light/s.clampToScreen(i3);
        if (Float.compare(dusk/light/s.slots[i3], dusk/light/s.slots[i3 + 2]) >= 0) goto L53;
        if (Float.compare(dusk/light/s.slots[i3 + 1], dusk/light/s.slots[i3 + 3]) < 0) goto L85;
          L53:
        i3 + 1[0.0f] = 0.0f;
        dusk/light/s.slots[i3] = dusk/light/s.slots;
        i3 + 3[-1.0] = -1.0;
        dusk/light/s.slots[i3 + 2] = dusk/light/s.slots;
          L85:
        dusk/light/s.fillSlot(i3, sh, 1.0f, 0.0f);
        return;
    }
    
    private static void measure(class_630 class_630, class_4587 class_4587, float[] floatArr) {
            // stack=5 locals=8 len=94
        o3 = ((dusk/lighthooks/M1605) class_630);
        if (class_630.field_3665 != 0) goto L13;
        return;
          L13:
        class_4587.method_22903();
        class_630.method_22703(class_4587);
        if (class_630.field_38456 != 0) goto L170;
        o4 = class_4587.method_23760().method_23761();
        o5 = o3.soberGlow$cubes().iterator();
          L51:
        if (o5.hasNext() == 0) goto L170;
        o6 = ((net/minecraft/class_630$class_628) o5.next());
        i7 = 0;
          L76:
        if (i7 >= 8) goto L167;
        if (i7 & 1 != 0) goto L100;
        goto L105;
          L100:
          L105:
        if (i7 & 2 != 0) goto L124;
        goto L129;
          L124:
          L129:
        if (i7 & 4 != 0) goto L148;
        goto L153;
          L148:
          L153:
        dusk/light/s.include(o6.field_3644, o6.field_3647 / 16.0, o6.field_3643, o6.field_3646 / 16.0, floatArr);
        i7 += 1;
        goto L76;
          L167:
        goto L51;
          L170:
        o4 = o3.soberGlow$children().values().iterator();
          L188:
        if (o4.hasNext() == 0) goto L220;
        o5 = ((net/minecraft/class_630) o4.next());
        dusk/light/s.measure(o5, class_4587, floatArr);
        goto L188;
          L220:
        class_4587.method_22909();
        return;
    }
    
    private static void include(Matrix4f mat, float float, float float2, float float3, float[] floatArr) {
            // stack=6 locals=7 len=78
        mat.transform(dusk/light/s.corner.set(float, float2, float3, 1.0f));
        dusk/light/s.handMatrix.transform(dusk/light/s.corner);
        if (Float.compare(dusk/light/s.corner.w, 9.999999747378752e-05) > 0) goto L39;
        return;
          L39:
        f5 = dusk/light/s.corner.x / dusk/light/s.corner.w * 0.5 + 0.5 * (float) dusk/light/s.width;
        f6 = dusk/light/s.corner.y / dusk/light/s.corner.w * 0.5 + 0.5 * (float) dusk/light/s.height;
        floatArr[0] = java/lang/Math.min(floatArr[0], f5);
        floatArr[1] = java/lang/Math.min(floatArr[1], f6);
        floatArr[2] = java/lang/Math.max(floatArr[2], f5);
        floatArr[3] = java/lang/Math.max(floatArr[3], f6);
        return;
    }
    
    private static void step(s$h sh, float float, boolean boolean, int int, float float2) {
            // stack=8 locals=7 len=173
        f5 = 1.0f - (float) java/lang/Math.exp((double) (-dusk/light/s.dt) * 9.0);
        sh.presence = sh.presence + float - sh.presence * f5;
        if (boolean == 0) goto L48;
        goto L49;
          L48:
          L49:
        sh.focus.focus = 1.0f + 0.0f - sh.focus * 1.0f - (float) java/lang/Math.exp((double) (-dusk/light/s.dt) * 8.0);
        sh.reveal = java/lang/Math.min(1.0f, sh.reveal + dusk/light/s.dt / 0.6000000238418579);
        sh.flash = sh.flash * (float) java/lang/Math.exp((double) (-dusk/light/s.dt) * 5.0);
        sh.ripple = java/lang/Math.min(1.0f, sh.ripple + dusk/light/s.dt / 0.699999988079071);
        if (Float.compare(sh.tint, 0.0010000000474974513) > 0) goto L156;
        if (Float.compare(float2, 0.0f) <= 0) goto L156;
        goto L171;
          L156:
          L171:
        f6 = 1.0f - (float) java/lang/Math.exp((double) (-dusk/light/s.dt) * 4.0);
        if (Float.compare(float2, 0.0f) <= 0) goto L267;
        sh.tintR = sh.tintR + (float) int >> 16 & 255 / 255.0 - sh.tintR * f6;
        sh.tintG = sh.tintG + (float) int >> 8 & 255 / 255.0 - sh.tintG * f6;
        sh.tintB = sh.tintB + (float) int & 255 / 255.0 - sh.tintB * f6;
          L267:
        sh.tint = sh.tint + float2 - sh.tint * 1.0f - (float) java/lang/Math.exp((double) (-dusk/light/s.dt) * 4.0);
        return;
    }
    
    private static void fillSlot(int int, s$h sh, float float, float float2) {
            // stack=5 locals=4 len=86
        dusk/light/s.slots[int + 4] = sh.tintR;
        dusk/light/s.slots[int + 5] = sh.tintG;
        dusk/light/s.slots[int + 6] = sh.tintB;
        dusk/light/s.slots[int + 7] = sh.tint;
        dusk/light/s.slots[int + 8] = sh.presence;
        dusk/light/s.slots[int + 9] = sh.focus;
        dusk/light/s.slots[int + 10] = sh.flash;
        dusk/light/s.slots[int + 11] = sh.ripple;
        dusk/light/s.slots[int + 12] = dusk/light/s.smoothstep(0.0f, 1.0f, sh.reveal);
        dusk/light/s.slots[int + 13] = float;
        dusk/light/s.slots[int + 14] = sh.seed;
        dusk/light/s.slots[int + 15] = float2;
        return;
    }
    
    private static void project(Matrix4f mat, float float, float float2, float float3, float float4, float float5, float float6, int int) {
            // stack=7 locals=15 len=131
        f8 = inf;
        f9 = inf;
        f10 = -inf;
        f11 = -inf;
        i12 = 0;
          L23:
        if (i12 >= 8) goto L224;
        if (i12 & 1 != 0) goto L48;
        goto L50;
          L48:
          L50:
        if (i12 & 2 != 0) goto L64;
        goto L66;
          L64:
          L66:
        if (i12 & 4 != 0) goto L81;
        goto L83;
          L81:
          L83:
        (-float4) + float4.transform(float2.set(float5 + float6, float3, (-float4) + float4, 1.0f));
        if (Float.compare(dusk/light/s.corner.w, 0.05000000074505806) > 0) goto L126;
        f9 = 0.0f;
        f8 = 0.0f;
        f10 = (float) dusk/light/s.width;
        f11 = (float) dusk/light/s.height;
        goto L224;
          L126:
        f13 = dusk/light/s.corner.x / dusk/light/s.corner.w * 0.5 + 0.5 * (float) dusk/light/s.width;
        f14 = dusk/light/s.corner.y / dusk/light/s.corner.w * 0.5 + 0.5 * (float) dusk/light/s.height;
        f8 = java/lang/Math.min(f8, f13);
        f9 = java/lang/Math.min(f9, f14);
        f10 = java/lang/Math.max(f10, f13);
        f11 = java/lang/Math.max(f11, f14);
        i12 += 1;
        goto L23;
          L224:
        dusk/light/s.slots[int] = f8;
        dusk/light/s.slots[int + 1] = f9;
        dusk/light/s.slots[int + 2] = f10;
        dusk/light/s.slots[int + 3] = f11;
        return;
    }
    
    private static void clampToScreen(int int) {
            // stack=6 locals=1 len=47
        dusk/light/s.slots[int] = java/lang/Math.max(0.0f, dusk/light/s.slots[int]);
        dusk/light/s.slots[int + 1] = java/lang/Math.max(0.0f, dusk/light/s.slots[int + 1]);
        dusk/light/s.slots[int + 2] = java/lang/Math.min((float) dusk/light/s.width, dusk/light/s.slots[int + 2]);
        dusk/light/s.slots[int + 3] = java/lang/Math.min((float) dusk/light/s.height, dusk/light/s.slots[int + 3]);
        return;
    }
    
    private static float visibility(class_310 class_310, float float) {
            // stack=4 locals=5 len=48
        o2 = class_310.field_1773.method_19418().method_19334();
        switch (dusk/light/s$o.$SwitchMap$net$minecraft$world$level$material$FogType[o2.ordinal()]) {
          // (switch bodies unparsed)
        }
          L44:
        goto L58;
          L50:
        goto L58;
          L55:
          L58:
        f3 = 3.4028234663852886e+38;
        o4 = class_310.field_1724;
        if (o4 == null) goto L100;
        if (o4.method_6059(net/minecraft/class_1294.field_5919) != 0) goto L92;
        if (o4.method_6059(net/minecraft/class_1294.field_38092) == 0) goto L100;
          L92:
        f3 = java/lang/Math.min(f3, 8.0);
          L100:
        if (Float.compare(f3, 3.4028234663852886e+38) != 0) goto L112;
        goto L124;
          L112:
          L124:
        return 1.0f - dusk/light/s.smoothstep(f3 * 0.44999998807907104, f3, float);
    }
    
    static void composite() {
            // stack=10 locals=20 len=171
        i0 = dusk/light/s.maskStarted;
        dusk/light/s.maskStarted = 0;
        if (dusk/light/s.active == 0) goto L18;
        if (i0 != 0) goto L19;
          L18:
        return;
          L19:
        l1 = java/lang/System.nanoTime();
        o3 = net/minecraft/class_310.method_1551();
        o4 = o3.method_1522();
        o5 = o4.method_71639();
        if (o5 == null) goto L64;
        if (dusk/light/s.TARGETS.fits(o4.field_1482, o4.field_1481) != 0) goto L65;
          L64:
        return;
          L65:
        i6 = dusk/light/s.reach();
        if (dusk/light/s.rects(i6) != 0) goto L79;
        return;
          L79:
        o7 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        o8 = o7.createCommandEncoder();
        dusk/light/s.ensureUniforms(o7);
        dusk/light/s.writeUniforms(o8, i6);
        i9 = dusk/light/s.writeSteps(o8, i6);
        o10 = com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST);
        if (dusk/light/s.timing == 0) goto L139;
        goto L140;
          L139:
          L140:
        o11 = null;
        i12 = dusk/light/s.rectCount * 6;
        dusk/light/s.pass(o8, 'coarse field', dusk/light/s.TARGETS.coarseAView, 1, dusk/light/Pipelines.RADIANCE_SEED, i12, [lambda: accept(o10)]);
        o13 = dusk/light/s.TARGETS.coarseAView;
        o14 = dusk/light/s.TARGETS.coarseBView;
        i15 = 0;
          L196:
        if (i15 >= i9) goto L271;
        o16 = o13;
        l17 = (long) i15 * (long) dusk/light/s.stepStride;
        if (i15 != 0) goto L237;
        goto L238;
          L237:
          L238:
        dusk/light/s.pass([lambda: makeConcatWithConstants(i15)], o14, 1, 0, dusk/light/Pipelines.RADIANCE_FLOOD, i12, [lambda: accept(l17, o16, o10)]);
        o13 = o14;
        o14 = o16;
        i15 += 1;
        goto L196;
          L271:
        i15 = o13;
        dusk/light/s.pass(o8, 'field', dusk/light/s.TARGETS.fieldView, 1, dusk/light/Pipelines.RADIANCE_REFINE, i12, [lambda: accept(o10, i15)]);
        dusk/light/s.pass(o8, 'light', o5, 0, dusk/light/Pipelines.RADIANCE, i12, [lambda: accept(o10)]);
        if (o11 == null) goto L373;
        o8.timerQueryEnd(o11);
        dusk/light/s.pendingQuery = o11;
        goto L373;
        o19 = o8;
        if (o11 == null) goto L370;
        o8.timerQueryEnd(o11);
        dusk/light/s.pendingQuery = o11;
          L370:
        throw o19;
          L373:
        if (dusk/light/s.timing == 0) goto L396;
        dusk/light/s.timingCpu = dusk/light/s.timingCpu + (double) java/lang/System.nanoTime() - l1 / 1000000.0;
          L396:
        goto L404;
        o3 = dusk/light/s.beginTiming(o8);
        dusk/light/s.fail(o3);
          L404:
        return;
    }
    
    private static void pass(CommandEncoder commandEncoder, String s, GpuTextureView gpuTextureView, boolean boolean, RenderPipeline renderPipeline, int int, Consumer consumer) {
            // stack=4 locals=10 len=48
        if (boolean == 0) goto L19;
        goto L22;
          L19:
          L22:
        o7 = [lambda: get(s)].createRenderPass(gpuTextureView, java/util/OptionalInt.of(0), java/util/OptionalInt.empty());
        o7.setPipeline(renderPipeline);
        o7.setUniform('SoberRadiance', dusk/light/s.uniforms);
        o7.setUniform('SoberRadianceSlots', dusk/light/s.slotUniforms);
        consumer.accept(o7);
        o7.draw(0, int);
        if (o7 == null) goto L127;
        o7.close();
        goto L127;
        o8 = commandEncoder;
        if (o7 == null) goto L124;
        o7.close();
        goto L124;
        o9 = <stack-empty>;
        o8.addSuppressed(o9);
          L124:
        throw o8;
          L127:
        return;
    }
    
    private static int reach() {
            // stack=3 locals=4 len=57
        f0 = dusk/light/s.haloReach() * dusk/light/s.halo;
        f1 = dusk/light/s.auraReach() * 2.049999952316284 * dusk/light/s.wisps;
        f2 = java/lang/Math.max(f0, f1);
        i3 = 1;
          L28:
        if (i3 >= dusk/light/s.slotCount) goto L68;
        if (Float.compare(dusk/light/s.slots[i3 * 16 + 11], 1.0f) >= 0) goto L62;
        f2 = java/lang/Math.max(f2, 52.0);
        goto L68;
          L62:
        i3 += 1;
        goto L28;
          L68:
        if (Float.compare(dusk/light/s.sparkles, 0.009999999776482582) <= 0) goto L86;
        f2 = java/lang/Math.max(f2, 12.0);
          L86:
        return java/lang/Math.min(126, (int) java/lang/Math.ceil((double) dusk/light/s.lineWidth + f2 * dusk/light/s.px + 3.0));
    }
    
    private static boolean rects(int int) {
            // stack=6 locals=9 len=483
        dusk/light/s.rectCount = 0;
        o1 = new prim array;
        i2 = 0;
        i3 = 1;
          L16:
        if (i3 >= dusk/light/s.slotCount) goto L214;
        i4 = i3 * 16;
        if (Float.compare(dusk/light/s.slots[i4 + 2], dusk/light/s.slots[i4]) < 0) goto L208;
        if (Float.compare(dusk/light/s.slots[i4 + 8], 0.0020000000949949026) > 0) goto L66;
        goto L208;
          L66:
        if (i3 >= 3) goto L80;
        if (dusk/light/s.handDrawn != 0) goto L80;
        goto L208;
          L80:
        f5 = java/lang/Math.max(0.0f, dusk/light/s.slots[i4] - (float) int);
        f6 = java/lang/Math.max(0.0f, dusk/light/s.slots[i4 + 1] - (float) int);
        f7 = java/lang/Math.min((float) dusk/light/s.width, dusk/light/s.slots[i4 + 2] + (float) int);
        f8 = java/lang/Math.min((float) dusk/light/s.height, dusk/light/s.slots[i4 + 3] + (float) int);
        if (Float.compare(f5, f7) >= 0) goto L208;
        if (Float.compare(f6, f8) < 0) goto L171;
        goto L208;
          L171:
        o1[i2 * 4] = f5;
        o1[i2 * 4 + 1] = f6;
        o1[i2 * 4 + 2] = f7;
        o1[i2 * 4 + 3] = f8;
        i2 += 1;
          L208:
        i3 += 1;
        goto L16;
          L214:
        if (i2 != 0) goto L220;
        return 0;
          L220:
        i3 = 1;
          L222:
        if (i3 == 0) goto L467;
        i3 = 0;
        i4 = 0;
          L231:
        if (i4 >= i2) goto L464;
        if (i3 != 0) goto L464;
        f5 = i4 + 1;
          L247:
        if (f5 >= i2) goto L458;
        if (Float.compare(o1[i4 * 4], o1[f5 * 4 + 2]) > 0) goto L452;
        if (Float.compare(o1[f5 * 4], o1[i4 * 4 + 2]) > 0) goto L452;
        if (Float.compare(o1[i4 * 4 + 1], o1[f5 * 4 + 3]) > 0) goto L452;
        if (Float.compare(o1[f5 * 4 + 1], o1[i4 * 4 + 3]) > 0) goto L452;
        o1[i4 * 4] = java/lang/Math.min(o1[i4 * 4], o1[f5 * 4]);
        o1[i4 * 4 + 1] = java/lang/Math.min(o1[i4 * 4 + 1], o1[f5 * 4 + 1]);
        o1[i4 * 4 + 2] = java/lang/Math.max(o1[i4 * 4 + 2], o1[f5 * 4 + 2]);
        o1[i4 * 4 + 3] = java/lang/Math.max(o1[i4 * 4 + 3], o1[f5 * 4 + 3]);
        i2 += 255;
        java/lang/System.arraycopy(o1, i2 * 4, o1, f5 * 4, 4);
        i3 = 1;
        goto L458;
          L452:
        f5 += 1;
        goto L247;
          L458:
        i4 += 1;
        goto L231;
          L464:
        goto L222;
          L467:
        if (i2 <= 16) goto L556;
        i4 = 1;
          L476:
        if (i4 >= i2) goto L554;
        o1[0] = java/lang/Math.min(o1[0], o1[i4 * 4]);
        o1[1] = java/lang/Math.min(o1[1], o1[i4 * 4 + 1]);
        o1[2] = java/lang/Math.max(o1[2], o1[i4 * 4 + 2]);
        o1[3] = java/lang/Math.max(o1[3], o1[i4 * 4 + 3]);
        i4 += 1;
        goto L476;
          L554:
        i2 = 1;
          L556:
        i4 = 0;
          L559:
        if (i4 >= i2) goto L695;
        dusk/light/s.rects[i4 * 4] = (float) java/lang/Math.floor((double) o1[i4 * 4]) / (float) dusk/light/s.width * 2.0f - 1.0f;
        dusk/light/s.rects[i4 * 4 + 1] = (float) java/lang/Math.floor((double) o1[i4 * 4 + 1]) / (float) dusk/light/s.height * 2.0f - 1.0f;
        dusk/light/s.rects[i4 * 4 + 2] = (float) java/lang/Math.ceil((double) o1[i4 * 4 + 2]) / (float) dusk/light/s.width * 2.0f - 1.0f;
        dusk/light/s.rects[i4 * 4 + 3] = (float) java/lang/Math.ceil((double) o1[i4 * 4 + 3]) / (float) dusk/light/s.height * 2.0f - 1.0f;
        i4 += 1;
        goto L559;
          L695:
        dusk/light/s.rectCount = i2;
        return 1;
    }
    
    private static void writeUniforms(CommandEncoder commandEncoder, int int) {
            // stack=8 locals=7 len=159
        f2 = dusk/light/s.haloReach() * dusk/light/s.px;
        f3 = dusk/light/s.auraReach() * dusk/light/s.px;
        o4 = com/mojang/blaze3d/buffers/Std140Builder.intoBuffer(dusk/light/s.staging.clear()).putVec4((float) dusk/light/s.width, (float) dusk/light/s.height, dusk/light/s.px, dusk/light/s.flow).putVec4(dusk/light/s.lineWidth * dusk/light/s.px, dusk/light/s.line, dusk/light/s.halo, dusk/light/s.wisps).putVec4(f2, f3, 0.4000000059604645 + 0.800000011920929 * dusk/light/s.glow, dusk/light/s.fill).putVec4(dusk/light/s.palette[0], dusk/light/s.palette[1], dusk/light/s.palette[2], dusk/light/s.fade).putVec4(dusk/light/s.palette[3], dusk/light/s.palette[4], dusk/light/s.palette[5], (float) int).putVec4(dusk/light/s.palette[6], dusk/light/s.palette[7], dusk/light/s.palette[8], dusk/light/s.sparkles);
        i5 = 0;
          L150:
        if (i5 >= 16) goto L207;
        o4.putVec4(dusk/light/s.rects[i5 * 4], dusk/light/s.rects[i5 * 4 + 1], dusk/light/s.rects[i5 * 4 + 2], dusk/light/s.rects[i5 * 4 + 3]);
        i5 += 1;
        goto L150;
          L207:
        commandEncoder.writeToBuffer(dusk/light/s.uniforms.slice(), o4.get());
        i5 = com/mojang/blaze3d/buffers/Std140Builder.intoBuffer(dusk/light/s.slotStaging.clear());
        i6 = 0;
          L238:
        if (i6 >= dusk/light/s.slotCount * 16) goto L291;
        i5.putVec4(dusk/light/s.slots[i6], dusk/light/s.slots[i6 + 1], dusk/light/s.slots[i6 + 2], dusk/light/s.slots[i6 + 3]);
        i6 += 4;
        goto L238;
          L291:
        commandEncoder.writeToBuffer(dusk/light/s.slotUniforms.slice(0L, (long) dusk/light/s.slotCount * 16 * 4), i5.get());
        return;
    }
    
    private static float haloReach() {
            // stack=3 locals=0 len=6
        return 12.0 + 36.0 * dusk/light/s.glow;
    }
    
    private static float auraReach() {
            // stack=3 locals=0 len=6
        return 14.0 + 34.0 * dusk/light/s.glow;
    }
    
    private static int writeSteps(CommandEncoder commandEncoder, int int) {
            // stack=8 locals=5 len=55
        i2 = java/lang/Integer.highestOneBit(java/lang/Math.max(1, int + 1 / 2));
        i3 = 0;
        dusk/light/s.stepStaging.clear();
        i4 = i2;
          L25:
        if (i4 < 1) goto L64;
        if (i3 >= 8) goto L64;
        i3 += 1;
        dusk/light/s.stepStaging.putFloat(i3 * dusk/light/s.stepStride, (float) i4);
        i4 = i4 >> 1;
        goto L25;
          L64:
        dusk/light/s.stepStaging.limit(i3 * dusk/light/s.stepStride);
        commandEncoder.writeToBuffer(dusk/light/s.stepUniforms.slice(0L, (long) i3 * (long) dusk/light/s.stepStride), dusk/light/s.stepStaging);
        return i3;
    }
    
    private static boolean ready() {
            // stack=2 locals=1 len=28
        o0 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (0 != 0) goto L62;
        if (dusk/light/s.valid(o0, dusk/light/Pipelines.RADIANCE_MASK) == 0) goto L62;
        if (dusk/light/s.valid(o0, dusk/light/Pipelines.RADIANCE_SEED) == 0) goto L62;
        if (dusk/light/s.valid(o0, dusk/light/Pipelines.RADIANCE_FLOOD) == 0) goto L62;
        if (dusk/light/s.valid(o0, dusk/light/Pipelines.RADIANCE_REFINE) == 0) goto L62;
        if (dusk/light/s.valid(o0, dusk/light/Pipelines.RADIANCE) == 0) goto L62;
        goto L63;
          L62:
          L63:
        return 0;
    }
    
    private static boolean valid(GpuDevice gpuDevice, RenderPipeline renderPipeline) {
            // stack=2 locals=2 len=5
        return gpuDevice.precompilePipeline(renderPipeline).isValid();
    }
    
    private static void ensureUniforms(GpuDevice gpuDevice) {
            // stack=7 locals=1 len=41
        if (dusk/light/s.uniforms == null) goto L7;
        return;
          L7:
        dusk/light/s.uniforms = gpuDevice.createBuffer([lambda: get()], 136, 352);
        dusk/light/s.staging = org/lwjgl/system/MemoryUtil.memAlloc(352);
        dusk/light/s.slotUniforms = gpuDevice.createBuffer([lambda: get()], 136, 8192);
        dusk/light/s.slotStaging = org/lwjgl/system/MemoryUtil.memAlloc(8192);
        dusk/light/s.stepStride = java/lang/Math.max(16, gpuDevice.getUniformOffsetAlignment());
        dusk/light/s.stepUniforms = gpuDevice.createBuffer([lambda: get()], 136, (long) dusk/light/s.stepStride * 8);
        dusk/light/s.stepStaging = org/lwjgl/system/MemoryUtil.memCalloc(dusk/light/s.stepStride * 8);
        return;
    }
    
    private static void fail(Throwable throwable) {
            // stack=3 locals=2 len=14
        o1 = throwable.toString();
        if (o1.equals(dusk/light/s.lastError) != 0) goto L31;
        dusk/light/s.lastError = o1;
        dusk/Wave.LOGGER.error('Sober Item Glow failed', throwable);
          L31:
        return;
    }
    
    static void setTiming(boolean boolean) {
            // stack=2 locals=1 len=9
        dusk/light/s.timing = boolean;
        dusk/light/s.timingGpu = 0.0;
        dusk/light/s.timingCpu = 0.0;
        dusk/light/s.timingFrames = 0;
        return;
    }
    
    private static GpuQuery beginTiming(CommandEncoder commandEncoder) {
            // stack=14 locals=2 len=109
        if (dusk/light/s.pendingQuery == null) goto L218;
        o1 = dusk/light/s.pendingQuery.getValue();
        if (o1.isEmpty() == 0) goto L24;
        return null;
          L24:
        dusk/light/s.pendingQuery.close();
        dusk/light/s.pendingQuery = null;
        dusk/light/s.timingGpu = dusk/light/s.timingGpu + (double) o1.getAsLong() / 1000000.0;
        dusk/light/s.timingFrames = dusk/light/s.timingFrames + 1;
        if (dusk/light/s.timingFrames + 1 != 240) goto L218;
        /* new java/lang/Object[] */
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(dusk/light/s.timingCpu / (double) dusk/light/s.timingFrames);
        0[java/util/Locale.ROOT] = java/lang/String.format('%.3f', 1, new array);
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(dusk/light/s.timingGpu / (double) dusk/light/s.timingFrames);
        1[java/util/Locale.ROOT] = java/lang/String.format('%.3f', 1, new array);
        if (dusk/light/s.handDrawn == 0) goto L155;
        goto L156;
          L155:
          L156:
        2[dusk/light/s.slotCount - 3] = java/lang/Integer.valueOf(2 + 0);
        new array[3] = java/lang/Integer.valueOf(dusk/light/s.rectCount);
        new array[4] = java/lang/Integer.valueOf(dusk/light/s.width);
        new array[5] = java/lang/Integer.valueOf(dusk/light/s.height);
        new array[6] = dusk/ItemGlow.RADIANCE.style.get();
        new array.info(new array, new array);
        dusk/light/s.timingGpu = 0.0;
        dusk/light/s.timingCpu = 0.0;
        dusk/light/s.timingFrames = 0;
          L218:
        return commandEncoder.timerQueryBegin();
    }
    
    private static void reset(float[] floatArr) {
            // stack=6 locals=1 len=17
        1[inf] = inf;
        floatArr[0] = floatArr;
        3[-inf] = -inf;
        floatArr[2] = floatArr;
        return;
    }
    
    private static float hash(int int) {
            // stack=3 locals=2 len=27
        i1 = int * -1640531527;
        i1 = i1 ^ i1 >>> 15;
        i1 = i1 * -2048144789;
        i1 = i1 ^ i1 >>> 13;
        return (float) i1 & 65535 / 65536.0;
    }
    
    private static float smoothstep(float float, float float2, float float3) {
            // stack=4 locals=4 len=21
        f3 = java/lang/Math.clamp(float3 - float / float2 - float, 0.0f, 1.0f);
        return f3 * f3 * 3.0 - 2.0f * f3;
    }
    
    private static float approach(float float, float float2, float float3) {
            // stack=3 locals=3 len=16
        if (Float.compare(float, float2) >= 0) goto L16;
        goto L23;
          L16:
          L23:
        return java/lang/Math.max(float2, float - float3);
    }
    
    private static void set(float[] floatArr, int int, int int2) {
            // stack=4 locals=3 len=36
        floatArr[int] = (float) int2 >> 16 & 255 / 255.0;
        floatArr[int + 1] = (float) int2 >> 8 & 255 / 255.0;
        floatArr[int + 2] = (float) int2 & 255 / 255.0;
        return;
    }
    
    private static /*syn*/ String lambda$ensureUniforms$10() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow flood steps';
    }
    
    private static /*syn*/ String lambda$ensureUniforms$9() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow slots';
    }
    
    private static /*syn*/ String lambda$ensureUniforms$8() {
            // stack=1 locals=0 len=2
        return 'Sober Item Glow uniforms';
    }
    
    private static /*syn*/ String lambda$pass$7(String s) {
            // stack=1 locals=1 len=3
        return [lambda: makeConcatWithConstants(s)];
    }
    
    private static /*syn*/ void lambda$composite$6(class_12137 class_12137, RenderPass renderPass) {
            // stack=4 locals=2 len=13
        renderPass.bindTexture('MaskSampler', dusk/light/s.TARGETS.maskView, class_12137);
        renderPass.bindTexture('FieldSampler', dusk/light/s.TARGETS.fieldView, class_12137);
        return;
    }
    
    private static /*syn*/ void lambda$composite$5(class_12137 class_12137, GpuTextureView gpuTextureView, RenderPass renderPass) {
            // stack=4 locals=3 len=12
        renderPass.bindTexture('MaskSampler', dusk/light/s.TARGETS.maskView, class_12137);
        renderPass.bindTexture('FloodSampler', gpuTextureView, class_12137);
        return;
    }
    
    private static /*syn*/ void lambda$composite$4(long long, GpuTextureView gpuTextureView, class_12137 class_12137, RenderPass renderPass) {
            // stack=7 locals=5 len=13
        renderPass.setUniform('RadianceStep', dusk/light/s.stepUniforms.slice(long, 16));
        renderPass.bindTexture('FloodSampler', gpuTextureView, class_12137);
        return;
    }
    
    private static /*syn*/ void lambda$composite$3(class_12137 class_12137, RenderPass renderPass) {
            // stack=4 locals=2 len=7
        renderPass.bindTexture('MaskSampler', dusk/light/s.TARGETS.maskView, class_12137);
        return;
    }
    
    private static /*syn*/ int lambda$collector$2(int int) {
            // stack=1 locals=1 len=2
        return int;
    }
    
    private static /*syn*/ boolean lambda$beginFrame$1(long long, s$h sh) {
            // stack=4 locals=3 len=11
        // lcmp long - sh.seen <=> 2000000000
        if (cmp <= 0) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private static /*syn*/ String lambda$static$0() {
            // stack=1 locals=0 len=2
        return 'sober:radiance';
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=99
        new prim array[0] = 0;
        new prim array[1] = 16767354;
        new prim array[2] = 8840959;
        new prim array[3] = 16746220;
        dusk/light/s.RARITY = new prim array;
        dusk/light/s.MARK = net/fabricmc/fabric/api/client/rendering/v1/RenderStateDataKey.create([lambda: get()]);
        new dusk/light/q('Sober world glow');
        dusk/light/s.WORLD = new dusk/light/q('Sober world glow');
        new dusk/light/q('Sober hand glow');
        dusk/light/s.HAND = new dusk/light/q('Sober hand glow');
        new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap();
        dusk/light/s.TRACKS = new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap();
        new dusk/light/s$h(0.13699999451637268);
        dusk/light/s.ARM_TRACK = new dusk/light/s$h(0.13699999451637268);
        new dusk/light/s$h(0.5709999799728394);
        dusk/light/s.HELD_TRACK = new dusk/light/s$h(0.5709999799728394);
        new org/joml/Matrix4f();
        dusk/light/s.levelViewProjection = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/light/s.hudProjection = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/light/s.handMatrix = new org/joml/Matrix4f();
        new org/joml/Vector4f();
        dusk/light/s.corner = new org/joml/Vector4f();
        dusk/light/s.width = 1;
        dusk/light/s.height = 1;
        dusk/light/s.px = 1.0f;
        dusk/light/s.slots = new prim array;
        dusk/light/s.slotCount = 3;
        /* new net/minecraft/class_1792[] */
        dusk/light/s.heldNow = new array;
        /* new net/minecraft/class_1792[] */
        dusk/light/s.heldLast = new array;
        dusk/light/s.armBounds = new prim array;
        dusk/light/s.heldBounds = new prim array;
        dusk/light/s.palette = new prim array;
        dusk/light/s.paletteTarget = new prim array;
        new dusk/light/j();
        dusk/light/s.TARGETS = new dusk/light/j();
        dusk/light/s.rects = new prim array;
        return;
    }
}
