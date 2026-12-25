// === dusk/playerhooks/TabRole   (dusk/playerhooks/TabRole.class)
abstract class TabRole extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$previewRole(class_640 class_640, CallbackInfoReturnable callbackInfoReturnable) {
            // stack=2 locals=5 len=15
        o3 = ((net/minecraft/class_2561) callbackInfoReturnable.getReturnValue());
        o4 = dusk/PlayerTools.label(class_640, o3);
        if (o3 == o4) goto L27;
        callbackInfoReturnable.setReturnValue(o4);
          L27:
        return;
    }
}
