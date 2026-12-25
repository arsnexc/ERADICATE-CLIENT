// === dusk/air/o$m   (dusk/air/o$m.class)
final class o$m extends java/lang/Record {
    private final long due;
    private final double distance;
    
    private void <init>(long long, double double) {
            // stack=3 locals=5 len=9
        super();
        this.due = long;
        this.distance = double;
        return;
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
    
     long due() {
            // stack=2 locals=1 len=3
        return this.due;
    }
    
     double distance() {
            // stack=2 locals=1 len=3
        return this.distance;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
