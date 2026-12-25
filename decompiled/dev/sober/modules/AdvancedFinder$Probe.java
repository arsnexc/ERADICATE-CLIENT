// === dev/sober/modules/AdvancedFinder$Probe   (dev/sober/modules/AdvancedFinder$Probe.class)
final class AdvancedFinder$Probe extends java/lang/Record {
    private final AdvancedFinder$Scan scan;
    private final int index;
    private final class_2338 pos;
    private final double distanceSq;
    
    private void <init>(AdvancedFinder$Scan advancedFinderScan, int int, class_2338 class_2338, double double) {
            // stack=3 locals=6 len=15
        super();
        this.scan = advancedFinderScan;
        this.index = int;
        this.pos = class_2338;
        this.distanceSq = double;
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
    
     AdvancedFinder$Scan scan() {
            // stack=1 locals=1 len=3
        return this.scan;
    }
    
     int index() {
            // stack=1 locals=1 len=3
        return this.index;
    }
    
     class_2338 pos() {
            // stack=1 locals=1 len=3
        return this.pos;
    }
    
     double distanceSq() {
            // stack=2 locals=1 len=3
        return this.distanceSq;
    }
}
