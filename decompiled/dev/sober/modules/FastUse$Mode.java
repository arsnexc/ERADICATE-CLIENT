// === dev/sober/modules/FastUse$Mode   (dev/sober/modules/FastUse$Mode.class)
final enum class FastUse$Mode extends java/lang/Enum {
    static final enum FastUse$Mode All;
    static final enum FastUse$Mode XpBottles;
    private final String title;
    private static final /*syn*/ FastUse$Mode[] $VALUES;
    
    static FastUse$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/FastUse$Mode;) dev/sober/modules/FastUse$Mode.$VALUES.clone());
    }
    
    static FastUse$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/FastUse$Mode) java/lang/Enum.valueOf(class dev/sober/modules/FastUse$Mode, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.title = s2;
        return;
    }
    
     String toString() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
    private static /*syn*/ FastUse$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/FastUse$Mode[] */
        new array[0] = dev/sober/modules/FastUse$Mode.All;
        new array[1] = dev/sober/modules/FastUse$Mode.XpBottles;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=17
        new dev/sober/modules/FastUse$Mode('All', 0, 'All');
        dev/sober/modules/FastUse$Mode.All = new dev/sober/modules/FastUse$Mode('All', 0, 'All');
        new dev/sober/modules/FastUse$Mode('XpBottles', 1, 'Xp Bottles');
        dev/sober/modules/FastUse$Mode.XpBottles = new dev/sober/modules/FastUse$Mode('XpBottles', 1, 'Xp Bottles');
        dev/sober/modules/FastUse$Mode.$VALUES = dev/sober/modules/FastUse$Mode.$values();
        return;
    }
}
