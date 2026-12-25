// === dev/sober/gui/MenuOptions$Style   (dev/sober/gui/MenuOptions$Style.class)
final enum class MenuOptions$Style extends java/lang/Enum {
    static final enum MenuOptions$Style Panel;
    static final enum MenuOptions$Style Dropdown;
    private final String title;
    private static final /*syn*/ MenuOptions$Style[] $VALUES;
    
    static MenuOptions$Style[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/MenuOptions$Style;) dev/sober/gui/MenuOptions$Style.$VALUES.clone());
    }
    
    static MenuOptions$Style valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/MenuOptions$Style) java/lang/Enum.valueOf(class dev/sober/gui/MenuOptions$Style, s));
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
    
    private static /*syn*/ MenuOptions$Style[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/gui/MenuOptions$Style[] */
        new array[0] = dev/sober/gui/MenuOptions$Style.Panel;
        new array[1] = dev/sober/gui/MenuOptions$Style.Dropdown;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=17
        new dev/sober/gui/MenuOptions$Style('Panel', 0, 'Panel');
        dev/sober/gui/MenuOptions$Style.Panel = new dev/sober/gui/MenuOptions$Style('Panel', 0, 'Panel');
        new dev/sober/gui/MenuOptions$Style('Dropdown', 1, 'Dropdown');
        dev/sober/gui/MenuOptions$Style.Dropdown = new dev/sober/gui/MenuOptions$Style('Dropdown', 1, 'Dropdown');
        dev/sober/gui/MenuOptions$Style.$VALUES = dev/sober/gui/MenuOptions$Style.$values();
        return;
    }
}
