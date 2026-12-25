// === dev/sober/event/CancellableEvent   (dev/sober/event/CancellableEvent.class)
abstract class CancellableEvent extends dev/sober/event/Event {
     boolean cancelled;
     boolean postStage;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    final void setCancelled(boolean boolean) {
            // stack=2 locals=2 len=7
        if (this.postStage != 0) goto L12;
        this.cancelled = boolean;
          L12:
        return;
    }
    
    final boolean isCancelled() {
            // stack=1 locals=1 len=3
        return this.cancelled;
    }
    
    protected void resetCancellation() {
            // stack=2 locals=1 len=7
        this.cancelled = 0;
        this.postStage = 0;
        return;
    }
}
