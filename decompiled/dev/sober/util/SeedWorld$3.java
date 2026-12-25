// === dev/sober/util/SeedWorld$3   (dev/sober/util/SeedWorld$3.class)
 class SeedWorld$3 extends java/util/LinkedHashMap {
    
     void <init>(int int, float float, boolean boolean) {
            // stack=4 locals=4 len=6
        super(int, float, boolean);
        return;
    }
    
    protected boolean removeEldestEntry(Map$Entry mapEntry) {
            // stack=2 locals=2 len=8
        if (this.size() <= 80000) goto L13;
        goto L14;
          L13:
          L14:
        return 0;
    }
}
