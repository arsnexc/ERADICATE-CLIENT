// === dev/sober/gui/MenuOptions$AccentMode   (dev/sober/gui/MenuOptions$AccentMode.class)
final enum class MenuOptions$AccentMode extends java/lang/Enum {
    static final enum MenuOptions$AccentMode Static;
    static final enum MenuOptions$AccentMode Rainbow;
    static final enum MenuOptions$AccentMode Galaxy;
    private static final /*syn*/ MenuOptions$AccentMode[] $VALUES;
    
    static MenuOptions$AccentMode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/MenuOptions$AccentMode;) dev/sober/gui/MenuOptions$AccentMode.$VALUES.clone());
    }
    
    static MenuOptions$AccentMode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/MenuOptions$AccentMode) java/lang/Enum.valueOf(class dev/sober/gui/MenuOptions$AccentMode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ MenuOptions$AccentMode[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/gui/MenuOptions$AccentMode[] */
        new array[0] = dev/sober/gui/MenuOptions$AccentMode.Static;
        new array[1] = dev/sober/gui/MenuOptions$AccentMode.Rainbow;
        new array[2] = dev/sober/gui/MenuOptions$AccentMode.Galaxy;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/gui/MenuOptions$AccentMode('Static', 0);
        dev/sober/gui/MenuOptions$AccentMode.Static = new dev/sober/gui/MenuOptions$AccentMode('Static', 0);
        new dev/sober/gui/MenuOptions$AccentMode('Rainbow', 1);
        dev/sober/gui/MenuOptions$AccentMode.Rainbow = new dev/sober/gui/MenuOptions$AccentMode('Rainbow', 1);
        new dev/sober/gui/MenuOptions$AccentMode('Galaxy', 2);
        dev/sober/gui/MenuOptions$AccentMode.Galaxy = new dev/sober/gui/MenuOptions$AccentMode('Galaxy', 2);
        dev/sober/gui/MenuOptions$AccentMode.$VALUES = dev/sober/gui/MenuOptions$AccentMode.$values();
        return;
    }
}
