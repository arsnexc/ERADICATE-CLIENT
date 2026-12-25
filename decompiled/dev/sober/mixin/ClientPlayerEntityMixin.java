// === dev/sober/mixin/ClientPlayerEntityMixin   (dev/sober/mixin/ClientPlayerEntityMixin.class)
 class ClientPlayerEntityMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$phase(CallbackInfo callbackInfo) {
            // stack=2 locals=2 len=7
        if (dev/sober/modules/Boatfly.phasing() == 0) goto L14;
        ((net/minecraft/class_746) this).field_5960 = 1;
          L14:
        return;
    }
}
