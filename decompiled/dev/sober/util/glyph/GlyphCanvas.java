// === dev/sober/util/glyph/GlyphCanvas   (dev/sober/util/glyph/GlyphCanvas.class)
final class GlyphCanvas extends java/lang/Object implements net/minecraft/class_12175 {
    static final int MAX_QUADS;
    private static final int MAX_LINES;
    private static final int MIN_ALPHA;
    private static final int VERTEX_BITS;
    private static final double RIBBON_NEAR;
    private final class_243[] vertices;
    private double[] quadPos;
    private int[] quadColor;
    private int quads;
    private double[] linePos;
    private int[] lineColor;
    private float[] lineWidth;
    private int lines;
    private double camX;
    private double camY;
    private double camZ;
    private double rightX;
    private double rightY;
    private double rightZ;
    private double upX;
    private double upY;
    private double upZ;
    private double lookX;
    private double lookY;
    private double lookZ;
    
     void <init>() {
            // stack=2 locals=1 len=27
        super();
        /* new net/minecraft/class_243[] */
        512.vertices = new array;
        3072.quadPos = new prim array;
        256.quadColor = new prim array;
        384.linePos = new prim array;
        64.lineColor = new prim array;
        64.lineWidth = new prim array;
        return;
    }
    
     void begin(class_4184 class_4184) {
            // stack=3 locals=6 len=79
        this.quads = 0;
        this.lines = 0;
        o2 = class_4184.method_71156();
        this.camX = o2.field_1352;
        this.camY = o2.field_1351;
        this.camZ = o2.field_1350;
        o3 = class_4184.method_35689();
        o4 = class_4184.method_19336();
        o5 = class_4184.method_19335();
        this.rightX = (double) (-o3.x());
        this.rightY = (double) (-o3.y());
        this.rightZ = (double) (-o3.z());
        this.upX = (double) o4.x();
        this.upY = (double) o4.y();
        this.upZ = (double) o4.z();
        this.lookX = (double) o5.x();
        this.lookY = (double) o5.y();
        this.lookZ = (double) o5.z();
        return;
    }
    
     void submit(boolean boolean) {
            // stack=1 locals=3 len=15
        if (this.quads != 0) goto L14;
        if (this.lines == 0) goto L30;
          L14:
        o2 = net/minecraft/class_12180.method_75553(this);
        if (boolean == 0) goto L30;
        o2.method_75533();
          L30:
        return;
    }
    
     double camX() {
            // stack=2 locals=1 len=3
        return this.camX;
    }
    
     double camY() {
            // stack=2 locals=1 len=3
        return this.camY;
    }
    
     double camZ() {
            // stack=2 locals=1 len=3
        return this.camZ;
    }
    
     double depth(double double, double double2, double double3) {
            // stack=6 locals=7 len=24
        return double - this.camX * this.lookX + double2 - this.camY * this.lookY + double3 - this.camZ * this.lookZ;
    }
    
     double distanceSqr(double double, double double2, double double3) {
            // stack=6 locals=13 len=27
        d7 = double - this.camX;
        d9 = double2 - this.camY;
        d11 = double3 - this.camZ;
        return d7 * d7 + d9 * d9 + d11 * d11;
    }
    
     void quad(double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, double double11, double double12, int int) {
            // stack=5 locals=28 len=97
        if (net/minecraft/class_9848.method_61320(int) < 3) goto L159;
        if (this.reserveQuad() == 0) goto L159;
        i26 = this.quads * 12;
        o27 = this.quadPos;
        o27[i26] = double;
        o27[i26 + 1] = double2;
        o27[i26 + 2] = double3;
        o27[i26 + 3] = double4;
        o27[i26 + 4] = double5;
        o27[i26 + 5] = double6;
        o27[i26 + 6] = double7;
        o27[i26 + 7] = double8;
        o27[i26 + 8] = double9;
        o27[i26 + 9] = double10;
        o27[i26 + 10] = double11;
        o27[i26 + 11] = double12;
        this.quads.quads = this.quads + 1;
        this.quadColor[this] = int;
          L159:
        return;
    }
    
     void outwardTriangle(double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, double double10, double double11, double double12, int int) {
            // stack=26 locals=50 len=124
        d26 = double4 - double;
        d28 = double5 - double2;
        d30 = double6 - double3;
        d32 = double7 - double;
        d34 = double8 - double2;
        d36 = double9 - double3;
        d38 = d28 * d36 - d30 * d34;
        d40 = d30 * d32 - d26 * d36;
        d42 = d26 * d34 - d28 * d32;
        d44 = double + double4 + double7 / 3.0 - double10;
        d46 = double2 + double5 + double8 / 3.0 - double11;
        d48 = double3 + double6 + double9 / 3.0 - double12;
        if (Double.compare(d38 * d44 + d40 * d46 + d42 * d48, 0.0) < 0) goto L179;
        this.quad(double, double2, double3, double4, double5, double6, double7, double8, double9, double7, double8, double9, int);
        goto L207;
          L179:
        this.quad(double, double2, double3, double7, double8, double9, double4, double5, double6, double4, double5, double6, int);
          L207:
        return;
    }
    
     void line(double double, double double2, double double3, double double4, double double5, double double6, int int, float float) {
            // stack=5 locals=17 len=67
        if (net/minecraft/class_9848.method_61320(int) < 3) goto L110;
        if (this.reserveLine() == 0) goto L110;
        i15 = this.lines * 6;
        o16 = this.linePos;
        o16[i15] = double;
        o16[i15 + 1] = double2;
        o16[i15 + 2] = double3;
        o16[i15 + 3] = double4;
        o16[i15 + 4] = double5;
        o16[i15 + 5] = double6;
        this.lineColor[this.lines] = int;
        this.lines.lines = this.lines + 1;
        this.lineWidth[this] = float;
          L110:
        return;
    }
    
     void ribbon(double double, double double2, double double3, double double4, double double5, double double6, int int, float float, double double7) {
            // stack=29 locals=47 len=246
        d17 = this.depth(double, double2, double3);
        d19 = this.depth(double4, double5, double6);
        if (Double.compare(d17, 0.05) >= 0) goto L40;
        if (Double.compare(d19, 0.05) < 0) goto L410;
          L40:
        if (Double.compare(d17, 0.05) >= 0) goto L104;
        d21 = 0.05 - d17 / d19 - d17;
        double = double + double4 - double * d21;
        double2 = double2 + double5 - double2 * d21;
        double3 = double3 + double6 - double3 * d21;
        d17 = 0.05;
        goto L169;
          L104:
        if (Double.compare(d19, 0.05) >= 0) goto L169;
        d21 = 0.05 - d19 / d17 - d19;
        double4 = double4 + double - double4 * d21;
        double5 = double5 + double2 - double5 * d21;
        double6 = double6 + double3 - double6 * d21;
        d19 = 0.05;
          L169:
        d21 = double - this.camX;
        d23 = double2 - this.camY;
        d25 = double3 - this.camZ;
        d27 = double4 - double;
        d29 = double5 - double2;
        d31 = double6 - double3;
        d33 = d23 * d31 - d25 * d29;
        d35 = d25 * d27 - d21 * d31;
        d37 = d21 * d29 - d23 * d27;
        d39 = java/lang/Math.sqrt(d33 * d33 + d35 * d35 + d37 * d37);
        if (Double.compare(d39, 1e-09) < 0) goto L410;
        d41 = (double) float * 0.5 * double7 / d39;
        d43 = d41 * d17;
        d45 = d41 * d19;
        this.quad(double + d33 * d43, double2 + d35 * d43, double3 + d37 * d43, double4 + d33 * d45, double5 + d35 * d45, double6 + d37 * d45, double4 - d33 * d45, double5 - d35 * d45, double6 - d37 * d45, double - d33 * d43, double2 - d35 * d43, double3 - d37 * d43, int);
          L410:
        return;
    }
    
     void shape(float[] floatArr, double double, double double2, double double3, double double4, double double5, double double6, double double7, double double8, double double9, int int) {
            // stack=29 locals=30 len=196
        if (net/minecraft/class_9848.method_61320(int) < 3) goto L286;
        i21 = 0;
          L12:
        if (i21 + 7 >= floatArr.length) goto L286;
        f22 = floatArr[i21];
        f23 = floatArr[i21 + 1];
        f24 = floatArr[i21 + 2];
        f25 = floatArr[i21 + 3];
        f26 = floatArr[i21 + 4];
        f27 = floatArr[i21 + 5];
        f28 = floatArr[i21 + 6];
        f29 = floatArr[i21 + 7];
        this.quad(double + double4 * (double) f22 + double7 * (double) f23, double2 + double5 * (double) f22 + double8 * (double) f23, double3 + double6 * (double) f22 + double9 * (double) f23, double + double4 * (double) f24 + double7 * (double) f25, double2 + double5 * (double) f24 + double8 * (double) f25, double3 + double6 * (double) f24 + double9 * (double) f25, double + double4 * (double) f26 + double7 * (double) f27, double2 + double5 * (double) f26 + double8 * (double) f27, double3 + double6 * (double) f26 + double9 * (double) f27, double + double4 * (double) f28 + double7 * (double) f29, double2 + double5 * (double) f28 + double8 * (double) f29, double3 + double6 * (double) f28 + double9 * (double) f29, int);
        i21 += 8;
        goto L12;
          L286:
        return;
    }
    
     void sprite(float[] floatArr, double double, double double2, double double3, float float, float float2, int int) {
            // stack=12 locals=11 len=11
        this.sprite(floatArr, double, double2, double3, float, float, float2, int);
        return;
    }
    
     void sprite(float[] floatArr, double double, double double2, double double3, float float, float float2, float float3, int int) {
            // stack=14 locals=12 len=13
        this.sprite(floatArr, double, double2, double3, float, float2, float3, 0.0f, 0.0f, int);
        return;
    }
    
     void sprite(float[] floatArr, double double, double double2, double double3, float float, float float2, float float3, float float4, float float5, int int) {
            // stack=21 locals=28 len=146
        if (net/minecraft/class_9848.method_61320(int) < 3) goto L229;
        f14 = net/minecraft/class_3532.method_15362((double) float3);
        f15 = net/minecraft/class_3532.method_15374((double) float3);
        d16 = this.rightX * (double) f14 + this.upX * (double) f15 * (double) float;
        d18 = this.rightY * (double) f14 + this.upY * (double) f15 * (double) float;
        d20 = this.rightZ * (double) f14 + this.upZ * (double) f15 * (double) float;
        d22 = this.upX * (double) f14 - this.rightX * (double) f15 * (double) float2;
        d24 = this.upY * (double) f14 - this.rightY * (double) f15 * (double) float2;
        d26 = this.upZ * (double) f14 - this.rightZ * (double) f15 * (double) float2;
        this.shape(floatArr, double + d16 * (double) float4 + d22 * (double) float5, double2 + d18 * (double) float4 + d24 * (double) float5, double3 + d20 * (double) float4 + d26 * (double) float5, d16, d18, d20, d22, d24, d26, int);
          L229:
        return;
    }
    
     void flat(float[] floatArr, double double, double double2, double double3, float float, float float2, int int) {
            // stack=22 locals=15 len=44
        f11 = net/minecraft/class_3532.method_15362((double) float2) * float;
        f12 = net/minecraft/class_3532.method_15374((double) float2) * float;
        if (Double.compare(this.camY, double2) < 0) goto L38;
        goto L39;
          L38:
          L39:
        d13 = 1.0;
        this.shape(floatArr, double, double2, double3, (double) f11, 0.0, d13 * (double) f12, (double) (-f12), 0.0, d13 * (double) f11, int);
        return;
    }
    
     void band(double double, double double2, double double3, float float, float float2, float float3, float float4, int int, int int2) {
            // stack=29 locals=22 len=128
        if (Float.compare(float2, float) <= 0) goto L212;
        if (int <= 0) goto L212;
        if (net/minecraft/class_9848.method_61320(int2) < 3) goto L212;
        if (Double.compare(this.camY, double2) < 0) goto L37;
        goto L38;
          L37:
          L38:
        d13 = 1.0;
        f15 = float4 - float3 / (float) int;
        f16 = net/minecraft/class_3532.method_15362((double) float3);
        f17 = net/minecraft/class_3532.method_15374((double) float3);
        i18 = 1;
          L70:
        if (i18 > int) goto L212;
        f19 = float3 + f15 * (float) i18;
        f20 = net/minecraft/class_3532.method_15362((double) f19);
        f21 = net/minecraft/class_3532.method_15374((double) f19);
        this.quad(double + (double) f16 * float, double2, double3 + d13 * (double) f17 * (double) float, double + (double) f16 * float2, double2, double3 + d13 * (double) f17 * (double) float2, double + (double) f20 * float2, double2, double3 + d13 * (double) f21 * (double) float2, double + (double) f20 * float, double2, double3 + d13 * (double) f21 * (double) float, int2);
        f16 = f20;
        f17 = f21;
        i18 += 1;
        goto L70;
          L212:
        return;
    }
    
     void ring(double double, double double2, double double3, float float, float float2, int int, int int2) {
            // stack=13 locals=11 len=12
        this.band(double, double2, double3, float, float2, 0.0f, 6.2831854820251465, int, int2);
        return;
    }
    
     void method_75531(class_12177 class_12177, float float) {
            // stack=12 locals=10 len=173
        if (Float.compare(float, 1.0f) >= 0) goto L10;
        goto L11;
          L10:
          L11:
        i3 = 0;
        o4 = this.quadPos;
        i5 = 0;
        i6 = 0;
          L24:
        if (i5 >= this.quads) goto L181;
        if (i3 == 0) goto L51;
        goto L58;
          L51:
          L58:
        i7 = this.quadColor[i5];
        class_12177.method_75474(this.vertex(o4[i6], o4[i6 + 1], o4[i6 + 2]), this.vertex(o4[i6 + 3], o4[i6 + 4], o4[i6 + 5]), this.vertex(o4[i6 + 6], o4[i6 + 7], o4[i6 + 8]), this.vertex(o4[i6 + 9], o4[i6 + 10], o4[i6 + 11]), i7);
        i5 += 1;
        i6 += 12;
        goto L24;
          L181:
        i6 = this.linePos;
        i7 = 0;
        i8 = 0;
          L193:
        if (i7 >= this.lines) goto L301;
        if (i3 == 0) goto L220;
        goto L227;
          L220:
          L227:
        i9 = this.lineColor[i7];
        class_12177.method_75473(this.vertex(i6[i8], i6[i8 + 1], i6[i8 + 2]), this.vertex(i6[i8 + 3], i6[i8 + 4], i6[i8 + 5]), i9, this.lineWidth[i7]);
        i7 += 1;
        i8 += 6;
        goto L193;
          L301:
        return;
    }
    
    private class_243 vertex(double double, double double2, double double3) {
            // stack=8 locals=12 len=58
        l7 = java/lang/Double.doubleToRawLongBits(double) * -7046029254386353131 ^ java/lang/Double.doubleToRawLongBits(double2) * -4417276706812531889 ^ java/lang/Double.doubleToRawLongBits(double3) * 1609587929392839161;
        i9 = (int) l7 >>> 55;
        o10 = this.vertices[i9];
        if (o10 == null) goto L85;
        if (Double.compare(o10.field_1352, double) != 0) goto L85;
        if (Double.compare(o10.field_1351, double2) != 0) goto L85;
        if (Double.compare(o10.field_1350, double3) != 0) goto L85;
        return o10;
          L85:
        new net/minecraft/class_243(double, double2, double3);
        o11 = new net/minecraft/class_243(double, double2, double3);
        this.vertices[i9] = o11;
        return o11;
    }
    
    private boolean reserveQuad() {
            // stack=4 locals=2 len=38
        if (this.quads >= this.quadColor.length) goto L14;
        return 1;
          L14:
        if (this.quads < 12000) goto L26;
        return 0;
          L26:
        i1 = java/lang/Math.min(12000, this.quadColor.length * 2);
        this.quadColor = java/util/Arrays.copyOf(this.quadColor, i1);
        this.quadPos = java/util/Arrays.copyOf(this.quadPos, i1 * 12);
        return 1;
    }
    
    private boolean reserveLine() {
            // stack=4 locals=2 len=44
        if (this.lines >= this.lineColor.length) goto L14;
        return 1;
          L14:
        if (this.lines < 4000) goto L26;
        return 0;
          L26:
        i1 = java/lang/Math.min(4000, this.lineColor.length * 2);
        this.lineColor = java/util/Arrays.copyOf(this.lineColor, i1);
        this.lineWidth = java/util/Arrays.copyOf(this.lineWidth, i1);
        this.linePos = java/util/Arrays.copyOf(this.linePos, i1 * 6);
        return 1;
    }
}
