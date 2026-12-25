// === dev/sober/gui/GlassScreen$Open   (dev/sober/gui/GlassScreen$Open.class)
final enum class GlassScreen$Open extends java/lang/Enum {
    static final enum GlassScreen$Open INLINE;
    static final enum GlassScreen$Open SIDE;
    static final enum GlassScreen$Open POPOVER;
    static final enum GlassScreen$Open PAGE;
    private final String title;
    private static final /*syn*/ GlassScreen$Open[] $VALUES;
    
    static GlassScreen$Open[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/GlassScreen$Open;) dev/sober/gui/GlassScreen$Open.$VALUES.clone());
    }
    
    static GlassScreen$Open valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/GlassScreen$Open) java/lang/Enum.valueOf(class dev/sober/gui/GlassScreen$Open, s));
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
    
    private static /*syn*/ GlassScreen$Open[] $values() {
            // stack=4 locals=0 len=19
        /* new dev/sober/gui/GlassScreen$Open[] */
        new array[0] = dev/sober/gui/GlassScreen$Open.INLINE;
        new array[1] = dev/sober/gui/GlassScreen$Open.SIDE;
        new array[2] = dev/sober/gui/GlassScreen$Open.POPOVER;
        new array[3] = dev/sober/gui/GlassScreen$Open.PAGE;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=31
        new dev/sober/gui/GlassScreen$Open('INLINE', 0, 'In The List');
        dev/sober/gui/GlassScreen$Open.INLINE = new dev/sober/gui/GlassScreen$Open('INLINE', 0, 'In The List');
        new dev/sober/gui/GlassScreen$Open('SIDE', 1, 'Side Panel');
        dev/sober/gui/GlassScreen$Open.SIDE = new dev/sober/gui/GlassScreen$Open('SIDE', 1, 'Side Panel');
        new dev/sober/gui/GlassScreen$Open('POPOVER', 2, 'Popover');
        dev/sober/gui/GlassScreen$Open.POPOVER = new dev/sober/gui/GlassScreen$Open('POPOVER', 2, 'Popover');
        new dev/sober/gui/GlassScreen$Open('PAGE', 3, 'Own Page');
        dev/sober/gui/GlassScreen$Open.PAGE = new dev/sober/gui/GlassScreen$Open('PAGE', 3, 'Own Page');
        dev/sober/gui/GlassScreen$Open.$VALUES = dev/sober/gui/GlassScreen$Open.$values();
        return;
    }
}
