// === dev/sober/gui/GuiBatch$Element   (dev/sober/gui/GuiBatch$Element.class)
final class GuiBatch$Element extends java/lang/Record implements net/minecraft/class_11244 {
    private final RenderPipeline pipeline;
    private final class_11231 textureSetup;
    private final Matrix3x2f pose;
    private final int[] xy;
    private final float[] uv;
    private final int[] colors;
    private final int quads;
    private final int color;
    private final class_8030 scissorArea;
    private final class_8030 bounds;
    
    private void <init>(RenderPipeline renderPipeline, class_11231 class_11231, Matrix3x2f matrix3x2f, int[] intArr, float[] floatArr, int[] intArr2, int int, int int2, class_8030 class_8030, class_8030 class_80302) {
            // stack=2 locals=11 len=33
        super();
        this.pipeline = renderPipeline;
        this.textureSetup = class_11231;
        this.pose = matrix3x2f;
        this.xy = intArr;
        this.uv = floatArr;
        this.colors = intArr2;
        this.quads = int;
        this.color = int2;
        this.scissorArea = class_8030;
        this.bounds = class_80302;
        return;
    }
    
     void method_70917(class_4588 class_4588) {
            // stack=4 locals=13 len=168
        i2 = 0;
          L2:
        if (i2 >= this.quads) goto L344;
        i3 = i2 * 4;
        f4 = (float) this.xy[i3];
        f5 = (float) this.xy[i3 + 1];
        f6 = (float) this.xy[i3 + 2];
        f7 = (float) this.xy[i3 + 3];
        if (this.colors != null) goto L70;
        goto L76;
          L70:
          L76:
        i8 = this.colors[i2];
        if (this.uv != null) goto L176;
        class_4588.method_70815(this.pose, f4, f5).method_39415(i8);
        class_4588.method_70815(this.pose, f4, f7).method_39415(i8);
        class_4588.method_70815(this.pose, f6, f7).method_39415(i8);
        class_4588.method_70815(this.pose, f6, f5).method_39415(i8);
        goto L338;
          L176:
        f9 = this.uv[i3];
        f10 = this.uv[i3 + 1];
        f11 = this.uv[i3 + 2];
        f12 = this.uv[i3 + 3];
        class_4588.method_70815(this.pose, f4, f5).method_22913(f9, f10).method_39415(i8);
        class_4588.method_70815(this.pose, f4, f7).method_22913(f9, f12).method_39415(i8);
        class_4588.method_70815(this.pose, f6, f7).method_22913(f11, f12).method_39415(i8);
        class_4588.method_70815(this.pose, f6, f5).method_22913(f11, f10).method_39415(i8);
          L338:
        i2 += 1;
        goto L2;
          L344:
        return;
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     RenderPipeline comp_4055() {
            // stack=1 locals=1 len=3
        return this.pipeline;
    }
    
     class_11231 comp_4056() {
            // stack=1 locals=1 len=3
        return this.textureSetup;
    }
    
     Matrix3x2f pose() {
            // stack=1 locals=1 len=3
        return this.pose;
    }
    
     int[] xy() {
            // stack=1 locals=1 len=3
        return this.xy;
    }
    
     float[] uv() {
            // stack=1 locals=1 len=3
        return this.uv;
    }
    
     int[] colors() {
            // stack=1 locals=1 len=3
        return this.colors;
    }
    
     int quads() {
            // stack=1 locals=1 len=3
        return this.quads;
    }
    
     int color() {
            // stack=1 locals=1 len=3
        return this.color;
    }
    
     class_8030 comp_4069() {
            // stack=1 locals=1 len=3
        return this.scissorArea;
    }
    
     class_8030 comp_4274() {
            // stack=1 locals=1 len=3
        return this.bounds;
    }
}
