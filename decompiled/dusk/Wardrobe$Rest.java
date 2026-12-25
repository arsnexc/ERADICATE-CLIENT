// === dusk/Wardrobe$Rest   (dusk/Wardrobe$Rest.class)
final enum class Wardrobe$Rest extends java/lang/Enum {
    static final enum Wardrobe$Rest Folded;
    static final enum Wardrobe$Rest Unfolded;
    private static final /*syn*/ Wardrobe$Rest[] $VALUES;
    
    static Wardrobe$Rest[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Wardrobe$Rest;) dusk/Wardrobe$Rest.$VALUES.clone());
    }
    
    static Wardrobe$Rest valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Wardrobe$Rest) java/lang/Enum.valueOf(class dusk/Wardrobe$Rest, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Wardrobe$Rest[] $values() {
            // stack=4 locals=0 len=11
        /* new dusk/Wardrobe$Rest[] */
        new array[0] = dusk/Wardrobe$Rest.Folded;
        new array[1] = dusk/Wardrobe$Rest.Unfolded;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dusk/Wardrobe$Rest('Folded', 0);
        dusk/Wardrobe$Rest.Folded = new dusk/Wardrobe$Rest('Folded', 0);
        new dusk/Wardrobe$Rest('Unfolded', 1);
        dusk/Wardrobe$Rest.Unfolded = new dusk/Wardrobe$Rest('Unfolded', 1);
        dusk/Wardrobe$Rest.$VALUES = dusk/Wardrobe$Rest.$values();
        return;
    }
}
