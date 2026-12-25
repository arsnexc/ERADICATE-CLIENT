// === dev/sober/gui/SettingsPane$Kind   (dev/sober/gui/SettingsPane$Kind.class)
final enum class SettingsPane$Kind extends java/lang/Enum {
    static final enum SettingsPane$Kind SETTING;
    static final enum SettingsPane$Kind HEX;
    static final enum SettingsPane$Kind PRESET;
    static final enum SettingsPane$Kind STATUS;
    static final enum SettingsPane$Kind BIND;
    static final enum SettingsPane$Kind WHEEL;
    static final enum SettingsPane$Kind BRIGHTNESS;
    static final enum SettingsPane$Kind ALPHA;
    static final enum SettingsPane$Kind CONFIG_SLOT;
    static final enum SettingsPane$Kind CONFIG_ACTION;
    static final enum SettingsPane$Kind CONFIG_CODE;
    private static final /*syn*/ SettingsPane$Kind[] $VALUES;
    
    static SettingsPane$Kind[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/SettingsPane$Kind;) dev/sober/gui/SettingsPane$Kind.$VALUES.clone());
    }
    
    static SettingsPane$Kind valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/SettingsPane$Kind) java/lang/Enum.valueOf(class dev/sober/gui/SettingsPane$Kind, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ SettingsPane$Kind[] $values() {
            // stack=4 locals=0 len=47
        /* new dev/sober/gui/SettingsPane$Kind[] */
        new array[0] = dev/sober/gui/SettingsPane$Kind.SETTING;
        new array[1] = dev/sober/gui/SettingsPane$Kind.HEX;
        new array[2] = dev/sober/gui/SettingsPane$Kind.PRESET;
        new array[3] = dev/sober/gui/SettingsPane$Kind.STATUS;
        new array[4] = dev/sober/gui/SettingsPane$Kind.BIND;
        new array[5] = dev/sober/gui/SettingsPane$Kind.WHEEL;
        new array[6] = dev/sober/gui/SettingsPane$Kind.BRIGHTNESS;
        new array[7] = dev/sober/gui/SettingsPane$Kind.ALPHA;
        new array[8] = dev/sober/gui/SettingsPane$Kind.CONFIG_SLOT;
        new array[9] = dev/sober/gui/SettingsPane$Kind.CONFIG_ACTION;
        new array[10] = dev/sober/gui/SettingsPane$Kind.CONFIG_CODE;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=69
        new dev/sober/gui/SettingsPane$Kind('SETTING', 0);
        dev/sober/gui/SettingsPane$Kind.SETTING = new dev/sober/gui/SettingsPane$Kind('SETTING', 0);
        new dev/sober/gui/SettingsPane$Kind('HEX', 1);
        dev/sober/gui/SettingsPane$Kind.HEX = new dev/sober/gui/SettingsPane$Kind('HEX', 1);
        new dev/sober/gui/SettingsPane$Kind('PRESET', 2);
        dev/sober/gui/SettingsPane$Kind.PRESET = new dev/sober/gui/SettingsPane$Kind('PRESET', 2);
        new dev/sober/gui/SettingsPane$Kind('STATUS', 3);
        dev/sober/gui/SettingsPane$Kind.STATUS = new dev/sober/gui/SettingsPane$Kind('STATUS', 3);
        new dev/sober/gui/SettingsPane$Kind('BIND', 4);
        dev/sober/gui/SettingsPane$Kind.BIND = new dev/sober/gui/SettingsPane$Kind('BIND', 4);
        new dev/sober/gui/SettingsPane$Kind('WHEEL', 5);
        dev/sober/gui/SettingsPane$Kind.WHEEL = new dev/sober/gui/SettingsPane$Kind('WHEEL', 5);
        new dev/sober/gui/SettingsPane$Kind('BRIGHTNESS', 6);
        dev/sober/gui/SettingsPane$Kind.BRIGHTNESS = new dev/sober/gui/SettingsPane$Kind('BRIGHTNESS', 6);
        new dev/sober/gui/SettingsPane$Kind('ALPHA', 7);
        dev/sober/gui/SettingsPane$Kind.ALPHA = new dev/sober/gui/SettingsPane$Kind('ALPHA', 7);
        new dev/sober/gui/SettingsPane$Kind('CONFIG_SLOT', 8);
        dev/sober/gui/SettingsPane$Kind.CONFIG_SLOT = new dev/sober/gui/SettingsPane$Kind('CONFIG_SLOT', 8);
        new dev/sober/gui/SettingsPane$Kind('CONFIG_ACTION', 9);
        dev/sober/gui/SettingsPane$Kind.CONFIG_ACTION = new dev/sober/gui/SettingsPane$Kind('CONFIG_ACTION', 9);
        new dev/sober/gui/SettingsPane$Kind('CONFIG_CODE', 10);
        dev/sober/gui/SettingsPane$Kind.CONFIG_CODE = new dev/sober/gui/SettingsPane$Kind('CONFIG_CODE', 10);
        dev/sober/gui/SettingsPane$Kind.$VALUES = dev/sober/gui/SettingsPane$Kind.$values();
        return;
    }
}
