// === dev/sober/event/EventBus$2   (dev/sober/event/EventBus$2.class)
 class EventBus$2 extends java/lang/ClassValue {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    protected EventType computeValue(Class class) {
            // stack=4 locals=3 len=39
        o2 = class.getField('TYPE');
        if (class dev/sober/event/EventType.isAssignableFrom(o2.getType()) != 0) goto L36;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(class.getName())]);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(class.getName())]);
          L36:
        return ((dev/sober/event/EventType) o2.get(null));
        o2 = <stack-empty>;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(class.getName())], o2);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(class.getName())], o2);
        o2 = <stack-empty>;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(class.getName())], o2);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(class.getName())], o2);
    }
    
    protected /*syn*/ /*bridge*/ Object computeValue(Class class) {
            // stack=2 locals=2 len=4
        return this.computeValue(class);
    }
}
