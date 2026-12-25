// === dusk/cord/input/ChatEditor   (dusk/cord/input/ChatEditor.class)
abstract class ChatEditor extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$editor(class_332 class_332, int int, int int2, float float, CallbackInfo callbackInfo) {
            // stack=3 locals=6 len=5
        dusk/cord/ScHudInput.editor(class_332, int, int2);
        return;
    }
    
    private void sober$grab(class_11909 class_11909, boolean boolean, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=3 locals=4 len=16
        if (class_11909.method_74245() != 0) goto L31;
        if (dusk/cord/ScHudInput.grab((int) class_11909.comp_4798(), (int) class_11909.comp_4799()) == 0) goto L31;
        callbackInfoReturnable.setReturnValue(java/lang/Boolean.valueOf(1));
          L31:
        return;
    }
    
    private void sober$resize(double double, double double2, double double3, double double4, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=4 locals=10 len=12
        if (dusk/cord/ScHudInput.scroll((int) double, (int) double2, double4) == 0) goto L21;
        callbackInfoReturnable.setReturnValue(java/lang/Boolean.valueOf(1));
          L21:
        return;
    }
}
