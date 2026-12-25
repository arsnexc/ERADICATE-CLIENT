// === dev/sober/gui/ScSpotifyCard   (dev/sober/gui/ScSpotifyCard.class)
final class ScSpotifyCard extends java/lang/Object {
    static final String SANS;
    static final String SANS_LIGHT;
    static final String MONO;
    static final String SKY;
    static final int W;
    private static final int ART;
    private static final float[][] BUTTONS;
    private static final float[] VOLUME;
    private static final float[] PROGRESS;
    private static boolean volumeShown;
    private static boolean buttonsShown;
    private static boolean progressShown;
    private static CardTexture art;
    private static int artVersion;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static ScSpotifyCard$Layout layout(ScSpotify scSpotify) {
            // stack=8 locals=5 len=54
        f1 = 39.0;
        f2 = -1.0;
        f3 = -1.0;
        f4 = -1.0;
        if (((java/lang/Boolean) scSpotify.progress.get()).booleanValue() == 0) goto L39;
        f3 = f1 + 6.0;
        f1 = f1 + 10.0;
          L39:
        if (((java/lang/Boolean) scSpotify.buttons.get()).booleanValue() != 0) goto L71;
        if (((java/lang/Boolean) scSpotify.volumeBar.get()).booleanValue() == 0) goto L82;
          L71:
        f4 = f1 + 10.0;
        f1 = f1 + 19.0;
          L82:
        new dev/sober/gui/ScSpotifyCard$Layout(f2, f3, f4, java/lang/Math.max(46.0, f1 + 6.0));
        return new dev/sober/gui/ScSpotifyCard$Layout(f2, f3, f4, java/lang/Math.max(46.0, f1 + 6.0));
    }
    
    static float height(ScSpotify scSpotify) {
            // stack=1 locals=1 len=4
        return dev/sober/gui/ScSpotifyCard.layout(scSpotify).height();
    }
    
    static void draw(class_332 class_332, ScSpotify scSpotify, int int, int int2, float float) {
            // stack=8 locals=30 len=718
        o5 = dev/sober/gui/ScSpotifyCard.layout(scSpotify);
        i6 = dev/sober/music/SpotifyLink.connected;
        i7 = dev/sober/gui/ScSpotifyCard.color(scSpotify.accentColor);
        i8 = dev/sober/gui/ScSpotifyCard.color(scSpotify.iconColor);
        i9 = dev/sober/gui/ScSpotifyCard.color(scSpotify.artistColor);
        if (((java/lang/Boolean) scSpotify.mcFont.get()).booleanValue() == 0) goto L59;
        goto L61;
          L59:
          L61:
        o10 = 'geist-semibold.ttf';
        if (((java/lang/Boolean) scSpotify.mcFont.get()).booleanValue() == 0) goto L84;
        goto L86;
          L84:
          L86:
        o11 = 'geist-medium.ttf';
        if (((java/lang/Boolean) scSpotify.mcFont.get()).booleanValue() == 0) goto L109;
        goto L111;
          L109:
          L111:
        o12 = 'robotomono-medium.ttf';
        i13 = dev/sober/gui/ScSpotifyCard.color(scSpotify.tintColor);
        if (i13 >>> 24 <= 0) goto L142;
        dev/sober/gui/Smooth.rect(class_332, 0, 0, int, int2, 10, i13);
          L142:
        f14 = 9.0;
        if (((java/lang/Boolean) scSpotify.albumArt.get()).booleanValue() == 0) goto L255;
        dev/sober/gui/ScSpotifyCard.refreshArt();
        if (dev/sober/gui/ScSpotifyCard.art == null) goto L226;
        if (i6 == 0) goto L226;
        new dev/sober/gui/BrandTextures$Sprite(dev/sober/gui/ScSpotifyCard.art.id(), 128, 128);
        dev/sober/gui/SoberScreen.image(class_332, new dev/sober/gui/BrandTextures$Sprite(dev/sober/gui/ScSpotifyCard.art.id(), 128, 128), 7.0, 7.0, 32.0, 32.0, 1);
        dev/sober/gui/Smooth.outline(class_332, 7, 7, 32, 32, 4, 822083583);
        goto L251;
          L226:
        dev/sober/gui/Smooth.rect(class_332, 7, 7, 32, 32, 5, 956301311);
        dev/sober/gui/ScSpotifyCard.note(class_332, 23.0, 23.0, -1325400065);
          L251:
        f14 = 47.0;
          L255:
        if (i6 == 0) goto L266;
        goto L268;
          L266:
          L268:
        o15 = 'Spotify';
        if (i6 == 0) goto L281;
        goto L284;
          L281:
          L284:
        o16 = dev/sober/music/SpotifyLink.status;
        if (((java/lang/Boolean) scSpotify.bars.get()).booleanValue() == 0) goto L312;
        goto L314;
          L312:
          L314:
        f17 = 22 - (float) 9;
        dev/sober/gui/ScWidgets.shadowed(class_332, dev/sober/gui/ScSpotifyCard.fit(o15, o10, 8.0, f17), o10, f14, 17.0, 8.0, 0.0f, dev/sober/gui/ScSpotifyCard.color(scSpotify.titleColor));
        dev/sober/gui/ScWidgets.shadowed(class_332, dev/sober/gui/ScSpotifyCard.fit(o16, o11, 6.800000190734863, f17), o11, f14, 28.5, 6.800000190734863, 0.0f, i9);
        if (((java/lang/Boolean) scSpotify.bars.get()).booleanValue() == 0) goto L420;
        if (i6 == 0) goto L416;
        if (dev/sober/music/SpotifyLink.playing == 0) goto L416;
        goto L417;
          L416:
          L417:
        dev/sober/gui/ScSpotifyCard.bars((float) int - 17, 9.0, i7, 1, 0);
          L420:
        if (Float.compare(o5.progressY(), 0.0f) <= 0) goto L434;
        goto L435;
          L434:
          L435:
        dev/sober/gui/ScSpotifyCard.progressShown = 0;
        if (dev/sober/gui/ScSpotifyCard.progressShown == 0) goto L703;
        l18 = dev/sober/music/SpotifyLink.position();
        l20 = dev/sober/music/SpotifyLink.durationMs;
        f22 = o5.progressY();
        o23 = dev/sober/gui/ScSpotifyCard.time(l18);
        o24 = dev/sober/gui/ScSpotifyCard.time(l20);
        f25 = java/lang/Math.max(dev/sober/gui/ScWidgets.width(o23, o12, 5.599999904632568, 0.0f), dev/sober/gui/ScWidgets.width('0:00', o12, 5.599999904632568, 0.0f));
        f26 = dev/sober/gui/ScWidgets.width(o24, o12, 5.599999904632568, 0.0f);
        dev/sober/gui/ScWidgets.text(class_332, o23, o12, 9.0, f22 + 2.200000047683716, 5.599999904632568, 0.0f, i9);
        dev/sober/gui/ScWidgets.text(class_332, o24, o12, (float) int - 9 - f26, f22 + 2.200000047683716, 5.599999904632568, 0.0f, i9);
        f27 = 9.0 + f25 + 5.0;
        f28 = (float) int - 9 - f26 - 5.0 - f27;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f27), java/lang/Math.round(f22 - 1.0f), java/lang/Math.round(f28), 2, 1, 1090519039);
        // lcmp l20 <=> 0L
        if (cmp <= 0) goto L630;
        goto L631;
          L630:
          L631:
        f29 = 0.0f;
        if (Float.compare(f29, 0.0f) <= 0) goto L672;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f27), java/lang/Math.round(f22 - 1.0f), java/lang/Math.max(2, java/lang/Math.round(f28 * f29)), 2, 1, i7);
          L672:
        dev/sober/gui/ScSpotifyCard.PROGRESS[0] = f27;
        dev/sober/gui/ScSpotifyCard.PROGRESS[1] = f22 - 4.0;
        dev/sober/gui/ScSpotifyCard.PROGRESS[2] = f28;
        dev/sober/gui/ScSpotifyCard.PROGRESS[3] = 8.0;
          L703:
        if (((java/lang/Boolean) scSpotify.buttons.get()).booleanValue() == 0) goto L733;
        if (Float.compare(o5.controlsY(), 0.0f) <= 0) goto L733;
        goto L734;
          L733:
          L734:
        dev/sober/gui/ScSpotifyCard.buttonsShown = 0;
        if (((java/lang/Boolean) scSpotify.volumeBar.get()).booleanValue() == 0) goto L767;
        if (Float.compare(o5.controlsY(), 0.0f) <= 0) goto L767;
        goto L768;
          L767:
          L768:
        dev/sober/gui/ScSpotifyCard.volumeShown = 0;
        l18 = o5.controlsY();
        if (dev/sober/gui/ScSpotifyCard.buttonsShown == 0) goto L1178;
        if (dev/sober/gui/ScSpotifyCard.volumeShown == 0) goto L795;
        goto L796;
          L795:
          L796:
        f19 = 0.0f;
        l20 = 14.0;
        f21 = (float) int - 12 - f19;
        f22 = f21 - l20 / 4.0;
        o23 = new prim array;
        o24 = 0;
          L830:
        if (o24 >= 5) goto L856;
        o23[o24] = l20 + f22 * (float) o24;
        o24 += 1;
        goto L830;
          L856:
        o24 = dev/sober/music/SpotifyLink.shuffle;
        if (o24 == null) goto L886;
        if (o24.booleanValue() == 0) goto L886;
        goto L894;
          L886:
          L894:
        dev/sober/gui/ScSpotifyCard.shuffleIcon(o23[0], l18, i7, dev/sober/gui/ScSpotifyCard.dim(i8, dev/sober/music/SpotifyLink.canShuffle));
        dev/sober/gui/ScSpotifyCard.skipIcon(class_332, o23[1], l18, 0, i8);
        dev/sober/gui/Smooth.circle(class_332, java/lang/Math.round(o23[2]), java/lang/Math.round(l18), 8, i7);
        if (i6 == 0) goto L999;
        if (dev/sober/music/SpotifyLink.playing == 0) goto L999;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(o23[2] - 3.0), java/lang/Math.round(l18 - 3.5), 2, 7, 0, 1);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(o23[2] + 1.0f), java/lang/Math.round(l18 - 3.5), 2, 7, 0, 1);
        goto L1035;
          L999:
        dev/sober/gui/ScSpotifyCard.tri(class_332, o23[2] - 2.0f, l18 - 4.0, o23[2] - 2.0f, l18 + 4.0, o23[2] + 4.0, l18, 1);
          L1035:
        dev/sober/gui/ScSpotifyCard.skipIcon(class_332, o23[3], l18, 1, i8);
        f25 = dev/sober/music/SpotifyLink.repeat;
        if (f25 <= 0) goto L1070;
        goto L1078;
          L1070:
          L1078:
        if (f25 != 1) goto L1088;
        goto L1089;
          L1088:
          L1089:
        dev/sober/gui/ScSpotifyCard.repeatIcon(l18, i7, dev/sober/gui/ScSpotifyCard.dim(i8, dev/sober/music/SpotifyLink.canRepeat), 1, 0);
        f26 = 0;
          L1095:
        if (f26 >= 5) goto L1175;
        if (f26 != 2) goto L1112;
        goto L1114;
          L1112:
          L1114:
        f27 = 7.0;
        dev/sober/gui/ScSpotifyCard.BUTTONS[f26][0] = o23[f26] - f27;
        dev/sober/gui/ScSpotifyCard.BUTTONS[f26][1] = l18 - f27;
        dev/sober/gui/ScSpotifyCard.BUTTONS[f26][2] = f27 * 2.0f;
        dev/sober/gui/ScSpotifyCard.BUTTONS[f26][3] = f27 * 2.0f;
        f26 += 1;
        goto L1095;
          L1175:
        goto L1216;
          L1178:
        f19 = dev/sober/gui/ScSpotifyCard.BUTTONS;
        l20 = f19.length;
        f21 = 0;
          L1191:
        if (f21 >= l20) goto L1216;
        f22 = f19[f21];
        f22[2] = 0.0f;
        f21 += 1;
        goto L1191;
          L1216:
        if (dev/sober/gui/ScSpotifyCard.volumeShown == 0) goto L1408;
        if (dev/sober/gui/ScSpotifyCard.buttonsShown == 0) goto L1233;
        goto L1238;
          L1233:
          L1238:
        f19 = (float) int - 18;
        l20 = (float) int - 9 - f19;
        dev/sober/gui/ScSpotifyCard.speaker(class_332, l20 + 3.0, l18, i8);
        f21 = l20 + 11.0;
        f22 = f19 - 11.0;
        o23 = dev/sober/music/SpotifyLink.volume;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f21), java/lang/Math.round(l18 - 1.0f), java/lang/Math.round(f22), 2, 1, 1090519039);
        if (Float.compare(o23, 0.0f) < 0) goto L1371;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(f21), java/lang/Math.round(l18 - 1.0f), java/lang/Math.max(2, java/lang/Math.round(f22 * o23)), 2, 1, i8);
        dev/sober/gui/Smooth.circle(class_332, java/lang/Math.round(f21 + f22 * o23), java/lang/Math.round(l18), 2, i8);
          L1371:
        dev/sober/gui/ScSpotifyCard.VOLUME[0] = f21 - 2.0f;
        dev/sober/gui/ScSpotifyCard.VOLUME[1] = l18 - 6.0;
        dev/sober/gui/ScSpotifyCard.VOLUME[2] = f22 + 4.0;
        dev/sober/gui/ScSpotifyCard.VOLUME[3] = 12.0;
          L1408:
        return;
    }
    
    static boolean click(ScSpotify scSpotify, float float, float float2) {
            // stack=5 locals=4 len=98
        if (dev/sober/gui/ScSpotifyCard.buttonsShown == 0) goto L96;
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.BUTTONS[0], float, float2) == 0) goto L24;
        dev/sober/music/SpotifyLink.toggleShuffle();
        return 1;
          L24:
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.BUTTONS[1], float, float2) == 0) goto L42;
        dev/sober/music/SpotifyLink.previous();
        return 1;
          L42:
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.BUTTONS[2], float, float2) == 0) goto L60;
        dev/sober/music/SpotifyLink.togglePlay();
        return 1;
          L60:
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.BUTTONS[3], float, float2) == 0) goto L78;
        dev/sober/music/SpotifyLink.next();
        return 1;
          L78:
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.BUTTONS[4], float, float2) == 0) goto L96;
        dev/sober/music/SpotifyLink.cycleRepeat();
        return 1;
          L96:
        if (dev/sober/gui/ScSpotifyCard.volumeShown == 0) goto L119;
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.VOLUME, float, float2) == 0) goto L119;
        dev/sober/gui/ScSpotifyCard.volumeAt(float);
        return 1;
          L119:
        if (dev/sober/gui/ScSpotifyCard.progressShown == 0) goto L178;
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.PROGRESS, float, float2) == 0) goto L178;
        // lcmp dev/sober/music/SpotifyLink.durationMs <=> 0L
        if (cmp <= 0) goto L178;
        f3 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float - dev/sober/gui/ScSpotifyCard.PROGRESS[0] / dev/sober/gui/ScSpotifyCard.PROGRESS[2]));
        dev/sober/music/SpotifyLink.seek((long) f3 * (float) dev/sober/music/SpotifyLink.durationMs);
        return 1;
          L178:
        return 0;
    }
    
    static boolean overVolume(float float, float float2) {
            // stack=3 locals=2 len=11
        if (dev/sober/gui/ScSpotifyCard.volumeShown == 0) goto L21;
        if (dev/sober/gui/ScSpotifyCard.inside(dev/sober/gui/ScSpotifyCard.VOLUME, float, float2) == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    static void volumeAt(float float) {
            // stack=3 locals=2 len=21
        f1 = float - dev/sober/gui/ScSpotifyCard.VOLUME[0] + 2.0f / dev/sober/gui/ScSpotifyCard.VOLUME[2] - 4.0;
        dev/sober/music/SpotifyLink.setVolume(java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, f1)));
        return;
    }
    
    static void scrollVolume(ScSpotify scSpotify, double double) {
            // stack=3 locals=4 len=20
        f3 = java/lang/Math.max(0.0f, dev/sober/music/SpotifyLink.volume);
        dev/sober/music/SpotifyLink.setVolume(f3 + (float) java/lang/Math.signum(double) * (float) ((java/lang/Integer) scSpotify.volumeStep.get()).intValue() / 100.0);
        return;
    }
    
    private static boolean inside(float[] floatArr, float float, float float2) {
            // stack=4 locals=3 len=42
        if (Float.compare(floatArr[2], 0.0f) <= 0) goto L52;
        if (Float.compare(float, floatArr[0]) < 0) goto L52;
        if (Float.compare(float2, floatArr[1]) < 0) goto L52;
        if (Float.compare(float, floatArr[0] + floatArr[2]) > 0) goto L52;
        if (Float.compare(float2, floatArr[1] + floatArr[3]) > 0) goto L52;
        goto L53;
          L52:
          L53:
        return 0;
    }
    
    private static void refreshArt() {
            // stack=2 locals=6 len=52
        i0 = dev/sober/music/SpotifyLink.coverVersion;
        if (i0 != dev/sober/gui/ScSpotifyCard.artVersion) goto L12;
        return;
          L12:
        dev/sober/gui/ScSpotifyCard.artVersion = i0;
        o1 = dev/sober/music/SpotifyLink.cover;
        if (o1 != null) goto L25;
        return;
          L25:
        o2 = dev/sober/util/spotify/AlbumArt.decode(o1, 128);
        if (o2 != null) goto L38;
        return;
          L38:
        o3 = org/lwjgl/system/MemoryUtil.memAlloc(o2.byteSize());
        o2.copyTo(o3);
        o3.flip();
        o4 = dev/sober/gui/CardTexture.fromPixels(o3, o2.size());
        if (dev/sober/gui/ScSpotifyCard.art == null) goto L78;
        dev/sober/gui/ScSpotifyCard.art.release();
          L78:
        dev/sober/gui/ScSpotifyCard.art = o4;
        org/lwjgl/system/MemoryUtil.memFree(o3);
        goto L99;
        o5 = <stack-empty>;
        org/lwjgl/system/MemoryUtil.memFree(o3);
        throw o5;
          L99:
        goto L103;
        o2 = <stack-empty>;
          L103:
        return;
    }
    
    private static void tri(class_332 class_332, float float, float float2, float float3, float float4, float float5, float float6, int int) {
            // stack=5 locals=8 len=38
        new prim array[0] = float;
        new prim array[1] = float2;
        new prim array[2] = float3;
        new prim array[3] = float4;
        new prim array[4] = float5;
        new prim array[5] = float6;
        new prim array[6] = float5;
        new prim array[7] = float6;
        dev/sober/gui/Smooth.polygon(8, new prim array, int);
        return;
    }
    
    private static void skipIcon(class_332 class_332, float float, float float2, boolean boolean, int int) {
            // stack=8 locals=5 len=70
        if (boolean == 0) goto L62;
        dev/sober/gui/ScSpotifyCard.tri(class_332, float - 3.5, float2 - 4.0, float - 3.5, float2 + 4.0, float + 2.5, float2, int);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float + 2.5), java/lang/Math.round(float2 - 4.0), 2, 8, 0, int);
        goto L117;
          L62:
        dev/sober/gui/ScSpotifyCard.tri(class_332, float + 3.5, float2 - 4.0, float + 3.5, float2 + 4.0, float - 2.5, float2, int);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float - 4.5), java/lang/Math.round(float2 - 4.0), 2, 8, 0, int);
          L117:
        return;
    }
    
    private static void shuffleIcon(class_332 class_332, float float, float float2, int int) {
            // stack=8 locals=4 len=73
        dev/sober/gui/ScSpotifyCard.line(class_332, float - 5.0, float2 - 3.0, float + 3.0, float2 + 3.0, int);
        dev/sober/gui/ScSpotifyCard.line(class_332, float - 5.0, float2 + 3.0, float + 3.0, float2 - 3.0, int);
        dev/sober/gui/ScSpotifyCard.tri(class_332, float + 2.0f, float2 - 5.0, float + 2.0f, float2 - 1.0f, float + 5.5, float2 - 3.0, int);
        dev/sober/gui/ScSpotifyCard.tri(class_332, float + 2.0f, float2 + 1.0f, float + 2.0f, float2 + 5.0, float + 5.5, float2 + 3.0, int);
        return;
    }
    
    private static void repeatIcon(class_332 class_332, float float, float float2, int int, boolean boolean) {
            // stack=8 locals=5 len=50
        dev/sober/gui/Smooth.outline(class_332, java/lang/Math.round(float - 5.0), java/lang/Math.round(float2 - 3.5), 10, 7, 2, int);
        dev/sober/gui/ScSpotifyCard.tri(class_332, float + 0.5, float2 - 6.0, float + 0.5, float2 - 1.0f, float + 3.5, float2 - 3.5, int);
        if (boolean == 0) goto L82;
        dev/sober/gui/Smooth.circle(class_332, java/lang/Math.round(float + 5.0), java/lang/Math.round(float2 - 5.0), 2, int);
          L82:
        return;
    }
    
    private static void speaker(class_332 class_332, float float, float float2, int int) {
            // stack=7 locals=4 len=68
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float - 3.0), java/lang/Math.round(float2 - 1.5), 2, 3, 0, int);
        new prim array[0] = float - 1.5;
        new prim array[1] = float2 - 1.5;
        new prim array[2] = float + 1.5;
        new prim array[3] = float2 - 4.0;
        new prim array[4] = float + 1.5;
        new prim array[5] = float2 + 4.0;
        new prim array[6] = float - 1.5;
        new prim array[7] = float2 + 1.5;
        dev/sober/gui/Smooth.polygon(8, new prim array, int);
        return;
    }
    
    private static void note(class_332 class_332, float float, float float2, int int) {
            // stack=7 locals=4 len=41
        dev/sober/gui/Smooth.circle(class_332, java/lang/Math.round(float - 3.0), java/lang/Math.round(float2 + 3.0), 3, int);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float - 1.0f), java/lang/Math.round(float2 - 7.0), 1, 10, 0, int);
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float - 1.0f), java/lang/Math.round(float2 - 7.0), 5, 2, 0, int);
        return;
    }
    
    private static void bars(class_332 class_332, float float, float float2, int int, boolean boolean) {
            // stack=10 locals=9 len=56
        l5 = java/lang/System.currentTimeMillis();
        i7 = 0;
          L8:
        if (i7 >= 4) goto L101;
        if (boolean == 0) goto L54;
        goto L55;
          L54:
          L55:
        f8 = 2.0f;
        dev/sober/gui/Smooth.rect(class_332, java/lang/Math.round(float + (float) i7 * 2.5), java/lang/Math.round(float2 + 8.0 - f8), 1, java/lang/Math.max(1, java/lang/Math.round(f8)), 0, int);
        i7 += 1;
        goto L8;
          L101:
        return;
    }
    
    private static void line(class_332 class_332, float float, float float2, float float3, float float4, int int) {
            // stack=6 locals=11 len=91
        f6 = float3 - float;
        f7 = float4 - float2;
        f8 = (float) java/lang/Math.sqrt((double) f6 * f6 + f7 * f7);
        if (Float.compare(f8, 0.0f) != 0) goto L37;
        return;
          L37:
        f9 = (-f7) / f8 * 0.6499999761581421;
        f10 = f6 / f8 * 0.6499999761581421;
        new prim array[0] = float + f9;
        new prim array[1] = float2 + f10;
        new prim array[2] = float3 + f9;
        new prim array[3] = float4 + f10;
        new prim array[4] = float3 - f9;
        new prim array[5] = float4 - f10;
        new prim array[6] = float - f9;
        new prim array[7] = float2 - f10;
        dev/sober/gui/Smooth.polygon(8, new prim array, int);
        return;
    }
    
    private static String fit(String s, String s2, float float, float float2) {
            // stack=4 locals=5 len=42
        if (s != null) goto L8;
        return '';
          L8:
        if (Float.compare(dev/sober/gui/ScWidgets.width(s, s2, float, 0.0f), float2) > 0) goto L22;
        return s;
          L22:
        o4 = s;
          L25:
        if (o4.length() <= 1) goto L70;
        if (Float.compare(dev/sober/gui/ScWidgets.width([lambda: makeConcatWithConstants(o4)], s2, float, 0.0f), float2) <= 0) goto L70;
        o4 = o4.substring(0, o4.length() - 1);
        goto L25;
          L70:
        return [lambda: makeConcatWithConstants(o4.strip())];
    }
    
    private static String time(long long) {
            // stack=9 locals=4 len=26
        l2 = java/lang/Math.max(0L, long / 1000);
        /* new java/lang/Object[] */
        new array[0] = java/lang/Long.valueOf(l2 / 60);
        new array[1] = java/lang/Long.valueOf(l2 % 60);
        return java/lang/String.format('%d:%02d', 2, new array);
    }
    
    private static int dim(int int, boolean boolean) {
            // stack=2 locals=2 len=10
        if (boolean == 0) goto L14;
        goto L21;
          L14:
          L21:
        return dev/sober/gui/ScSpotifyCard.alpha(int, 0.2199999988079071);
    }
    
    static int color(Setting setting) {
            // stack=1 locals=1 len=5
        return ((dev/sober/render/Color) setting.get()).packed();
    }
    
    private static int alpha(int int, float float) {
            // stack=4 locals=3 len=20
        i2 = int >>> 24;
        return java/lang/Math.round((float) i2 * java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float))) << 24 | int & 16777215;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=13
        /* new [[F[] */
        dev/sober/gui/ScSpotifyCard.BUTTONS = new array;
        dev/sober/gui/ScSpotifyCard.VOLUME = new prim array;
        dev/sober/gui/ScSpotifyCard.PROGRESS = new prim array;
        dev/sober/gui/ScSpotifyCard.artVersion = 1;
        return;
    }
}
