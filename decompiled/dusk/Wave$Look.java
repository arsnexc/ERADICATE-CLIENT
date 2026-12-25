// === dusk/Wave$Look   (dusk/Wave$Look.class)
final enum class Wave$Look extends java/lang/Enum {
    static final enum Wave$Look Accent;
    static final enum Wave$Look Sober;
    static final enum Wave$Look Dream;
    static final enum Wave$Look Custom;
    private static final /*syn*/ Wave$Look[] $VALUES;
    
    static Wave$Look[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Wave$Look;) dusk/Wave$Look.$VALUES.clone());
    }
    
    static Wave$Look valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Wave$Look) java/lang/Enum.valueOf(class dusk/Wave$Look, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Wave$Look[] $values() {
            // stack=4 locals=0 len=19
        /* new dusk/Wave$Look[] */
        new array[0] = dusk/Wave$Look.Accent;
        new array[1] = dusk/Wave$Look.Sober;
        new array[2] = dusk/Wave$Look.Dream;
        new array[3] = dusk/Wave$Look.Custom;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dusk/Wave$Look('Accent', 0);
        dusk/Wave$Look.Accent = new dusk/Wave$Look('Accent', 0);
        new dusk/Wave$Look('Sober', 1);
        dusk/Wave$Look.Sober = new dusk/Wave$Look('Sober', 1);
        new dusk/Wave$Look('Dream', 2);
        dusk/Wave$Look.Dream = new dusk/Wave$Look('Dream', 2);
        new dusk/Wave$Look('Custom', 3);
        dusk/Wave$Look.Custom = new dusk/Wave$Look('Custom', 3);
        dusk/Wave$Look.$VALUES = dusk/Wave$Look.$values();
        return;
    }
}
