// === dev/sober/mixin/EntityMixin   (dev/sober/mixin/EntityMixin.class)
 class EntityMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$move(class_1313 class_1313, class_243 class_243, CallbackInfo callbackInfo) {
            // stack=2 locals=4 len=8
        if (dev/sober/modules/Boatfly.move(((net/minecraft/class_1297) this), class_1313) == 0) goto L15;
        callbackInfo.cancel();
          L15:
        return;
    }
}
