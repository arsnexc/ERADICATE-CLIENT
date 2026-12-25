// === dusk/airhooks/M1788   (dusk/airhooks/M1788.class)
abstract class M1788 extends java/lang/Object {
    private class_9960 field_53081;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberAir$weatherView(class_9922 class_9922, class_9779 class_9779, boolean boolean, class_4184 class_4184, Matrix4f mat, Matrix4f mat2, Matrix4f mat3, GpuBufferSlice gpuBufferSlice, Vector4f vector4f, boolean boolean2, CallbackInfo callbackInfo) {
            // stack=2 locals=12 len=10
        dusk/air/t.capture(mat, mat2);
        dusk/air/g.capture(mat, mat2);
        dusk/air/u.capture(mat, mat2);
        return;
    }
    
    private void soberAir$surfaces(class_9909 class_9909, GpuBufferSlice gpuBufferSlice, CallbackInfo callbackInfo) {
            // stack=3 locals=4 len=11
        dusk/air/t.addPass(class_9909, this.field_53081, gpuBufferSlice);
        dusk/air/g.addPass(class_9909, this.field_53081, gpuBufferSlice);
        return;
    }
    
    private void soberAir$weather(class_9909 class_9909, GpuBufferSlice gpuBufferSlice, CallbackInfo callbackInfo) {
            // stack=3 locals=4 len=6
        dusk/air/u.addPass(class_9909, this.field_53081, gpuBufferSlice);
        return;
    }
}
