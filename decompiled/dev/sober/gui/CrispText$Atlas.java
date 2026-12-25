// === dev/sober/gui/CrispText$Atlas   (dev/sober/gui/CrispText$Atlas.class)
final class CrispText$Atlas extends java/lang/Object {
    final Font font;
    final int pixels;
    final int size;
    final float extra;
    final int[] boost;
    final List pages;
    final Int2ObjectOpenHashMap glyphs;
    final Int2FloatOpenHashMap advances;
     int x;
     int y;
     int row;
     long used;
    
     void <init>(Font font, int int, float float) {
            // stack=8 locals=7 len=85
        super();
        256.boost = new prim array;
        new java/util/ArrayList();
        this.pages = new java/util/ArrayList();
        new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap();
        this.glyphs = new it/unimi/dsi/fastutil/ints/Int2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/ints/Int2FloatOpenHashMap();
        this.advances = new it/unimi/dsi/fastutil/ints/Int2FloatOpenHashMap();
        this.font = font;
        this.pixels = int;
        if (int > 20) goto L69;
        goto L84;
          L69:
        if (int > 48) goto L81;
        goto L84;
          L81:
          L84:
        512.size = 1024;
        this.extra = float * (float) int;
        if (int > 12) goto L107;
        goto L132;
          L107:
        if (int > 24) goto L119;
        goto L132;
          L119:
        if (int > 40) goto L131;
        goto L132;
          L131:
          L132:
        d4 = 1.0;
        i6 = 0;
          L137:
        if (i6 >= 256) goto L178;
        this.boost[i6] = (int) java/lang/Math.round(255.0 * java/lang/Math.pow((double) i6 / 255.0, d4));
        i6 += 1;
        goto L137;
          L178:
        return;
    }
    
     float advance(int int) {
            // stack=4 locals=4 len=41
        if (this.advances.containsKey(int) == 0) goto L20;
        return this.advances.get(int);
          L20:
        o2 = this.font.createGlyphVector(dev/sober/gui/CrispText.RENDER, java/lang/Character.toChars(int));
        if (o2.getNumGlyphs() != 0) goto L46;
        goto L54;
          L46:
          L54:
        f3 = o2.getGlyphMetrics(0).getAdvance();
        this.advances.put(int, f3 + this.extra);
        return f3 + this.extra;
    }
    
     CrispText$Glyph glyph(int int, int int2) {
            // stack=3 locals=5 len=29
        i3 = int * 4 + int2;
        o4 = ((dev/sober/gui/CrispText$Glyph) this.glyphs.get(i3));
        if (o4 == null) goto L27;
        return o4;
          L27:
        o4 = this.rasterize(int, int2);
        this.glyphs.put(i3, o4);
        return o4;
    }
    
    private CrispText$Glyph rasterize(int int, int int2) {
            // stack=10 locals=13 len=255
        o3 = this.font.createGlyphVector(dev/sober/gui/CrispText.RENDER, java/lang/Character.toChars(int));
        f4 = (float) int2 / 4.0;
        o5 = o3.getPixelBounds(dev/sober/gui/CrispText.RENDER, f4, 0.0f);
        if (o5.width <= 0) goto L504;
        if (o5.height <= 0) goto L504;
        i6 = o5.width + 2;
        i7 = o5.height + 2;
        if (i6 > this.size) goto L489;
        if (i7 > this.size) goto L489;
        new java/awt/image/BufferedImage(i6, i7, 2);
        o8 = new java/awt/image/BufferedImage(i6, i7, 2);
        o9 = o8.createGraphics();
        o9.setRenderingHint(java/awt/RenderingHints.KEY_TEXT_ANTIALIASING, java/awt/RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        o9.setRenderingHint(java/awt/RenderingHints.KEY_ANTIALIASING, java/awt/RenderingHints.VALUE_ANTIALIAS_ON);
        o9.setRenderingHint(java/awt/RenderingHints.KEY_FRACTIONALMETRICS, java/awt/RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        o9.setRenderingHint(java/awt/RenderingHints.KEY_RENDERING, java/awt/RenderingHints.VALUE_RENDER_QUALITY);
        o9.setColor(java/awt/Color.WHITE);
        o9.drawGlyphVector(o3, f4 + 1.0f - (float) o5.x, (float) 1 - o5.y);
        o9.dispose();
        if (this.x + i6 <= this.size) goto L226;
        this.x = 0;
        this.y = this.y + this.row;
        this.row = 0;
          L226:
        if (this.pages.isEmpty() != 0) goto L252;
        if (this.y + i7 <= this.size) goto L307;
          L252:
        dev/sober/gui/CrispText.counter = dev/sober/gui/CrispText.counter + 1;
        new dev/sober/gui/CrispText$Page(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/gui/CrispText.counter)]), this.size);
        this.pages.add(new dev/sober/gui/CrispText$Page(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(dev/sober/gui/CrispText.counter)]), this.size));
        this.x = 0;
        this.y = 0;
        this.row = 0;
          L307:
        o10 = ((dev/sober/gui/CrispText$Page) this.pages.get(this.pages.size() - 1));
        i11 = 0;
          L335:
        if (i11 >= i7) goto L410;
        i12 = 0;
          L345:
        if (i12 >= i6) goto L404;
        o10.image.method_61941(this.x + i12, this.y + i11, this.boost[o8.getRGB(i12, i11) >>> 24] << 24 | 16777215);
        i12 += 1;
        goto L345;
          L404:
        i11 += 1;
        goto L335;
          L410:
        o10.dirty = 1;
        new dev/sober/gui/CrispText$Glyph(this.pages.size() - 1, this.x, this.y, i6, i7, o5.x - 1, o5.y - 1);
        i11 = new dev/sober/gui/CrispText$Glyph(this.pages.size() - 1, this.x, this.y, i6, i7, o5.x - 1, o5.y - 1);
        this.x = this.x + i6;
        this.row = java/lang/Math.max(this.row, i7);
        return i11;
          L489:
        new dev/sober/gui/CrispText$Glyph(1, 0, 0, 0, 0, 0, 0);
        return new dev/sober/gui/CrispText$Glyph(1, 0, 0, 0, 0, 0, 0);
          L504:
        new dev/sober/gui/CrispText$Glyph(1, 0, 0, 0, 0, 0, 0);
        return new dev/sober/gui/CrispText$Glyph(1, 0, 0, 0, 0, 0, 0);
    }
    
     void close() {
            // stack=2 locals=3 len=21
        o1 = this.pages.iterator();
          L10:
        if (o1.hasNext() == 0) goto L45;
        o2 = ((dev/sober/gui/CrispText$Page) o1.next());
        net/minecraft/class_310.method_1551().method_1531().method_4615(o2.id);
        goto L10;
          L45:
        this.pages.clear();
        return;
    }
}
