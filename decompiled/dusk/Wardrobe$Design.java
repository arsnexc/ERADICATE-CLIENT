// === dusk/Wardrobe$Design   (dusk/Wardrobe$Design.class)
final enum class Wardrobe$Design extends java/lang/Enum {
    static final enum Wardrobe$Design Seraph;
    static final enum Wardrobe$Design Raven;
    static final enum Wardrobe$Design Phoenix;
    static final enum Wardrobe$Design Dragon;
    static final enum Wardrobe$Design Butterfly;
    private static final /*syn*/ Wardrobe$Design[] $VALUES;
    
    static Wardrobe$Design[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Wardrobe$Design;) dusk/Wardrobe$Design.$VALUES.clone());
    }
    
    static Wardrobe$Design valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Wardrobe$Design) java/lang/Enum.valueOf(class dusk/Wardrobe$Design, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Wardrobe$Design[] $values() {
            // stack=4 locals=0 len=23
        /* new dusk/Wardrobe$Design[] */
        new array[0] = dusk/Wardrobe$Design.Seraph;
        new array[1] = dusk/Wardrobe$Design.Raven;
        new array[2] = dusk/Wardrobe$Design.Phoenix;
        new array[3] = dusk/Wardrobe$Design.Dragon;
        new array[4] = dusk/Wardrobe$Design.Butterfly;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=33
        new dusk/Wardrobe$Design('Seraph', 0);
        dusk/Wardrobe$Design.Seraph = new dusk/Wardrobe$Design('Seraph', 0);
        new dusk/Wardrobe$Design('Raven', 1);
        dusk/Wardrobe$Design.Raven = new dusk/Wardrobe$Design('Raven', 1);
        new dusk/Wardrobe$Design('Phoenix', 2);
        dusk/Wardrobe$Design.Phoenix = new dusk/Wardrobe$Design('Phoenix', 2);
        new dusk/Wardrobe$Design('Dragon', 3);
        dusk/Wardrobe$Design.Dragon = new dusk/Wardrobe$Design('Dragon', 3);
        new dusk/Wardrobe$Design('Butterfly', 4);
        dusk/Wardrobe$Design.Butterfly = new dusk/Wardrobe$Design('Butterfly', 4);
        dusk/Wardrobe$Design.$VALUES = dusk/Wardrobe$Design.$values();
        return;
    }
}
