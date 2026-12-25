// === dusk/cord/CordFinder$PathStyle   (dusk/cord/CordFinder$PathStyle.class)
final enum class CordFinder$PathStyle extends java/lang/Enum {
    static final enum CordFinder$PathStyle Arrows;
    static final enum CordFinder$PathStyle Tunnel;
    static final enum CordFinder$PathStyle Both;
    static final enum CordFinder$PathStyle Off;
    private static final /*syn*/ CordFinder$PathStyle[] $VALUES;
    
    static CordFinder$PathStyle[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/CordFinder$PathStyle;) dusk/cord/CordFinder$PathStyle.$VALUES.clone());
    }
    
    static CordFinder$PathStyle valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/CordFinder$PathStyle) java/lang/Enum.valueOf(class dusk/cord/CordFinder$PathStyle, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ CordFinder$PathStyle[] $values() {
            // stack=4 locals=0 len=19
        /* new dusk/cord/CordFinder$PathStyle[] */
        new array[0] = dusk/cord/CordFinder$PathStyle.Arrows;
        new array[1] = dusk/cord/CordFinder$PathStyle.Tunnel;
        new array[2] = dusk/cord/CordFinder$PathStyle.Both;
        new array[3] = dusk/cord/CordFinder$PathStyle.Off;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dusk/cord/CordFinder$PathStyle('Arrows', 0);
        dusk/cord/CordFinder$PathStyle.Arrows = new dusk/cord/CordFinder$PathStyle('Arrows', 0);
        new dusk/cord/CordFinder$PathStyle('Tunnel', 1);
        dusk/cord/CordFinder$PathStyle.Tunnel = new dusk/cord/CordFinder$PathStyle('Tunnel', 1);
        new dusk/cord/CordFinder$PathStyle('Both', 2);
        dusk/cord/CordFinder$PathStyle.Both = new dusk/cord/CordFinder$PathStyle('Both', 2);
        new dusk/cord/CordFinder$PathStyle('Off', 3);
        dusk/cord/CordFinder$PathStyle.Off = new dusk/cord/CordFinder$PathStyle('Off', 3);
        dusk/cord/CordFinder$PathStyle.$VALUES = dusk/cord/CordFinder$PathStyle.$values();
        return;
    }
}
