// === dev/sober/mixin/feature/TridentBoostMixin   (dev/sober/mixin/feature/TridentBoostMixin.class)
abstract class TridentBoostMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$tridentBoostPush(class_1657 class_1657, double double, double double2, double double3, Operation operation) {
            // stack=8 locals=11 len=33
        d9 = dev/sober/modules/TridentBoost.riptideMultiplier();
        /* new java/lang/Object[] */
        new array[0] = class_1657;
        new array[1] = java/lang/Double.valueOf(double * d9);
        new array[2] = java/lang/Double.valueOf(double2 * d9);
        new array[3] = java/lang/Double.valueOf(double3 * d9);
        4.call(new array);
        return;
    }
    
    private boolean sober$tridentBoostUseOutOfWater(boolean boolean) {
            // stack=1 locals=2 len=8
        if (boolean != 0) goto L10;
        if (dev/sober/modules/TridentBoost.allowOutOfWater() == 0) goto L14;
          L10:
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    private boolean sober$tridentBoostReleaseOutOfWater(boolean boolean) {
            // stack=1 locals=2 len=8
        if (boolean != 0) goto L10;
        if (dev/sober/modules/TridentBoost.allowOutOfWater() == 0) goto L14;
          L10:
        goto L15;
          L14:
          L15:
        return 0;
    }
}
