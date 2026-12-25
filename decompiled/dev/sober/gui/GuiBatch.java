// === dev/sober/gui/GuiBatch   (dev/sober/gui/GuiBatch.class)
final class GuiBatch extends java/lang/Object {
    private int[] xy;
    private float[] uv;
    private int[] colors;
    private boolean tinted;
    private int count;
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
     void <init>() {
            // stack=2 locals=1 len=15
        super();
        64.xy = new prim array;
        64.uv = new prim array;
        16.colors = new prim array;
        return;
    }
    
     GuiBatch reset() {
            // stack=4 locals=1 len=20
        this.count = 0;
        this.tinted = 0;
        2147483647.minY = 2147483647;
        this.minX = this;
        -2147483648.maxY = -2147483648;
        this.maxX = this;
        return this;
    }
    
     void fill(int int, int int2, int int3, int int4) {
            // stack=9 locals=5 len=19
        this.quad(java/lang/Math.min(int, int3), java/lang/Math.min(int2, int4), java/lang/Math.max(int, int3), java/lang/Math.max(int2, int4), 0.0f, 0.0f, 0.0f, 0.0f);
        return;
    }
    
     void quad(int int, int int2, int int3, int int4, float float, float float2, float float3, float float4) {
            // stack=10 locals=9 len=12
        this.quad(int, int2, int3, int4, float, float2, float3, float4, 0);
        return;
    }
    
     void quad(int int, int int2, int int3, int int4, float float, float float2, float float3, float float4, int int5) {
            // stack=4 locals=11 len=153
        if (int3 <= int) goto L264;
        if (int4 <= int2) goto L264;
        if (this.count * 4 + 4 <= this.xy.length) goto L63;
        this.xy = java/util/Arrays.copyOf(this.xy, this.xy.length * 2);
        this.uv = java/util/Arrays.copyOf(this.uv, this.uv.length * 2);
          L63:
        if (this.count + 1 <= this.colors.length) goto L95;
        this.colors = java/util/Arrays.copyOf(this.colors, this.colors.length * 2);
          L95:
        i10 = this.count * 4;
        this.xy[i10] = int;
        this.xy[i10 + 1] = int2;
        this.xy[i10 + 2] = int3;
        this.xy[i10 + 3] = int4;
        this.uv[i10] = float;
        this.uv[i10 + 1] = float2;
        this.uv[i10 + 2] = float3;
        this.uv[i10 + 3] = float4;
        this.colors[this.count] = int5;
        if (int5 == 0) goto L205;
        this.tinted = 1;
          L205:
        this.count = this.count + 1;
        this.minX = java/lang/Math.min(this.minX, int);
        this.minY = java/lang/Math.min(this.minY, int2);
        this.maxX = java/lang/Math.max(this.maxX, int3);
        this.maxY = java/lang/Math.max(this.maxY, int4);
          L264:
        return;
    }
    
     void submitColored(class_332 class_332, RenderPipeline renderPipeline, int int) {
            // stack=6 locals=4 len=8
        this.submit(class_332, renderPipeline, net/minecraft/class_11231.method_70899(), 0, int);
        return;
    }
    
     void submitTextured(class_332 class_332, RenderPipeline renderPipeline, class_2960 class_2960, int int) {
            // stack=6 locals=6 len=20
        if (this.count == 0) goto L41;
        o5 = net/minecraft/class_310.method_1551().method_1531().method_4619(class_2960);
        this.submit(class_332, renderPipeline, net/minecraft/class_11231.method_70900(o5.method_71659(), o5.method_75484()), 1, int);
          L41:
        return;
    }
    
    private void submit(class_332 class_332, RenderPipeline renderPipeline, class_11231 class_11231, boolean boolean, int int) {
            // stack=13 locals=12 len=105
        if (this.count == 0) goto L214;
        new org/joml/Matrix3x2f(class_332.method_51448());
        o6 = new org/joml/Matrix3x2f(class_332.method_51448());
        o7 = class_332.field_44659.method_70863();
        new net/minecraft/class_8030(this.minX, this.minY, this.maxX - this.minX, this.maxY - this.minY);
        o8 = new net/minecraft/class_8030(this.minX, this.minY, this.maxX - this.minX, this.maxY - this.minY).method_71523(o6);
        if (o7 == null) goto L84;
        goto L86;
          L84:
          L86:
        o9 = o8;
        o10 = null;
        if (this.tinted == 0) goto L144;
        o10 = java/util/Arrays.copyOf(this.colors, this.count);
        i11 = 0;
          L114:
        if (i11 >= this.count) goto L144;
        if (o10[i11] != 0) goto L138;
        o10[i11] = int;
          L138:
        i11 += 1;
        goto L114;
          L144:
        if (boolean == 0) goto L190;
        goto L191;
          L190:
          L191:
        renderPipeline = new dev/sober/gui/GuiBatch$Element(class_11231, o6, java/util/Arrays.copyOf(this.xy, this.count * 4), java/util/Arrays.copyOf(this.uv, this.count * 4), null, o10, this.count, int, o7, o9);
        dev/sober/gui/GuiBatch$Element.method_70919(new dev/sober/gui/GuiBatch$Element{});
        this.count = 0;
          L214:
        return;
    }
}
