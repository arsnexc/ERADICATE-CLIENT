// === dusk/Plates$Style   (dusk/Plates$Style.class)
final enum class Plates$Style extends java/lang/Enum {
    static final enum Plates$Style Glass;
    static final enum Plates$Style Solid;
    static final enum Plates$Style Minimal;
    private static final /*syn*/ Plates$Style[] $VALUES;
    
    static Plates$Style[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Plates$Style;) dusk/Plates$Style.$VALUES.clone());
    }
    
    static Plates$Style valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Plates$Style) java/lang/Enum.valueOf(class dusk/Plates$Style, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Plates$Style[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Plates$Style[] */
        new array[0] = dusk/Plates$Style.Glass;
        new array[1] = dusk/Plates$Style.Solid;
        new array[2] = dusk/Plates$Style.Minimal;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Plates$Style('Glass', 0);
        dusk/Plates$Style.Glass = new dusk/Plates$Style('Glass', 0);
        new dusk/Plates$Style('Solid', 1);
        dusk/Plates$Style.Solid = new dusk/Plates$Style('Solid', 1);
        new dusk/Plates$Style('Minimal', 2);
        dusk/Plates$Style.Minimal = new dusk/Plates$Style('Minimal', 2);
        dusk/Plates$Style.$VALUES = dusk/Plates$Style.$values();
        return;
    }
}
