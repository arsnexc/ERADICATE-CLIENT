// === dev/sober/modules/Product$Enchant   (dev/sober/modules/Product$Enchant.class)
final class Product$Enchant extends java/lang/Record {
    private final String key;
    private final String name;
    private final int level;
    
     void <init>(String s, String s2, int int) {
            // stack=2 locals=4 len=12
        super();
        this.key = s;
        this.name = s2;
        this.level = int;
        return;
    }
    
     String label() {
            // stack=3 locals=1 len=13
        if (this.level <= 1) goto L24;
        goto L26;
          L24:
          L26:
        return [lambda: makeConcatWithConstants([lambda: makeConcatWithConstants(this.level)], '')];
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     String key() {
            // stack=1 locals=1 len=3
        return this.key;
    }
    
     String name() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
     int level() {
            // stack=1 locals=1 len=3
        return this.level;
    }
}
