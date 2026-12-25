// === dev/sober/mixin/feature/SneakInputMixin   (dev/sober/mixin/feature/SneakInputMixin.class)
abstract class SneakInputMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$forceSneak(CallbackInfo callbackInfo) {
            // stack=10 locals=5 len=35
        o2 = dev/sober/modules/Sneak.active;
        if (o2 == null) goto L76;
        if (o2.doVanilla() == 0) goto L76;
        o3 = ((net/minecraft/class_744) this);
        o4 = o3.field_54155;
        if (o4.comp_3164() != 0) goto L76;
        new net/minecraft/class_10185(o4.comp_3159(), o4.comp_3160(), o4.comp_3161(), o4.comp_3162(), o4.comp_3163(), 1, o4.comp_3165());
        o3.field_54155 = new net/minecraft/class_10185(o4.comp_3159(), o4.comp_3160(), o4.comp_3161(), o4.comp_3162(), o4.comp_3163(), 1, o4.comp_3165());
          L76:
        return;
    }
}
