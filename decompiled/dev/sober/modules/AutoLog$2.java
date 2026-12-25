// === dev/sober/modules/AutoLog$2   (dev/sober/modules/AutoLog$2.class)
 class AutoLog$2 extends dev/sober/setting/IntSetting {
    
     void <init>(AutoLog autoLog, String s, String s2, int int, int int2, int int3) {
            // stack=6 locals=7 len=8
        super(s, s2, int, int2, int3);
        return;
    }
    
     String display() {
            // stack=1 locals=1 len=12
        if (((java/lang/Integer) this.value).intValue() != 0) goto L18;
        goto L30;
          L18:
          L30:
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.value))];
    }
}
