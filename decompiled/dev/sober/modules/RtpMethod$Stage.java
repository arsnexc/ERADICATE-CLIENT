// === dev/sober/modules/RtpMethod$Stage   (dev/sober/modules/RtpMethod$Stage.class)
final enum class RtpMethod$Stage extends java/lang/Enum {
    static final enum RtpMethod$Stage SEND;
    static final enum RtpMethod$Stage TELEPORT;
    static final enum RtpMethod$Stage CHECK;
    static final enum RtpMethod$Stage WAIT;
    private static final /*syn*/ RtpMethod$Stage[] $VALUES;
    
    static RtpMethod$Stage[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/RtpMethod$Stage;) dev/sober/modules/RtpMethod$Stage.$VALUES.clone());
    }
    
    static RtpMethod$Stage valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/RtpMethod$Stage) java/lang/Enum.valueOf(class dev/sober/modules/RtpMethod$Stage, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ RtpMethod$Stage[] $values() {
            // stack=4 locals=0 len=19
        /* new dev/sober/modules/RtpMethod$Stage[] */
        new array[0] = dev/sober/modules/RtpMethod$Stage.SEND;
        new array[1] = dev/sober/modules/RtpMethod$Stage.TELEPORT;
        new array[2] = dev/sober/modules/RtpMethod$Stage.CHECK;
        new array[3] = dev/sober/modules/RtpMethod$Stage.WAIT;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dev/sober/modules/RtpMethod$Stage('SEND', 0);
        dev/sober/modules/RtpMethod$Stage.SEND = new dev/sober/modules/RtpMethod$Stage('SEND', 0);
        new dev/sober/modules/RtpMethod$Stage('TELEPORT', 1);
        dev/sober/modules/RtpMethod$Stage.TELEPORT = new dev/sober/modules/RtpMethod$Stage('TELEPORT', 1);
        new dev/sober/modules/RtpMethod$Stage('CHECK', 2);
        dev/sober/modules/RtpMethod$Stage.CHECK = new dev/sober/modules/RtpMethod$Stage('CHECK', 2);
        new dev/sober/modules/RtpMethod$Stage('WAIT', 3);
        dev/sober/modules/RtpMethod$Stage.WAIT = new dev/sober/modules/RtpMethod$Stage('WAIT', 3);
        dev/sober/modules/RtpMethod$Stage.$VALUES = dev/sober/modules/RtpMethod$Stage.$values();
        return;
    }
}
