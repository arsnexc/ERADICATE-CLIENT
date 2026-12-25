// === dusk/mix/Shine   (dusk/mix/Shine.class)
abstract class Shine extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void shine(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=3 locals=3 len=37
        if (dusk/LiveGlint.sample(this) == 0) goto L15;
        callbackInfoReturnable.setReturnValue(java/lang/Boolean.TRUE);
        return;
          L15:
        i2 = dusk/Dusk.mode(0);
        if (i2 >= 0) goto L25;
        return;
          L25:
        if (i2 == 0) goto L61;
        if (i2 != 1) goto L65;
        if (net/minecraft/class_7923.field_41178.method_10221(((net/minecraft/class_1799) this).method_7909()).method_12832().endsWith('_sword') == 0) goto L65;
          L61:
        goto L66;
          L65:
          L66:
        1.setReturnValue(java/lang/Boolean.valueOf(dusk/GlintFilter.allow(0, ((net/minecraft/class_1799) this))));
        return;
    }
}
