// === dev/sober/music/SpotifyLink   (dev/sober/music/SpotifyLink.class)
final class SpotifyLink extends java/lang/Object {
    static boolean connected;
    static String status;
    static String title;
    static String artist;
    static String album;
    static long durationMs;
    static boolean playing;
    static Boolean shuffle;
    static int repeat;
    static boolean canShuffle;
    static boolean canRepeat;
    static float volume;
    static byte[] cover;
    static int coverVersion;
    private static long positionMs;
    private static long stamp;
    private static long localUntil;
    private static Writer commands;
    private static boolean started;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean supported() {
            // stack=2 locals=0 len=8
        return java/lang/System.getProperty('os.name', '').toLowerCase(java/util/Locale.ROOT).contains('win');
    }
    
    static synchronized void start() {
            // stack=4 locals=1 len=22
        if (dev/sober/music/SpotifyLink.started == 0) goto L7;
        return;
          L7:
        dev/sober/music/SpotifyLink.started = 1;
        if (dev/sober/music/SpotifyLink.supported() != 0) goto L23;
        dev/sober/music/SpotifyLink.status = 'Spotify linking needs Windows';
        return;
          L23:
        new java/lang/Thread([lambda: run()], 'Sober Spotify link');
        o0 = new java/lang/Thread([lambda: run()], 'Sober Spotify link');
        o0.setDaemon(1);
        o0.start();
        return;
    }
    
    private static void loop() {
            // stack=6 locals=7 len=129
          L0:
        o0 = null;
        o1 = dev/sober/music/SpotifyLink.writeScript();
        o2 = [lambda: makeConcatWithConstants(((java/lang/String) java/lang/System.getenv().getOrDefault('SystemRoot', 'C:\\Windows')))];
        /* new java/lang/String[] */
        new array[0] = o2;
        new array[1] = '-NoLogo';
        new array[2] = '-NoProfile';
        new array[3] = '-NonInteractive';
        new array[4] = '-ExecutionPolicy';
        new array[5] = 'Bypass';
        new array[6] = '-File';
        new array[7] = o1.toString();
        8 = new java/lang/ProcessBuilder(new array);
        o0 = java/lang/ProcessBuilder.redirectError(java/lang/ProcessBuilder$Redirect.DISCARD).start();
        new java/io/OutputStreamWriter(o0.getOutputStream(), java/nio/charset/StandardCharsets.UTF_8);
        dev/sober/music/SpotifyLink.commands = new java/io/OutputStreamWriter(o0.getOutputStream(), java/nio/charset/StandardCharsets.UTF_8);
        dev/sober/music/SpotifyLink.status = 'Connecting to Spotify';
        o3 = o0.inputReader(java/nio/charset/StandardCharsets.UTF_8);
          L124:
        o4 = o3.readLine();
        if (o3.readLine() == null) goto L142;
        dev/sober/music/SpotifyLink.accept(o4);
        goto L124;
          L142:
        if (o3 == null) goto L178;
        o3.close();
        goto L178;
        o4 = java/lang/ProcessBuilder.redirectError(java/lang/ProcessBuilder$Redirect.DISCARD);
        if (o3 == null) goto L175;
        o3.close();
        goto L175;
        o5 = <stack-empty>;
        o4.addSuppressed(o5);
          L175:
        throw o4;
          L178:
        dev/sober/music/SpotifyLink.commands = null;
        dev/sober/music/SpotifyLink.connected = 0;
        if (o0 == null) goto L243;
        o0.destroy();
        goto L243;
        o1 = <stack-empty>;
        dev/sober/music/SpotifyLink.status = 'Spotify link unavailable';
        dev/sober/music/SpotifyLink.commands = null;
        dev/sober/music/SpotifyLink.connected = 0;
        if (o0 == null) goto L243;
        o0.destroy();
        goto L243;
        o6 = <stack-empty>;
        dev/sober/music/SpotifyLink.commands = null;
        dev/sober/music/SpotifyLink.connected = 0;
        if (o0 == null) goto L240;
        o0.destroy();
          L240:
        throw o6;
          L243:
        java/lang/Thread.sleep(4000);
        goto L254;
        o1 = <stack-empty>;
        return;
          L254:
        goto L0;
    }
    
    private static Path writeScript() {
            // stack=5 locals=4 len=89
        o1 = class dev/sober/music/SpotifyLink.getResourceAsStream('/dusk/SoberSpotify.ps1');
        if (o1 != null) goto L22;
        new java/lang/IllegalStateException('missing helper');
        throw new java/lang/IllegalStateException('missing helper');
          L22:
        new java/lang/String(o1.readAllBytes(), java/nio/charset/StandardCharsets.UTF_8);
        o0 = new java/lang/String(o1.readAllBytes(), java/nio/charset/StandardCharsets.UTF_8);
        if (o1 == null) goto L68;
        o1.close();
        goto L68;
        o2 = <stack-empty>;
        if (o1 == null) goto L66;
        o1.close();
        goto L66;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L66:
        throw o2;
          L68:
        o0 = o0.replace('PARENTID', java/lang/Long.toString(java/lang/ProcessHandle.current().pid()));
        /* new java/lang/String[] */
        new array[0] = 'sober-spotify.ps1';
        o1 = java/nio/file/Path.of(1, new array);
        o2 = o0.getBytes(java/nio/charset/StandardCharsets.UTF_8);
        o3 = new prim array;
        o3[0] = -17;
        o3[1] = -69;
        o3[2] = -65;
        java/lang/System.arraycopy(o2, 0, o3, 3, o2.length);
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.write(o3, 0, new array);
        return o1;
    }
    
    private static void accept(String s) {
            // stack=4 locals=8 len=188
        o2 = com/google/gson/JsonParser.parseString(s);
        if (o2.isJsonObject() != 0) goto L13;
        return;
          L13:
        o1 = o2.getAsJsonObject();
        goto L23;
        o2 = <stack-empty>;
        return;
          L23:
        if (o1.has('error') == 0) goto L34;
        return;
          L34:
        if (o1.has('none') == 0) goto L59;
        dev/sober/music/SpotifyLink.connected = 0;
        dev/sober/music/SpotifyLink.playing = 0;
        dev/sober/music/SpotifyLink.status = 'Play a song in Spotify';
        return;
          L59:
        dev/sober/music/SpotifyLink.connected = 1;
        dev/sober/music/SpotifyLink.status = '';
        if (o1.has('duration') == 0) goto L91;
        goto L92;
          L91:
          L92:
        dev/sober/music/SpotifyLink.durationMs = 0L;
        o2 = dev/sober/music/SpotifyLink.str(o1, 'title');
        o3 = dev/sober/music/SpotifyLink.str(o1, 'artist');
        if (o2.equals(dev/sober/music/SpotifyLink.title) == 0) goto L131;
        if (o3.equals(dev/sober/music/SpotifyLink.artist) != 0) goto L149;
          L131:
        dev/sober/music/SpotifyLink.title = o2;
        dev/sober/music/SpotifyLink.artist = o3;
        dev/sober/music/SpotifyLink.album = dev/sober/music/SpotifyLink.str(o1, 'album');
          L149:
        if (o1.has('playing') == 0) goto L176;
        if (o1.get('playing').getAsBoolean() == 0) goto L176;
        goto L177;
          L176:
          L177:
        i4 = 0;
        l5 = java/lang/System.nanoTime();
        // lcmp l5 <=> dev/sober/music/SpotifyLink.localUntil
        if (cmp <= 0) goto L230;
        dev/sober/music/SpotifyLink.playing = i4;
        if (o1.has('pos') == 0) goto L221;
        goto L222;
          L221:
          L222:
        dev/sober/music/SpotifyLink.positionMs = 0L;
        dev/sober/music/SpotifyLink.stamp = l5;
          L230:
        if (o1.has('shuffle') == 0) goto L256;
        goto L257;
          L256:
          L257:
        dev/sober/music/SpotifyLink.shuffle = null;
        if (o1.has('repeat') == 0) goto L283;
        goto L284;
          L283:
          L284:
        dev/sober/music/SpotifyLink.repeat = 1;
        if (o1.has('canShuffle') == 0) goto L310;
        if (o1.get('canShuffle').getAsBoolean() == 0) goto L314;
          L310:
        goto L315;
          L314:
          L315:
        dev/sober/music/SpotifyLink.canShuffle = 0;
        if (o1.has('canRepeat') == 0) goto L341;
        if (o1.get('canRepeat').getAsBoolean() == 0) goto L345;
          L341:
        goto L346;
          L345:
          L346:
        dev/sober/music/SpotifyLink.canRepeat = 0;
        if (o1.has('volume') == 0) goto L382;
        // lcmp l5 <=> dev/sober/music/SpotifyLink.localUntil
        if (cmp <= 0) goto L382;
        dev/sober/music/SpotifyLink.volume = (float) o1.get('volume').getAsDouble();
          L382:
        if (o1.has('cover') == 0) goto L434;
        o7 = java/util/Base64.getDecoder().decode(o1.get('cover').getAsString());
        if (o7.length <= 0) goto L429;
        dev/sober/music/SpotifyLink.cover = o7;
        dev/sober/music/SpotifyLink.coverVersion = dev/sober/music/SpotifyLink.coverVersion + 1;
          L429:
        goto L434;
        o7 = 1;
          L434:
        return;
    }
    
    private static String str(JsonObject jsonObject, String s) {
            // stack=2 locals=2 len=16
        if (jsonObject.has(s) == 0) goto L30;
        if (jsonObject.get(s).isJsonNull() != 0) goto L30;
        goto L32;
          L30:
          L32:
        return '';
    }
    
    static long position() {
            // stack=6 locals=2 len=26
        l0 = dev/sober/music/SpotifyLink.positionMs;
        if (dev/sober/music/SpotifyLink.playing == 0) goto L24;
        l0 = l0 + java/lang/System.nanoTime() - dev/sober/music/SpotifyLink.stamp / 1000000;
          L24:
        // lcmp dev/sober/music/SpotifyLink.durationMs <=> 0L
        if (cmp <= 0) goto L46;
        goto L51;
          L46:
          L51:
        return java/lang/Math.max(0L, l0);
    }
    
    private static void send(String s) {
            // stack=2 locals=3 len=14
        o1 = dev/sober/music/SpotifyLink.commands;
        if (o1 != null) goto L9;
        return;
          L9:
        o1.write([lambda: makeConcatWithConstants(s)]);
        o1.flush();
        goto L27;
        o2 = <stack-empty>;
          L27:
        return;
    }
    
    static void togglePlay() {
            // stack=4 locals=0 len=17
        dev/sober/music/SpotifyLink.positionMs = dev/sober/music/SpotifyLink.position();
        dev/sober/music/SpotifyLink.stamp = java/lang/System.nanoTime();
        if (dev/sober/music/SpotifyLink.playing != 0) goto L22;
        goto L23;
          L22:
          L23:
        dev/sober/music/SpotifyLink.playing = 0;
        dev/sober/music/SpotifyLink.localUntil = java/lang/System.nanoTime() + 1200000000;
        dev/sober/music/SpotifyLink.send('toggle');
        return;
    }
    
    static void next() {
            // stack=1 locals=0 len=3
        dev/sober/music/SpotifyLink.send('next');
        return;
    }
    
    static void previous() {
            // stack=1 locals=0 len=3
        dev/sober/music/SpotifyLink.send('prev');
        return;
    }
    
    static void toggleShuffle() {
            // stack=1 locals=1 len=16
        if (dev/sober/music/SpotifyLink.shuffle == null) goto L15;
        if (dev/sober/music/SpotifyLink.shuffle.booleanValue() != 0) goto L19;
          L15:
        goto L20;
          L19:
          L20:
        i0 = 0;
        dev/sober/music/SpotifyLink.shuffle = java/lang/Boolean.valueOf(i0);
        dev/sober/music/SpotifyLink.send([lambda: makeConcatWithConstants(i0)]);
        return;
    }
    
    static void cycleRepeat() {
            // stack=1 locals=1 len=14
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L37;
        goto L37;
          L36:
          L37:
        i0 = 2;
        dev/sober/music/SpotifyLink.repeat = i0;
        dev/sober/music/SpotifyLink.send([lambda: makeConcatWithConstants(i0)]);
        return;
    }
    
    static void seek(long long) {
            // stack=4 locals=2 len=14
        dev/sober/music/SpotifyLink.positionMs = java/lang/Math.max(0L, long);
        dev/sober/music/SpotifyLink.stamp = java/lang/System.nanoTime();
        dev/sober/music/SpotifyLink.localUntil = java/lang/System.nanoTime() + 1200000000;
        dev/sober/music/SpotifyLink.send([lambda: makeConcatWithConstants(dev/sober/music/SpotifyLink.positionMs)]);
        return;
    }
    
    static void setVolume(float float) {
            // stack=6 locals=1 len=22
        dev/sober/music/SpotifyLink.volume = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        dev/sober/music/SpotifyLink.localUntil = java/lang/System.nanoTime() + 800000000;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Float.valueOf(dev/sober/music/SpotifyLink.volume);
        dev/sober/music/SpotifyLink.send(java/lang/String.format('volume %.3f', 1, new array));
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=17
        dev/sober/music/SpotifyLink.status = 'Open Spotify';
        dev/sober/music/SpotifyLink.title = '';
        dev/sober/music/SpotifyLink.artist = '';
        dev/sober/music/SpotifyLink.album = '';
        dev/sober/music/SpotifyLink.repeat = 1;
        dev/sober/music/SpotifyLink.canShuffle = 1;
        dev/sober/music/SpotifyLink.canRepeat = 1;
        dev/sober/music/SpotifyLink.volume = -1.0;
        return;
    }
}
