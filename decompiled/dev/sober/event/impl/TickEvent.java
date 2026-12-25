// === dev/sober/event/impl/TickEvent   (dev/sober/event/impl/TickEvent.class)
final class TickEvent extends dev/sober/event/Event {
    static final EventType TYPE;
    private static final TickEvent INSTANCE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void dispatch() {
            // stack=2 locals=0 len=4
        dev/sober/event/impl/TickEvent.TYPE.dispatch(dev/sober/event/impl/TickEvent.INSTANCE);
        return;
    }
    
    static void dispatchPost() {
            // stack=2 locals=0 len=4
        dev/sober/event/impl/TickEvent.TYPE.dispatchPost(dev/sober/event/impl/TickEvent.INSTANCE);
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/EventType('TickEvent');
        dev/sober/event/impl/TickEvent.TYPE = new dev/sober/event/EventType('TickEvent');
        new dev/sober/event/impl/TickEvent();
        dev/sober/event/impl/TickEvent.INSTANCE = new dev/sober/event/impl/TickEvent();
        return;
    }
}
