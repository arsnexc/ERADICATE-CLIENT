// === dusk/Dusk$Skin   (dusk/Dusk$Skin.class)
final enum class Dusk$Skin extends java/lang/Enum {
    static final enum Dusk$Skin Nightfall;
    static final enum Dusk$Skin Solar;
    static final enum Dusk$Skin Glacier;
    private static final /*syn*/ Dusk$Skin[] $VALUES;
    
    static Dusk$Skin[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Dusk$Skin;) dusk/Dusk$Skin.$VALUES.clone());
    }
    
    static Dusk$Skin valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Dusk$Skin) java/lang/Enum.valueOf(class dusk/Dusk$Skin, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Dusk$Skin[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Dusk$Skin[] */
        new array[0] = dusk/Dusk$Skin.Nightfall;
        new array[1] = dusk/Dusk$Skin.Solar;
        new array[2] = dusk/Dusk$Skin.Glacier;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Dusk$Skin('Nightfall', 0);
        dusk/Dusk$Skin.Nightfall = new dusk/Dusk$Skin('Nightfall', 0);
        new dusk/Dusk$Skin('Solar', 1);
        dusk/Dusk$Skin.Solar = new dusk/Dusk$Skin('Solar', 1);
        new dusk/Dusk$Skin('Glacier', 2);
        dusk/Dusk$Skin.Glacier = new dusk/Dusk$Skin('Glacier', 2);
        dusk/Dusk$Skin.$VALUES = dusk/Dusk$Skin.$values();
        return;
    }
}
