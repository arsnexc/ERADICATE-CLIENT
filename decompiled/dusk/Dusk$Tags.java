// === dusk/Dusk$Tags   (dusk/Dusk$Tags.class)
final enum class Dusk$Tags extends java/lang/Enum {
    static final enum Dusk$Tags Lilac;
    static final enum Dusk$Tags Coral;
    static final enum Dusk$Tags Aqua;
    private static final /*syn*/ Dusk$Tags[] $VALUES;
    
    static Dusk$Tags[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Dusk$Tags;) dusk/Dusk$Tags.$VALUES.clone());
    }
    
    static Dusk$Tags valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Dusk$Tags) java/lang/Enum.valueOf(class dusk/Dusk$Tags, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Dusk$Tags[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Dusk$Tags[] */
        new array[0] = dusk/Dusk$Tags.Lilac;
        new array[1] = dusk/Dusk$Tags.Coral;
        new array[2] = dusk/Dusk$Tags.Aqua;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Dusk$Tags('Lilac', 0);
        dusk/Dusk$Tags.Lilac = new dusk/Dusk$Tags('Lilac', 0);
        new dusk/Dusk$Tags('Coral', 1);
        dusk/Dusk$Tags.Coral = new dusk/Dusk$Tags('Coral', 1);
        new dusk/Dusk$Tags('Aqua', 2);
        dusk/Dusk$Tags.Aqua = new dusk/Dusk$Tags('Aqua', 2);
        dusk/Dusk$Tags.$VALUES = dusk/Dusk$Tags.$values();
        return;
    }
}
