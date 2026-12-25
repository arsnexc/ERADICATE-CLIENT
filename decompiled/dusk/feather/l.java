// === dusk/feather/l   (dusk/feather/l.class)
final class l extends java/lang/Object {
    static final int SURFACE;
    static final int GLOW;
    private static final float DEG;
    private static final int GRID;
     float[] pos;
     float[] uv;
     float[] nrm;
     int[] colour;
     int[] light;
     byte[] passes;
     int vertices;
    final float[] tips;
    final float[] shoulders;
    private final float[] gp;
    private final float[] gn;
    private final float[] gr;
    private final float[] gu;
    private final int[] gc;
    private final int[] gg;
    private final Matrix3f shoulder;
    private final Matrix3f upper;
    private final Matrix3f fore;
    private final Matrix3f hand;
    private final Vector3f root;
    private final Vector3f elbow;
    private final Vector3f wrist;
    private final Vector3f end;
    private final Vector3f t0;
    private final Vector3f t1;
    private final Vector3f t2;
    private final Vector3f t3;
    private final Vector3f t4;
    private final Vector3f d;
    private final Vector3f n;
    private final Vector3f w;
    private final Vector3f at;
    private final Vector3f dOpen;
    private final Vector3f dFold;
    private final Vector3f nOpen;
    private final Vector3f nFold;
    private float foldAmount;
    private float foldWrist;
    private static final l$r SERAPH;
    private static final l$r RAVEN;
    private static final l$r PHOENIX;
    private static final float[] PRIMARY_AT;
    private static final float[] SECONDARY_AT;
    private static final float[] TERTIAL_AT;
    private static final float[] PRIMARY_OPEN;
    private static final float[] PRIMARY_FOLD;
    private static final float[] SECONDARY_OPEN;
    private static final float[] SECONDARY_FOLD;
    private static final float[] TERTIAL_OPEN;
    private static final float[] TERTIAL_FOLD;
    private final float[] flightAt;
    private final float[] flightDir;
    private final float[] flightNormal;
    private final float[] flightC;
    private final float[] flightLength;
    private static final float WRIST_T;
    private final Vector3f lead;
    private final Vector3f arm;
    private final Vector3f layer;
    private final Vector3f tangent;
    private final Vector3f trail;
    private final Vector3f[] fingerTips;
    private final Vector3f body;
    private final Matrix3f restFrame;
    private static final float[] FINGER_ANGLE;
    private static final float[] FINGER_LENGTH;
    private static final float D_UPPER;
    private static final float D_FORE;
    private static final float D_UPPER_ANGLE;
    private static final float D_ELBOW_FLEX;
    private static final m$v CLAW_SHAPE;
    
     void <init>() {
            // stack=6 locals=1 len=247
        super();
        49152.pos = new prim array;
        32768.uv = new prim array;
        49152.nrm = new prim array;
        16384.colour = new prim array;
        16384.light = new prim array;
        4096.passes = new prim array;
        6.tips = new prim array;
        6.shoulders = new prim array;
        1920.gp = new prim array;
        1920.gn = new prim array;
        1920.gr = new prim array;
        1280.gu = new prim array;
        640.gc = new prim array;
        640.gg = new prim array;
        new org/joml/Matrix3f();
        this.shoulder = new org/joml/Matrix3f();
        new org/joml/Matrix3f();
        this.upper = new org/joml/Matrix3f();
        new org/joml/Matrix3f();
        this.fore = new org/joml/Matrix3f();
        new org/joml/Matrix3f();
        this.hand = new org/joml/Matrix3f();
        new org/joml/Vector3f();
        this.root = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.elbow = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.wrist = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.end = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.t0 = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.t1 = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.t2 = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.t3 = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.t4 = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.d = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.n = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.w = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.at = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.dOpen = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.dFold = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.nOpen = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.nFold = new org/joml/Vector3f();
        75.flightAt = new prim array;
        75.flightDir = new prim array;
        75.flightNormal = new prim array;
        25.flightC = new prim array;
        25.flightLength = new prim array;
        new org/joml/Vector3f();
        this.lead = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.arm = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.layer = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.tangent = new org/joml/Vector3f();
        new org/joml/Vector3f();
        this.trail = new org/joml/Vector3f();
        /* new org/joml/Vector3f[] */
        new org/joml/Vector3f();
        new array[0] = new org/joml/Vector3f();
        new org/joml/Vector3f();
        new array[1] = new org/joml/Vector3f();
        new org/joml/Vector3f();
        new array[2] = new org/joml/Vector3f();
        new org/joml/Vector3f();
        new array[3] = new org/joml/Vector3f();
        4.fingerTips = new array;
        new org/joml/Vector3f();
        this.body = new org/joml/Vector3f();
        new org/joml/Matrix3f();
        this.restFrame = new org/joml/Matrix3f();
        return;
    }
    
     void clear() {
            // stack=2 locals=1 len=4
        this.vertices = 0;
        return;
    }
    
     int quads() {
            // stack=2 locals=1 len=5
        return this.vertices / 4;
    }
    
    private void skeleton(n n, Vector3f vector3f, float float, float float2, float float3, float float4, float float5, float float6, float float7, float float8, float float9, float float10) {
            // stack=4 locals=18 len=177
        f13 = dusk/feather/l.clamp01(n.fold);
        this.foldAmount = f13;
        this.foldWrist = dusk/feather/l.clamp01(f13 - 0.05999999865889549 / 0.9399999976158142);
        f14 = dusk/feather/l.lerp(float5, float6, dusk/feather/l.ease(f13)) + n.sweep;
        f15 = dusk/feather/l.lerp(float7, float8, f13) - n.lagRaise * 0.3499999940395355;
        f16 = dusk/feather/l.lerp(float9, float10, this.foldWrist) + n.lagRaise * 0.44999998807907104;
        f17 = 1.0f - f13;
        this.shoulder.identity().rotateY((-n.stroke)).rotateZ((-n.raise)).rotateX(n.twist);
        this.upper.set(this.shoulder).rotateZ(f14);
        this.fore.set(this.upper).rotateZ((-f15)).rotateY((-n.elbowBend * f17 + n.lagStroke * 0.4000000059604645));
        this.hand.set(this.fore).rotateZ(f16).rotateY((-n.wristBend * f17 + n.lagStroke * 0.6000000238418579));
        this.root.set(vector3f);
        this.upper.getColumn(0, this.t0);
        this.elbow.set(this.t0).mul(float2 * float).add(this.root);
        this.fore.getColumn(0, this.t0);
        this.wrist.set(this.t0).mul(float3 * float).add(this.elbow);
        this.hand.getColumn(0, this.t0);
        this.end.set(this.t0).mul(float4 * float).add(this.wrist);
        return;
    }
    
    private void chain(float float, Vector3f vector3f) {
            // stack=5 locals=3 len=45
        if (Float.compare(float, 1.0f) > 0) goto L29;
        vector3f.set(this.root).lerp(this.elbow, dusk/feather/l.clamp01(float));
        goto L80;
          L29:
        if (Float.compare(float, 2.0f) > 0) goto L57;
        vector3f.set(this.elbow).lerp(this.wrist, float - 1.0f);
        goto L80;
          L57:
        vector3f.set(this.wrist).lerp(this.end, java/lang/Math.min(1.0f, float - 2.0f));
          L80:
        return;
    }
    
    private Matrix3f frameAt(float float) {
            // stack=2 locals=2 len=17
        if (Float.compare(float, 1.0f) >= 0) goto L13;
        goto L30;
          L13:
        if (Float.compare(float, 2.0f) >= 0) goto L26;
        goto L30;
          L26:
          L30:
        return this.hand;
    }
    
    private static void direction(Matrix3f matrix3f, float float, float float2, Vector3f vector3f, Vector3f vector3f2) {
            // stack=3 locals=9 len=55
        f5 = (float) java/lang/Math.cos((double) float);
        f6 = (float) java/lang/Math.sin((double) float);
        f7 = (float) java/lang/Math.cos((double) float2);
        f8 = (float) java/lang/Math.sin((double) float2);
        matrix3f.getColumn(0, vector3f).mul(f5 * f7);
        matrix3f.getColumn(1, vector3f2).mul(f6 * f7);
        vector3f.add(vector3f2);
        matrix3f.getColumn(2, vector3f2).mul(f8);
        vector3f.add(vector3f2).normalize();
        return;
    }
    
     void build(f f, n n, n n2, Vector3f vector3f, float float, y y, float float2, float float3) {
            // stack=8 locals=14 len=104
        this.clear();
        i9 = 0;
          L7:
        if (i9 >= 2) goto L233;
        i10 = this.vertices;
        if (i9 != 0) goto L28;
        goto L29;
          L28:
          L29:
        o11 = n2;
        o12 = this.at.set(vector3f);
        if (i9 != 1) goto L61;
        o12.z = o12.z + 0.15000000596046448;
          L61:
        switch (dusk/feather/l$c.$SwitchMap$dev$sober$wings$WingDesign$Kind[f.kind.ordinal()]) {
          // (switch bodies unparsed)
        }
          L100:
        this.feathered(f, o11, o12, float, y, float2, i9);
        goto L155;
          L120:
        this.dragon(o11, o12, float, y, float2, i9);
        goto L155;
          L139:
        this.butterfly(o11, o12, float, y, float2, i9);
          L155:
        if (i9 != 1) goto L167;
        this.mirror(i10);
          L167:
        i13 = i9 * 3;
        if (i9 != 0) goto L192;
        goto L198;
          L192:
          L198:
        i13[vector3f.x] = (-vector3f.x);
        this.shoulders[i13 + 1] = vector3f.y;
        this.shoulders[i13 + 2] = vector3f.z;
        i9 += 1;
        goto L7;
          L233:
        return;
    }
    
    private void mirror(int int) {
            // stack=5 locals=3 len=68
        i2 = int;
          L2:
        if (i2 >= this.vertices) goto L50;
        this.pos[i2 * 3] = (-this.pos[i2 * 3]);
        this.nrm[i2 * 3] = (-this.nrm[i2 * 3]);
        i2 += 1;
        goto L2;
          L50:
        i2 = int / 4;
          L54:
        if (i2 >= this.vertices / 4) goto L84;
        this.swap(i2 * 4 + 1, i2 * 4 + 3);
        i2 += 1;
        goto L54;
          L84:
        this.tips[3] = (-this.tips[3]);
        return;
    }
    
    private void swap(int int, int int2) {
            // stack=5 locals=5 len=153
        i3 = 0;
          L2:
        if (i3 >= 3) goto L101;
        f4 = this.pos[int * 3 + i3];
        this.pos[int * 3 + i3] = this.pos[int2 * 3 + i3];
        this.pos[int2 * 3 + i3] = f4;
        f4 = this.nrm[int * 3 + i3];
        this.nrm[int * 3 + i3] = this.nrm[int2 * 3 + i3];
        this.nrm[int2 * 3 + i3] = f4;
        i3 += 1;
        goto L2;
          L101:
        i3 = 0;
          L103:
        if (i3 >= 2) goto L158;
        f4 = this.uv[int * 2 + i3];
        this.uv[int * 2 + i3] = this.uv[int2 * 2 + i3];
        this.uv[int2 * 2 + i3] = f4;
        i3 += 1;
        goto L103;
          L158:
        i3 = this.colour[int];
        this.colour[int] = this.colour[int2];
        this.colour[int2] = i3;
        i3 = this.light[int];
        this.light[int] = this.light[int2];
        this.light[int2] = i3;
        return;
    }
    
    private void feathered(f f, n n, Vector3f vector3f, float float, y y, float float2, int int) {
            // stack=23 locals=29 len=1141
        if (f != dusk/feather/f.RAVEN) goto L13;
        goto L29;
          L13:
        if (f != dusk/feather/f.PHOENIX) goto L26;
        goto L29;
          L26:
          L29:
        o8 = dusk/feather/l.SERAPH;
        f9 = dusk/feather/l.clamp01(n.fold);
        this.skeleton(n, vector3f, float, dusk/feather/l.lerp(6.0, 8.199999809265137, f9), dusk/feather/l.lerp(10.0, 8.199999809265137, f9), 6.5, -0.10471975803375244, 1.3613568544387817, 0.3141592741012573, 2.757620096206665, 0.48869219422340393, 2.9321532249450684);
        f10 = this.foldAmount;
        f11 = this.foldWrist;
        f12 = 1.0f - f10;
        f13 = n.clock;
        if (f != dusk/feather/f.PHOENIX) goto L126;
        goto L127;
          L126:
          L127:
        i14 = 0;
        f15 = 1.0f - 0.699999988079071 * f10;
        f16 = -0.699999988079071 * f11 * float;
        f17 = o8.glow * float2;
        i18 = int * 101;
        i19 = 0;
          L170:
        if (i19 >= 25) goto L771;
        if (i19 >= 10) goto L255;
        f20 = dusk/feather/l.PRIMARY_AT[i19];
        f21 = o8.primaries[i19];
        f22 = dusk/feather/l.PRIMARY_OPEN[i19] * 1.0f + 0.2199999988079071 * o8.fan - 1.0f - n.fan * (float) 9 - i19 * 1.0f;
        f23 = dusk/feather/l.PRIMARY_FOLD[i19];
        o24 = this.hand;
        goto L359;
          L255:
        if (i19 >= 21) goto L312;
        i25 = i19 - 10;
        f20 = dusk/feather/l.SECONDARY_AT[i25];
        f21 = o8.secondaries[i25];
        f22 = dusk/feather/l.SECONDARY_OPEN[i25];
        f23 = dusk/feather/l.SECONDARY_FOLD[i25];
        o24 = this.fore;
        goto L359;
          L312:
        i25 = i19 - 21;
        f20 = dusk/feather/l.TERTIAL_AT[i25];
        f21 = o8.tertials[i25];
        f22 = dusk/feather/l.TERTIAL_OPEN[i25];
        f23 = dusk/feather/l.TERTIAL_FOLD[i25];
        o24 = this.upper;
          L359:
        i25 = n.ruffle * 0.12999999523162842 * (float) java/lang/Math.sin((double) f13 * 29.0 + (float) i19 * 2.299999952316284 + (float) i18) + n.flutter * 0.03500000014901161 * (float) 10 - java/lang/Math.min(10, i19) / 10.0 * (float) java/lang/Math.sin((double) f13 * 37.0 + (float) i19 * 1.7000000476837158 + (float) i18);
        f26 = n.ruffle * 0.09000000357627869 * (float) java/lang/Math.sin((double) f13 * 23.0 + (float) i19 * 3.0999999046325684 + (float) i18) + n.flutter * 0.05000000074505806 * (float) java/lang/Math.sin((double) f13 * 41.0 + (float) i19);
        dusk/feather/l.direction(o24, f22 * 0.01745329238474369 + i25, f26, this.dOpen, this.t1);
        dusk/feather/l.direction(this.hand, f23 * 0.01745329238474369 + i25 * 0.4000000059604645, f26 * 0.30000001192092896, this.dFold, this.t1);
        if (i19 >= 10) goto L569;
        goto L580;
          L569:
          L580:
        f27 = dusk/feather/l.smooth(0.05000000074505806, 0.800000011920929, f10);
        dusk/feather/l.slerp(this.dOpen, this.dFold, f27, this.d);
        o24.getColumn(2, this.nOpen);
        this.hand.getColumn(2, this.nFold);
        this.n.set(this.nOpen).lerp(this.nFold, f27);
        dusk/feather/l.orthonormal(this.n, this.d);
        this.chain(f20, this.t2);
        if (i19 >= 10) goto L684;
        goto L685;
          L684:
          L685:
        f28 = f16 + 0.0f * float;
        this.t2.fma(f28, this.n);
        dusk/feather/l.put3(this.flightAt, i19, this.t2);
        dusk/feather/l.put3(this.flightDir, i19, this.d);
        dusk/feather/l.put3(this.flightNormal, i19, this.n);
        this.flightC[i19] = f20;
        this.flightLength[i19] = f21 * float;
        i19 += 1;
        goto L170;
          L771:
        this.t2.set(dusk/feather/l.get(this.flightAt, 0, this.t3)).fma(this.flightLength[0], dusk/feather/l.get(this.flightDir, 0, this.t4));
        this.tips[int * 3] = this.t2.x;
        this.tips[int * 3 + 1] = this.t2.y;
        this.tips[int * 3 + 2] = this.t2.z;
        i19 = 0;
          L867:
        if (i19 >= 25) goto L1210;
        if (i19 >= 10) goto L889;
        goto L909;
          L889:
        if (i19 >= 21) goto L904;
        goto L909;
          L904:
          L909:
        f20 = o8.tertial;
        if (i19 >= 10) goto L926;
        goto L946;
          L926:
        if (i19 >= 21) goto L941;
        goto L946;
          L941:
          L946:
        f21 = o8.tertialShape;
        if (i19 >= 10) goto L963;
        goto L983;
          L963:
        if (i19 >= 21) goto L978;
        goto L983;
          L978:
          L983:
        f22 = o8.tertialWidth * float;
        if (i19 >= 10) goto L1043;
        goto L1044;
          L1043:
          L1044:
        f23 = n.flutter * 0.03999999910593033 * (float) java/lang/Math.sin((double) f13 * 43.0 + (float) i19 * 1.2999999523162842 + (float) i18) + 0.0f;
        if (i19 >= 6) goto L1082;
        f23 = f23 + (float) 6 - i19 * 0.012000000104308128 * f12 * o8.fan - 0.6000000238418579;
          L1082:
        o24 = f17 * dusk/feather/l.flicker(i14, f13, i19 + i18);
        this.feather(dusk/feather/l.get(this.flightAt, i19, this.t2), dusk/feather/l.get(this.flightDir, i19, this.d), dusk/feather/l.get(this.flightNormal, i19, this.n), this.flightLength[i19], f22, f20, f21, o8.camber * f15, f23, 0.10000000149011612, y.root, y.middle, y.tip, y.sheen, o8.sheen, 0.6000000238418579, y.glow, o24, 3);
        i19 += 1;
        goto L867;
          L1210:
        i19 = n.ruffle * 0.3499999940395355 * float;
        f20 = 0;
          L1225:
        if (f20 >= 25) goto L1520;
        dusk/feather/l.get(this.flightAt, f20, this.t2);
        dusk/feather/l.get(this.flightDir, f20, this.d);
        dusk/feather/l.get(this.flightNormal, f20, this.n);
        this.frameAt(this.flightC[f20]).getColumn(1, this.t3);
        this.t2.fma(-0.3499999940395355 * float, this.t3).fma(0.3199999928474426 * float + i19 * 0.5 + 0.5 * (float) java/lang/Math.sin((double) f13 * 21.0 + (float) f20), this.n);
        if (f20 >= 10) goto L1372;
        goto L1375;
          L1372:
          L1375:
        f21 = 0.36000001430511475 * 0.4399999976158142;
        if (f20 >= 10) goto L1393;
        goto L1398;
          L1393:
          L1398:
        f22 = o8.secondaryWidth * 0.9800000190734863 * float;
        this.feather(this.t2, this.d, this.n, f21, f22, o8.covert, o8.covertShape, 0.019999999552965164 * f15, n.curl * 0.5, 0.07999999821186066, y.covert, y.covert, y.covertTip, y.sheen, o8.sheen * 0.6000000238418579, 0.7799999713897705, y.glow, f17 * 0.6000000238418579 * dusk/feather/l.flicker(i14, f13, f20 + 40 + i18), 2);
        f20 += 1;
        goto L1225;
          L1520:
        f20 = 0;
          L1523:
        if (f20 >= 15) goto L1728;
        f21 = 2.8499999046325684 - (float) f20 * 0.1607142835855484;
        this.flightAround(f21, this.t2, this.d, this.n);
        this.frameAt(f21).getColumn(1, this.t3);
        this.t2.fma(-1.0 * float, this.t3).fma(0.5799999833106995 * float + i19, this.n);
        this.feather(this.t2, this.d, this.n, 3.5999999046325684 * float, 2.5999999046325684 * float, o8.covert, o8.covertShape, 0.019999999552965164, n.curl * 0.30000001192092896, 0.07000000029802322, y.covert, y.covert, y.covertTip, y.sheen, o8.sheen * 0.5, 0.8199999928474426, y.glow, f17 * 0.44999998807907104 * dusk/feather/l.flicker(i14, f13, f20 + 70 + i18), 1);
        f20 += 1;
        goto L1523;
          L1728:
        this.lesserCoverts(n, float, y, o8.covert, o8.covertShape, o8.sheen, f17 * 0.4000000059604645);
        this.limb(float, y, f17 * 0.5);
        f20 = 0;
          L1775:
        if (f20 >= 3) goto L1986;
        this.chain(2.0399999618530273 + (float) f20 * 0.05000000074505806, this.t2);
        dusk/feather/l.direction(this.hand, (float) -6 + f20 * 5 * 0.01745329238474369, 0.05000000074505806, this.d, this.t1);
        this.hand.getColumn(2, this.n);
        dusk/feather/l.orthonormal(this.n, this.d);
        this.t2.fma(0.949999988079071 + (float) f20 * 0.03999999910593033 * float + f16 * 0.5, this.n);
        this.feather(this.t2, this.d, this.n, 4.599999904632568 - (float) f20 * 0.699999988079071 * float, 1.7000000476837158 * float, dusk/feather/m.ALULA, dusk/feather/m.ALULA_F, 0.029999999329447746, 0.019999999552965164, 0.05999999865889549, y.covert, y.covertTip, y.covertTip, y.sheen, o8.sheen * 0.5, 0.8999999761581421, y.glow, f17 * 0.5, 1);
        f20 += 1;
        goto L1775;
          L1986:
        f20 = 0;
          L1989:
        if (f20 >= 5) goto L2267;
        this.t2.set(this.root);
        this.upper.getColumn(0, this.t3);
        this.t2.fma(0.4000000059604645 + (float) f20 * 0.550000011920929 * float, this.t3);
        dusk/feather/l.get(this.flightDir, 24, this.dOpen);
        this.dFold.set(0.029999999329447746 + (float) f20 * 0.019999999552965164, 1.0f, 0.10000000149011612).normalize();
        dusk/feather/l.slerp(this.dFold, this.dOpen, 0.550000011920929 * f12 + 0.15000000596046448, this.d);
        this.upper.getColumn(2, this.n);
        dusk/feather/l.orthonormal(this.n, this.d);
        this.t2.fma(1.149999976158142 + 0.05999999865889549 * (float) f20 * float + i19, this.n);
        this.feather(this.t2, this.d, this.n, 6.199999809265137 - (float) f20 * 0.550000011920929 * float, 3.0 * float, o8.down, o8.downShape, 0.029999999329447746, 0.019999999552965164, 0.07999999821186066, y.covert, y.covert, y.covertTip, y.sheen, o8.sheen * 0.5, 0.8500000238418579, y.glow, f17 * 0.3499999940395355, 2);
        f20 += 1;
        goto L1989;
          L2267:
        if (i14 == 0) goto L2292;
        if (Float.compare(float2, 0.0f) <= 0) goto L2292;
        this.embers(n, float, y, float2, i18);
          L2292:
        return;
    }
    
    private void flightAround(float float, Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3) {
            // stack=3 locals=11 len=135
        i5 = 0;
        i6 = 0;
          L6:
        if (i6 >= 25) goto L35;
        if (Float.compare(this.flightC[i6], float) < 0) goto L29;
        i5 = i6;
          L29:
        i6 += 1;
        goto L6;
          L35:
        i6 = java/lang/Math.min(24, i5 + 1);
        f7 = this.flightC[i5];
        f8 = this.flightC[i6];
        if (Float.compare(f7, f8) != 0) goto L76;
        goto L89;
          L76:
          L89:
        f9 = dusk/feather/l.clamp01(f7 - float / f7 - f8);
        dusk/feather/l.get(this.flightDir, i5, vector3f2);
        dusk/feather/l.get(this.flightDir, i6, this.t4);
        vector3f2.lerp(this.t4, f9).normalize();
        dusk/feather/l.get(this.flightNormal, i5, vector3f3);
        dusk/feather/l.get(this.flightNormal, i6, this.t4);
        vector3f3.lerp(this.t4, f9);
        dusk/feather/l.orthonormal(vector3f3, vector3f2);
        this.chain(float, vector3f);
        dusk/feather/l.get(this.flightAt, i5, this.t3);
        dusk/feather/l.get(this.flightAt, i6, this.t4);
        this.t3.lerp(this.t4, f9);
        this.chain(float, this.t4);
        f10 = this.t3.sub(this.t4).dot(vector3f3);
        vector3f.fma(f10, vector3f3);
        return;
    }
    
    private void embers(n n, float float, y y, float float2, int int) {
            // stack=7 locals=13 len=187
        i6 = 0;
          L3:
        if (i6 >= 14) goto L351;
        f7 = 1.600000023841858 + 0.8999999761581421 * dusk/feather/m.hash(i6, 7 + int);
        f8 = n.clock + dusk/feather/m.hash(i6, 3 + int) * f7 % f7 / f7;
        i9 = (int) dusk/feather/m.hash(i6, 11 + int) * 24.989999771118164;
        dusk/feather/l.get(this.flightAt, i9, this.t2);
        dusk/feather/l.get(this.flightDir, i9, this.d);
        dusk/feather/l.get(this.flightNormal, i9, this.n);
        this.t2.fma(this.flightLength[i9] * 0.699999988079071 + 0.3499999940395355 * dusk/feather/m.hash(i6, 13 + int), this.d);
        this.t2.add(0.0f, (-f8) * 9.0 * float, f8 * 2.5 * float).fma((float) java/lang/Math.sin((double) n.clock * 3.0 + (float) i6) * 0.800000011920929 * float * f8, this.n);
        f10 = 0.550000011920929 + 0.44999998807907104 * dusk/feather/m.hash(i6, 17 + int) * 1.0f - f8 * float;
        i11 = dusk/feather/y.mix(y.spots, y.glow, f8);
        if (Float.compare(f8, 0.10000000149011612) >= 0) goto L277;
        goto L278;
          L277:
          L278:
        f12 = f8 * 10.0 * 1.0f;
        this.t3.set(this.d).mul(f10);
        this.t4.set(this.d).cross(this.n).normalize().mul(f10);
        this.sprite(this.t2, this.t3, this.t4, i11, f12);
        i6 += 1;
        goto L3;
          L351:
        return;
    }
    
    private void sprite(Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3, int int, float float) {
            // stack=5 locals=11 len=177
        o6 = dusk/feather/m.EMBER;
        i7 = 0;
          L8:
        if (i7 >= 4) goto L281;
        if (i7 == 0) goto L25;
        if (i7 != 3) goto L31;
          L25:
        goto L32;
          L31:
          L32:
        f8 = 1.0f;
        if (i7 >= 2) goto L46;
        goto L47;
          L46:
          L47:
        f9 = 1.0f;
        i10 = this.vertices + i7;
        this.ensure(i10 + 1);
        this.pos[i10 * 3] = vector3f.x + vector3f2.x * f8 + vector3f3.x * f9;
        this.pos[i10 * 3 + 1] = vector3f.y + vector3f2.y * f8 + vector3f3.y * f9;
        this.pos[i10 * 3 + 2] = vector3f.z + vector3f2.z * f8 + vector3f3.z * f9;
        if (Float.compare(f8, 0.0f) >= 0) goto L180;
        goto L185;
          L180:
          L185:
        i10 * 2[o6.u0] = o6.u1;
        if (Float.compare(f9, 0.0f) >= 0) goto L211;
        goto L216;
          L211:
          L216:
        i10 * 2 + 1[o6.v0] = o6.v1;
        this.nrm[i10 * 3] = 0.0f;
        this.nrm[i10 * 3 + 1] = -1.0;
        this.nrm[i10 * 3 + 2] = 0.0f;
        this.colour[i10] = 0;
        this.light[i10] = dusk/feather/l.alphaOf(int, float);
        i7 += 1;
        goto L8;
          L281:
        this.passes[this.vertices / 4] = 2;
        this.vertices = this.vertices + 4;
        return;
    }
    
    private void feather(Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3, float float, float float2, m$w mw, m$v mv, float float3, float float4, float float5, int int, int int2, int int3, int int4, float float6, float float7, int int5, float float8, int int6) {
            // stack=6 locals=36 len=291
        this.w.set(vector3f2).cross(vector3f3).normalize();
        f20 = mv.shaft();
        i21 = int6 + 1;
        i22 = 0;
          L32:
        if (i22 >= i21) goto L489;
        f23 = (float) i22 / (float) int6;
        f24 = float * float3 * 4.0 * f23 * 1.0f - f23 + float4 * f23 * f23;
        f25 = vector3f.x + vector3f2.x * float * f23 + vector3f3.x * f24;
        f26 = vector3f.y + vector3f2.y * float * f23 + vector3f3.y * f24;
        f27 = vector3f.z + vector3f2.z * float * f23 + vector3f3.z * f24;
        i28 = dusk/feather/y.along(int, int2, int3, f23);
        f29 = float7 + 1.0f - float7 * dusk/feather/l.smooth(0.0f, 0.5, f23);
        i30 = 0;
          L186:
        if (i30 >= 3) goto L483;
        if (i30 != 0) goto L201;
        goto L213;
          L201:
        if (i30 != 1) goto L212;
        goto L213;
          L212:
          L213:
        f31 = 1.0f;
        f32 = f20 - f31 * float2;
        f33 = float5 * java/lang/Math.abs(f32);
        i34 = i22 * 3 + i30;
        this.gp[i34 * 3] = f25 + this.w.x * f32 - vector3f3.x * f33;
        this.gp[i34 * 3 + 1] = f26 + this.w.y * f32 - vector3f3.y * f33;
        this.gp[i34 * 3 + 2] = f27 + this.w.z * f32 - vector3f3.z * f33;
        this.gr[i34 * 3] = vector3f3.x;
        this.gr[i34 * 3 + 1] = vector3f3.y;
        this.gr[i34 * 3 + 2] = vector3f3.z;
        this.gu[i34 * 2] = mw.u(f31);
        this.gu[i34 * 2 + 1] = mw.v(0.00800000037997961 + 0.9879999756813049 * f23);
        if (i30 != 1) goto L445;
        goto L447;
          L445:
          L447:
        i35 = i28;
        this.gc[i34] = dusk/feather/y.scale(i35, f29);
        this.gg[i34] = dusk/feather/l.alphaOf(int5, float8);
        i30 += 1;
        goto L186;
          L483:
        i22 += 1;
        goto L32;
          L489:
        if (Float.compare(float8, 0.004000000189989805) <= 0) goto L506;
        goto L507;
          L506:
          L507:
        i21.grid(3, 1, 0);
        return;
    }
    
    private void leading(float float, Vector3f vector3f) {
            // stack=4 locals=3 len=32
        if (Float.compare(float, 0.7200000286102295) > 0) goto L30;
        vector3f.set(this.root).lerp(this.wrist, float / 0.7200000286102295);
        goto L58;
          L30:
        vector3f.set(this.wrist).lerp(this.end, float - 0.7200000286102295 / 0.2799999713897705 * 0.949999988079071);
          L58:
        return;
    }
    
    private static float armAt(float float) {
            // stack=4 locals=1 len=20
        if (Float.compare(float, 0.7200000286102295) > 0) goto L16;
        goto L30;
          L16:
          L30:
        return 2.0f + 0.949999988079071 * float - 0.7200000286102295 / 0.2799999713897705;
    }
    
    private float leadingAt(float float) {
            // stack=4 locals=5 len=44
        f2 = this.root.distance(this.wrist);
        f3 = 0.949999988079071 * this.wrist.distance(this.end);
        f4 = float * f2 + f3;
        if (Float.compare(f4, f2) > 0) goto L58;
        goto L77;
          L58:
          L77:
        return 0.7200000286102295 + 0.2799999713897705 * f4 - f2 / java/lang/Math.max(9.999999747378752e-05, f3);
    }
    
    private void edgeAt(float float) {
            // stack=5 locals=3 len=98
        f2 = dusk/feather/l.armAt(float);
        this.flightAround(f2, this.arm, this.d, this.n);
        this.chain(f2, this.t4);
        this.layer.set(this.arm).sub(this.t4);
        this.leading(float, this.lead);
        this.lead.add(this.layer);
        this.leading(java/lang/Math.min(1.0f, float + 0.009999999776482582), this.t3);
        this.leading(java/lang/Math.max(0.0f, float - 0.009999999776482582), this.t4);
        this.tangent.set(this.t3).sub(this.t4);
        if (Float.compare(this.tangent.lengthSquared(), 9.99999993922529e-09) >= 0) goto L152;
        this.frameAt(f2).getColumn(0, this.tangent);
          L152:
        this.tangent.normalize();
        dusk/feather/l.orthonormal(this.n, this.tangent);
        this.trail.set(this.n).cross(this.tangent).normalize();
        return;
    }
    
    private void lesserCoverts(n n, float float, y y, m$w mw, m$v mv, float float2, float float3) {
            // stack=20 locals=16 len=183
        i8 = 11;
        i9 = 0;
          L7:
        if (i9 >= 4) goto L349;
        f10 = (float) i9 / 3.0;
        i11 = 0;
          L25:
        if (i11 >= i8) goto L343;
        f12 = this.leadingAt((float) i11 + 0.3499999940395355 + (float) i9 & 1 * 0.5 / (float) i8 + 0.4000000059604645);
        this.edgeAt(f12);
        f13 = dusk/feather/l.armAt(f12);
        this.frameAt(f13).getColumn(1, this.w);
        dusk/feather/l.orthonormal(this.w, this.n);
        this.t2.set(this.lead).fma(-0.44999998807907104 * float, this.trail);
        this.t3.set(this.arm).fma(0.8999999761581421 * float, this.w);
        this.t2.lerp(this.t3, f10);
        f14 = this.lead.distance(this.arm);
        f15 = java/lang/Math.max(2.700000047683716 * float, java/lang/Math.min(4.800000190734863 * float, f14 * 0.5 + 1.7999999523162842 * float));
        this.t2.fma(0.8600000143051147 + 0.07000000029802322 * (float) 3 - i9 + 0.00800000037997961 * (float) i11 * float + n.ruffle * 0.20000000298023224 * float, this.n);
        this.t3.set(this.n);
        this.feather(this.t2, this.d, this.t3, f15, 2.299999952316284 * float, mw, mv, 0.019999999552965164, n.curl * 0.30000001192092896, 0.05000000074505806, y.covert, y.covert, y.covertTip, y.sheen, float2 * 0.4000000059604645, 0.8999999761581421, y.glow, float3, 1);
        i11 += 1;
        goto L25;
          L343:
        i9 += 1;
        goto L7;
          L349:
        return;
    }
    
    private void limb(float float, y y, float float2) {
            // stack=7 locals=18 len=276
        i4 = 16;
        i5 = 6;
        o6 = dusk/feather/m.LIMB;
        i7 = 0;
          L16:
        if (i7 > i4) goto L459;
        f8 = 0.009999999776482582 + 0.9700000286102295 * (float) i7 / (float) i4;
        this.edgeAt(f8);
        f9 = 1.0f - 0.30000001192092896 * java/lang/Math.max(0.0f, f8 - 0.7200000286102295 / 0.2799999713897705) * float;
        this.lead.fma(0.20000000298023224 * float, this.trail).fma(0.550000011920929 * float, this.n);
        i10 = 0;
          L101:
        if (i10 > i5) goto L453;
        f11 = (float) 6.283185307179586 * (double) i10 / (double) i5;
        f12 = (float) java/lang/Math.cos((double) f11);
        f13 = (float) java/lang/Math.sin((double) f11);
        i14 = i7 * i5 + 1 + i10;
        f15 = this.trail.x * f12 * 0.949999988079071 + this.n.x * f13 * 0.6200000047683716;
        f16 = this.trail.y * f12 * 0.949999988079071 + this.n.y * f13 * 0.6200000047683716;
        f17 = this.trail.z * f12 * 0.949999988079071 + this.n.z * f13 * 0.6200000047683716;
        this.gp[i14 * 3] = this.lead.x + f15 * f9;
        this.gp[i14 * 3 + 1] = this.lead.y + f16 * f9;
        this.gp[i14 * 3 + 2] = this.lead.z + f17 * f9;
        this.gr[i14 * 3] = f15;
        this.gr[i14 * 3 + 1] = f16;
        this.gr[i14 * 3 + 2] = f17;
        this.gu[i14 * 2] = o6.u((float) i7 / (float) i4);
        this.gu[i14 * 2 + 1] = o6.vDown((float) i10 / (float) i5);
        this.gc[i14] = dusk/feather/y.scale(y.covert, 0.8999999761581421 + 0.10000000149011612 * java/lang/Math.max(0.0f, f13));
        this.gg[i14] = dusk/feather/l.alphaOf(y.glow, float2 * java/lang/Math.max(0.0f, (-f12)));
        i10 += 1;
        goto L101;
          L453:
        i7 += 1;
        goto L16;
          L459:
        if (Float.compare(float2, 0.004000000189989805) <= 0) goto L480;
        goto L481;
          L480:
          L481:
        i4 + 1.grid(i5 + 1, 1, 0);
        return;
    }
    
    private void dragon(n n, Vector3f vector3f, float float, y y, float float2, int int) {
            // stack=20 locals=14 len=503
        this.skeleton(n, vector3f, float, dusk/feather/l.D_UPPER, dusk/feather/l.D_FORE, 0.0f, dusk/feather/l.D_UPPER_ANGLE, 1.2915436029434204, dusk/feather/l.D_ELBOW_FLEX, 2.7227137088775635, 0.0f, 0.0f);
        f7 = this.foldAmount;
        f8 = this.foldWrist;
        f9 = 1.0f - f7;
        f10 = 1.0f * float2;
        i11 = 0;
          L55:
        if (i11 >= 4) goto L279;
        f12 = dusk/feather/l.lerp(dusk/feather/l.FINGER_ANGLE[i11], 166.0 + 2.5 * (float) i11 * 0.01745329238474369, f8) + n.fan * 0.05000000074505806 * (float) i11 + n.lagRaise * 0.30000001192092896 * (float) i11 + 1 / 4.0;
        f13 = n.wristBend * f9 + n.lagStroke * 0.699999988079071 * 0.6000000238418579 + 0.15000000596046448 * (float) i11;
        this.hand.set(this.fore).rotateZ(f12).rotateY((-f13));
        this.hand.getColumn(0, this.t0);
        this.fingerTips[i11].set(this.t0).mul(dusk/feather/l.FINGER_LENGTH[i11] * 1.0f - 0.3799999952316284 * f8 * float).add(this.wrist);
        this.fore.getColumn(2, this.t1);
        this.fingerTips[i11].fma((-0.25 + 0.18000000715255737 * (float) i11) * f8 * float, this.t1);
        i11 += 1;
        goto L55;
          L279:
        this.tips[int * 3] = this.fingerTips[0].x;
        this.tips[int * 3 + 1] = this.fingerTips[0].y;
        this.tips[int * 3 + 2] = this.fingerTips[0].z;
        this.restFrame.identity().rotateY((-n.stroke) * 0.3499999940395355).rotateZ((-n.raise) * 0.30000001192092896);
        this.restFrame.getColumn(0, this.t0).mul(dusk/feather/m.D_BODY[0] * float);
        this.restFrame.getColumn(1, this.t1).mul(dusk/feather/m.D_BODY[1] * 0.7799999713897705 * float);
        this.body.set(this.root).add(this.t0).add(this.t1);
        this.body.z = this.body.z + 0.20000000298023224 * float;
        this.shoulder.getColumn(2, this.n);
        i11 = 0;
          L477:
        if (i11 >= 3) goto L549;
        this.panel(this.wrist, this.fingerTips[i11], this.wrist, this.fingerTips[i11 + 1], dusk/feather/m.D_WRIST, dusk/feather/m.D_TIPS[i11], dusk/feather/m.D_WRIST, dusk/feather/m.D_TIPS[i11 + 1], n.billow, float, y, f10, 7, 4);
        i11 += 1;
        goto L477;
          L549:
        this.armPanel(n.billow, float, y, f10);
        this.fore.getColumn(2, this.n);
        this.bone(this.root, this.elbow, 0.949999988079071 * float, 0.8500000238418579 * float, y, 0.0f);
        this.bone(this.elbow, this.wrist, 0.8500000238418579 * float, 0.75 * float, y, 0.0f);
        i11 = 0;
          L628:
        if (i11 >= 4) goto L675;
        this.bone(this.wrist, this.fingerTips[i11], 0.6200000047683716 - 0.05999999865889549 * (float) i11 * float, 0.1599999964237213 * float, y, 0.0f);
        i11 += 1;
        goto L628;
          L675:
        this.fore.getColumn(1, this.t1);
        this.fore.getColumn(0, this.t0);
        this.d.set(this.t0).mul(0.44999998807907104).sub(this.t1).normalize();
        this.fore.getColumn(2, this.n);
        dusk/feather/l.orthonormal(this.n, this.d);
        this.t2.set(this.wrist).fma(0.30000001192092896 * float, this.n);
        this.feather(this.t2, this.d, this.n, 3.4000000953674316 * float, 1.600000023841858 * float, dusk/feather/m.CLAW, dusk/feather/l.CLAW_SHAPE, 0.0f, 0.05000000074505806, 0.0f, y.claw, y.claw, y.claw, y.claw, 0.0f, 0.800000011920929, y.glow, 0.0f, 1);
        this.t3.set(this.d).cross(this.n).normalize();
        this.feather(this.t2, this.d, this.t3, 3.4000000953674316 * float, 1.600000023841858 * float, dusk/feather/m.CLAW, dusk/feather/l.CLAW_SHAPE, 0.0f, 0.05000000074505806, 0.0f, y.claw, y.claw, y.claw, y.claw, 0.0f, 0.800000011920929, y.glow, 0.0f, 1);
        this.scalePatch(float, y);
        return;
    }
    
    private void panel(Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3, Vector3f vector3f4, float[] floatArr, float[] floatArr2, float[] floatArr3, float[] floatArr4, float float, float float2, y y, float float3, int int, int int2) {
            // stack=7 locals=25 len=164
        o15 = dusk/feather/m.MEMBRANE;
        i16 = int2 + 1;
        i17 = 0;
          L14:
        if (i17 > int) goto L281;
        f18 = (float) i17 / (float) int;
        i19 = 0;
          L33:
        if (i19 > int2) goto L275;
        f20 = (float) i19 / (float) int2;
        i21 = i17 * i16 + i19;
        this.t0.set(vector3f).lerp(vector3f2, f18);
        this.t1.set(vector3f3).lerp(vector3f4, f18);
        this.t0.lerp(this.t1, f20);
        f22 = float * (float) java/lang/Math.sin(3.141592653589793 * (double) f20) * (float) java/lang/Math.sin(3.141592653589793 * (double) java/lang/Math.min(1.0f, f18 * 1.149999976158142)) * 1.600000023841858 * float2;
        this.t0.fma(f22, this.n);
        dusk/feather/l.put3(this.gp, i21, this.t0);
        dusk/feather/l.put3(this.gr, i21, this.n);
        f23 = dusk/feather/l.lerp(dusk/feather/l.lerp(floatArr[0], floatArr2[0], f18), dusk/feather/l.lerp(floatArr3[0], floatArr4[0], f18), f20);
        f24 = dusk/feather/l.lerp(dusk/feather/l.lerp(floatArr[1], floatArr2[1], f18), dusk/feather/l.lerp(floatArr3[1], floatArr4[1], f18), f20);
        this.membraneVertex(i21, o15, f23, f24, y, float3);
        i19 += 1;
        goto L33;
          L275:
        i17 += 1;
        goto L14;
          L281:
        if (Float.compare(float3, 0.004000000189989805) <= 0) goto L301;
        goto L302;
          L301:
          L302:
        int + 1.grid(i16, 1, 0);
        return;
    }
    
    private void armPanel(float float, float float2, y y, float float3) {
            // stack=7 locals=24 len=248
        o5 = dusk/feather/m.MEMBRANE;
        i6 = 8;
        i7 = 5;
        i8 = i7 + 1;
        o9 = dusk/feather/m.D_WRIST;
        o10 = dusk/feather/m.D_ELBOW;
        o11 = dusk/feather/m.D_SHOULDER;
        o12 = dusk/feather/m.D_TIPS[3];
        o13 = dusk/feather/m.D_BODY;
        i14 = 0;
          L48:
        if (i14 > i6) goto L433;
        f15 = (float) i14 / (float) i6;
        if (Float.compare(f15, 0.5) >= 0) goto L99;
        this.t2.set(this.wrist).lerp(this.elbow, f15 * 2.0f);
        goto L124;
          L99:
        this.t2.set(this.elbow).lerp(this.root, f15 * 2.0f - 1.0f);
          L124:
        if (Float.compare(f15, 0.5) >= 0) goto L151;
        goto L168;
          L151:
          L168:
        f16 = dusk/feather/l.lerp(o10[0], o11[0], f15 * 2.0f - 1.0f);
        if (Float.compare(f15, 0.5) >= 0) goto L197;
        goto L214;
          L197:
          L214:
        f17 = dusk/feather/l.lerp(o10[1], o11[1], f15 * 2.0f - 1.0f);
        this.t3.set(this.fingerTips[3]).lerp(this.body, f15);
        f18 = dusk/feather/l.lerp(o12[0], o13[0], f15);
        f19 = dusk/feather/l.lerp(o12[1], o13[1], f15);
        i20 = 0;
          L272:
        if (i20 > i7) goto L427;
        f21 = (float) i20 / (float) i7;
        i22 = i14 * i8 + i20;
        this.t0.set(this.t2).lerp(this.t3, f21);
        f23 = float * (float) java/lang/Math.sin(3.141592653589793 * (double) f21) * (float) java/lang/Math.sin(3.141592653589793 * (double) f15) * 1.2999999523162842 * float2;
        this.t0.fma(f23, this.n);
        dusk/feather/l.put3(this.gp, i22, this.t0);
        dusk/feather/l.put3(this.gr, i22, this.n);
        this.membraneVertex(i22, o5, dusk/feather/l.lerp(f16, f18, f21), dusk/feather/l.lerp(f17, f19, f21), y, float3);
        i20 += 1;
        goto L272;
          L427:
        i14 += 1;
        goto L48;
          L433:
        if (Float.compare(float3, 0.004000000189989805) <= 0) goto L453;
        goto L454;
          L453:
          L454:
        i6 + 1.grid(i8, 1, 0);
        return;
    }
    
    private void membraneVertex(int int, m$w mw, float float, float float2, y y, float float3) {
            // stack=6 locals=10 len=71
        f7 = float - -2.5 / 38.5;
        f8 = float2 - -9.5 / 38.5;
        this.gu[int * 2] = mw.u(f7);
        this.gu[int * 2 + 1] = mw.vDown(f8);
        f9 = dusk/feather/l.clamp01((float) java/lang/Math.hypot((double) float - dusk/feather/m.D_WRIST[0], (double) float2 - dusk/feather/m.D_WRIST[1]) / 22.0);
        this.gc[int] = dusk/feather/y.along(y.root, y.middle, y.tip, f9);
        this.gg[int] = dusk/feather/l.alphaOf(y.glow, float3);
        return;
    }
    
    private void bone(Vector3f vector3f, Vector3f vector3f2, float float, float float2, y y, float float3) {
            // stack=5 locals=22 len=260
        i7 = 3;
        i8 = 6;
        o9 = dusk/feather/m.BONE;
        this.d.set(vector3f2).sub(vector3f);
        f10 = this.d.length();
        if (Float.compare(f10, 9.999999747378752e-05) >= 0) goto L44;
        return;
          L44:
        this.d.div(f10);
        this.t1.set(this.n);
        dusk/feather/l.orthonormal(this.t1, this.d);
        this.t4.set(this.d).cross(this.t1).normalize();
        i11 = 0;
          L102:
        if (i11 > i7) goto L453;
        f12 = (float) i11 / (float) i7;
        this.t2.set(vector3f).lerp(vector3f2, f12);
        f13 = dusk/feather/l.lerp(float, float2, f12);
        i14 = 0;
          L146:
        if (i14 > i8) goto L447;
        f15 = (float) 6.283185307179586 * (double) i14 / (double) i8;
        f16 = (float) java/lang/Math.cos((double) f15);
        f17 = (float) java/lang/Math.sin((double) f15);
        f18 = this.t4.x * f16 + this.t1.x * f17;
        f19 = this.t4.y * f16 + this.t1.y * f17;
        f20 = this.t4.z * f16 + this.t1.z * f17;
        i21 = i11 * i8 + 1 + i14;
        this.gp[i21 * 3] = this.t2.x + f18 * f13;
        this.gp[i21 * 3 + 1] = this.t2.y + f19 * f13;
        this.gp[i21 * 3 + 2] = this.t2.z + f20 * f13;
        this.gr[i21 * 3] = f18;
        this.gr[i21 * 3 + 1] = f19;
        this.gr[i21 * 3 + 2] = f20;
        this.gu[i21 * 2] = o9.u(f12);
        this.gu[i21 * 2 + 1] = o9.vDown((float) i14 / (float) i8);
        this.gc[i21] = y.bone;
        this.gg[i21] = dusk/feather/l.alphaOf(y.glow, float3);
        i14 += 1;
        goto L146;
          L447:
        i11 += 1;
        goto L102;
          L453:
        this.grid(i7 + 1, i8 + 1, 0);
        return;
    }
    
    private void scalePatch(float float, y y) {
            // stack=7 locals=10 len=153
        o3 = dusk/feather/m.DRAGON_SCALE;
        i4 = 5;
        this.upper.getColumn(2, this.n);
        this.upper.getColumn(1, this.t3);
        i5 = 0;
          L36:
        if (i5 > i4) goto L268;
        f6 = (float) i5 / (float) i4;
        this.t2.set(this.root).lerp(this.elbow, f6 * 0.949999988079071);
        i7 = 0;
          L80:
        if (i7 >= 3) goto L262;
        f8 = (float) i7 / 2.0f;
        i9 = i5 * 3 + i7;
        this.t4.set(this.t2).fma(-1.100000023841858 + 3.200000047683716 * f8 * 1.0f - 0.5 * f6 * float, this.t3).fma(0.8999999761581421 + 0.25 * (float) java/lang/Math.sin(3.141592653589793 * (double) f8) * float, this.n);
        dusk/feather/l.put3(this.gp, i9, this.t4);
        dusk/feather/l.put3(this.gr, i9, this.n);
        this.gu[i9 * 2] = o3.u(f8);
        this.gu[i9 * 2 + 1] = o3.vDown(f6);
        this.gc[i9] = dusk/feather/y.mix(y.covert, y.covertTip, f6);
        this.gg[i9] = 0;
        i7 += 1;
        goto L80;
          L262:
        i5 += 1;
        goto L36;
          L268:
        this.grid(i4 + 1, 3, 0);
        return;
    }
    
    private void butterfly(n n, Vector3f vector3f, float float, y y, float float2, int int) {
            // stack=13 locals=8 len=112
        this.shoulder.identity().rotateY((-n.stroke)).rotateZ((-n.raise)).rotateX(n.twist);
        this.root.set(vector3f);
        this.root.x = this.root.x - 0.6000000238418579 * float;
        f7 = 0.949999988079071 * float2;
        this.wingPanel(dusk/feather/m.FORE, dusk/feather/m.FORE_SPOTS, -1.0, -13.199999809265137, 17.399999618530273, this.shoulder, n, float, y, f7, 0.0f);
        this.tips[int * 3] = this.t2.x;
        this.tips[int * 3 + 1] = this.t2.y;
        this.tips[int * 3 + 2] = this.t2.z;
        this.restFrame.set(this.shoulder).rotateZ(10.0 + 14.0 * n.fold * 0.01745329238474369).rotateY(-0.11999999731779099);
        this.wingPanel(dusk/feather/m.HIND, dusk/feather/m.HIND_SPOTS, -1.0, -0.6000000238418579, 15.399999618530273, this.restFrame, n, float, y, f7, -0.05000000074505806 * float);
        return;
    }
    
    private void wingPanel(m$w mw, m$w mw2, float float, float float2, float float3, Matrix3f matrix3f, n n, float float4, y y, float float5, float float6) {
            // stack=6 locals=30 len=306
        i12 = 8;
        i13 = i12 + 1;
        float4 = float4 * 1.399999976158142;
        f14 = float3 * 0.029999999329447746;
        float = float + f14;
        float2 = float2 + f14;
        f15 = float3 - 2.0f * f14;
        f16 = f14 / float3;
        f17 = f15 / float3;
        matrix3f.getColumn(0, this.t0);
        matrix3f.getColumn(1, this.t1);
        matrix3f.getColumn(2, this.n);
        f18 = -1000000000.0;
        i19 = 0;
          L102:
        if (i19 >= 3) goto L567;
        if (i19 != 0) goto L117;
        goto L138;
          L117:
        if (i19 != 1) goto L132;
        goto L138;
          L132:
          L138:
        f20 = -0.03999999910593033 * float4;
        i21 = 0;
          L143:
        if (i21 > i12) goto L534;
        i22 = 0;
          L153:
        if (i22 > i12) goto L528;
        f23 = float + f15 * (float) i22 / (float) i12;
        f24 = float2 + f15 * (float) i21 / (float) i12;
        f25 = (float) java/lang/Math.hypot((double) f23, (double) f24) / 15.0;
        f26 = n.curl + n.lagStroke * 0.800000011920929 * f25 * f25 * 6.0 * float4 + n.billow * (float) java/lang/Math.sin(3.141592653589793 * (double) dusk/feather/l.clamp01(f25)) * float4;
        i27 = i21 * i13 + i22;
        this.t2.set(this.root).fma(f23 * float4, this.t0).fma(f24 * float4, this.t1).fma(f26 + f20 + float6, this.n);
        dusk/feather/l.put3(this.gp, i27, this.t2);
        dusk/feather/l.put3(this.gr, i27, this.n);
        if (i19 != 0) goto L355;
        goto L356;
          L355:
          L356:
        o28 = mw2;
        this.gu[i27 * 2] = o28.u(f16 + f17 * (float) i22 / (float) i12);
        this.gu[i27 * 2 + 1] = o28.vDown(f16 + f17 * (float) i21 / (float) i12);
        f29 = dusk/feather/l.clamp01(f25);
        if (i19 != 0) goto L455;
        goto L460;
          L455:
          L460:
        i27[dusk/feather/y.along(y.root, y.middle, y.tip, f29)] = y.spots;
        if (i19 != 0) goto L485;
        goto L486;
          L485:
          L486:
        i27[dusk/feather/l.alphaOf(y.glow, float5)] = 0;
        if (i19 != 0) goto L522;
        if (Float.compare(f23 - f24, f18) <= 0) goto L522;
        f18 = f23 - f24;
        this.t3.set(this.t2);
          L522:
        i22 += 1;
        goto L153;
          L528:
        i21 += 1;
        goto L143;
          L534:
        if (i19 != 0) goto L557;
        if (Float.compare(float5, 0.004000000189989805) <= 0) goto L557;
        goto L558;
          L557:
          L558:
        i13.grid(i13, 1, 0);
        i19 += 1;
        goto L102;
          L567:
        this.t2.set(this.t3);
        return;
    }
    
    private void grid(int int, int int2, boolean boolean) {
            // stack=6 locals=24 len=648
        i4 = 0;
          L3:
        if (i4 >= int) goto L509;
        i5 = 0;
          L12:
        if (i5 >= int2) goto L503;
        i6 = i4 * int2 + i5;
        i7 = java/lang/Math.max(0, i4 - 1);
        i8 = java/lang/Math.min(int - 1, i4 + 1);
        i9 = java/lang/Math.max(0, i5 - 1);
        i10 = java/lang/Math.min(int2 - 1, i5 + 1);
        f11 = this.gp[i8 * int2 + i5 * 3] - this.gp[i7 * int2 + i5 * 3];
        f12 = this.gp[i8 * int2 + i5 * 3 + 1] - this.gp[i7 * int2 + i5 * 3 + 1];
        f13 = this.gp[i8 * int2 + i5 * 3 + 2] - this.gp[i7 * int2 + i5 * 3 + 2];
        f14 = this.gp[i4 * int2 + i10 * 3] - this.gp[i4 * int2 + i9 * 3];
        f15 = this.gp[i4 * int2 + i10 * 3 + 1] - this.gp[i4 * int2 + i9 * 3 + 1];
        f16 = this.gp[i4 * int2 + i10 * 3 + 2] - this.gp[i4 * int2 + i9 * 3 + 2];
        f17 = f12 * f16 - f13 * f15;
        f18 = f13 * f14 - f11 * f16;
        f19 = f11 * f15 - f12 * f14;
        f20 = (float) java/lang/Math.sqrt((double) f17 * f17 + f18 * f18 + f19 * f19);
        f21 = this.gr[i6 * 3];
        f22 = this.gr[i6 * 3 + 1];
        f23 = this.gr[i6 * 3 + 2];
        if (Float.compare(f20, 9.999999974752427e-07) >= 0) goto L424;
        f17 = f21;
        f18 = f22;
        f19 = f23;
        f20 = java/lang/Math.max(9.999999974752427e-07, (float) java/lang/Math.sqrt((double) f17 * f17 + f18 * f18 + f19 * f19));
          L424:
        if (Float.compare(f17 * f21 + f18 * f22 + f19 * f23, 0.0f) >= 0) goto L451;
        f20 = (-f20);
          L451:
        this.gn[i6 * 3] = f17 / f20;
        this.gn[i6 * 3 + 1] = f18 / f20;
        this.gn[i6 * 3 + 2] = f19 / f20;
        i5 += 1;
        goto L12;
          L503:
        i4 += 1;
        goto L3;
          L509:
        if (boolean == 0) goto L518;
        goto L519;
          L518:
          L519:
        i4 = (byte) 2 | 0;
        i5 = 0;
          L526:
        if (i5 + 1 >= int) goto L974;
        i6 = 0;
          L537:
        if (i6 + 1 >= int2) goto L968;
        i7 = i5 * int2 + i6;
        i8 = i5 + 1 * int2 + i6;
        i9 = i5 + 1 * int2 + i6 + 1;
        i10 = i5 * int2 + i6 + 1;
        f11 = this.gp[i9 * 3] - this.gp[i7 * 3];
        f12 = this.gp[i9 * 3 + 1] - this.gp[i7 * 3 + 1];
        f13 = this.gp[i9 * 3 + 2] - this.gp[i7 * 3 + 2];
        f14 = this.gp[i10 * 3] - this.gp[i8 * 3];
        f15 = this.gp[i10 * 3 + 1] - this.gp[i8 * 3 + 1];
        f16 = this.gp[i10 * 3 + 2] - this.gp[i8 * 3 + 2];
        f17 = f12 * f16 - f13 * f15;
        f18 = f13 * f14 - f11 * f16;
        f19 = f11 * f15 - f12 * f14;
        f20 = this.gn[i7 * 3] + this.gn[i8 * 3] + this.gn[i9 * 3] + this.gn[i10 * 3];
        f21 = this.gn[i7 * 3 + 1] + this.gn[i8 * 3 + 1] + this.gn[i9 * 3 + 1] + this.gn[i10 * 3 + 1];
        f22 = this.gn[i7 * 3 + 2] + this.gn[i8 * 3 + 2] + this.gn[i9 * 3 + 2] + this.gn[i10 * 3 + 2];
        if (Float.compare(f17 * f20 + f18 * f21 + f19 * f22, 0.0f) < 0) goto L948;
        this.emit(i7, i8, i9, i10, i4);
        goto L962;
          L948:
        this.emit(i7, i10, i9, i8, i4);
          L962:
        i6 += 1;
        goto L537;
          L968:
        i5 += 1;
        goto L526;
          L974:
        return;
    }
    
    private void emit(int int, int int2, int int3, int int4, byte byte) {
            // stack=3 locals=6 len=27
        this.ensure(this.vertices + 4);
        this.passes[this.vertices / 4] = byte;
        this.copy(int);
        this.copy(int2);
        this.copy(int3);
        this.copy(int4);
        return;
    }
    
    private void copy(int int) {
            // stack=5 locals=3 len=61
        this.vertices.vertices = this.vertices + 1;
        i2 = this;
        java/lang/System.arraycopy(this.gp, int * 3, this.pos, i2 * 3, 3);
        java/lang/System.arraycopy(this.gn, int * 3, this.nrm, i2 * 3, 3);
        java/lang/System.arraycopy(this.gu, int * 2, this.uv, i2 * 2, 2);
        this.colour[i2] = this.gc[int];
        this.light[i2] = this.gg[int];
        return;
    }
    
    private void ensure(int int) {
            // stack=4 locals=3 len=60
        if (int <= this.colour.length) goto L103;
        i2 = java/lang/Math.max(int, this.colour.length * 2);
        this.pos = java/util/Arrays.copyOf(this.pos, i2 * 3);
        this.nrm = java/util/Arrays.copyOf(this.nrm, i2 * 3);
        this.uv = java/util/Arrays.copyOf(this.uv, i2 * 2);
        this.colour = java/util/Arrays.copyOf(this.colour, i2);
        this.light = java/util/Arrays.copyOf(this.light, i2);
        this.passes = java/util/Arrays.copyOf(this.passes, i2 / 4 + 1);
          L103:
        return;
    }
    
    private static float flicker(boolean boolean, float float, int int) {
            // stack=3 locals=5 len=38
        if (boolean != 0) goto L6;
        return 1.0f;
          L6:
        f3 = (float) java/lang/Math.sin((double) float * 7.300000190734863 + (float) int * 1.909999966621399);
        f4 = (float) java/lang/Math.sin((double) float * 12.899999618530273 + (float) int * 0.7300000190734863);
        return 0.7200000286102295 + 0.17000000178813934 * f3 + 0.10999999940395355 * f4;
    }
    
    private static int alphaOf(int int, float float) {
            // stack=3 locals=3 len=14
        i2 = java/lang/Math.round(dusk/feather/l.clamp01(float) * 255.0);
        return i2 << 24 | int & 16777215;
    }
    
    private static void orthonormal(Vector3f vector3f, Vector3f vector3f2) {
            // stack=4 locals=4 len=29
        f2 = vector3f.dot(vector3f2);
        vector3f.fma((-f2), vector3f2);
        f3 = vector3f.length();
        if (Float.compare(f3, 9.999999747378752e-06) >= 0) goto L38;
        vector3f.set(0.0f, 0.0f, 1.0f);
        goto L44;
          L38:
        vector3f.div(f3);
          L44:
        return;
    }
    
    private static void slerp(Vector3f vector3f, Vector3f vector3f2, float float, Vector3f vector3f3) {
            // stack=6 locals=9 len=83
        f4 = java/lang/Math.max(-1.0, java/lang/Math.min(1.0f, vector3f.dot(vector3f2)));
        f5 = (float) java/lang/Math.acos((double) f4);
        if (Float.compare(f5, 0.0010000000474974513) >= 0) goto L50;
        vector3f3.set(vector3f).lerp(vector3f2, float).normalize();
        return;
          L50:
        f6 = (float) java/lang/Math.sin((double) f5);
        f7 = (float) java/lang/Math.sin((double) 1.0f - float * f5) / f6;
        f8 = (float) java/lang/Math.sin((double) float * f5) / f6;
        vector3f3.set(vector3f.x * f7 + vector3f2.x * f8, vector3f.y * f7 + vector3f2.y * f8, vector3f.z * f7 + vector3f2.z * f8).normalize();
        return;
    }
    
    private static void put3(float[] floatArr, int int, Vector3f vector3f) {
            // stack=3 locals=3 len=26
        floatArr[int * 3] = vector3f.x;
        floatArr[int * 3 + 1] = vector3f.y;
        floatArr[int * 3 + 2] = vector3f.z;
        return;
    }
    
    private static Vector3f get(float[] floatArr, int int, Vector3f vector3f) {
            // stack=6 locals=3 len=22
        return vector3f.set(floatArr[int * 3], floatArr[int * 3 + 1], floatArr[int * 3 + 2]);
    }
    
    private static float ease(float float) {
            // stack=4 locals=1 len=19
        float = dusk/feather/l.clamp01(float);
        return float * float * 3.0 - 2.0f * float * 0.5 + float * 0.5;
    }
    
    static float clamp01(float float) {
            // stack=2 locals=1 len=10
        if (Float.compare(float, 0.0f) >= 0) goto L10;
        goto L15;
          L10:
          L15:
        return java/lang/Math.min(float, 1.0f);
    }
    
    static float smooth(float float, float float2, float float3) {
            // stack=4 locals=4 len=19
        f3 = dusk/feather/l.clamp01(float3 - float / float2 - float);
        return f3 * f3 * 3.0 - 2.0f * f3;
    }
    
    static float lerp(float float, float float2, float float3) {
            // stack=3 locals=3 len=8
        return float + float2 - float * float3;
    }
    
    static void <clinit>() {
            // stack=22 locals=6 len=758
        new prim array[0] = 12.399999618530273;
        new prim array[1] = 13.5;
        new prim array[2] = 13.800000190734863;
        new prim array[3] = 13.399999618530273;
        new prim array[4] = 12.800000190734863;
        new prim array[5] = 12.100000381469727;
        new prim array[6] = 11.399999618530273;
        new prim array[7] = 10.800000190734863;
        new prim array[8] = 10.300000190734863;
        new prim array[9] = 9.899999618530273;
        new prim array[0] = 9.800000190734863;
        new prim array[1] = 9.899999618530273;
        new prim array[2] = 10.0;
        new prim array[3] = 10.0;
        new prim array[4] = 10.0;
        new prim array[5] = 9.899999618530273;
        new prim array[6] = 9.800000190734863;
        new prim array[7] = 9.699999809265137;
        new prim array[8] = 9.5;
        new prim array[9] = 9.300000190734863;
        new prim array[10] = 9.0;
        new prim array[0] = 8.800000190734863;
        new prim array[1] = 8.300000190734863;
        new prim array[2] = 7.699999809265137;
        new prim array[3] = 6.900000095367432;
        3.299999952316284 = new dusk/feather/l$r(11, new prim array, 3.4000000953674316, 4, new prim array, 3.4000000953674316, dusk/feather/m.SERAPH_PRIMARY, dusk/feather/m.SERAPH_P, dusk/feather/m.SERAPH_SECONDARY, dusk/feather/m.SERAPH_S, dusk/feather/m.SERAPH_TERTIAL, dusk/feather/m.SERAPH_T, dusk/feather/m.SERAPH_COVERT, dusk/feather/m.SERAPH_C, dusk/feather/m.SERAPH_DOWN, dusk/feather/m.SERAPH_D, 0.2800000011920929, 1.0f, 0.03500000014901161, 0.949999988079071);
        dusk/feather/l.SERAPH = new prim array;
        new prim array[0] = 12.600000381469727;
        new prim array[1] = 14.0;
        new prim array[2] = 14.5;
        new prim array[3] = 14.199999809265137;
        new prim array[4] = 13.5;
        new prim array[5] = 12.600000381469727;
        new prim array[6] = 11.699999809265137;
        new prim array[7] = 10.899999618530273;
        new prim array[8] = 10.300000190734863;
        new prim array[9] = 9.899999618530273;
        new prim array[0] = 9.899999618530273;
        new prim array[1] = 10.0;
        new prim array[2] = 10.0;
        new prim array[3] = 10.0;
        new prim array[4] = 9.899999618530273;
        new prim array[5] = 9.800000190734863;
        new prim array[6] = 9.699999809265137;
        new prim array[7] = 9.5;
        new prim array[8] = 9.300000190734863;
        new prim array[9] = 9.100000381469727;
        new prim array[10] = 8.800000190734863;
        new prim array[0] = 8.600000381469727;
        new prim array[1] = 8.0;
        new prim array[2] = 7.400000095367432;
        new prim array[3] = 6.599999904632568;
        3.0 = new dusk/feather/l$r(11, new prim array, 3.200000047683716, 4, new prim array, 3.200000047683716, dusk/feather/m.RAVEN_PRIMARY, dusk/feather/m.RAVEN_P, dusk/feather/m.RAVEN_SECONDARY, dusk/feather/m.RAVEN_S, dusk/feather/m.RAVEN_TERTIAL, dusk/feather/m.RAVEN_T, dusk/feather/m.RAVEN_COVERT, dusk/feather/m.RAVEN_C, dusk/feather/m.RAVEN_DOWN, dusk/feather/m.RAVEN_D, 0.6200000047683716, 1.350000023841858, 0.029999999329447746, 0.6000000238418579);
        dusk/feather/l.RAVEN = new prim array;
        new prim array[0] = 15.800000190734863;
        new prim array[1] = 17.0;
        new prim array[2] = 16.799999237060547;
        new prim array[3] = 16.0;
        new prim array[4] = 15.0;
        new prim array[5] = 14.0;
        new prim array[6] = 13.0;
        new prim array[7] = 12.199999809265137;
        new prim array[8] = 11.5;
        new prim array[9] = 11.0;
        new prim array[0] = 11.199999809265137;
        new prim array[1] = 11.399999618530273;
        new prim array[2] = 11.5;
        new prim array[3] = 11.5;
        new prim array[4] = 11.399999618530273;
        new prim array[5] = 11.199999809265137;
        new prim array[6] = 11.0;
        new prim array[7] = 10.800000190734863;
        new prim array[8] = 10.5;
        new prim array[9] = 10.199999809265137;
        new prim array[10] = 9.800000190734863;
        new prim array[0] = 10.199999809265137;
        new prim array[1] = 9.600000381469727;
        new prim array[2] = 8.800000190734863;
        new prim array[3] = 7.800000190734863;
        2.9000000953674316 = new dusk/feather/l$r(11, new prim array, 3.0999999046325684, 4, new prim array, 3.0999999046325684, dusk/feather/m.PHOENIX_PRIMARY, dusk/feather/m.PHOENIX_P, dusk/feather/m.PHOENIX_SECONDARY, dusk/feather/m.PHOENIX_S, dusk/feather/m.PHOENIX_TERTIAL, dusk/feather/m.PHOENIX_T, dusk/feather/m.PHOENIX_COVERT, dusk/feather/m.PHOENIX_C, dusk/feather/m.PHOENIX_DOWN, dusk/feather/m.PHOENIX_D, 0.30000001192092896, 1.149999976158142, 0.029999999329447746, 1.7000000476837158);
        dusk/feather/l.PHOENIX = new prim array;
        dusk/feather/l.PRIMARY_AT = new prim array;
        dusk/feather/l.SECONDARY_AT = new prim array;
        new prim array[0] = 0.9399999976158142;
        new prim array[1] = 0.800000011920929;
        new prim array[2] = 0.6399999856948853;
        new prim array[3] = 0.47999998927116394;
        dusk/feather/l.TERTIAL_AT = new prim array;
        new prim array[0] = 6.0;
        new prim array[1] = 12.0;
        new prim array[2] = 19.0;
        new prim array[3] = 27.0;
        new prim array[4] = 35.0;
        new prim array[5] = 43.0;
        new prim array[6] = 51.0;
        new prim array[7] = 59.0;
        new prim array[8] = 67.0;
        new prim array[9] = 75.0;
        dusk/feather/l.PRIMARY_OPEN = new prim array;
        new prim array[0] = 0.0f;
        new prim array[1] = 0.5;
        new prim array[2] = 1.0f;
        new prim array[3] = 1.5;
        new prim array[4] = 2.0f;
        new prim array[5] = 2.5;
        new prim array[6] = 3.0;
        new prim array[7] = 3.5;
        new prim array[8] = 4.0;
        new prim array[9] = 4.5;
        dusk/feather/l.PRIMARY_FOLD = new prim array;
        dusk/feather/l.SECONDARY_OPEN = new prim array;
        dusk/feather/l.SECONDARY_FOLD = new prim array;
        new prim array[0] = 100.0;
        new prim array[1] = 104.0;
        new prim array[2] = 109.0;
        new prim array[3] = 115.0;
        dusk/feather/l.TERTIAL_OPEN = new prim array;
        new prim array[0] = 3.0;
        new prim array[1] = 4.0;
        new prim array[2] = 5.0;
        new prim array[3] = 6.0;
        dusk/feather/l.TERTIAL_FOLD = new prim array;
        i0 = 0;
          L946:
        if (i0 >= 10) goto L973;
        dusk/feather/l.PRIMARY_AT[i0] = 3.0 - (float) i0 * 0.09999999403953552;
        i0 += 1;
        goto L946;
          L973:
        i0 = 0;
          L975:
        if (i0 >= 11) goto L1035;
        dusk/feather/l.SECONDARY_AT[i0] = 1.9700000286102295 - (float) i0 * 0.08999999612569809;
        dusk/feather/l.SECONDARY_OPEN[i0] = 99.0 + (float) 11 * i0 / 10.0;
        dusk/feather/l.SECONDARY_FOLD[i0] = 3.0 + 0.5 * (float) i0;
        i0 += 1;
        goto L975;
          L1035:
        dusk/feather/l.FINGER_ANGLE = new prim array;
        dusk/feather/l.FINGER_LENGTH = new prim array;
        i0 = dusk/feather/m.D_SHOULDER;
        o1 = dusk/feather/m.D_ELBOW;
        o2 = dusk/feather/m.D_WRIST;
        dusk/feather/l.D_UPPER = (float) java/lang/Math.hypot((double) o1[0] - i0[0], (double) o1[1] - i0[1]);
        dusk/feather/l.D_FORE = (float) java/lang/Math.hypot((double) o2[0] - o1[0], (double) o2[1] - o1[1]);
        dusk/feather/l.D_UPPER_ANGLE = (float) java/lang/Math.atan2((double) o1[1] - i0[1], (double) o1[0] - i0[0]);
        f3 = (float) java/lang/Math.atan2((double) o2[1] - o1[1], (double) o2[0] - o1[0]);
        dusk/feather/l.D_ELBOW_FLEX = dusk/feather/l.D_UPPER_ANGLE - f3;
        i4 = 0;
          L1160:
        if (i4 >= 4) goto L1238;
        o5 = dusk/feather/m.D_TIPS[i4];
        dusk/feather/l.FINGER_LENGTH[i4] = (float) java/lang/Math.hypot((double) o5[0] - o2[0], (double) o5[1] - o2[1]);
        dusk/feather/l.FINGER_ANGLE[i4] = (float) java/lang/Math.atan2((double) o5[1] - o2[1], (double) o5[0] - o2[0]) - f3;
        i4 += 1;
        goto L1160;
          L1238:
        new dusk/feather/m$v(0.3799999952316284, 0.20000000298023224, 0.20000000298023224, 0.0f, 1.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0);
        dusk/feather/l.CLAW_SHAPE = new dusk/feather/m$v(0.3799999952316284, 0.20000000298023224, 0.20000000298023224, 0.0f, 1.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0);
        return;
    }
}
