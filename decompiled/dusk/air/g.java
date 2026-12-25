// === dusk/air/g   (dusk/air/g.class)
final class g extends java/lang/Object {
    private static final int UBO_SIZE;
    private static final int DOME_W;
    private static final int DOME_H;
    private static final RenderPipeline PIPELINE;
    private static final RenderPipeline SKY;
    private static final RenderPipeline PIPELINE_MASKED;
    private static final RenderPipeline SKY_MASKED;
    private static final l MAP;
    private static final Matrix4f viewProj;
    private static final Matrix4f inverse;
    private static float focal;
    private static boolean afterLevel;
    private static GpuBufferSlice waitingFog;
    private static class_243 waitingAt;
    private static class_638 lastLevel;
    private static long lastNanos;
    private static float time;
    private static float frameTime;
    private static float rain;
    private static float snow;
    private static float fire;
    private static int drawn;
    private static final float[] zenith;
    private static final float[] horizon;
    private static final float[] sunColor;
    private static float sunX;
    private static float sunY;
    private static float sunZ;
    private static float sunStrength;
    private static float daylight;
    private static GpuBuffer uniforms;
    private static ByteBuffer staging;
    private static GpuTexture scene;
    private static GpuTextureView sceneView;
    private static final GpuTexture[] domes;
    private static final GpuTextureView[] domeViews;
    private static int dome;
    private static boolean domeFresh;
    private static String error;
    private static boolean frozen;
    private static int debug;
    private static boolean timing;
    private static GpuQuery pendingQuery;
    private static double timingMillis;
    private static int timingFrames;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void capture(Matrix4fc matrix4fc, Matrix4fc matrix4fc2) {
            // stack=2 locals=3 len=32
        if (0 == 0) goto L5;
        return;
          L5:
        dusk/air/g.viewProj.set(matrix4fc2).mul(matrix4fc);
        dusk/air/g.viewProj.invert(dusk/air/g.inverse);
        dusk/air/g.focal = matrix4fc2.m11();
        dusk/air/g.afterLevel = 0;
        dusk/air/g.waitingAt = null;
        o2 = dusk/Atmosphere.WEATHER;
        if (dusk/air/g.afterLevel == 0) goto L71;
        if (o2.enabled() == 0) goto L71;
        if (o2.ground.enabled() == 0) goto L71;
          L71:
        return;
    }
    
    static void renderAfterLevel() {
            // stack=4 locals=2 len=20
        o0 = dusk/air/g.waitingAt;
        o1 = dusk/air/g.waitingFog;
        dusk/air/g.waitingAt = null;
        if (o0 == null) goto L24;
        if (o1 == null) goto L24;
        if (0 == 0) goto L25;
          L24:
        return;
          L25:
        dusk/air/g.draw(net/minecraft/class_310.method_1551().method_1522(), o1, o0, null);
        return;
    }
    
    static void addPass(class_9909 class_9909, class_9960 class_9960, GpuBufferSlice gpuBufferSlice) {
            // stack=6 locals=16 len=235
        if (0 == 0) goto L5;
        return;
          L5:
        o3 = net/minecraft/class_310.method_1551();
        l4 = java/lang/System.nanoTime();
        // lcmp dusk/air/g.lastNanos <=> 0L
        if (cmp == 0) goto L35;
        // lcmp l4 - dusk/air/g.lastNanos <=> 500000000
        if (cmp <= 0) goto L39;
          L35:
        goto L54;
          L39:
          L54:
        f6 = java/lang/Math.min(0.10000000149011612, (float) l4 - dusk/air/g.lastNanos * 9.999999717180685e-10);
        dusk/air/g.lastNanos = l4;
        if (o3.method_1493() == 0) goto L71;
        f6 = 0.0f;
          L71:
        if (Float.compare(f6, 0.0f) <= 0) goto L83;
        dusk/air/g.frameTime = f6;
          L83:
        o7 = o3.field_1687;
        if (dusk/air/g.lastLevel == o7) goto L124;
        dusk/air/g.MAP.clear();
        dusk/air/g.fire = 0.0f;
        dusk/air/g.snow = 0.0f;
        dusk/air/g.rain = 0.0f;
        dusk/air/g.domeFresh = 1;
        dusk/air/g.lastLevel = o7;
          L124:
        if (dusk/air/g.frozen != 0) goto L139;
        dusk/air/g.time = dusk/air/g.time + f6;
          L139:
        o8 = dusk/Atmosphere.WEATHER;
        if (o7 == null) goto L172;
        if (o8.enabled() == 0) goto L172;
        if (o8.ground.enabled() == 0) goto L172;
        goto L173;
          L172:
          L173:
        i9 = 0;
        f10 = o8.coverage.floatValue();
        f11 = java/lang/Math.max(0.15000000596046448, o8.intensity.floatValue());
        if (i9 == 0) goto L225;
        if (o8.mode.is('Rain') == 0) goto L225;
        goto L226;
          L225:
          L226:
        if (i9 == 0) goto L241;
        goto L243;
          L241:
          L243:
        dusk/air/g.rain = dusk/air/g.ease(0.0f, f6, 0.44999998807907104 * f11, 1.600000023841858);
        if (i9 == 0) goto L275;
        if (o8.mode.is('Snow') == 0) goto L275;
        goto L276;
          L275:
          L276:
        if (i9 == 0) goto L304;
        if (o8.mode.is('Snow') == 0) goto L304;
        goto L307;
          L304:
          L307:
        dusk/air/g.snow = dusk/air/g.ease(0.0f, f6, 0.15000000596046448 * f11, 1.7999999523162842);
        if (i9 == 0) goto L340;
        if (o8.mode.is('Fire') == 0) goto L340;
        goto L341;
          L340:
          L341:
        if (i9 == 0) goto L357;
        goto L360;
          L357:
          L360:
        dusk/air/g.fire = dusk/air/g.ease(0.0f, f6, 0.6000000238418579 * f11, 3.0);
        dusk/air/g.drawn = 0;
        if (o7 == null) goto L393;
        if (Float.compare(dusk/air/g.rain + dusk/air/g.snow + dusk/air/g.fire, 0.0020000000949949026) >= 0) goto L409;
          L393:
        if (dusk/air/g.MAP.knownColumns() <= 0) goto L408;
        dusk/air/g.MAP.clear();
          L408:
        return;
          L409:
        o12 = o3.field_1773.method_19418();
        o13 = o12.method_71156();
        dusk/air/g.MAP.scan(o7, net/minecraft/class_3532.method_15357(o13.field_1352) >> 4, net/minecraft/class_3532.method_15357(o13.field_1350) >> 4, o3.field_1690.method_38521(), f6);
        if (o12.method_19334() == net/minecraft/class_5636.field_27888) goto L474;
        return;
          L474:
        dusk/air/g.light(o7, o12);
        if (dusk/air/g.afterLevel == 0) goto L497;
        dusk/air/g.waitingAt = o13;
        dusk/air/g.waitingFog = gpuBufferSlice;
        return;
          L497:
        o14 = class_9909.method_61911('soberair_weather_surfaces');
        class_9960.field_53091 = o14.method_61933(class_9960.field_53091);
        o15 = class_9960.field_53091;
        o14.method_61929([lambda: run(o15, gpuBufferSlice, o13)]);
        return;
    }
    
    private static void light(class_638 class_638, class_4184 class_4184) {
            // stack=5 locals=12 len=276
        f2 = class_4184.method_55437();
        f3 = dusk/air/t.storminess();
        f4 = dusk/air/g.zenith[0] * 0.2125999927520752 + dusk/air/g.zenith[1] * 0.7152000069618225 + dusk/air/g.zenith[2] * 0.0722000002861023;
        dusk/air/g.rgb(((java/lang/Integer) class_4184.method_75756().method_75689(net/minecraft/class_12206.field_63742, f2)).intValue(), dusk/air/g.horizon);
        if (class_638.method_8597().comp_642() != 0) goto L94;
        java/lang/System.arraycopy(dusk/air/g.horizon, 0, dusk/air/g.zenith, 0, 3);
        dusk/air/g.daylight = 0.0f;
        dusk/air/g.sunStrength = 0.0f;
        return;
          L94:
        dusk/air/g.rgb(((java/lang/Integer) class_4184.method_75756().method_75689(net/minecraft/class_12206.field_63746, f2)).intValue(), dusk/air/g.zenith);
        f5 = 0.30000001192092896 * dusk/air/g.zenith[0] + dusk/air/g.zenith[1] + dusk/air/g.zenith[2] / 3.0 + 0.03999999910593033;
        f6 = 0.44999998807907104 * dusk/air/g.horizon[0] + dusk/air/g.horizon[1] + dusk/air/g.horizon[2] / 3.0 + 0.03999999910593033;
        i7 = 0;
          L181:
        if (i7 >= 3) goto L229;
        dusk/air/g.zenith[i7] = net/minecraft/class_3532.method_16439(f3, dusk/air/g.zenith[i7], f5);
        dusk/air/g.horizon[i7] = net/minecraft/class_3532.method_16439(f3, dusk/air/g.horizon[i7], f6);
        i7 += 1;
        goto L181;
          L229:
        i7 = dusk/air/g.zenith[0] * 0.2125999927520752 + dusk/air/g.zenith[1] * 0.7152000069618225 + dusk/air/g.zenith[2] * 0.0722000002861023;
        if (Float.compare(java/lang/Math.abs(i7 - f4), 0.30000001192092896 * java/lang/Math.max(i7, f4) + 0.009999999776482582) <= 0) goto L291;
        dusk/air/g.domeFresh = 1;
          L291:
        f8 = ((java/lang/Float) class_4184.method_75756().method_75689(net/minecraft/class_12206.field_64340, f2)).floatValue() * 0.01745329238474369;
        dusk/air/g.daylight = net/minecraft/class_3532.method_15363(((java/lang/Float) class_4184.method_75756().method_75689(net/minecraft/class_12206.field_64346, f2)).floatValue(), 0.0f, 1.0f);
        f9 = net/minecraft/class_3532.method_15362((double) f8);
        f10 = 1.0f - f3 * 0.8999999761581421 * 1.0f - class_638.method_8430(f2) * 0.8500000238418579;
        dusk/air/g.sunX = (-net/minecraft/class_3532.method_15374((double) f8));
        dusk/air/g.sunY = f9;
        dusk/air/g.sunZ = 0.0f;
        if (Float.compare(f9, -0.07999999821186066) <= 0) goto L471;
        f11 = 1.0f - net/minecraft/class_3532.method_15363(f9 / 0.3499999940395355, 0.0f, 1.0f);
        dusk/air/g.sunStrength = net/minecraft/class_3532.method_15363(f9 + 0.07999999821186066 / 0.20000000298023224, 0.0f, 1.0f) * f10;
        dusk/air/g.sunColor[0] = 1.0f;
        dusk/air/g.sunColor[1] = 0.9399999976158142 - 0.2199999988079071 * f11;
        dusk/air/g.sunColor[2] = 0.8600000143051147 - 0.4000000059604645 * f11;
        goto L533;
          L471:
        dusk/air/g.sunX = (-dusk/air/g.sunX);
        dusk/air/g.sunY = (-dusk/air/g.sunY);
        dusk/air/g.sunStrength = 0.3499999940395355 * net/minecraft/class_3532.method_15363((-f9) - 0.07999999821186066 / 0.20000000298023224, 0.0f, 1.0f) * f10;
        dusk/air/g.sunColor[0] = 0.7200000286102295;
        dusk/air/g.sunColor[1] = 0.800000011920929;
        dusk/air/g.sunColor[2] = 1.0f;
          L533:
        return;
    }
    
    private static void draw(class_276 class_276, GpuBufferSlice gpuBufferSlice, class_243 class_243, GpuTextureView gpuTextureView) {
            // stack=10 locals=20 len=280
        o4 = class_276.method_71639();
        o5 = class_276.method_71640();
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
        o7 = dusk/air/g.PIPELINE;
        if (gpuTextureView == null) goto L53;
        goto L56;
          L53:
          L56:
        o8 = dusk/air/g.SKY;
        if (o6.precompilePipeline(o7).isValid() == 0) goto L92;
        if (o6.precompilePipeline(o8).isValid() != 0) goto L99;
          L92:
        dusk/air/g.error = 'Surface shader compilation failed';
        return;
          L99:
        i9 = o4.getWidth(0);
        i10 = o4.getHeight(0);
        dusk/air/g.ensure(o6, i9, i10, o4.texture().getFormat());
        o11 = o6.createCommandEncoder();
        dusk/air/g.MAP.upload(o6, o11);
        o12 = dusk/air/g.MAP.view();
        if (o12 != null) goto L165;
        return;
          L165:
        o11.copyTextureToTexture(o4.texture(), dusk/air/g.scene, 0, 0, 0, 0, 0, i9, i10);
        o11.writeToBuffer(dusk/air/g.uniforms.slice(), dusk/air/g.uniforms(i9, i10, class_243));
        o13 = com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST);
        o14 = com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.LINEAR);
        if (dusk/air/g.timing == 0) goto L246;
        goto L247;
          L246:
          L247:
        o15 = null;
        o16 = o11.createRenderPass([lambda: get()], dusk/air/g.domeViews[dusk/air/g.dome ^ 1], java/util/OptionalInt.empty());
        o16.setPipeline(o8);
        o16.setUniform('WeatherSurface', dusk/air/g.uniforms);
        o16.bindTexture('SceneSampler', dusk/air/g.sceneView, o14);
        o16.bindTexture('DepthSampler', o5, o13);
        o16.bindTexture('PreviousSampler', dusk/air/g.domeViews[dusk/air/g.dome], o13);
        if (gpuTextureView == null) goto L362;
        o16.bindTexture('HandMaskSampler', gpuTextureView, o13);
          L362:
        o16.draw(0, 3);
        if (o16 == null) goto L415;
        o16.close();
        goto L415;
        o17 = dusk/air/g.beginTiming(o11);
        if (o16 == null) goto L412;
        o16.close();
        goto L412;
        o18 = dusk/air/g.SKY_MASKED;
        o17.addSuppressed(o18);
          L412:
        throw o17;
          L415:
        dusk/air/g.dome = dusk/air/g.dome ^ 1;
        dusk/air/g.domeFresh = 0;
        o16 = o11.createRenderPass([lambda: get()], o4, java/util/OptionalInt.empty());
        o16.setPipeline(o7);
        o16.setUniform('Fog', gpuBufferSlice);
        o16.setUniform('WeatherSurface', dusk/air/g.uniforms);
        o16.bindTexture('SceneSampler', dusk/air/g.sceneView, o14);
        o16.bindTexture('DepthSampler', o5, o13);
        o16.bindTexture('RainSampler', o12, o13);
        o16.bindTexture('SkySampler', dusk/air/g.domeViews[dusk/air/g.dome], com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75293(com/mojang/blaze3d/textures/AddressMode.REPEAT, com/mojang/blaze3d/textures/AddressMode.CLAMP_TO_EDGE, com/mojang/blaze3d/textures/FilterMode.LINEAR, com/mojang/blaze3d/textures/FilterMode.LINEAR, 0));
        if (gpuTextureView == null) goto L575;
        o16.bindTexture('HandMaskSampler', gpuTextureView, o13);
          L575:
        o16.draw(0, 3);
        if (o16 == null) goto L628;
        o16.close();
        goto L628;
        o17 = dusk/air/g.PIPELINE_MASKED;
        if (o16 == null) goto L625;
        o16.close();
        goto L625;
        o18 = <stack-empty>;
        o17.addSuppressed(o18);
          L625:
        throw o17;
          L628:
        if (o15 == null) goto L674;
        o11.timerQueryEnd(o15);
        dusk/air/g.pendingQuery = o15;
        goto L674;
        o19 = <stack-empty>;
        if (o15 == null) goto L671;
        o11.timerQueryEnd(o15);
        dusk/air/g.pendingQuery = o15;
          L671:
        throw o19;
          L674:
        dusk/air/g.drawn = java/lang/Math.max(1, dusk/air/g.MAP.knownColumns());
        goto L727;
        o4 = <stack-empty>;
        if (o4.toString().equals(dusk/air/g.error) != 0) goto L719;
        dusk/Atmosphere.LOGGER.error('Weather surface rendering failed', o4);
          L719:
        dusk/air/g.error = o4.toString();
          L727:
        return;
    }
    
    private static ByteBuffer uniforms(int int, int int2, class_243 class_243) {
            // stack=7 locals=8 len=156
        o3 = dusk/Atmosphere.WEATHER;
        i4 = net/minecraft/class_3532.method_15357(class_243.field_1352);
        i5 = net/minecraft/class_3532.method_15357(class_243.field_1351);
        i6 = net/minecraft/class_3532.method_15357(class_243.field_1350);
        f7 = dusk/air/g.frameTime;
        if (o3.reflections.enabled() == 0) goto L159;
        goto L160;
          L159:
          L160:
        if (dusk/air/g.domeFresh == 0) goto L302;
        goto L303;
          L302:
          L303:
        return dusk/air/Settling.uniforms(1.0f - (float) java/lang/Math.exp((double) (-f7) * 6.0).putVec4(1.0f - (float) java/lang/Math.exp((double) (-f7) * 0.8), 1.0f, 0.0f, 0.0f).get(), class_243, dusk/air/g.lastLevel);
    }
    
    private static void ensure(GpuDevice gpuDevice, int int, int int2, TextureFormat textureFormat) {
            // stack=10 locals=5 len=76
        if (dusk/air/g.uniforms != null) goto L35;
        dusk/air/g.uniforms = gpuDevice.createBuffer([lambda: get()], 136, 4384);
        dusk/air/g.staging = org/lwjgl/system/MemoryUtil.memAlloc(4384);
          L35:
        if (dusk/air/g.domes[0] != null) goto L108;
        i4 = 0;
          L46:
        if (i4 >= 2) goto L104;
        dusk/air/g.domes[i4] = gpuDevice.createTexture([lambda: get()], 12, com/mojang/blaze3d/textures/TextureFormat.RGBA8, 32, 8, 1, 1);
        dusk/air/g.domeViews[i4] = gpuDevice.createTextureView(dusk/air/g.domes[i4]);
        i4 += 1;
        goto L46;
          L104:
        dusk/air/g.domeFresh = 1;
          L108:
        if (dusk/air/g.scene == null) goto L146;
        if (dusk/air/g.scene.getWidth(0) != int) goto L146;
        if (dusk/air/g.scene.getHeight(0) != int2) goto L146;
        if (dusk/air/g.scene.getFormat() == textureFormat) goto L181;
          L146:
        dusk/air/g.closeScene();
        dusk/air/g.scene = gpuDevice.createTexture([lambda: get()], 5, textureFormat, int, int2, 1, 1);
        dusk/air/g.sceneView = gpuDevice.createTextureView(dusk/air/g.scene);
          L181:
        return;
    }
    
    private static float ease(float float, float float2, float float3, float float4) {
            // stack=5 locals=4 len=16
        return float + float2 - float * 1.0f - (float) java/lang/Math.exp((double) (-float3) * float4);
    }
    
    private static void rgb(int int, float[] floatArr) {
            // stack=4 locals=2 len=32
        floatArr[0] = (float) int >> 16 & 255 / 255.0;
        floatArr[1] = (float) int >> 8 & 255 / 255.0;
        floatArr[2] = (float) int & 255 / 255.0;
        return;
    }
    
    static int surfaceCount() {
            // stack=1 locals=0 len=2
        return dusk/air/g.drawn;
    }
    
    static float wetness() {
            // stack=1 locals=0 len=2
        return dusk/air/g.rain;
    }
    
    static float snowCover() {
            // stack=1 locals=0 len=2
        return dusk/air/g.snow;
    }
    
    static String lastError() {
            // stack=1 locals=0 len=2
        return dusk/air/g.error;
    }
    
    static void dev(String s) {
            // stack=6 locals=4 len=123
        o1 = s.split(';');
        o2 = o1[0];
        i3 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o2.equals('freeze') == 0) goto L117;
        i3 = 0;
        goto L117;
        if (o2.equals('unfreeze') == 0) goto L117;
        i3 = 1;
        goto L117;
        if (o2.equals('debug') == 0) goto L117;
        i3 = 2;
        goto L117;
        if (o2.equals('timing') == 0) goto L117;
        i3 = 3;
          L117:
        switch (i3) {
          // (switch bodies unparsed)
        }
          L148:
        dusk/air/g.frozen = 1;
        if (o1.length <= 1) goto L303;
        dusk/air/g.time = java/lang/Float.parseFloat(o1[1]);
        goto L303;
          L170:
        dusk/air/g.frozen = 0;
        goto L303;
          L177:
        if (o1.length <= 1) goto L192;
        goto L193;
          L192:
          L193:
        dusk/air/g.debug = 0;
        goto L303;
          L199:
        if (o1.length < 2) goto L214;
        if (java/lang/Boolean.parseBoolean(o1[1]) == 0) goto L218;
          L214:
        goto L219;
          L218:
          L219:
        dusk/air/g.timing = 0;
        dusk/air/g.timingMillis = 0.0;
        dusk/air/g.timingFrames = 0;
        goto L303;
          L233:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Float.valueOf(dusk/air/g.rain);
        new array[1] = java/lang/Float.valueOf(dusk/air/g.snow);
        new array[2] = java/lang/Float.valueOf(dusk/air/g.fire);
        new array[3] = java/lang/Integer.valueOf(dusk/air/g.MAP.knownColumns());
        new array[4] = java/lang/Integer.valueOf(dusk/air/g.drawn);
        new array[5] = dusk/air/g.error;
        'Weather ground: rain={} snow={} fire={} columns={} drawn={} error={}'.info(6, new array);
          L303:
        return;
    }
    
    private static GpuQuery beginTiming(CommandEncoder commandEncoder) {
            // stack=11 locals=2 len=55
        if (dusk/air/g.pendingQuery == null) goto L122;
        o1 = dusk/air/g.pendingQuery.getValue();
        if (o1.isEmpty() == 0) goto L24;
        return null;
          L24:
        dusk/air/g.pendingQuery.close();
        dusk/air/g.pendingQuery = null;
        dusk/air/g.timingMillis = dusk/air/g.timingMillis + (double) o1.getAsLong() / 1000000.0;
        dusk/air/g.timingFrames = dusk/air/g.timingFrames + 1;
        if (dusk/air/g.timingFrames + 1 != 240) goto L122;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(dusk/air/g.timingMillis / (double) dusk/air/g.timingFrames);
        'Sober weather ground: {} ms GPU per frame ({} columns)'.info(java/util/Locale.ROOT, java/lang/String.format('%.3f', 1, new array), java/lang/Integer.valueOf(dusk/air/g.MAP.knownColumns()));
        dusk/air/g.timingMillis = 0.0;
        dusk/air/g.timingFrames = 0;
          L122:
        return commandEncoder.timerQueryBegin();
    }
    
    private static void closeScene() {
            // stack=1 locals=0 len=13
        if (dusk/air/g.sceneView == null) goto L16;
        dusk/air/g.sceneView.close();
        dusk/air/g.sceneView = null;
          L16:
        if (dusk/air/g.scene == null) goto L32;
        dusk/air/g.scene.close();
        dusk/air/g.scene = null;
          L32:
        return;
    }
    
    static void close() {
            // stack=3 locals=1 len=65
        dusk/air/g.closeScene();
        i0 = 0;
          L5:
        if (i0 >= 2) goto L60;
        if (dusk/air/g.domeViews[i0] == null) goto L32;
        dusk/air/g.domeViews[i0].close();
        dusk/air/g.domeViews[i0] = null;
          L32:
        if (dusk/air/g.domes[i0] == null) goto L54;
        dusk/air/g.domes[i0].close();
        dusk/air/g.domes[i0] = null;
          L54:
        i0 += 1;
        goto L5;
          L60:
        if (dusk/air/g.uniforms == null) goto L76;
        dusk/air/g.uniforms.close();
        dusk/air/g.uniforms = null;
          L76:
        if (dusk/air/g.staging == null) goto L92;
        org/lwjgl/system/MemoryUtil.memFree(dusk/air/g.staging);
        dusk/air/g.staging = null;
          L92:
        if (dusk/air/g.pendingQuery == null) goto L110;
        dusk/air/g.pendingQuery.close();
        dusk/air/g.pendingQuery = null;
          L110:
        dusk/air/g.MAP.close();
        dusk/air/g.lastLevel = null;
        dusk/air/g.drawn = 0;
        dusk/air/g.fire = 0.0f;
        dusk/air/g.snow = 0.0f;
        dusk/air/g.rain = 0.0f;
        dusk/air/g.lastNanos = 0L;
        return;
    }
    
    private static /*syn*/ String lambda$ensure$5() {
            // stack=1 locals=0 len=2
        return 'Sober weather ground scene';
    }
    
    private static /*syn*/ String lambda$ensure$4() {
            // stack=1 locals=0 len=2
        return 'Sober weather sky dome';
    }
    
    private static /*syn*/ String lambda$ensure$3() {
            // stack=1 locals=0 len=2
        return 'Sober weather ground';
    }
    
    private static /*syn*/ String lambda$draw$2() {
            // stack=1 locals=0 len=2
        return 'Sober weather surfaces';
    }
    
    private static /*syn*/ String lambda$draw$1() {
            // stack=1 locals=0 len=2
        return 'Sober weather sky';
    }
    
    private static /*syn*/ void lambda$addPass$0(class_9925 class_9925, GpuBufferSlice gpuBufferSlice, class_243 class_243) {
            // stack=4 locals=3 len=8
        dusk/air/g.draw(((net/minecraft/class_276) class_9925.get()), gpuBufferSlice, class_243, null);
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=186
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/g.PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/surface')).withVertexShader(dusk/Atmosphere.id('core/weather_surface')).withFragmentShader(dusk/Atmosphere.id('core/weather_surface')).withUniform('Fog', net/minecraft/class_10789.field_60031).withUniform('WeatherSurface', net/minecraft/class_10789.field_60031).withSampler('SceneSampler').withSampler('DepthSampler').withSampler('RainSampler').withSampler('SkySampler').withoutBlend().withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/g.SKY = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/dome')).withVertexShader(dusk/Atmosphere.id('core/weather_surface')).withFragmentShader(dusk/Atmosphere.id('core/weather_sky')).withUniform('WeatherSurface', net/minecraft/class_10789.field_60031).withSampler('SceneSampler').withSampler('DepthSampler').withSampler('PreviousSampler').withoutBlend().withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/g.PIPELINE_MASKED = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/surface_masked')).withVertexShader(dusk/Atmosphere.id('core/weather_surface')).withFragmentShader(dusk/Atmosphere.id('core/weather_surface')).withShaderDefine('MASKED').withUniform('Fog', net/minecraft/class_10789.field_60031).withUniform('WeatherSurface', net/minecraft/class_10789.field_60031).withSampler('SceneSampler').withSampler('DepthSampler').withSampler('RainSampler').withSampler('SkySampler').withSampler('HandMaskSampler').withoutBlend().withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/g.SKY_MASKED = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/dome_masked')).withVertexShader(dusk/Atmosphere.id('core/weather_surface')).withFragmentShader(dusk/Atmosphere.id('core/weather_sky')).withShaderDefine('MASKED').withUniform('WeatherSurface', net/minecraft/class_10789.field_60031).withSampler('SceneSampler').withSampler('DepthSampler').withSampler('PreviousSampler').withSampler('HandMaskSampler').withoutBlend().withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
        new dusk/air/l();
        dusk/air/g.MAP = new dusk/air/l();
        new org/joml/Matrix4f();
        dusk/air/g.viewProj = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dusk/air/g.inverse = new org/joml/Matrix4f();
        dusk/air/g.focal = 1.0f;
        dusk/air/g.frameTime = 0.01666666753590107;
        dusk/air/g.zenith = new prim array;
        dusk/air/g.horizon = new prim array;
        dusk/air/g.sunColor = new prim array;
        dusk/air/g.sunY = 1.0f;
        /* new com/mojang/blaze3d/textures/GpuTexture[] */
        dusk/air/g.domes = new array;
        /* new com/mojang/blaze3d/textures/GpuTextureView[] */
        dusk/air/g.domeViews = new array;
        dusk/air/g.domeFresh = 1;
        return;
    }
}
