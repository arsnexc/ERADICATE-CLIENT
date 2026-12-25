// === dev/sober/gui/GuiQuads$Element   (dev/sober/gui/GuiQuads$Element.class)
final class GuiQuads$Element extends java/lang/Record implements net/minecraft/class_11244 {
    private final RenderPipeline pipeline;
    private final class_11231 textureSetup;
    private final Matrix3x2f pose;
    private final float[] xy;
    private final float[] uv;
    private final int[] colors;
    private final int quads;
    private final class_8030 scissorArea;
    private final class_8030 bounds;
    
    private void <init>(RenderPipeline renderPipeline, class_11231 class_11231, Matrix3x2f matrix3x2f, float[] floatArr, float[] floatArr2, int[] intArr, int int, class_8030 class_8030, class_8030 class_80302) {
            // stack=2 locals=10 len=30
        super();
        this.pipeline = renderPipeline;
        this.textureSetup = class_11231;
        this.pose = matrix3x2f;
        this.xy = floatArr;
        this.uv = floatArr2;
        this.colors = intArr;
        this.quads = int;
        this.scissorArea = class_8030;
        this.bounds = class_80302;
        return;
    }
    
     void method_70917(class_4588 class_4588) {
            // stack=6 locals=5 len=59
        i2 = 0;
          L2:
        if (i2 >= this.quads) goto L102;
        i3 = 0;
          L12:
        if (i3 >= 4) goto L96;
        i4 = i2 * 8 + i3 * 2;
        class_4588.method_70815(this.pose, this.xy[i4], this.xy[i4 + 1]).method_22913(this.uv[i4], this.uv[i4 + 1]).method_39415(this.colors[i2 * 4 + i3]);
        i3 += 1;
        goto L12;
          L96:
        i2 += 1;
        goto L2;
          L102:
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
    
     float[] xy() {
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
    
     class_8030 comp_4069() {
            // stack=1 locals=1 len=3
        return this.scissorArea;
    }
    
     class_8030 comp_4274() {
            // stack=1 locals=1 len=3
        return this.bounds;
    }
}
