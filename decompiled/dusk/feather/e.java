// === dusk/feather/e   (dusk/feather/e.class)
final class e extends java/lang/Object {
    static final float ROOT_X;
    static final float ROOT_Y;
    static final float ROOT_Z;
    private static final t RIG;
    private static final t$u INPUT;
    private static final l MESH;
    private static final y PALETTE;
    private static final Vector3f ROOT;
    private static final Vector3f V;
    private static f trying;
    private static long tryingUntil;
    private static boolean built;
    private static f devDesign;
    private static float lastYaw;
    private static float yawRate;
    private static long lastYawNanos;
    private static final double[] DRAWN;
    private static final double[] MEASURED;
    private static long drawnNanos;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Wardrobe$Wings module() {
            // stack=1 locals=0 len=2
        return dusk/Wardrobe.WINGS;
    }
    
    static boolean wears(class_10055 class_10055) {
            // stack=2 locals=2 len=31
        o1 = net/minecraft/class_310.method_1551().field_1724;
        if (dusk/feather/e.module().enabled() == 0) goto L65;
        if (o1 == null) goto L65;
        if (class_10055.field_53528 != o1.method_5628()) goto L65;
        if (class_10055.field_53333 != 0) goto L65;
        if (class_10055.field_53542 != 0) goto L65;
        if (class_10055.method_62613(net/minecraft/class_4050.field_18078) != 0) goto L65;
        if (0 != 0) goto L65;
        goto L66;
          L65:
          L66:
        return 0;
    }
    
    static boolean hidesElytra(class_10055 class_10055) {
            // stack=1 locals=1 len=11
        if (dusk/feather/e.module().elytra.enabled() == 0) goto L23;
        if (dusk/feather/e.wears(class_10055) == 0) goto L23;
        goto L24;
          L23:
          L24:
        return 0;
    }
    
    static f shown() {
            // stack=4 locals=0 len=15
        if (dusk/feather/e.devDesign == null) goto L10;
        return dusk/feather/e.devDesign;
          L10:
        if (dusk/feather/e.trying == null) goto L30;
        // lcmp java/lang/System.nanoTime() <=> dusk/feather/e.tryingUntil
        if (cmp >= 0) goto L30;
        return dusk/feather/e.trying;
          L30:
        return dusk/feather/e.module().selected();
    }
    
    static void tryOn(f f) {
            // stack=4 locals=1 len=7
        dusk/feather/e.trying = f;
        dusk/feather/e.tryingUntil = java/lang/System.nanoTime() + 400000000;
        return;
    }
    
    static t rig() {
            // stack=1 locals=0 len=2
        return dusk/feather/e.RIG;
    }
    
    static void preview(t$b tb, float float) {
            // stack=3 locals=2 len=5
        dusk/feather/e.RIG.act(tb, float);
        return;
    }
    
    static l update(class_10055 class_10055, int int) {
            // stack=9 locals=8 len=89
        o2 = dusk/feather/e.module();
        o3 = dusk/feather/e.shown();
        dusk/feather/e.read(class_10055, o3, o2);
        i4 = dusk/feather/e.RIG.advance(dusk/feather/e.INPUT);
        if (i4 != 0) goto L40;
        if (dusk/feather/e.built == 0) goto L40;
        return dusk/feather/e.MESH;
          L40:
        dusk/feather/e.built = 1;
        i5 = dusk/feather/e.covered(class_10055.field_53418);
        if (class_10055.field_53532 == 0) goto L86;
        if (class_10055.field_53520 == null) goto L86;
        if (class_10055.field_53520.comp_1627() == null) goto L86;
        if (i5 != 0) goto L86;
        goto L87;
          L86:
          L87:
        i6 = 0;
        if (i5 == 0) goto L108;
        goto L109;
          L108:
          L109:
        if (i6 == 0) goto L120;
        goto L121;
          L120:
          L121:
        2.4000000953674316.set(2.25, 1.0499999523162842 + 0.0f, 0.8999999761581421 + 0.0f);
        f7 = ((java/lang/Double) o2.glow.get()).floatValue() * dusk/feather/e.darkness(int);
        dusk/feather/e.MESH.build(o3, dusk/feather/e.RIG.left, dusk/feather/e.RIG.right, dusk/feather/e.ROOT, o2.size(), dusk/feather/e.PALETTE.of(o3, o2.colour.get().intValue()), f7, dusk/feather/e.RIG.time());
        return dusk/feather/e.MESH;
    }
    
    private static void read(class_10055 class_10055, f f, Wardrobe$Wings wardrobeWings) {
            // stack=5 locals=12 len=193
        o3 = net/minecraft/class_310.method_1551();
        o4 = dusk/feather/e.INPUT;
        if (o3.field_1687 != null) goto L20;
        goto L31;
          L20:
          L31:
        o5 = o3.field_1687.method_8469(class_10055.field_53528);
        if (o5 != null) goto L44;
        goto L49;
          L44:
          L49:
        o6 = o5.method_18798();
        if (o5 == null) goto L66;
        if (o5.method_24828() == 0) goto L70;
          L66:
        goto L71;
          L70:
          L71:
        1.ground = 0;
        if ((o5 instanceof net/minecraft/class_746) == 0) goto L106;
        o7 = ((net/minecraft/class_746) o5);
        if (o7.method_31549().field_7479 == 0) goto L106;
        goto L107;
          L106:
          L107:
        1.flying = 0;
        if (o5 == null) goto L129;
        if (o5.method_5624() == 0) goto L129;
        goto L130;
          L129:
          L130:
        1.sprint = 0;
        o4.vy = (float) o6.field_1351;
        o4.speed = (float) java/lang/Math.hypot(o6.field_1352, o6.field_1350);
        o4.elytra = class_10055.field_53411;
        if (class_10055.field_53458 != 0) goto L188;
        if (class_10055.field_53412 == 0) goto L192;
          L188:
        goto L193;
          L192:
          L193:
        1.water = 0;
        if (class_10055.field_53413 != 0) goto L215;
        if (class_10055.method_62613(net/minecraft/class_4050.field_18080) == 0) goto L219;
          L215:
        goto L220;
          L219:
          L220:
        1.seated = 0;
        o4.crouch = class_10055.field_53410;
        o4.hurt = class_10055.field_53460;
        o4.pitch = class_10055.field_53448;
        o4.walk = class_10055.field_53450;
        o4.walkSpeed = class_10055.field_53451;
        o4.restOpen = wardrobeWings.restsOpen();
        o4.flapOnJump = wardrobeWings.flapOnJump();
        o4.kind = f.kind;
        o7 = (float) java/lang/Math.toRadians((double) class_10055.field_53446);
        l8 = java/lang/System.nanoTime();
        f10 = (float) l8 - dusk/feather/e.lastYawNanos / 1000000000.0;
        // lcmp dusk/feather/e.lastYawNanos <=> 0L
        if (cmp == 0) goto L341;
        if (Float.compare(f10, 0.5) <= 0) goto L358;
          L341:
        dusk/feather/e.yawRate = 0.0f;
        dusk/feather/e.lastYaw = o7;
        dusk/feather/e.lastYawNanos = l8;
        goto L420;
          L358:
        if (Float.compare(f10, 0.0005000000237487257) <= 0) goto L420;
        f11 = (float) java/lang/Math.IEEEremainder((double) o7 - dusk/feather/e.lastYaw, 6.283185307179586);
        dusk/feather/e.yawRate = dusk/feather/e.yawRate + f11 / f10 - dusk/feather/e.yawRate * java/lang/Math.min(1.0f, f10 * 12.0);
        dusk/feather/e.lastYaw = o7;
        dusk/feather/e.lastYawNanos = l8;
          L420:
        o4.yawRate = dusk/feather/e.yawRate;
        return;
    }
    
    private static float darkness(int int) {
            // stack=5 locals=6 len=49
        o1 = net/minecraft/class_310.method_1551().field_1687;
        f2 = (float) net/minecraft/class_765.method_24186(int) / 15.0;
        f3 = (float) net/minecraft/class_765.method_24187(int) / 15.0;
        if (o1 != null) goto L35;
        goto L60;
          L35:
        if (o1.method_8597().comp_642() == 0) goto L59;
        goto L60;
          L59:
          L60:
        f4 = 0.0f;
        f5 = java/lang/Math.max(f2, f3 * java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f4)));
        return 1.0f - 0.699999988079071 * f5;
    }
    
    private static boolean covered(class_1799 class_1799) {
            // stack=2 locals=2 len=23
        o1 = ((net/minecraft/class_10192) class_1799.method_58694(net/minecraft/class_9334.field_54196));
        if (o1 == null) goto L49;
        if (o1.comp_3174() != net/minecraft/class_1304.field_6174) goto L49;
        if (class_1799.method_31574(net/minecraft/class_1802.field_8833) != 0) goto L49;
        if (class_1799.method_57826(net/minecraft/class_9334.field_54197) != 0) goto L49;
        goto L50;
          L49:
          L50:
        return 0;
    }
    
    static void emitSurface(l l, class_4587$class_4665 class_4587class_4665, class_4588 class_4588, int int, int int2) {
            // stack=7 locals=9 len=114
        i5 = l.quads();
        i6 = 0;
          L9:
        if (i6 >= i5) goto L203;
        if (l.passes[i6] & 1 != 0) goto L31;
        goto L197;
          L31:
        i7 = 0;
          L34:
        if (i7 >= 4) goto L197;
        i8 = i6 * 4 + i7;
        class_4588.method_56824(class_4587class_4665, l.pos[i8 * 3] / 16.0, l.pos[i8 * 3 + 1] / 16.0, l.pos[i8 * 3 + 2] / 16.0).method_39415(l.colour[i8] | -16777216).method_22913(l.uv[i8 * 2], l.uv[i8 * 2 + 1]).method_22922(int2).method_60803(int).method_60831(class_4587class_4665, l.nrm[i8 * 3], l.nrm[i8 * 3 + 1], l.nrm[i8 * 3 + 2]);
        i7 += 1;
        goto L34;
          L197:
        i6 += 1;
        goto L9;
          L203:
        return;
    }
    
    static boolean emitGlow(l l, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=7 locals=10 len=160
        i3 = l.quads();
        i4 = 0;
        i5 = 0;
          L11:
        if (i5 >= i3) goto L278;
        if (l.passes[i5] & 2 != 0) goto L32;
        goto L272;
          L32:
        i6 = i5 * 4;
        i7 = l.light[i6] | l.light[i6 + 1] | l.light[i6 + 2] | l.light[i6 + 3] >>> 24;
        if (i7 > 2) goto L89;
        goto L272;
          L89:
        i4 = 1;
        i8 = 0;
          L95:
        if (i8 >= 8) goto L272;
        if (i8 >= 4) goto L115;
        goto L122;
          L115:
          L122:
        i9 = i8 + 8 - i8 % 4;
        class_4588.method_56824(class_4587class_4665, l.pos[i9 * 3] / 16.0, l.pos[i9 * 3 + 1] / 16.0, l.pos[i9 * 3 + 2] / 16.0).method_39415(l.light[i9]).method_22913(l.uv[i9 * 2], l.uv[i9 * 2 + 1]).method_22922(net/minecraft/class_4608.field_21444).method_60803(15728880).method_60831(class_4587class_4665, l.nrm[i9 * 3], l.nrm[i9 * 3 + 1], l.nrm[i9 * 3 + 2]);
        i8 += 1;
        goto L95;
          L272:
        i5 += 1;
        goto L11;
          L278:
        return i4;
    }
    
    static boolean glows(l l) {
            // stack=3 locals=3 len=31
        i1 = l.quads();
        i2 = 0;
          L7:
        if (i2 >= i1) goto L46;
        if (l.passes[i2] & 2 == 0) goto L40;
        if (l.light[i2 * 4] >>> 24 <= 2) goto L40;
        return 1;
          L40:
        i2 += 1;
        goto L7;
          L46:
        return 0;
    }
    
    static void drawn(class_10055 class_10055, Matrix4f mat, l l) {
            // stack=7 locals=13 len=141
        if (dusk/feather/i.drawing() == 0) goto L7;
        return;
          L7:
        o3 = net/minecraft/class_310.method_1551().field_1773.method_19418().method_71156();
        i4 = 0;
          L23:
        if (i4 >= 4) goto L236;
        if (i4 >= 2) goto L42;
        goto L46;
          L42:
          L46:
        o5 = l.shoulders;
        i6 = i4 & 1;
        mat.transformPosition(dusk/feather/e.V.set(o5[i6 * 3] / 16.0, o5[i6 * 3 + 1] / 16.0, o5[i6 * 3 + 2] / 16.0));
        d7 = (double) dusk/feather/e.V.x + o3.field_1352;
        d9 = (double) dusk/feather/e.V.y + o3.field_1351;
        d11 = (double) dusk/feather/e.V.z + o3.field_1350;
        if (Double.compare(java/lang/Math.abs(d7 - class_10055.field_53325), 6.0) > 0) goto L195;
        if (Double.compare(java/lang/Math.abs(d9 - class_10055.field_53326), 6.0) > 0) goto L195;
        if (Double.compare(java/lang/Math.abs(d11 - class_10055.field_53327), 6.0) <= 0) goto L196;
          L195:
        return;
          L196:
        dusk/feather/e.MEASURED[i4 * 3] = d7;
        dusk/feather/e.MEASURED[i4 * 3 + 1] = d9;
        dusk/feather/e.MEASURED[i4 * 3 + 2] = d11;
        i4 += 1;
        goto L23;
          L236:
        java/lang/System.arraycopy(dusk/feather/e.MEASURED, 0, dusk/feather/e.DRAWN, 0, 12);
        dusk/feather/e.DRAWN[12] = (double) dusk/feather/e.module().size();
        dusk/feather/e.drawnNanos = java/lang/System.nanoTime();
        return;
    }
    
    static boolean drawn(double[] doubleArr) {
            // stack=5 locals=1 len=21
        // lcmp dusk/feather/e.drawnNanos <=> 0L
        if (cmp == 0) goto L22;
        // lcmp java/lang/System.nanoTime() - dusk/feather/e.drawnNanos <=> 250000000
        if (cmp <= 0) goto L24;
          L22:
        return 0;
          L24:
        java/lang/System.arraycopy(dusk/feather/e.DRAWN, 0, doubleArr, 0, dusk/feather/e.DRAWN.length);
        return 1;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=31
        new dusk/feather/t();
        dusk/feather/e.RIG = new dusk/feather/t();
        new dusk/feather/t$u();
        dusk/feather/e.INPUT = new dusk/feather/t$u();
        new dusk/feather/l();
        dusk/feather/e.MESH = new dusk/feather/l();
        new dusk/feather/y();
        dusk/feather/e.PALETTE = new dusk/feather/y();
        new org/joml/Vector3f();
        dusk/feather/e.ROOT = new org/joml/Vector3f();
        new org/joml/Vector3f();
        dusk/feather/e.V = new org/joml/Vector3f();
        dusk/feather/e.DRAWN = new prim array;
        dusk/feather/e.MEASURED = new prim array;
        return;
    }
}
