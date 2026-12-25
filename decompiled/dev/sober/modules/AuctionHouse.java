// === dev/sober/modules/AuctionHouse   (dev/sober/modules/AuctionHouse.class)
final class AuctionHouse extends java/lang/Object {
    private static final int INVENTORY_SLOTS;
    private static final int AH_SCAN_SLOTS;
    private static final int AH_ROOT_BUTTON;
    private static final int CHEST_CONFIRM_SLOT;
    private static final int INVENTORY_SETTLE_TICKS;
    private static final int COLLECT_LIMIT;
    private static final int VERIFY_LIMIT;
    private static final long OPEN_TIMEOUT_MS;
    private static final long NAV_TIMEOUT_MS;
    private static final long SELL_TIMEOUT_MS;
    final BusModule module;
    final MacroWorker worker;
    final Gui gui;
    final AuctionHouse$Config config;
    private final String ign;
    private final String ignKey;
    private long tooManyAt;
    private long alreadyBoughtAt;
    private long listedAt;
    private long errorAt;
    
     void <init>(BusModule busModule, MacroWorker macroWorker, AuctionHouse$Config auctionHouseConfig, String s) {
            // stack=4 locals=5 len=25
        super();
        this.module = busModule;
        this.worker = macroWorker;
        new dev/sober/modules/Gui(macroWorker);
        this.gui = new dev/sober/modules/Gui(macroWorker);
        this.config = auctionHouseConfig;
        this.ign = s;
        this.ignKey = dev/sober/modules/ServerText.key(s);
        return;
    }
    
     void say(ModuleChat$Body moduleChatBody) {
            // stack=2 locals=2 len=5
        dev/sober/chat/ModuleChat.send(this.module, moduleChatBody);
        return;
    }
    
     boolean inWorld() {
            // stack=2 locals=1 len=7
        return ((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue();
    }
    
     void ensurePrice(AuctionHouse$Stock auctionHouseStock) {
            // stack=4 locals=2 len=27
        if (auctionHouseStock.fixedPrice == 0) goto L21;
        auctionHouseStock.price = auctionHouseStock.product.minPrice();
        goto L54;
          L21:
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp <= 0) goto L49;
        // lcmp java/lang/System.currentTimeMillis() - auctionHouseStock.lastPriceCheck <=> this.config.priceCheckMs()
        if (cmp < 0) goto L54;
          L49:
        this.updatePrice(auctionHouseStock);
          L54:
        return;
    }
    
    private void updatePrice(AuctionHouse$Stock auctionHouseStock) {
            // stack=8 locals=17 len=258
        o2 = auctionHouseStock.product;
        o3 = this.scan(auctionHouseStock);
        auctionHouseStock.lastPriceCheck = java/lang/System.currentTimeMillis();
        if (Double.compare(o3[0], 0.0) <= 0) goto L30;
        goto L31;
          L30:
          L31:
        i4 = 0;
        if (Double.compare(o3[1], 0.0) <= 0) goto L45;
        goto L46;
          L45:
          L46:
        i5 = 0;
        d6 = o3[2];
        l8 = this.config.undercut();
        o10 = o2.displayName();
        if (Double.compare(d6, 0.0) <= 0) goto L437;
        l11 = java/lang/Math.round(d6);
        l13 = java/lang/Math.max(l11 - l8, o2.minPrice());
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp <= 0) goto L275;
        // lcmp l11 <=> auctionHouseStock.price
        if (cmp >= 0) goto L275;
        l15 = auctionHouseStock.price - l11;
        if (Double.compare((double) l15, (double) l8 * this.config.ignoreDrops()) <= 0) goto L200;
        this.say(dev/sober/chat/ModuleChat.body().name(o10).text(': ').warn('ignoring a deep undercut').text(' to $').value(dev/sober/modules/ServerText.shortMoney((double) l11)).text(' (drop $').value(dev/sober/modules/ServerText.shortMoney((double) l15)).text(').'));
        goto L272;
          L200:
        // lcmp l13 <=> auctionHouseStock.price
        if (cmp >= 0) goto L272;
        this.say(dev/sober/chat/ModuleChat.body().name(o10).text(': ').warn('undercut').text(' to $').value(dev/sober/modules/ServerText.shortMoney((double) l11)).text(', relisting at $').value(dev/sober/modules/ServerText.shortMoney((double) l13)).text('.'));
        this.relist(auctionHouseStock, l13);
          L272:
        goto L434;
          L275:
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp <= 0) goto L371;
        if (Double.compare((double) l13, (double) auctionHouseStock.price + (double) l8 * this.config.relistGap()) <= 0) goto L371;
        if (auctionHouseStock.inAh <= 0) goto L371;
        this.say(dev/sober/chat/ModuleChat.body().name(o10).text(': price went up to $').value(dev/sober/modules/ServerText.shortMoney((double) l11)).text(', relisting at $').value(dev/sober/modules/ServerText.shortMoney((double) l13)).text('.'));
        this.relist(auctionHouseStock, l13);
        goto L434;
          L371:
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp > 0) goto L428;
        this.say(dev/sober/chat/ModuleChat.body().name(o10).text(': cheapest is $').value(dev/sober/modules/ServerText.shortMoney((double) l11)).text(', selling at $').value(dev/sober/modules/ServerText.shortMoney((double) l13)).text(' each.'));
          L428:
        auctionHouseStock.price = l13;
          L434:
        goto L544;
          L437:
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp > 0) goto L506;
        if (i4 == 0) goto L506;
        if (i5 != 0) goto L506;
        auctionHouseStock.price = o2.minPrice() * 2;
        this.say(dev/sober/chat/ModuleChat.body().name(o10).text(': no other listings, selling at $').value(dev/sober/modules/ServerText.shortMoney((double) auctionHouseStock.price)).text(' each.'));
        goto L544;
          L506:
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp > 0) goto L544;
        this.say(dev/sober/chat/ModuleChat.body().name(o10).text(': ').warn('could not read AH prices').text(', waiting.'));
          L544:
        return;
    }
    
    private double[] scan(AuctionHouse$Stock auctionHouseStock) {
            // stack=5 locals=5 len=91
        o2 = auctionHouseStock.product;
        this.gui.closeAll();
        this.worker.sleep(200);
        this.gui.command([lambda: makeConcatWithConstants(o2.search())]);
        i3 = this.worker.waitFor([lambda: getAsBoolean(this)], 10000);
        if (i3 != 0) goto L84;
        this.gui.closeAll();
        new prim array[0] = 0.0;
        new prim array[1] = 0.0;
        new prim array[2] = -1.0;
        return new prim array;
          L84:
        this.worker.sleep(600);
        if (((java/lang/Boolean) this.worker.call([lambda: get(this)])).booleanValue() != 0) goto L141;
        this.gui.closeAll();
        new prim array[0] = 0.0;
        new prim array[1] = 0.0;
        new prim array[2] = -1.0;
        return new prim array;
          L141:
        o4 = (([D) this.worker.call([lambda: get(this, o2, auctionHouseStock)]));
        this.gui.closeAll();
        this.worker.sleep(200);
        return o4;
    }
    
    private boolean ownListing(AuctionHouse$Stock auctionHouseStock, class_1799 class_1799, double double) {
            // stack=4 locals=7 len=45
        o5 = dev/sober/modules/ServerText.lore(class_1799).iterator();
          L11:
        if (o5.hasNext() == 0) goto L63;
        o6 = ((java/lang/String) o5.next());
        if (this.ignKey.isEmpty() != 0) goto L60;
        if (dev/sober/modules/ServerText.key(o6).contains(this.ignKey) == 0) goto L60;
        return 1;
          L60:
        goto L11;
          L63:
        if (auctionHouseStock.inAh <= 0) goto L98;
        // lcmp auctionHouseStock.price <=> 0L
        if (cmp <= 0) goto L98;
        if (Double.compare(java/lang/Math.abs(double - (double) auctionHouseStock.price), 1.0) >= 0) goto L98;
        goto L99;
          L98:
          L99:
        return 0;
    }
    
    private boolean hasContent() {
            // stack=2 locals=3 len=35
        o1 = dev/sober/modules/Gui.containerNow();
        if (o1.size() <= 49) goto L34;
        if (((net/minecraft/class_1799) o1.get(49)).method_7960() != 0) goto L34;
        return 1;
          L34:
        i2 = 0;
          L36:
        if (i2 > 10) goto L76;
        if (i2 >= o1.size()) goto L76;
        if (((net/minecraft/class_1799) o1.get(i2)).method_7960() != 0) goto L70;
        return 1;
          L70:
        i2 += 1;
        goto L36;
          L76:
        return 0;
    }
    
    private boolean isAhResultsNow() {
            // stack=2 locals=2 len=37
        if (dev/sober/modules/Gui.containerOpenNow() != 0) goto L8;
        return 0;
          L8:
        o1 = dev/sober/modules/ServerText.normalize(dev/sober/modules/Gui.mc().field_1755.method_25440());
        if (o1.contains('order') == 0) goto L33;
        return 0;
          L33:
        if (o1.contains('auction') != 0) goto L84;
        if (o1.contains('market') != 0) goto L84;
        if (o1.equals('ah') != 0) goto L84;
        if (o1.contains(' ah ') != 0) goto L84;
        goto L85;
          L84:
          L85:
        return 1;
    }
    
    private boolean isAhRootNow() {
            // stack=2 locals=1 len=17
        if (dev/sober/modules/Gui.containerOpenNow() != 0) goto L8;
        return 0;
          L8:
        if (dev/sober/modules/ServerText.normalize(dev/sober/modules/Gui.mc().field_1755.method_25440()).contains('order') == 0) goto L33;
        goto L41;
          L33:
          L41:
        return dev/sober/modules/AuctionHouse.isChest(dev/sober/modules/Gui.slotNow(51));
    }
    
    private static boolean isChest(class_1799 class_1799) {
            // stack=2 locals=2 len=23
        if (class_1799.method_7960() == 0) goto L9;
        return 0;
          L9:
        o1 = net/minecraft/class_7923.field_41178.method_10221(class_1799.method_7909()).method_12832();
        if (o1.equals('chest') != 0) goto L45;
        if (o1.equals('trapped_chest') == 0) goto L49;
          L45:
        goto L50;
          L49:
          L50:
        return 0;
    }
    
    private boolean openYourItems() {
            // stack=4 locals=3 len=58
        this.gui.closeAll();
        this.worker.sleep(200);
        this.gui.command([lambda: makeConcatWithConstants(this.ign)]);
        if (this.worker.waitFor([lambda: getAsBoolean(this)], 10000) != 0) goto L54;
        return 0;
          L54:
        i1 = 0;
          L56:
        if (i1 >= 2) goto L131;
        o2 = this.gui.fingerprint();
        this.gui.click(51, 0, net/minecraft/class_1713.field_7790);
        if (this.gui.waitChange(o2, 4000) == 0) goto L125;
        this.worker.sleep(200);
        return ((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue();
          L125:
        i1 += 1;
        goto L56;
          L131:
        return 0;
    }
    
     boolean refreshListings(List list) {
            // stack=7 locals=6 len=102
        if (this.openYourItems() != 0) goto L16;
        this.gui.closeAll();
        return 0;
          L16:
        o2 = (([I) this.worker.call([lambda: get(list)]));
        this.gui.closeAll();
        this.worker.sleep(200);
        i3 = 0;
          L52:
        if (i3 >= list.size()) goto L226;
        o4 = ((dev/sober/modules/AuctionHouse$Stock) list.get(i3));
        i5 = o4.inAh - o2[i3];
        if (i5 <= 0) goto L203;
        if (o4.chatSales.getAndSet(0) != 0) goto L203;
        o4.sold.addAndGet(i5);
        o4.earned.addAndGet((long) i5 * java/lang/Math.max(0L, o4.price) * (long) this.config.perListing());
        this.say(dev/sober/chat/ModuleChat.body().good([lambda: makeConcatWithConstants(i5)]).text(' ').name(o4.product.displayName()).text(' (total ').value(java/lang/Integer.valueOf(o4.sold.get())).text(').'));
          L203:
        o4.chatSales.set(0);
        o4.inAh = o2[i3];
        i3 += 1;
        goto L52;
          L226:
        return 1;
    }
    
    private int collect(AuctionHouse$Stock auctionHouseStock) {
            // stack=4 locals=3 len=71
        if (this.openYourItems() != 0) goto L29;
        this.say(dev/sober/chat/ModuleChat.body().warn('Could not open Your Items.'));
        this.gui.closeAll();
        return 0;
          L29:
        i2 = this.collectPass(auctionHouseStock.product, 50);
        if (i2 <= 0) goto L81;
        this.gui.closeAll();
        this.worker.sleep(500);
        if (this.openYourItems() == 0) goto L81;
        i2 = i2 + this.collectPass(auctionHouseStock.product, 15);
          L81:
        this.gui.closeAll();
        this.worker.sleep(200);
        if (i2 <= 0) goto L154;
        if (i2 != 1) goto L130;
        goto L133;
          L130:
          L133:
        dev/sober/chat/ModuleChat.body().text('Took back ').value(java/lang/Integer.valueOf(i2)).say(' listing of '.text(' listings of ').name(auctionHouseStock.product.displayName()).text('.'));
          L154:
        return i2;
    }
    
    private int collectPass(Product product, int int) {
            // stack=4 locals=8 len=55
        i3 = 0;
        new java/util/HashSet();
        o4 = new java/util/HashSet();
          L11:
        if (i3 >= int) goto L126;
        if (((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue() == 0) goto L126;
        i5 = ((java/lang/Integer) this.worker.call([lambda: get(o4, product)])).intValue();
        if (i5 >= 0) goto L68;
        goto L126;
          L68:
        l6 = java/lang/System.currentTimeMillis();
        this.gui.click(i5, 0, net/minecraft/class_1713.field_7790);
        this.worker.ticks(3);
        // lcmp this.alreadyBoughtAt <=> l6
        if (cmp < 0) goto L120;
        o4.add(java/lang/Integer.valueOf(i5));
        goto L123;
          L120:
        i3 += 1;
          L123:
        goto L11;
          L126:
        return i3;
    }
    
    private void relist(AuctionHouse$Stock auctionHouseStock, long long) {
            // stack=3 locals=4 len=16
        this.refreshListings(java/util/List.of(auctionHouseStock));
        auctionHouseStock.price = long;
        this.collect(auctionHouseStock);
        auctionHouseStock.inAh = 0;
        return;
    }
    
     int listSome(AuctionHouse$Stock auctionHouseStock, int int, int[] intArr) {
            // stack=6 locals=11 len=165
        if (int > 0) goto L6;
        return 0;
          L6:
        this.gui.closeAll();
        this.gui.closeInventory();
        i4 = ((java/lang/Integer) this.worker.call([lambda: get()])).intValue();
        i5 = 0;
        i6 = 0;
        i7 = 0;
          L49:
        if (i7 >= int) goto L233;
        this.ensureAlive();
        i8 = this.stage(auctionHouseStock.product);
        if (i8 >= 0) goto L96;
        this.say(dev/sober/chat/ModuleChat.body().warn('Could not prepare a hotbar slot').text(' (inventory full?).'));
        goto L233;
          L96:
        o9 = this.listFrom(auctionHouseStock, i8);
        if (o9 != dev/sober/modules/AuctionHouse$Listing.FULL) goto L145;
        intArr[0] = java/lang/Math.max(intArr[0], this.config.maxListings());
        this.say(dev/sober/chat/ModuleChat.body().warn('The AH says you have too many listings.'));
        goto L233;
          L145:
        if (o9 != dev/sober/modules/AuctionHouse$Listing.FAILED) goto L165;
        i6 += 1;
        if (i6 < 2) goto L227;
        goto L233;
          L165:
        i5 += 1;
        auctionHouseStock.inAh = auctionHouseStock.inAh + 1;
        intArr[0] = intArr[0] + 1;
        auctionHouseStock.listed.incrementAndGet();
        // lcmp this.config.listingDelayMs() <=> 0L
        if (cmp <= 0) goto L227;
        if (i7 >= int - 1) goto L227;
        this.worker.sleep(this.config.listingDelayMs());
          L227:
        i7 += 1;
        goto L49;
          L233:
        this.worker.run([lambda: run(i4)]);
        goto L269;
        o10 = <stack-empty>;
        this.worker.run([lambda: run(i4)]);
        throw o10;
          L269:
        if (i5 <= 0) goto L359;
        this.say(dev/sober/chat/ModuleChat.body().text('Listed ').value([lambda: makeConcatWithConstants(i5)]).text(' ').name(auctionHouseStock.product.displayName()).text(' at $').value(dev/sober/modules/ServerText.shortMoney((double) auctionHouseStock.price * (long) this.config.perListing())).text(' (in AH: ').value(java/lang/Integer.valueOf(intArr[0])).text(').'));
          L359:
        return i5;
    }
    
    private AuctionHouse$Listing listFrom(AuctionHouse$Stock auctionHouseStock, int int) {
            // stack=9 locals=15 len=145
        o3 = auctionHouseStock.product;
        this.worker.run([lambda: run(int)]);
        this.worker.ticks(2);
        i4 = ((java/lang/Integer) this.worker.call([lambda: get(int)])).intValue();
        l5 = java/lang/System.currentTimeMillis();
        this.gui.command([lambda: makeConcatWithConstants(dev/sober/modules/ServerText.exactMoney(auctionHouseStock.price * (long) this.config.perListing()))]);
        l7 = l5 + 15000;
        new prim array[0] = 0;
        o9 = new prim array;
        /* new java/lang/Object[] */
        new array[0] = null;
        o10 = new array;
        new prim array[0] = 1;
        o11 = new prim array;
          L116:
        // lcmp java/lang/System.currentTimeMillis() <=> l7
        if (cmp >= 0) goto L280;
        // lcmp this.tooManyAt <=> l5
        if (cmp < 0) goto L146;
        this.gui.closeAll();
        return dev/sober/modules/AuctionHouse$Listing.FULL;
          L146:
        // lcmp this.listedAt <=> l5
        if (cmp < 0) goto L177;
        this.worker.sleep(150);
        this.gui.closeAll();
        return dev/sober/modules/AuctionHouse$Listing.LISTED;
          L177:
        // lcmp this.errorAt <=> l5
        if (cmp < 0) goto L198;
        this.gui.closeAll();
        return dev/sober/modules/AuctionHouse$Listing.FAILED;
          L198:
        l12 = java/lang/System.currentTimeMillis() - l5;
        i14 = ((java/lang/Integer) this.worker.call([lambda: get(o10, o9, o11, int, o3, i4, l12)])).intValue();
        if (i14 != 2) goto L255;
        this.gui.closeAll();
        return dev/sober/modules/AuctionHouse$Listing.LISTED;
          L255:
        if (i14 != 1) goto L271;
        goto L274;
          L271:
          L274:
        250.sleep(50);
        goto L116;
          L280:
        this.gui.closeAll();
        this.say(dev/sober/chat/ModuleChat.body().warn('Listing timed out').text('.'));
        return dev/sober/modules/AuctionHouse$Listing.FAILED;
    }
    
    private int stage(Product product) {
            // stack=6 locals=8 len=119
        i2 = this.config.perListing();
        i3 = 0;
        i4 = 0;
          L13:
        if (i4 >= 12) goto L180;
        o5 = (([I) this.worker.call([lambda: get(product, i2)]));
        if (o5[0] != 0) goto L74;
        i6 = o5[1];
        if (i3 == 0) goto L71;
        this.gui.closeInventory();
        this.worker.ticks(4);
          L71:
        return i6;
          L74:
        if (o5[0] >= 0) goto L106;
        i6 = 1;
        if (i3 == 0) goto L103;
        this.gui.closeInventory();
        this.worker.ticks(4);
          L103:
        return i6;
          L106:
        i6 = 2;
          L109:
        if (i6 >= o5.length) goto L174;
        if (o5[i6 + 1] != 1) goto L152;
        goto L155;
          L152:
          L155:
        o5[i6] >> 1.clickInventory(o5[i6] & 1, net/minecraft/class_1713.field_7794, net/minecraft/class_1713.field_7790);
        i3 = 1;
        this.worker.ticks(1);
        i6 += 2;
        goto L109;
          L174:
        i4 += 1;
        goto L13;
          L180:
        i4 = 1;
        if (i3 == 0) goto L202;
        this.gui.closeInventory();
        this.worker.ticks(4);
          L202:
        return i4;
        o7 = this.gui;
        if (i3 == 0) goto L226;
        this.gui.closeInventory();
        this.worker.ticks(4);
          L226:
        throw o7;
    }
    
    private static int[] planStage(Product product, int int) {
            // stack=5 locals=13 len=311
        o2 = dev/sober/modules/Gui.player();
        o3 = o2.method_31548();
        o4 = o2.field_7498.method_34255();
        if (o4.method_7960() != 0) goto L75;
        i5 = dev/sober/modules/AuctionHouse.emptyMain(o3);
        if (i5 >= 0) goto L47;
        new prim array[0] = 1;
        goto L74;
          L47:
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = dev/sober/modules/AuctionHouse.click(dev/sober/modules/AuctionHouse.menuSlot(i5), 0);
        new prim array[3] = 0;
          L74:
        return new prim array;
          L75:
        i5 = 0;
          L78:
        if (i5 >= 9) goto L130;
        o6 = o3.method_5438(i5);
        if (product.matches(o6) == 0) goto L124;
        if (o6.method_7947() != int) goto L124;
        new prim array[0] = 0;
        new prim array[1] = i5;
        return new prim array;
          L124:
        i5 += 1;
        goto L78;
          L130:
        i5 = 1;
        o6 = 0;
          L136:
        if (o6 >= 9) goto L182;
        o7 = o3.method_5438(o6);
        if (product.matches(o7) == 0) goto L176;
        if (o7.method_7947() >= int) goto L176;
        i5 = o6;
        goto L182;
          L176:
        o6 += 1;
        goto L136;
          L182:
        if (i5 >= 0) goto L222;
        o6 = 0;
          L190:
        if (o6 >= 9) goto L222;
        if (o3.method_5438(o6).method_7960() == 0) goto L216;
        i5 = o6;
        goto L222;
          L216:
        o6 += 1;
        goto L190;
          L222:
        if (i5 >= 0) goto L319;
        o6 = 1;
        o7 = 8;
          L234:
        if (o7 < 0) goto L265;
        if (product.matches(o3.method_5438(o7)) != 0) goto L259;
        o6 = o7;
        goto L265;
          L259:
        o7 += 255;
        goto L234;
          L265:
        if (o6 >= 0) goto L274;
        o6 = 8;
          L274:
        if (dev/sober/modules/AuctionHouse.emptyMain(o3) >= 0) goto L291;
        new prim array[0] = 1;
        goto L318;
          L291:
        new prim array[0] = 1;
        new prim array[1] = 0;
        new prim array[2] = dev/sober/modules/AuctionHouse.click(dev/sober/modules/AuctionHouse.menuSlot(o6), 0);
        new prim array[3] = 1;
          L318:
        return new prim array;
          L319:
        if (product.matches(o3.method_5438(i5)) == 0) goto L344;
        goto L345;
          L344:
          L345:
        o6 = 0;
        o7 = 1;
        i8 = 0;
        i9 = 0;
          L356:
        if (i9 >= 36) goto L414;
        if (i9 == i5) goto L408;
        o10 = o3.method_5438(i9);
        if (product.matches(o10) == 0) goto L408;
        if (o10.method_7947() <= i8) goto L408;
        i8 = o10.method_7947();
        o7 = i9;
          L408:
        i9 += 1;
        goto L356;
          L414:
        if (o7 >= 0) goto L427;
        new prim array[0] = 1;
        return new prim array;
          L427:
        i9 = int - o6;
        o10 = new prim array;
        i11 = 2;
        o10[0] = 1;
        i11 += 1;
        o10[i11] = dev/sober/modules/AuctionHouse.click(dev/sober/modules/AuctionHouse.menuSlot(o7), 0);
        i11 += 1;
        o10[i11] = 0;
        if (i8 > i9) goto L515;
        i11 += 1;
        o10[i11] = dev/sober/modules/AuctionHouse.click(dev/sober/modules/AuctionHouse.menuSlot(i5), 0);
        i11 += 1;
        o10[i11] = 0;
        goto L583;
          L515:
        i12 = 0;
          L518:
        if (i12 >= i9) goto L557;
        i11 += 1;
        o10[i11] = dev/sober/modules/AuctionHouse.click(dev/sober/modules/AuctionHouse.menuSlot(i5), 1);
        i11 += 1;
        o10[i11] = 0;
        i12 += 1;
        goto L518;
          L557:
        i11 += 1;
        o10[i11] = dev/sober/modules/AuctionHouse.click(dev/sober/modules/AuctionHouse.menuSlot(o7), 0);
        i11 += 1;
        o10[i11] = 0;
          L583:
        return java/util/Arrays.copyOf(o10, i11);
    }
    
    private static int click(int int, int int2) {
            // stack=2 locals=2 len=6
        return int << 1 | int2;
    }
    
    private static int menuSlot(int int) {
            // stack=2 locals=1 len=9
        if (int >= 9) goto L13;
        goto L14;
          L13:
          L14:
        return int;
    }
    
    private static int emptyMain(class_1661 class_1661) {
            // stack=2 locals=2 len=16
        i1 = 9;
          L3:
        if (i1 >= 36) goto L28;
        if (class_1661.method_5438(i1).method_7960() == 0) goto L22;
        return i1;
          L22:
        i1 += 1;
        goto L3;
          L28:
        return 1;
    }
    
     int countInventory(Product product) {
            // stack=2 locals=2 len=8
        return ((java/lang/Integer) this.worker.call([lambda: get(product)])).intValue();
    }
    
     boolean inventoryCapReached(Product product) {
            // stack=3 locals=2 len=9
        return ((java/lang/Boolean) this.worker.call([lambda: get(this, product)])).booleanValue();
    }
    
     void ensureAlive() {
            // stack=4 locals=6 len=63
        if (((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue() == 0) goto L156;
        this.say(dev/sober/chat/ModuleChat.body().danger('You died').text(', respawning.'));
        l1 = java/lang/System.currentTimeMillis() + 30000;
        l3 = java/lang/System.currentTimeMillis() + 700;
          L56:
        // lcmp java/lang/System.currentTimeMillis() <=> l1
        if (cmp >= 0) goto L133;
        i5 = ((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue();
        if (i5 != 0) goto L92;
        goto L133;
          L92:
        // lcmp java/lang/System.currentTimeMillis() <=> l3
        if (cmp < 0) goto L120;
        this.worker.run([lambda: run()]);
        l3 = java/lang/System.currentTimeMillis() + 1500;
          L120:
        this.worker.sleep(100);
        goto L56;
          L133:
        this.worker.run([lambda: run()]);
        new dev/sober/modules/AuctionHouse$Problem('Respawned');
        throw new dev/sober/modules/AuctionHouse$Problem('Respawned');
          L156:
        return;
    }
    
     void waitSalesCheck() {
            // stack=7 locals=3 len=20
        l1 = java/lang/System.currentTimeMillis() + this.config.salesCheckMs();
          L12:
        // lcmp java/lang/System.currentTimeMillis() <=> l1
        if (cmp >= 0) goto L41;
        this.worker.sleep(java/lang/Math.min(1000, l1 - java/lang/System.currentTimeMillis()));
        goto L12;
          L41:
        return;
    }
    
     String onChat(String s, List list) {
            // stack=6 locals=13 len=191
        l3 = java/lang/System.currentTimeMillis();
        if (s.contains('too many listed items') == 0) goto L19;
        this.tooManyAt = l3;
          L19:
        if (s.contains('already bought') == 0) goto L34;
        this.alreadyBoughtAt = l3;
          L34:
        if (s.startsWith('you listed') == 0) goto L49;
        this.listedAt = l3;
          L49:
        if (s.contains('you cannot do this') != 0) goto L79;
        if (s.contains('you need to wait another') != 0) goto L79;
        if (s.contains("don't have enough") == 0) goto L84;
          L79:
        this.errorAt = l3;
          L84:
        i5 = s.indexOf(' bought your ');
        if (i5 > 0) goto L100;
        return null;
          L100:
        o6 = s.substring(i5 + ' bought your '.length());
        i7 = o6.lastIndexOf(' for ');
        if (i7 <= 0) goto L141;
        goto L143;
          L141:
          L143:
        o8 = o6;
        o9 = null;
        o10 = list.iterator();
          L156:
        if (o10.hasNext() == 0) goto L202;
        o11 = ((dev/sober/modules/AuctionHouse$Stock) o10.next());
        if (o11.product.nameMatches(o8, 0) == 0) goto L199;
        o9 = o11;
        goto L202;
          L199:
        goto L156;
          L202:
        if (o9 != null) goto L261;
        o10 = list.iterator();
          L215:
        if (o10.hasNext() == 0) goto L261;
        o11 = ((dev/sober/modules/AuctionHouse$Stock) o10.next());
        if (o11.product.nameMatches(o8, 1) == 0) goto L258;
        o9 = o11;
        goto L261;
          L258:
        goto L215;
          L261:
        if (o9 != null) goto L268;
        return null;
          L268:
        if (i7 <= 0) goto L286;
        goto L289;
          L286:
          L289:
        o10 = java/util/List.of();
        if (o10.isEmpty() == 0) goto L305;
        goto L322;
          L305:
          L322:
        o11 = java/lang/Math.round(((java/lang/Double) o10.get(0)).doubleValue());
        o9.sold.incrementAndGet();
        o9.chatSales.incrementAndGet();
        o9.earned.addAndGet(o11);
        // lcmp o11 <=> 0L
        if (cmp <= 0) goto L401;
        goto L404;
          L401:
          L404:
        dev/sober/chat/ModuleChat.body().good('Sold').text(' ').name(o9.product.displayName()).say([lambda: makeConcatWithConstants(dev/sober/modules/ServerText.shortMoney((double) o11))].text('').text(' (total ').value(java/lang/Integer.valueOf(o9.sold.get())).text(', ~$').value(dev/sober/modules/ServerText.shortMoney((double) o9.earned.get())).text(').'));
        return o9.product.displayName();
    }
    
    static String summary(List list) {
            // stack=4 locals=7 len=42
        i1 = 0;
        i2 = 0;
        l3 = 0L;
        o5 = list.iterator();
          L14:
        if (o5.hasNext() == 0) goto L72;
        o6 = ((dev/sober/modules/AuctionHouse$Stock) o5.next());
        i1 = i1 + o6.listed.get();
        i2 = i2 + o6.sold.get();
        l3 = l3 + o6.earned.get();
        goto L14;
          L72:
        return [lambda: makeConcatWithConstants(i1, i2, dev/sober/modules/ServerText.shortMoney((double) l3))];
    }
    
    private static /*syn*/ void lambda$ensureAlive$16() {
            // stack=2 locals=0 len=8
        if ((dev/sober/modules/Gui.mc().field_1755 instanceof net/minecraft/class_418) == 0) goto L19;
        dev/sober/modules/Gui.mc().method_1507(null);
          L19:
        return;
    }
    
    private static /*syn*/ void lambda$ensureAlive$15() {
            // stack=1 locals=1 len=8
        o0 = dev/sober/modules/Gui.mc().field_1724;
        if (o0 == null) goto L15;
        o0.method_7331();
          L15:
        return;
    }
    
    private static /*syn*/ Boolean lambda$ensureAlive$14() {
            // stack=1 locals=0 len=12
        if (dev/sober/modules/Gui.mc().field_1724 == null) goto L25;
        if (dev/sober/modules/Gui.mc().field_1724.method_29504() == 0) goto L25;
        goto L26;
          L25:
          L26:
        return java/lang/Boolean.valueOf(0);
    }
    
    private static /*syn*/ Boolean lambda$ensureAlive$13() {
            // stack=1 locals=0 len=12
        if (dev/sober/modules/Gui.mc().field_1724 == null) goto L25;
        if (dev/sober/modules/Gui.mc().field_1724.method_29504() == 0) goto L25;
        goto L26;
          L25:
          L26:
        return java/lang/Boolean.valueOf(0);
    }
    
    private /*syn*/ Boolean lambda$inventoryCapReached$12(Product product) {
            // stack=2 locals=7 len=41
        o2 = dev/sober/modules/Gui.player().method_31548();
        i3 = 0;
        i4 = 0;
        i5 = 0;
          L15:
        if (i5 >= 36) goto L65;
        o6 = o2.method_5438(i5);
        if (o6.method_7960() == 0) goto L44;
        i4 += 1;
        goto L59;
          L44:
        if (o6.method_31574(product.item()) == 0) goto L59;
        i3 += 1;
          L59:
        i5 += 1;
        goto L15;
          L65:
        if (i3 >= this.config.collectSlots()) goto L81;
        if (i4 > 0) goto L85;
          L81:
        goto L86;
          L85:
          L86:
        return java/lang/Boolean.valueOf(0);
    }
    
    private static /*syn*/ Integer lambda$countInventory$11(Product product) {
            // stack=2 locals=5 len=34
        o1 = dev/sober/modules/Gui.mc().field_1724;
        if (o1 != null) goto L16;
        return java/lang/Integer.valueOf(0);
          L16:
        i2 = 0;
        i3 = 0;
          L20:
        if (i3 >= 36) goto L59;
        o4 = o1.method_31548().method_5438(i3);
        if (product.matches(o4) == 0) goto L53;
        i2 = i2 + o4.method_7947();
          L53:
        i3 += 1;
        goto L20;
          L59:
        return java/lang/Integer.valueOf(i2);
    }
    
    private static /*syn*/ int[] lambda$stage$10(Product product, int int) {
            // stack=2 locals=2 len=4
        return dev/sober/modules/AuctionHouse.planStage(product, int);
    }
    
    private static /*syn*/ Integer lambda$listFrom$9(Object[] objectArr, boolean[] booleanArr, int[] intArr, int int, Product product, int int2, long long) {
            // stack=6 locals=12 len=140
        o8 = dev/sober/modules/Dialogs.current(dev/sober/modules/Gui.mc());
        if (o8 == null) goto L123;
        if (o8.dialog() == objectArr[0]) goto L118;
        if (o8.titled('sure') != 0) goto L57;
        if (o8.titled('confirm') != 0) goto L57;
        if (o8.titled('sell') == 0) goto L118;
          L57:
        /* new java/lang/String[] */
        new array[0] = 'yes';
        new array[1] = 'confirm';
        o9 = 2.labelled(new array);
        if (o9 == null) goto L118;
        if (dev/sober/modules/Dialogs.press(dev/sober/modules/Gui.mc(), o8, o9, java/util/Map.of()) == 0) goto L118;
        objectArr[0] = o8.dialog();
        booleanArr[0] = 1;
        return java/lang/Integer.valueOf(1);
          L118:
        return java/lang/Integer.valueOf(0);
          L123:
        if (dev/sober/modules/Gui.containerOpenNow() == 0) goto L230;
        o9 = dev/sober/modules/Gui.player();
        i10 = o9.field_7512.field_7763;
        o11 = dev/sober/modules/Gui.slotNow(15);
        if (i10 == intArr[0]) goto L225;
        if (o11.method_7960() != 0) goto L225;
        if (net/minecraft/class_7923.field_41178.method_10221(o11.method_7909()).method_12832().contains('lime') == 0) goto L225;
        dev/sober/modules/Gui.mc().field_1761.method_2906(i10, 15, 0, net/minecraft/class_1713.field_7790, o9);
        intArr[0] = i10;
        booleanArr[0] = 1;
        return java/lang/Integer.valueOf(1);
          L225:
        return java/lang/Integer.valueOf(0);
          L230:
        o9 = dev/sober/modules/Gui.player().method_31548().method_5438(int);
        if (product.matches(o9) == 0) goto L262;
        if (o9.method_7947() >= int2) goto L266;
          L262:
        goto L267;
          L266:
          L267:
        i10 = 0;
        if (i10 == 0) goto L293;
        if (booleanArr[0] != 0) goto L289;
        // lcmp long <=> 2000
        if (cmp <= 0) goto L293;
          L289:
        goto L294;
          L293:
          L294:
        return java/lang/Integer.valueOf(0);
    }
    
    private static /*syn*/ Integer lambda$listFrom$8(int int) {
            // stack=2 locals=1 len=7
        return java/lang/Integer.valueOf(dev/sober/modules/Gui.player().method_31548().method_5438(int).method_7947());
    }
    
    private static /*syn*/ void lambda$listFrom$7(int int) {
            // stack=2 locals=1 len=5
        dev/sober/modules/Gui.player().method_31548().method_61496(int);
        return;
    }
    
    private static /*syn*/ void lambda$listSome$6(int int) {
            // stack=2 locals=2 len=10
        o1 = dev/sober/modules/Gui.mc().field_1724;
        if (o1 == null) goto L19;
        o1.method_31548().method_61496(int);
          L19:
        return;
    }
    
    private static /*syn*/ Integer lambda$listSome$5() {
            // stack=1 locals=0 len=5
        return java/lang/Integer.valueOf(dev/sober/modules/Gui.player().method_31548().method_67532());
    }
    
    private static /*syn*/ Integer lambda$collectPass$4(Set set, Product product) {
            // stack=3 locals=4 len=28
        o2 = dev/sober/modules/Gui.containerNow();
        i3 = 0;
          L6:
        if (i3 >= o2.size()) goto L57;
        if (set.contains(java/lang/Integer.valueOf(i3)) != 0) goto L51;
        if (product.matches(((net/minecraft/class_1799) o2.get(i3))) == 0) goto L51;
        return java/lang/Integer.valueOf(i3);
          L51:
        i3 += 1;
        goto L6;
          L57:
        return java/lang/Integer.valueOf(1);
    }
    
    private static /*syn*/ int[] lambda$refreshListings$3(List list) {
            // stack=4 locals=5 len=41
        o1 = new prim array;
        o2 = dev/sober/modules/Gui.containerNow().iterator();
          L18:
        if (o2.hasNext() == 0) goto L92;
        o3 = ((net/minecraft/class_1799) o2.next());
        i4 = 0;
          L40:
        if (i4 >= list.size()) goto L89;
        if (((dev/sober/modules/AuctionHouse$Stock) list.get(i4)).product.matches(o3) == 0) goto L83;
        o1[i4] = o1[i4] + 1;
        goto L89;
          L83:
        i4 += 1;
        goto L40;
          L89:
        goto L18;
          L92:
        return o1;
    }
    
    private /*syn*/ double[] lambda$scan$2(Product product, AuctionHouse$Stock auctionHouseStock) {
            // stack=5 locals=13 len=78
        o3 = dev/sober/modules/Gui.containerNow();
        i4 = 0;
        d5 = -1.0;
        i7 = 0;
          L15:
        if (i7 >= o3.size()) goto L124;
        if (i7 >= 45) goto L124;
        o8 = ((net/minecraft/class_1799) o3.get(i7));
        if (product.matches(o8) == 0) goto L118;
        i4 = 1;
        d9 = dev/sober/modules/ServerText.listingPrice(o8);
        if (Double.compare(d9, 0.0) <= 0) goto L118;
        d11 = d9 / (double) java/lang/Math.max(1, o8.method_7947());
        if (this.ownListing(auctionHouseStock, o8, d11) != 0) goto L118;
        if (Double.compare(d5, 0.0) < 0) goto L114;
        if (Double.compare(d11, d5) >= 0) goto L118;
          L114:
        d5 = d11;
          L118:
        i7 += 1;
        goto L15;
          L124:
        new prim array[0] = 1.0;
        if (i4 == 0) goto L142;
        goto L143;
          L142:
          L143:
        1[1.0] = 0.0;
        new prim array[2] = d5;
        return new prim array;
    }
    
    private /*syn*/ boolean lambda$scan$1() {
            // stack=1 locals=1 len=10
        if (this.isAhResultsNow() == 0) goto L18;
        if (this.hasContent() == 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    private static /*syn*/ Boolean lambda$inWorld$0() {
            // stack=1 locals=0 len=11
        if (dev/sober/modules/Gui.mc().field_1724 == null) goto L22;
        if (dev/sober/modules/Gui.mc().method_1562() == null) goto L22;
        goto L23;
          L22:
          L23:
        return java/lang/Boolean.valueOf(0);
    }
}
