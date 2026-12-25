// === dusk/NvgCanvas   (dusk/NvgCanvas.class)
final class NvgCanvas extends java/lang/Object {
    private static final int RING;
    static long vg;
    static boolean broken;
    static int sans;
    static int sansBold;
    static int mono;
    private static boolean cjk;
    private static final List fontData;
    private static final NvgCanvas$GlState state;
    private static int serial;
    private final String label;
    private int fbo;
    private int color;
    private int depth;
    private int width;
    private int height;
    private final int[] pbo;
    private final int[] pboW;
    private final int[] pboH;
    private int frame;
    private class_1011 image;
    private class_1043 texture;
    private class_2960 id;
    private int texW;
    private int texH;
    private boolean ready;
    
     void <init>(String s) {
            // stack=2 locals=2 len=18
        super();
        3.pbo = new prim array;
        3.pboW = new prim array;
        3.pboH = new prim array;
        this.label = s;
        return;
    }
    
    static boolean available() {
            // stack=4 locals=3 len=95
        // lcmp dusk/NvgCanvas.vg <=> 0L
        if (cmp == 0) goto L10;
        return 1;
          L10:
        if (dusk/NvgCanvas.broken == 0) goto L18;
        return 0;
          L18:
        dusk/NvgCanvas.state.save();
        org/lwjgl/opengl/GL33C.glActiveTexture(33984);
        org/lwjgl/opengl/GL33C.glBindSampler(0, 0);
        dusk/NvgCanvas.vg = org/lwjgl/nanovg/NanoVGGL3.nvgCreate(3);
        // lcmp dusk/NvgCanvas.vg <=> 0L
        if (cmp != 0) goto L59;
        new java/lang/IllegalStateException('nvgCreate returned null');
        throw new java/lang/IllegalStateException('nvgCreate returned null');
          L59:
        dusk/NvgCanvas.sansBold = dusk/NvgCanvas.font('geist-semibold', '/assets/sober/font/geist-semibold.ttf');
        dusk/NvgCanvas.sans = dusk/NvgCanvas.font('geist-medium', '/assets/sober/font/geist-medium.ttf');
        dusk/NvgCanvas.mono = dusk/NvgCanvas.font('robotomono-medium', '/assets/sober/font/robotomono-medium.ttf');
        if (dusk/NvgCanvas.sansBold < 0) goto L107;
        if (dusk/NvgCanvas.sans < 0) goto L107;
        if (dusk/NvgCanvas.mono >= 0) goto L117;
          L107:
        new java/lang/IllegalStateException('Spotify overlay fonts are missing');
        throw new java/lang/IllegalStateException('Spotify overlay fonts are missing');
          L117:
        i0 = dusk/NvgCanvas.systemFont('segoeui', 'segoeui.ttf', 0);
        if (i0 < 0) goto L134;
        dusk/NvgCanvas.fallback(i0);
          L134:
        i1 = 1;
        dusk/NvgCanvas.state.restore();
        return i1;
        i0 = <stack-empty>;
        dusk/NvgCanvas.broken = 1;
        // lcmp dusk/NvgCanvas.vg <=> 0L
        if (cmp == 0) goto L167;
        org/lwjgl/nanovg/NanoVGGL3.nvgDelete(dusk/NvgCanvas.vg);
        goto L167;
        i1 = <stack-empty>;
          L167:
        dusk/NvgCanvas.vg = 0L;
        dev/sober/SoberClient.LOG.warn('NanoVG could not start, the Spotify overlay uses the plain style', i0);
        i1 = 0;
        dusk/NvgCanvas.state.restore();
        return i1;
        o2 = <stack-empty>;
        dusk/NvgCanvas.state.restore();
        throw o2;
    }
    
    static void needCjk(String s) {
            // stack=3 locals=6 len=71
        if (dusk/NvgCanvas.cjk != 0) goto L143;
        if (s == null) goto L143;
        i1 = 0;
          L12:
        if (i1 >= s.length()) goto L143;
        i2 = s.charAt(i1);
        if (i2 < 11904) goto L39;
        if (i2 <= 40959) goto L75;
          L39:
        if (i2 < 44032) goto L51;
        if (i2 <= 55215) goto L75;
          L51:
        if (i2 < 63744) goto L63;
        if (i2 <= 64255) goto L75;
          L63:
        if (i2 < 65280) goto L137;
        if (i2 > 65519) goto L137;
          L75:
        dusk/NvgCanvas.cjk = 1;
        i3 = dusk/NvgCanvas.systemFont('yahei', 'msyh.ttc', 0);
        if (i3 < 0) goto L96;
        dusk/NvgCanvas.fallback(i3);
          L96:
        i4 = dusk/NvgCanvas.systemFont('malgun', 'malgun.ttf', 0);
        if (i4 < 0) goto L116;
        dusk/NvgCanvas.fallback(i4);
          L116:
        i5 = dusk/NvgCanvas.systemFont('yugothic', 'YuGothM.ttc', 0);
        if (i5 < 0) goto L136;
        dusk/NvgCanvas.fallback(i5);
          L136:
        return;
          L137:
        i1 += 1;
        goto L12;
          L143:
        return;
    }
    
    private static void fallback(int int) {
            // stack=4 locals=1 len=16
        org/lwjgl/nanovg/NanoVG.nvgAddFallbackFontId(dusk/NvgCanvas.vg, dusk/NvgCanvas.sans, int);
        org/lwjgl/nanovg/NanoVG.nvgAddFallbackFontId(dusk/NvgCanvas.vg, dusk/NvgCanvas.sansBold, int);
        org/lwjgl/nanovg/NanoVG.nvgAddFallbackFontId(dusk/NvgCanvas.vg, dusk/NvgCanvas.mono, int);
        return;
    }
    
    private static int font(String s, String s2) {
            // stack=5 locals=6 len=55
        o2 = class dusk/NvgCanvas.getResourceAsStream(s2);
        if (o2 != null) goto L23;
        i3 = 1;
        if (o2 == null) goto L21;
        o2.close();
          L21:
        return i3;
          L23:
        i3 = o2.readAllBytes();
        o4 = org/lwjgl/system/MemoryUtil.memAlloc(i3.length).put(i3).flip();
        dusk/NvgCanvas.fontData.add(o4);
        i5 = org/lwjgl/nanovg/NanoVG.nvgCreateFontMem(dusk/NvgCanvas.vg, s, o4, 0);
        if (o2 == null) goto L73;
        o2.close();
          L73:
        return i5;
        i3 = <stack-empty>;
        if (o2 == null) goto L96;
        o2.close();
        goto L96;
        o4 = <stack-empty>;
        i3.addSuppressed(o4);
          L96:
        throw i3;
        o2 = <stack-empty>;
        return 1;
    }
    
    private static int systemFont(String s, String s2, int int) {
            // stack=6 locals=8 len=68
        o3 = java/lang/System.getenv('WINDIR');
        if (o3 != null) goto L15;
        goto L16;
          L15:
          L16:
        /* new java/lang/String[] */
        new array[0] = 'Fonts';
        new array[1] = s2;
        o4 = java/nio/file/Path.of(2, new array);
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) != 0) goto L48;
        return 1;
          L48:
        o5 = java/nio/file/Files.readAllBytes(o4);
        o6 = org/lwjgl/system/MemoryUtil.memAlloc(o5.length).put(o5).flip();
        if (s2.endsWith('.ttc') == 0) goto L94;
        goto L104;
          L94:
          L104:
        i7 = org/lwjgl/nanovg/NanoVG.nvgCreateFontMem(dusk/NvgCanvas.vg, s, o6, 0);
        if (i7 >= 0) goto L119;
        org/lwjgl/system/MemoryUtil.memFree(o6);
        goto L130;
          L119:
        dusk/NvgCanvas.fontData.add(o6);
          L130:
        return i7;
        o3 = org/lwjgl/nanovg/NanoVG.nvgCreateFontMemAtIndex(dusk/NvgCanvas.vg, s, o6, 0, int);
        return 1;
    }
    
     boolean render(int int, int int2, float float, NvgCanvas$Painter nvgCanvasPainter) {
            // stack=8 locals=13 len=233
        if (int <= 0) goto L14;
        if (int2 <= 0) goto L14;
        if (dusk/NvgCanvas.available() != 0) goto L16;
          L14:
        return 0;
          L16:
        if (this.image == null) goto L39;
        if (this.texW != int) goto L39;
        if (this.texH == int2) goto L45;
          L39:
        this.recreateTexture(int, int2);
          L45:
        i5 = 0;
        dusk/NvgCanvas.state.save();
        this.ensureTarget(int, int2);
        org/lwjgl/opengl/GL33C.glBindFramebuffer(36160, this.fbo);
        org/lwjgl/opengl/GL33C.glViewport(0, 0, int, int2);
        org/lwjgl/opengl/GL33C.glDisable(3089);
        org/lwjgl/opengl/GL33C.glDisable(2929);
        org/lwjgl/opengl/GL33C.glDisable(3058);
        org/lwjgl/opengl/GL33C.glColorMask(1, 1, 1, 1);
        org/lwjgl/opengl/GL33C.glStencilMask(255);
        org/lwjgl/opengl/GL33C.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        org/lwjgl/opengl/GL33C.glClearStencil(0);
        org/lwjgl/opengl/GL33C.glClear(17408);
        org/lwjgl/opengl/GL33C.glActiveTexture(33984);
        org/lwjgl/opengl/GL33C.glBindSampler(0, 0);
        org/lwjgl/opengl/GL33C.glBindBuffer(35052, 0);
        f6 = (float) int / float;
        f7 = (float) int2 / float;
        org/lwjgl/nanovg/NanoVG.nvgBeginFrame(dusk/NvgCanvas.vg, f6, f7, float);
        nvgCanvasPainter.paint(dusk/NvgCanvas.vg, f6, f7);
        org/lwjgl/nanovg/NanoVG.nvgEndFrame(dusk/NvgCanvas.vg);
        goto L199;
        o8 = <stack-empty>;
        org/lwjgl/nanovg/NanoVG.nvgEndFrame(dusk/NvgCanvas.vg);
        throw o8;
          L199:
        o8 = this.frame % 3;
        org/lwjgl/opengl/GL33C.glBindBuffer(35051, this.pbo[o8]);
        org/lwjgl/opengl/GL33C.glPixelStorei(3333, 4);
        org/lwjgl/opengl/GL33C.glPixelStorei(3330, 0);
        org/lwjgl/opengl/GL33C.glPixelStorei(3332, 0);
        org/lwjgl/opengl/GL33C.glPixelStorei(3331, 0);
        org/lwjgl/opengl/GL33C.glReadBuffer(36064);
        org/lwjgl/opengl/GL33C.glReadPixels(0, 0, int, int2, 6408, 5121, 0L);
        this.pboW[o8] = int;
        this.pboH[o8] = int2;
        this.frame = this.frame + 1;
        i9 = this.frame % 3;
        if (this.pboW[i9] != int) goto L394;
        if (this.pboH[i9] != int2) goto L394;
        org/lwjgl/opengl/GL33C.glBindBuffer(35051, this.pbo[i9]);
        o10 = org/lwjgl/opengl/GL33C.glMapBufferRange(35051, 0L, (long) int * (long) int2 * 4, 1);
        if (o10 == null) goto L394;
        this.copy(o10, int, int2);
        i5 = 1;
        org/lwjgl/opengl/GL33C.glUnmapBuffer(35051);
        goto L394;
        o11 = <stack-empty>;
        org/lwjgl/opengl/GL33C.glUnmapBuffer(35051);
        throw o11;
          L394:
        dusk/NvgCanvas.state.restore();
        goto L445;
        f6 = <stack-empty>;
        dusk/NvgCanvas.broken = 1;
        dev/sober/SoberClient.LOG.warn('NanoVG drawing failed, the Spotify overlay uses the plain style', f6);
        f7 = 0;
        dusk/NvgCanvas.state.restore();
        return f7;
        o12 = <stack-empty>;
        dusk/NvgCanvas.state.restore();
        throw o12;
          L445:
        if (i5 == 0) goto L462;
        this.texture.method_4524();
        this.ready = 1;
          L462:
        return this.ready;
    }
    
     void draw(class_332 class_332, float float, float float2, float float3, float float4) {
            // stack=14 locals=8 len=63
        if (this.ready == 0) goto L116;
        if (this.id == null) goto L116;
        o6 = class_332.method_51448();
        o6.pushMatrix();
        o6.translate(float, float2);
        o6.scale(float3 / (float) this.texW, float4 / (float) this.texH);
        class_332.method_25293(net/minecraft/class_10799.field_56883, this.id, 0, 0, 0.0f, 0.0f, this.texW, this.texH, this.texW, this.texH, this.texW, this.texH, 1);
        o6.popMatrix();
        goto L116;
        o7 = <stack-empty>;
        o6.popMatrix();
        throw o7;
          L116:
        return;
    }
    
    private void copy(ByteBuffer byteBuffer, int int, int int2) {
            // stack=6 locals=12 len=127
        i4 = 0;
          L3:
        if (i4 >= int2) goto L230;
        i5 = int2 - 1 - i4 * int * 4;
        i6 = 0;
          L24:
        if (i6 >= int) goto L224;
        i7 = i5 + i6 * 4;
        i8 = byteBuffer.get(i7 + 3) & 255;
        if (i8 != 0) goto L73;
        this.image.method_61941(i6, i4, 0);
        goto L218;
          L73:
        i9 = byteBuffer.get(i7) & 255;
        i10 = byteBuffer.get(i7 + 1) & 255;
        i11 = byteBuffer.get(i7 + 2) & 255;
        if (i8 >= 255) goto L187;
        i9 = java/lang/Math.min(255, i9 * 255 + i8 / 2 / i8);
        i10 = java/lang/Math.min(255, i10 * 255 + i8 / 2 / i8);
        i11 = java/lang/Math.min(255, i11 * 255 + i8 / 2 / i8);
          L187:
        this.image.method_61941(i6, i4, i8 << 24 | i9 << 16 | i10 << 8 | i11);
          L218:
        i6 += 1;
        goto L24;
          L224:
        i4 += 1;
        goto L3;
          L230:
        return;
    }
    
    private void recreateTexture(int int, int int2) {
            // stack=6 locals=5 len=76
        o3 = net/minecraft/class_310.method_1551();
        if (this.id == null) goto L22;
        o3.method_1531().method_4615(this.id);
          L22:
        new net/minecraft/class_1011(int, int2, 0);
        this.image = new net/minecraft/class_1011(int, int2, 0);
        new net/minecraft/class_1043([lambda: get(this)], this.image);
        this.texture = new net/minecraft/class_1043([lambda: get(this)], this.image);
        dusk/NvgCanvas.serial = dusk/NvgCanvas.serial + 1;
        this.id = net/minecraft/class_2960.method_60655('soberbeats', [lambda: makeConcatWithConstants(this.label, dusk/NvgCanvas.serial)]);
        o3.method_1531().method_4616(this.id, this.texture);
        this.texW = int;
        this.texH = int2;
        this.ready = 0;
        this.frame = 0;
        i4 = 0;
          L123:
        if (i4 >= 3) goto L151;
        this.pboW[i4] = 0;
        this.pboH[i4] = 0;
        i4 += 1;
        goto L123;
          L151:
        return;
    }
    
    private void ensureTarget(int int, int int2) {
            // stack=9 locals=5 len=142
        if (this.fbo != 0) goto L50;
        this.fbo = org/lwjgl/opengl/GL33C.glGenFramebuffers();
        this.color = org/lwjgl/opengl/GL33C.glGenTextures();
        this.depth = org/lwjgl/opengl/GL33C.glGenRenderbuffers();
        i3 = 0;
          L30:
        if (i3 >= 3) goto L50;
        this.pbo[i3] = org/lwjgl/opengl/GL33C.glGenBuffers();
        i3 += 1;
        goto L30;
          L50:
        if (this.width != int) goto L66;
        if (this.height == int2) goto L308;
          L66:
        this.width = int;
        this.height = int2;
        org/lwjgl/opengl/GL33C.glBindTexture(3553, this.color);
        org/lwjgl/opengl/GL33C.glTexImage2D(3553, 0, 32856, int, int2, 0, 6408, 5121, ((java/nio/ByteBuffer) null));
        org/lwjgl/opengl/GL33C.glTexParameteri(3553, 10241, 9728);
        org/lwjgl/opengl/GL33C.glTexParameteri(3553, 10240, 9728);
        org/lwjgl/opengl/GL33C.glBindTexture(3553, 0);
        org/lwjgl/opengl/GL33C.glBindRenderbuffer(36161, this.depth);
        org/lwjgl/opengl/GL33C.glRenderbufferStorage(36161, 35056, int, int2);
        org/lwjgl/opengl/GL33C.glBindRenderbuffer(36161, 0);
        org/lwjgl/opengl/GL33C.glBindFramebuffer(36160, this.fbo);
        org/lwjgl/opengl/GL33C.glFramebufferTexture2D(36160, 36064, 3553, this.color, 0);
        org/lwjgl/opengl/GL33C.glFramebufferRenderbuffer(36160, 33306, 36161, this.depth);
        i3 = org/lwjgl/opengl/GL33C.glCheckFramebufferStatus(36160);
        if (i3 == 36053) goto L239;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(i3)]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(i3)]);
          L239:
        i4 = 0;
          L242:
        if (i4 >= 3) goto L301;
        org/lwjgl/opengl/GL33C.glBindBuffer(35051, this.pbo[i4]);
        org/lwjgl/opengl/GL33C.glBufferData(35051, (long) int * (long) int2 * 4, 35041);
        this.pboW[i4] = 0;
        this.pboH[i4] = 0;
        i4 += 1;
        goto L242;
          L301:
        org/lwjgl/opengl/GL33C.glBindBuffer(35051, 0);
          L308:
        return;
    }
    
    private /*syn*/ String lambda$recreateTexture$0() {
            // stack=1 locals=1 len=4
        return [lambda: makeConcatWithConstants(this.label)];
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=9
        new java/util/ArrayList();
        dusk/NvgCanvas.fontData = new java/util/ArrayList();
        new dusk/NvgCanvas$GlState();
        dusk/NvgCanvas.state = new dusk/NvgCanvas$GlState();
        return;
    }
}
