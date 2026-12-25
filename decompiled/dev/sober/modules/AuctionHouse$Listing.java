// === dev/sober/modules/AuctionHouse$Listing   (dev/sober/modules/AuctionHouse$Listing.class)
final enum class AuctionHouse$Listing extends java/lang/Enum {
    static final enum AuctionHouse$Listing LISTED;
    static final enum AuctionHouse$Listing FULL;
    static final enum AuctionHouse$Listing FAILED;
    private static final /*syn*/ AuctionHouse$Listing[] $VALUES;
    
    static AuctionHouse$Listing[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/AuctionHouse$Listing;) dev/sober/modules/AuctionHouse$Listing.$VALUES.clone());
    }
    
    static AuctionHouse$Listing valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/AuctionHouse$Listing) java/lang/Enum.valueOf(class dev/sober/modules/AuctionHouse$Listing, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ AuctionHouse$Listing[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/modules/AuctionHouse$Listing[] */
        new array[0] = dev/sober/modules/AuctionHouse$Listing.LISTED;
        new array[1] = dev/sober/modules/AuctionHouse$Listing.FULL;
        new array[2] = dev/sober/modules/AuctionHouse$Listing.FAILED;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/modules/AuctionHouse$Listing('LISTED', 0);
        dev/sober/modules/AuctionHouse$Listing.LISTED = new dev/sober/modules/AuctionHouse$Listing('LISTED', 0);
        new dev/sober/modules/AuctionHouse$Listing('FULL', 1);
        dev/sober/modules/AuctionHouse$Listing.FULL = new dev/sober/modules/AuctionHouse$Listing('FULL', 1);
        new dev/sober/modules/AuctionHouse$Listing('FAILED', 2);
        dev/sober/modules/AuctionHouse$Listing.FAILED = new dev/sober/modules/AuctionHouse$Listing('FAILED', 2);
        dev/sober/modules/AuctionHouse$Listing.$VALUES = dev/sober/modules/AuctionHouse$Listing.$values();
        return;
    }
}
