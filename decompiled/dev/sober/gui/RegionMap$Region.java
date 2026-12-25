// === dev/sober/gui/RegionMap$Region   (dev/sober/gui/RegionMap$Region.class)
final class RegionMap$Region extends java/lang/Record {
    private final int row;
    private final int col;
    private final String number;
    private final RegionMap$Server server;
    private final double edge;
    private final float fx;
    private final float fz;
    
     void <init>(int int, int int2, String s, RegionMap$Server regionMapServer, double double, float float, float float2) {
            // stack=3 locals=9 len=24
        super();
        this.row = int;
        this.col = int2;
        this.number = s;
        this.server = regionMapServer;
        this.edge = double;
        this.fx = float;
        this.fz = float2;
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
    
     int row() {
            // stack=1 locals=1 len=3
        return this.row;
    }
    
     int col() {
            // stack=1 locals=1 len=3
        return this.col;
    }
    
     String number() {
            // stack=1 locals=1 len=3
        return this.number;
    }
    
     RegionMap$Server server() {
            // stack=1 locals=1 len=3
        return this.server;
    }
    
     double edge() {
            // stack=2 locals=1 len=3
        return this.edge;
    }
    
     float fx() {
            // stack=1 locals=1 len=3
        return this.fx;
    }
    
     float fz() {
            // stack=1 locals=1 len=3
        return this.fz;
    }
}
