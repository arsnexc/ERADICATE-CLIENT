// === dev/sober/event/impl/PlayerAttackEntityEvent   (dev/sober/event/impl/PlayerAttackEntityEvent.class)
final class PlayerAttackEntityEvent extends dev/sober/event/CancellableEvent {
    static final CancellableEventType TYPE;
     class_1297 target;
    private static final PlayerAttackEntityEvent INSTANCE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean dispatch(class_1297 class_1297) {
            // stack=2 locals=2 len=21
        if (dev/sober/event/impl/PlayerAttackEntityEvent.TYPE.hasPreListeners() != 0) goto L11;
        return 0;
          L11:
        dev/sober/event/impl/PlayerAttackEntityEvent.INSTANCE.target = class_1297;
        dev/sober/event/impl/PlayerAttackEntityEvent.INSTANCE.resetCancellation();
        dev/sober/event/impl/PlayerAttackEntityEvent.TYPE.dispatch(dev/sober/event/impl/PlayerAttackEntityEvent.INSTANCE);
        i1 = dev/sober/event/impl/PlayerAttackEntityEvent.INSTANCE.isCancelled();
        dev/sober/event/impl/PlayerAttackEntityEvent.INSTANCE.target = null;
        return i1;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/CancellableEventType('PlayerAttackEntityEvent');
        dev/sober/event/impl/PlayerAttackEntityEvent.TYPE = new dev/sober/event/CancellableEventType('PlayerAttackEntityEvent');
        new dev/sober/event/impl/PlayerAttackEntityEvent();
        dev/sober/event/impl/PlayerAttackEntityEvent.INSTANCE = new dev/sober/event/impl/PlayerAttackEntityEvent();
        return;
    }
}
