// === dev/sober/gui/MenuOptions$SoundPack   (dev/sober/gui/MenuOptions$SoundPack.class)
final enum class MenuOptions$SoundPack extends java/lang/Enum {
    static final enum MenuOptions$SoundPack Glass;
    static final enum MenuOptions$SoundPack Glide;
    static final enum MenuOptions$SoundPack Pulse;
    static final enum MenuOptions$SoundPack Silk;
    static final enum MenuOptions$SoundPack Minecraft;
    private static final /*syn*/ MenuOptions$SoundPack[] $VALUES;
    
    static MenuOptions$SoundPack[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/MenuOptions$SoundPack;) dev/sober/gui/MenuOptions$SoundPack.$VALUES.clone());
    }
    
    static MenuOptions$SoundPack valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/MenuOptions$SoundPack) java/lang/Enum.valueOf(class dev/sober/gui/MenuOptions$SoundPack, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ MenuOptions$SoundPack[] $values() {
            // stack=4 locals=0 len=23
        /* new dev/sober/gui/MenuOptions$SoundPack[] */
        new array[0] = dev/sober/gui/MenuOptions$SoundPack.Glass;
        new array[1] = dev/sober/gui/MenuOptions$SoundPack.Glide;
        new array[2] = dev/sober/gui/MenuOptions$SoundPack.Pulse;
        new array[3] = dev/sober/gui/MenuOptions$SoundPack.Silk;
        new array[4] = dev/sober/gui/MenuOptions$SoundPack.Minecraft;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=33
        new dev/sober/gui/MenuOptions$SoundPack('Glass', 0);
        dev/sober/gui/MenuOptions$SoundPack.Glass = new dev/sober/gui/MenuOptions$SoundPack('Glass', 0);
        new dev/sober/gui/MenuOptions$SoundPack('Glide', 1);
        dev/sober/gui/MenuOptions$SoundPack.Glide = new dev/sober/gui/MenuOptions$SoundPack('Glide', 1);
        new dev/sober/gui/MenuOptions$SoundPack('Pulse', 2);
        dev/sober/gui/MenuOptions$SoundPack.Pulse = new dev/sober/gui/MenuOptions$SoundPack('Pulse', 2);
        new dev/sober/gui/MenuOptions$SoundPack('Silk', 3);
        dev/sober/gui/MenuOptions$SoundPack.Silk = new dev/sober/gui/MenuOptions$SoundPack('Silk', 3);
        new dev/sober/gui/MenuOptions$SoundPack('Minecraft', 4);
        dev/sober/gui/MenuOptions$SoundPack.Minecraft = new dev/sober/gui/MenuOptions$SoundPack('Minecraft', 4);
        dev/sober/gui/MenuOptions$SoundPack.$VALUES = dev/sober/gui/MenuOptions$SoundPack.$values();
        return;
    }
}
