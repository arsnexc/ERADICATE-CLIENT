// === dusk/Plates$Items   (dusk/Plates$Items.class)
final enum class Plates$Items extends java/lang/Enum {
    static final enum Plates$Items Off;
    static final enum Plates$Items LookingAt;
    static final enum Plates$Items Nearby;
    private static final /*syn*/ Plates$Items[] $VALUES;
    
    static Plates$Items[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Plates$Items;) dusk/Plates$Items.$VALUES.clone());
    }
    
    static Plates$Items valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Plates$Items) java/lang/Enum.valueOf(class dusk/Plates$Items, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
     String toString() {
            // stack=2 locals=1 len=8
        if (this != dusk/Plates$Items.LookingAt) goto L12;
        goto L16;
          L12:
          L16:
        return this.name();
    }
    
    private static /*syn*/ Plates$Items[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Plates$Items[] */
        new array[0] = dusk/Plates$Items.Off;
        new array[1] = dusk/Plates$Items.LookingAt;
        new array[2] = dusk/Plates$Items.Nearby;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Plates$Items('Off', 0);
        dusk/Plates$Items.Off = new dusk/Plates$Items('Off', 0);
        new dusk/Plates$Items('LookingAt', 1);
        dusk/Plates$Items.LookingAt = new dusk/Plates$Items('LookingAt', 1);
        new dusk/Plates$Items('Nearby', 2);
        dusk/Plates$Items.Nearby = new dusk/Plates$Items('Nearby', 2);
        dusk/Plates$Items.$VALUES = dusk/Plates$Items.$values();
        return;
    }
}
