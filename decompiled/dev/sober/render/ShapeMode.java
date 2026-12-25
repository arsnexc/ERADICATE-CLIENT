// === dev/sober/render/ShapeMode   (dev/sober/render/ShapeMode.class)
final enum class ShapeMode extends java/lang/Enum {
    static final enum ShapeMode Lines;
    static final enum ShapeMode Sides;
    static final enum ShapeMode Both;
    private static final /*syn*/ ShapeMode[] $VALUES;
    
    static ShapeMode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/render/ShapeMode;) dev/sober/render/ShapeMode.$VALUES.clone());
    }
    
    static ShapeMode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/render/ShapeMode) java/lang/Enum.valueOf(class dev/sober/render/ShapeMode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
     boolean lines() {
            // stack=2 locals=1 len=7
        if (this == dev/sober/render/ShapeMode.Sides) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
     boolean sides() {
            // stack=2 locals=1 len=7
        if (this == dev/sober/render/ShapeMode.Lines) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
    private static /*syn*/ ShapeMode[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/render/ShapeMode[] */
        new array[0] = dev/sober/render/ShapeMode.Lines;
        new array[1] = dev/sober/render/ShapeMode.Sides;
        new array[2] = dev/sober/render/ShapeMode.Both;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/render/ShapeMode('Lines', 0);
        dev/sober/render/ShapeMode.Lines = new dev/sober/render/ShapeMode('Lines', 0);
        new dev/sober/render/ShapeMode('Sides', 1);
        dev/sober/render/ShapeMode.Sides = new dev/sober/render/ShapeMode('Sides', 1);
        new dev/sober/render/ShapeMode('Both', 2);
        dev/sober/render/ShapeMode.Both = new dev/sober/render/ShapeMode('Both', 2);
        dev/sober/render/ShapeMode.$VALUES = dev/sober/render/ShapeMode.$values();
        return;
    }
}
