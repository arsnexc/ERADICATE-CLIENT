// === dev/sober/gui/BrandTextures   (dev/sober/gui/BrandTextures.class)
final class BrandTextures extends java/lang/Object {
    private static final Map CACHE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static BrandTextures$Sprite get(String s) {
            // stack=2 locals=2 len=13
        o1 = dev/sober/gui/BrandTextures.levels(s);
        if (o1.isEmpty() == 0) goto L18;
        goto L28;
          L18:
          L28:
        return ((dev/sober/gui/BrandTextures$Sprite) o1.get(0));
    }
    
    static BrandTextures$Sprite fit(String s, float float) {
            // stack=2 locals=6 len=37
        o2 = dev/sober/gui/BrandTextures.levels(s);
        if (o2.isEmpty() == 0) goto L16;
        return null;
          L16:
        o3 = ((dev/sober/gui/BrandTextures$Sprite) o2.get(0));
        o4 = o2.iterator();
          L35:
        if (o4.hasNext() == 0) goto L82;
        o5 = ((dev/sober/gui/BrandTextures$Sprite) o4.next());
        if (Float.compare((float) java/lang/Math.max(o5.width(), o5.height()), float) < 0) goto L79;
        o3 = o5;
          L79:
        goto L35;
          L82:
        return o3;
    }
    
    private static List levels(String s) {
            // stack=6 locals=8 len=100
        o1 = ((java/util/List) dev/sober/gui/BrandTextures.CACHE.get(s));
        if (o1 == null) goto L19;
        return o1;
          L19:
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = net/minecraft/class_310.method_1551().method_1478().open(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s)]));
        o4 = net/minecraft/class_1011.method_4309(o3);
        i5 = 0;
          L59:
        o6 = net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s, i5)]);
        new dev/sober/gui/BrandTextures$Sprite(o6, o4.method_4307(), o4.method_4323());
        o2.add(new dev/sober/gui/BrandTextures$Sprite(o6, o4.method_4307(), o4.method_4323()));
        if (o4.method_4307() < 48) goto L134;
        if (o4.method_4323() < 48) goto L134;
        if (i5 >= 4) goto L134;
        goto L135;
          L134:
          L135:
        o7 = null;
        dev/sober/gui/Smooth.register(o6, o4);
        if (o7 != null) goto L152;
        goto L162;
          L152:
        o4 = o7;
        i5 += 1;
        goto L59;
          L162:
        if (o3 == null) goto L198;
        o3.close();
        goto L198;
        o4 = dev/sober/gui/BrandTextures.half(o4);
        if (o3 == null) goto L195;
        o3.close();
        goto L195;
        i5 = <stack-empty>;
        o4.addSuppressed(i5);
          L195:
        throw o4;
          L198:
        goto L214;
        o3 = <stack-empty>;
        dev/sober/SoberClient.LOG.warn('Could not load SoberClient texture {}', s, o3);
          L214:
        dev/sober/gui/BrandTextures.CACHE.put(s, o2);
        return o2;
    }
    
    private static class_1011 half(class_1011 class_1011) {
            // stack=6 locals=18 len=180
        i1 = java/lang/Math.max(1, class_1011.method_4307() / 2);
        i2 = java/lang/Math.max(1, class_1011.method_4323() / 2);
        new net/minecraft/class_1011(i1, i2, 0);
        o3 = new net/minecraft/class_1011(i1, i2, 0);
        i4 = 0;
          L36:
        if (i4 >= i2) goto L306;
        i5 = 0;
          L45:
        if (i5 >= i1) goto L300;
        l6 = 0L;
        l8 = 0L;
        l10 = 0L;
        l12 = 0L;
        i14 = 0;
          L66:
        if (i14 >= 2) goto L200;
        i15 = 0;
          L75:
        if (i15 >= 2) goto L194;
        i16 = class_1011.method_61940(java/lang/Math.min(class_1011.method_4307() - 1, i5 * 2 + i15), java/lang/Math.min(class_1011.method_4323() - 1, i4 * 2 + i14));
        i17 = i16 >>> 24;
        l6 = l6 + (long) i17;
        l8 = l8 + (long) i16 >> 16 & 255 * (long) i17;
        l10 = l10 + (long) i16 >> 8 & 255 * (long) i17;
        l12 = l12 + (long) i16 & 255 * (long) i17;
        i15 += 1;
        goto L75;
          L194:
        i14 += 1;
        goto L66;
          L200:
        i14 = (int) l6 / 4;
        // lcmp l6 <=> 0L
        if (cmp != 0) goto L220;
        goto L226;
          L220:
          L226:
        i15 = (int) l8 / l6;
        // lcmp l6 <=> 0L
        if (cmp != 0) goto L239;
        goto L245;
          L239:
          L245:
        i16 = (int) l10 / l6;
        // lcmp l6 <=> 0L
        if (cmp != 0) goto L258;
        goto L264;
          L258:
          L264:
        i17 = (int) l12 / l6;
        o3.method_61941(i5, i4, i14 << 24 | i15 << 16 | i16 << 8 | i17);
        i5 += 1;
        goto L45;
          L300:
        i4 += 1;
        goto L36;
          L306:
        return o3;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/HashMap();
        dev/sober/gui/BrandTextures.CACHE = new java/util/HashMap();
        return;
    }
}
