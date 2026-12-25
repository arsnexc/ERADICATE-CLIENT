// === dusk/wavehooks/M1695   (dusk/wavehooks/M1695.class)
abstract class M1695 extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$shockwaveFrame(class_9922 class_9922, class_9779 class_9779, boolean boolean, class_4184 class_4184, Matrix4f mat, Matrix4f mat2, Matrix4f mat3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean boolean2, CallbackInfo callbackInfo) {
            // stack=4 locals=12 len=10
        if (dusk/Wave.SHOCKWAVE.enabled() != 0) goto L10;
        return;
          L10:
        dusk/wave/i.beginFrame(class_4184, mat, mat2, gpuBufferSlice);
        return;
    }
}
