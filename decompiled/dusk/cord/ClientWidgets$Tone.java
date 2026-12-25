// === dusk/cord/ClientWidgets$Tone   (dusk/cord/ClientWidgets$Tone.class)
final enum class ClientWidgets$Tone extends java/lang/Enum {
    static final enum ClientWidgets$Tone Soft;
    static final enum ClientWidgets$Tone Click;
    static final enum ClientWidgets$Tone Honey;
    private static final /*syn*/ ClientWidgets$Tone[] $VALUES;
    
    static ClientWidgets$Tone[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/ClientWidgets$Tone;) dusk/cord/ClientWidgets$Tone.$VALUES.clone());
    }
    
    static ClientWidgets$Tone valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/ClientWidgets$Tone) java/lang/Enum.valueOf(class dusk/cord/ClientWidgets$Tone, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ClientWidgets$Tone[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/cord/ClientWidgets$Tone[] */
        new array[0] = dusk/cord/ClientWidgets$Tone.Soft;
        new array[1] = dusk/cord/ClientWidgets$Tone.Click;
        new array[2] = dusk/cord/ClientWidgets$Tone.Honey;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/cord/ClientWidgets$Tone('Soft', 0);
        dusk/cord/ClientWidgets$Tone.Soft = new dusk/cord/ClientWidgets$Tone('Soft', 0);
        new dusk/cord/ClientWidgets$Tone('Click', 1);
        dusk/cord/ClientWidgets$Tone.Click = new dusk/cord/ClientWidgets$Tone('Click', 1);
        new dusk/cord/ClientWidgets$Tone('Honey', 2);
        dusk/cord/ClientWidgets$Tone.Honey = new dusk/cord/ClientWidgets$Tone('Honey', 2);
        dusk/cord/ClientWidgets$Tone.$VALUES = dusk/cord/ClientWidgets$Tone.$values();
        return;
    }
}
