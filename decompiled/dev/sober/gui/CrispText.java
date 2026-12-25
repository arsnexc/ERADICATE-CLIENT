// === dev/sober/gui/CrispText   (dev/sober/gui/CrispText.class)
final class CrispText extends java/lang/Object {
    private static final int PHASES;
    private static final int PAD;
    private static final int MAX_ATLASES;
    private static final FontRenderContext RENDER;
    private static final Map FONTS;
    private static final Map ATLASES;
    private static final Map METRICS;
    private static int counter;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static Font base(String s) {
            // stack=3 locals=1 len=6
        return ((java/awt/Font) dev/sober/gui/CrispText.FONTS.computeIfAbsent(s, [lambda: apply()]));
    }
    
    private static CrispText$Atlas atlas(String s, int int, float float) {
            // stack=5 locals=5 len=38
        o3 = [lambda: makeConcatWithConstants(s, int, float)];
        o4 = ((dev/sober/gui/CrispText$Atlas) dev/sober/gui/CrispText.ATLASES.get(o3));
        if (o4 != null) goto L76;
        if (dev/sober/gui/CrispText.ATLASES.size() < 24) goto L44;
        dev/sober/gui/CrispText.evict();
          L44:
        new dev/sober/gui/CrispText$Atlas(dev/sober/gui/CrispText.base(s).deriveFont((float) int), int, float);
        o4 = new dev/sober/gui/CrispText$Atlas(dev/sober/gui/CrispText.base(s).deriveFont((float) int), int, float);
        dev/sober/gui/CrispText.ATLASES.put(o3, o4);
          L76:
        o4.used = java/lang/System.currentTimeMillis();
        return o4;
    }
    
    private static void evict() {
            // stack=4 locals=4 len=32
        l0 = java/lang/System.currentTimeMillis();
        o2 = dev/sober/gui/CrispText.ATLASES.entrySet().iterator();
          L18:
        if (o2.hasNext() == 0) goto L84;
        if (dev/sober/gui/CrispText.ATLASES.size() < 24) goto L84;
        o3 = ((dev/sober/gui/CrispText$Atlas) ((java/util/Map$Entry) o2.next()).getValue());
        // lcmp l0 - o3.used <=> 2000
        if (cmp < 0) goto L81;
        o3.close();
        o2.remove();
          L81:
        goto L18;
          L84:
        return;
    }
    
    private static CrispText$Atlas metrics(String s, float float) {
            // stack=4 locals=2 len=10
        return ((dev/sober/gui/CrispText$Atlas) dev/sober/gui/CrispText.METRICS.computeIfAbsent([lambda: makeConcatWithConstants(s, float)], [lambda: apply(s, float)]));
    }
    
    static boolean canDisplay(String s, String s2) {
            // stack=2 locals=2 len=15
        s2 = 'xuong-regular.ttf';
        if (s.isEmpty() != 0) goto L22;
        if (dev/sober/gui/CrispText.base(s2).canDisplayUpTo(s) != 1) goto L26;
          L22:
        goto L27;
          L26:
          L27:
        return 0;
    }
    
    private static float vanillaScale(float float) {
            // stack=2 locals=1 len=4
        return float / 8.0;
    }
    
    static float width(String s, String s2, float float, float float2) {
            // stack=3 locals=8 len=54
        s2 = 'xuong-regular.ttf';
        if (s.isEmpty() == 0) goto L12;
        return 0.0f;
          L12:
        if (dev/sober/gui/CrispText.canDisplay(s, 'xuong-regular.ttf') != 0) goto L38;
        return (float) net/minecraft/class_310.method_1551().field_1772.method_1727(s) * dev/sober/gui/CrispText.vanillaScale(float);
          L38:
        o4 = dev/sober/gui/CrispText.metrics(s2, float2);
        f5 = 0.0f;
        i6 = 0;
          L51:
        if (i6 >= s.length()) goto L93;
        i7 = s.codePointAt(i6);
        f5 = f5 + o4.advance(i7);
        i6 = i6 + java/lang/Character.charCount(i7);
        goto L51;
          L93:
        return f5 / 100.0 * float;
    }
    
    static void draw(class_332 class_332, String s, String s2, float float, float float2, float float3, float float4, int int) {
            // stack=14 locals=26 len=266
        s2 = 'xuong-regular.ttf';
        if (dev/sober/gui/CrispText.canDisplay(s, 'xuong-regular.ttf') != 0) goto L94;
        if (s.isEmpty() != 0) goto L93;
        if (int >>> 24 == 0) goto L93;
        f8 = dev/sober/gui/CrispText.vanillaScale(float3);
        o9 = class_332.method_51448();
        o9.pushMatrix();
        o9.translate(float, float2 - 7.0 * f8);
        o9.scale(f8, f8);
        class_332.method_51433(net/minecraft/class_310.method_1551().field_1772, s, 0, 0, int, 0);
        o9.popMatrix();
          L93:
        return;
          L94:
        if (s.isEmpty() != 0) goto L556;
        if (int >>> 24 == 0) goto L556;
        f8 = class_332.method_51448();
        o9 = dev/sober/gui/Smooth.pixelsPerUnit(class_332);
        i10 = java/lang/Math.max(6, java/lang/Math.round(float3 * o9));
        o11 = dev/sober/gui/CrispText.atlas(s2, i10, float4);
        o12 = net/minecraft/class_310.method_1551().method_22683();
        f13 = (float) o12.method_4506() / (float) java/lang/Math.max(1, o12.method_4502());
        new org/joml/Vector2f();
        o14 = f8.transformPosition(float, float2, new org/joml/Vector2f());
        f15 = o14.x * f13;
        i16 = java/lang/Math.round(o14.y * f13);
        i17 = s.codePointCount(0, s.length());
        /* new dev/sober/gui/CrispText$Glyph[] */
        o18 = new array;
        o19 = new prim array;
        f20 = f15;
        i21 = 0;
        i22 = 0;
          L247:
        if (i22 >= s.length()) goto L339;
        i23 = s.codePointAt(i22);
        i22 = i22 + java/lang/Character.charCount(i23);
        i24 = (int) java/lang/Math.floor((double) f20);
        i25 = java/lang/Math.min(3, (int) f20 - (float) i24 * 4.0);
        o18[i21] = o11.glyph(i23, i25);
        o19[i21] = i24;
        f20 = f20 + o11.advance(i23);
        i21 += 1;
        goto L247;
          L339:
        i22 = o11.pages.iterator();
          L351:
        if (i22.hasNext() == 0) goto L398;
        i23 = ((dev/sober/gui/CrispText$Page) i22.next());
        if (i23.dirty == 0) goto L395;
        i23.texture.method_4524();
        i23.dirty = 0;
          L395:
        goto L351;
          L398:
        f8.pushMatrix();
        f8.identity();
        f8.scale(1.0f / f13, 1.0f / f13);
        i22 = 0;
          L427:
        if (i22 >= i21) goto L550;
        i23 = o18[i22];
        if (i23.page() < 0) goto L544;
        i24 = ((dev/sober/gui/CrispText$Page) o11.pages.get(i23.page())).id;
        class_332.method_25293(net/minecraft/class_10799.field_56883, i24, o19[i22] + i23.left(), i16 + i23.top(), (float) i23.u(), (float) i23.v(), i23.w(), i23.h(), i23.w(), i23.h(), o11.size, o11.size, int);
          L544:
        i22 += 1;
        goto L427;
          L550:
        f8.popMatrix();
          L556:
        return;
    }
    
    private static /*syn*/ CrispText$Atlas lambda$metrics$1(String s, float float, String s2) {
            // stack=5 locals=3 len=10
        new dev/sober/gui/CrispText$Atlas(dev/sober/gui/CrispText.base(s).deriveFont(100.0), 100, float);
        return new dev/sober/gui/CrispText$Atlas(dev/sober/gui/CrispText.base(s).deriveFont(100.0), 100, float);
    }
    
    private static /*syn*/ Font lambda$base$0(String s) {
            // stack=5 locals=4 len=43
        o1 = net/minecraft/class_310.method_1551().method_1478().open(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s)]));
        o2 = java/awt/Font.createFont(0, o1);
        if (o1 == null) goto L38;
        o1.close();
          L38:
        return o2;
        o2 = <stack-empty>;
        if (o1 == null) goto L58;
        o1.close();
        goto L58;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L58:
        throw o2;
        o1 = <stack-empty>;
        dev/sober/SoberClient.LOG.warn('Could not load {} for crisp text', s, o1);
        new java/awt/Font('SansSerif', 1, 12);
        return new java/awt/Font('SansSerif', 1, 12);
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=20
        new java/awt/font/FontRenderContext(null, 1, 1);
        dev/sober/gui/CrispText.RENDER = new java/awt/font/FontRenderContext(null, 1, 1);
        new java/util/HashMap();
        dev/sober/gui/CrispText.FONTS = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/CrispText.ATLASES = new java/util/HashMap();
        new java/util/HashMap();
        dev/sober/gui/CrispText.METRICS = new java/util/HashMap();
        return;
    }
}
