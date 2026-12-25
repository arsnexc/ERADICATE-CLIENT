// === dev/sober/mixin/feature/PlayerMoveEventsMixin   (dev/sober/mixin/feature/PlayerMoveEventsMixin.class)
abstract class PlayerMoveEventsMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$onMove(class_1313 class_1313, class_243 class_243, Operation operation) {
            // stack=5 locals=4 len=23
        if (dev/sober/event/impl/PlayerMoveEvent.TYPE.hasListeners() != 0) goto L31;
        /* new java/lang/Object[] */
        new array[0] = class_1313;
        new array[1] = class_243;
        2.call(new array);
        goto L42;
          L31:
        dev/sober/event/impl/PlayerMoveEvent.move(class_243, [lambda: accept(operation, class_1313)]);
          L42:
        return;
    }
    
    private static /*syn*/ void lambda$sober$onMove$0(Operation operation, class_1313 class_1313, class_243 class_243) {
            // stack=5 locals=3 len=14
        /* new java/lang/Object[] */
        new array[0] = class_1313;
        new array[1] = class_243;
        2.call(new array);
        return;
    }
}
