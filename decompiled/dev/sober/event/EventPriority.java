// === dev/sober/event/EventPriority   (dev/sober/event/EventPriority.class)
final enum class EventPriority extends java/lang/Enum {
    static final enum EventPriority LOWEST;
    static final enum EventPriority LOW;
    static final enum EventPriority NORMAL;
    static final enum EventPriority HIGH;
    static final enum EventPriority HIGHEST;
    final int value;
    private static final /*syn*/ EventPriority[] $VALUES;
    
    static EventPriority[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/event/EventPriority;) dev/sober/event/EventPriority.$VALUES.clone());
    }
    
    static EventPriority valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/event/EventPriority) java/lang/Enum.valueOf(class dev/sober/event/EventPriority, s));
    }
    
    private void <init>(String s, int int, int int2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.value = int2;
        return;
    }
    
    static EventPriority fromInt(int int) {
            // stack=2 locals=1 len=22
        if (int < 75) goto L10;
        return dev/sober/event/EventPriority.HIGHEST;
          L10:
        if (int < 25) goto L20;
        return dev/sober/event/EventPriority.HIGH;
          L20:
        if (int < -25) goto L30;
        return dev/sober/event/EventPriority.NORMAL;
          L30:
        if (int < -75) goto L42;
        goto L45;
          L42:
          L45:
        return dev/sober/event/EventPriority.LOWEST;
    }
    
    private static /*syn*/ EventPriority[] $values() {
            // stack=4 locals=0 len=23
        /* new dev/sober/event/EventPriority[] */
        new array[0] = dev/sober/event/EventPriority.LOWEST;
        new array[1] = dev/sober/event/EventPriority.LOW;
        new array[2] = dev/sober/event/EventPriority.NORMAL;
        new array[3] = dev/sober/event/EventPriority.HIGH;
        new array[4] = dev/sober/event/EventPriority.HIGHEST;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=38
        new dev/sober/event/EventPriority('LOWEST', 0, -100);
        dev/sober/event/EventPriority.LOWEST = new dev/sober/event/EventPriority('LOWEST', 0, -100);
        new dev/sober/event/EventPriority('LOW', 1, -50);
        dev/sober/event/EventPriority.LOW = new dev/sober/event/EventPriority('LOW', 1, -50);
        new dev/sober/event/EventPriority('NORMAL', 2, 0);
        dev/sober/event/EventPriority.NORMAL = new dev/sober/event/EventPriority('NORMAL', 2, 0);
        new dev/sober/event/EventPriority('HIGH', 3, 50);
        dev/sober/event/EventPriority.HIGH = new dev/sober/event/EventPriority('HIGH', 3, 50);
        new dev/sober/event/EventPriority('HIGHEST', 4, 100);
        dev/sober/event/EventPriority.HIGHEST = new dev/sober/event/EventPriority('HIGHEST', 4, 100);
        dev/sober/event/EventPriority.$VALUES = dev/sober/event/EventPriority.$values();
        return;
    }
}
