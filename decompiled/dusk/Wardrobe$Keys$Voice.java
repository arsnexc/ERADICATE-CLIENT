// === dusk/Wardrobe$Keys$Voice   (dusk/Wardrobe$Keys$Voice.class)
final enum class Wardrobe$Keys$Voice extends java/lang/Enum {
    static final enum Wardrobe$Keys$Voice Creamy;
    static final enum Wardrobe$Keys$Voice Clacky;
    static final enum Wardrobe$Keys$Voice Thocky;
    static final enum Wardrobe$Keys$Voice HoneyCream;
    private static final /*syn*/ Wardrobe$Keys$Voice[] $VALUES;
    
    static Wardrobe$Keys$Voice[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Wardrobe$Keys$Voice;) dusk/Wardrobe$Keys$Voice.$VALUES.clone());
    }
    
    static Wardrobe$Keys$Voice valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Wardrobe$Keys$Voice) java/lang/Enum.valueOf(class dusk/Wardrobe$Keys$Voice, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Wardrobe$Keys$Voice[] $values() {
            // stack=4 locals=0 len=19
        /* new dusk/Wardrobe$Keys$Voice[] */
        new array[0] = dusk/Wardrobe$Keys$Voice.Creamy;
        new array[1] = dusk/Wardrobe$Keys$Voice.Clacky;
        new array[2] = dusk/Wardrobe$Keys$Voice.Thocky;
        new array[3] = dusk/Wardrobe$Keys$Voice.HoneyCream;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dusk/Wardrobe$Keys$Voice('Creamy', 0);
        dusk/Wardrobe$Keys$Voice.Creamy = new dusk/Wardrobe$Keys$Voice('Creamy', 0);
        new dusk/Wardrobe$Keys$Voice('Clacky', 1);
        dusk/Wardrobe$Keys$Voice.Clacky = new dusk/Wardrobe$Keys$Voice('Clacky', 1);
        new dusk/Wardrobe$Keys$Voice('Thocky', 2);
        dusk/Wardrobe$Keys$Voice.Thocky = new dusk/Wardrobe$Keys$Voice('Thocky', 2);
        new dusk/Wardrobe$Keys$Voice('HoneyCream', 3);
        dusk/Wardrobe$Keys$Voice.HoneyCream = new dusk/Wardrobe$Keys$Voice('HoneyCream', 3);
        dusk/Wardrobe$Keys$Voice.$VALUES = dusk/Wardrobe$Keys$Voice.$values();
        return;
    }
}
