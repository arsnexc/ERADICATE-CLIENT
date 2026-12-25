// === dev/sober/mixin/PortedBlockUpdateMixin   (dev/sober/mixin/PortedBlockUpdateMixin.class)
abstract class PortedBlockUpdateMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$onBlockUpdate(class_2338 class_2338, class_2680 class_2680, int int, CallbackInfo callbackInfo) {
            // stack=3 locals=6 len=14
        o5 = ((net/minecraft/class_638) this).method_8320(class_2338);
        if (o5 == class_2680) goto L26;
        dusk/bridge/BaseFindingPort.onBlockUpdate(class_2338.method_10062(), o5, class_2680);
          L26:
        return;
    }
}
