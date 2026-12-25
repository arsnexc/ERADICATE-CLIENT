// === dusk/ItemGlow$Style   (dusk/ItemGlow$Style.class)
final enum class ItemGlow$Style extends java/lang/Enum {
    static final enum ItemGlow$Style Glow;
    static final enum ItemGlow$Style Aura;
    static final enum ItemGlow$Style Outline;
    private static final /*syn*/ ItemGlow$Style[] $VALUES;
    
    static ItemGlow$Style[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/ItemGlow$Style;) dusk/ItemGlow$Style.$VALUES.clone());
    }
    
    static ItemGlow$Style valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/ItemGlow$Style) java/lang/Enum.valueOf(class dusk/ItemGlow$Style, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ItemGlow$Style[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/ItemGlow$Style[] */
        new array[0] = dusk/ItemGlow$Style.Glow;
        new array[1] = dusk/ItemGlow$Style.Aura;
        new array[2] = dusk/ItemGlow$Style.Outline;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/ItemGlow$Style('Glow', 0);
        dusk/ItemGlow$Style.Glow = new dusk/ItemGlow$Style('Glow', 0);
        new dusk/ItemGlow$Style('Aura', 1);
        dusk/ItemGlow$Style.Aura = new dusk/ItemGlow$Style('Aura', 1);
        new dusk/ItemGlow$Style('Outline', 2);
        dusk/ItemGlow$Style.Outline = new dusk/ItemGlow$Style('Outline', 2);
        dusk/ItemGlow$Style.$VALUES = dusk/ItemGlow$Style.$values();
        return;
    }
}
