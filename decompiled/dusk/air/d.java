// === dusk/air/d   (dusk/air/d.class)
final class d extends java/lang/Object {
    static final RenderPipeline PARTICLES;
    static final RenderPipeline PARTICLES_MASKED;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=83
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/d.PARTICLES = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/drops')).withVertexShader(dusk/Atmosphere.id('core/weather_particles')).withFragmentShader(dusk/Atmosphere.id('core/weather_particles')).withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withUniform('Fog', net/minecraft/class_10789.field_60031).withUniform('SoberWeatherParticles', net/minecraft/class_10789.field_60031).withSampler('DepthSampler').withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA).withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(dusk/air/Format.AMBIENCE, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382).build();
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dusk/air/d.PARTICLES_MASKED = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(dusk/Atmosphere.id('pipeline/drops_masked')).withVertexShader(dusk/Atmosphere.id('core/weather_particles')).withFragmentShader(dusk/Atmosphere.id('core/weather_particles')).withShaderDefine('MASKED').withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withUniform('Fog', net/minecraft/class_10789.field_60031).withUniform('SoberWeatherParticles', net/minecraft/class_10789.field_60031).withSampler('DepthSampler').withSampler('HandMaskSampler').withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA).withDepthWrite(0).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withCull(0).withVertexFormat(dusk/air/Format.AMBIENCE, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382).build();
        return;
    }
}
