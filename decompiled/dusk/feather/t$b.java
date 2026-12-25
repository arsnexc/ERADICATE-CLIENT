// === dusk/feather/t$b   (dusk/feather/t$b.class)
final enum class t$b extends java/lang/Enum {
    static final enum t$b SPREAD;
    static final enum t$b FLAP;
    static final enum t$b GLIDE;
    static final enum t$b FOLD;
    private static final /*syn*/ t$b[] $VALUES;
    
    static t$b[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/feather/t$b;) dusk/feather/t$b.$VALUES.clone());
    }
    
    static t$b valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/feather/t$b) java/lang/Enum.valueOf(class dusk/feather/t$b, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ t$b[] $values() {
            // stack=4 locals=0 len=19
        /* new dusk/feather/t$b[] */
        new array[0] = dusk/feather/t$b.SPREAD;
        new array[1] = dusk/feather/t$b.FLAP;
        new array[2] = dusk/feather/t$b.GLIDE;
        new array[3] = dusk/feather/t$b.FOLD;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dusk/feather/t$b('SPREAD', 0);
        dusk/feather/t$b.SPREAD = new dusk/feather/t$b('SPREAD', 0);
        new dusk/feather/t$b('FLAP', 1);
        dusk/feather/t$b.FLAP = new dusk/feather/t$b('FLAP', 1);
        new dusk/feather/t$b('GLIDE', 2);
        dusk/feather/t$b.GLIDE = new dusk/feather/t$b('GLIDE', 2);
        new dusk/feather/t$b('FOLD', 3);
        dusk/feather/t$b.FOLD = new dusk/feather/t$b('FOLD', 3);
        dusk/feather/t$b.$VALUES = dusk/feather/t$b.$values();
        return;
    }
}
