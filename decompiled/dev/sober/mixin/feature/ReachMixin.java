// === dev/sober/mixin/feature/ReachMixin   (dev/sober/mixin/feature/ReachMixin.class)
abstract class ReachMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$entityReach(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=5 locals=4 len=16
        d2 = dev/sober/modules/Reach.entityExtra(((net/minecraft/class_1657) this));
        if (Double.compare(d2, 0.0) <= 0) goto L27;
        callbackInfoReturnable.setReturnValue(java/lang/Double.valueOf(callbackInfoReturnable.getReturnValueD() + d2));
          L27:
        return;
    }
    
    private void sober$blockReach(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=5 locals=4 len=16
        d2 = dev/sober/modules/Reach.blockExtra(((net/minecraft/class_1657) this));
        if (Double.compare(d2, 0.0) <= 0) goto L27;
        callbackInfoReturnable.setReturnValue(java/lang/Double.valueOf(callbackInfoReturnable.getReturnValueD() + d2));
          L27:
        return;
    }
}
