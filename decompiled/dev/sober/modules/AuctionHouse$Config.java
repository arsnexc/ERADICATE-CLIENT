// === dev/sober/modules/AuctionHouse$Config   (dev/sober/modules/AuctionHouse$Config.class)
final class AuctionHouse$Config extends java/lang/Record {
    private final long undercut;
    private final long priceCheckMs;
    private final long salesCheckMs;
    private final int perListing;
    private final int maxListings;
    private final long listingDelayMs;
    private final double relistGap;
    private final double ignoreDrops;
    private final int collectSlots;
    private final long orderCheckMs;
    
     void <init>(long long, long long2, long long3, int int, int int2, long long4, double double, double double2, int int3, long long5) {
            // stack=3 locals=18 len=33
        super();
        this.undercut = long;
        this.priceCheckMs = long2;
        this.salesCheckMs = long3;
        this.perListing = int;
        this.maxListings = int2;
        this.listingDelayMs = long4;
        this.relistGap = double;
        this.ignoreDrops = double2;
        this.collectSlots = int3;
        this.orderCheckMs = long5;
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
    
     long undercut() {
            // stack=2 locals=1 len=3
        return this.undercut;
    }
    
     long priceCheckMs() {
            // stack=2 locals=1 len=3
        return this.priceCheckMs;
    }
    
     long salesCheckMs() {
            // stack=2 locals=1 len=3
        return this.salesCheckMs;
    }
    
     int perListing() {
            // stack=1 locals=1 len=3
        return this.perListing;
    }
    
     int maxListings() {
            // stack=1 locals=1 len=3
        return this.maxListings;
    }
    
     long listingDelayMs() {
            // stack=2 locals=1 len=3
        return this.listingDelayMs;
    }
    
     double relistGap() {
            // stack=2 locals=1 len=3
        return this.relistGap;
    }
    
     double ignoreDrops() {
            // stack=2 locals=1 len=3
        return this.ignoreDrops;
    }
    
     int collectSlots() {
            // stack=1 locals=1 len=3
        return this.collectSlots;
    }
    
     long orderCheckMs() {
            // stack=2 locals=1 len=3
        return this.orderCheckMs;
    }
}
