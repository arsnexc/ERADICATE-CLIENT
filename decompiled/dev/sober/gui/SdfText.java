// === dev/sober/gui/SdfText   (dev/sober/gui/SdfText.class)
final class SdfText extends java/lang/Object {
    private static final RenderPipeline PIPELINE;
    private static final class_2960 ATLAS;
    private static final GuiBatch BATCH;
    private static final int[] ADVANCES;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean supports(String s) {
            // stack=2 locals=1 len=5
        return s.codePoints().allMatch([lambda: test()]);
    }
    
    static int width(String s) {
            // stack=4 locals=4 len=32
        i1 = 0;
        i2 = 0;
          L4:
        if (i2 >= s.length()) goto L52;
        i3 = s.charAt(i2);
        if (i3 < 32) goto L42;
        if (i3 >= 127) goto L42;
        goto L44;
          L42:
          L44:
        i1 = dev/sober/gui/SdfText.ADVANCES[i3 - 32] + 6;
        i2 += 1;
        goto L4;
          L52:
        return i1;
    }
    
    static void draw(class_332 class_332, String s, int int, int int2, int int3) {
            // stack=10 locals=12 len=97
        if (int3 >>> 24 == 0) goto L177;
        o5 = dev/sober/gui/SdfText.BATCH.reset();
        i6 = int;
        i7 = 0;
          L22:
        if (i7 >= s.length()) goto L163;
        i8 = s.charAt(i7);
        if (i8 < 32) goto L154;
        if (i8 >= 127) goto L154;
        i9 = i8 - 32;
        if (i8 == 32) goto L140;
        f10 = (float) i9 % 16 * 96.0;
        f11 = (float) i9 / 16 * 96.0;
        o5.quad(i6 - 1, int2 - 5, i6 + 15, int2 + 11, f10 + 0.0f / 1536.0, f11 + 0.0f / 576.0, f10 + 96.0 / 1536.0, f11 + 96.0 / 576.0);
          L140:
        i6 = i6 + dev/sober/gui/SdfText.ADVANCES[i9];
        goto L157;
          L154:
        i6 += 6;
          L157:
        i7 += 1;
        goto L22;
          L163:
        o5.submitTextured(class_332, dev/sober/gui/SdfText.PIPELINE, dev/sober/gui/SdfText.ATLAS, int3);
          L177:
        return;
    }
    
    private static /*syn*/ boolean lambda$supports$0(int int) {
            // stack=2 locals=1 len=10
        if (int < 32) goto L16;
        if (int >= 127) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=423
        /* new com/mojang/blaze3d/pipeline/RenderPipeline$Snippet[] */
        dev/sober/gui/SdfText.PIPELINE = com/mojang/blaze3d/pipeline/RenderPipeline.builder(new array).withLocation(net/minecraft/class_2960.method_60655('sober', 'sdf_text')).withVertexShader(net/minecraft/class_2960.method_60656('core/position_tex_color')).withFragmentShader(net/minecraft/class_2960.method_60655('sober', 'sdf_text')).withUniform('DynamicTransforms', net/minecraft/class_10789.field_60031).withUniform('Projection', net/minecraft/class_10789.field_60031).withSampler('Sampler0').withBlend(com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT).withDepthTestFunction(com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST).withVertexFormat(net/minecraft/class_290.field_1575, com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382).build();
        dev/sober/gui/SdfText.ATLAS = net/minecraft/class_2960.method_60655('sober', 'textures/font/xuong_regular_sdf.png');
        new dev/sober/gui/GuiBatch();
        dev/sober/gui/SdfText.BATCH = new dev/sober/gui/GuiBatch();
        new prim array[0] = 2;
        new prim array[1] = 2;
        new prim array[2] = 3;
        new prim array[3] = 7;
        new prim array[4] = 6;
        new prim array[5] = 6;
        new prim array[6] = 7;
        new prim array[7] = 2;
        new prim array[8] = 2;
        new prim array[9] = 2;
        new prim array[10] = 4;
        new prim array[11] = 4;
        new prim array[12] = 2;
        new prim array[13] = 4;
        new prim array[14] = 2;
        new prim array[15] = 3;
        new prim array[16] = 6;
        new prim array[17] = 4;
        new prim array[18] = 6;
        new prim array[19] = 5;
        new prim array[20] = 6;
        new prim array[21] = 5;
        new prim array[22] = 6;
        new prim array[23] = 5;
        new prim array[24] = 6;
        new prim array[25] = 6;
        new prim array[26] = 2;
        new prim array[27] = 2;
        new prim array[28] = 4;
        new prim array[29] = 4;
        new prim array[30] = 4;
        new prim array[31] = 5;
        new prim array[32] = 8;
        new prim array[33] = 6;
        new prim array[34] = 6;
        new prim array[35] = 6;
        new prim array[36] = 6;
        new prim array[37] = 6;
        new prim array[38] = 5;
        new prim array[39] = 6;
        new prim array[40] = 6;
        new prim array[41] = 2;
        new prim array[42] = 5;
        new prim array[43] = 6;
        new prim array[44] = 4;
        new prim array[45] = 7;
        new prim array[46] = 6;
        new prim array[47] = 6;
        new prim array[48] = 6;
        new prim array[49] = 6;
        new prim array[50] = 5;
        new prim array[51] = 6;
        new prim array[52] = 5;
        new prim array[53] = 6;
        new prim array[54] = 6;
        new prim array[55] = 9;
        new prim array[56] = 6;
        new prim array[57] = 5;
        new prim array[58] = 6;
        new prim array[59] = 2;
        new prim array[60] = 3;
        new prim array[61] = 2;
        new prim array[62] = 6;
        new prim array[63] = 4;
        new prim array[64] = 4;
        new prim array[65] = 6;
        new prim array[66] = 6;
        new prim array[67] = 6;
        new prim array[68] = 6;
        new prim array[69] = 6;
        new prim array[70] = 5;
        new prim array[71] = 6;
        new prim array[72] = 6;
        new prim array[73] = 2;
        new prim array[74] = 5;
        new prim array[75] = 6;
        new prim array[76] = 4;
        new prim array[77] = 7;
        new prim array[78] = 6;
        new prim array[79] = 6;
        new prim array[80] = 6;
        new prim array[81] = 6;
        new prim array[82] = 5;
        new prim array[83] = 6;
        new prim array[84] = 5;
        new prim array[85] = 6;
        new prim array[86] = 6;
        new prim array[87] = 9;
        new prim array[88] = 6;
        new prim array[89] = 5;
        new prim array[90] = 6;
        new prim array[91] = 3;
        new prim array[92] = 2;
        new prim array[93] = 3;
        new prim array[94] = 5;
        dev/sober/gui/SdfText.ADVANCES = new prim array;
        return;
    }
}
