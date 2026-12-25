// === dusk/light/Pipelines   (dusk/light/Pipelines.class)
final class Pipelines extends java/lang/Object {
    static final RenderPipeline RADIANCE_MASK;
    static final RenderPipeline RADIANCE_SEED;
    static final RenderPipeline RADIANCE_FLOOD;
    static final RenderPipeline RADIANCE_REFINE;
    static final RenderPipeline RADIANCE;
    
    private static /*vararg*/ RenderPipeline radiance(String s, String[] stringArr) {
            // stack=3 locals=7 len=74
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        o2 = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Wave.id([lambda: makeConcatWithConstants(s)])).withVertexShader(dusk/Wave.id('core/radiance_rect')).withFragmentShader(dusk/Wave.id([lambda: makeConcatWithConstants(s)])).withUniform('SoberRadiance', net/minecraft/class_10789.field_60031).withUniform('SoberRadianceSlots', net/minecraft/class_10789.field_60031);
        o3 = stringArr;
        i4 = o3.length;
        i5 = 0;
          L65:
        if (i5 >= i4) goto L91;
        o6 = o3[i5];
        o2.withSampler(o6);
        i5 += 1;
        goto L65;
          L91:
        if (s.equals('radiance_flood') == 0) goto L110;
        o2.withUniform('RadianceStep', net/minecraft/class_10789.field_60031);
          L110:
        if (s.equals('radiance') == 0) goto L130;
        o2.withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
        goto L135;
          L130:
        o2.withoutBlend();
          L135:
        return o2.withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(net/minecraft/class_290.field_60033, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379).build();
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=80
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/light/Pipelines.RADIANCE_MASK = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Wave.id('pipeline/radiance_mask')).withVertexShader(dusk/Wave.id('core/radiance_mask')).withFragmentShader(dusk/Wave.id('core/radiance_mask')).withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withSampler('Sampler0').withoutBlend().withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthBias(-1.0, -10.0).withCull(0).withVertexFormat(net/minecraft/class_290.field_1585, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382).build();
        /* new java/lang/String[] */
        new array[0] = 'MaskSampler';
        dusk/light/Pipelines.RADIANCE_SEED = dusk/light/Pipelines.radiance(1, new array);
        /* new java/lang/String[] */
        new array[0] = 'FloodSampler';
        dusk/light/Pipelines.RADIANCE_FLOOD = dusk/light/Pipelines.radiance(1, new array);
        /* new java/lang/String[] */
        new array[0] = 'MaskSampler';
        new array[1] = 'FloodSampler';
        dusk/light/Pipelines.RADIANCE_REFINE = dusk/light/Pipelines.radiance(2, new array);
        /* new java/lang/String[] */
        new array[0] = 'MaskSampler';
        new array[1] = 'FieldSampler';
        dusk/light/Pipelines.RADIANCE = dusk/light/Pipelines.radiance(2, new array);
        return;
    }
}
