// === dev/sober/combat/ShieldBreakerModule$Mode   (dev/sober/combat/ShieldBreakerModule$Mode.class)
final enum class ShieldBreakerModule$Mode extends java/lang/Enum {
    static final enum ShieldBreakerModule$Mode Automatic;
    static final enum ShieldBreakerModule$Mode Manual;
    private static final /*syn*/ ShieldBreakerModule$Mode[] $VALUES;
    
    static ShieldBreakerModule$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/combat/ShieldBreakerModule$Mode;) dev/sober/combat/ShieldBreakerModule$Mode.$VALUES.clone());
    }
    
    static ShieldBreakerModule$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/combat/ShieldBreakerModule$Mode) java/lang/Enum.valueOf(class dev/sober/combat/ShieldBreakerModule$Mode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ShieldBreakerModule$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/combat/ShieldBreakerModule$Mode[] */
        new array[0] = dev/sober/combat/ShieldBreakerModule$Mode.Automatic;
        new array[1] = dev/sober/combat/ShieldBreakerModule$Mode.Manual;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/combat/ShieldBreakerModule$Mode('Automatic', 0);
        dev/sober/combat/ShieldBreakerModule$Mode.Automatic = new dev/sober/combat/ShieldBreakerModule$Mode('Automatic', 0);
        new dev/sober/combat/ShieldBreakerModule$Mode('Manual', 1);
        dev/sober/combat/ShieldBreakerModule$Mode.Manual = new dev/sober/combat/ShieldBreakerModule$Mode('Manual', 1);
        dev/sober/combat/ShieldBreakerModule$Mode.$VALUES = dev/sober/combat/ShieldBreakerModule$Mode.$values();
        return;
    }
}
