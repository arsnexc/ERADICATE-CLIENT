// === dev/sober/event/ListenerErrorReporter   (dev/sober/event/ListenerErrorReporter.class)
final class ListenerErrorReporter extends java/lang/Object {
    private static final int FULL_TRACE_LIMIT;
    private static final int SUMMARY_INTERVAL;
    private static final Map failureCounts;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static synchronized void report(ListenerHandle listenerHandle, Event event, Exception exception) {
            // stack=6 locals=5 len=54
        i3 = ((java/lang/Integer) dev/sober/event/ListenerErrorReporter.failureCounts.merge(listenerHandle, java/lang/Integer.valueOf(1), [lambda: apply()])).intValue();
        if (listenerHandle.owner() != null) goto L37;
        goto L47;
          L37:
          L47:
        o4 = listenerHandle.owner().getClass().getName();
        if (i3 > 4) goto L96;
        java/lang/System.err.println([lambda: makeConcatWithConstants(i3, o4, event.getClass().getSimpleName(), java/lang/String.valueOf(listenerHandle.stage()), java/lang/String.valueOf(listenerHandle.priority()))]);
        exception.printStackTrace();
        goto L129;
          L96:
        if (i3 % 256 != 0) goto L129;
        java/lang/System.err.println([lambda: makeConcatWithConstants(i3, o4, event.getClass().getSimpleName(), java/lang/String.valueOf(exception))]);
          L129:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/IdentityHashMap();
        dev/sober/event/ListenerErrorReporter.failureCounts = new java/util/IdentityHashMap();
        return;
    }
}
