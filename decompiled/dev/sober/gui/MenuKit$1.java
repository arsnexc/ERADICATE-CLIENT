// === dev/sober/gui/MenuKit$1   (dev/sober/gui/MenuKit$1.class)
 class MenuKit$1 extends java/util/LinkedHashMap {
    final /*syn*/ int val$var0;
    
     void <init>(int int, float float, boolean boolean, int int2) {
            // stack=4 locals=5 len=9
        this.val$var0 = int2;
        super(int, float, boolean);
        return;
    }
    
    protected boolean removeEldestEntry(Map$Entry mapEntry) {
            // stack=2 locals=2 len=9
        if (this.size() <= this.val$var0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
}
