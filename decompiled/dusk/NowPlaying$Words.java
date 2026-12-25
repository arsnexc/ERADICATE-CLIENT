// === dusk/NowPlaying$Words   (dusk/NowPlaying$Words.class)
final class NowPlaying$Words extends java/lang/Record {
    private final String key;
    private final NavigableMap lines;
    
     void <init>(String s, NavigableMap navigableMap) {
            // stack=2 locals=3 len=9
        super();
        this.key = s;
        this.lines = navigableMap;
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
    
     String key() {
            // stack=1 locals=1 len=3
        return this.key;
    }
    
     NavigableMap lines() {
            // stack=1 locals=1 len=3
        return this.lines;
    }
}
