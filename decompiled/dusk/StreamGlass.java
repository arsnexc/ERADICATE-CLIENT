// === dusk/StreamGlass   (dusk/StreamGlass.class)
final class StreamGlass extends java/lang/Object {
    private class_6367 copy;
    private boolean failed;
    private RenderPipeline pipe;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void release() {
            // stack=2 locals=1 len=10
        if (this.copy == null) goto L19;
        this.copy.method_1238();
        this.copy = null;
          L19:
        return;
    }
    
     void capture(boolean boolean) {
            // stack=10 locals=4 len=123
        if (boolean == 0) goto L11;
        if (this.failed == 0) goto L16;
          L11:
        this.release();
        return;
          L16:
        if (this.pipe != null) goto L112;
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        0.pipe = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sobercord', 'liquid')).withVertexShader('core/position_tex_color').withFragmentShader(net/minecraft/class_2960.method_60655('sobercord', 'core/liquid')).withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withSampler('Sampler0').withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(0).withCull(0).withVertexFormat(net/minecraft/class_290.field_1575, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382).build();
          L112:
        o2 = com/mojang/blaze3d/systems/RenderSystem.getDevice();
        if (o2.precompilePipeline(this.pipe).isValid() != 0) goto L144;
        new java/lang/IllegalStateException('Glass compilation failed');
        throw new java/lang/IllegalStateException('Glass compilation failed');
          L144:
        o3 = net/minecraft/class_310.method_1551().method_1522();
        if (this.copy != null) goto L183;
        new net/minecraft/class_6367('Spotify glass', o3.field_1482, o3.field_1481, 0);
        this.copy = new net/minecraft/class_6367('Spotify glass', o3.field_1482, o3.field_1481, 0);
        goto L226;
          L183:
        if (this.copy.field_1482 != o3.field_1482) goto L211;
        if (this.copy.field_1481 == o3.field_1481) goto L226;
          L211:
        this.copy.method_1234(o3.field_1482, o3.field_1481);
          L226:
        o2.createCommandEncoder().copyTextureToTexture(o3.method_30277(), this.copy.method_30277(), 0, 0, 0, 0, 0, o3.field_1482, o3.field_1481);
        goto L278;
        o2 = this;
        this.failed = 1;
        this.release();
        o2.printStackTrace();
          L278:
        return;
    }
    
     int draw(class_332 class_332, int int, int int2, int int3, int int4) {
            // stack=15 locals=6 len=47
        if (this.copy == null) goto L12;
        if (int4 != 0) goto L15;
          L12:
        return int4;
          L15:
        ((dusk/cord/input/GlassAccess) class_332).sober$glass(this.pipe, this.copy.method_71639(), com/mojang/blaze3d/systems/RenderSystem.getSamplerCache().method_75294(com/mojang/blaze3d/textures/FilterMode.LINEAR), 0, int, int2, int + int3, 0.0f, 1.0f, 0.0f, 1.0f, int4 << 24 | int2 << 16 | int3 << 8 | 255);
        return java/lang/Math.round((float) int4 * 0.6399999856948853);
    }
}
