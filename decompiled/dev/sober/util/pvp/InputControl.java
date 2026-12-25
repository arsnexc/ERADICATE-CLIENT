// === dev/sober/util/pvp/InputControl   (dev/sober/util/pvp/InputControl.class)
final class InputControl extends java/lang/Object {
    private static boolean dropSprint;
    private static boolean releaseForward;
    private static boolean backward;
    private static boolean jump;
    private static boolean idle;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void dropSprint() {
            // stack=1 locals=0 len=3
        dev/sober/util/pvp/InputControl.dropSprint = 1;
        return;
    }
    
    static void releaseForward(boolean boolean) {
            // stack=2 locals=1 len=7
        dev/sober/util/pvp/InputControl.releaseForward = 1;
        dev/sober/util/pvp/InputControl.backward = dev/sober/util/pvp/InputControl.backward | boolean;
        return;
    }
    
    static void jump() {
            // stack=1 locals=0 len=3
        dev/sober/util/pvp/InputControl.jump = 1;
        return;
    }
    
    static void idle() {
            // stack=1 locals=0 len=3
        dev/sober/util/pvp/InputControl.idle = 1;
        return;
    }
    
    static class_10185 shape(class_746 class_746, class_10185 class_10185) {
            // stack=9 locals=8 len=111
        i2 = class_10185.comp_3159();
        i3 = class_10185.comp_3160();
        i4 = class_10185.comp_3161();
        i5 = class_10185.comp_3162();
        i6 = class_10185.comp_3163();
        if (class_10185.comp_3165() != 0) goto L41;
        if (dev/sober/modules/Sprint.holding() == 0) goto L45;
          L41:
        goto L46;
          L45:
          L46:
        i7 = 0;
        if (dev/sober/util/pvp/InputControl.idle == 0) goto L70;
        i7 = 0;
        i6 = 0;
        i5 = 0;
        i4 = 0;
        i3 = 0;
        i2 = 0;
          L70:
        if (dev/sober/util/pvp/InputControl.releaseForward == 0) goto L90;
        if (dev/sober/util/pvp/InputControl.idle != 0) goto L90;
        i2 = 0;
        i3 = i3 | dev/sober/util/pvp/InputControl.backward;
          L90:
        if (dev/sober/util/pvp/InputControl.jump == 0) goto L105;
        if (dev/sober/util/pvp/InputControl.idle != 0) goto L105;
        i6 = 1;
          L105:
        if (dev/sober/util/pvp/InputControl.dropSprint != 0) goto L117;
        if (dev/sober/util/pvp/InputControl.idle == 0) goto L125;
          L117:
        i7 = 0;
        class_746.method_5728(0);
          L125:
        dev/sober/util/pvp/InputControl.idle = 0;
        dev/sober/util/pvp/InputControl.jump = 0;
        dev/sober/util/pvp/InputControl.backward = 0;
        dev/sober/util/pvp/InputControl.releaseForward = 0;
        dev/sober/util/pvp/InputControl.dropSprint = 0;
        if (i2 != class_10185.comp_3159()) goto L201;
        if (i3 != class_10185.comp_3160()) goto L201;
        if (i4 != class_10185.comp_3161()) goto L201;
        if (i5 != class_10185.comp_3162()) goto L201;
        if (i6 != class_10185.comp_3163()) goto L201;
        if (i7 != class_10185.comp_3165()) goto L201;
        goto L222;
          L201:
        new net/minecraft/class_10185(i2, i3, i4, i5, i6, class_10185.comp_3164(), i7);
          L222:
        return new net/minecraft/class_10185(i2, i3, i4, i5, i6, class_10185.comp_3164(), i7);
    }
}
