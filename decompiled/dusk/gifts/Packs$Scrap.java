// === dusk/gifts/Packs$Scrap   (dusk/gifts/Packs$Scrap.class)
final class Packs$Scrap extends java/lang/Record {
    private final double time;
    private final float x;
    private final float y;
    private final float vx;
    private final float vy;
    private final int tint;
    
    private void <init>(double double, float float, float float2, float float3, float float4, int int) {
            // stack=3 locals=8 len=21
        super();
        this.time = double;
        this.x = float;
        this.y = float2;
        this.vx = float3;
        this.vy = float4;
        this.tint = int;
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
    
     double time() {
            // stack=2 locals=1 len=3
        return this.time;
    }
    
     float x() {
            // stack=1 locals=1 len=3
        return this.x;
    }
    
     float y() {
            // stack=1 locals=1 len=3
        return this.y;
    }
    
     float vx() {
            // stack=1 locals=1 len=3
        return this.vx;
    }
    
     float vy() {
            // stack=1 locals=1 len=3
        return this.vy;
    }
    
     int tint() {
            // stack=1 locals=1 len=3
        return this.tint;
    }
}
