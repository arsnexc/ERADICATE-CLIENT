// === dev/sober/mixin/feature/NoJumpDelayMixin   (dev/sober/mixin/feature/NoJumpDelayMixin.class)
abstract class NoJumpDelayMixin extends java/lang/Object {
    private int field_6228;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$noJumpDelay(class_1309 class_1309, int int, Operation operation) {
            // stack=5 locals=5 len=31
        o4 = dev/sober/modules/NoJumpDelay.active;
        if (o4 == null) goto L35;
        if (int <= this.field_6228) goto L35;
        if (class_1309 != net/minecraft/class_310.method_1551().field_1724) goto L35;
        int = o4.rearm(int);
          L35:
        /* new java/lang/Object[] */
        new array[0] = class_1309;
        new array[1] = java/lang/Integer.valueOf(int);
        2.call(new array);
        return;
    }
}
