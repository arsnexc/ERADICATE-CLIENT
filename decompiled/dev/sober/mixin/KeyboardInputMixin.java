// === dev/sober/mixin/KeyboardInputMixin   (dev/sober/mixin/KeyboardInputMixin.class)
abstract class KeyboardInputMixin extends net/minecraft/class_744 {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$boatControls(CallbackInfo callbackInfo) {
            // stack=10 locals=3 len=22
        if (dev/sober/modules/Boatfly.controlling() == 0) goto L43;
        o2 = this.field_54155;
        new net/minecraft/class_10185(o2.comp_3159(), o2.comp_3160(), o2.comp_3161(), o2.comp_3162(), 0, dev/sober/modules/Boatfly.exitPressed(), 0);
        this.field_54155 = new net/minecraft/class_10185(o2.comp_3159(), o2.comp_3160(), o2.comp_3161(), o2.comp_3162(), 0, dev/sober/modules/Boatfly.exitPressed(), 0);
          L43:
        return;
    }
}
