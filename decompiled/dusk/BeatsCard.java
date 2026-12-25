// === dusk/BeatsCard   (dusk/BeatsCard.class)
final class BeatsCard extends java/lang/Object {
    static final int MARGIN;
    static final int PAD;
    static final int ART;
    static final int HEIGHT;
    static final int ROW;
    static final int RADIUS;
    static final int SPOTIFY_GREEN;
    private static final NvgCanvas card;
    private static final NvgCanvas lyric;
    private static final NVGColor ca;
    private static final NVGColor cb;
    private static final NVGPaint paint;
    private static final float[] bounds;
    private static NowPlaying$Art shownArt;
    private static int artImage;
    private static long artAt;
    private static String shownKey;
    private static long keyAt;
    private static String shownLine;
    private static long lineAt;
    private static boolean glassOn;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean draw(class_332 class_332, class_310 class_310) {
            // stack=9 locals=16 len=194
        if (dusk/NvgCanvas.available() != 0) goto L8;
        return 0;
          L8:
        o2 = dusk/StreamHud.media;
        o3 = o2.current;
        o4 = o2.history;
        i5 = class_332.method_51421();
        i6 = class_332.method_51443();
        i7 = java/lang/Math.min(i5 - 10, 236);
        if (i7 >= 150) goto L58;
        return 1;
          L58:
        if (((java/lang/Boolean) dusk/StreamHud.player.recent.get()).booleanValue() == 0) goto L94;
        if (o3 == null) goto L94;
        goto L95;
          L94:
          L95:
        i8 = 0;
        if (i8 != 0) goto L106;
        goto L116;
          L106:
          L116:
        i9 = 5 + i8 * 11 + 8;
        i10 = 5 + i5 - i7 - 10 * ((java/lang/Integer) dusk/StreamHud.player.x.get()).intValue() / 100;
        i11 = 4 + java/lang/Math.max(0, i6 - 54 - 8 - i9) * ((java/lang/Integer) dusk/StreamHud.player.y.get()).intValue() / 100;
        o12 = class_332.method_51448();
        o12.pushMatrix();
        o12.translate((float) i10, (float) i11);
        if (dusk/StreamHud.glass.draw(class_332, 0, i7, 54, 255) == 255) goto L236;
        goto L237;
          L236:
          L237:
        dusk/BeatsCard.glassOn = 0;
        o12.popMatrix();
        goto L260;
        o13 = 1;
        o12.popMatrix();
        throw o13;
          L260:
        o13 = (float) java/lang/Math.max(1, class_310.method_22683().method_4495());
        i14 = i7 + 24;
        i15 = 54 + i9 + 24;
        if (dusk/BeatsCard.card.render(java/lang/Math.round((float) i14 * o13), java/lang/Math.round((float) i15 * o13), o13, [lambda: paint(i7, i8, o3, o4, o2)]) == 0) goto L358;
        dusk/BeatsCard.card.draw(class_332, (float) i10 - 12, (float) i11 - 12, (float) i14, (float) i15);
          L358:
        dusk/BeatsCard.drawLyrics(class_332, class_310, o2, o3, i5, i6, i11, 54 + i9, o13);
        return 1;
    }
    
    private static void paintCard(long long, int int, int int2, NowPlaying$Track nowPlayingTrack, List list, NowPlaying nowPlaying) {
            // stack=12 locals=34 len=750
        l7 = java/lang/System.nanoTime();
        f9 = 12.0;
        f10 = 12.0;
        o11 = nowPlaying.art;
        if (o11 == null) goto L49;
        if (nowPlayingTrack == null) goto L46;
        if (o11.key().equals(nowPlayingTrack.key()) != 0) goto L49;
          L46:
        o11 = null;
          L49:
        dusk/BeatsCard.updateArt(long, o11, l7);
        if (o11 == null) goto L70;
        goto L72;
          L70:
          L72:
        i12 = 1947988;
        if (nowPlayingTrack != null) goto L84;
        goto L89;
          L84:
          L89:
        o13 = nowPlayingTrack.key();
        if (o13.equals(dusk/BeatsCard.shownKey) != 0) goto L112;
        dusk/BeatsCard.shownKey = o13;
        dusk/BeatsCard.keyAt = l7;
          L112:
        dusk/BeatsCard.shadow(long, f9, f10, (float) int, 54.0, 11.0, 0.5);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f9, f10, (float) int, 54.0, 11.0);
        if (dusk/BeatsCard.glassOn == 0) goto L163;
        goto L165;
          L163:
          L165:
        org/lwjgl/nanovg/NanoVG.nvgFillColor(dusk/BeatsCard.ca, dusk/BeatsCard.rgba(920592, 0.4000000059604645, 0.8600000143051147));
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgLinearGradient(long, f9, 0.0f, f9 + (float) int * 0.800000011920929, 0.0f, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, i12, 0.23999999463558197), dusk/BeatsCard.rgba(dusk/BeatsCard.cb, i12, 0.0f), dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgLinearGradient(long, 0.0f, f10, 0.0f, f10 + 32.400001525878906, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.08500000089406967), dusk/BeatsCard.white(dusk/BeatsCard.cb, 0.0f), dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f9 + 0.5, f10 + 0.5, (float) int - 1.0f, 53.0, 10.5);
        org/lwjgl/nanovg/NanoVG.nvgStrokeWidth(long, 1.0f);
        org/lwjgl/nanovg/NanoVG.nvgStrokeColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.11999999731779099));
        org/lwjgl/nanovg/NanoVG.nvgStroke(long);
        f14 = f9 + 7.0;
        f15 = f10 + 7.0;
        if (dusk/BeatsCard.artImage != 0) goto L343;
        goto L357;
          L343:
          L357:
        f16 = dusk/BeatsCard.ease((float) l7 - dusk/BeatsCard.artAt / 260000000.0);
        if (Float.compare(f16, 1.0f) >= 0) goto L376;
        dusk/BeatsCard.placeholder(long, f14, f15, i12);
          L376:
        if (dusk/BeatsCard.artImage == 0) goto L438;
        org/lwjgl/nanovg/NanoVG.nvgImagePattern(long, f14, f15, 40.0, 40.0, 0.0f, dusk/BeatsCard.artImage, f16, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f14, f15, 40.0, 40.0, 7.0);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
          L438:
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f14 + 0.5, f15 + 0.5, 39.0, 39.0, 6.5);
        org/lwjgl/nanovg/NanoVG.nvgStrokeColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.10000000149011612));
        org/lwjgl/nanovg/NanoVG.nvgStroke(long);
        f17 = f14 + 40.0 + 9.0;
        f18 = f9 + (float) int - 7.0;
        if (nowPlayingTrack != null) goto L516;
        goto L521;
          L516:
          L521:
        o19 = nowPlayingTrack.title();
        if (nowPlayingTrack != null) goto L536;
        goto L541;
          L536:
          L541:
        o20 = nowPlayingTrack.artist();
        dusk/NvgCanvas.needCjk(o19);
        dusk/NvgCanvas.needCjk(o20);
        f21 = dusk/BeatsCard.ease((float) l7 - dusk/BeatsCard.keyAt / 300000000.0);
        f22 = 1.0f - f21 * 3.0;
        org/lwjgl/nanovg/NanoVG.nvgTextAlign(long, 9);
        org/lwjgl/nanovg/NanoVG.nvgFontBlur(long, 0.0f);
        org/lwjgl/nanovg/NanoVG.nvgFontFaceId(long, dusk/NvgCanvas.sansBold);
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, 11.5);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.9700000286102295 * f21));
        if (nowPlayingTrack != null) goto L645;
        goto L648;
          L645:
          L648:
        dusk/BeatsCard.marquee(o19, f17, f10 + 8.0 + f22, f18, 0.0f - 19.0 - f17, l7);
        org/lwjgl/nanovg/NanoVG.nvgFontFaceId(long, dusk/NvgCanvas.sans);
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, 9.5);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.6200000047683716 * f21));
        org/lwjgl/nanovg/NanoVG.nvgText(long, f17, f10 + 21.5 + f22, dusk/BeatsCard.ellipsize(long, o20, f18 - f17));
        if (nowPlayingTrack == null) goto L1143;
        i23 = nowPlayingTrack.playing();
        l24 = nowPlayingTrack.time();
        l26 = nowPlayingTrack.duration();
        dusk/BeatsCard.equalizer(long, f18 - 12.600000381469727, f10 + 18.0, i12, i23, l7);
        org/lwjgl/nanovg/NanoVG.nvgFontFaceId(long, dusk/NvgCanvas.mono);
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, 7.5);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.5199999809265137));
        org/lwjgl/nanovg/NanoVG.nvgTextAlign(long, 9);
        org/lwjgl/nanovg/NanoVG.nvgText(long, f17, f10 + 33.0, dusk/StreamHud.clock(l24));
        org/lwjgl/nanovg/NanoVG.nvgTextAlign(long, 12);
        // lcmp l26 <=> 0L
        if (cmp <= 0) goto L843;
        goto L846;
          L843:
          L846:
        org/lwjgl/nanovg/NanoVG.nvgText(f18, f10 + 33.0, dusk/StreamHud.clock(l26), '--:--');
        f28 = f10 + 43.0;
        f29 = f18 - f17;
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f17, f28, f29, 3.0, 1.5);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.1599999964237213));
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        // lcmp l26 <=> 0L
        if (cmp <= 0) goto L1143;
        f30 = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, (float) l24 / (float) l26));
        f31 = java/lang/Math.max(3.0, f29 * f30);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f17, f28, f31, 3.0, 1.5);
        org/lwjgl/nanovg/NanoVG.nvgLinearGradient(long, f17, 0.0f, f17 + f31, 0.0f, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, i12, 0.699999988079071), dusk/BeatsCard.rgba(dusk/BeatsCard.cb, i12, 1.0f), dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        f32 = f17 + f31;
        if (i23 == 0) goto L1055;
        goto L1058;
          L1055:
          L1058:
        org/lwjgl/nanovg/NanoVG.nvgBoxGradient(f32 - 3.0, f28 - 1.5, 6.0, 6.0, 3.0, 5.0, dusk/BeatsCard.ca, dusk/BeatsCard.rgba(i12, 0.550000011920929, 0.25), dusk/BeatsCard.rgba(dusk/BeatsCard.cb, i12, 0.0f), dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgCircle(long, f32, f28 + 1.5, 8.0);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgCircle(long, f32, f28 + 1.5, 3.0999999046325684);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.9700000286102295));
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
          L1143:
        if (int2 <= 0) goto L1567;
        i23 = f10 + 54.0 + 5.0;
        l24 = (float) int2 * 11 + 8.0;
        dusk/BeatsCard.shadow(long, f9, i23, (float) int, l24, 8.0, 0.3199999928474426);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f9, i23, (float) int, l24, 8.0);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, 920592, 0.8199999928474426));
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, f9 + 0.5, i23 + 0.5, (float) int - 1.0f, l24 - 1.0f, 7.5);
        org/lwjgl/nanovg/NanoVG.nvgStrokeColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.07999999821186066));
        org/lwjgl/nanovg/NanoVG.nvgStroke(long);
        org/lwjgl/nanovg/NanoVG.nvgTextAlign(long, 9);
        i25 = 0;
          L1280:
        if (i25 >= int2) goto L1567;
        l26 = ((java/lang/String) list.get(i25)).split('\n', 2);
        o27 = l26[0];
        if (l26.length <= 1) goto L1327;
        goto L1331;
          L1327:
          L1331:
        f28 = l26[0];
        dusk/NvgCanvas.needCjk(f28);
        dusk/NvgCanvas.needCjk(o27);
        f29 = i23 + 4.5 + (float) i25 * 11;
        org/lwjgl/nanovg/NanoVG.nvgFontFaceId(long, dusk/NvgCanvas.mono);
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, 7.0);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, i12, 0.75));
        org/lwjgl/nanovg/NanoVG.nvgText(long, f9 + 9.0, f29 + 1.600000023841858, java/lang/Integer.toString(i25 + 1));
        f30 = f9 + 20.0;
        f31 = f9 + (float) int - 9.0 - f30;
        org/lwjgl/nanovg/NanoVG.nvgFontFaceId(long, dusk/NvgCanvas.sans);
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, 8.5);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.800000011920929));
        if (o27.isBlank() == 0) goto L1476;
        goto L1479;
          L1476:
          L1479:
        f32 = dusk/BeatsCard.ellipsize(f28, f31, 1.0f * 0.6200000047683716);
        f33 = org/lwjgl/nanovg/NanoVG.nvgText(long, f30, f29, f32) - f30;
        if (o27.isBlank() != 0) goto L1561;
        if (Float.compare(f31 - f33, 18.0) <= 0) goto L1561;
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.41999998688697815));
        org/lwjgl/nanovg/NanoVG.nvgText(long, f30 + f33, f29, dusk/BeatsCard.ellipsize(long, [lambda: makeConcatWithConstants(o27)], f31 - f33));
          L1561:
        i25 += 1;
        goto L1280;
          L1567:
        return;
    }
    
    private static void updateArt(long long, NowPlaying$Art nowPlayingArt, long long2) {
            // stack=7 locals=7 len=47
        if (nowPlayingArt == dusk/BeatsCard.shownArt) goto L99;
        if (dusk/BeatsCard.artImage == 0) goto L24;
        org/lwjgl/nanovg/NanoVG.nvgDeleteImage(long, dusk/BeatsCard.artImage);
        dusk/BeatsCard.artImage = 0;
          L24:
        dusk/BeatsCard.shownArt = nowPlayingArt;
        if (nowPlayingArt == null) goto L99;
        o5 = org/lwjgl/system/MemoryUtil.memAlloc(nowPlayingArt.rgba().length);
        o5.put(nowPlayingArt.rgba()).flip();
        dusk/BeatsCard.artImage = java/lang/Math.max(0, org/lwjgl/nanovg/NanoVG.nvgCreateImageRGBA(long, nowPlayingArt.size(), nowPlayingArt.size(), 1, o5));
        org/lwjgl/system/MemoryUtil.memFree(o5);
        goto L95;
        o6 = <stack-empty>;
        org/lwjgl/system/MemoryUtil.memFree(o5);
        throw o6;
          L95:
        dusk/BeatsCard.artAt = long2;
          L99:
        return;
    }
    
    private static void placeholder(long long, float float, float float2, int int) {
            // stack=10 locals=5 len=106
        org/lwjgl/nanovg/NanoVG.nvgLinearGradient(long, float, float2, float + 40.0, float2 + 40.0, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, int, 0.550000011920929), dusk/BeatsCard.rgba(dusk/BeatsCard.cb, 1315868, 0.949999988079071), dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, float, float2, 40.0, 40.0, 7.0);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.8799999952316284));
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgEllipse(long, float + 16.5, float2 + 27.0, 4.599999904632568, 3.5999999046325684);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRect(long, float + 19.600000381469727, float2 + 11.5, 1.7999999523162842, 15.5);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgMoveTo(long, float + 19.600000381469727, float2 + 11.5);
        org/lwjgl/nanovg/NanoVG.nvgLineTo(long, float + 27.5, float2 + 14.5);
        org/lwjgl/nanovg/NanoVG.nvgLineTo(long, float + 27.5, float2 + 18.0);
        org/lwjgl/nanovg/NanoVG.nvgLineTo(long, float + 21.399999618530273, float2 + 15.600000381469727);
        org/lwjgl/nanovg/NanoVG.nvgClosePath(long);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        return;
    }
    
    private static void equalizer(long long, float float, float float2, int int, boolean boolean, long long2) {
            // stack=12 locals=14 len=89
        d8 = (double) long2 / 1000000.0;
        if (boolean == 0) goto L24;
        goto L26;
          L24:
          L26:
        org/lwjgl/nanovg/NanoVG.nvgFillColor(dusk/BeatsCard.ca, dusk/BeatsCard.rgba(int, 1.0f, 0.5));
        i10 = 0;
          L35:
        if (i10 >= 4) goto L176;
        if (boolean == 0) goto L119;
        d12 = 0.5 + 0.5 * java/lang/Math.sin(d8 * 0.0086 + (double) i10 * 1.7) * 0.62 + 0.38 * java/lang/Math.sin(d8 * 0.0033 + (double) i10 * 2.3);
        f11 = 2.5 + 7.0 * (float) java/lang/Math.max(0.0, d12);
        goto L137;
          L119:
        if (i10 % 2 != 0) goto L132;
        goto L135;
          L132:
          L135:
        f11 = 4.0;
          L137:
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, float + (float) i10 * 3.4000000953674316, float2 - f11, 2.0999999046325684, f11, 1.0499999523162842);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        i10 += 1;
        goto L35;
          L176:
        return;
    }
    
    private static void shadow(long long, float float, float float2, float float3, float float4, float float5, float float6) {
            // stack=12 locals=8 len=54
        org/lwjgl/nanovg/NanoVG.nvgBoxGradient(long, float, float2 + 2.5, float3, float4, float5 + 2.0f, 11.0, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, 0, float6), dusk/BeatsCard.rgba(dusk/BeatsCard.cb, 0, 0.0f), dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgBeginPath(long);
        org/lwjgl/nanovg/NanoVG.nvgRect(long, float - 12.0, float2 - 12.0, float3 + 24.0, float4 + 24.0);
        org/lwjgl/nanovg/NanoVG.nvgRoundedRect(long, float, float2, float3, float4, float5);
        org/lwjgl/nanovg/NanoVG.nvgPathWinding(long, 2);
        org/lwjgl/nanovg/NanoVG.nvgFillPaint(long, dusk/BeatsCard.paint);
        org/lwjgl/nanovg/NanoVG.nvgFill(long);
        return;
    }
    
    private static void marquee(long long, String s, float float, float float2, float float3, long long2) {
            // stack=6 locals=20 len=88
        f8 = org/lwjgl/nanovg/NanoVG.nvgTextBounds(long, 0.0f, 0.0f, s, dusk/BeatsCard.bounds);
        if (Float.compare(f8, float3) > 0) goto L32;
        org/lwjgl/nanovg/NanoVG.nvgText(long, float, float2, s);
        goto L155;
          L32:
        f9 = 30.0;
        f10 = f8 + f9;
        d11 = 22.0;
        d13 = 2.4;
        d15 = d13 + (double) f10 / d11;
        d17 = (double) long2 - dusk/BeatsCard.keyAt / 1000000000.0 % d15;
        if (Double.compare(d17, d13) >= 0) goto L93;
        goto L102;
          L93:
          L102:
        f19 = (float) d17 - d13 * d11;
        org/lwjgl/nanovg/NanoVG.nvgSave(long);
        org/lwjgl/nanovg/NanoVG.nvgIntersectScissor(long, float, float2 - 3.0, float3, 18.0);
        org/lwjgl/nanovg/NanoVG.nvgText(long, float - f19, float2, s);
        org/lwjgl/nanovg/NanoVG.nvgText(long, float - f19 + f10, float2, s);
        org/lwjgl/nanovg/NanoVG.nvgRestore(long);
          L155:
        return;
    }
    
    private static String ellipsize(long long, String s, float float) {
            // stack=6 locals=7 len=68
        if (s == null) goto L17;
        if (s.isEmpty() != 0) goto L17;
        if (Float.compare(float, 0.0f) > 0) goto L20;
          L17:
        return '';
          L20:
        if (Float.compare(org/lwjgl/nanovg/NanoVG.nvgTextBounds(long, 0.0f, 0.0f, s, dusk/BeatsCard.bounds), float) > 0) goto L37;
        return s;
          L37:
        i4 = 0;
        i5 = s.length();
          L46:
        if (i4 >= i5) goto L105;
        i6 = i4 + i5 + 1 / 2;
        if (Float.compare(org/lwjgl/nanovg/NanoVG.nvgTextBounds(long, 0.0f, 0.0f, [lambda: makeConcatWithConstants(dusk/BeatsCard.cut(s, i6))], dusk/BeatsCard.bounds), float) > 0) goto L96;
        i4 = i6;
        goto L102;
          L96:
        i5 = i6 - 1;
          L102:
        goto L46;
          L105:
        if (i4 != 0) goto L116;
        goto L130;
          L116:
          L130:
        return [lambda: makeConcatWithConstants(dusk/BeatsCard.cut(s, i4).stripTrailing())];
    }
    
    private static String cut(String s, int int) {
            // stack=3 locals=2 len=19
        if (int <= 0) goto L28;
        if (int >= s.length()) goto L28;
        if (java/lang/Character.isHighSurrogate(s.charAt(int - 1)) == 0) goto L28;
        int += 255;
          L28:
        return s.substring(0, int);
    }
    
    private static void drawLyrics(class_332 class_332, class_310 class_310, NowPlaying nowPlaying, NowPlaying$Track nowPlayingTrack, int int, int int2, int int3, int int4, float float) {
            // stack=9 locals=19 len=167
        o9 = nowPlaying.words;
        if (((java/lang/Boolean) dusk/StreamHud.player.sky.get()).booleanValue() == 0) goto L373;
        if (nowPlayingTrack == null) goto L373;
        if (o9 == null) goto L373;
        if (o9.key().equals(nowPlayingTrack.key()) == 0) goto L373;
        o10 = o9.lines().floorEntry(java/lang/Long.valueOf(nowPlayingTrack.time() + (long) ((java/lang/Integer) dusk/StreamHud.player.sync.get()).intValue()));
        if (o10 == null) goto L373;
        if (((java/lang/String) o10.getValue()).isBlank() != 0) goto L373;
        o11 = class_310.field_1773.method_19418();
        d12 = java/lang/Math.toRadians((double) o11.method_19330());
        o14 = o11.method_71156().method_1031(-80.0 * java/lang/Math.sin(d12), 80.0 * java/lang/Math.tan(java/lang/Math.toRadians((double) ((java/lang/Integer) dusk/StreamHud.player.elevation.get()).intValue())), 80.0 * java/lang/Math.cos(d12));
        o15 = class_310.field_1773.method_70778(o14);
        if (Double.compare(o15.method_10215(), -1.0) < 0) goto L373;
        if (Double.compare(o15.method_10215(), 1.0) >= 0) goto L373;
        if (Double.compare(java/lang/Math.abs(o15.method_10214()), 1.0) >= 0) goto L373;
        i16 = (int) 1.0 - o15.method_10214() * (double) int2 / 2.0;
        if (i16 <= int3 - 16) goto L276;
        if (i16 >= int3 + int4 + 14) goto L276;
        i16 = int3 + int4 + 18;
          L276:
        o17 = ((java/lang/String) o10.getValue());
        if (o17.equals(dusk/BeatsCard.shownLine) != 0) goto L310;
        dusk/BeatsCard.shownLine = o17;
        dusk/BeatsCard.lineAt = java/lang/System.nanoTime();
          L310:
        i18 = 36;
        if (dusk/BeatsCard.lyric.render(java/lang/Math.round((float) int * float), java/lang/Math.round((float) i18 * float), float, [lambda: paint(o17)]) == 0) goto L373;
        dusk/BeatsCard.lyric.draw(class_332, 0.0f, (float) i16 - (float) i18 / 2.0f, (float) int, (float) i18);
          L373:
        return;
    }
    
    private static void paintLyric(long long, String s, float float, float float2) {
            // stack=7 locals=11 len=100
        dusk/NvgCanvas.needCjk(s);
        f5 = dusk/BeatsCard.ease((float) java/lang/System.nanoTime() - dusk/BeatsCard.lineAt / 240000000.0);
        org/lwjgl/nanovg/NanoVG.nvgFontFaceId(long, dusk/NvgCanvas.sansBold);
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, 12.0);
        f6 = java/lang/Math.max(1.0f, org/lwjgl/nanovg/NanoVG.nvgTextBounds(long, 0.0f, 0.0f, s, dusk/BeatsCard.bounds));
        f7 = 12.0 * java/lang/Math.max(0.8500000238418579, java/lang/Math.min(1.4500000476837158, float - 22.0 / f6));
        org/lwjgl/nanovg/NanoVG.nvgFontSize(long, f7);
        o8 = dusk/BeatsCard.ellipsize(long, s, float - 18.0);
        f9 = float / 2.0f;
        f10 = float2 / 2.0f + 1.0f - f5 * 4.0;
        org/lwjgl/nanovg/NanoVG.nvgTextAlign(long, 18);
        org/lwjgl/nanovg/NanoVG.nvgFontBlur(long, 6.0);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.rgba(dusk/BeatsCard.ca, 0, 0.699999988079071 * f5));
        org/lwjgl/nanovg/NanoVG.nvgText(long, f9, f10 + 1.0f, o8);
        org/lwjgl/nanovg/NanoVG.nvgFontBlur(long, 0.0f);
        org/lwjgl/nanovg/NanoVG.nvgFillColor(long, dusk/BeatsCard.white(dusk/BeatsCard.ca, 0.9700000286102295 * f5));
        org/lwjgl/nanovg/NanoVG.nvgText(long, f9, f10, o8);
        return;
    }
    
    private static float ease(float float) {
            // stack=4 locals=1 len=20
        float = java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float));
        return 1.0f - 1.0f - float * 1.0f - float * 1.0f - float;
    }
    
    private static NVGColor rgba(NVGColor nVGColor, int int, float float) {
            // stack=6 locals=3 len=30
        return org/lwjgl/nanovg/NanoVG.nvgRGBAf((float) int >> 16 & 255 / 255.0, (float) int >> 8 & 255 / 255.0, (float) int & 255 / 255.0, java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)), nVGColor);
    }
    
    private static NVGColor white(NVGColor nVGColor, float float) {
            // stack=6 locals=2 len=11
        return org/lwjgl/nanovg/NanoVG.nvgRGBAf(1.0f, 1.0f, 1.0f, java/lang/Math.max(0.0f, java/lang/Math.min(1.0f, float)), nVGColor);
    }
    
    private static /*syn*/ void lambda$drawLyrics$1(String s, long long, float float, float float2) {
            // stack=5 locals=5 len=6
        dusk/BeatsCard.paintLyric(long, s, float, float2);
        return;
    }
    
    private static /*syn*/ void lambda$draw$0(int int, int int2, NowPlaying$Track nowPlayingTrack, List list, NowPlaying nowPlaying, long long, float float, float float2) {
            // stack=7 locals=9 len=8
        dusk/BeatsCard.paintCard(long, int, int2, nowPlayingTrack, list, nowPlaying);
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=24
        new dusk/NvgCanvas('card');
        dusk/BeatsCard.card = new dusk/NvgCanvas('card');
        new dusk/NvgCanvas('lyric');
        dusk/BeatsCard.lyric = new dusk/NvgCanvas('lyric');
        dusk/BeatsCard.ca = org/lwjgl/nanovg/NVGColor.create();
        dusk/BeatsCard.cb = org/lwjgl/nanovg/NVGColor.create();
        dusk/BeatsCard.paint = org/lwjgl/nanovg/NVGPaint.create();
        dusk/BeatsCard.bounds = new prim array;
        dusk/BeatsCard.shownKey = '';
        dusk/BeatsCard.shownLine = '';
        return;
    }
}
