// === dusk/light/s$h   (dusk/light/s$h.class)
final class s$h extends java/lang/Object {
    final float seed;
     float presence;
     float focus;
     float flash;
     float ripple;
     float reveal;
     float tintR;
     float tintG;
     float tintB;
     float tint;
     long seen;
    
     void <init>(float float) {
            // stack=2 locals=2 len=9
        super();
        this.ripple = 1.0f;
        this.seed = float;
        return;
    }
    
     void restart() {
            // stack=2 locals=1 len=13
        this.presence = 0.0f;
        this.reveal = 0.0f;
        this.flash = 0.0f;
        this.ripple = 1.0f;
        return;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
