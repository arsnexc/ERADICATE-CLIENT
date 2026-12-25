// === dev/sober/gui/ScSpotifyCard$Layout   (dev/sober/gui/ScSpotifyCard$Layout.class)
final class ScSpotifyCard$Layout extends java/lang/Record {
    private final float lyricY;
    private final float progressY;
    private final float controlsY;
    private final float height;
    
    private void <init>(float float, float float2, float float3, float float4) {
            // stack=2 locals=5 len=15
        super();
        this.lyricY = float;
        this.progressY = float2;
        this.controlsY = float3;
        this.height = float4;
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
    
     float lyricY() {
            // stack=1 locals=1 len=3
        return this.lyricY;
    }
    
     float progressY() {
            // stack=1 locals=1 len=3
        return this.progressY;
    }
    
     float controlsY() {
            // stack=1 locals=1 len=3
        return this.controlsY;
    }
    
     float height() {
            // stack=1 locals=1 len=3
        return this.height;
    }
}
