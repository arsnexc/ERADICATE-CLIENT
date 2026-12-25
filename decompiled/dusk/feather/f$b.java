// === dusk/feather/f$b   (dusk/feather/f$b.class)
final enum class f$b extends java/lang/Enum {
    static final enum f$b FEATHERS;
    static final enum f$b MEMBRANE;
    static final enum f$b BUTTERFLY;
    private static final /*syn*/ f$b[] $VALUES;
    
    static f$b[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/feather/f$b;) dusk/feather/f$b.$VALUES.clone());
    }
    
    static f$b valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/feather/f$b) java/lang/Enum.valueOf(class dusk/feather/f$b, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ f$b[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/feather/f$b[] */
        new array[0] = dusk/feather/f$b.FEATHERS;
        new array[1] = dusk/feather/f$b.MEMBRANE;
        new array[2] = dusk/feather/f$b.BUTTERFLY;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/feather/f$b('FEATHERS', 0);
        dusk/feather/f$b.FEATHERS = new dusk/feather/f$b('FEATHERS', 0);
        new dusk/feather/f$b('MEMBRANE', 1);
        dusk/feather/f$b.MEMBRANE = new dusk/feather/f$b('MEMBRANE', 1);
        new dusk/feather/f$b('BUTTERFLY', 2);
        dusk/feather/f$b.BUTTERFLY = new dusk/feather/f$b('BUTTERFLY', 2);
        dusk/feather/f$b.$VALUES = dusk/feather/f$b.$values();
        return;
    }
}
