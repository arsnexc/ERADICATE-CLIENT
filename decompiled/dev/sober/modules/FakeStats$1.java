// === dev/sober/modules/FakeStats$1   (dev/sober/modules/FakeStats$1.class)
 class FakeStats$1 extends dev/sober/setting/IntSetting {
    
     void <init>(String s, String s2, int int, int int2, int int3) {
            // stack=6 locals=6 len=8
        super(s, s2, int, int2, int3);
        return;
    }
    
     String display() {
            // stack=1 locals=1 len=11
        if (((java/lang/Integer) this.value).intValue() != 0) goto L18;
        goto L25;
          L18:
          L25:
        return java/lang/String.valueOf(this.value);
    }
}
