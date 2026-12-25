// === dev/sober/util/ExactDensity   (dev/sober/util/ExactDensity.class)
final class ExactDensity extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static class_6910 of(class_6910 class_6910) {
            // stack=2 locals=1 len=4
        return class_6910.method_40469([lambda: apply()]);
    }
    
    private static long key(int int, int int2, int int3) {
            // stack=6 locals=3 len=19
        return (long) int & 67108863 << 38 | (long) int2 & 4095 << 26 | (long) int3 & 67108863;
    }
    
    private static double lerp(double double, double double2, double double3) {
            // stack=6 locals=6 len=8
        return double2 + double3 - double2 * double;
    }
    
    private static /*syn*/ class_6910 lambda$of$0(class_6910 class_6910) {
            // stack=3 locals=5 len=43
        if ((class_6910 instanceof net/minecraft/class_6916$class_6927) == 0) goto L87;
        o1 = ((net/minecraft/class_6916$class_6927) class_6910);
        o2 = o1.comp_383();
        if ((o2 instanceof net/minecraft/class_3542) == 0) goto L40;
        o4 = ((net/minecraft/class_3542) o2);
        goto L44;
          L40:
          L44:
        o3 = java/lang/String.valueOf(o2);
        if ('interpolated'.equals(o3) == 0) goto L66;
        new dev/sober/util/ExactDensity$Interpolated(o1.comp_469());
        return new dev/sober/util/ExactDensity$Interpolated(o1.comp_469());
          L66:
        if ('flat_cache'.equals(o3) == 0) goto L87;
        new dev/sober/util/ExactDensity$Flat(o1.comp_469());
        return new dev/sober/util/ExactDensity$Flat(o1.comp_469());
          L87:
        return class_6910;
    }
}
