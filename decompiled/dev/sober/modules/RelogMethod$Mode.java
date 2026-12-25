// === dev/sober/modules/RelogMethod$Mode   (dev/sober/modules/RelogMethod$Mode.class)
final enum class RelogMethod$Mode extends java/lang/Enum {
    static final enum RelogMethod$Mode Height;
    static final enum RelogMethod$Mode Keybind;
    private static final /*syn*/ RelogMethod$Mode[] $VALUES;
    
    static RelogMethod$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/RelogMethod$Mode;) dev/sober/modules/RelogMethod$Mode.$VALUES.clone());
    }
    
    static RelogMethod$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/RelogMethod$Mode) java/lang/Enum.valueOf(class dev/sober/modules/RelogMethod$Mode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ RelogMethod$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/RelogMethod$Mode[] */
        new array[0] = dev/sober/modules/RelogMethod$Mode.Height;
        new array[1] = dev/sober/modules/RelogMethod$Mode.Keybind;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/RelogMethod$Mode('Height', 0);
        dev/sober/modules/RelogMethod$Mode.Height = new dev/sober/modules/RelogMethod$Mode('Height', 0);
        new dev/sober/modules/RelogMethod$Mode('Keybind', 1);
        dev/sober/modules/RelogMethod$Mode.Keybind = new dev/sober/modules/RelogMethod$Mode('Keybind', 1);
        dev/sober/modules/RelogMethod$Mode.$VALUES = dev/sober/modules/RelogMethod$Mode.$values();
        return;
    }
}
