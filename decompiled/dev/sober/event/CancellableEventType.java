// === dev/sober/event/CancellableEventType   (dev/sober/event/CancellableEventType.class)
 class CancellableEventType extends dev/sober/event/EventType {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void <init>(String s) {
            // stack=2 locals=2 len=4
        super(s);
        return;
    }
    
     void dispatchPre(CancellableEvent cancellableEvent) {
            // stack=2 locals=2 len=5
        dev/sober/event/CancellableEventType.dispatchPreCancellable(this.list, cancellableEvent);
        return;
    }
    
     void dispatchPost(CancellableEvent cancellableEvent) {
            // stack=2 locals=2 len=5
        dev/sober/event/CancellableEventType.dispatchPostGuarded(this.list, cancellableEvent);
        return;
    }
    
    static void dispatchPreCancellable(ListenerList listenerList, CancellableEvent cancellableEvent) {
            // stack=4 locals=5 len=32
        o2 = listenerList.preCallbacks();
        i3 = 0;
          L7:
        if (i3 >= o2.length) goto L59;
        o2[i3].accept(cancellableEvent);
        goto L43;
        o4 = <stack-empty>;
        dev/sober/event/ListenerErrorReporter.report(listenerList.handleOf(dev/sober/event/Stage.PRE, o2[i3]), cancellableEvent, o4);
          L43:
        if (cancellableEvent.cancelled == 0) goto L53;
        goto L59;
          L53:
        i3 += 1;
        goto L7;
          L59:
        return;
    }
    
    static void dispatchPostGuarded(ListenerList listenerList, CancellableEvent cancellableEvent) {
            // stack=2 locals=3 len=17
        cancellableEvent.postStage = 1;
        listenerList.dispatchPost(cancellableEvent);
        cancellableEvent.postStage = 0;
        goto L26;
        o2 = <stack-empty>;
        cancellableEvent.postStage = 0;
        throw o2;
          L26:
        return;
    }
    
    /*syn*/ /*bridge*/ void dispatchPost(Event event) {
            // stack=2 locals=2 len=5
        this.dispatchPost(((dev/sober/event/CancellableEvent) event));
        return;
    }
    
    /*syn*/ /*bridge*/ void dispatchPre(Event event) {
            // stack=2 locals=2 len=5
        this.dispatchPre(((dev/sober/event/CancellableEvent) event));
        return;
    }
}
