// === dusk/cord/ClientWidgets$Style   (dusk/cord/ClientWidgets$Style.class)
final enum class ClientWidgets$Style extends java/lang/Enum {
    static final enum ClientWidgets$Style Night;
    static final enum ClientWidgets$Style Pearl;
    private static final /*syn*/ ClientWidgets$Style[] $VALUES;
    
    static ClientWidgets$Style[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/ClientWidgets$Style;) dusk/cord/ClientWidgets$Style.$VALUES.clone());
    }
    
    static ClientWidgets$Style valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/ClientWidgets$Style) java/lang/Enum.valueOf(class dusk/cord/ClientWidgets$Style, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ClientWidgets$Style[] $values() {
            // stack=4 locals=0 len=11
        /* new dusk/cord/ClientWidgets$Style[] */
        new array[0] = dusk/cord/ClientWidgets$Style.Night;
        new array[1] = dusk/cord/ClientWidgets$Style.Pearl;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dusk/cord/ClientWidgets$Style('Night', 0);
        dusk/cord/ClientWidgets$Style.Night = new dusk/cord/ClientWidgets$Style('Night', 0);
        new dusk/cord/ClientWidgets$Style('Pearl', 1);
        dusk/cord/ClientWidgets$Style.Pearl = new dusk/cord/ClientWidgets$Style('Pearl', 1);
        dusk/cord/ClientWidgets$Style.$VALUES = dusk/cord/ClientWidgets$Style.$values();
        return;
    }
}
