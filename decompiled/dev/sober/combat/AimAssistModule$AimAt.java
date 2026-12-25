// === dev/sober/combat/AimAssistModule$AimAt   (dev/sober/combat/AimAssistModule$AimAt.class)
final enum class AimAssistModule$AimAt extends java/lang/Enum {
    static final enum AimAssistModule$AimAt Head;
    static final enum AimAssistModule$AimAt Chest;
    static final enum AimAssistModule$AimAt Legs;
    private static final /*syn*/ AimAssistModule$AimAt[] $VALUES;
    
    static AimAssistModule$AimAt[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/combat/AimAssistModule$AimAt;) dev/sober/combat/AimAssistModule$AimAt.$VALUES.clone());
    }
    
    static AimAssistModule$AimAt valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/combat/AimAssistModule$AimAt) java/lang/Enum.valueOf(class dev/sober/combat/AimAssistModule$AimAt, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ AimAssistModule$AimAt[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/combat/AimAssistModule$AimAt[] */
        new array[0] = dev/sober/combat/AimAssistModule$AimAt.Head;
        new array[1] = dev/sober/combat/AimAssistModule$AimAt.Chest;
        new array[2] = dev/sober/combat/AimAssistModule$AimAt.Legs;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/combat/AimAssistModule$AimAt('Head', 0);
        dev/sober/combat/AimAssistModule$AimAt.Head = new dev/sober/combat/AimAssistModule$AimAt('Head', 0);
        new dev/sober/combat/AimAssistModule$AimAt('Chest', 1);
        dev/sober/combat/AimAssistModule$AimAt.Chest = new dev/sober/combat/AimAssistModule$AimAt('Chest', 1);
        new dev/sober/combat/AimAssistModule$AimAt('Legs', 2);
        dev/sober/combat/AimAssistModule$AimAt.Legs = new dev/sober/combat/AimAssistModule$AimAt('Legs', 2);
        dev/sober/combat/AimAssistModule$AimAt.$VALUES = dev/sober/combat/AimAssistModule$AimAt.$values();
        return;
    }
}
