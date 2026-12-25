// === dev/sober/event/ListenerList   (dev/sober/event/ListenerList.class)
final class ListenerList extends java/lang/Object {
    private static final Consumer[] NONE;
    private Consumer[] pre;
    private Consumer[] post;
    private final ListenerList$Handles preHandles;
    private final ListenerList$Handles postHandles;
    
     void <init>() {
            // stack=3 locals=1 len=19
        super();
        this.pre = dev/sober/event/ListenerList.none();
        this.post = dev/sober/event/ListenerList.none();
        new dev/sober/event/ListenerList$Handles();
        this.preHandles = new dev/sober/event/ListenerList$Handles();
        new dev/sober/event/ListenerList$Handles();
        this.postHandles = new dev/sober/event/ListenerList$Handles();
        return;
    }
    
    synchronized void register(ListenerHandle listenerHandle) {
            // stack=4 locals=2 len=22
        if (listenerHandle.stage() != dev/sober/event/Stage.PRE) goto L29;
        this.pre = this.preHandles.insert(this.pre, listenerHandle);
        goto L45;
          L29:
        this.post = this.postHandles.insert(this.post, listenerHandle);
          L45:
        return;
    }
    
    synchronized void unregister(ListenerHandle listenerHandle) {
            // stack=4 locals=2 len=22
        if (listenerHandle.stage() != dev/sober/event/Stage.PRE) goto L29;
        this.pre = this.preHandles.remove(this.pre, listenerHandle);
        goto L45;
          L29:
        this.post = this.postHandles.remove(this.post, listenerHandle);
          L45:
        return;
    }
    
     void dispatchPre(Event event) {
            // stack=4 locals=5 len=28
        o2 = this.pre;
        i3 = 0;
          L7:
        if (i3 >= o2.length) goto L49;
        o2[i3].accept(event);
        goto L43;
        o4 = <stack-empty>;
        dev/sober/event/ListenerErrorReporter.report(this.handleOf(dev/sober/event/Stage.PRE, o2[i3]), event, o4);
          L43:
        i3 += 1;
        goto L7;
          L49:
        return;
    }
    
     void dispatchPost(Event event) {
            // stack=4 locals=5 len=28
        o2 = this.post;
        i3 = 0;
          L7:
        if (i3 >= o2.length) goto L49;
        o2[i3].accept(event);
        goto L43;
        o4 = <stack-empty>;
        dev/sober/event/ListenerErrorReporter.report(this.handleOf(dev/sober/event/Stage.POST, o2[i3]), event, o4);
          L43:
        i3 += 1;
        goto L7;
          L49:
        return;
    }
    
     Consumer[] preCallbacks() {
            // stack=1 locals=1 len=3
        return this.pre;
    }
    
     Consumer[] postCallbacks() {
            // stack=1 locals=1 len=3
        return this.post;
    }
    
    synchronized ListenerHandle handleOf(Stage stage, Consumer consumer) {
            // stack=7 locals=4 len=30
        if (stage != dev/sober/event/Stage.PRE) goto L22;
        goto L34;
          L22:
          L34:
        o3 = this.postHandles.of(this.post, consumer);
        if (o3 == null) goto L43;
        goto L57;
          L43:
        new dev/sober/event/ListenerHandle(null, stage, dev/sober/event/EventPriority.NORMAL, null, consumer);
          L57:
        return new dev/sober/event/ListenerHandle(null, stage, dev/sober/event/EventPriority.NORMAL, null, consumer);
    }
    
    private static Consumer[] none() {
            // stack=1 locals=0 len=2
        return dev/sober/event/ListenerList.NONE;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=4
        /* new java/util/function/Consumer[] */
        dev/sober/event/ListenerList.NONE = new array;
        return;
    }
}
