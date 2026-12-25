// === dev/sober/modules/RtpMethod$1   (dev/sober/modules/RtpMethod$1.class)
 class RtpMethod$1 extends dev/sober/setting/IntSetting {
    
     void <init>(RtpMethod rtpMethod, String s, String s2, int int, int int2, int int3) {
            // stack=6 locals=7 len=8
        super(s, s2, int, int2, int3);
        return;
    }
    
     String display() {
            // stack=2 locals=1 len=8
        return [lambda: makeConcatWithConstants(((java/lang/Integer) this.value).intValue() * 100)];
    }
}
