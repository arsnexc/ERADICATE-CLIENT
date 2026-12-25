// === dusk/Plates$Walls   (dusk/Plates$Walls.class)
final enum class Plates$Walls extends java/lang/Enum {
    static final enum Plates$Walls Hide;
    static final enum Plates$Walls Dim;
    static final enum Plates$Walls Show;
    private static final /*syn*/ Plates$Walls[] $VALUES;
    
    static Plates$Walls[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Plates$Walls;) dusk/Plates$Walls.$VALUES.clone());
    }
    
    static Plates$Walls valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Plates$Walls) java/lang/Enum.valueOf(class dusk/Plates$Walls, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Plates$Walls[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Plates$Walls[] */
        new array[0] = dusk/Plates$Walls.Hide;
        new array[1] = dusk/Plates$Walls.Dim;
        new array[2] = dusk/Plates$Walls.Show;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Plates$Walls('Hide', 0);
        dusk/Plates$Walls.Hide = new dusk/Plates$Walls('Hide', 0);
        new dusk/Plates$Walls('Dim', 1);
        dusk/Plates$Walls.Dim = new dusk/Plates$Walls('Dim', 1);
        new dusk/Plates$Walls('Show', 2);
        dusk/Plates$Walls.Show = new dusk/Plates$Walls('Show', 2);
        dusk/Plates$Walls.$VALUES = dusk/Plates$Walls.$values();
        return;
    }
}
