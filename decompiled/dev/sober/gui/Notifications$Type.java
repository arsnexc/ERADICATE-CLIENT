// === dev/sober/gui/Notifications$Type   (dev/sober/gui/Notifications$Type.class)
final enum class Notifications$Type extends java/lang/Enum {
    static final enum Notifications$Type INFO;
    static final enum Notifications$Type SUCCESS;
    static final enum Notifications$Type WARNING;
    static final enum Notifications$Type ERROR;
    final int color;
    private static final /*syn*/ Notifications$Type[] $VALUES;
    
    static Notifications$Type[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/Notifications$Type;) dev/sober/gui/Notifications$Type.$VALUES.clone());
    }
    
    static Notifications$Type valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/Notifications$Type) java/lang/Enum.valueOf(class dev/sober/gui/Notifications$Type, s));
    }
    
    private void <init>(String s, int int, int int2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.color = int2;
        return;
    }
    
    private static /*syn*/ Notifications$Type[] $values() {
            // stack=4 locals=0 len=19
        /* new dev/sober/gui/Notifications$Type[] */
        new array[0] = dev/sober/gui/Notifications$Type.INFO;
        new array[1] = dev/sober/gui/Notifications$Type.SUCCESS;
        new array[2] = dev/sober/gui/Notifications$Type.WARNING;
        new array[3] = dev/sober/gui/Notifications$Type.ERROR;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=31
        new dev/sober/gui/Notifications$Type('INFO', 0, 0);
        dev/sober/gui/Notifications$Type.INFO = new dev/sober/gui/Notifications$Type('INFO', 0, 0);
        new dev/sober/gui/Notifications$Type('SUCCESS', 1, -11746422);
        dev/sober/gui/Notifications$Type.SUCCESS = new dev/sober/gui/Notifications$Type('SUCCESS', 1, -11746422);
        new dev/sober/gui/Notifications$Type('WARNING', 2, -1525686);
        dev/sober/gui/Notifications$Type.WARNING = new dev/sober/gui/Notifications$Type('WARNING', 2, -1525686);
        new dev/sober/gui/Notifications$Type('ERROR', 3, -2075307);
        dev/sober/gui/Notifications$Type.ERROR = new dev/sober/gui/Notifications$Type('ERROR', 3, -2075307);
        dev/sober/gui/Notifications$Type.$VALUES = dev/sober/gui/Notifications$Type.$values();
        return;
    }
}
