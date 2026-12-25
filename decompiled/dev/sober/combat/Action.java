// === dev/sober/combat/Action   (dev/sober/combat/Action.class)
 class Action extends java/lang/Object {
     class_1297 entity;
     CallbackInfoReturnable callback;
     boolean cancelled;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void cancel() {
            // stack=2 locals=1 len=4
        this.cancelled = 1;
        return;
    }
}
