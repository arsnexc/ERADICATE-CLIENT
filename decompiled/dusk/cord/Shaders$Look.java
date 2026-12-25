// === dusk/cord/Shaders$Look   (dusk/cord/Shaders$Look.class)
final enum class Shaders$Look extends java/lang/Enum {
    static final enum Shaders$Look Natural;
    static final enum Shaders$Look Amber;
    static final enum Shaders$Look Alpine;
    private static final /*syn*/ Shaders$Look[] $VALUES;
    
    static Shaders$Look[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/Shaders$Look;) dusk/cord/Shaders$Look.$VALUES.clone());
    }
    
    static Shaders$Look valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/Shaders$Look) java/lang/Enum.valueOf(class dusk/cord/Shaders$Look, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Shaders$Look[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/cord/Shaders$Look[] */
        new array[0] = dusk/cord/Shaders$Look.Natural;
        new array[1] = dusk/cord/Shaders$Look.Amber;
        new array[2] = dusk/cord/Shaders$Look.Alpine;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/cord/Shaders$Look('Natural', 0);
        dusk/cord/Shaders$Look.Natural = new dusk/cord/Shaders$Look('Natural', 0);
        new dusk/cord/Shaders$Look('Amber', 1);
        dusk/cord/Shaders$Look.Amber = new dusk/cord/Shaders$Look('Amber', 1);
        new dusk/cord/Shaders$Look('Alpine', 2);
        dusk/cord/Shaders$Look.Alpine = new dusk/cord/Shaders$Look('Alpine', 2);
        dusk/cord/Shaders$Look.$VALUES = dusk/cord/Shaders$Look.$values();
        return;
    }
}
