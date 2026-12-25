// === dusk/mix/CloudHook   (dusk/mix/CloudHook.class)
abstract class CloudHook extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void soberMinecraftClouds(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=2 len=6
        if (dusk/SkyMotion.hideClouds() == 0) goto L13;
        callbackInfoReturnable.setReturnValue(net/minecraft/class_4063.field_18162);
          L13:
        return;
    }
}
