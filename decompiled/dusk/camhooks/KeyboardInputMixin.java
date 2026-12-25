// === dusk/camhooks/KeyboardInputMixin   (dusk/camhooks/KeyboardInputMixin.class)
abstract class KeyboardInputMixin extends net/minecraft/class_744 {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$freezePlayer(CallbackInfo callbackInfo) {
            // stack=2 locals=3 len=16
        o2 = ((dev/sober/modules/Freecam) dusk/Cameras.lookup(dev/sober/SoberClient.MODULES, class dev/sober/modules/Freecam));
        if (o2.isActive() == 0) goto L34;
        this.field_54155 = o2.frozenInput();
        this.field_55868 = net/minecraft/class_241.field_1340;
          L34:
        return;
    }
}
