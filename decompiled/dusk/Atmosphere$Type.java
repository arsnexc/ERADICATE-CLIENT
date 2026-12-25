// === dusk/Atmosphere$Type   (dusk/Atmosphere$Type.class)
final enum class Atmosphere$Type extends java/lang/Enum {
    static final enum Atmosphere$Type Rain;
    static final enum Atmosphere$Type Snow;
    private static final /*syn*/ Atmosphere$Type[] $VALUES;
    
    static Atmosphere$Type[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Atmosphere$Type;) dusk/Atmosphere$Type.$VALUES.clone());
    }
    
    static Atmosphere$Type valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Atmosphere$Type) java/lang/Enum.valueOf(class dusk/Atmosphere$Type, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Atmosphere$Type[] $values() {
            // stack=4 locals=0 len=11
        /* new dusk/Atmosphere$Type[] */
        new array[0] = dusk/Atmosphere$Type.Rain;
        new array[1] = dusk/Atmosphere$Type.Snow;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dusk/Atmosphere$Type('Rain', 0);
        dusk/Atmosphere$Type.Rain = new dusk/Atmosphere$Type('Rain', 0);
        new dusk/Atmosphere$Type('Snow', 1);
        dusk/Atmosphere$Type.Snow = new dusk/Atmosphere$Type('Snow', 1);
        dusk/Atmosphere$Type.$VALUES = dusk/Atmosphere$Type.$values();
        return;
    }
}
