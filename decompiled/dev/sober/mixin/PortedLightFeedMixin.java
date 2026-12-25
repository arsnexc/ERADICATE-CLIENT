// === dev/sober/mixin/PortedLightFeedMixin   (dev/sober/mixin/PortedLightFeedMixin.class)
abstract class PortedLightFeedMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$onLight(class_2676 class_2676, CallbackInfo callbackInfo) {
            // stack=4 locals=3 len=17
        if (net/minecraft/class_310.method_1551().method_18854() == 0) goto L42;
        if (net/minecraft/class_310.method_1551().field_1687 == null) goto L42;
        dev/sober/util/LightLeak.update(class_2676.method_11558(), class_2676.method_11554(), class_2676.method_38600(), net/minecraft/class_310.method_1551().field_1687.method_32891());
          L42:
        return;
    }
}
