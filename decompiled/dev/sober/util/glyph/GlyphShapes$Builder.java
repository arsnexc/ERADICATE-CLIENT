// === dev/sober/util/glyph/GlyphShapes$Builder   (dev/sober/util/glyph/GlyphShapes$Builder.class)
final class GlyphShapes$Builder extends java/lang/Object {
    private float[] data;
    private int size;
    private float offsetX;
    private float offsetY;
    
    private void <init>() {
            // stack=2 locals=1 len=7
        super();
        64.data = new prim array;
        return;
    }
    
     GlyphShapes$Builder offset(float float, float float2) {
            // stack=2 locals=3 len=8
        this.offsetX = float;
        this.offsetY = float2;
        return this;
    }
    
     GlyphShapes$Builder quad(float float, float float2, float float3, float float4, float float5, float float6, float float7, float float8) {
            // stack=5 locals=9 len=132
        if (this.size + 8 <= this.data.length) goto L33;
        this.data = java/util/Arrays.copyOf(this.data, this.data.length * 2);
          L33:
        this.size.size = this.size + 1;
        this.data[this] = float + this.offsetX;
        this.size.size = this.size + 1;
        this.data[this] = float2 + this.offsetY;
        this.size.size = this.size + 1;
        this.data[this] = float3 + this.offsetX;
        this.size.size = this.size + 1;
        this.data[this] = float4 + this.offsetY;
        this.size.size = this.size + 1;
        this.data[this] = float5 + this.offsetX;
        this.size.size = this.size + 1;
        this.data[this] = float6 + this.offsetY;
        this.size.size = this.size + 1;
        this.data[this] = float7 + this.offsetX;
        this.size.size = this.size + 1;
        this.data[this] = float8 + this.offsetY;
        return this;
    }
    
     GlyphShapes$Builder arc(float float, float float2, float float3, float float4, float float5, float float6, float float7, float float8, int int) {
            // stack=11 locals=19 len=98
        i10 = 0;
          L3:
        if (i10 >= int) goto L149;
        d11 = (double) float7 + (double) float8 - float7 * (float) i10 / (double) int;
        d13 = (double) float7 + (double) float8 - float7 * (float) i10 + 1 / (double) int;
        f15 = (float) java/lang/Math.cos(d11);
        f16 = (float) java/lang/Math.sin(d11);
        f17 = (float) java/lang/Math.cos(d13);
        f18 = (float) java/lang/Math.sin(d13);
        this.quad(float + f15 * float3, float2 + f16 * float4, float + f15 * float5, float2 + f16 * float6, float + f17 * float5, float2 + f18 * float6, float + f17 * float3, float2 + f18 * float4);
        i10 += 1;
        goto L3;
          L149:
        return this;
    }
    
     GlyphShapes$Builder disk(float float, float float2, float float3, float float4, int int) {
            // stack=11 locals=10 len=119
        o6 = new prim array;
        i7 = 0;
          L11:
        if (i7 >= int) goto L82;
        d8 = 6.283185307179586 * (double) i7 / (double) int + 3.141592653589793 / (double) int;
        o6[i7 * 2] = float + (float) java/lang/Math.cos(d8) * float3;
        o6[i7 * 2 + 1] = float2 + (float) java/lang/Math.sin(d8) * float4;
        i7 += 1;
        goto L11;
          L82:
        i7 = 1;
          L85:
        if (i7 + 1 >= int) goto L178;
        d8 = java/lang/Math.min(i7 + 2, int - 1);
        this.quad(o6[0], o6[1], o6[i7 * 2], o6[i7 * 2 + 1], o6[i7 + 1 * 2], o6[i7 + 1 * 2 + 1], o6[d8 * 2], o6[d8 * 2 + 1]);
        i7 += 2;
        goto L85;
          L178:
        return this;
    }
    
    /*vararg*/ GlyphShapes$Builder stroke(float float, float[] floatArr) {
            // stack=11 locals=15 len=320
        i3 = floatArr.length / 2;
        if (i3 >= 2) goto L12;
        return this;
          L12:
        f4 = float * 0.5;
        o5 = new prim array;
        o6 = new prim array;
        i7 = 0;
          L31:
        if (i7 >= i3) goto L357;
        f8 = 0.0f;
        f9 = 0.0f;
        f10 = 0.0f;
        f11 = 0.0f;
        if (i7 <= 0) goto L145;
        f12 = floatArr[i7 * 2] - floatArr[i7 * 2 - 2];
        f13 = floatArr[i7 * 2 + 1] - floatArr[i7 * 2 - 1];
        f14 = (float) java/lang/Math.sqrt((double) f12 * f12 + f13 * f13);
        if (Float.compare(f14, 9.999999974752427e-07) <= 0) goto L145;
        f10 = (-f13) / f14;
        f11 = f12 / f14;
        f8 = f8 + f10;
        f9 = f9 + f11;
          L145:
        if (i7 >= i3 - 1) goto L256;
        f12 = floatArr[i7 * 2 + 2] - floatArr[i7 * 2];
        f13 = floatArr[i7 * 2 + 3] - floatArr[i7 * 2 + 1];
        f14 = (float) java/lang/Math.sqrt((double) f12 * f12 + f13 * f13);
        if (Float.compare(f14, 9.999999974752427e-07) <= 0) goto L256;
        f8 = f8 + (-f13) / f14;
        f9 = f9 + f12 / f14;
        if (i7 != 0) goto L256;
        f10 = (-f13) / f14;
        f11 = f12 / f14;
          L256:
        f12 = (float) java/lang/Math.sqrt((double) f8 * f8 + f9 * f9);
        if (Float.compare(f12, 9.999999974752427e-07) >= 0) goto L293;
        f8 = f10;
        f9 = f11;
        f12 = 1.0f;
          L293:
        f8 = f8 / f12;
        f9 = f9 / f12;
        f13 = java/lang/Math.max(0.5, f8 * f10 + f9 * f11);
        o5[i7] = f8 * f4 / f13;
        o6[i7] = f9 * f4 / f13;
        i7 += 1;
        goto L31;
          L357:
        i7 = 0;
          L360:
        if (i7 >= i3 - 1) goto L489;
        f8 = floatArr[i7 * 2];
        f9 = floatArr[i7 * 2 + 1];
        f10 = floatArr[i7 * 2 + 2];
        f11 = floatArr[i7 * 2 + 3];
        this.quad(f8 - o5[i7], f9 - o6[i7], f10 - o5[i7 + 1], f11 - o6[i7 + 1], f10 + o5[i7 + 1], f11 + o6[i7 + 1], f8 + o5[i7], f9 + o6[i7]);
        i7 += 1;
        goto L360;
          L489:
        return this;
    }
    
     float[] build() {
            // stack=2 locals=1 len=6
        return java/util/Arrays.copyOf(this.data, this.size);
    }
}
