// === dev/sober/modules/RtpMethod$Mode   (dev/sober/modules/RtpMethod$Mode.class)
final enum class RtpMethod$Mode extends java/lang/Enum {
    static final enum RtpMethod$Mode Smart;
    static final enum RtpMethod$Mode MaxDistance;
    private static final /*syn*/ RtpMethod$Mode[] $VALUES;
    
    static RtpMethod$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/RtpMethod$Mode;) dev/sober/modules/RtpMethod$Mode.$VALUES.clone());
    }
    
    static RtpMethod$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/RtpMethod$Mode) java/lang/Enum.valueOf(class dev/sober/modules/RtpMethod$Mode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ RtpMethod$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/RtpMethod$Mode[] */
        new array[0] = dev/sober/modules/RtpMethod$Mode.Smart;
        new array[1] = dev/sober/modules/RtpMethod$Mode.MaxDistance;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/RtpMethod$Mode('Smart', 0);
        dev/sober/modules/RtpMethod$Mode.Smart = new dev/sober/modules/RtpMethod$Mode('Smart', 0);
        new dev/sober/modules/RtpMethod$Mode('MaxDistance', 1);
        dev/sober/modules/RtpMethod$Mode.MaxDistance = new dev/sober/modules/RtpMethod$Mode('MaxDistance', 1);
        dev/sober/modules/RtpMethod$Mode.$VALUES = dev/sober/modules/RtpMethod$Mode.$values();
        return;
    }
}
