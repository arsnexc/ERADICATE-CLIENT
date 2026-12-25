// === dev/sober/mixin/WorldEventsMixin   (dev/sober/mixin/WorldEventsMixin.class)
abstract class WorldEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private class_4604 sober$renderWorldEvent(class_4604 class_4604, Matrix4f mat, Matrix4f mat2) {
            // stack=2 locals=7 len=30
        dev/sober/util/TracerEngine.beginFrame(mat, mat2);
        o4 = dev/sober/util/ShaderOverlay.capture();
        dev/sober/event/impl/Render3DEvent.dispatch(net/minecraft/class_310.method_1551().method_61966().method_60637(0), class_4604);
        if (o4 == null) goto L66;
        o4.close();
        goto L66;
        o5 = <stack-empty>;
        if (o4 == null) goto L63;
        o4.close();
        goto L63;
        o6 = <stack-empty>;
        o5.addSuppressed(o6);
          L63:
        throw o5;
          L66:
        return class_4604;
    }
    
    private void sober$overlayAfterShaderPack(CallbackInfo callbackInfo, GpuBufferSlice gpuBufferSlice, class_4184 class_4184, Matrix4f mat, Matrix4f mat2) {
            // stack=6 locals=6 len=11
        if (dev/sober/util/ShaderOverlay.pending() == 0) goto L20;
        dev/sober/util/ShaderOverlay.render(class_4184, mat, mat2, gpuBufferSlice, dev/sober/mixin/WorldEventsMixin.sober$onTopFog(gpuBufferSlice, class_4184));
          L20:
        return;
    }
    
    private static GpuBufferSlice sober$onTopFog(GpuBufferSlice gpuBufferSlice, class_4184 class_4184) {
            // stack=2 locals=2 len=13
        if (class_4184.method_19334() != net/minecraft/class_5636.field_27888) goto L14;
        goto L34;
          L14:
          L34:
        return ((dev/sober/mixin/GameRendererAccessor) net/minecraft/class_310.method_1551().field_1773).sober$getFogRenderer().method_71109(net/minecraft/class_758$class_4596.field_60101);
    }
}
