// === dusk/wave/f   (dusk/wave/f.class)
final class f extends java/lang/Object {
    private static final int UBO_SIZE;
    private static final int TEXELS;
    private static final int GROUND_BYTES;
    private static final RenderPipeline PIPELINE;
    private static final RenderPipeline PIPELINE_MASKED;
    private static GpuBuffer uniforms;
    private static ByteBuffer staging;
    private static ByteBuffer groundBytes;
    private static GpuTexture ground;
    private static GpuTextureView groundView;
    private static GpuTexture scene;
    private static GpuTextureView sceneView;
    private static int sceneWidth;
    private static int sceneHeight;
    private static final boolean[] motion;
    private static final Vector4f corner;
    private static final float[] rect;
    private static boolean timing;
    private static GpuQuery pendingQuery;
    private static double timingMillis;
    private static int timingFrames;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static RenderPipeline pipeline(String s, boolean boolean) {
            // stack=3 locals=3 len=47
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        o2 = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Wave.id([lambda: makeConcatWithConstants(s)])).withVertexShader(dusk/Wave.id('core/shockwave')).withFragmentShader(dusk/Wave.id('core/shockwave')).withUniform('Fog', net/minecraft/class_10789.field_60031).withUniform('SoberShockwave', net/minecraft/class_10789.field_60031).withSampler('DepthSampler').withSampler('SceneSampler').withSampler('GroundSampler');
        if (boolean == 0) goto L83;
        o2.withShaderDefine('MASKED').withSampler('HandMaskSampler');
          L83:
        return o2.withoutBlend().withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
    }
    
    static void setTiming(boolean boolean) {
            // stack=2 locals=1 len=7
        dusk/wave/f.timing = boolean;
        dusk/wave/f.timingMillis = 0.0;
        dusk/wave/f.timingFrames = 0;
        return;
    }
    
    static void draw(class_310 class_310) {
            // stack=10 locals=18 len=300
        o1 = class_310.method_1522();
        o2 = o1.method_71639();
        o3 = o1.method_30277();
        o4 = o1.method_71640();
        if (o2 == null) goto L40;
        if (o3 == null) goto L40;
        if (o4 == null) goto L40;
        if (dusk/wave/i.fog != null) goto L41;
          L40:
        return;
          L41:
        o5 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (o5.precompilePipeline(dusk/wave/f.PIPELINE).isValid() != 0) goto L65;
        return;
          L65:
        if (dusk/wave/f.rectangle() != 0) goto L72;
        return;
          L72:
        dusk/wave/f.ensure(o5, o1.field_1482, o1.field_1481);
        o6 = o5.createCommandEncoder();
        dusk/wave/f.pack();
        o6.writeToTexture(dusk/wave/f.ground, dusk/wave/f.groundBytes.clear(), net/minecraft/class_1011$class_1012.field_4997, 0, 0, 0, 0, 192, 64);
        o6.copyTextureToTexture(o3, dusk/wave/f.scene, 0, 0, 0, 0, 0, o1.field_1482, o1.field_1481);
        if (dusk/wave/i.shaders == 0) goto L159;
        goto L160;
          L159:
          L160:
        o7 = null;
        if (o7 == null) goto L191;
        if (o5.precompilePipeline(dusk/wave/f.PIPELINE_MASKED).isValid() == 0) goto L191;
        goto L194;
          L191:
          L194:
        o8 = dusk/wave/f.PIPELINE;
        o9 = dusk/Wave.SHOCKWAVE;
        o10 = dusk/Wave$Palette.resolve(((java/lang/String) o9.palette.get()), o9.color.argb());
        o11 = com/mojang/blaze3d/buffers/Std140Builder.intoBuffer(dusk/wave/f.staging.clear()).putMat4f(dusk/wave/i.viewProj).putMat4f(dusk/wave/i.inverse).putVec4((float) o1.field_1482, (float) o1.field_1481, o9.glow.floatValue(), 0.0f).putVec4((float) (double) dusk/wave/i.originX - dusk/wave/i.camX, (float) (double) dusk/wave/i.originZ - dusk/wave/i.camZ, (float) (double) dusk/wave/i.baseY - dusk/wave/i.camY, 64.0).putVec4(dusk/wave/i.highest + 0.009999999776482582, dusk/wave/i.deepest + 0.009999999776482582, dusk/wave/i.focal * (float) o1.field_1481 * 0.5, 0.0f).putVec4(dusk/wave/f.channel(o10.first, 16), dusk/wave/f.channel(o10.first, 8), dusk/wave/f.channel(o10.first, 0), 0.0f).putVec4(dusk/wave/f.channel(o10.second, 16), dusk/wave/f.channel(o10.second, 8), dusk/wave/f.channel(o10.second, 0), 0.0f).putVec4(dusk/wave/f.channel(o10.accent, 16), dusk/wave/f.channel(o10.accent, 8), dusk/wave/f.channel(o10.accent, 0), 0.0f).putVec4(dusk/wave/f.rect[0], dusk/wave/f.rect[1], dusk/wave/f.rect[2], dusk/wave/f.rect[3]);
        o6.writeToBuffer(dusk/wave/f.uniforms.slice(), o11.get());
        o12 = com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST);
        if (dusk/wave/f.timing == 0) goto L499;
        goto L500;
          L499:
          L500:
        o13 = null;
        o14 = o6.createRenderPass([lambda: get()], o2, java/util/OptionalInt.empty());
        o14.setPipeline(o8);
        com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms(o14);
        o14.setUniform('Fog', dusk/wave/i.fog);
        o14.setUniform('SoberShockwave', dusk/wave/f.uniforms);
        o14.bindTexture('DepthSampler', o4, o12);
        o14.bindTexture('SceneSampler', dusk/wave/f.sceneView, o12);
        o14.bindTexture('GroundSampler', dusk/wave/f.groundView, o12);
        if (o8 != dusk/wave/f.PIPELINE_MASKED) goto L620;
        o14.bindTexture('HandMaskSampler', o7, o12);
          L620:
        o14.draw(0, 6);
        if (o14 == null) goto L674;
        o14.close();
        goto L674;
        o15 = dusk/wave/f.beginTiming(o6);
        if (o14 == null) goto L671;
        o14.close();
        goto L671;
        o16 = dusk/wave/f.PIPELINE_MASKED;
        o15.addSuppressed(o16);
          L671:
        throw o15;
          L674:
        if (o13 == null) goto L720;
        o6.timerQueryEnd(o13);
        dusk/wave/f.pendingQuery = o13;
        goto L720;
        o17 = null;
        if (o13 == null) goto L717;
        o6.timerQueryEnd(o13);
        dusk/wave/f.pendingQuery = o13;
          L717:
        throw o17;
          L720:
        return;
    }
    
    private static void pack() {
            // stack=10 locals=16 len=304
        i0 = 64;
        o1 = dusk/wave/f.groundBytes;
        org/lwjgl/system/MemoryUtil.memSet(org/lwjgl/system/MemoryUtil.memAddress0(o1), 0, 49152);
        i2 = dusk/wave/i.boxX0;
        i3 = dusk/wave/i.boxX1;
        i4 = dusk/wave/i.boxZ0;
        i5 = dusk/wave/i.boxZ1;
        i6 = i4;
          L40:
        if (i6 > i5) goto L129;
        i7 = i2;
          L50:
        if (i7 > i3) goto L123;
        i8 = i6 * i0 + i7;
        if (java/lang/Float.isNaN(dusk/wave/i.tops[i8]) != 0) goto L115;
        if (Float.compare(java/lang/Math.abs(dusk/wave/i.sinks[i8]), 0.0007999999797903001) > 0) goto L111;
        if (Float.compare(dusk/wave/i.shines[i8], 0.004000000189989805) <= 0) goto L115;
          L111:
        goto L116;
          L115:
          L116:
        i8[1] = 0;
        i7 += 1;
        goto L50;
          L123:
        i6 += 1;
        goto L40;
          L129:
        i6 = i4;
          L133:
        if (i6 > i5) goto L556;
        i7 = i2;
          L143:
        if (i7 > i3) goto L550;
        i8 = i6 * i0 + i7;
        f9 = dusk/wave/i.tops[i8];
        if (java/lang/Float.isNaN(f9) == 0) goto L177;
        goto L544;
          L177:
        if (dusk/wave/f.moves(i7, i6, 1, i2, i3, i4, i5) == 0) goto L198;
        goto L199;
          L198:
          L199:
        i10 = 0;
        if (i10 == 1) goto L224;
        if (dusk/wave/f.moves(i7, i6, 2, i2, i3, i4, i5) == 0) goto L228;
          L224:
        goto L229;
          L228:
          L229:
        i11 = 0;
        i12 = java/lang/Math.clamp((long) java/lang/Math.round(f9 - (float) dusk/wave/i.baseY * 256.0) + 8192, 1, 16383);
        f13 = dusk/wave/i.sinks[i8];
        i14 = java/lang/Math.clamp((long) java/lang/Math.round(f13 * 16384.0) + 32768, 0, 65535);
        i15 = i6 * i0 + i7 * 3 * 4;
        o1.put(i15, (byte) i12 >> 6);
        o1.put(i15 + 1, (byte) i12 & 63 << 2 | i10 | i11);
        o1.put(i15 + 2, (byte) i14 >> 8);
        o1.put(i15 + 3, (byte) i14);
        o1.put(i15 + 4, (byte) java/lang/Math.round(java/lang/Math.clamp(dusk/wave/i.shines[i8], 0.0f, 1.0f) * 255.0));
        o1.put(i15 + 5, (byte) java/lang/Math.round(dusk/wave/i.hues[i8] * 255.0));
        o1.put(i15 + 7, 1);
        o1.put(i15 + 8, dusk/wave/f.edge(f9, f13, i7 - 1, i6, i2, i3, i4, i5));
        o1.put(i15 + 9, dusk/wave/f.edge(f9, f13, i7 + 1, i6, i2, i3, i4, i5));
        o1.put(i15 + 10, dusk/wave/f.edge(f9, f13, i7, i6 - 1, i2, i3, i4, i5));
        o1.put(i15 + 11, dusk/wave/f.edge(f9, f13, i7, i6 + 1, i2, i3, i4, i5));
          L544:
        i7 += 1;
        goto L143;
          L550:
        i6 += 1;
        goto L133;
          L556:
        return;
    }
    
    private static byte edge(float float, float float2, int int, int int2, int int3, int int4, int int5, int int6) {
            // stack=4 locals=14 len=75
        f8 = float;
        f9 = 0.0f;
        if (int < int3) goto L66;
        if (int > int4) goto L66;
        if (int2 < int5) goto L66;
        if (int2 > int6) goto L66;
        i10 = int2 * 64 + int;
        if (java/lang/Float.isNaN(dusk/wave/i.tops[i10]) != 0) goto L66;
        f8 = dusk/wave/i.tops[i10];
        f9 = dusk/wave/i.sinks[i10];
          L66:
        i10 = f8 - f9 - float - float2;
        f11 = float2 - f9;
        f12 = java/lang/Math.max(java/lang/Math.min(i10, f11), 0.0f);
        f13 = java/lang/Math.max(java/lang/Math.min((-i10), (-f11)), 0.0f);
        return (byte) java/lang/Math.clamp((long) java/lang/Math.round(f12 - f13 * 512.0) + 128, 0, 255);
    }
    
    private static boolean moves(int int, int int2, int int3, int int4, int int5, int int6, int int7) {
            // stack=3 locals=10 len=44
        i7 = 64;
        i8 = java/lang/Math.max(int2 - int3, int6);
          L14:
        if (i8 > java/lang/Math.min(int2 + int3, int7)) goto L78;
        i9 = java/lang/Math.max(int - int3, int4);
          L36:
        if (i9 > java/lang/Math.min(int + int3, int5)) goto L72;
        if (dusk/wave/f.motion[i8 * i7 + i9] == 0) goto L66;
        return 1;
          L66:
        i9 += 1;
        goto L36;
          L72:
        i8 += 1;
        goto L14;
          L78:
        return 0;
    }
    
    private static boolean rectangle() {
            // stack=5 locals=17 len=237
        f0 = 3.4028234663852886e+38;
        f1 = -3.4028234663852886e+38;
        i2 = 64;
        i3 = dusk/wave/i.boxZ0;
          L15:
        if (i3 > dusk/wave/i.boxZ1) goto L81;
        i4 = dusk/wave/i.boxX0;
          L27:
        if (i4 > dusk/wave/i.boxX1) goto L75;
        f5 = dusk/wave/i.tops[i3 * i2 + i4];
        if (java/lang/Float.isNaN(f5) != 0) goto L69;
        f0 = java/lang/Math.min(f0, f5);
        f1 = java/lang/Math.max(f1, f5);
          L69:
        i4 += 1;
        goto L27;
          L75:
        i3 += 1;
        goto L15;
          L81:
        if (Float.compare(f0, f1) <= 0) goto L89;
        return 0;
          L89:
        i3 = (float) (double) dusk/wave/i.originX + dusk/wave/i.boxX0 - dusk/wave/i.camX;
        i4 = (float) (double) dusk/wave/i.originX + dusk/wave/i.boxX1 + 1 - dusk/wave/i.camX;
        f5 = (float) (double) dusk/wave/i.originZ + dusk/wave/i.boxZ0 - dusk/wave/i.camZ;
        f6 = (float) (double) dusk/wave/i.originZ + dusk/wave/i.boxZ1 + 1 - dusk/wave/i.camZ;
        f7 = (float) (double) f0 - dusk/wave/i.deepest - 0.05000000074505806 - dusk/wave/i.camY;
        f8 = (float) (double) f1 + dusk/wave/i.highest + 0.05000000074505806 - dusk/wave/i.camY;
        f9 = 3.4028234663852886e+38;
        f10 = 3.4028234663852886e+38;
        f11 = -3.4028234663852886e+38;
        f12 = -3.4028234663852886e+38;
        i13 = 0;
        i14 = 0;
          L212:
        if (i14 >= 8) goto L369;
        if (i14 & 1 != 0) goto L233;
        goto L235;
          L233:
          L235:
        if (i14 & 2 != 0) goto L247;
        goto L249;
          L247:
          L249:
        if (i14 & 4 != 0) goto L261;
        goto L263;
          L261:
          L263:
        f7.set(f8, f5, f6, 1.0f);
        dusk/wave/i.viewProj.transform(dusk/wave/f.corner);
        if (Float.compare(dusk/wave/f.corner.w, 0.05000000074505806) >= 0) goto L297;
        i13 = 1;
        goto L369;
          L297:
        f15 = dusk/wave/f.corner.x / dusk/wave/f.corner.w;
        f16 = dusk/wave/f.corner.y / dusk/wave/f.corner.w;
        f9 = java/lang/Math.min(f9, f15);
        f10 = java/lang/Math.min(f10, f16);
        f11 = java/lang/Math.max(f11, f15);
        f12 = java/lang/Math.max(f12, f16);
        i14 += 1;
        goto L212;
          L369:
        if (i13 == 0) goto L388;
        f10 = -1.0;
        f9 = -1.0;
        f12 = 1.0f;
        f11 = 1.0f;
          L388:
        dusk/wave/f.rect[0] = java/lang/Math.max(f9, -1.0);
        dusk/wave/f.rect[1] = java/lang/Math.max(f10, -1.0);
        dusk/wave/f.rect[2] = java/lang/Math.min(f11, 1.0f);
        dusk/wave/f.rect[3] = java/lang/Math.min(f12, 1.0f);
        if (Float.compare(dusk/wave/f.rect[0], dusk/wave/f.rect[2]) >= 0) goto L468;
        if (Float.compare(dusk/wave/f.rect[1], dusk/wave/f.rect[3]) >= 0) goto L468;
        goto L469;
          L468:
          L469:
        return 0;
    }
    
    private static void ensure(GpuDevice gpuDevice, int int, int int2) {
            // stack=8 locals=3 len=62
        if (dusk/wave/f.uniforms != null) goto L80;
        dusk/wave/f.uniforms = gpuDevice.createBuffer([lambda: get()], 136, 240);
        dusk/wave/f.staging = org/lwjgl/system/MemoryUtil.memAlloc(240);
        dusk/wave/f.groundBytes = org/lwjgl/system/MemoryUtil.memAlloc(49152);
        dusk/wave/f.ground = gpuDevice.createTexture([lambda: get()], 5, com/mojang/blaze3d/textures/TextureFormat.RGBA8, 192, 64, 1, 1);
        dusk/wave/f.groundView = gpuDevice.createTextureView(dusk/wave/f.ground);
          L80:
        if (dusk/wave/f.scene == null) goto L101;
        if (dusk/wave/f.sceneWidth != int) goto L101;
        if (dusk/wave/f.sceneHeight != int2) goto L101;
        return;
          L101:
        if (dusk/wave/f.scene == null) goto L119;
        dusk/wave/f.sceneView.close();
        dusk/wave/f.scene.close();
          L119:
        dusk/wave/f.scene = gpuDevice.createTexture([lambda: get()], 5, com/mojang/blaze3d/textures/TextureFormat.RGBA8, int, int2, 1, 1);
        dusk/wave/f.sceneView = gpuDevice.createTextureView(dusk/wave/f.scene);
        dusk/wave/f.sceneWidth = int;
        dusk/wave/f.sceneHeight = int2;
        return;
    }
    
    private static float channel(int int, int int2) {
            // stack=2 locals=2 len=9
        return (float) int >>> int2 & 255 / 255.0;
    }
    
    private static GpuQuery beginTiming(CommandEncoder commandEncoder) {
            // stack=11 locals=2 len=55
        if (dusk/wave/f.pendingQuery == null) goto L124;
        o1 = dusk/wave/f.pendingQuery.getValue();
        if (o1.isEmpty() == 0) goto L24;
        return null;
          L24:
        dusk/wave/f.pendingQuery.close();
        dusk/wave/f.pendingQuery = null;
        dusk/wave/f.timingMillis = dusk/wave/f.timingMillis + (double) o1.getAsLong() / 1000000.0;
        dusk/wave/f.timingFrames = dusk/wave/f.timingFrames + 1;
        if (dusk/wave/f.timingFrames + 1 != 240) goto L124;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(dusk/wave/f.timingMillis / (double) dusk/wave/f.timingFrames);
        'Sober shockwave: {} ms GPU per frame ({} waves)'.info(java/util/Locale.ROOT, java/lang/String.format('%.3f', 1, new array), java/lang/Integer.valueOf(dusk/wave/i.waves.size()));
        dusk/wave/f.timingMillis = 0.0;
        dusk/wave/f.timingFrames = 0;
          L124:
        return commandEncoder.timerQueryBegin();
    }
    
    private static /*syn*/ String lambda$ensure$3() {
            // stack=1 locals=0 len=2
        return 'Sober shockwave scene';
    }
    
    private static /*syn*/ String lambda$ensure$2() {
            // stack=1 locals=0 len=2
        return 'Sober shockwave ground';
    }
    
    private static /*syn*/ String lambda$ensure$1() {
            // stack=1 locals=0 len=2
        return 'Sober shockwave';
    }
    
    private static /*syn*/ String lambda$draw$0() {
            // stack=1 locals=0 len=2
        return 'Sober shockwave';
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=19
        dusk/wave/f.PIPELINE = dusk/wave/f.pipeline('shockwave', 0);
        dusk/wave/f.PIPELINE_MASKED = dusk/wave/f.pipeline('shockwave_masked', 1);
        dusk/wave/f.motion = new prim array;
        new org/joml/Vector4f();
        dusk/wave/f.corner = new org/joml/Vector4f();
        dusk/wave/f.rect = new prim array;
        return;
    }
}
