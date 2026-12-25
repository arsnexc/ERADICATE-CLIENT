// === dev/sober/gui/MenuOptions$Format   (dev/sober/gui/MenuOptions$Format.class)
final enum class MenuOptions$Format extends java/lang/Enum {
    static final enum MenuOptions$Format Standard;
    static final enum MenuOptions$Format LiquidGlass;
    private final String title;
    private static final /*syn*/ MenuOptions$Format[] $VALUES;
    
    static MenuOptions$Format[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/MenuOptions$Format;) dev/sober/gui/MenuOptions$Format.$VALUES.clone());
    }
    
    static MenuOptions$Format valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/MenuOptions$Format) java/lang/Enum.valueOf(class dev/sober/gui/MenuOptions$Format, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.title = s2;
        return;
    }
    
     String toString() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
    private static /*syn*/ MenuOptions$Format[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/gui/MenuOptions$Format[] */
        new array[0] = dev/sober/gui/MenuOptions$Format.Standard;
        new array[1] = dev/sober/gui/MenuOptions$Format.LiquidGlass;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=17
        new dev/sober/gui/MenuOptions$Format('Standard', 0, 'Standard');
        dev/sober/gui/MenuOptions$Format.Standard = new dev/sober/gui/MenuOptions$Format('Standard', 0, 'Standard');
        new dev/sober/gui/MenuOptions$Format('LiquidGlass', 1, 'Liquid Glass');
        dev/sober/gui/MenuOptions$Format.LiquidGlass = new dev/sober/gui/MenuOptions$Format('LiquidGlass', 1, 'Liquid Glass');
        dev/sober/gui/MenuOptions$Format.$VALUES = dev/sober/gui/MenuOptions$Format.$values();
        return;
    }
}
