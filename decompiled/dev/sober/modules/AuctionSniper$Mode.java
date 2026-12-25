// === dev/sober/modules/AuctionSniper$Mode   (dev/sober/modules/AuctionSniper$Mode.class)
final enum class AuctionSniper$Mode extends java/lang/Enum {
    static final enum AuctionSniper$Mode Manual;
    static final enum AuctionSniper$Mode Api;
    private static final /*syn*/ AuctionSniper$Mode[] $VALUES;
    
    static AuctionSniper$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/AuctionSniper$Mode;) dev/sober/modules/AuctionSniper$Mode.$VALUES.clone());
    }
    
    static AuctionSniper$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/AuctionSniper$Mode) java/lang/Enum.valueOf(class dev/sober/modules/AuctionSniper$Mode, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ AuctionSniper$Mode[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/AuctionSniper$Mode[] */
        new array[0] = dev/sober/modules/AuctionSniper$Mode.Manual;
        new array[1] = dev/sober/modules/AuctionSniper$Mode.Api;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/AuctionSniper$Mode('Manual', 0);
        dev/sober/modules/AuctionSniper$Mode.Manual = new dev/sober/modules/AuctionSniper$Mode('Manual', 0);
        new dev/sober/modules/AuctionSniper$Mode('Api', 1);
        dev/sober/modules/AuctionSniper$Mode.Api = new dev/sober/modules/AuctionSniper$Mode('Api', 1);
        dev/sober/modules/AuctionSniper$Mode.$VALUES = dev/sober/modules/AuctionSniper$Mode.$values();
        return;
    }
}
