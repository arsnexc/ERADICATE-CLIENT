// === dusk/cord/CordFinder$Beam   (dusk/cord/CordFinder$Beam.class)
final enum class CordFinder$Beam extends java/lang/Enum {
    static final enum CordFinder$Beam Beacon;
    static final enum CordFinder$Beam Post;
    static final enum CordFinder$Beam Lightning;
    private static final /*syn*/ CordFinder$Beam[] $VALUES;
    
    static CordFinder$Beam[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/CordFinder$Beam;) dusk/cord/CordFinder$Beam.$VALUES.clone());
    }
    
    static CordFinder$Beam valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/CordFinder$Beam) java/lang/Enum.valueOf(class dusk/cord/CordFinder$Beam, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ CordFinder$Beam[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/cord/CordFinder$Beam[] */
        new array[0] = dusk/cord/CordFinder$Beam.Beacon;
        new array[1] = dusk/cord/CordFinder$Beam.Post;
        new array[2] = dusk/cord/CordFinder$Beam.Lightning;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/cord/CordFinder$Beam('Beacon', 0);
        dusk/cord/CordFinder$Beam.Beacon = new dusk/cord/CordFinder$Beam('Beacon', 0);
        new dusk/cord/CordFinder$Beam('Post', 1);
        dusk/cord/CordFinder$Beam.Post = new dusk/cord/CordFinder$Beam('Post', 1);
        new dusk/cord/CordFinder$Beam('Lightning', 2);
        dusk/cord/CordFinder$Beam.Lightning = new dusk/cord/CordFinder$Beam('Lightning', 2);
        dusk/cord/CordFinder$Beam.$VALUES = dusk/cord/CordFinder$Beam.$values();
        return;
    }
}
