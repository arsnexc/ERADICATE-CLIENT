// === dusk/cord/FieldKit$Look   (dusk/cord/FieldKit$Look.class)
final enum class FieldKit$Look extends java/lang/Enum {
    static final enum FieldKit$Look Glass;
    static final enum FieldKit$Look Outline;
    static final enum FieldKit$Look Solid;
    private static final /*syn*/ FieldKit$Look[] $VALUES;
    
    static FieldKit$Look[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/FieldKit$Look;) dusk/cord/FieldKit$Look.$VALUES.clone());
    }
    
    static FieldKit$Look valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/FieldKit$Look) java/lang/Enum.valueOf(class dusk/cord/FieldKit$Look, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ FieldKit$Look[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/cord/FieldKit$Look[] */
        new array[0] = dusk/cord/FieldKit$Look.Glass;
        new array[1] = dusk/cord/FieldKit$Look.Outline;
        new array[2] = dusk/cord/FieldKit$Look.Solid;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/cord/FieldKit$Look('Glass', 0);
        dusk/cord/FieldKit$Look.Glass = new dusk/cord/FieldKit$Look('Glass', 0);
        new dusk/cord/FieldKit$Look('Outline', 1);
        dusk/cord/FieldKit$Look.Outline = new dusk/cord/FieldKit$Look('Outline', 1);
        new dusk/cord/FieldKit$Look('Solid', 2);
        dusk/cord/FieldKit$Look.Solid = new dusk/cord/FieldKit$Look('Solid', 2);
        dusk/cord/FieldKit$Look.$VALUES = dusk/cord/FieldKit$Look.$values();
        return;
    }
}
