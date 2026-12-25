// === dusk/NowPlaying$Track   (dusk/NowPlaying$Track.class)
final class NowPlaying$Track extends java/lang/Record {
    private final String title;
    private final String artist;
    private final long pos;
    private final long duration;
    private final boolean playing;
    private final long at;
    
     void <init>(String s, String s2, long long, long long2, boolean boolean, long long3) {
            // stack=3 locals=10 len=21
        super();
        this.title = s;
        this.artist = s2;
        this.pos = long;
        this.duration = long2;
        this.playing = boolean;
        this.at = long3;
        return;
    }
    
     String key() {
            // stack=2 locals=1 len=6
        return [lambda: makeConcatWithConstants(this.artist, this.title)];
    }
    
     long time() {
            // stack=6 locals=3 len=29
        if (this.playing == 0) goto L26;
        goto L27;
          L26:
          L27:
        l1 = java/lang/System.nanoTime() - this.at / 1000000 + 0L;
        // lcmp this.duration <=> 0L
        if (cmp <= 0) goto L50;
        goto L51;
          L50:
          L51:
        return java/lang/Math.max(java/lang/Math.min(this.duration, l1), l1);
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
    
     String title() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
     String artist() {
            // stack=1 locals=1 len=3
        return this.artist;
    }
    
     long pos() {
            // stack=2 locals=1 len=3
        return this.pos;
    }
    
     long duration() {
            // stack=2 locals=1 len=3
        return this.duration;
    }
    
     boolean playing() {
            // stack=1 locals=1 len=3
        return this.playing;
    }
    
     long at() {
            // stack=2 locals=1 len=3
        return this.at;
    }
}
