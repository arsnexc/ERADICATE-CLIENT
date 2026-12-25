// === dev/sober/modules/AuctionSniper   (dev/sober/modules/AuctionSniper.class)
 class AuctionSniper extends dev/sober/module/Module {
    private static final String API_URL;
    private final Setting item;
    private final Setting enchantments;
    private final Setting blacklist;
    private final Setting maxPrice;
    private final Setting mode;
    private final Setting quickBuy;
    private final Setting refreshDelay;
    private final Setting buyDelay;
    private final Setting apiKey;
    private final Setting apiRefreshRate;
    private final Setting apiNotifications;
    private final Setting autoResell;
    private final Setting resellPrice;
    private final Setting webhook;
    private final HttpClient http;
    private int wait;
    private boolean readyToBuy;
    private boolean apiQuerying;
    private long lastApiQuery;
    private String apiSeller;
    private int apiStep;
    private AuctionSniper$Purchase purchase;
    private boolean resellQueued;
    private int resellTimeout;
    
     void <init>() {
            // stack=9 locals=1 len=189
        super('Auction Sniper', 'Snipes cheap items from the auction house.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/ItemSetting('Item', 'Item to snipe (item id, e.g. elytra).', net/minecraft/class_1802.field_8162);
        this.item = this.add(new dev/sober/setting/ItemSetting('Item', 'Item to snipe (item id, e.g. elytra).', net/minecraft/class_1802.field_8162));
        new dev/sober/setting/StringSetting('Enchantments', 'Enchantments the item must have, comma separated (e.g. mending, unbreaking).', '');
        this.enchantments = this.add(new dev/sober/setting/StringSetting('Enchantments', 'Enchantments the item must have, comma separated (e.g. mending, unbreaking).', ''));
        new dev/sober/setting/StringSetting('Blacklist', 'Enchantments the item must not have, comma separated (e.g. binding_curse).', '');
        this.blacklist = this.add(new dev/sober/setting/StringSetting('Blacklist', 'Enchantments the item must not have, comma separated (e.g. binding_curse).', ''));
        new dev/sober/setting/StringSetting('Max Price', 'Maximum price per item, e.g. 500, 1.5k, 2m.', '1k');
        this.maxPrice = this.add(new dev/sober/setting/StringSetting('Max Price', 'Maximum price per item, e.g. 500, 1.5k, 2m.', '1k'));
        new dev/sober/setting/EnumSetting('Mode', 'Manual keeps refreshing the /ah GUI. Api polls the DonutSMP API and only opens /ah on a hit.', dev/sober/modules/AuctionSniper$Mode.Manual);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'Manual keeps refreshing the /ah GUI. Api polls the DonutSMP API and only opens /ah on a hit.', dev/sober/modules/AuctionSniper$Mode.Manual));
        new dev/sober/setting/BoolSetting('Quick Buy', 'Shift-click to skip the confirm screen (Donut+ rank). Risky.', 0);
        this.quickBuy = this.add(new dev/sober/setting/BoolSetting('Quick Buy', 'Shift-click to skip the confirm screen (Donut+ rank). Risky.', 0));
        new dev/sober/setting/IntSetting('Refresh Delay', 'Ticks between /ah refreshes.', 2, 0, 100);
        this.refreshDelay = this.add(new dev/sober/setting/IntSetting('Refresh Delay', 'Ticks between /ah refreshes.', 2, 0, 100)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Buy Delay', 'Ticks to wait before clicking a found item.', 2, 0, 100);
        this.buyDelay = this.add(new dev/sober/setting/IntSetting('Buy Delay', 'Ticks to wait before clicking a found item.', 2, 0, 100));
        this.group('API');
        new dev/sober/setting/StringSetting('Api Key', 'Get it with /api in game.', '', 1);
        this.apiKey = this.add(new dev/sober/setting/StringSetting('Api Key', 'Get it with /api in game.', '', 1)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Api Refresh Rate', 'Milliseconds between API requests.', 250, 10, 5000);
        this.apiRefreshRate = this.add(new dev/sober/setting/IntSetting('Api Refresh Rate', 'Milliseconds between API requests.', 250, 10, 5000)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/BoolSetting('Api Notifications', 'Show API hits and errors as notifications.', 1);
        this.apiNotifications = this.add(new dev/sober/setting/BoolSetting('Api Notifications', 'Show API hits and errors as notifications.', 1)).visible([lambda: getAsBoolean(this)]);
        this.group('Resell');
        new dev/sober/setting/BoolSetting('Auto Resell', 'Puts sniped items back on the auction house.', 0);
        this.autoResell = this.add(new dev/sober/setting/BoolSetting('Auto Resell', 'Puts sniped items back on the auction house.', 0));
        new dev/sober/setting/StringSetting('Resell Price', 'Resell price per item.', '1k');
        java/util/Objects.requireNonNull(this.autoResell);
        this.resellPrice = this.add(new dev/sober/setting/StringSetting('Resell Price', 'Resell price per item.', '1k')).visible([lambda: getAsBoolean(this.autoResell)]);
        this.group('Webhook');
        new dev/sober/setting/StringSetting('Webhook Url', 'Discord webhook that gets a message for every sniped item (empty = off).', '', 1);
        this.webhook = this.add(new dev/sober/setting/StringSetting('Webhook Url', 'Discord webhook that gets a message for every sniped item (empty = off).', '', 1));
        this.http = java/net/http/HttpClient.newBuilder().connectTimeout(java/time/Duration.ofSeconds(5)).build();
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=55
        this.wait = 0;
        this.readyToBuy = 0;
        this.apiQuerying = 0;
        this.lastApiQuery = 0L;
        this.apiSeller = null;
        this.apiStep = 1;
        this.purchase = null;
        this.resellQueued = 0;
        if (this.item.get() != net/minecraft/class_1802.field_8162) goto L72;
        /* new java/lang/Object[] */
        'Select an item first.'.error(0, new array);
        this.setEnabled(0);
        goto L106;
          L72:
        if (Double.compare(dev/sober/util/DonutUtils.parsePrice(((java/lang/String) this.maxPrice.get())), 0.0) >= 0) goto L106;
        /* new java/lang/Object[] */
        'Invalid max price.'.error(0, new array);
        this.setEnabled(0);
          L106:
        return;
    }
    
     void onTick() {
            // stack=3 locals=1 len=29
        this.trackPurchase();
        if (this.resellQueued == 0) goto L18;
        if (this.handleResell() != 0) goto L62;
          L18:
        if (this.wait <= 0) goto L38;
        this.wait = this.wait - 1;
        goto L62;
          L38:
        if (this.mode.get() != dev/sober/modules/AuctionSniper$Mode.Api) goto L58;
        this.tickApi();
        goto L62;
          L58:
        this.tickManual();
          L62:
        return;
    }
    
    private void tickManual() {
            // stack=4 locals=5 len=69
        o2 = dev/sober/modules/AuctionSniper.mc.field_1724.field_7512;
        if ((o2 instanceof net/minecraft/class_1707) == 0) goto L55;
        o1 = ((net/minecraft/class_1707) o2);
        if (o1.method_17388() != 6) goto L39;
        this.handleAuctionList(o1);
        goto L163;
          L39:
        if (o1.method_17388() != 3) goto L163;
        this.handleConfirm(o1);
        goto L163;
          L55:
        new java/lang/StringBuilder(((net/minecraft/class_1792) this.item.get()).method_63680().getString());
        o2 = new java/lang/StringBuilder(((net/minecraft/class_1792) this.item.get()).method_63680().getString());
        o3 = dev/sober/modules/AuctionSniper.enchantmentIds(((java/lang/String) this.enchantments.get())).iterator();
          L100:
        if (o3.hasNext() == 0) goto L145;
        o4 = ((net/minecraft/class_2960) o3.next());
        o2.append(32).append(o4.method_12832().replace(95, 32));
        goto L100;
          L145:
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
        this.wait = 20;
          L163:
        return;
    }
    
    private void tickApi() {
            // stack=5 locals=7 len=165
        if (this.apiSeller == null) goto L119;
        o2 = dev/sober/modules/AuctionSniper.mc.field_1724.field_7512;
        if ((o2 instanceof net/minecraft/class_1707) == 0) goto L67;
        o1 = ((net/minecraft/class_1707) o2);
        this.apiStep = 1;
        if (o1.method_17388() != 6) goto L51;
        this.handleAuctionList(o1);
        goto L400;
          L51:
        if (o1.method_17388() != 3) goto L400;
        this.handleConfirm(o1);
        goto L400;
          L67:
        if (this.apiStep != 1) goto L95;
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants(this.apiSeller)]);
        this.apiStep = 0;
        goto L400;
          L95:
        this.apiStep + 1.apiStep = this.apiStep + 1;
        if (this <= 40) goto L400;
        this.apiSeller = null;
        goto L400;
          L119:
        if ((dev/sober/modules/AuctionSniper.mc.field_1724.field_7512 instanceof net/minecraft/class_1707) == 0) goto L184;
        if (dev/sober/modules/AuctionSniper.mc.field_1755 == null) goto L184;
        if (dev/sober/modules/AuctionSniper.mc.field_1755.method_25440().getString().contains('Page') == 0) goto L184;
        dev/sober/modules/AuctionSniper.mc.field_1724.method_7346();
        this.wait = 20;
        goto L400;
          L184:
        if (this.apiQuerying != 0) goto L400;
        o1 = java/lang/System.currentTimeMillis();
        // lcmp o1 - this.lastApiQuery <=> (long) ((java/lang/Integer) this.apiRefreshRate.get()).intValue()
        if (cmp < 0) goto L400;
        this.lastApiQuery = o1;
        if (((java/lang/String) this.apiKey.get()).isBlank() == 0) goto L259;
        /* new java/lang/Object[] */
        'API key is not set. Get one with /api.'.error(0, new array);
        this.setEnabled(0);
        goto L400;
          L259:
        this.apiQuerying = 1;
        o3 = ((java/lang/String) this.apiKey.get()).trim();
        o4 = net/minecraft/class_7923.field_41178.method_10221(((net/minecraft/class_1792) this.item.get())).method_12832();
        d5 = dev/sober/util/DonutUtils.parsePrice(((java/lang/String) this.maxPrice.get()));
        this.http.sendAsync(java/net/http/HttpRequest.newBuilder(java/net/URI.create('https://api.donutsmp.net/v1/auction/list/1')).timeout(java/time/Duration.ofSeconds(10)).header('Authorization', [lambda: makeConcatWithConstants(o3)]).header('Content-Type', 'application/json').POST(java/net/http/HttpRequest$BodyPublishers.ofString('{"sort": "recently_listed"}')).build(), java/net/http/HttpResponse$BodyHandlers.ofString()).whenComplete([lambda: accept(this, o4, d5)]);
          L400:
        return;
    }
    
    private void handleApiResponse(String s, String s2, double double) {
            // stack=7 locals=16 len=141
        o5 = com/google/gson/JsonParser.parseString(s).getAsJsonObject().getAsJsonArray('result');
        if (o5 != null) goto L21;
        return;
          L21:
        o6 = o5.iterator();
          L28:
        if (o6.hasNext() == 0) goto L275;
        o7 = ((com/google/gson/JsonElement) o6.next());
        o8 = o7.getAsJsonObject();
        o9 = o8.getAsJsonObject('item');
        o10 = o9.get('id').getAsString();
        if (o10.contains('shulker_box') != 0) goto L272;
        if (o10.contains(':') == 0) goto L119;
        goto L121;
          L119:
          L121:
        o11 = o10;
        if (o11.equals(s2) == 0) goto L272;
        if (o9.has('count') == 0) goto L161;
        goto L162;
          L161:
          L162:
        i12 = 1;
        d13 = o8.get('price').getAsDouble();
        if (Double.compare(d13 / (double) i12, double) > 0) goto L272;
        o15 = o8.getAsJsonObject('seller').get('name').getAsString();
        if (((java/lang/Boolean) this.apiNotifications.get()).booleanValue() == 0) goto L260;
        /* new java/lang/Object[] */
        new array[0] = o11;
        new array[1] = java/lang/Integer.valueOf(i12);
        new array[2] = dev/sober/util/DonutUtils.formatPrice(d13);
        new array[3] = o15;
        'Found %s x%d for %s from %s'.info(4, new array);
          L260:
        this.apiSeller = o15;
        this.apiStep = 1;
        return;
          L272:
        goto L28;
          L275:
        goto L315;
        o5 = this;
        if (((java/lang/Boolean) this.apiNotifications.get()).booleanValue() == 0) goto L315;
        /* new java/lang/Object[] */
        new array[0] = o5.getMessage();
        'Could not read API response: %s'.warning(1, new array);
          L315:
        return;
    }
    
    private void handleAuctionList(class_1707 class_1707) {
            // stack=4 locals=5 len=124
        o2 = class_1707.method_7611(47).method_7677();
        if (o2.method_7960() == 0) goto L25;
        this.wait = 2;
        goto L269;
          L25:
        if (dev/sober/util/DonutUtils.isSortActive(o2, 'Recently Listed') != 0) goto L56;
        dev/sober/util/DonutUtils.click(class_1707.field_7763, 47, 1, net/minecraft/class_1713.field_7794);
        this.wait = 5;
        goto L269;
          L56:
        i3 = 0;
          L58:
        if (i3 >= 45) goto L210;
        o4 = class_1707.method_7611(i3).method_7677();
        if (o4.method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L204;
        if (dev/sober/util/DonutUtils.isShulkerBox(o4) != 0) goto L204;
        if (this.matches(o4) == 0) goto L204;
        if (this.readyToBuy != 0) goto L139;
        this.readyToBuy = 1;
        this.wait = ((java/lang/Integer) this.buyDelay.get()).intValue();
        return;
          L139:
        this.readyToBuy = 0;
        if (((java/lang/Boolean) this.quickBuy.get()).booleanValue() == 0) goto L186;
        this.startPurchase(o4, dev/sober/util/DonutUtils.extractPrice(o4));
        dev/sober/util/DonutUtils.click(class_1707.field_7763, i3, 1, net/minecraft/class_1713.field_7794);
        goto L198;
          L186:
        dev/sober/util/DonutUtils.click(class_1707.field_7763, i3, 0, net/minecraft/class_1713.field_7790);
          L198:
        this.wait = 5;
        return;
          L204:
        i3 += 1;
        goto L58;
          L210:
        this.readyToBuy = 0;
        if (this.apiSeller == null) goto L239;
        this.apiSeller = null;
        dev/sober/modules/AuctionSniper.mc.field_1724.method_7346();
        goto L269;
          L239:
        dev/sober/util/DonutUtils.click(class_1707.field_7763, 49, 1, net/minecraft/class_1713.field_7794);
        this.wait = ((java/lang/Integer) this.refreshDelay.get()).intValue();
          L269:
        return;
    }
    
    private void handleConfirm(class_1707 class_1707) {
            // stack=4 locals=3 len=44
        o2 = class_1707.method_7611(13).method_7677();
        if (dev/sober/util/DonutUtils.isShulkerBox(o2) != 0) goto L73;
        if (o2.method_31574(((net/minecraft/class_1792) this.item.get())) == 0) goto L73;
        if (this.matches(o2) == 0) goto L73;
        this.startPurchase(o2, dev/sober/util/DonutUtils.extractPrice(o2));
        dev/sober/util/DonutUtils.click(class_1707.field_7763, 15, 1, net/minecraft/class_1713.field_7794);
        this.wait = 20;
        goto L88;
          L73:
        dev/sober/modules/AuctionSniper.mc.field_1724.method_7346();
        this.wait = 10;
          L88:
        this.apiSeller = null;
        return;
    }
    
    private boolean matches(class_1799 class_1799) {
            // stack=4 locals=6 len=73
        o2 = dev/sober/modules/AuctionSniper.enchantmentIds(((java/lang/String) this.enchantments.get())).iterator();
          L19:
        if (o2.hasNext() == 0) goto L51;
        o3 = ((net/minecraft/class_2960) o2.next());
        if (dev/sober/modules/AuctionSniper.hasEnchantment(class_1799, o3) != 0) goto L48;
        return 0;
          L48:
        goto L19;
          L51:
        o2 = dev/sober/modules/AuctionSniper.enchantmentIds(((java/lang/String) this.blacklist.get())).iterator();
          L70:
        if (o2.hasNext() == 0) goto L102;
        o3 = ((net/minecraft/class_2960) o2.next());
        if (dev/sober/modules/AuctionSniper.hasEnchantment(class_1799, o3) == 0) goto L99;
        return 0;
          L99:
        goto L70;
          L102:
        o2 = dev/sober/util/DonutUtils.extractPrice(class_1799);
        d4 = dev/sober/util/DonutUtils.parsePrice(((java/lang/String) this.maxPrice.get()));
        if (Double.compare(o2, 0.0) < 0) goto L156;
        if (Double.compare(d4, 0.0) < 0) goto L156;
        if (Double.compare(o2 / (double) class_1799.method_7947(), d4) > 0) goto L152;
        goto L157;
          L152:
        goto L157;
          L156:
          L157:
        return 0;
    }
    
    private static List enchantmentIds(String s) {
            // stack=3 locals=8 len=50
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = s.split(',');
        i3 = o2.length;
        i4 = 0;
          L22:
        if (i4 >= i3) goto L107;
        o5 = o2[i4];
        o6 = o5.trim().toLowerCase().replace(32, 95);
        if (o6.isEmpty() != 0) goto L101;
        if (o6.contains(':') == 0) goto L75;
        goto L82;
          L75:
          L82:
        o7 = net/minecraft/class_2960.method_12829([lambda: makeConcatWithConstants(o6)]);
        if (o7 == null) goto L101;
        o1.add(o7);
          L101:
        i4 += 1;
        goto L22;
          L107:
        return o1;
    }
    
    private static boolean hasEnchantment(class_1799 class_1799, class_2960 class_2960) {
            // stack=3 locals=4 len=30
        o2 = ((net/minecraft/class_9304) class_1799.method_58695(net/minecraft/class_9334.field_49633, net/minecraft/class_9304.field_49385));
        o3 = ((net/minecraft/class_9304) class_1799.method_58695(net/minecraft/class_9334.field_49643, net/minecraft/class_9304.field_49385));
        if (o2.method_57534().stream().anyMatch([lambda: test(class_2960)]) != 0) goto L74;
        if (o3.method_57534().stream().anyMatch([lambda: test(class_2960)]) == 0) goto L78;
          L74:
        goto L79;
          L78:
          L79:
        return 0;
    }
    
    private void startPurchase(class_1799 class_1799, double double) {
            // stack=10 locals=4 len=18
        new dev/sober/modules/AuctionSniper$Purchase(class_1799.method_7909(), class_1799.method_7964().getString(), class_1799.method_7947(), double, dev/sober/util/InvUtil.count(class_1799.method_7909()), 100);
        this.purchase = new dev/sober/modules/AuctionSniper$Purchase(class_1799.method_7909(), class_1799.method_7964().getString(), class_1799.method_7947(), double, dev/sober/util/InvUtil.count(class_1799.method_7909()), 100);
        return;
    }
    
    private void trackPurchase() {
            // stack=3 locals=1 len=44
        if (this.purchase == null) goto L92;
        if (dev/sober/util/InvUtil.count(this.purchase.item) <= this.purchase.countBefore) goto L70;
        this.sendWebhook(this.purchase);
        if (((java/lang/Boolean) this.autoResell.get()).booleanValue() == 0) goto L62;
        this.resellQueued = 1;
        this.resellTimeout = 100;
          L62:
        this.purchase = null;
        goto L92;
          L70:
        this.purchase.timeout - 1.timeout = this.purchase.timeout - 1;
        if (this.purchase > 0) goto L92;
        this.purchase = null;
          L92:
        return;
    }
    
    private boolean handleResell() {
            // stack=4 locals=5 len=96
        this.resellTimeout - 1.resellTimeout = this.resellTimeout - 1;
        if (this <= 0) goto L182;
        if ((dev/sober/modules/AuctionSniper.mc.field_1724.field_7512 instanceof net/minecraft/class_1707) != 0) goto L182;
        d1 = dev/sober/util/DonutUtils.parsePrice(((java/lang/String) this.resellPrice.get()));
        if (Double.compare(d1, 0.0) >= 0) goto L67;
        /* new java/lang/Object[] */
        'Invalid resell price.'.error(0, new array);
        this.resellQueued = 0;
        return 0;
          L67:
        i3 = dev/sober/util/InvUtil.findHotbar(((net/minecraft/class_1792) this.item.get()));
        if (i3 != 1) goto L133;
        i4 = dev/sober/util/InvUtil.findMain(((net/minecraft/class_1792) this.item.get()));
        if (i4 != 1) goto L114;
        this.resellQueued = 0;
        return 0;
          L114:
        dev/sober/util/InvUtil.moveToHotbar(i4, dev/sober/modules/AuctionSniper.mc.field_1724.method_31548().method_67532());
        return 1;
          L133:
        dev/sober/util/InvUtil.select(i3);
        i4 = dev/sober/modules/AuctionSniper.mc.field_1724.method_31548().method_5438(i3).method_7947();
        dev/sober/util/DonutUtils.command([lambda: makeConcatWithConstants((long) d1 * (double) i4)]);
        this.resellQueued = 0;
        this.wait = 20;
        return 1;
          L182:
        if (this.resellTimeout > 0) goto L194;
        this.resellQueued = 0;
          L194:
        return 0;
    }
    
    private void sendWebhook(AuctionSniper$Purchase auctionSniperPurchase) {
            // stack=6 locals=8 len=106
        o2 = ((java/lang/String) this.webhook.get()).trim();
        if (o2.isEmpty() != 0) goto L262;
        new com/google/gson/JsonObject();
        o3 = new com/google/gson/JsonObject();
        o3.addProperty('title', 'Item Sniped');
        o3.addProperty('color', java/lang/Integer.valueOf(16766720));
        new com/google/gson/JsonArray();
        o4 = new com/google/gson/JsonArray();
        if (auctionSniperPurchase.count <= 1) goto L89;
        goto L91;
          L89:
          L91:
        'Item'.add(dev/sober/modules/AuctionSniper.field(auctionSniperPurchase.name, [lambda: makeConcatWithConstants([lambda: makeConcatWithConstants(auctionSniperPurchase.count)], '')]));
        if (Double.compare(auctionSniperPurchase.price, 0.0) <= 0) goto L126;
        goto L129;
          L126:
          L129:
        'Price'.add(dev/sober/modules/AuctionSniper.field(dev/sober/util/DonutUtils.formatPrice(auctionSniperPurchase.price), 'Unknown'));
        o3.add('fields', o4);
        new com/google/gson/JsonArray();
        o5 = new com/google/gson/JsonArray();
        o5.add(o3);
        new com/google/gson/JsonObject();
        o6 = new com/google/gson/JsonObject();
        o6.addProperty('username', 'Auction Sniper');
        o6.add('embeds', o5);
        this.http.sendAsync(java/net/http/HttpRequest.newBuilder(java/net/URI.create(o2)).timeout(java/time/Duration.ofSeconds(10)).header('Content-Type', 'application/json').POST(java/net/http/HttpRequest$BodyPublishers.ofString(o6.toString())).build(), java/net/http/HttpResponse$BodyHandlers.discarding());
        goto L262;
        o7 = o4;
        /* new java/lang/Object[] */
        'Invalid webhook URL.'.warning(0, new array);
          L262:
        return;
    }
    
    private static JsonObject field(String s, String s2) {
            // stack=3 locals=3 len=19
        new com/google/gson/JsonObject();
        o2 = new com/google/gson/JsonObject();
        o2.addProperty('name', s);
        o2.addProperty('value', s2);
        o2.addProperty('inline', java/lang/Boolean.valueOf(1));
        return o2;
    }
    
    private static /*syn*/ boolean lambda$hasEnchantment$7(class_2960 class_2960, class_6880 class_6880) {
            // stack=2 locals=2 len=4
        return class_6880.method_40226(class_2960);
    }
    
    private static /*syn*/ boolean lambda$hasEnchantment$6(class_2960 class_2960, class_6880 class_6880) {
            // stack=2 locals=2 len=4
        return class_6880.method_40226(class_2960);
    }
    
    private /*syn*/ void lambda$tickApi$5(String s, double double, HttpResponse httpResponse, Throwable throwable) {
            // stack=7 locals=6 len=9
        dev/sober/modules/AuctionSniper.mc.execute([lambda: run(this, throwable, httpResponse, s, double)]);
        return;
    }
    
    private /*syn*/ void lambda$tickApi$4(Throwable throwable, HttpResponse httpResponse, String s, double double) {
            // stack=6 locals=6 len=55
        this.apiQuerying = 0;
        if (this.isActive() == 0) goto L123;
        if (throwable == null) goto L53;
        if (((java/lang/Boolean) this.apiNotifications.get()).booleanValue() == 0) goto L123;
        /* new java/lang/Object[] */
        new array[0] = throwable.getMessage();
        'API error: %s'.warning(1, new array);
        goto L123;
          L53:
        if (httpResponse.statusCode() == 200) goto L107;
        if (((java/lang/Boolean) this.apiNotifications.get()).booleanValue() == 0) goto L123;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(httpResponse.statusCode());
        'API error: %d'.warning(1, new array);
        goto L123;
          L107:
        this.handleApiResponse(((java/lang/String) httpResponse.body()), s, double);
          L123:
        return;
    }
    
    private /*syn*/ boolean lambda$new$3() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/AuctionSniper$Mode.Api) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/AuctionSniper$Mode.Api) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/AuctionSniper$Mode.Api) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/AuctionSniper$Mode.Manual) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
}
