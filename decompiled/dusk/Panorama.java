// === dusk/Panorama   (dusk/Panorama.class)
final class Panorama extends java/lang/Object {
    static final int X;
    static final int Y;
    static final int N;
    static GpuBuffer mesh;
    static GpuBuffer quad;
    static final class_2960[] ids;
    static final Map textures;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static String[] labels() {
            // stack=4 locals=0 len=43
        /* new java/lang/String[] */
        new array[0] = 'Winter Veil';
        new array[1] = 'Andromeda';
        new array[2] = 'Solar Parade';
        new array[3] = 'Aurora Fjord';
        new array[4] = 'Peach Sorbet';
        new array[5] = 'Blood Eclipse';
        new array[6] = 'Jade Tempest';
        new array[7] = 'Sakura Moon';
        new array[8] = 'Ocean of Stars';
        new array[9] = 'Golden Hour';
        return new array;
    }
    
    static int count(int int) {
            // stack=2 locals=1 len=7
        if (int != 1) goto L10;
        goto L11;
          L10:
          L11:
        return 3;
    }
    
    static int decode(int int, int int2) {
            // stack=3 locals=2 len=11
        if (int2 != 1) goto L15;
        goto L16;
          L15:
          L16:
        return int;
    }
    
    static int encode(int int, int int2) {
            // stack=2 locals=2 len=9
        if (int2 != 1) goto L11;
        goto L12;
          L11:
          L12:
        return int;
    }
    
    static boolean active() {
            // stack=1 locals=0 len=8
        if (dusk/gifts/PackLoot.mode(dusk/Dusk.mode(1)) < 0) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    static void release() {
            // stack=1 locals=0 len=13
        if (dusk/Panorama.mesh == null) goto L16;
        dusk/Panorama.mesh.close();
        dusk/Panorama.mesh = null;
          L16:
        if (dusk/Panorama.quad == null) goto L32;
        dusk/Panorama.quad.close();
        dusk/Panorama.quad = null;
          L32:
        return;
    }
    
    static void point(class_287 class_287, int int, int int2) {
            // stack=7 locals=9 len=56
        d3 = (double) int * 2.0 / 128.0 - 1.0 * 3.141592653589793;
        d5 = 0.5 - (double) int2 / 64.0 * 3.141592653589793;
        d7 = 32.0 * java/lang/Math.cos(d5);
        class_287.method_22912((float) d7 * java/lang/Math.sin(d3), (float) 32.0 * java/lang/Math.sin(d5), (float) (-d7) * java/lang/Math.cos(d3)).method_22913((float) int / 128.0, (float) int2 / 64.0).method_39415(1);
        return;
    }
    
    static GpuBuffer build() {
            // stack=5 locals=6 len=97
        o0 = net/minecraft/class_290.field_1575;
        o1 = net/minecraft/class_9799.method_72201(32768 * o0.getVertexSize());
        new net/minecraft/class_287(o1, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, o0);
        o2 = new net/minecraft/class_287(o1, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, o0);
        i3 = 0;
          L30:
        if (i3 >= 64) goto L95;
        i4 = 0;
          L39:
        if (i4 >= 128) goto L89;
        dusk/Panorama.point(o2, i4, i3);
        dusk/Panorama.point(o2, i4, i3 + 1);
        dusk/Panorama.point(o2, i4 + 1, i3 + 1);
        dusk/Panorama.point(o2, i4 + 1, i3);
        i4 += 1;
        goto L39;
          L89:
        i3 += 1;
        goto L30;
          L95:
        i3 = o2.method_60800();
        i4 = com/mojang/blaze3d/systems/RenderSystem.getDevice().createBuffer([lambda: get()], 40, i3.method_60818());
        if (i3 == null) goto L129;
        i3.close();
          L129:
        if (o1 == null) goto L137;
        o1.close();
          L137:
        return i4;
        i4 = <stack-empty>;
        if (i3 == null) goto L162;
        i3.close();
        goto L162;
        o5 = <stack-empty>;
        i4.addSuppressed(o5);
          L162:
        throw i4;
        o2 = <stack-empty>;
        if (o1 == null) goto L183;
        o1.close();
        goto L183;
        i3 = <stack-empty>;
        o2.addSuppressed(i3);
          L183:
        throw o2;
    }
    
    static GpuBuffer sprite() {
            // stack=5 locals=6 len=103
        o0 = net/minecraft/class_290.field_1575;
        o1 = net/minecraft/class_9799.method_72201(4 * o0.getVertexSize());
        new net/minecraft/class_287(o1, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, o0);
        o2 = new net/minecraft/class_287(o1, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, o0);
        o2.method_22912(-1.0, 1.0f, 0.0f).method_22913(0.0f, 0.0f).method_39415(1);
        o2.method_22912(-1.0, -1.0, 0.0f).method_22913(0.0f, 1.0f).method_39415(1);
        o2.method_22912(1.0f, -1.0, 0.0f).method_22913(1.0f, 1.0f).method_39415(1);
        o2.method_22912(1.0f, 1.0f, 0.0f).method_22913(1.0f, 0.0f).method_39415(1);
        o3 = o2.method_60800();
        o4 = com/mojang/blaze3d/systems/RenderSystem.getDevice().createBuffer([lambda: get()], 40, o3.method_60818());
        if (o3 == null) goto L149;
        o3.close();
          L149:
        if (o1 == null) goto L157;
        o1.close();
          L157:
        return o4;
        o4 = <stack-empty>;
        if (o3 == null) goto L182;
        o3.close();
        goto L182;
        o5 = <stack-empty>;
        o4.addSuppressed(o5);
          L182:
        throw o4;
        o2 = <stack-empty>;
        if (o1 == null) goto L203;
        o1.close();
        goto L203;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L203:
        throw o2;
    }
    
    static void layer(String s, Matrix4f mat, float float, boolean boolean) {
            // stack=8 locals=15 len=115
        if (Float.compare(float, 0.004999999888241291) >= 0) goto L8;
        return;
          L8:
        o4 = ((net/minecraft/class_2960) dusk/Panorama.textures.computeIfAbsent(s, [lambda: apply()]));
        o5 = net/minecraft/class_310.method_1551();
        o6 = o5.method_1522();
        o7 = o5.method_1531().method_4619(o4);
        o8 = com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer(com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382);
        if (boolean == 0) goto L68;
        goto L70;
          L68:
          L70:
        i9 = 49152;
        o10 = o8.method_68274(i9);
        new org/joml/Vector4f(dusk/SkyMotion.light(), dusk/SkyMotion.light(), dusk/SkyMotion.light(), float);
        new org/joml/Vector3f();
        new org/joml/Matrix4f();
        o11 = com/mojang/blaze3d/systems/RenderSystem.getDynamicUniforms().method_71106(mat, new org/joml/Vector4f(dusk/SkyMotion.light(), dusk/SkyMotion.light(), dusk/SkyMotion.light(), float), new org/joml/Vector3f(), new org/joml/Matrix4f());
        o12 = com/mojang/blaze3d/systems/RenderSystem.getDevice().createCommandEncoder().createRenderPass([lambda: get()], o6.method_71639(), java/util/OptionalInt.empty(), o6.method_71640(), java/util/OptionalDouble.empty());
        o12.setPipeline(net/minecraft/class_10799.field_56875);
        com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms(o12);
        o12.setUniform('DynamicTransforms', o11);
        o12.bindTexture('Sampler0', o7.method_71659(), o7.method_75484());
        if (boolean == 0) goto L217;
        goto L220;
          L217:
          L220:
        0.setVertexBuffer(dusk/Panorama.quad, dusk/Panorama.mesh);
        o12.setIndexBuffer(o10, o8.method_31924());
        o12.drawIndexed(0, 0, i9, 1);
        if (o12 == null) goto L295;
        o12.close();
        goto L295;
        o13 = o12;
        if (o12 == null) goto L292;
        o12.close();
        goto L292;
        o14 = 6;
        o13.addSuppressed(o14);
          L292:
        throw o13;
          L295:
        return;
    }
    
    static Matrix4f view() {
            // stack=3 locals=0 len=5
        new org/joml/Matrix4f(com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix());
        return new org/joml/Matrix4f(com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix());
    }
    
    static void planet(String s, double double, double double2, double double3) {
            // stack=5 locals=8 len=27
        f7 = (float) 80.0 * java/lang/Math.tan(double3);
        dusk/Panorama.layer(s, dusk/Panorama.view().rotateY((float) (-double)).rotateX((float) double2).translate(0.0f, 0.0f, -20.0).scale(f7, f7, 1.0f), 1.0f, 1);
        return;
    }
    
    static void meteor(double double, int int) {
            // stack=9 locals=13 len=110
        d3 = double + (double) int * 1.47 + 0.28;
        d5 = java/lang/Math.floor(d3 / 4.4);
        d7 = d3 - d5 * 4.4 / 1.18;
        if (Double.compare(d7, 1.0) < 0) goto L45;
        return;
          L45:
        d9 = (double) int * 2.094395 + d5 * 2.4 + 0.15 * java/lang/Math.sin(7.0 * d5 + (double) int);
        f11 = (float) java/lang/Math.min(1.0, java/lang/Math.min(d7 * 6.0, 1.0 - d7 * 3.0));
        o12 = dusk/Panorama.view().rotateY((float) (-d9)).rotateX((float) 0.51 + 0.16 * java/lang/Math.sin(d5 * 11.0 + (double) int)).rotateZ((float) 0.28 + 0.15 * java/lang/Math.cos((double) int + d5)).rotateY((float) d7 - 0.5 * 1.17).translate(0.0f, 0.0f, -18.0).scale(3.5, 0.4375, 1.0f);
        dusk/Panorama.layer('meteor', o12, f11, 1);
        return;
    }
    
    static void render() {
            // stack=11 locals=7 len=262
        i0 = dusk/gifts/PackLoot.mode(dusk/Dusk.mode(1)) + 3;
        if (i0 < 3) goto L21;
        if (i0 <= 12) goto L22;
          L21:
        return;
          L22:
        if (dusk/Panorama.mesh != null) goto L34;
        dusk/Panorama.mesh = dusk/Panorama.build();
          L34:
        if (dusk/Panorama.quad != null) goto L46;
        dusk/Panorama.quad = dusk/Panorama.sprite();
          L46:
        d1 = dusk/SkyMotion.tick(java/lang/System.nanoTime());
        i3 = i0 - 3;
        if (i3 == 1) goto L73;
        if (i3 == 2) goto L73;
        if (i3 != 8) goto L77;
          L73:
        goto L78;
          L77:
          L78:
        i4 = 0;
        if (i3 == 4) goto L91;
        if (i3 != 9) goto L95;
          L91:
        goto L96;
          L95:
          L96:
        i5 = 0;
        if (i4 == 0) goto L122;
        goto L125;
          L122:
          L125:
        dusk/Panorama.layer(dusk/Panorama.view(), d1.rotateY((float) 0.0024 * 0.011), 1.0f, 0);
        dusk/Panorama.layer(dusk/gifts/PackLoot.veil(), dusk/gifts/PackLoot.drift(dusk/Panorama.view()), dusk/gifts/PackLoot.shimmer(), 0);
        if (i5 != 0) goto L197;
        if (i4 == 0) goto L180;
        goto L193;
          L180:
        if (i3 != 0) goto L190;
        goto L193;
          L190:
          L193:
        dusk/Panorama.layer(1.0f, 0.7400000095367432, 0.4099999964237213, 0);
          L197:
        if (i3 != 2) goto L362;
        dusk/Panorama.planet('sun', -1.83 + d1 * 0.002, 0.39, 0.19);
        dusk/Panorama.planet('ice', 1.65 + d1 * 0.004, 0.52 + 0.065 * java/lang/Math.sin(d1 * 0.03), 0.24);
        dusk/Panorama.planet('saturn', 0.28 + d1 * 0.006, 0.34 + 0.044 * java/lang/Math.sin(d1 * 0.04), 0.156);
        dusk/Panorama.planet('azure', -0.38 + d1 * 0.011, 0.26 + 0.056 * java/lang/Math.sin(d1 * 0.06), 0.086);
        dusk/Panorama.planet('mars', -0.69 + d1 * 0.018, 0.48 + 0.067 * java/lang/Math.sin(d1 * 0.078), 0.037);
        goto L479;
          L362:
        if (i3 != 5) goto L391;
        dusk/Panorama.planet('eclipse', 0.28 - d1 * 0.002, 0.34, 0.175);
        goto L479;
          L391:
        if (i4 != 0) goto L479;
        if (i3 == 3) goto L479;
        if (i3 == 6) goto L479;
        if (i3 != 9) goto L434;
        goto L448;
          L434:
        if (i3 != 4) goto L445;
        goto L448;
          L445:
          L448:
        if (i3 != 7) goto L473;
        goto L476;
          L473:
          L476:
        dusk/Panorama.planet(0.22, 0.35 + 0.03 * java/lang/Math.sin(0.025 * d1), 0.15, 0.092);
          L479:
        if (i4 != 0) goto L527;
        if (i5 == 0) goto L510;
        goto L523;
          L510:
        if (i3 != 0) goto L520;
        goto L523;
          L520:
          L523:
        dusk/Panorama.layer(0.33000001311302185, 0.3499999940395355, 0.17000000178813934, 0);
          L527:
        if (i5 != 0) goto L571;
        if (dusk/SkyMotion.meteors == 0) goto L571;
        if (dusk/SkyMotion.enabled == 0) goto L571;
        if (dusk/SkyMotion.speed <= 0) goto L571;
        i6 = 0;
          L553:
        if (i6 >= 3) goto L571;
        dusk/Panorama.meteor(d1, i6);
        i6 += 1;
        goto L553;
          L571:
        return;
    }
    
    private static /*syn*/ String lambda$layer$3() {
            // stack=1 locals=0 len=2
        return 'Sober sky layer';
    }
    
    private static /*syn*/ class_2960 lambda$layer$2(String s) {
            // stack=2 locals=1 len=5
        return net/minecraft/class_2960.method_60655('dusk', [lambda: makeConcatWithConstants(s)]);
    }
    
    private static /*syn*/ String lambda$sprite$1() {
            // stack=1 locals=0 len=2
        return 'Sky disk';
    }
    
    private static /*syn*/ String lambda$build$0() {
            // stack=1 locals=0 len=2
        return 'Sober sky';
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=8
        /* new net/minecraft/class_2960[] */
        dusk/Panorama.ids = new array;
        new java/util/HashMap();
        dusk/Panorama.textures = new java/util/HashMap();
        return;
    }
}
