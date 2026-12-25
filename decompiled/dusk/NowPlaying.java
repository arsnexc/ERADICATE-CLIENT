// === dusk/NowPlaying   (dusk/NowPlaying.class)
final class NowPlaying extends java/lang/Object {
    private static final int ART_SIZE;
    private static HttpClient http;
     NowPlaying$Track current;
     NowPlaying$Words words;
     NowPlaying$Art art;
     String status;
     List history;
     boolean lyrics;
     int generation;
     Process process;
     String pending;
     long retry;
    private int coverHash;
    
     void <init>() {
            // stack=2 locals=1 len=12
        super();
        this.status = 'Connecting to Spotify';
        this.history = java/util/List.of();
        this.pending = '';
        return;
    }
    
    static String clean(String s) {
            // stack=3 locals=1 len=6
        return s.replaceAll('[\\p{Cntrl}§]', ' ').strip();
    }
    
    static String enc(String s) {
            // stack=2 locals=1 len=4
        return java/net/URLEncoder.encode(s, java/nio/charset/StandardCharsets.UTF_8);
    }
    
    static NavigableMap parse(String s) {
            // stack=6 locals=12 len=79
        new java/util/TreeMap();
        o1 = new java/util/TreeMap();
        o2 = java/util/regex/Pattern.compile('\\[(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?\\]');
        o3 = s.split('\\R');
        i4 = o3.length;
        i5 = 0;
          L28:
        if (i5 >= i4) goto L160;
        o6 = o3[i5];
        o7 = o2.matcher(o6);
        o8 = dusk/NowPlaying.clean(o7.replaceAll(''));
        o7.reset();
          L67:
        if (o7.find() == 0) goto L154;
        o9 = o7.group(3);
        if (o9 != null) goto L120;
        goto L122;
          L120:
          L122:
        l10 = '' + (long) java/lang/Integer.parseInt([lambda: makeConcatWithConstants(o9)].substring(0, 3));
        o1.put(java/lang/Long.valueOf(l10), o8);
        goto L67;
          L154:
        i5 += 1;
        goto L28;
          L160:
        return o1;
    }
    
    private static synchronized HttpClient http() {
            // stack=3 locals=0 len=12
        if (dusk/NowPlaying.http != null) goto L36;
        dusk/NowPlaying.http = java/net/http/HttpClient.newBuilder().connectTimeout(java/time/Duration.ofSeconds(6)).followRedirects(java/net/http/HttpClient$Redirect.NORMAL).build();
          L36:
        return dusk/NowPlaying.http;
    }
    
    private static JsonElement get(String s) {
            // stack=3 locals=3 len=32
        o1 = java/net/http/HttpRequest.newBuilder(java/net/URI.create(s)).timeout(java/time/Duration.ofSeconds(10)).header('User-Agent', 'SoberClient/1.0 (Minecraft mod; synced lyrics)').header('Accept', 'application/json').GET().build();
        o2 = dusk/NowPlaying.http().send(o1, java/net/http/HttpResponse$BodyHandlers.ofString(java/nio/charset/StandardCharsets.UTF_8));
        if (o2.statusCode() == 200) goto L77;
        goto L89;
          L77:
          L89:
        return com/google/gson/JsonParser.parseString(((java/lang/String) o2.body()));
    }
    
    private static String synced(JsonElement jsonElement) {
            // stack=2 locals=3 len=27
        if (jsonElement == null) goto L50;
        if (jsonElement.isJsonObject() == 0) goto L50;
        o1 = jsonElement.getAsJsonObject().get('syncedLyrics');
        if (o1 == null) goto L50;
        if (o1.isJsonNull() != 0) goto L50;
        o2 = o1.getAsString();
        if (o2.isBlank() == 0) goto L48;
        goto L49;
          L48:
          L49:
        return o2;
          L50:
        return null;
    }
    
    static NavigableMap lookup(NowPlaying$Track nowPlayingTrack) {
            // stack=5 locals=14 len=117
        o1 = [lambda: makeConcatWithConstants(dusk/NowPlaying.enc(nowPlayingTrack.title), dusk/NowPlaying.enc(nowPlayingTrack.artist))];
        o2 = [lambda: makeConcatWithConstants(o1)];
        // lcmp nowPlayingTrack.duration <=> 0L
        if (cmp <= 0) goto L55;
        o2 = [lambda: makeConcatWithConstants(o2, java/lang/Math.round((double) nowPlayingTrack.duration / 1000.0))];
          L55:
        o3 = dusk/NowPlaying.synced(dusk/NowPlaying.get(o2));
        if (o3 != null) goto L245;
        o4 = dusk/NowPlaying.get([lambda: makeConcatWithConstants(o1)]);
        if (o4 == null) goto L245;
        if (o4.isJsonArray() == 0) goto L245;
        l5 = 9223372036854775807;
        o7 = o4.getAsJsonArray();
        o8 = o7.iterator();
          L110:
        if (o8.hasNext() == 0) goto L225;
        o9 = ((com/google/gson/JsonElement) o8.next());
        o10 = dusk/NowPlaying.synced(o9);
        if (o10 == null) goto L222;
        l11 = 0L;
        o13 = o9.getAsJsonObject().get('duration');
        // lcmp nowPlayingTrack.duration <=> 0L
        if (cmp <= 0) goto L207;
        if (o13 == null) goto L207;
        if (o13.isJsonNull() != 0) goto L207;
        l11 = java/lang/Math.abs(java/lang/Math.round(java/lang/Double.parseDouble(o13.getAsString()) * 1000.0) - nowPlayingTrack.duration);
          L207:
        // lcmp l11 <=> l5
        if (cmp >= 0) goto L222;
        l5 = l11;
        o3 = o10;
          L222:
        goto L110;
          L225:
        // lcmp l5 <=> 8000
        if (cmp <= 0) goto L245;
        // lcmp nowPlayingTrack.duration <=> 0L
        if (cmp <= 0) goto L245;
        o3 = null;
          L245:
        if (o3 != null) goto L259;
        new java/util/TreeMap();
        goto L263;
          L259:
          L263:
        return dusk/NowPlaying.parse(o3);
    }
    
    static NowPlaying$Art decodeArt(String s, byte[] byteArr) {
            // stack=11 locals=27 len=265
        new java/io/ByteArrayInputStream(byteArr);
        o2 = javax/imageio/ImageIO.read(new java/io/ByteArrayInputStream(byteArr));
        if (o2 != null) goto L18;
        return null;
          L18:
        i3 = java/lang/Math.min(o2.getWidth(), o2.getHeight());
        i4 = java/lang/Math.max(1, java/lang/Math.min(128, i3));
        new java/awt/image/BufferedImage(i4, i4, 2);
        o5 = new java/awt/image/BufferedImage(i4, i4, 2);
        o6 = o5.createGraphics();
        o6.setRenderingHint(java/awt/RenderingHints.KEY_INTERPOLATION, java/awt/RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        o6.setRenderingHint(java/awt/RenderingHints.KEY_RENDERING, java/awt/RenderingHints.VALUE_RENDER_QUALITY);
        i7 = o2.getWidth() - i3 / 2;
        i8 = o2.getHeight() - i3 / 2;
        o6.drawImage(o2, 0, 0, i4, i4, i7, i8, i7 + i3, i8 + i3, null);
        o6.dispose();
        goto L150;
        o9 = <stack-empty>;
        o6.dispose();
        throw o9;
          L150:
        i7 = new prim array;
        i8 = 0.0;
        d10 = 0.0;
        d12 = 0.0;
        d14 = 0.0;
        i16 = 0;
          L176:
        if (i16 >= i4) goto L395;
        i17 = 0;
          L186:
        if (i17 >= i4) goto L389;
        i18 = o5.getRGB(i17, i16);
        i19 = i16 * i4 + i17 * 4;
        i20 = i18 >> 16 & 255;
        i21 = i18 >> 8 & 255;
        i22 = i18 & 255;
        i7[i19] = (byte) i20;
        i7[i19 + 1] = (byte) i21;
        i7[i19 + 2] = (byte) i22;
        i7[i19 + 3] = 1;
        i23 = java/lang/Math.max(i20, java/lang/Math.max(i21, i22));
        i24 = java/lang/Math.min(i20, java/lang/Math.min(i21, i22));
        if (i23 != 0) goto L322;
        goto L332;
          L322:
          L332:
        d25 = 0.0 + (double) i23 - i24 / (double) i23 * (double) i23 / 255.0;
        i8 = i8 + d25;
        d10 = d10 + (double) i20 * d25;
        d12 = d12 + (double) i21 * d25;
        d14 = d14 + (double) i22 * d25;
        i17 += 1;
        goto L186;
          L389:
        i16 += 1;
        goto L176;
          L395:
        i16 = java/awt/Color.RGBtoHSB((int) d10 / i8, (int) d12 / i8, (int) d14 / i8, null);
        i17 = java/awt/Color.HSBtoRGB(i16[0], java/lang/Math.min(0.7799999713897705, java/lang/Math.max(i16[1], 0.3499999940395355)), java/lang/Math.max(0.8199999928474426, i16[2])) & 16777215;
        new dusk/NowPlaying$Art(s, i4, i7, i17, java/util/Arrays.hashCode(byteArr));
        return new dusk/NowPlaying$Art(s, i4, i7, i17, java/util/Arrays.hashCode(byteArr));
        o2 = 0.05;
        return null;
    }
    
    synchronized void stop() {
            // stack=3 locals=1 len=34
        this.generation = this.generation + 1;
        this.pending = '';
        if (this.process == null) goto L30;
        this.process.destroy();
          L30:
        this.process = null;
        this.current = null;
        this.words = null;
        this.art = null;
        this.coverHash = 0;
        this.history = java/util/List.of();
        return;
    }
    
     void start() {
            // stack=3 locals=2 len=18
        this.stop();
        i1 = this.generation;
        this.status = 'Connecting to Spotify';
        java/lang/Thread.ofPlatform().daemon().name('Sober media').start([lambda: run(this, i1)]);
        return;
    }
    
     void accept(int int, String s) {
            // stack=11 locals=12 len=301
        o3 = com/google/gson/JsonParser.parseString(s);
        o4 = null;
        o5 = this;
        synchronized (this) { /* ... */ }
        if (int == this.generation) goto L25;
        return;
          L25:
        if (o3.isJsonNull() != 0) goto L499;
        if (o3.getAsJsonObject().has('title') == 0) goto L499;
        o6 = o3.getAsJsonObject();
        if (o6.get('title').isJsonNull() == 0) goto L70;
        goto L84;
          L70:
          L84:
        o7 = dusk/NowPlaying.clean(o6.get('title').getAsString());
        if (o7.isBlank() == 0) goto L109;
        this.current = null;
        this.status = 'Play a song in Spotify';
        goto L496;
          L109:
        if (o6.get('artist').isJsonNull() == 0) goto L134;
        goto L148;
          L134:
          L148:
        o7 = new dusk/NowPlaying$Track('', dusk/NowPlaying.clean(o6.get('artist').getAsString()), o6.get('pos').getAsLong(), o6.get('duration').getAsLong(), o6.get('playing').getAsBoolean(), java/lang/System.nanoTime());
        o8 = new dusk/NowPlaying$Track{};
        if (this.current == null) goto L286;
        if (this.current.key().equals(o8.key()) != 0) goto L286;
        new java/util/ArrayList(this.history);
        o9 = new java/util/ArrayList(this.history);
        o9.remove(this.current.key());
        o9.remove(o8.key());
        o9.add(0, this.current.key());
        this.history = java/util/List.copyOf(o9.subList(0, java/lang/Math.min(3, o9.size())));
          L286:
        if (this.art == null) goto L332;
        if (this.art.key().equals(o8.key()) != 0) goto L332;
        if (o6.has('cover') != 0) goto L332;
        this.art = null;
        this.coverHash = 0;
          L332:
        this.current = o8;
        if (o6.has('cover') == 0) goto L376;
        if (o6.get('cover').isJsonNull() != 0) goto L376;
        o4 = o6.get('cover').getAsString();
          L376:
        if (this.lyrics == 0) goto L496;
        if (o8.artist.isBlank() != 0) goto L496;
        if (this.words == null) goto L419;
        if (this.words.key.equals(o8.key()) != 0) goto L496;
          L419:
        if (this.pending.equals(o8.key()) == 0) goto L445;
        // lcmp java/lang/System.nanoTime() <=> this.retry
        if (cmp < 0) goto L496;
          L445:
        this.pending = o8.key();
        this.retry = java/lang/System.nanoTime() + 60000000000;
        java/lang/Thread.ofPlatform().daemon().name('Sober lyrics').start([lambda: run(this, int, o8)]);
          L496:
        goto L524;
          L499:
        if (o3.isJsonNull() == 0) goto L513;
        goto L516;
          L513:
          L516:
        'Waiting for playback'.status = 'Open Spotify for Windows';
        this.current = null;
          L524:
        goto L538;
        o10 = o5;
        throw o10;
          L538:
        if (o4 == null) goto L700;
        if (o4.isEmpty() != 0) goto L700;
        o5 = java/util/Base64.getDecoder().decode(o4);
        goto L567;
        o6 = o5;
        return;
          L567:
        o6 = this.current;
        o7 = java/util/Arrays.hashCode(o5);
        if (o6 == null) goto L700;
        if (o7 != this.coverHash) goto L619;
        if (this.art == null) goto L619;
        if (this.art.key().equals(o6.key()) != 0) goto L700;
          L619:
        o8 = dusk/NowPlaying.decodeArt(o6.key(), o5);
        o9 = this;
        synchronized (this) { /* ... */ }
        if (int != this.generation) goto L686;
        if (o8 == null) goto L686;
        if (this.current == null) goto L686;
        if (this.current.key().equals(o8.key()) == 0) goto L686;
        this.art = o8;
        this.coverHash = o7;
          L686:
        goto L700;
        o11 = o9;
        throw o11;
          L700:
        return;
    }
    
    private /*syn*/ void lambda$accept$1(int int, NowPlaying$Track nowPlayingTrack) {
            // stack=5 locals=4 len=39
        if (int != this.generation) goto L15;
        if (this.lyrics != 0) goto L16;
          L15:
        return;
          L16:
        o3 = dusk/NowPlaying.lookup(nowPlayingTrack);
        if (int != this.generation) goto L76;
        if (this.lyrics == 0) goto L76;
        if (this.current == null) goto L76;
        if (this.current.key().equals(nowPlayingTrack.key()) == 0) goto L76;
        new dusk/NowPlaying$Words(nowPlayingTrack.key(), o3);
        this.words = new dusk/NowPlaying$Words(nowPlayingTrack.key(), o3);
          L76:
        goto L80;
        o3 = <stack-empty>;
          L80:
        return;
    }
    
    private /*syn*/ void lambda$start$0(int int) {
            // stack=6 locals=11 len=166
          L0:
        if (this.generation != int) goto L341;
        o2 = class dusk/NowPlaying.getResourceAsStream('/dusk/Media.ps1');
        new java/lang/String(o2.readAllBytes(), java/nio/charset/StandardCharsets.UTF_8);
        o3 = new java/lang/String(o2.readAllBytes(), java/nio/charset/StandardCharsets.UTF_8).replace('PARENTID', [lambda: makeConcatWithConstants(java/lang/ProcessHandle.current().pid())]);
        o4 = [lambda: makeConcatWithConstants(java/lang/System.getenv('SystemRoot'))];
        /* new java/lang/String[] */
        new array[0] = o4;
        new array[1] = '-NoLogo';
        new array[2] = '-NoProfile';
        new array[3] = '-NonInteractive';
        new array[4] = '-Command';
        new array[5] = o3;
        6 = new java/lang/ProcessBuilder(new array);
        o5 = java/lang/ProcessBuilder.redirectError(java/lang/ProcessBuilder$Redirect.DISCARD).start();
        o6 = this;
        synchronized (this) { /* ... */ }
        if (int == this.generation) goto L150;
        o5.destroy();
        if (o2 == null) goto L149;
        o2.close();
          L149:
        return;
          L150:
        this.process = o5;
        goto L170;
        o7 = o6;
        throw o7;
          L170:
        o7 = o5.inputReader(java/nio/charset/StandardCharsets.UTF_8);
          L180:
        if (int != this.generation) goto L214;
        o6 = o7.readLine();
        if (o7.readLine() == null) goto L214;
        this.accept(int, o6);
        goto L180;
        o8 = o6;
        goto L180;
          L214:
        if (o7 == null) goto L254;
        o7.close();
        goto L254;
        o8 = o6;
        if (o7 == null) goto L251;
        o7.close();
        goto L251;
        o9 = java/lang/ProcessBuilder.redirectError(java/lang/ProcessBuilder$Redirect.DISCARD);
        o8.addSuppressed(o9);
          L251:
        throw o8;
          L254:
        o5.destroy();
        goto L272;
        o10 = <stack-empty>;
        o5.destroy();
        throw o10;
          L272:
        if (o2 == null) goto L305;
        o2.close();
        goto L305;
        o3 = <stack-empty>;
        if (o2 == null) goto L303;
        o2.close();
        goto L303;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L303:
        throw o3;
          L305:
        goto L309;
        o2 = <stack-empty>;
          L309:
        if (int == this.generation) goto L318;
        return;
          L318:
        this.current = null;
        this.status = 'Media session unavailable';
        java/lang/Thread.sleep(15000);
        goto L0;
        o2 = <stack-empty>;
        return;
          L341:
        return;
    }
}
