// === dev/sober/combat/MaceBomberModule$Phase   (dev/sober/combat/MaceBomberModule$Phase.class)
final enum class MaceBomberModule$Phase extends java/lang/Enum {
    static final enum MaceBomberModule$Phase IDLE;
    static final enum MaceBomberModule$Phase CIRCLING;
    static final enum MaceBomberModule$Phase STRIKING;
    private static final /*syn*/ MaceBomberModule$Phase[] $VALUES;
    
    static MaceBomberModule$Phase[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/combat/MaceBomberModule$Phase;) dev/sober/combat/MaceBomberModule$Phase.$VALUES.clone());
    }
    
    static MaceBomberModule$Phase valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/combat/MaceBomberModule$Phase) java/lang/Enum.valueOf(class dev/sober/combat/MaceBomberModule$Phase, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ MaceBomberModule$Phase[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/combat/MaceBomberModule$Phase[] */
        new array[0] = dev/sober/combat/MaceBomberModule$Phase.IDLE;
        new array[1] = dev/sober/combat/MaceBomberModule$Phase.CIRCLING;
        new array[2] = dev/sober/combat/MaceBomberModule$Phase.STRIKING;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/combat/MaceBomberModule$Phase('IDLE', 0);
        dev/sober/combat/MaceBomberModule$Phase.IDLE = new dev/sober/combat/MaceBomberModule$Phase('IDLE', 0);
        new dev/sober/combat/MaceBomberModule$Phase('CIRCLING', 1);
        dev/sober/combat/MaceBomberModule$Phase.CIRCLING = new dev/sober/combat/MaceBomberModule$Phase('CIRCLING', 1);
        new dev/sober/combat/MaceBomberModule$Phase('STRIKING', 2);
        dev/sober/combat/MaceBomberModule$Phase.STRIKING = new dev/sober/combat/MaceBomberModule$Phase('STRIKING', 2);
        dev/sober/combat/MaceBomberModule$Phase.$VALUES = dev/sober/combat/MaceBomberModule$Phase.$values();
        return;
    }
}
