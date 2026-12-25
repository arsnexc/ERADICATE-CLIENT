// === dev/sober/gui/ScrollPreview   (dev/sober/gui/ScrollPreview.class)
 class ScrollPreview extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void draw(class_332 class_332, Module module, float float, float float2, float float3, float float4, float float5) {
            // stack=7 locals=11 len=49
        if ((module instanceof dusk/Plates) == 0) goto L80;
        i7 = java/lang/Math.round(float);
        i8 = java/lang/Math.round(float2);
        i9 = java/lang/Math.round(float3);
        i10 = java/lang/Math.round(float4);
        class_332.method_25294(i7, i8, i7 + i9, i8 + i10, java/lang/Math.round(float5 * 180.0) << 24 | 1383469);
        dusk/Plates.preview(class_332, i7, i8, i9, i10);
        goto L93;
          L80:
        dev/sober/gui/ModulePreview.draw(class_332, module, float, float2, float3, float4, float5);
          L93:
        return;
    }
}
