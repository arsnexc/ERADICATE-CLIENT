// === dev/sober/combat/AutoInvTotemModule$Mode   (dev/sober/combat/AutoInvTotemModule$Mode.class)
final enum class AutoInvTotemModule$Mode extends java/lang/Enum {
    static final enum AutoInvTotemModule$Mode ALWAYS;
    static final enum AutoInvTotemModule$Mode ON_POP;
    private final String label;
    private static final /*syn*/ AutoInvTotemModule$Mode[] $VALUES;
    
    static AutoInvTotemModule$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/combat/AutoInvTotemModule$Mode;) dev/sober/combat/AutoInvTotemModule$Mode.$VALUES.clone());
    }
    
    static AutoInvTotemModule$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/combat/AutoInvTotemModule$Mode) java/lang/Enum.valueOf(class dev/sober/combat/AutoInvTotemModule$Mode, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.label = s2;
        return;
    }
    
     String toString() {
            // stack=1 locals=1 len=3
        return this.label;
    }
    
    private static /*syn*/ AutoInvTotemModule$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/combat/AutoInvTotemModule$Mode[] */
        new array[0] = dev/sober/combat/AutoInvTotemModule$Mode.ALWAYS;
        new array[1] = dev/sober/combat/AutoInvTotemModule$Mode.ON_POP;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=17
        new dev/sober/combat/AutoInvTotemModule$Mode('ALWAYS', 0, 'Always');
        dev/sober/combat/AutoInvTotemModule$Mode.ALWAYS = new dev/sober/combat/AutoInvTotemModule$Mode('ALWAYS', 0, 'Always');
        new dev/sober/combat/AutoInvTotemModule$Mode('ON_POP', 1, 'On Pop');
        dev/sober/combat/AutoInvTotemModule$Mode.ON_POP = new dev/sober/combat/AutoInvTotemModule$Mode('ON_POP', 1, 'On Pop');
        dev/sober/combat/AutoInvTotemModule$Mode.$VALUES = dev/sober/combat/AutoInvTotemModule$Mode.$values();
        return;
    }
}
