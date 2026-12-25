// === dusk/cord/Gfx   (dusk/cord/Gfx.class)
final class Gfx extends java/lang/Object {
    static final RenderPipeline GLOW;
    static final RenderPipeline GLOW_NO_DEPTH;
    static final RenderPipeline BLEND;
    static final RenderPipeline BLEND_NO_DEPTH;
    private static final Matrix4f IDENTITY;
    private static final Vector4f WHITE;
    private static final Vector3f ZERO;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static RenderPipeline pipeline(String s, BlendFunction blendFunction, boolean boolean) {
            // stack=3 locals=4 len=37
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        o3 = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sobercord', [lambda: makeConcatWithConstants(s)])).withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withVertexShader('core/position_color').withFragmentShader('core/position_color').withBlend(blendFunction).withDepthWrite(0).withCull(0).withVertexFormat(net/minecraft/class_290.field_1576, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382);
        if (boolean != 0) goto L81;
        o3 = o3.withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST);
          L81:
        return o3.build();
    }
    
    static class_287 begin() {
            // stack=3 locals=0 len=5
        return net/minecraft/class_289.method_1348().method_60827(com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382, net/minecraft/class_290.field_1576);
    }
    
    static void draw(RenderPipeline renderPipeline, class_287 class_287) {
            // stack=3 locals=2 len=5
        dusk/cord/Gfx.draw(renderPipeline, class_287, com/mojang/blaze3d/systems/RenderSystem.getModelViewMatrix());
        return;
    }
    
    static void draw(RenderPipeline renderPipeline, class_287 class_287, Matrix4fc matrix4fc) {
            // stack=6 locals=14 len=107
        o3 = class_287.method_60794();
        if (o3 != null) goto L10;
        return;
          L10:
        o4 = com/mojang/blaze3d/systems/RenderSystem.getDynamicUniforms().method_71106(matrix4fc, dusk/cord/Gfx.WHITE, dusk/cord/Gfx.ZERO, dusk/cord/Gfx.IDENTITY);
        o5 = o3;
        o6 = renderPipeline.getVertexFormat().uploadImmediateVertexBuffer(o3.method_60818());
        o7 = com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer(o3.method_60822().comp_752());
        i8 = o3.method_60822().comp_751();
        o9 = o7.method_68274(i8);
        o10 = net/minecraft/class_310.method_1551().method_1522();
        o11 = com/mojang/blaze3d/systems/RenderSystem.getDevice().createCommandEncoder().createRenderPass([lambda: get()], o10.method_71639(), java/util/OptionalInt.empty(), o10.method_71640(), java/util/OptionalDouble.empty());
        o11.setPipeline(renderPipeline);
        com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms(o11);
        o11.setUniform('DynamicTransforms', o4);
        o11.setVertexBuffer(0, o6);
        o11.setIndexBuffer(o9, o7.method_31924());
        o11.drawIndexed(0, 0, i8, 1);
        if (o11 == null) goto L222;
        o11.close();
        goto L222;
        o12 = <stack-empty>;
        if (o11 == null) goto L219;
        o11.close();
        goto L219;
        o13 = <stack-empty>;
        o12.addSuppressed(o13);
          L219:
        throw o12;
          L222:
        if (o5 == null) goto L262;
        o5.close();
        goto L262;
        o6 = <stack-empty>;
        if (o5 == null) goto L259;
        o5.close();
        goto L259;
        o7 = <stack-empty>;
        o6.addSuppressed(o7);
          L259:
        throw o6;
          L262:
        return;
    }
    
    static void quad(class_287 class_287, float float, float float2, float float3, int int, float float4, float float5, float float6, int int2, float float7, float float8, float float9, int int3, float float10, float float11, float float12, int int4) {
            // stack=4 locals=17 len=33
        class_287.method_22912(float, float2, float3).method_39415(int);
        class_287.method_22912(float4, float5, float6).method_39415(int2);
        class_287.method_22912(float7, float8, float9).method_39415(int3);
        class_287.method_22912(float10, float11, float12).method_39415(int4);
        return;
    }
    
    static void billboard(class_287 class_287, float float, float float2, float float3, float float4, float float5, float float6, float float7, float float8, float float9, int int) {
            // stack=5 locals=11 len=81
        class_287.method_22912(float + float4 + float7, float2 + float5 + float8, float3 + float6 + float9).method_39415(int);
        class_287.method_22912(float - float4 + float7, float2 - float5 + float8, float3 - float6 + float9).method_39415(int);
        class_287.method_22912(float - float4 - float7, float2 - float5 - float8, float3 - float6 - float9).method_39415(int);
        class_287.method_22912(float + float4 - float7, float2 + float5 - float8, float3 + float6 - float9).method_39415(int);
        return;
    }
    
    static void softDisc(class_287 class_287, float float, float float2, float float3, float float4, float float5, float float6, float float7, float float8, float float9, int int, int int2) {
            // stack=6 locals=22 len=126
        i12 = dusk/cord/Colors.withAlpha(int, 0);
        i13 = 0;
          L11:
        if (i13 >= int2) goto L216;
        d14 = 6.283185307179586 * (double) i13 / (double) int2;
        d16 = 6.283185307179586 * (double) i13 + 1 / (double) int2;
        f18 = (float) java/lang/Math.cos(d14);
        f19 = (float) java/lang/Math.sin(d14);
        f20 = (float) java/lang/Math.cos(d16);
        f21 = (float) java/lang/Math.sin(d16);
        class_287.method_22912(float, float2, float3).method_39415(int);
        class_287.method_22912(float, float2, float3).method_39415(int);
        class_287.method_22912(float + float4 * f18 + float7 * f19, float2 + float5 * f18 + float8 * f19, float3 + float6 * f18 + float9 * f19).method_39415(i12);
        class_287.method_22912(float + float4 * f20 + float7 * f21, float2 + float5 * f20 + float8 * f21, float3 + float6 * f20 + float9 * f21).method_39415(i12);
        i13 += 1;
        goto L11;
          L216:
        return;
    }
    
    private static /*syn*/ String lambda$draw$0() {
            // stack=1 locals=0 len=2
        return 'myclient immediate draw';
    }
    
    static void <clinit>() {
            // stack=6 locals=0 len=37
        dusk/cord/Gfx.GLOW = dusk/cord/Gfx.pipeline('glow', com/mojang/blaze3d/pipeline/BlendFunction.LIGHTNING, 1);
        dusk/cord/Gfx.GLOW_NO_DEPTH = dusk/cord/Gfx.pipeline('glow_no_depth', com/mojang/blaze3d/pipeline/BlendFunction.LIGHTNING, 0);
        dusk/cord/Gfx.BLEND = dusk/cord/Gfx.pipeline('blend', com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT, 1);
        dusk/cord/Gfx.BLEND_NO_DEPTH = dusk/cord/Gfx.pipeline('blend_no_depth', com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT, 0);
        new org/joml/Matrix4f();
        dusk/cord/Gfx.IDENTITY = new org/joml/Matrix4f();
        new org/joml/Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        dusk/cord/Gfx.WHITE = new org/joml/Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        new org/joml/Vector3f();
        dusk/cord/Gfx.ZERO = new org/joml/Vector3f();
        return;
    }
}
