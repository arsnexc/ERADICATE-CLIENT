// === dev/sober/combat/MaceBomberModule$TargetPriority   (dev/sober/combat/MaceBomberModule$TargetPriority.class)
final enum class MaceBomberModule$TargetPriority extends java/lang/Enum {
    static final enum MaceBomberModule$TargetPriority Nearest;
    static final enum MaceBomberModule$TargetPriority Named;
    private static final /*syn*/ MaceBomberModule$TargetPriority[] $VALUES;
    
    static MaceBomberModule$TargetPriority[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/combat/MaceBomberModule$TargetPriority;) dev/sober/combat/MaceBomberModule$TargetPriority.$VALUES.clone());
    }
    
    static MaceBomberModule$TargetPriority valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/combat/MaceBomberModule$TargetPriority) java/lang/Enum.valueOf(class dev/sober/combat/MaceBomberModule$TargetPriority, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ MaceBomberModule$TargetPriority[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/combat/MaceBomberModule$TargetPriority[] */
        new array[0] = dev/sober/combat/MaceBomberModule$TargetPriority.Nearest;
        new array[1] = dev/sober/combat/MaceBomberModule$TargetPriority.Named;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/combat/MaceBomberModule$TargetPriority('Nearest', 0);
        dev/sober/combat/MaceBomberModule$TargetPriority.Nearest = new dev/sober/combat/MaceBomberModule$TargetPriority('Nearest', 0);
        new dev/sober/combat/MaceBomberModule$TargetPriority('Named', 1);
        dev/sober/combat/MaceBomberModule$TargetPriority.Named = new dev/sober/combat/MaceBomberModule$TargetPriority('Named', 1);
        dev/sober/combat/MaceBomberModule$TargetPriority.$VALUES = dev/sober/combat/MaceBomberModule$TargetPriority.$values();
        return;
    }
}
