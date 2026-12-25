// === dev/sober/mixin/feature/VelocityMixin   (dev/sober/mixin/feature/VelocityMixin.class)
abstract class VelocityMixin extends java/lang/Object {
    private class_243 sober$velocityBefore;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$scaleKnockback(class_2743 class_2743, CallbackInfo callbackInfo) {
            // stack=2 locals=3 len=6
        dev/sober/modules/Velocity.onKnockback(class_2743.method_11818(), class_2743.method_73085());
        return;
    }
    
    private void sober$beforeExplosion(class_2664 class_2664, CallbackInfo callbackInfo) {
            // stack=2 locals=4 len=12
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if (o3 != null) goto L16;
        goto L20;
          L16:
          L20:
        null.sober$velocityBefore = o3.method_18798();
        return;
    }
    
    private void sober$afterExplosion(class_2664 class_2664, CallbackInfo callbackInfo) {
            // stack=3 locals=4 len=23
        o3 = net/minecraft/class_310.method_1551().field_1724;
        if (o3 == null) goto L48;
        if (this.sober$velocityBefore == null) goto L48;
        if (class_2664.comp_2884().isEmpty() != 0) goto L48;
        o3.method_18799(dev/sober/modules/Velocity.onExplosion(this.sober$velocityBefore, o3.method_18798()));
        this.sober$velocityBefore = null;
          L48:
        return;
    }
}
