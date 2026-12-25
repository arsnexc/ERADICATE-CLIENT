// === dusk/lighthooks/Hit   (dusk/lighthooks/Hit.class)
abstract class Hit extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$lightHit(class_8143 class_8143, CallbackInfo callbackInfo) {
            // stack=3 locals=4 len=18
        o3 = net/minecraft/class_310.method_1551().field_1687;
        if (o3 == null) goto L39;
        if (dusk/ItemGlow.RADIANCE.enabled() == 0) goto L39;
        dusk/light/s.onDamage(o3.method_8469(class_8143.comp_1267()), class_8143.comp_1269(), class_8143.comp_1270());
          L39:
        return;
    }
}
