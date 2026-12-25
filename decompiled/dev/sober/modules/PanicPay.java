// === dev/sober/modules/PanicPay   (dev/sober/modules/PanicPay.class)
final class PanicPay extends dev/sober/module/BusModule {
    private static final Logger LOGGER;
    private static final Pattern VALID_NAME;
    private static final Pattern RATE_LIMIT;
    private static final int INVENTORY_SLOTS;
    private static final int CONFIRM_SLOT;
    private static final int MAX_STRIKES;
    private static final int MAX_SELL_ROUNDS;
    private static final int[] ARMOR_MENU_SLOTS;
    private static final int OFFHAND_MENU_SLOT;
    private static final long COMMAND_GAP_MS;
    private static final long OPEN_TIMEOUT_MS;
    private static final long REPLY_TIMEOUT_MS;
    private final StringSetting payTo;
    private final BooleanSetting sellArmor;
    private final BooleanSetting sellOffhand;
    private final MacroWorker worker;
    private boolean running;
    private long paidAt;
    private long poorAt;
    private long errorAt;
    private String errorText;
    private long holdUntil;
    private long balanceAt;
    private double balance;
    private String balanceText;
    private long lastCommandAt;
    
     void <init>() {
            // stack=7 locals=1 len=61
        super('panic-pay', 'Panic Order/Pay', 'Sells your whole inventory and armor with /sell, then pays all your money to one player.', dev/sober/module/ModuleCategory.DONUT_MACROS);
        new dev/sober/setting/lite/StringSetting('Pay To', '');
        this.payTo = ((dev/sober/setting/lite/StringSetting) this.addSetting('pay-to', new dev/sober/setting/lite/StringSetting('Pay To', '').hint('Player name')));
        new dev/sober/setting/lite/BooleanSetting('Sell Armor', 1);
        this.sellArmor = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('sell-armor', new dev/sober/setting/lite/BooleanSetting('Sell Armor', 1)));
        new dev/sober/setting/lite/BooleanSetting('Sell Offhand', 1);
        this.sellOffhand = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('sell-offhand', new dev/sober/setting/lite/BooleanSetting('Sell Offhand', 1)));
        new dev/sober/modules/MacroWorker('Sober Panic Pay');
        this.worker = new dev/sober/modules/MacroWorker('Sober Panic Pay');
        this.errorText = '';
        this.balanceText = '';
        this.usesNotifications();
        this.payTo.sessionOnly();
        return;
    }
    
     boolean persistEnabled() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     boolean inConfigs() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onEnable() {
            // stack=6 locals=5 len=86
        o1 = net/minecraft/class_310.method_1551();
        o2 = this.payTo.get().trim();
        if (o1.field_1724 == null) goto L29;
        if (o1.method_1562() != null) goto L48;
          L29:
        this.say(dev/sober/chat/ModuleChat.body().warn('Join a server first.'));
        this.requestDisable();
        goto L192;
          L48:
        if (dev/sober/modules/PanicPay.VALID_NAME.matcher(o2).matches() != 0) goto L80;
        this.say(dev/sober/chat/ModuleChat.body().warn('Set Pay To to a player name first.'));
        this.requestDisable();
        goto L192;
          L80:
        if (o2.equalsIgnoreCase(o1.method_1548().method_1676()) == 0) goto L113;
        this.say(dev/sober/chat/ModuleChat.body().warn('Pay To is your own name.'));
        this.requestDisable();
        goto L192;
          L113:
        i3 = this.sellArmor.get();
        i4 = this.sellOffhand.get();
        this.running = 1;
        this.lastCommandAt = 0L;
        this.say(dev/sober/chat/ModuleChat.body().danger('Panic Pay started').text(': selling everything, then paying ').name(o2).text('. Press the key again to cancel.'));
        this.worker.start([lambda: run(this, o2, i3, i4, o1)], [lambda: accept(this, o1)]);
          L192:
        return;
    }
    
    private void finish(class_310 class_310) {
            // stack=2 locals=2 len=5
        class_310.execute([lambda: run(this)]);
        return;
    }
    
     void onDisable() {
            // stack=2 locals=3 len=24
        i1 = this.running;
        this.running = 0;
        this.worker.stop();
        o2 = net/minecraft/class_310.method_1551().field_1724;
        if (i1 == 0) goto L47;
        if (o2 == null) goto L47;
        if (o2.field_7512 == o2.field_7498) goto L47;
        o2.method_7346();
          L47:
        return;
    }
    
     void onPacket(PacketReceiveNettyEvent packetReceiveNettyEvent) {
            // stack=7 locals=11 len=146
        if (this.running == 0) goto L354;
        o3 = packetReceiveNettyEvent.packet;
        if ((o3 instanceof net/minecraft/class_7439) == 0) goto L354;
        o2 = ((net/minecraft/class_7439) o3);
        if (o2.comp_763() == null) goto L354;
        o3 = o2.comp_763().getString();
        o4 = dev/sober/modules/ServerText.normalize(o3);
        l5 = java/lang/System.currentTimeMillis();
        o7 = dev/sober/modules/PanicPay.RATE_LIMIT.matcher(o4);
        if (o7.find() == 0) goto L106;
        this.holdUntil = l5 + (long) java/lang/Math.ceil(java/lang/Double.parseDouble(o7.group(1)) * 1000.0) + 100;
        goto L354;
        o8 = <stack-empty>;
        goto L354;
          L106:
        if (o4.startsWith('you paid ') == 0) goto L126;
        this.paidAt = l5;
        goto L354;
          L126:
        if (o4.contains('enough money') == 0) goto L146;
        this.poorAt = l5;
        goto L354;
          L146:
        if (o4.startsWith('you have $') != 0) goto L281;
        if (o4.startsWith('balance') == 0) goto L179;
        if (o4.contains('$') != 0) goto L281;
          L179:
        if (o4.contains('not online') != 0) goto L267;
        if (o4.contains('not found') != 0) goto L267;
        if (o4.contains('cannot pay') != 0) goto L267;
        if (o4.contains("can't pay") != 0) goto L267;
        if (o4.contains('not a valid') != 0) goto L267;
        if (o4.contains('invalid') != 0) goto L267;
        if (o4.contains("doesn't exist") != 0) goto L267;
        if (o4.contains('does not exist') == 0) goto L354;
          L267:
        this.errorText = o3;
        this.errorAt = l5;
        goto L354;
          L281:
        o8 = o4.substring(o4.indexOf(36));
        o9 = dev/sober/modules/ServerText.moneyAll(o8);
        o10 = dev/sober/modules/ServerText.moneyToken(o8);
        if (o9.isEmpty() != 0) goto L354;
        if (o10 == null) goto L354;
        this.balance = ((java/lang/Double) o9.get(0)).doubleValue();
        this.balanceText = o10;
        this.balanceAt = l5;
          L354:
        return;
    }
    
    private void run(Gui gui, String s, boolean boolean, boolean boolean2) {
            // stack=4 locals=7 len=54
        gui.closeAll();
        new java/util/HashMap();
        o5 = new java/util/HashMap();
        i6 = this.sellRounds(gui, o5);
        if (boolean != 0) goto L31;
        if (boolean2 == 0) goto L54;
          L31:
        if (this.takeOff(gui, boolean, boolean2) == 0) goto L54;
        i6 = i6 + this.sellRounds(gui, o5);
          L54:
        if (i6 != 1) goto L84;
        goto L87;
          L84:
          L87:
        dev/sober/chat/ModuleChat.body().text('Sold ').value(java/lang/Integer.valueOf(i6)).say(' item'.text(' items').text(', paying ').name(s).text('.'));
        this.payBalance(gui, s);
        return;
    }
    
    private int sellRounds(Gui gui, Map map) {
            // stack=5 locals=12 len=135
        i3 = 0;
        i4 = 0;
          L5:
        if (i4 >= 6) goto L352;
        o5 = ((java/util/Map) this.worker.call([lambda: get(map)]));
        if (o5.isEmpty() == 0) goto L43;
        goto L352;
          L43:
        this.openSell(gui);
        i6 = ((java/lang/Integer) this.worker.call([lambda: get(map)])).intValue();
        this.worker.ticks(2);
        if (i6 <= 0) goto L113;
        if (((java/lang/Boolean) this.worker.call([lambda: get()])).booleanValue() == 0) goto L113;
        gui.click(53, 0, net/minecraft/class_1713.field_7790);
          L113:
        this.worker.sleep(700);
        gui.closeAll();
        this.worker.sleep(400);
        o7 = ((java/util/Map) this.worker.call([lambda: get(map)]));
        o8 = o5.entrySet().iterator();
          L169:
        if (o8.hasNext() == 0) goto L346;
        o9 = ((java/util/Map$Entry) o8.next());
        i10 = ((java/lang/Integer) o7.getOrDefault(o9.getKey(), java/lang/Integer.valueOf(0))).intValue();
        if (i10 >= ((java/lang/Integer) o9.getValue()).intValue()) goto L257;
        i3 = i3 + ((java/lang/Integer) o9.getValue()).intValue() - i10;
        goto L343;
          L257:
        i11 = ((java/lang/Integer) map.merge(((net/minecraft/class_1792) o9.getKey()), java/lang/Integer.valueOf(1), [lambda: apply()])).intValue();
        if (i11 != 2) goto L343;
        new net/minecraft/class_1799(((net/minecraft/class_1935) o9.getKey()));
        this.say(dev/sober/chat/ModuleChat.body().warn('Could not sell ').name(new net/minecraft/class_1799(((net/minecraft/class_1935) o9.getKey())).method_7964().getString()).text(', skipping it.'));
          L343:
        goto L169;
          L346:
        i4 += 1;
        goto L5;
          L352:
        return i3;
    }
    
    private static Map inventoryCounts(Map map) {
            // stack=4 locals=5 len=42
        new java/util/HashMap();
        o1 = new java/util/HashMap();
        o2 = dev/sober/modules/Gui.player().method_31548();
        i3 = 0;
          L17:
        if (i3 >= 36) goto L94;
        o4 = o2.method_5438(i3);
        if (o4.method_7960() != 0) goto L88;
        if (((java/lang/Integer) map.getOrDefault(o4.method_7909(), java/lang/Integer.valueOf(0))).intValue() >= 2) goto L88;
        o1.merge(o4.method_7909(), java/lang/Integer.valueOf(o4.method_7947()), [lambda: apply()]);
          L88:
        i3 += 1;
        goto L17;
          L94:
        return o1;
    }
    
    private void openSell(Gui gui) {
            // stack=4 locals=3 len=29
        i2 = 0;
          L2:
        if (i2 >= 3) goto L54;
        this.command(gui, 'sell');
        if (this.worker.waitFor([lambda: getAsBoolean()], 8000) == 0) goto L44;
        this.worker.sleep(150);
        return;
          L44:
        gui.closeAll();
        i2 += 1;
        goto L2;
          L54:
        new dev/sober/modules/AuctionHouse$Problem('The sell menu did not open');
        throw new dev/sober/modules/AuctionHouse$Problem('The sell menu did not open');
    }
    
    private static boolean sellMenuOpen() {
            // stack=2 locals=4 len=43
        o0 = dev/sober/modules/Gui.mc().field_1724;
        if (o0 == null) goto L94;
        if (o0.field_7512 == o0.field_7498) goto L94;
        if ((dev/sober/modules/Gui.mc().field_1755 instanceof net/minecraft/class_465) == 0) goto L94;
        i1 = 0;
        o2 = o0.field_7512.field_7761.iterator();
          L47:
        if (o2.hasNext() == 0) goto L82;
        o3 = ((net/minecraft/class_1735) o2.next());
        if ((o3.field_7871 instanceof net/minecraft/class_1661) != 0) goto L79;
        i1 += 1;
          L79:
        goto L47;
          L82:
        if (i1 <= 53) goto L92;
        goto L93;
          L92:
          L93:
        return 0;
          L94:
        return 0;
    }
    
    private boolean takeOff(Gui gui, boolean boolean, boolean boolean2) {
            // stack=4 locals=7 len=44
        o4 = ((java/util/List) this.worker.call([lambda: get(boolean, boolean2)]));
        if (o4.isEmpty() == 0) goto L31;
        return 0;
          L31:
        gui.closeAll();
        o5 = o4.iterator();
          L44:
        if (o5.hasNext() == 0) goto L90;
        i6 = ((java/lang/Integer) o5.next()).intValue();
        gui.clickInventory(i6, 0, net/minecraft/class_1713.field_7794);
        this.worker.ticks(1);
        goto L44;
          L90:
        gui.closeInventory();
        this.worker.ticks(4);
        return 1;
    }
    
    private void payBalance(Gui gui, String s) {
            // stack=4 locals=6 len=72
        o3 = this.readBalance(gui);
        if (Double.compare(this.balance, 1.0) >= 0) goto L31;
        this.say(dev/sober/chat/ModuleChat.body().warn('You have no money to pay.'));
        goto L159;
          L31:
        i4 = 0;
          L34:
        if (i4 >= 3) goto L144;
        o5 = this.pay(gui, s, o3);
        if (o5 != dev/sober/modules/PanicPay$Payment.PAID) goto L90;
        this.say(dev/sober/chat/ModuleChat.body().good([lambda: makeConcatWithConstants(o3)]).text(' to ').name(s).text('.'));
        return;
          L90:
        if (o5 != dev/sober/modules/PanicPay$Payment.POOR) goto L113;
        new dev/sober/modules/AuctionHouse$Problem([lambda: makeConcatWithConstants(s, o3)]);
        throw new dev/sober/modules/AuctionHouse$Problem([lambda: makeConcatWithConstants(s, o3)]);
          L113:
        if (o5 != dev/sober/modules/PanicPay$Payment.FAILED) goto L138;
        new dev/sober/modules/AuctionHouse$Problem([lambda: makeConcatWithConstants(this.errorText)]);
        throw new dev/sober/modules/AuctionHouse$Problem([lambda: makeConcatWithConstants(this.errorText)]);
          L138:
        i4 += 1;
        goto L34;
          L144:
        new dev/sober/modules/AuctionHouse$Problem([lambda: makeConcatWithConstants(s, o3)]);
        throw new dev/sober/modules/AuctionHouse$Problem([lambda: makeConcatWithConstants(s, o3)]);
          L159:
        return;
    }
    
    private String readBalance(Gui gui) {
            // stack=4 locals=5 len=29
        i2 = 0;
          L2:
        if (i2 >= 3) goto L50;
        l3 = java/lang/System.currentTimeMillis();
        this.command(gui, 'bal');
        if (this.worker.waitFor([lambda: getAsBoolean(this, l3)], 6000) == 0) goto L44;
        return this.balanceText;
          L44:
        i2 += 1;
        goto L2;
          L50:
        new dev/sober/modules/AuctionHouse$Problem('Could not read your balance from /bal');
        throw new dev/sober/modules/AuctionHouse$Problem('Could not read your balance from /bal');
    }
    
    private PanicPay$Payment pay(Gui gui, String s, String s2) {
            // stack=4 locals=9 len=63
        l4 = java/lang/System.currentTimeMillis();
        this.command(gui, [lambda: makeConcatWithConstants(s, s2)]);
        /* new java/lang/Object[] */
        new array[0] = null;
        o6 = new array;
        l7 = l4 + 6000;
          L35:
        // lcmp java/lang/System.currentTimeMillis() <=> l7
        if (cmp >= 0) goto L127;
        // lcmp this.paidAt <=> l4
        if (cmp < 0) goto L58;
        return dev/sober/modules/PanicPay$Payment.PAID;
          L58:
        // lcmp this.poorAt <=> l4
        if (cmp < 0) goto L72;
        return dev/sober/modules/PanicPay$Payment.POOR;
          L72:
        // lcmp this.errorAt <=> l4
        if (cmp < 0) goto L86;
        return dev/sober/modules/PanicPay$Payment.FAILED;
          L86:
        // lcmp this.holdUntil <=> l4
        if (cmp <= 0) goto L100;
        return dev/sober/modules/PanicPay$Payment.RETRY;
          L100:
        this.worker.run([lambda: run(o6)]);
        this.worker.sleep(50);
        goto L35;
          L127:
        return dev/sober/modules/PanicPay$Payment.RETRY;
    }
    
    private void command(Gui gui, String s) {
            // stack=6 locals=5 len=25
        l3 = java/lang/Math.max(this.holdUntil, this.lastCommandAt + 1000) - java/lang/System.currentTimeMillis();
        // lcmp l3 <=> 0L
        if (cmp <= 0) goto L34;
        this.worker.sleep(l3);
          L34:
        gui.command(s);
        this.lastCommandAt = java/lang/System.currentTimeMillis();
        return;
    }
    
    private void say(ModuleChat$Body moduleChatBody) {
            // stack=2 locals=2 len=4
        dev/sober/chat/ModuleChat.send(this, moduleChatBody);
        return;
    }
    
    private static /*syn*/ void lambda$pay$8(Object[] objectArr) {
            // stack=5 locals=3 len=42
        o1 = dev/sober/modules/Dialogs.current(dev/sober/modules/Gui.mc());
        if (o1 == null) goto L73;
        if (o1.dialog() == objectArr[0]) goto L73;
        /* new java/lang/String[] */
        new array[0] = 'confirm';
        new array[1] = 'yes';
        new array[2] = 'pay';
        o2 = 3.labelled(new array);
        if (o2 == null) goto L73;
        if (dev/sober/modules/Dialogs.press(dev/sober/modules/Gui.mc(), o1, o2, java/util/Map.of()) == 0) goto L73;
        objectArr[0] = o1.dialog();
          L73:
        return;
    }
    
    private /*syn*/ boolean lambda$readBalance$7(long long) {
            // stack=4 locals=3 len=9
        // lcmp this.balanceAt <=> long
        if (cmp < 0) goto L13;
        goto L14;
          L13:
          L14:
        return 0;
    }
    
    private static /*syn*/ List lambda$takeOff$6(boolean boolean, boolean boolean2) {
            // stack=2 locals=8 len=50
        o2 = dev/sober/modules/Gui.player();
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        if (boolean == 0) goto L76;
        o4 = dev/sober/modules/PanicPay.ARMOR_MENU_SLOTS;
        i5 = o4.length;
        i6 = 0;
          L29:
        if (i6 >= i5) goto L76;
        i7 = o4[i6];
        if (o2.field_7498.method_7611(i7).method_7681() == 0) goto L70;
        o3.add(java/lang/Integer.valueOf(i7));
          L70:
        i6 += 1;
        goto L29;
          L76:
        if (boolean2 == 0) goto L107;
        if (o2.field_7498.method_7611(45).method_7681() == 0) goto L107;
        o3.add(java/lang/Integer.valueOf(45));
          L107:
        return o3;
    }
    
    private static /*syn*/ Map lambda$sellRounds$5(Map map) {
            // stack=1 locals=1 len=3
        return dev/sober/modules/PanicPay.inventoryCounts(map);
    }
    
    private static /*syn*/ Integer lambda$sellRounds$4(Map map) {
            // stack=6 locals=5 len=73
        o1 = dev/sober/modules/Gui.player();
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = o1.field_7512.field_7761.iterator();
          L23:
        if (o3.hasNext() == 0) goto L118;
        o4 = ((net/minecraft/class_1735) o3.next());
        if ((o4.field_7871 instanceof net/minecraft/class_1661) == 0) goto L115;
        if (o4.method_7681() == 0) goto L115;
        if (o4.method_34266() >= 36) goto L115;
        if (((java/lang/Integer) map.getOrDefault(o4.method_7677().method_7909(), java/lang/Integer.valueOf(0))).intValue() >= 2) goto L115;
        o2.add(java/lang/Integer.valueOf(o4.field_7874));
          L115:
        goto L23;
          L118:
        o3 = o2.iterator();
          L125:
        if (o3.hasNext() == 0) goto L174;
        o4 = ((java/lang/Integer) o3.next()).intValue();
        dev/sober/modules/Gui.mc().field_1761.method_2906(o1.field_7512.field_7763, o4, 0, net/minecraft/class_1713.field_7794, o1);
        goto L125;
          L174:
        return java/lang/Integer.valueOf(o2.size());
    }
    
    private static /*syn*/ Map lambda$sellRounds$3(Map map) {
            // stack=1 locals=1 len=3
        return dev/sober/modules/PanicPay.inventoryCounts(map);
    }
    
    private /*syn*/ void lambda$finish$2() {
            // stack=2 locals=1 len=10
        if (this.running == 0) goto L19;
        if (this.isEnabled() == 0) goto L19;
        this.setEnabled(0);
          L19:
        return;
    }
    
    private /*syn*/ void lambda$onEnable$1(class_310 class_310, Throwable throwable) {
            // stack=3 locals=3 len=17
        dev/sober/modules/PanicPay.LOGGER.error('[Sober] Panic Pay stopped', throwable);
        this.say(dev/sober/chat/ModuleChat.body().danger('Stopped').text([lambda: makeConcatWithConstants(java/lang/String.valueOf(throwable))]));
        this.finish(class_310);
        return;
    }
    
    private /*syn*/ void lambda$onEnable$0(String s, boolean boolean, boolean boolean2, class_310 class_310) {
            // stack=5 locals=7 len=34
        new dev/sober/modules/Gui(this.worker);
        this.run(new dev/sober/modules/Gui(this.worker), s, boolean, boolean2);
        this.finish(class_310);
        goto L70;
        o5 = <stack-empty>;
        this.say(dev/sober/chat/ModuleChat.body().warn(o5.getMessage()).text(', stopped.'));
        this.finish(class_310);
        goto L70;
        o6 = <stack-empty>;
        this.finish(class_310);
        throw o6;
          L70:
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=29
        dev/sober/modules/PanicPay.LOGGER = org/slf4j/LoggerFactory.getLogger('Sober');
        dev/sober/modules/PanicPay.VALID_NAME = java/util/regex/Pattern.compile('\\.?[A-Za-z0-9_]{1,16}');
        dev/sober/modules/PanicPay.RATE_LIMIT = java/util/regex/Pattern.compile('you need to wait another ([\\d.]+) seconds?');
        new prim array[0] = 5;
        new prim array[1] = 6;
        new prim array[2] = 7;
        new prim array[3] = 8;
        dev/sober/modules/PanicPay.ARMOR_MENU_SLOTS = new prim array;
        return;
    }
}
