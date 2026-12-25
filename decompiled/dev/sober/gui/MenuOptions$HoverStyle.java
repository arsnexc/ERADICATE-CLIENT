// === dev/sober/gui/MenuOptions$HoverStyle   (dev/sober/gui/MenuOptions$HoverStyle.class)
final enum class MenuOptions$HoverStyle extends java/lang/Enum {
    static final enum MenuOptions$HoverStyle Glide;
    static final enum MenuOptions$HoverStyle Silk;
    static final enum MenuOptions$HoverStyle Bubble;
    static final enum MenuOptions$HoverStyle Crystal;
    static final enum MenuOptions$HoverStyle Wood;
    static final enum MenuOptions$HoverStyle Tick;
    static final enum MenuOptions$HoverStyle Classic;
    private static final /*syn*/ MenuOptions$HoverStyle[] $VALUES;
    
    static MenuOptions$HoverStyle[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/MenuOptions$HoverStyle;) dev/sober/gui/MenuOptions$HoverStyle.$VALUES.clone());
    }
    
    static MenuOptions$HoverStyle valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/MenuOptions$HoverStyle) java/lang/Enum.valueOf(class dev/sober/gui/MenuOptions$HoverStyle, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ MenuOptions$HoverStyle[] $values() {
            // stack=4 locals=0 len=31
        /* new dev/sober/gui/MenuOptions$HoverStyle[] */
        new array[0] = dev/sober/gui/MenuOptions$HoverStyle.Glide;
        new array[1] = dev/sober/gui/MenuOptions$HoverStyle.Silk;
        new array[2] = dev/sober/gui/MenuOptions$HoverStyle.Bubble;
        new array[3] = dev/sober/gui/MenuOptions$HoverStyle.Crystal;
        new array[4] = dev/sober/gui/MenuOptions$HoverStyle.Wood;
        new array[5] = dev/sober/gui/MenuOptions$HoverStyle.Tick;
        new array[6] = dev/sober/gui/MenuOptions$HoverStyle.Classic;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=45
        new dev/sober/gui/MenuOptions$HoverStyle('Glide', 0);
        dev/sober/gui/MenuOptions$HoverStyle.Glide = new dev/sober/gui/MenuOptions$HoverStyle('Glide', 0);
        new dev/sober/gui/MenuOptions$HoverStyle('Silk', 1);
        dev/sober/gui/MenuOptions$HoverStyle.Silk = new dev/sober/gui/MenuOptions$HoverStyle('Silk', 1);
        new dev/sober/gui/MenuOptions$HoverStyle('Bubble', 2);
        dev/sober/gui/MenuOptions$HoverStyle.Bubble = new dev/sober/gui/MenuOptions$HoverStyle('Bubble', 2);
        new dev/sober/gui/MenuOptions$HoverStyle('Crystal', 3);
        dev/sober/gui/MenuOptions$HoverStyle.Crystal = new dev/sober/gui/MenuOptions$HoverStyle('Crystal', 3);
        new dev/sober/gui/MenuOptions$HoverStyle('Wood', 4);
        dev/sober/gui/MenuOptions$HoverStyle.Wood = new dev/sober/gui/MenuOptions$HoverStyle('Wood', 4);
        new dev/sober/gui/MenuOptions$HoverStyle('Tick', 5);
        dev/sober/gui/MenuOptions$HoverStyle.Tick = new dev/sober/gui/MenuOptions$HoverStyle('Tick', 5);
        new dev/sober/gui/MenuOptions$HoverStyle('Classic', 6);
        dev/sober/gui/MenuOptions$HoverStyle.Classic = new dev/sober/gui/MenuOptions$HoverStyle('Classic', 6);
        dev/sober/gui/MenuOptions$HoverStyle.$VALUES = dev/sober/gui/MenuOptions$HoverStyle.$values();
        return;
    }
}
