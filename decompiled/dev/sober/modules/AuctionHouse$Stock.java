// === dev/sober/modules/AuctionHouse$Stock   (dev/sober/modules/AuctionHouse$Stock.class)
final class AuctionHouse$Stock extends java/lang/Object {
    final Product product;
    final boolean fixedPrice;
     long price;
     long lastPriceCheck;
     int inAh;
    final AtomicInteger listed;
    final AtomicInteger sold;
    final AtomicInteger chatSales;
    final AtomicLong earned;
    
     void <init>(Product product, boolean boolean) {
            // stack=3 locals=3 len=38
        super();
        this.price = -1;
        new java/util/concurrent/atomic/AtomicInteger();
        this.listed = new java/util/concurrent/atomic/AtomicInteger();
        new java/util/concurrent/atomic/AtomicInteger();
        this.sold = new java/util/concurrent/atomic/AtomicInteger();
        new java/util/concurrent/atomic/AtomicInteger();
        this.chatSales = new java/util/concurrent/atomic/AtomicInteger();
        new java/util/concurrent/atomic/AtomicLong();
        this.earned = new java/util/concurrent/atomic/AtomicLong();
        this.product = product;
        this.fixedPrice = boolean;
        if (boolean == 0) goto L77;
        this.price = product.minPrice();
          L77:
        return;
    }
}
