// === dusk/air/t   (dusk/air/t.class)
final class t extends java/lang/Object {
    private static final RenderPipeline PIPELINE;
    private static final Matrix4f inverse;
    private static GpuBuffer uniforms;
    private static ByteBuffer staging;
    private static long lastNanos;
    private static float time;
    private static float rain;
    private static float snow;
    private static float fire;
    private static float storm;
    private static class_638 level;
    private static String error;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void capture(Matrix4f mat, Matrix4f mat2) {
            // stack=2 locals=2 len=8
        dusk/air/t.inverse.set(mat2).mul(mat).invert();
        return;
    }
    
    static void addPass(class_9909 class_9909, class_9960 class_9960, GpuBufferSlice gpuBufferSlice) {
            // stack=5 locals=12 len=185
        if (0 != 0) goto L8;
        if (0 == 0) goto L9;
          L8:
        return;
          L9:
        o3 = net/minecraft/class_310.method_1551();
        l4 = java/lang/System.nanoTime();
        // lcmp dusk/air/t.lastNanos <=> 0L
        if (cmp != 0) goto L30;
        goto L45;
          L30:
          L45:
        f6 = java/lang/Math.min(0.10000000149011612, (float) l4 - dusk/air/t.lastNanos * 9.999999717180685e-10);
        dusk/air/t.lastNanos = l4;
        if (dusk/air/t.level == o3.field_1687) goto L85;
        dusk/air/t.storm = 0.0f;
        dusk/air/t.fire = 0.0f;
        dusk/air/t.snow = 0.0f;
        dusk/air/t.rain = 0.0f;
        dusk/air/t.level = o3.field_1687;
          L85:
        if (dusk/air/t.level != null) goto L92;
        return;
          L92:
        if (o3.method_1493() == 0) goto L102;
        f6 = 0.0f;
          L102:
        dusk/air/t.time = dusk/air/t.time + f6;
        o7 = dusk/Atmosphere.WEATHER;
        if (o7.enabled() == 0) goto L144;
        if (o3.field_1773.method_19418().method_19334() != net/minecraft/class_5636.field_27888) goto L144;
        goto L145;
          L144:
          L145:
        i8 = 0;
        f9 = 1.0f - (float) java/lang/Math.exp((double) (-f6) * 1.6);
        if (i8 == 0) goto L188;
        if (o7.mode.is('Rain') == 0) goto L188;
        goto L189;
          L188:
          L189:
        dusk/air/t.rain = 1 + (float) 0 - dusk/air/t.rain * f9;
        if (i8 == 0) goto L226;
        if (o7.mode.is('Snow') == 0) goto L226;
        goto L227;
          L226:
          L227:
        dusk/air/t.snow = 1 + (float) 0 - dusk/air/t.snow * f9;
        if (i8 == 0) goto L264;
        if (o7.mode.is('Fire') == 0) goto L264;
        goto L265;
          L264:
          L265:
        dusk/air/t.fire = 1 + (float) 0 - dusk/air/t.fire * f9;
        if (i8 == 0) goto L313;
        if (o7.mode.is('Rain') == 0) goto L313;
        if (o7.storm.enabled() == 0) goto L313;
        goto L314;
          L313:
          L314:
        dusk/air/t.storm = 1 + (float) 0 - dusk/air/t.storm * f9;
        if (Double.compare((double) dusk/air/t.rain + dusk/air/t.snow + dusk/air/t.fire, 0.001) >= 0) goto L346;
        return;
          L346:
        o10 = class_9909.method_61911('soberair_weather_atmosphere');
        class_9960.field_53091 = o10.method_61933(class_9960.field_53091);
        o11 = class_9960.field_53091;
        o10.method_61929([lambda: run(o11, o3, o7, gpuBufferSlice)]);
        return;
    }
    
    static String lastError() {
            // stack=1 locals=0 len=2
        return dusk/air/t.error;
    }
    
    static float storminess() {
            // stack=3 locals=0 len=6
        return dusk/air/t.storm * 1.0f - 0.0f;
    }
    
    static boolean hideVanillaClouds() {
            // stack=2 locals=0 len=10
        if (Float.compare(dusk/air/t.storminess(), 0.019999999552965164) <= 0) goto L19;
        if (dusk/air/t.error != null) goto L19;
        goto L20;
          L19:
          L20:
        return 0;
    }
    
    static void close() {
            // stack=2 locals=0 len=25
        if (dusk/air/t.uniforms == null) goto L16;
        dusk/air/t.uniforms.close();
        dusk/air/t.uniforms = null;
          L16:
        if (dusk/air/t.staging == null) goto L32;
        org/lwjgl/system/MemoryUtil.memFree(dusk/air/t.staging);
        dusk/air/t.staging = null;
          L32:
        dusk/air/t.level = null;
        dusk/air/t.storm = 0.0f;
        dusk/air/t.fire = 0.0f;
        dusk/air/t.snow = 0.0f;
        dusk/air/t.rain = 0.0f;
        dusk/air/t.lastNanos = 0L;
        return;
    }
    
    private static /*syn*/ void lambda$addPass$2(class_9925 class_9925, class_310 class_310, Atmosphere atmosphere, GpuBufferSlice gpuBufferSlice) {
            // stack=7 locals=14 len=168
        o4 = ((net/minecraft/class_276) class_9925.get());
        o5 = o4.method_71639();
        o6 = o4.method_71640();
        if (o5 == null) goto L35;
        if (o6 != null) goto L36;
          L35:
        return;
          L36:
        o7 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (o7.precompilePipeline(dusk/air/t.PIPELINE).isValid() != 0) goto L66;
        dusk/air/t.error = 'Atmosphere shader compilation failed';
        return;
          L66:
        if (dusk/air/t.uniforms != null) goto L102;
        dusk/air/t.uniforms = o7.createBuffer([lambda: get()], 136, 128);
        dusk/air/t.staging = org/lwjgl/system/MemoryUtil.memAlloc(128);
          L102:
        o8 = class_310.field_1773.method_19418().method_71156();
        o9 = com/mojang/blaze3d/buffers/Std140Builder.intoBuffer(dusk/air/t.staging.clear()).putMat4f(dusk/air/t.inverse).putVec4((float) o5.getWidth(0), (float) o5.getHeight(0), dusk/air/t.time, dusk/air/u.flash()).putVec4(dusk/air/t.rain, dusk/air/t.snow, dusk/air/t.fire, dusk/air/t.storm).putVec4((float) o8.field_1352 % 4096.0, (float) o8.field_1351, (float) o8.field_1350 % 4096.0, java/lang/Math.max(196.0, (float) o8.field_1351 + 45.0)).putVec4(java/lang/Math.max(0.18000000715255737, 1.0f - (float) dusk/air/t.level.method_8594() / 15.0), atmosphere.intensity.floatValue(), 0.0f, 0.0f).get();
        o10 = o7.createCommandEncoder();
        o10.writeToBuffer(dusk/air/t.uniforms.slice(), o9);
        o11 = o10.createRenderPass([lambda: get()], o5, java/util/OptionalInt.empty());
        o11.setPipeline(dusk/air/t.PIPELINE);
        o11.setUniform('Fog', gpuBufferSlice);
        o11.setUniform('WeatherAtmosphere', dusk/air/t.uniforms);
        o11.bindTexture('DepthSampler', o6, com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.NEAREST));
        o11.draw(0, 3);
        if (o11 == null) goto L399;
        o11.close();
        goto L399;
        o12 = <stack-empty>;
        if (o11 == null) goto L396;
        o11.close();
        goto L396;
        o13 = <stack-empty>;
        o12.addSuppressed(o13);
          L396:
        throw o12;
          L399:
        goto L439;
        o4 = <stack-empty>;
        if (o4.toString().equals(dusk/air/t.error) != 0) goto L431;
        dusk/Atmosphere.LOGGER.error('Weather atmosphere rendering failed', o4);
          L431:
        dusk/air/t.error = o4.toString();
          L439:
        return;
    }
    
    private static /*syn*/ String lambda$addPass$1() {
            // stack=1 locals=0 len=2
        return 'Sober weather atmosphere';
    }
    
    private static /*syn*/ String lambda$addPass$0() {
            // stack=1 locals=0 len=2
        return 'Sober weather sky';
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=38
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/t.PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/air')).withVertexShader(dusk/Atmosphere.id('core/weather_atmosphere')).withFragmentShader(dusk/Atmosphere.id('core/weather_atmosphere')).withUniform('Fog', net/minecraft/class_10789.field_60031).withUniform('WeatherAtmosphere', net/minecraft/class_10789.field_60031).withSampler('DepthSampler').withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA).withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
        new org/joml/Matrix4f();
        dusk/air/t.inverse = new org/joml/Matrix4f();
        return;
    }
}
