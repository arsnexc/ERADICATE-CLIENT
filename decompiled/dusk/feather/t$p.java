// === dusk/feather/t$p   (dusk/feather/t$p.class)
final class t$p extends java/lang/Object {
    final float omega;
    final float zeta;
     float value;
     float speed;
    
     void <init>(float float, float float2, float float3) {
            // stack=2 locals=4 len=12
        super();
        this.omega = float;
        this.zeta = float2;
        this.value = float3;
        return;
    }
    
     void step(float float, float float2) {
            // stack=4 locals=4 len=40
        f3 = this.omega * this.omega * float - this.value - 2.0f * this.zeta * this.omega * this.speed;
        this.speed = this.speed + f3 * float2;
        this.value = this.value + this.speed * float2;
        return;
    }
}
