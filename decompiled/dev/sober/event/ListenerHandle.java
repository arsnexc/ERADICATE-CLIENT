// === dev/sober/event/ListenerHandle   (dev/sober/event/ListenerHandle.class)
final class ListenerHandle extends java/lang/Record {
    private final EventType type;
    private final Stage stage;
    private final EventPriority priority;
    private final Object owner;
    private final Consumer callback;
    
     void <init>(EventType eventType, Stage stage, EventPriority eventPriority, Object object, Consumer consumer) {
            // stack=2 locals=6 len=18
        super();
        this.type = eventType;
        this.stage = stage;
        this.priority = eventPriority;
        this.owner = object;
        this.callback = consumer;
        return;
    }
    
     void unregister() {
            // stack=2 locals=1 len=5
        this.type.unregister(this);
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
    
     Object owner() {
            // stack=1 locals=1 len=3
        return this.owner;
    }
    
     Consumer callback() {
            // stack=1 locals=1 len=3
        return this.callback;
    }
}
