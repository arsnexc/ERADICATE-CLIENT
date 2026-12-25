// === dusk/Plates$Font   (dusk/Plates$Font.class)
final enum class Plates$Font extends java/lang/Enum {
    static final enum Plates$Font Sober;
    static final enum Plates$Font Minecraft;
    private static final /*syn*/ Plates$Font[] $VALUES;
    
    static Plates$Font[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Plates$Font;) dusk/Plates$Font.$VALUES.clone());
    }
    
    static Plates$Font valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Plates$Font) java/lang/Enum.valueOf(class dusk/Plates$Font, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Plates$Font[] $values() {
            // stack=4 locals=0 len=11
        /* new dusk/Plates$Font[] */
        new array[0] = dusk/Plates$Font.Sober;
        new array[1] = dusk/Plates$Font.Minecraft;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dusk/Plates$Font('Sober', 0);
        dusk/Plates$Font.Sober = new dusk/Plates$Font('Sober', 0);
        new dusk/Plates$Font('Minecraft', 1);
        dusk/Plates$Font.Minecraft = new dusk/Plates$Font('Minecraft', 1);
        dusk/Plates$Font.$VALUES = dusk/Plates$Font.$values();
        return;
    }
}
