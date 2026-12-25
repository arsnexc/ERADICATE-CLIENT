// === dusk/lighthooks/M1674   (dusk/lighthooks/M1674.class)
abstract class M1674 extends java/lang/Object {
    private int field_61740;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberGlow$radianceMask(class_1921 class_1921, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=4 len=11
        o3 = dusk/light/s.maskBuffer(this.field_61740, class_1921);
        if (o3 == null) goto L18;
        callbackInfoReturnable.setReturnValue(o3);
          L18:
        return;
    }
}
