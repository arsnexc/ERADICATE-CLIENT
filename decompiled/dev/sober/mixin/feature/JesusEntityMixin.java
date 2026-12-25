// === dev/sober/mixin/feature/JesusEntityMixin   (dev/sober/mixin/feature/JesusEntityMixin.class)
abstract class JesusEntityMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$jesusAboveBubbleColumn(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=3
        this.sober$jesusMarkBubbleColumn();
        return;
    }
    
    private void sober$jesusInsideBubbleColumn(CallbackInfo callbackInfo) {
            // stack=1 locals=2 len=3
        this.sober$jesusMarkBubbleColumn();
        return;
    }
    
    private void sober$jesusMarkBubbleColumn() {
            // stack=2 locals=2 len=11
        o1 = dev/sober/modules/Jesus.active;
        if (o1 == null) goto L22;
        if (this != net/minecraft/class_310.method_1551().field_1724) goto L22;
        o1.markInBubbleColumn();
          L22:
        return;
    }
}
