// === dev/sober/gui/Fonts$Weight   (dev/sober/gui/Fonts$Weight.class)
final enum class Fonts$Weight extends java/lang/Enum {
    static final enum Fonts$Weight Regular;
    static final enum Fonts$Weight Medium;
    static final enum Fonts$Weight Bold;
    static final enum Fonts$Weight Black;
    private static final /*syn*/ Fonts$Weight[] $VALUES;
    
    static Fonts$Weight[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/Fonts$Weight;) dev/sober/gui/Fonts$Weight.$VALUES.clone());
    }
    
    static Fonts$Weight valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/Fonts$Weight) java/lang/Enum.valueOf(class dev/sober/gui/Fonts$Weight, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
     Fonts$Weight heavier() {
            // stack=4 locals=1 len=13
        switch (this.ordinal()) {
          // (switch bodies unparsed)
        }
          L36:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L46:
        goto L55;
          L52:
          L55:
        return dev/sober/gui/Fonts$Weight.Black;
    }
    
    private static /*syn*/ Fonts$Weight[] $values() {
            // stack=4 locals=0 len=19
        /* new dev/sober/gui/Fonts$Weight[] */
        new array[0] = dev/sober/gui/Fonts$Weight.Regular;
        new array[1] = dev/sober/gui/Fonts$Weight.Medium;
        new array[2] = dev/sober/gui/Fonts$Weight.Bold;
        new array[3] = dev/sober/gui/Fonts$Weight.Black;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dev/sober/gui/Fonts$Weight('Regular', 0);
        dev/sober/gui/Fonts$Weight.Regular = new dev/sober/gui/Fonts$Weight('Regular', 0);
        new dev/sober/gui/Fonts$Weight('Medium', 1);
        dev/sober/gui/Fonts$Weight.Medium = new dev/sober/gui/Fonts$Weight('Medium', 1);
        new dev/sober/gui/Fonts$Weight('Bold', 2);
        dev/sober/gui/Fonts$Weight.Bold = new dev/sober/gui/Fonts$Weight('Bold', 2);
        new dev/sober/gui/Fonts$Weight('Black', 3);
        dev/sober/gui/Fonts$Weight.Black = new dev/sober/gui/Fonts$Weight('Black', 3);
        dev/sober/gui/Fonts$Weight.$VALUES = dev/sober/gui/Fonts$Weight.$values();
        return;
    }
}
