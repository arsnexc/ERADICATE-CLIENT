// === dev/sober/gui/DropdownScreen$Kind   (dev/sober/gui/DropdownScreen$Kind.class)
final enum class DropdownScreen$Kind extends java/lang/Enum {
    static final enum DropdownScreen$Kind HEADER;
    static final enum DropdownScreen$Kind MODULE;
    static final enum DropdownScreen$Kind SETTING;
    static final enum DropdownScreen$Kind HEX;
    static final enum DropdownScreen$Kind PRESET;
    static final enum DropdownScreen$Kind BIND;
    static final enum DropdownScreen$Kind WHEEL;
    static final enum DropdownScreen$Kind BRIGHTNESS;
    static final enum DropdownScreen$Kind ALPHA;
    static final enum DropdownScreen$Kind SEARCH;
    static final enum DropdownScreen$Kind LAYOUT;
    static final enum DropdownScreen$Kind BOTTOM;
    static final enum DropdownScreen$Kind MORE;
    static final enum DropdownScreen$Kind CONFIGS;
    static final enum DropdownScreen$Kind CONFIG_SLOT;
    static final enum DropdownScreen$Kind CONFIG_ACTION;
    static final enum DropdownScreen$Kind STATUS;
    static final enum DropdownScreen$Kind PANEL;
    private static final /*syn*/ DropdownScreen$Kind[] $VALUES;
    
    static DropdownScreen$Kind[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/DropdownScreen$Kind;) dev/sober/gui/DropdownScreen$Kind.$VALUES.clone());
    }
    
    static DropdownScreen$Kind valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/DropdownScreen$Kind) java/lang/Enum.valueOf(class dev/sober/gui/DropdownScreen$Kind, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ DropdownScreen$Kind[] $values() {
            // stack=4 locals=0 len=75
        /* new dev/sober/gui/DropdownScreen$Kind[] */
        new array[0] = dev/sober/gui/DropdownScreen$Kind.HEADER;
        new array[1] = dev/sober/gui/DropdownScreen$Kind.MODULE;
        new array[2] = dev/sober/gui/DropdownScreen$Kind.SETTING;
        new array[3] = dev/sober/gui/DropdownScreen$Kind.HEX;
        new array[4] = dev/sober/gui/DropdownScreen$Kind.PRESET;
        new array[5] = dev/sober/gui/DropdownScreen$Kind.BIND;
        new array[6] = dev/sober/gui/DropdownScreen$Kind.WHEEL;
        new array[7] = dev/sober/gui/DropdownScreen$Kind.BRIGHTNESS;
        new array[8] = dev/sober/gui/DropdownScreen$Kind.ALPHA;
        new array[9] = dev/sober/gui/DropdownScreen$Kind.SEARCH;
        new array[10] = dev/sober/gui/DropdownScreen$Kind.LAYOUT;
        new array[11] = dev/sober/gui/DropdownScreen$Kind.BOTTOM;
        new array[12] = dev/sober/gui/DropdownScreen$Kind.MORE;
        new array[13] = dev/sober/gui/DropdownScreen$Kind.CONFIGS;
        new array[14] = dev/sober/gui/DropdownScreen$Kind.CONFIG_SLOT;
        new array[15] = dev/sober/gui/DropdownScreen$Kind.CONFIG_ACTION;
        new array[16] = dev/sober/gui/DropdownScreen$Kind.STATUS;
        new array[17] = dev/sober/gui/DropdownScreen$Kind.PANEL;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=111
        new dev/sober/gui/DropdownScreen$Kind('HEADER', 0);
        dev/sober/gui/DropdownScreen$Kind.HEADER = new dev/sober/gui/DropdownScreen$Kind('HEADER', 0);
        new dev/sober/gui/DropdownScreen$Kind('MODULE', 1);
        dev/sober/gui/DropdownScreen$Kind.MODULE = new dev/sober/gui/DropdownScreen$Kind('MODULE', 1);
        new dev/sober/gui/DropdownScreen$Kind('SETTING', 2);
        dev/sober/gui/DropdownScreen$Kind.SETTING = new dev/sober/gui/DropdownScreen$Kind('SETTING', 2);
        new dev/sober/gui/DropdownScreen$Kind('HEX', 3);
        dev/sober/gui/DropdownScreen$Kind.HEX = new dev/sober/gui/DropdownScreen$Kind('HEX', 3);
        new dev/sober/gui/DropdownScreen$Kind('PRESET', 4);
        dev/sober/gui/DropdownScreen$Kind.PRESET = new dev/sober/gui/DropdownScreen$Kind('PRESET', 4);
        new dev/sober/gui/DropdownScreen$Kind('BIND', 5);
        dev/sober/gui/DropdownScreen$Kind.BIND = new dev/sober/gui/DropdownScreen$Kind('BIND', 5);
        new dev/sober/gui/DropdownScreen$Kind('WHEEL', 6);
        dev/sober/gui/DropdownScreen$Kind.WHEEL = new dev/sober/gui/DropdownScreen$Kind('WHEEL', 6);
        new dev/sober/gui/DropdownScreen$Kind('BRIGHTNESS', 7);
        dev/sober/gui/DropdownScreen$Kind.BRIGHTNESS = new dev/sober/gui/DropdownScreen$Kind('BRIGHTNESS', 7);
        new dev/sober/gui/DropdownScreen$Kind('ALPHA', 8);
        dev/sober/gui/DropdownScreen$Kind.ALPHA = new dev/sober/gui/DropdownScreen$Kind('ALPHA', 8);
        new dev/sober/gui/DropdownScreen$Kind('SEARCH', 9);
        dev/sober/gui/DropdownScreen$Kind.SEARCH = new dev/sober/gui/DropdownScreen$Kind('SEARCH', 9);
        new dev/sober/gui/DropdownScreen$Kind('LAYOUT', 10);
        dev/sober/gui/DropdownScreen$Kind.LAYOUT = new dev/sober/gui/DropdownScreen$Kind('LAYOUT', 10);
        new dev/sober/gui/DropdownScreen$Kind('BOTTOM', 11);
        dev/sober/gui/DropdownScreen$Kind.BOTTOM = new dev/sober/gui/DropdownScreen$Kind('BOTTOM', 11);
        new dev/sober/gui/DropdownScreen$Kind('MORE', 12);
        dev/sober/gui/DropdownScreen$Kind.MORE = new dev/sober/gui/DropdownScreen$Kind('MORE', 12);
        new dev/sober/gui/DropdownScreen$Kind('CONFIGS', 13);
        dev/sober/gui/DropdownScreen$Kind.CONFIGS = new dev/sober/gui/DropdownScreen$Kind('CONFIGS', 13);
        new dev/sober/gui/DropdownScreen$Kind('CONFIG_SLOT', 14);
        dev/sober/gui/DropdownScreen$Kind.CONFIG_SLOT = new dev/sober/gui/DropdownScreen$Kind('CONFIG_SLOT', 14);
        new dev/sober/gui/DropdownScreen$Kind('CONFIG_ACTION', 15);
        dev/sober/gui/DropdownScreen$Kind.CONFIG_ACTION = new dev/sober/gui/DropdownScreen$Kind('CONFIG_ACTION', 15);
        new dev/sober/gui/DropdownScreen$Kind('STATUS', 16);
        dev/sober/gui/DropdownScreen$Kind.STATUS = new dev/sober/gui/DropdownScreen$Kind('STATUS', 16);
        new dev/sober/gui/DropdownScreen$Kind('PANEL', 17);
        dev/sober/gui/DropdownScreen$Kind.PANEL = new dev/sober/gui/DropdownScreen$Kind('PANEL', 17);
        dev/sober/gui/DropdownScreen$Kind.$VALUES = dev/sober/gui/DropdownScreen$Kind.$values();
        return;
    }
}
