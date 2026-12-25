// === dev/sober/modules/StaffLive   (dev/sober/modules/StaffLive.class)
 class StaffLive extends dev/sober/module/Module implements dev/sober/module/Status {
    private static final Pattern LIVE_STATUS;
    private static final String USER_AGENT;
    private final Setting pasta;
    private final Setting wizox;
    private final Setting munkerlich;
    private final Setting interval;
    private final Setting chatLink;
    final Setting hud;
    private final List streams;
    private final Map live;
    private final Set failed;
    private HttpClient http;
    private ScheduledExecutorService executor;
    private long nextCheck;
    
     void <init>() {
            // stack=12 locals=1 len=131
        super('Staff Live', 'Notifies you when Pastagamer08, W1zox_ or Munkerlich goes live on TikTok or YouTube.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/BoolSetting('Pastagamer08', 'Notifies when Pastagamer08 goes live on TikTok or YouTube.', 1);
        this.pasta = this.add(new dev/sober/setting/BoolSetting('Pastagamer08', 'Notifies when Pastagamer08 goes live on TikTok or YouTube.', 1));
        new dev/sober/setting/BoolSetting('W1zox_', 'Notifies when W1zox_ goes live on YouTube.', 1);
        this.wizox = this.add(new dev/sober/setting/BoolSetting('W1zox_', 'Notifies when W1zox_ goes live on YouTube.', 1));
        new dev/sober/setting/BoolSetting('Munkerlich', 'Notifies when Munkerlich goes live on YouTube.', 1);
        this.munkerlich = this.add(new dev/sober/setting/BoolSetting('Munkerlich', 'Notifies when Munkerlich goes live on YouTube.', 1));
        new dev/sober/setting/IntSetting('Interval', 'Minutes between two checks.', 2, 1, 15);
        this.interval = this.add(new dev/sober/setting/IntSetting('Interval', 'Minutes between two checks.', 2, 1, 15));
        new dev/sober/setting/BoolSetting('Chat Link', 'Also writes a clickable link to the stream into your chat.', 1);
        this.chatLink = this.add(new dev/sober/setting/BoolSetting('Chat Link', 'Also writes a clickable link to the stream into your chat.', 1));
        new dev/sober/setting/BoolSetting('HUD', 'Shows who is live as a card in your HUD. Move and resize it in the HUD editor while the chat is open.', 1);
        this.hud = this.add(new dev/sober/setting/BoolSetting('HUD', 'Shows who is live as a card in your HUD. Move and resize it in the HUD editor while the chat is open.', 1));
        java/util/Objects.requireNonNull(this.pasta);
        new dev/sober/modules/StaffLive$Stream('Pastagamer08', dev/sober/modules/StaffLive$Platform.TikTok, 'pastagamer08', 'https://www.tiktok.com/@pastagamer08/live', [lambda: get(this.pasta)]);
        java/util/Objects.requireNonNull(this.pasta);
        new dev/sober/modules/StaffLive$Stream('Pastagamer08', dev/sober/modules/StaffLive$Platform.YouTube, 'pastagamer08', 'https://www.youtube.com/@pastagamer08/streams', [lambda: get(this.pasta)]);
        java/util/Objects.requireNonNull(this.wizox);
        new dev/sober/modules/StaffLive$Stream('W1zox_', dev/sober/modules/StaffLive$Platform.YouTube, 'wizoxlol', 'https://www.youtube.com/@wizoxlol/streams', [lambda: get(this.wizox)]);
        java/util/Objects.requireNonNull(this.munkerlich);
        new dev/sober/modules/StaffLive$Stream('Munkerlich', dev/sober/modules/StaffLive$Platform.YouTube, 'Munkerlich', 'https://www.youtube.com/@Munkerlich/streams', [lambda: get(this.munkerlich)]);
        this.streams = java/util/List.of(new dev/sober/modules/StaffLive$Stream('Pastagamer08', dev/sober/modules/StaffLive$Platform.TikTok, 'pastagamer08', 'https://www.tiktok.com/@pastagamer08/live', [lambda: get(this.pasta)]), new dev/sober/modules/StaffLive$Stream('Pastagamer08', dev/sober/modules/StaffLive$Platform.YouTube, 'pastagamer08', 'https://www.youtube.com/@pastagamer08/streams', [lambda: get(this.pasta)]), new dev/sober/modules/StaffLive$Stream('W1zox_', dev/sober/modules/StaffLive$Platform.YouTube, 'wizoxlol', 'https://www.youtube.com/@wizoxlol/streams', [lambda: get(this.wizox)]), new dev/sober/modules/StaffLive$Stream('Munkerlich', dev/sober/modules/StaffLive$Platform.YouTube, 'Munkerlich', 'https://www.youtube.com/@Munkerlich/streams', [lambda: get(this.munkerlich)]));
        new java/util/concurrent/ConcurrentHashMap();
        this.live = new java/util/concurrent/ConcurrentHashMap();
        this.failed = java/util/concurrent/ConcurrentHashMap.newKeySet();
        return;
    }
    
     void onEnable() {
            // stack=7 locals=1 len=40
        this.live.clear();
        this.failed.clear();
        this.nextCheck = 0L;
        new java/net/CookieManager(null, java/net/CookiePolicy.ACCEPT_ALL);
        this.http = java/net/http/HttpClient.newBuilder().connectTimeout(java/time/Duration.ofSeconds(10)).followRedirects(java/net/http/HttpClient$Redirect.NORMAL).cookieHandler(new java/net/CookieManager(null, java/net/CookiePolicy.ACCEPT_ALL)).proxy(java/net/ProxySelector.getDefault()).build();
        this.executor = java/util/concurrent/Executors.newSingleThreadScheduledExecutor([lambda: newThread()]);
        this.executor.scheduleWithFixedDelay([lambda: run(this)], 0L, 15, java/util/concurrent/TimeUnit.SECONDS);
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=17
        if (this.executor == null) goto L17;
        this.executor.shutdownNow();
          L17:
        this.executor = null;
        this.live.clear();
        this.failed.clear();
        return;
    }
    
    private void poll() {
            // stack=7 locals=7 len=83
        l1 = java/lang/System.currentTimeMillis();
        // lcmp l1 <=> this.nextCheck
        if (cmp < 0) goto L199;
        this.nextCheck = l1 + (long) ((java/lang/Integer) this.interval.get()).intValue() * 60000;
        o3 = this.streams.iterator();
          L47:
        if (o3.hasNext() == 0) goto L199;
        o4 = ((dev/sober/modules/StaffLive$Stream) o3.next());
        if (((java/lang/Boolean) o4.enabled().get()).booleanValue() != 0) goto L113;
        this.live.remove(o4);
        this.failed.remove(o4);
        goto L196;
          L113:
        o5 = this.check(o4);
        if (o5 != null) goto L141;
        this.failed.add(o4);
        goto L196;
          L141:
        this.failed.remove(o4);
        o6 = ((java/lang/Boolean) this.live.put(o4, o5));
        if (o5.booleanValue() == 0) goto L196;
        if (java/lang/Boolean.TRUE.equals(o6) != 0) goto L196;
        this.announce(o4);
          L196:
        goto L47;
          L199:
        return;
    }
    
     String statusTitle() {
            // stack=4 locals=3 len=17
        l1 = this.live.values().stream().filter([lambda: test()]).count();
        // lcmp l1 <=> 0L
        if (cmp <= 0) goto L45;
        goto L48;
          L45:
          L48:
        return 'STATUS';
    }
    
     List entries() {
            // stack=10 locals=8 len=101
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = this.streams.iterator();
          L18:
        if (o2.hasNext() == 0) goto L244;
        o3 = ((dev/sober/modules/StaffLive$Stream) o2.next());
        o4 = ((java/lang/Boolean) this.live.get(o3));
        if (this.isActive() == 0) goto L81;
        if (((java/lang/Boolean) o3.enabled().get()).booleanValue() == 0) goto L81;
        goto L82;
          L81:
          L82:
        i5 = 0;
        if (i5 != 0) goto L102;
        o6 = 'OFF';
        i7 = -11907241;
        goto L185;
          L102:
        if (java/lang/Boolean.TRUE.equals(o4) == 0) goto L126;
        o6 = 'LIVE';
        i7 = -1750963;
        goto L185;
          L126:
        if (this.failed.contains(o3) == 0) goto L157;
        if (o4 != null) goto L157;
        o6 = 'NO DATA';
        i7 = -9741778;
        goto L185;
          L157:
        if (o4 != null) goto L175;
        o6 = 'CHECKING';
        i7 = -12959929;
        goto L185;
          L175:
        o6 = 'OFFLINE';
        i7 = -12959929;
          L185:
        if (i5 == 0) goto L225;
        if (java/lang/Boolean.TRUE.equals(o4) == 0) goto L225;
        goto L226;
          L225:
          L226:
        o3.name() = new dev/sober/modules/StaffLive$Entry(o3.platform().title, o6, i7, 1, 0, i5, o3.link());
        goto L18;
          L244:
        return o1;
    }
    
     List statusRows() {
            // stack=8 locals=5 len=45
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = this.entries().iterator();
          L18:
        if (o2.hasNext() == 0) goto L105;
        o3 = ((dev/sober/modules/StaffLive$Entry) o2.next());
        o4 = o3.link().replace('https://', '').replace('www.', '');
        new dev/sober/module/Status$Row([lambda: makeConcatWithConstants(o3.name(), o3.platform())], o4, o3.badge(), o3.color(), o3.link());
        o1.add(new dev/sober/module/Status$Row([lambda: makeConcatWithConstants(o3.name(), o3.platform())], o4, o3.badge(), o3.color(), o3.link()));
        goto L18;
          L105:
        return o1;
    }
    
     String statusDescription() {
            // stack=1 locals=1 len=2
        return 'Who is live and where. Click a row to open the stream in your browser.';
    }
    
    private Boolean check(StaffLive$Stream staffLiveStream) {
            // stack=2 locals=3 len=18
        if (staffLiveStream.platform() != dev/sober/modules/StaffLive$Platform.YouTube) goto L21;
        goto L29;
          L21:
          L29:
        return java/lang/Boolean.valueOf(this.tiktok(staffLiveStream.handle()));
        o2 = this.youtube(staffLiveStream.handle());
        return null;
    }
    
    private boolean youtube(String s) {
            // stack=3 locals=5 len=53
        o2 = java/net/http/HttpRequest.newBuilder(java/net/URI.create([lambda: makeConcatWithConstants(s)])).timeout(java/time/Duration.ofSeconds(20)).header('User-Agent', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36').header('Accept-Language', 'en-US,en;q=0.9').header('Cookie', 'SOCS=CAI').GET().build();
        o3 = this.http.send(o2, java/net/http/HttpResponse$BodyHandlers.ofString());
        if (o3.statusCode() == 200) goto L109;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(o3.statusCode())]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(o3.statusCode())]);
          L109:
        o4 = ((java/lang/String) o3.body());
        if (o4.contains('consent.youtube.com/m') == 0) goto L142;
        new java/lang/IllegalStateException('consent page');
        throw new java/lang/IllegalStateException('consent page');
          L142:
        return o4.contains('"isLiveNow":true');
    }
    
    private boolean tiktok(String s) {
            // stack=2 locals=3 len=9
        return this.tiktokApi(s);
        o2 = <stack-empty>;
        return this.tiktokPage(s);
    }
    
    private boolean tiktokPage(String s) {
            // stack=3 locals=5 len=53
        o2 = java/net/http/HttpRequest.newBuilder(java/net/URI.create([lambda: makeConcatWithConstants(s)])).timeout(java/time/Duration.ofSeconds(20)).header('User-Agent', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36').header('Accept-Language', 'en-US,en;q=0.9').GET().build();
        o3 = this.http.send(o2, java/net/http/HttpResponse$BodyHandlers.ofString());
        if (o3.statusCode() == 200) goto L98;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(o3.statusCode())]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(o3.statusCode())]);
          L98:
        o4 = dev/sober/modules/StaffLive.LIVE_STATUS.matcher(((java/lang/CharSequence) o3.body()));
        if (o4.find() == 0) goto L136;
        return o4.group(1).equals('2');
          L136:
        new java/lang/IllegalStateException('no status');
        throw new java/lang/IllegalStateException('no status');
    }
    
    private boolean tiktokApi(String s) {
            // stack=3 locals=7 len=106
        o2 = java/net/http/HttpRequest.newBuilder(java/net/URI.create([lambda: makeConcatWithConstants(s)])).timeout(java/time/Duration.ofSeconds(20)).header('User-Agent', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36').header('Accept', 'application/json').GET().build();
        o3 = this.http.send(o2, java/net/http/HttpResponse$BodyHandlers.ofString());
        if (o3.statusCode() == 200) goto L98;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(o3.statusCode())]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(o3.statusCode())]);
          L98:
        o4 = com/google/gson/JsonParser.parseString(((java/lang/String) o3.body())).getAsJsonObject().getAsJsonObject('data');
        if (o4 != null) goto L137;
        new java/lang/IllegalStateException('no data');
        throw new java/lang/IllegalStateException('no data');
          L137:
        if (o4.has('liveRoom') == 0) goto L173;
        if (o4.get('liveRoom').isJsonObject() == 0) goto L173;
        goto L174;
          L173:
          L174:
        o5 = null;
        if (o5 == null) goto L192;
        goto L193;
          L192:
          L193:
        o6 = null;
        if (o6 != null) goto L241;
        if (o4.has('user') == 0) goto L241;
        if (o4.get('user').isJsonObject() == 0) goto L241;
        o6 = o4.getAsJsonObject('user').get('status');
          L241:
        if (o6 == null) goto L269;
        if (o6.isJsonPrimitive() == 0) goto L269;
        if (o6.getAsInt() != 2) goto L267;
        goto L268;
          L267:
          L268:
        return 0;
          L269:
        new java/lang/IllegalStateException('no status');
        throw new java/lang/IllegalStateException('no status');
    }
    
    private void announce(StaffLive$Stream staffLiveStream) {
            // stack=3 locals=3 len=23
        o2 = staffLiveStream.platform().title;
        dev/sober/gui/Notifications.push('Staff Live', [lambda: makeConcatWithConstants(staffLiveStream.name(), o2)], dev/sober/gui/Notifications$Type.WARNING);
        if (((java/lang/Boolean) this.chatLink.get()).booleanValue() == 0) goto L55;
        dev/sober/modules/StaffLive.mc.execute([lambda: run(o2, staffLiveStream)]);
          L55:
        return;
    }
    
     String getInfoString() {
            // stack=4 locals=3 len=17
        l1 = this.live.values().stream().filter([lambda: test()]).count();
        // lcmp l1 <=> 0L
        if (cmp <= 0) goto L45;
        goto L46;
          L45:
          L46:
        return null;
    }
    
    private static /*syn*/ void lambda$announce$2(String s, StaffLive$Stream staffLiveStream) {
            // stack=3 locals=4 len=31
        if (dev/sober/modules/StaffLive.mc.field_1724 == null) goto L80;
        o2 = net/minecraft/class_2561.method_43470([lambda: makeConcatWithConstants(s)]).method_27694([lambda: apply(staffLiveStream)]);
        o3 = net/minecraft/class_2561.method_43470('[Staff Live] ').method_27692(net/minecraft/class_124.field_1076).method_10852(net/minecraft/class_2561.method_43470([lambda: makeConcatWithConstants(staffLiveStream.name(), s)]).method_27692(net/minecraft/class_124.field_1068)).method_10852(o2);
        dev/sober/modules/StaffLive.mc.field_1705.method_1743().method_1812(o3);
          L80:
        return;
    }
    
    private static /*syn*/ class_2583 lambda$announce$1(StaffLive$Stream staffLiveStream, class_2583 class_2583) {
            // stack=4 locals=2 len=21
        new net/minecraft/class_2558$class_10608(java/net/URI.create(staffLiveStream.link()));
        new net/minecraft/class_2568$class_10613(net/minecraft/class_2561.method_43470(staffLiveStream.link()));
        return class_2583.method_10977(net/minecraft/class_124.field_1075).method_30938(java/lang/Boolean.valueOf(1)).method_10958(new net/minecraft/class_2558$class_10608(java/net/URI.create(staffLiveStream.link()))).method_10949(new net/minecraft/class_2568$class_10613(net/minecraft/class_2561.method_43470(staffLiveStream.link())));
    }
    
    private static /*syn*/ Thread lambda$onEnable$0(Runnable runnable) {
            // stack=4 locals=2 len=11
        new java/lang/Thread(runnable, 'Sober Staff Live');
        o1 = new java/lang/Thread(runnable, 'Sober Staff Live');
        o1.setDaemon(1);
        return o1;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        dev/sober/modules/StaffLive.LIVE_STATUS = java/util/regex/Pattern.compile('"liveRoom(?:UserInfo)?"\\s*:\\s*\\{.{0,4000}?"status"\\s*:\\s*(\\d)', 32);
        return;
    }
}
