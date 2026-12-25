// === dusk/lighthooks/M1671   (dusk/lighthooks/M1671.class)
abstract class M1671 extends java/lang/Object {
    private static final String HANDS;
    private static final String HUD_PROJECTION;
    private static final String SCREEN_EFFECTS;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberGlow$radianceHand(class_759 class_759, float float, class_4587 class_4587, class_11659 class_11659, class_746 class_746, int int, Operation operation) {
            // stack=5 locals=8 len=34
        /* new java/lang/Object[] */
        new array[0] = class_759;
        new array[1] = java/lang/Float.valueOf(float);
        new array[2] = class_4587;
        new array[3] = dusk/light/s.handCollector(class_11659);
        new array[4] = class_746;
        new array[5] = java/lang/Integer.valueOf(int);
        6.call(new array);
        dusk/light/s.drawHandMask();
        return;
    }
    
    private GpuBufferSlice soberGlow$radianceHudProjection(class_11279 class_11279, int int, int int2, float float, Operation operation) {
            // stack=5 locals=6 len=29
        dusk/light/s.hudProjection(int, int2, float);
        /* new java/lang/Object[] */
        new array[0] = class_11279;
        new array[1] = java/lang/Integer.valueOf(int);
        new array[2] = java/lang/Integer.valueOf(int2);
        new array[3] = java/lang/Float.valueOf(float);
        return ((com/mojang/blaze3d/buffers/GpuBufferSlice) 4.call(new array));
    }
    
    private void soberGlow$radianceLight(class_9779 class_9779, CallbackInfo callbackInfo) {
            // stack=0 locals=3 len=2
        dusk/light/s.composite();
        return;
    }
}
