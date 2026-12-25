// === dusk/Dusk$Glint   (dusk/Dusk$Glint.class)
final enum class Dusk$Glint extends java/lang/Enum {
    static final enum Dusk$Glint AllItems;
    static final enum Dusk$Glint SwordsOnly;
    static final enum Dusk$Glint NoGlint;
    private static final /*syn*/ Dusk$Glint[] $VALUES;
    
    static Dusk$Glint[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Dusk$Glint;) dusk/Dusk$Glint.$VALUES.clone());
    }
    
    static Dusk$Glint valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Dusk$Glint) java/lang/Enum.valueOf(class dusk/Dusk$Glint, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Dusk$Glint[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Dusk$Glint[] */
        new array[0] = dusk/Dusk$Glint.AllItems;
        new array[1] = dusk/Dusk$Glint.SwordsOnly;
        new array[2] = dusk/Dusk$Glint.NoGlint;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Dusk$Glint('AllItems', 0);
        dusk/Dusk$Glint.AllItems = new dusk/Dusk$Glint('AllItems', 0);
        new dusk/Dusk$Glint('SwordsOnly', 1);
        dusk/Dusk$Glint.SwordsOnly = new dusk/Dusk$Glint('SwordsOnly', 1);
        new dusk/Dusk$Glint('NoGlint', 2);
        dusk/Dusk$Glint.NoGlint = new dusk/Dusk$Glint('NoGlint', 2);
        dusk/Dusk$Glint.$VALUES = dusk/Dusk$Glint.$values();
        return;
    }
}
