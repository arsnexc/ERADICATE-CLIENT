// === dusk/lighthooks/M1673   (dusk/lighthooks/M1673.class)
abstract class M1673 extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberGlow$radianceFrame(class_9922 class_9922, class_9779 class_9779, boolean boolean, class_4184 class_4184, Matrix4f mat, Matrix4f mat2, Matrix4f mat3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean boolean2, CallbackInfo callbackInfo) {
            // stack=2 locals=12 len=4
        dusk/light/s.beginFrame(mat, mat2);
        return;
    }
    
    private void soberGlow$radianceLevelDone(class_9922 class_9922, class_9779 class_9779, boolean boolean, class_4184 class_4184, Matrix4f mat, Matrix4f mat2, Matrix4f mat3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean boolean2, CallbackInfo callbackInfo) {
            // stack=0 locals=12 len=2
        dusk/light/s.endLevel();
        return;
    }
}
