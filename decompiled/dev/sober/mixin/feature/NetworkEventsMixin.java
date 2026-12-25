// === dev/sober/mixin/feature/NetworkEventsMixin   (dev/sober/mixin/feature/NetworkEventsMixin.class)
abstract class NetworkEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$afterLogin(class_2678 class_2678, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=3
        dev/sober/event/impl/PacketAppliedEvent.dispatch(class_2678);
        return;
    }
    
    private void sober$afterChunkData(class_2672 class_2672, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=3
        dev/sober/event/impl/PacketAppliedEvent.dispatch(class_2672);
        return;
    }
    
    private void sober$afterBlockUpdate(class_2626 class_2626, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=3
        dev/sober/event/impl/PacketAppliedEvent.dispatch(class_2626);
        return;
    }
    
    private void sober$afterSectionUpdate(class_2637 class_2637, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=3
        dev/sober/event/impl/PacketAppliedEvent.dispatch(class_2637);
        return;
    }
    
    private void sober$afterLightUpdate(class_2676 class_2676, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=3
        dev/sober/event/impl/PacketAppliedEvent.dispatch(class_2676);
        return;
    }
    
    private void sober$afterEntityMotion(class_2743 class_2743, CallbackInfo callbackInfo) {
            // stack=1 locals=3 len=3
        dev/sober/event/impl/PacketAppliedEvent.dispatch(class_2743);
        return;
    }
}
