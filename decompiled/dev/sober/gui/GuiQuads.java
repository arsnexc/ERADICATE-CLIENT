// === dev/sober/gui/GuiQuads   (dev/sober/gui/GuiQuads.class)
final class GuiQuads extends java/lang/Object {
    private float[] xy;
    private float[] uv;
    private int[] colors;
    private int count;
    private float minX;
    private float minY;
    private float maxX;
    private float maxY;
    
     void <init>() {
            // stack=2 locals=1 len=15
        super();
        128.xy = new prim array;
        128.uv = new prim array;
        64.colors = new prim array;
        return;
    }
    
     GuiQuads reset() {
            // stack=4 locals=1 len=17
        this.count = 0;
        3.4028234663852886e+38.minY = 3.4028234663852886e+38;
        this.minX = this;
        -3.4028234663852886e+38.maxY = -3.4028234663852886e+38;
        this.maxX = this;
        return this;
    }
    
     void quad(float[] floatArr, float[] floatArr2, int[] intArr) {
            // stack=6 locals=9 len=250
        if (this.count * 8 + 8 <= this.xy.length) goto L72;
        this.xy = java/util/Arrays.copyOf(this.xy, this.xy.length * 2);
        this.uv = java/util/Arrays.copyOf(this.uv, this.uv.length * 2);
        this.colors = java/util/Arrays.copyOf(this.colors, this.colors.length * 2);
          L72:
        f4 = 0.0f;
        i5 = 0;
          L78:
        if (i5 >= 4) goto L134;
        i6 = i5 + 1 % 4;
        f4 = f4 + floatArr[i5 * 2] * floatArr[i6 * 2 + 1] - floatArr[i6 * 2] * floatArr[i5 * 2 + 1];
        i5 += 1;
        goto L78;
          L134:
        if (Float.compare(f4, 0.0f) <= 0) goto L163;
        new prim array[0] = 0;
        new prim array[1] = 3;
        new prim array[2] = 2;
        new prim array[3] = 1;
        goto L182;
          L163:
        new prim array[0] = 0;
        new prim array[1] = 1;
        new prim array[2] = 2;
        new prim array[3] = 3;
          L182:
        i5 = new prim array;
        i6 = 0;
          L187:
        if (i6 >= 4) goto L374;
        i7 = i5[i6];
        i8 = this.count * 8 + i6 * 2;
        this.xy[i8] = floatArr[i7 * 2];
        this.xy[i8 + 1] = floatArr[i7 * 2 + 1];
        this.uv[i8] = floatArr2[i7 * 2];
        this.uv[i8 + 1] = floatArr2[i7 * 2 + 1];
        this.colors[this.count * 4 + i6] = intArr[i7];
        this.minX = java/lang/Math.min(this.minX, this.xy[i8]);
        this.minY = java/lang/Math.min(this.minY, this.xy[i8 + 1]);
        this.maxX = java/lang/Math.max(this.maxX, this.xy[i8]);
        this.maxY = java/lang/Math.max(this.maxY, this.xy[i8 + 1]);
        i6 += 1;
        goto L187;
          L374:
        this.count = this.count + 1;
        return;
    }
    
     void submit(class_332 class_332, RenderPipeline renderPipeline, class_2960 class_2960) {
            // stack=12 locals=11 len=106
        if (this.count == 0) goto L216;
        o4 = net/minecraft/class_310.method_1551().method_1531().method_4619(class_2960);
        new org/joml/Matrix3x2f(class_332.method_51448());
        o5 = new org/joml/Matrix3x2f(class_332.method_51448());
        o6 = class_332.field_44659.method_70863();
        i7 = (int) java/lang/Math.floor((double) this.minX);
        i8 = (int) java/lang/Math.floor((double) this.minY);
        new net/minecraft/class_8030(i7, i8, java/lang/Math.max(1, (int) java/lang/Math.ceil((double) this.maxX) - i7), java/lang/Math.max(1, (int) java/lang/Math.ceil((double) this.maxY) - i8));
        o9 = new net/minecraft/class_8030(i7, i8, java/lang/Math.max(1, (int) java/lang/Math.ceil((double) this.maxX) - i7), java/lang/Math.max(1, (int) java/lang/Math.ceil((double) this.maxY) - i8)).method_71523(o5);
        if (o6 == null) goto L128;
        goto L130;
          L128:
          L130:
        o10 = o9;
        new dev/sober/gui/GuiQuads$Element(renderPipeline, net/minecraft/class_11231.method_70900(o4.method_71659(), o4.method_75484()), o5, java/util/Arrays.copyOf(this.xy, this.count * 8), java/util/Arrays.copyOf(this.uv, this.count * 8), java/util/Arrays.copyOf(this.colors, this.count * 4), this.count, o6, o10);
        class_332.field_59826.method_70919(new dev/sober/gui/GuiQuads$Element(renderPipeline, net/minecraft/class_11231.method_70900(o4.method_71659(), o4.method_75484()), o5, java/util/Arrays.copyOf(this.xy, this.count * 8), java/util/Arrays.copyOf(this.uv, this.count * 8), java/util/Arrays.copyOf(this.colors, this.count * 4), this.count, o6, o10));
        this.count = 0;
          L216:
        return;
    }
}
