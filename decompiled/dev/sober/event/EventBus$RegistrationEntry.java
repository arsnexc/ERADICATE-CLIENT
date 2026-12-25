// === dev/sober/event/EventBus$RegistrationEntry   (dev/sober/event/EventBus$RegistrationEntry.class)
final class EventBus$RegistrationEntry extends java/lang/Record {
    private final EventType type;
    private final ListenerHandle handle;
    
    private void <init>(EventType eventType, ListenerHandle listenerHandle) {
            // stack=2 locals=3 len=9
        super();
        this.type = eventType;
        this.handle = listenerHandle;
        return;
    }
    
     void register() {
            // stack=2 locals=1 len=6
        this.type.register(this.handle);
        return;
    }
    
     void unregister() {
            // stack=2 locals=1 len=6
        this.type.unregister(this.handle);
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
    
     ListenerHandle handle() {
            // stack=1 locals=1 len=3
        return this.handle;
    }
}
