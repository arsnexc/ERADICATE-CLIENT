// === dev/sober/event/Event   (dev/sober/event/Event.class)
abstract class Event extends java/lang/Object {
     boolean pooledValid;
    
     void <init>() {
            // stack=2 locals=1 len=6
        super();
        this.pooledValid = 1;
        return;
    }
    
    final void checkValid() {
            // stack=0 locals=1 len=1
        return;
    }
}
