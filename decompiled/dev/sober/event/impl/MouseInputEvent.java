// === dev/sober/event/impl/MouseInputEvent   (dev/sober/event/impl/MouseInputEvent.class)
final class MouseInputEvent extends dev/sober/event/CancellableEvent {
    static final CancellableEventType TYPE;
     long window;
     int button;
     int action;
     int mods;
    private static final MouseInputEvent INSTANCE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean dispatch(long long, int int, int int2, int int3) {
            // stack=3 locals=5 len=25
        if (dev/sober/event/impl/MouseInputEvent.TYPE.hasPreListeners() != 0) goto L11;
        return 0;
          L11:
        dev/sober/event/impl/MouseInputEvent.INSTANCE.window = long;
        dev/sober/event/impl/MouseInputEvent.INSTANCE.button = int;
        dev/sober/event/impl/MouseInputEvent.INSTANCE.action = int2;
        dev/sober/event/impl/MouseInputEvent.INSTANCE.mods = int3;
        dev/sober/event/impl/MouseInputEvent.INSTANCE.resetCancellation();
        dev/sober/event/impl/MouseInputEvent.TYPE.dispatch(dev/sober/event/impl/MouseInputEvent.INSTANCE);
        return dev/sober/event/impl/MouseInputEvent.INSTANCE.isCancelled();
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/CancellableEventType('MouseInputEvent');
        dev/sober/event/impl/MouseInputEvent.TYPE = new dev/sober/event/CancellableEventType('MouseInputEvent');
        new dev/sober/event/impl/MouseInputEvent();
        dev/sober/event/impl/MouseInputEvent.INSTANCE = new dev/sober/event/impl/MouseInputEvent();
        return;
    }
}
