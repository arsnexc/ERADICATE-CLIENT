// === dev/sober/event/impl/Render3DEvent   (dev/sober/event/impl/Render3DEvent.class)
final class Render3DEvent extends dev/sober/event/Event {
    static final EventType TYPE;
     float partialTick;
     class_4604 frustum;
    private static final Render3DEvent INSTANCE;
    private static boolean rendering;
    private static long frame;
    private static long lastDurationNanos;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void dispatch(float float) {
            // stack=2 locals=1 len=4
        dev/sober/event/impl/Render3DEvent.dispatch(float, null);
        return;
    }
    
    static void dispatch(float float, class_4604 class_4604) {
            // stack=4 locals=5 len=60
        if (dev/sober/event/impl/Render3DEvent.TYPE.hasListeners() != 0) goto L16;
        dev/sober/event/impl/Render3DEvent.lastDurationNanos = 0L;
        goto L134;
          L16:
        if (dev/sober/event/impl/Render3DEvent.rendering == 0) goto L32;
        new java/lang/IllegalStateException('Render3DEvent cannot be nested');
        throw new java/lang/IllegalStateException('Render3DEvent cannot be nested');
          L32:
        dev/sober/event/impl/Render3DEvent.rendering = 1;
        l2 = java/lang/System.nanoTime();
        dev/sober/event/impl/Render3DEvent.INSTANCE.partialTick = float;
        dev/sober/event/impl/Render3DEvent.INSTANCE.frustum = class_4604;
        dev/sober/event/impl/Render3DEvent.TYPE.dispatchPre(dev/sober/event/impl/Render3DEvent.INSTANCE);
        dev/sober/event/impl/Render3DEvent.TYPE.dispatchPost(dev/sober/event/impl/Render3DEvent.INSTANCE);
        dev/sober/event/impl/Render3DEvent.INSTANCE.frustum = null;
        dev/sober/event/impl/Render3DEvent.lastDurationNanos = java/lang/System.nanoTime() - l2;
        dev/sober/event/impl/Render3DEvent.frame = dev/sober/event/impl/Render3DEvent.frame + 1L;
        dev/sober/event/impl/Render3DEvent.rendering = 0;
        goto L134;
        o4 = <stack-empty>;
        dev/sober/event/impl/Render3DEvent.INSTANCE.frustum = null;
        dev/sober/event/impl/Render3DEvent.lastDurationNanos = java/lang/System.nanoTime() - l2;
        dev/sober/event/impl/Render3DEvent.frame = dev/sober/event/impl/Render3DEvent.frame + 1L;
        dev/sober/event/impl/Render3DEvent.rendering = 0;
        throw o4;
          L134:
        return;
    }
    
    static long frame() {
            // stack=2 locals=0 len=2
        return dev/sober/event/impl/Render3DEvent.frame;
    }
    
    static long lastDurationNanos() {
            // stack=2 locals=0 len=2
        return dev/sober/event/impl/Render3DEvent.lastDurationNanos;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=10
        new dev/sober/event/EventType('Render3DEvent');
        dev/sober/event/impl/Render3DEvent.TYPE = new dev/sober/event/EventType('Render3DEvent');
        new dev/sober/event/impl/Render3DEvent();
        dev/sober/event/impl/Render3DEvent.INSTANCE = new dev/sober/event/impl/Render3DEvent();
        return;
    }
}
