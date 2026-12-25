// === dusk/toys/ToyRenderer   (dusk/toys/ToyRenderer.class)
final class ToyRenderer extends java/lang/Object implements dusk/toys/Toys$Mesh {
    private static final class_2960 WHITE;
    private final class_4587 poses;
    private final class_4588 out;
    private final int light;
    private final boolean lobby;
    private static final int[][] FACES;
    
    static void preview(class_332 class_332, int int, int int2, int int3, int int4, int int5, float float, int int6) {
            // stack=11 locals=18 len=199
        o8 = class_332.method_51448();
        i9 = java/lang/Math.round(o8.m00() * (float) int + o8.m20());
        i10 = java/lang/Math.round(o8.m11() * (float) int2 + o8.m21());
        i11 = java/lang/Math.round(o8.m00() * (float) int3);
        i12 = java/lang/Math.round(o8.m11() * (float) int4);
        if (i11 < 3) goto L83;
        if (i12 >= 3) goto L84;
          L83:
        return;
          L84:
        new dusk/toys/ToyRenderer$Preview();
        o13 = new dusk/toys/ToyRenderer$Preview();
        o13.field_58171 = net/minecraft/class_1299.field_6097;
        o13.field_53520 = net/minecraft/class_1068.method_62620();
        o13.toy = int5;
        o13.field_53446 = 180.0 + float;
        f14 = (float) java/lang/System.nanoTime() % 3600000000000 * 9.999999717180685e-10;
        o13.field_53328 = f14 * 20.0;
        o13.field_53450 = f14 * 10.0;
        if (int6 != 1) goto L172;
        goto L173;
          L172:
          L173:
        0.8600000143051147.field_53451 = 0.0f;
        if (int6 != 2) goto L201;
        goto L202;
          L201:
          L202:
        java/lang/Math.max(0.0f, (float) java/lang/Math.sin((double) f14 * 4.199999809265137)).jump = 0.0f;
        o13.field_61820 = 15728880;
        f15 = (float) dusk/toys/Wardrobe.sizes[int5] * 0.009999999776482582;
        if (int5 != 1) goto L256;
        goto L291;
          L256:
        if (int5 != 2) goto L267;
        goto L291;
          L267:
        if (int5 != 5) goto L278;
        goto L291;
          L278:
        if (int5 < 6) goto L290;
        goto L291;
          L290:
          L291:
        f16 = 0.800000011920929 * 1.0f;
        o13.radiusScale = java/lang/Math.min((float) i11 * 0.21799999475479126, (float) i12 * 0.5) / f16;
        new org/joml/Quaternionf();
        o17 = new org/joml/Quaternionf().rotateX(-0.17000000178813934);
        new org/joml/Vector3f(0.0f, (float) i12 * 0.2759999930858612 / f16, 0.0f);
        new org/joml/Quaternionf();
        class_332.method_70856(o13, f16, new org/joml/Vector3f(0.0f, (float) i12 * 0.2759999930858612 / f16, 0.0f), new org/joml/Quaternionf().rotateZ(3.1415927410125732).mul(o17), o17, i9, i10, i9 + i11, i10 + i12);
        return;
    }
    
    static boolean submit(class_10055 class_10055, class_4587 class_4587, class_11659 class_11659) {
            // stack=10 locals=14 len=213
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if ((class_10055 instanceof dusk/toys/ToyRenderer$Preview) == 0) goto L25;
        o5 = ((dusk/toys/ToyRenderer$Preview) class_10055);
        goto L26;
          L25:
          L26:
        o4 = null;
        if (o4 != null) goto L87;
        if (o3 == null) goto L85;
        if (o3.method_5628() != class_10055.field_53528) goto L85;
        if (class_10055.field_58171 != net/minecraft/class_1299.field_6097) goto L85;
        if (class_10055.field_53333 != 0) goto L85;
        if (class_10055.field_53542 != 0) goto L85;
        if (o3.method_6113() != 0) goto L85;
        if (dusk/toys/Wardrobe.worn >= 0) goto L87;
          L85:
        return 0;
          L87:
        if (o4 == null) goto L100;
        goto L103;
          L100:
          L103:
        o5 = dusk/toys/Wardrobe.worn;
        if (o4 == null) goto L118;
        goto L161;
          L118:
        if (o3.method_24828() != 0) goto L160;
        if (o3.method_5799() != 0) goto L160;
        if (o3.method_5765() != 0) goto L160;
        goto L161;
          L160:
          L161:
        f6 = 0.0f;
        f7 = (float) dusk/toys/Wardrobe.sizes[o5] * 0.009999999776482582;
        f8 = f7 / 18.0;
        f9 = class_10055.field_53328 * 0.05000000074505806;
        f10 = java/lang/Math.min(1.0f, class_10055.field_53451);
        f11 = class_10055.field_53450 * 0.6661999821662903;
        i12 = class_10055.field_61820;
        class_4587.method_22903();
        if (o4 == null) goto L312;
        class_4587.method_22903();
        f13 = o4.radiusScale;
        class_4587.method_22905(f13, 1.0f, f13);
        class_11659.method_73483(class_4587, net/minecraft/class_12249.method_75994(dusk/toys/ToyRenderer.WHITE), [lambda: render(o5, f6, f9, f7, f13)]);
        class_11659.method_73483(class_4587, net/minecraft/class_12249.method_76002(dusk/toys/ToyRenderer.WHITE), [lambda: render(f9)]);
        class_4587.method_22909();
        class_4587.method_46416(0.0f, f6 * 0.2800000011920929, 0.0f);
          L312:
        new org/joml/Quaternionf();
        class_4587.method_22907(new org/joml/Quaternionf().rotateY((float) java/lang/Math.toRadians((double) (-class_10055.field_53446))));
        if (class_10055.field_53411 != 0) goto L355;
        if (o4 != null) goto L386;
        if (o3.method_5681() == 0) goto L386;
          L355:
        class_4587.method_46416(0.0f, 0.41999998688697815, -0.7799999713897705 * f7);
        new org/joml/Quaternionf();
        class_4587.method_22907(new org/joml/Quaternionf().rotateX(1.4500000476837158));
          L386:
        if (class_10055.field_53410 == 0) goto L402;
        class_4587.method_46416(0.0f, 0.125, 0.0f);
          L402:
        if (class_10055.field_53410 == 0) goto L420;
        goto L422;
          L420:
          L422:
        f8.method_22905(f8 * 0.8100000023841858, f8, f8);
        class_11659.method_73483(class_4587, net/minecraft/class_12249.method_75994(dusk/toys/ToyRenderer.WHITE), [lambda: render(i12, o4, o5, f9, f11, f10, f6)]);
        class_4587.method_22909();
        return 1;
    }
    
    private void <init>(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, int int, boolean boolean) {
            // stack=3 locals=5 len=22
        super();
        new net/minecraft/class_4587();
        this.poses = new net/minecraft/class_4587();
        this.lobby = boolean;
        this.out = class_4588;
        this.light = int;
        this.poses.method_23760().method_66521(class_4587class_4665);
        return;
    }
    
     void pivot(float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=5 locals=7 len=20
        this.poses.method_22903();
        this.poses.method_46416(float, float2, float3);
        new org/joml/Quaternionf();
        this.poses.method_22907(new org/joml/Quaternionf().rotationYXZ(float5, float4, float6));
        return;
    }
    
     void end() {
            // stack=1 locals=1 len=4
        this.poses.method_22909();
        return;
    }
    
     void box(float float, float float2, float float3, float float4, float float5, float float6, int int) {
            // stack=7 locals=15 len=170
        if (this.lobby == 0) goto L118;
        if (Float.compare(float2, -4.0) >= 0) goto L118;
        if (Float.compare(float, 0.0f) != 0) goto L118;
        if (Float.compare(float3, 1.0f) < 0) goto L118;
        if (Float.compare(float2, -7.0) >= 0) goto L41;
        goto L44;
          L41:
          L44:
        f8 = 0.33000001311302185;
        int = (int) (float) int >> 16 * 1.0f - f8 + 64.0 * f8 << 16 | (int) (float) int >> 8 & 255 * 1.0f - f8 + 246.0 * f8 << 8 | (int) (float) int & 255 * 1.0f - f8 + 255.0 * f8;
          L118:
        f8 = this.poses.method_23760();
        o9 = dusk/toys/ToyRenderer.FACES;
        i10 = o9.length;
        i11 = 0;
          L140:
        if (i11 >= i10) goto L314;
        o12 = o9[i11];
        i13 = 0;
          L157:
        if (i13 >= 4) goto L308;
        i14 = o12[i13];
        if (i14 & 1 != 0) goto L190;
        goto L192;
          L190:
          L192:
        if (i14 & 2 != 0) goto L210;
        goto L212;
          L210:
          L212:
        if (i14 & 4 != 0) goto L230;
        goto L232;
          L230:
          L232:
        (-float4) + float4 * 0.5.method_56824(float2, (-float5) + float5 * 0.5, float3, (-float6) + float6 * 0.5).method_39415(-16777216 | int).method_22913(0.5, 0.5).method_22922(net/minecraft/class_4608.field_21444).method_60803(this.light).method_60831(f8, (float) o12[4], (float) o12[5], (float) o12[6]);
        i13 += 1;
        goto L157;
          L308:
        i11 += 1;
        goto L140;
          L314:
        return;
    }
    
    private static /*syn*/ void lambda$submit$2(int int, ToyRenderer$Preview toyRendererPreview, int int2, float float, float float2, float float3, float float4, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=6 locals=9 len=18
        if (toyRendererPreview == null) goto L17;
        goto L18;
          L17:
          L18:
        class_4587class_4665 = new dusk/toys/ToyRenderer(class_4588, int, 1, 0);
        dusk/toys/Toys.draw(new dusk/toys/ToyRenderer{}, int2, float, float2, float3, float4);
        return;
    }
    
    private static /*syn*/ void lambda$submit$1(float float, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=3 locals=3 len=5
        dusk/toys/Stage.glow(class_4587class_4665, class_4588, float);
        return;
    }
    
    private static /*syn*/ void lambda$submit$0(int int, float float, float float2, float float3, float float4, class_4587$class_4665 class_4587class_4665, class_4588 class_4588) {
            // stack=7 locals=7 len=12
        dusk/toys/Stage.draw(class_4587class_4665, class_4588, dusk/toys/Wardrobe.colors[int], float, float2, float3 / float4);
        return;
    }
    
    static void <clinit>() {
            // stack=7 locals=0 len=206
        dusk/toys/ToyRenderer.WHITE = net/minecraft/class_2960.method_60655('sobercord', 'textures/toys/white.png');
        /* new [I[] */
        new prim array[0] = 1;
        new prim array[1] = 3;
        new prim array[2] = 7;
        new prim array[3] = 5;
        new prim array[4] = 1;
        new prim array[5] = 0;
        new prim array[6] = 0;
        0[7] = new prim array;
        new prim array[0] = 4;
        new prim array[1] = 6;
        new prim array[2] = 2;
        new prim array[3] = 0;
        new prim array[4] = 1;
        new prim array[5] = 0;
        new prim array[6] = 0;
        1[7] = new prim array;
        new prim array[0] = 2;
        new prim array[1] = 6;
        new prim array[2] = 7;
        new prim array[3] = 3;
        new prim array[4] = 0;
        new prim array[5] = 1;
        new prim array[6] = 0;
        2[7] = new prim array;
        new prim array[0] = 4;
        new prim array[1] = 0;
        new prim array[2] = 1;
        new prim array[3] = 5;
        new prim array[4] = 0;
        new prim array[5] = 1;
        new prim array[6] = 0;
        3[7] = new prim array;
        new prim array[0] = 4;
        new prim array[1] = 5;
        new prim array[2] = 7;
        new prim array[3] = 6;
        new prim array[4] = 0;
        new prim array[5] = 0;
        new prim array[6] = 1;
        4[7] = new prim array;
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = 2;
        new prim array[3] = 3;
        new prim array[4] = 0;
        new prim array[5] = 0;
        new prim array[6] = 1;
        5[7] = new prim array;
        dusk/toys/ToyRenderer.FACES = new array;
        return;
    }
}
