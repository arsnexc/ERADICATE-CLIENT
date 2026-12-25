// === dev/sober/mixin/feature/SneakPlayerMixin   (dev/sober/mixin/feature/SneakPlayerMixin.class)
abstract class SneakPlayerMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private class_10185 sober$packetSneak(class_10185 class_10185) {
            // stack=9 locals=3 len=29
        o2 = dev/sober/modules/Sneak.active;
        if (o2 == null) goto L57;
        if (class_10185.comp_3164() != 0) goto L57;
        if (o2.doPacket() == 0) goto L57;
        new net/minecraft/class_10185(class_10185.comp_3159(), class_10185.comp_3160(), class_10185.comp_3161(), class_10185.comp_3162(), class_10185.comp_3163(), 1, class_10185.comp_3165());
        goto L58;
          L57:
          L58:
        return class_10185;
    }
}
