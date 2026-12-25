// === dev/sober/event/impl/PlayerMoveEvent   (dev/sober/event/impl/PlayerMoveEvent.class)
final class PlayerMoveEvent extends dev/sober/event/CancellableEvent {
    static final PooledCancellableEventType TYPE;
     double x;
     double y;
     double z;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void move(class_243 class_243, Consumer consumer) {
            // stack=8 locals=5 len=103
        if (dev/sober/event/impl/PlayerMoveEvent.TYPE.hasListeners() != 0) goto L19;
        consumer.accept(class_243);
        goto L228;
          L19:
        o2 = ((dev/sober/event/impl/PlayerMoveEvent) dev/sober/event/impl/PlayerMoveEvent.TYPE.pool.acquire());
        o2.x = class_243.field_1352;
        o2.y = class_243.field_1351;
        o2.z = class_243.field_1350;
        o2.resetCancellation();
        dev/sober/event/impl/PlayerMoveEvent.TYPE.dispatchPre(o2);
        if (o2.isCancelled() == 0) goto L85;
        dev/sober/event/impl/PlayerMoveEvent.TYPE.pool.release(o2);
        return;
          L85:
        if (java/lang/Double.isFinite(o2.x) == 0) goto L115;
        if (java/lang/Double.isFinite(o2.y) == 0) goto L115;
        if (java/lang/Double.isFinite(o2.z) != 0) goto L126;
          L115:
        dev/sober/event/impl/PlayerMoveEvent.TYPE.pool.release(o2);
        return;
          L126:
        if (Double.compare(o2.x, class_243.field_1352) != 0) goto L166;
        if (Double.compare(o2.y, class_243.field_1351) != 0) goto L166;
        if (Double.compare(o2.z, class_243.field_1350) != 0) goto L166;
        goto L185;
          L166:
        new net/minecraft/class_243(o2.x, o2.y, o2.z);
          L185:
        o3 = new net/minecraft/class_243(o2.x, o2.y, o2.z);
        consumer.accept(o3);
        dev/sober/event/impl/PlayerMoveEvent.TYPE.dispatchPost(o2);
        dev/sober/event/impl/PlayerMoveEvent.TYPE.pool.release(o2);
        goto L228;
        o4 = class_243;
        dev/sober/event/impl/PlayerMoveEvent.TYPE.pool.release(o2);
        throw o4;
          L228:
        return;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=8
        new dev/sober/event/PooledCancellableEventType('PlayerMoveEvent', [lambda: get()], 16);
        dev/sober/event/impl/PlayerMoveEvent.TYPE = new dev/sober/event/PooledCancellableEventType('PlayerMoveEvent', [lambda: get()], 16);
        return;
    }
}
