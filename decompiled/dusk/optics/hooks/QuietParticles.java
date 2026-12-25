// === dusk/optics/hooks/QuietParticles   (dusk/optics/hooks/QuietParticles.class)
abstract class QuietParticles extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$skip(class_2394 class_2394, double double, double double2, double double3, double double4, double double5, double double6, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=16 len=25
        if (dusk/optics/VisualTrio.clear() != 0) goto L7;
        return;
          L7:
        o15 = class_2394.method_10295();
        if (o15 == net/minecraft/class_2398.field_11221) goto L55;
        if (o15 == net/minecraft/class_2398.field_11236) goto L55;
        if (o15 == net/minecraft/class_2398.field_11240) goto L55;
        if (o15 == net/minecraft/class_2398.field_22246) goto L55;
        if (o15 != net/minecraft/class_2398.field_27783) goto L61;
          L55:
        callbackInfoReturnable.setReturnValue(null);
          L61:
        return;
    }
}
