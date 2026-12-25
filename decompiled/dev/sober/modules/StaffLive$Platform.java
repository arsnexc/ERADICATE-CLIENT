// === dev/sober/modules/StaffLive$Platform   (dev/sober/modules/StaffLive$Platform.class)
final enum class StaffLive$Platform extends java/lang/Enum {
    static final enum StaffLive$Platform YouTube;
    static final enum StaffLive$Platform TikTok;
    final String title;
    private static final /*syn*/ StaffLive$Platform[] $VALUES;
    
    static StaffLive$Platform[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/StaffLive$Platform;) dev/sober/modules/StaffLive$Platform.$VALUES.clone());
    }
    
    static StaffLive$Platform valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/StaffLive$Platform) java/lang/Enum.valueOf(class dev/sober/modules/StaffLive$Platform, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.title = s2;
        return;
    }
    
    private static /*syn*/ StaffLive$Platform[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/StaffLive$Platform[] */
        new array[0] = dev/sober/modules/StaffLive$Platform.YouTube;
        new array[1] = dev/sober/modules/StaffLive$Platform.TikTok;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=17
        new dev/sober/modules/StaffLive$Platform('YouTube', 0, 'YouTube');
        dev/sober/modules/StaffLive$Platform.YouTube = new dev/sober/modules/StaffLive$Platform('YouTube', 0, 'YouTube');
        new dev/sober/modules/StaffLive$Platform('TikTok', 1, 'TikTok');
        dev/sober/modules/StaffLive$Platform.TikTok = new dev/sober/modules/StaffLive$Platform('TikTok', 1, 'TikTok');
        dev/sober/modules/StaffLive$Platform.$VALUES = dev/sober/modules/StaffLive$Platform.$values();
        return;
    }
}
