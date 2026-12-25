// === dev/sober/event/impl/KeyInputEvent   (dev/sober/event/impl/KeyInputEvent.class)
final class KeyInputEvent extends dev/sober/event/CancellableEvent {
    static final CancellableEventType TYPE;
     int key;
     int scancode;
     int action;
     int mods;
    private static final KeyInputEvent INSTANCE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean dispatch(int int, int int2, int int3, int int4) {
            // stack=2 locals=4 len=25
        if (dev/sober/event/impl/KeyInputEvent.TYPE.hasPreListeners() != 0) goto L11;
        return 0;
          L11:
        dev/sober/event/impl/KeyInputEvent.INSTANCE.key = int;
        dev/sober/event/impl/KeyInputEvent.INSTANCE.scancode = int2;
        dev/sober/event/impl/KeyInputEvent.INSTANCE.action = int3;
        dev/sober/event/impl/KeyInputEvent.INSTANCE.mods = int4;
        dev/sober/event/impl/KeyInputEvent.INSTANCE.resetCancellation();
        dev/sober/event/impl/KeyInputEvent.TYPE.dispatch(dev/sober/event/impl/KeyInputEvent.INSTANCE);
        return dev/sober/event/impl/KeyInputEvent.INSTANCE.isCancelled();
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/CancellableEventType('KeyInputEvent');
        dev/sober/event/impl/KeyInputEvent.TYPE = new dev/sober/event/CancellableEventType('KeyInputEvent');
        new dev/sober/event/impl/KeyInputEvent();
        dev/sober/event/impl/KeyInputEvent.INSTANCE = new dev/sober/event/impl/KeyInputEvent();
        return;
    }
}
