// === dev/sober/mixin/feature/SneakInteractMixin   (dev/sober/mixin/feature/SneakInteractMixin.class)
abstract class SneakInteractMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static boolean sober$packetSneak(boolean boolean) {
            // stack=1 locals=2 len=15
        if (boolean == 0) goto L6;
        return 1;
          L6:
        o1 = dev/sober/modules/Sneak.active;
        if (o1 == null) goto L25;
        if (o1.doPacket() == 0) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
}
