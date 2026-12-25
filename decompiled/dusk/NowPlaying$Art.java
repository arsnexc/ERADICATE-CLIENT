// === dusk/NowPlaying$Art   (dusk/NowPlaying$Art.class)
final class NowPlaying$Art extends java/lang/Record {
    private final String key;
    private final int size;
    private final byte[] rgba;
    private final int accent;
    private final int hash;
    
     void <init>(String s, int int, byte[] byteArr, int int2, int int3) {
            // stack=2 locals=6 len=18
        super();
        this.key = s;
        this.size = int;
        this.rgba = byteArr;
        this.accent = int2;
        this.hash = int3;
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
    
     int size() {
            // stack=1 locals=1 len=3
        return this.size;
    }
    
     byte[] rgba() {
            // stack=1 locals=1 len=3
        return this.rgba;
    }
    
     int accent() {
            // stack=1 locals=1 len=3
        return this.accent;
    }
    
     int hash() {
            // stack=1 locals=1 len=3
        return this.hash;
    }
}
