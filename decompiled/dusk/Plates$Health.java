// === dusk/Plates$Health   (dusk/Plates$Health.class)
final enum class Plates$Health extends java/lang/Enum {
    static final enum Plates$Health Off;
    static final enum Plates$Health Bar;
    static final enum Plates$Health Hearts;
    private static final /*syn*/ Plates$Health[] $VALUES;
    
    static Plates$Health[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Plates$Health;) dusk/Plates$Health.$VALUES.clone());
    }
    
    static Plates$Health valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Plates$Health) java/lang/Enum.valueOf(class dusk/Plates$Health, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Plates$Health[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Plates$Health[] */
        new array[0] = dusk/Plates$Health.Off;
        new array[1] = dusk/Plates$Health.Bar;
        new array[2] = dusk/Plates$Health.Hearts;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Plates$Health('Off', 0);
        dusk/Plates$Health.Off = new dusk/Plates$Health('Off', 0);
        new dusk/Plates$Health('Bar', 1);
        dusk/Plates$Health.Bar = new dusk/Plates$Health('Bar', 1);
        new dusk/Plates$Health('Hearts', 2);
        dusk/Plates$Health.Hearts = new dusk/Plates$Health('Hearts', 2);
        dusk/Plates$Health.$VALUES = dusk/Plates$Health.$values();
        return;
    }
}
