// === dev/sober/modules/NetheriteVisuals$Options   (dev/sober/modules/NetheriteVisuals$Options.class)
final class NetheriteVisuals$Options extends java/lang/Record {
    private final int near;
    private final int far;
    private final double fade;
    private final double range;
    private final String probeStyle;
    private final float missingFrom;
    private final int tracerCount;
    private final boolean showProbes;
    
     void <init>(int int, int int2, double double, double double2, String s, float float, int int3, boolean boolean) {
            // stack=3 locals=11 len=27
        super();
        this.near = int;
        this.far = int2;
        this.fade = double;
        this.range = double2;
        this.probeStyle = s;
        this.missingFrom = float;
        this.tracerCount = int3;
        this.showProbes = boolean;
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
    
     int near() {
            // stack=1 locals=1 len=3
        return this.near;
    }
    
     int far() {
            // stack=1 locals=1 len=3
        return this.far;
    }
    
     double fade() {
            // stack=2 locals=1 len=3
        return this.fade;
    }
    
     double range() {
            // stack=2 locals=1 len=3
        return this.range;
    }
    
     String probeStyle() {
            // stack=1 locals=1 len=3
        return this.probeStyle;
    }
    
     float missingFrom() {
            // stack=1 locals=1 len=3
        return this.missingFrom;
    }
    
     int tracerCount() {
            // stack=1 locals=1 len=3
        return this.tracerCount;
    }
    
     boolean showProbes() {
            // stack=1 locals=1 len=3
        return this.showProbes;
    }
}
