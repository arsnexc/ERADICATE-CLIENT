// === dusk/cord/input/ClearFog   (dusk/cord/input/ClearFog.class)
abstract class ClearFog extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberClear(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=3 len=18
        o2 = ((net/minecraft/class_5636) callbackInfoReturnable.getReturnValue());
        if (o2 != net/minecraft/class_5636.field_27886) goto L21;
        if (dusk/cord/ClearView.on() != 0) goto L34;
          L21:
        if (o2 != net/minecraft/class_5636.field_27885) goto L41;
        if (dusk/cord/ClearView.lava() == 0) goto L41;
          L34:
        callbackInfoReturnable.setReturnValue(net/minecraft/class_5636.field_60563);
          L41:
        return;
    }
}
