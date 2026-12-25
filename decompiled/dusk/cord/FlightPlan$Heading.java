// === dusk/cord/FlightPlan$Heading   (dusk/cord/FlightPlan$Heading.class)
final class FlightPlan$Heading extends java/lang/Record {
    private final double yaw;
    private final double pitch;
    
     void <init>(double double, double double2) {
            // stack=3 locals=5 len=9
        super();
        this.yaw = double;
        this.pitch = double2;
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
    
     double yaw() {
            // stack=2 locals=1 len=3
        return this.yaw;
    }
    
     double pitch() {
            // stack=2 locals=1 len=3
        return this.pitch;
    }
}
