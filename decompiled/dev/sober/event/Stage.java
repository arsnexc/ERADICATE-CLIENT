// === dev/sober/event/Stage   (dev/sober/event/Stage.class)
final enum class Stage extends java/lang/Enum {
    static final enum Stage PRE;
    static final enum Stage POST;
    private static final /*syn*/ Stage[] $VALUES;
    
    static Stage[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/event/Stage;) dev/sober/event/Stage.$VALUES.clone());
    }
    
    static Stage valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/event/Stage) java/lang/Enum.valueOf(class dev/sober/event/Stage, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Stage[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/event/Stage[] */
        new array[0] = dev/sober/event/Stage.PRE;
        new array[1] = dev/sober/event/Stage.POST;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/event/Stage('PRE', 0);
        dev/sober/event/Stage.PRE = new dev/sober/event/Stage('PRE', 0);
        new dev/sober/event/Stage('POST', 1);
        dev/sober/event/Stage.POST = new dev/sober/event/Stage('POST', 1);
        dev/sober/event/Stage.$VALUES = dev/sober/event/Stage.$values();
        return;
    }
}
