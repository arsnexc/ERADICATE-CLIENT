// === dev/sober/event/EventType   (dev/sober/event/EventType.class)
 class EventType extends java/lang/Object {
    protected final ListenerList list;
    private final String name;
    
     void <init>() {
            // stack=2 locals=1 len=4
        this('unnamed');
        return;
    }
    
     void <init>(String s) {
            // stack=3 locals=2 len=11
        super();
        new dev/sober/event/ListenerList();
        this.list = new dev/sober/event/ListenerList();
        this.name = s;
        return;
    }
    
    final String name() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
     void register(ListenerHandle listenerHandle) {
            // stack=2 locals=2 len=5
        this.list.register(listenerHandle);
        return;
    }
    
     void unregister(ListenerHandle listenerHandle) {
            // stack=2 locals=2 len=5
        this.list.unregister(listenerHandle);
        return;
    }
    
     ListenerHandle listen(Object object, Consumer consumer) {
            // stack=5 locals=3 len=7
        return this.listen(object, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.NORMAL, consumer);
    }
    
     ListenerHandle listen(Object object, EventPriority eventPriority, Consumer consumer) {
            // stack=5 locals=4 len=7
        return this.listen(object, dev/sober/event/Stage.PRE, eventPriority, consumer);
    }
    
     ListenerHandle listen(Object object, Stage stage, EventPriority eventPriority, Consumer consumer) {
            // stack=7 locals=6 len=14
        new dev/sober/event/ListenerHandle(this, stage, eventPriority, object, consumer);
        o5 = new dev/sober/event/ListenerHandle(this, stage, eventPriority, object, consumer);
        this.register(o5);
        return o5;
    }
    
     boolean hasPreListeners() {
            // stack=1 locals=1 len=9
        if (this.list.preCallbacks().length == 0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
     boolean hasPostListeners() {
            // stack=1 locals=1 len=9
        if (this.list.postCallbacks().length == 0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
     boolean hasListeners() {
            // stack=1 locals=1 len=10
        if (this.hasPreListeners() != 0) goto L14;
        if (this.hasPostListeners() == 0) goto L18;
          L14:
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    final void dispatch(Event event) {
            // stack=2 locals=2 len=4
        this.dispatchPre(event);
        return;
    }
    
     void dispatchPre(Event event) {
            // stack=2 locals=2 len=5
        this.list.dispatchPre(event);
        return;
    }
    
     void dispatchPost(Event event) {
            // stack=2 locals=2 len=5
        this.list.dispatchPost(event);
        return;
    }
}
