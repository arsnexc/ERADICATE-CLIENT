// === dusk/air/Powder$Puff   (dusk/air/Powder$Puff.class)
final class Powder$Puff extends java/lang/Record {
    private final double x;
    private final double y;
    private final double z;
    private final float vx;
    private final float vy;
    private final float vz;
    private final float born;
    private final float life;
    private final float radius;
    private final boolean cloud;
    
     void <init>(double double, double double2, double double3, float float, float float2, float float3, float float4, float float5, float float6, boolean boolean) {
            // stack=3 locals=14 len=33
        super();
        this.x = double;
        this.y = double2;
        this.z = double3;
        this.vx = float;
        this.vy = float2;
        this.vz = float3;
        this.born = float4;
        this.life = float5;
        this.radius = float6;
        this.cloud = boolean;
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
    
     double x() {
            // stack=2 locals=1 len=3
        return this.x;
    }
    
     double y() {
            // stack=2 locals=1 len=3
        return this.y;
    }
    
     double z() {
            // stack=2 locals=1 len=3
        return this.z;
    }
    
     float vx() {
            // stack=1 locals=1 len=3
        return this.vx;
    }
    
     float vy() {
            // stack=1 locals=1 len=3
        return this.vy;
    }
    
     float vz() {
            // stack=1 locals=1 len=3
        return this.vz;
    }
    
     float born() {
            // stack=1 locals=1 len=3
        return this.born;
    }
    
     float life() {
            // stack=1 locals=1 len=3
        return this.life;
    }
    
     float radius() {
            // stack=1 locals=1 len=3
        return this.radius;
    }
    
     boolean cloud() {
            // stack=1 locals=1 len=3
        return this.cloud;
    }
}
