// === dev/sober/event/EventBus$1   (dev/sober/event/EventBus$1.class)
 class EventBus$1 extends java/lang/ClassValue {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    protected List computeValue(Class class) {
            // stack=1 locals=2 len=3
        return dev/sober/event/EventBus.scan(class);
    }
    
    protected /*syn*/ /*bridge*/ Object computeValue(Class class) {
            // stack=2 locals=2 len=4
        return this.computeValue(class);
    }
}
