// === dev/sober/combat/TotemMode   (dev/sober/combat/TotemMode.class)
final enum class TotemMode extends java/lang/Enum {
    static final enum TotemMode ALWAYS;
    static final enum TotemMode ON_POP;
    private final String label;
    private static final /*syn*/ TotemMode[] $VALUES;
    
    static TotemMode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/combat/TotemMode;) dev/sober/combat/TotemMode.$VALUES.clone());
    }
    
    static TotemMode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/combat/TotemMode) java/lang/Enum.valueOf(class dev/sober/combat/TotemMode, s));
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
    
    private static /*syn*/ TotemMode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/combat/TotemMode[] */
        new array[0] = dev/sober/combat/TotemMode.ALWAYS;
        new array[1] = dev/sober/combat/TotemMode.ON_POP;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=17
        new dev/sober/combat/TotemMode('ALWAYS', 0, 'Always');
        dev/sober/combat/TotemMode.ALWAYS = new dev/sober/combat/TotemMode('ALWAYS', 0, 'Always');
        new dev/sober/combat/TotemMode('ON_POP', 1, 'On Pop');
        dev/sober/combat/TotemMode.ON_POP = new dev/sober/combat/TotemMode('ON_POP', 1, 'On Pop');
        dev/sober/combat/TotemMode.$VALUES = dev/sober/combat/TotemMode.$values();
        return;
    }
}
