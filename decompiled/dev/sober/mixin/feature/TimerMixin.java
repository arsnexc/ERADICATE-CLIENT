// === dev/sober/mixin/feature/TimerMixin   (dev/sober/mixin/feature/TimerMixin.class)
abstract class TimerMixin extends java/lang/Object {
    private float field_51958;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$speedTimer(long long, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=3 locals=5 len=13
        f4 = dev/sober/modules/Speed.timerMultiplier;
        if (Float.compare(f4, 1.0f) == 0) goto L23;
        this.field_51958 = this.field_51958 * f4;
          L23:
        return;
    }
}
