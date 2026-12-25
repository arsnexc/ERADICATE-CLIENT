// === dev/sober/event/EventBus$HandlerSpec   (dev/sober/event/EventBus$HandlerSpec.class)
final class EventBus$HandlerSpec extends java/lang/Record {
    private final EventType type;
    private final Stage stage;
    private final EventPriority priority;
    private final MethodHandle listenerFactory;
    private final Listener staticListener;
    
    private void <init>(EventType eventType, Stage stage, EventPriority eventPriority, MethodHandle methodHandle, Listener listener) {
            // stack=2 locals=6 len=18
        super();
        this.type = eventType;
        this.stage = stage;
        this.priority = eventPriority;
        this.listenerFactory = methodHandle;
        this.staticListener = listener;
        return;
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     EventType type() {
            // stack=1 locals=1 len=3
        return this.type;
    }
    
     Stage stage() {
            // stack=1 locals=1 len=3
        return this.stage;
    }
    
     EventPriority priority() {
            // stack=1 locals=1 len=3
        return this.priority;
    }
    
     MethodHandle listenerFactory() {
            // stack=1 locals=1 len=3
        return this.listenerFactory;
    }
    
     Listener staticListener() {
            // stack=1 locals=1 len=3
        return this.staticListener;
    }
}
