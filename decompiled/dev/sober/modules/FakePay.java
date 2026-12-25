// === dev/sober/modules/FakePay   (dev/sober/modules/FakePay.class)
 class FakePay extends dev/sober/module/Module {
    private final Setting icon;
    private final Setting chatPaid;
    private final Setting actionbarPaid;
    private final Setting chatReceived;
    private final Setting actionbarReceived;
    private final Setting amounts;
    
     void <init>() {
            // stack=7 locals=1 len=77
        super('Fake Pay', 'While it is on, /pay <player> <amount> is not sent to the server and only shows the pay message in your own chat and action bar. /fakepay send and /fakepay receive show a message without paying. Nothing is sent and nobody else sees it.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/StringSetting('Icon', 'Text put in front of the player name where %icon% is used, for example a rank.', '');
        this.icon = this.add(new dev/sober/setting/StringSetting('Icon', 'Text put in front of the player name where %icon% is used, for example a rank.', ''));
        this.group('Messages');
        new dev/sober/setting/StringSetting('Chat Paid', 'Chat line after /pay. Use %player%, %amount%, %amount_grouped% and %icon%, & color codes and &#RRGGBB. Empty shows nothing.', '&fYou paid %icon%%player% &a$ %amount%');
        this.chatPaid = this.add(new dev/sober/setting/StringSetting('Chat Paid', 'Chat line after /pay. Use %player%, %amount%, %amount_grouped% and %icon%, & color codes and &#RRGGBB. Empty shows nothing.', '&fYou paid %icon%%player% &a$ %amount%'));
        new dev/sober/setting/StringSetting('Action Bar Paid', 'Action bar text after /pay. Empty shows nothing.', '&fYou paid %player% &a$ %amount%');
        this.actionbarPaid = this.add(new dev/sober/setting/StringSetting('Action Bar Paid', 'Action bar text after /pay. Empty shows nothing.', '&fYou paid %player% &a$ %amount%'));
        new dev/sober/setting/StringSetting('Chat Received', 'Chat line for /fakepay receive. Empty shows nothing.', '&f%icon%%player% paid you &a$ %amount%');
        this.chatReceived = this.add(new dev/sober/setting/StringSetting('Chat Received', 'Chat line for /fakepay receive. Empty shows nothing.', '&f%icon%%player% paid you &a$ %amount%'));
        new dev/sober/setting/StringSetting('Action Bar Received', 'Action bar text for /fakepay receive. Empty shows nothing.', '&f%player% paid you &a$ %amount%');
        this.actionbarReceived = this.add(new dev/sober/setting/StringSetting('Action Bar Received', 'Action bar text for /fakepay receive. Empty shows nothing.', '&f%player% paid you &a$ %amount%'));
        new dev/sober/setting/StringSetting('Amounts', 'Amounts suggested when you press Tab in /fakepay, separated by commas.', '100, 1000, 10000, 100000, 1000000');
        this.amounts = this.add(new dev/sober/setting/StringSetting('Amounts', 'Amounts suggested when you press Tab in /fakepay, separated by commas.', '100, 1000, 10000, 100000, 1000000'));
        net/fabricmc/fabric/api/client/message/v1/ClientSendMessageEvents.ALLOW_COMMAND.register([lambda: allowSendCommandMessage(this)]);
        net/fabricmc/fabric/api/client/command/v2/ClientCommandRegistrationCallback.EVENT.register([lambda: register(this)]);
        return;
    }
    
    private boolean allowCommand(String s) {
            // stack=3 locals=3 len=30
        if (this.isActive() != 0) goto L9;
        return 1;
          L9:
        o2 = s.trim().split('\\s+', 3);
        if (o2.length < 3) goto L52;
        if (o2[0].equalsIgnoreCase('pay') == 0) goto L52;
        dev/sober/modules/FakePay.mc.execute([lambda: run(this, o2)]);
        return 0;
          L52:
        return 1;
    }
    
    private void register(CommandDispatcher commandDispatcher) {
            // stack=6 locals=4 len=74
        o2 = [lambda: getSuggestions()];
        o3 = [lambda: getSuggestions(this)];
        commandDispatcher.register(((com/mojang/brigadier/builder/LiteralArgumentBuilder) ((com/mojang/brigadier/builder/LiteralArgumentBuilder) ((com/mojang/brigadier/builder/LiteralArgumentBuilder) ((com/mojang/brigadier/builder/LiteralArgumentBuilder) ((com/mojang/brigadier/builder/LiteralArgumentBuilder) ((com/mojang/brigadier/builder/LiteralArgumentBuilder) net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.literal('fakepay').executes([lambda: run(this)])).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.literal('on').executes([lambda: run(this)]))).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.literal('off').executes([lambda: run(this)]))).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.literal('toggle').executes([lambda: run(this)]))).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.literal('send').then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.argument('player', com/mojang/brigadier/arguments/StringArgumentType.word()).suggests(o2).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.argument('amount', com/mojang/brigadier/arguments/StringArgumentType.greedyString()).suggests(o3).executes([lambda: run(this)]))))).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.literal('receive').then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.argument('player', com/mojang/brigadier/arguments/StringArgumentType.word()).suggests(o2).then(net/fabricmc/fabric/api/client/command/v2/ClientCommandManager.argument('amount', com/mojang/brigadier/arguments/StringArgumentType.greedyString()).suggests(o3).executes([lambda: run(this)]))))));
        return;
    }
    
    private int run(CommandContext commandContext, boolean boolean) {
            // stack=3 locals=5 len=22
        o3 = com/mojang/brigadier/arguments/StringArgumentType.getString(commandContext, 'player');
        o4 = com/mojang/brigadier/arguments/StringArgumentType.getString(commandContext, 'amount').trim();
        if (boolean == 0) goto L34;
        this.showPaid(o3, o4);
        goto L41;
          L34:
        this.showReceived(o3, o4);
          L41:
        return 1;
    }
    
    private int intercept(FabricClientCommandSource fabricClientCommandSource, boolean boolean) {
            // stack=2 locals=3 len=9
        this.setEnabled(boolean);
        dev/sober/SoberClient.CONFIG.save();
        return this.status(fabricClientCommandSource);
    }
    
    private int status(FabricClientCommandSource fabricClientCommandSource) {
            // stack=2 locals=2 len=11
        if (this.isActive() == 0) goto L14;
        goto L17;
          L14:
          L17:
        '&7Fake Pay: /pay is &ablocked&7 and only shows the message.'.sendFeedback(dev/sober/modules/FakePay.parse('&7Fake Pay: /pay is &csent to the server&7 as normal.'));
        return 1;
    }
    
    private List amountList() {
            // stack=2 locals=7 len=37
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = ((java/lang/String) this.amounts.get()).split(',');
        i3 = o2.length;
        i4 = 0;
          L31:
        if (i4 >= i3) goto L73;
        o5 = o2[i4];
        o6 = o5.trim();
        if (o6.isEmpty() != 0) goto L67;
        o1.add(o6);
          L67:
        i4 += 1;
        goto L31;
          L73:
        return o1;
    }
    
    private void showPaid(String s, String s2) {
            // stack=5 locals=3 len=13
        this.show(((java/lang/String) this.chatPaid.get()), ((java/lang/String) this.actionbarPaid.get()), s, s2);
        return;
    }
    
    private void showReceived(String s, String s2) {
            // stack=5 locals=3 len=13
        this.show(((java/lang/String) this.chatReceived.get()), ((java/lang/String) this.actionbarReceived.get()), s, s2);
        return;
    }
    
    private void show(String s, String s2, String s3, String s4) {
            // stack=4 locals=7 len=34
        if (dev/sober/modules/FakePay.mc.field_1705 == null) goto L77;
        o5 = this.fill(s, s3, s4);
        o6 = this.fill(s2, s3, s4);
        if (o5.isBlank() != 0) goto L54;
        dev/sober/modules/FakePay.mc.field_1705.method_1743().method_1812(dev/sober/modules/FakePay.parse(o5));
          L54:
        if (o6.isBlank() != 0) goto L77;
        dev/sober/modules/FakePay.mc.field_1705.method_1758(dev/sober/modules/FakePay.parse(o6), 0);
          L77:
        return;
    }
    
    private String fill(String s, String s2, String s3) {
            // stack=3 locals=4 len=22
        if (s != null) goto L9;
        goto L50;
          L9:
          L50:
        return s.replace('%icon%', ((java/lang/CharSequence) this.icon.get())).replace('%player%', s2).replace('%amount_grouped%', dev/sober/modules/FakePay.grouped(s3)).replace('%amount%', s3);
    }
    
    static String grouped(String s) {
            // stack=3 locals=3 len=33
        o1 = s.replace(',', '').replace('_', '').trim();
        if (o1.contains('.') == 0) goto L52;
        o2 = java/text/NumberFormat.getNumberInstance(java/util/Locale.US);
        o2.setMaximumFractionDigits(2);
        return o2.format(java/lang/Double.parseDouble(o1));
          L52:
        return java/text/NumberFormat.getIntegerInstance(java/util/Locale.US).format(java/lang/Long.parseLong(o1));
        o1 = <stack-empty>;
        return s;
    }
    
    static class_5250 parse(String s) {
            // stack=4 locals=8 len=117
        o1 = net/minecraft/class_2561.method_43473();
        if (s == null) goto L238;
        if (s.isEmpty() != 0) goto L238;
        o2 = net/minecraft/class_2583.field_24360;
        new java/lang/StringBuilder();
        o3 = new java/lang/StringBuilder();
        i4 = 0;
          L30:
        if (i4 >= s.length()) goto L230;
        i5 = s.charAt(i4);
        if (i5 == 38) goto L62;
        if (i5 != 167) goto L217;
          L62:
        if (i4 + 1 >= s.length()) goto L217;
        i6 = java/lang/Character.toLowerCase(s.charAt(i4 + 1));
        if (i6 != 35) goto L151;
        if (i4 + 7 >= s.length()) goto L151;
        i7 = java/lang/Integer.parseInt(s.substring(i4 + 2, i4 + 8), 16);
        dev/sober/modules/FakePay.flush(o1, o3, o2);
        o2 = net/minecraft/class_2583.field_24360.method_27703(net/minecraft/class_5251.method_27717(i7));
        i4 += 7;
        goto L224;
        i7 = <stack-empty>;
          L151:
        i7 = net/minecraft/class_124.method_544(i6);
        if (i7 == null) goto L217;
        dev/sober/modules/FakePay.flush(o1, o3, o2);
        if (i7 != net/minecraft/class_124.field_1070) goto L184;
        o2 = net/minecraft/class_2583.field_24360;
        goto L211;
          L184:
        if (i7.method_543() == 0) goto L204;
        o2 = net/minecraft/class_2583.field_24360.method_27706(i7);
        goto L211;
          L204:
        o2 = o2.method_27706(i7);
          L211:
        i4 += 1;
        goto L224;
          L217:
        o3.append(i5);
          L224:
        i4 += 1;
        goto L30;
          L230:
        dev/sober/modules/FakePay.flush(o1, o3, o2);
        return o1;
          L238:
        return o1;
    }
    
    private static void flush(class_5250 class_5250, StringBuilder sb, class_2583 class_2583) {
            // stack=3 locals=3 len=15
        if (sb.isEmpty() != 0) goto L28;
        class_5250.method_10852(net/minecraft/class_2561.method_43470(sb.toString()).method_10862(class_2583));
        sb.setLength(0);
          L28:
        return;
    }
    
     boolean showInHud() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private /*syn*/ int lambda$register$9(CommandContext commandContext) {
            // stack=3 locals=2 len=5
        return this.run(commandContext, 0);
    }
    
    private /*syn*/ int lambda$register$8(CommandContext commandContext) {
            // stack=3 locals=2 len=5
        return this.run(commandContext, 1);
    }
    
    private /*syn*/ int lambda$register$7(CommandContext commandContext) {
            // stack=3 locals=2 len=12
        if (this.isActive() != 0) goto L19;
        goto L20;
          L19:
          L20:
        return ((net/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource) commandContext.getSource()).intercept(1, 0);
    }
    
    private /*syn*/ int lambda$register$6(CommandContext commandContext) {
            // stack=3 locals=2 len=7
        return this.intercept(((net/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource) commandContext.getSource()), 0);
    }
    
    private /*syn*/ int lambda$register$5(CommandContext commandContext) {
            // stack=3 locals=2 len=7
        return this.intercept(((net/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource) commandContext.getSource()), 1);
    }
    
    private /*syn*/ int lambda$register$4(CommandContext commandContext) {
            // stack=2 locals=2 len=6
        return this.status(((net/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource) commandContext.getSource()));
    }
    
    private /*syn*/ CompletableFuture lambda$register$3(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
            // stack=2 locals=3 len=5
        return net/minecraft/class_2172.method_9265(this.amountList(), suggestionsBuilder);
    }
    
    private static /*syn*/ CompletableFuture lambda$register$2(CommandContext commandContext, SuggestionsBuilder suggestionsBuilder) {
            // stack=2 locals=2 len=7
        return net/minecraft/class_2172.method_9265(((net/fabricmc/fabric/api/client/command/v2/FabricClientCommandSource) commandContext.getSource()).method_9262(), suggestionsBuilder);
    }
    
    private /*syn*/ void lambda$allowCommand$1(String[] stringArr) {
            // stack=4 locals=2 len=10
        this.showPaid(stringArr[1], stringArr[2].trim());
        return;
    }
    
    private /*syn*/ void lambda$new$0(CommandDispatcher commandDispatcher, class_7157 class_7157) {
            // stack=2 locals=3 len=4
        this.register(commandDispatcher);
        return;
    }
}
