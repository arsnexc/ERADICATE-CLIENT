// === dusk/feather/m$w   (dusk/feather/m$w.class)
final class m$w extends java/lang/Object {
    final int x;
    final int y;
    final int w;
    final int h;
    final float u0;
    final float v0;
    final float u1;
    final float v1;
    
     void <init>(int int, int int2, int int3, int int4) {
            // stack=3 locals=5 len=43
        super();
        this.x = int;
        this.y = int2;
        this.w = int3;
        this.h = int4;
        this.u0 = (float) int / 2048.0;
        this.v0 = (float) int2 / 1024.0;
        this.u1 = (float) int + int3 / 2048.0;
        this.v1 = (float) int2 + int4 / 1024.0;
        return;
    }
    
     float u(float float) {
            // stack=3 locals=2 len=11
        return this.u0 + this.u1 - this.u0 * float;
    }
    
     float v(float float) {
            // stack=3 locals=2 len=11
        return this.v1 + this.v0 - this.v1 * float;
    }
    
     float vDown(float float) {
            // stack=3 locals=2 len=11
        return this.v0 + this.v1 - this.v0 * float;
    }
}
