// === dev/sober/util/LightLeak   (dev/sober/util/LightLeak.class)
final class LightLeak extends java/lang/Object {
    private static final Long2ObjectLinkedOpenHashMap BLOCK;
    private static final Long2ObjectLinkedOpenHashMap SKY;
    private static final Long2LongOpenHashMap WHEN;
    private static final ArrayDeque FRESH;
    private static final Long2ObjectOpenHashMap CHANGED;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static synchronized void clear() {
            // stack=1 locals=0 len=9
        dev/sober/util/LightLeak.BLOCK.clear();
        dev/sober/util/LightLeak.SKY.clear();
        dev/sober/util/LightLeak.WHEN.clear();
        dev/sober/util/LightLeak.FRESH.clear();
        return;
    }
    
    static synchronized void update(int int, int int2, class_6606 class_6606, int int3) {
            // stack=6 locals=18 len=285
        o4 = class_6606.method_38610();
        o5 = class_6606.method_38608();
        i6 = 0;
        l7 = java/lang/System.currentTimeMillis();
        i9 = o5.nextSetBit(0);
          L28:
        if (i9 < 0) goto L366;
        if (i6 >= o4.size()) goto L366;
        i10 = int3 - 1 + i9;
        if (i10 * 16 >= 16) goto L349;
        if (i10 >= -4) goto L73;
        goto L349;
          L73:
        l11 = net/minecraft/class_4076.method_18685(int, i10, int2);
        o13 = (([B) (([B) o4.get(i6)).clone());
        o14 = (([B) dev/sober/util/LightLeak.BLOCK.get(l11));
        o15 = new prim array;
        if (o14 == null) goto L231;
        new it/unimi/dsi/fastutil/longs/LongArrayList();
        o16 = new it/unimi/dsi/fastutil/longs/LongArrayList();
        i17 = 0;
          L137:
        if (i17 >= 4096) goto L224;
        if (o16.size() >= 400) goto L224;
        if (dev/sober/util/LightLeak.nib(o14, i17) == dev/sober/util/LightLeak.nib(o13, i17)) goto L218;
        o16.add(net/minecraft/class_2338.method_10064(int * 16 + i17 & 15, i10 * 16 + i17 >> 8 & 15, int2 * 16 + i17 >> 4 & 15));
          L218:
        i17 += 1;
        goto L137;
          L224:
        o15 = o16.toLongArray();
          L231:
        dev/sober/util/LightLeak.BLOCK.putAndMoveToLast(l11, o13);
        dev/sober/util/LightLeak.WHEN.put(l11, l7);
        new prim array[0] = l11;
        new prim array[1] = l7;
        if (o14 != null) goto L282;
        goto L286;
          L282:
          L286:
        2[-1] = (long) o15.length;
        new prim array.addLast(new prim array);
        dev/sober/util/LightLeak.CHANGED.put(l11, o15);
          L301:
        if (dev/sober/util/LightLeak.BLOCK.size() <= 6000) goto L349;
        o16 = dev/sober/util/LightLeak.BLOCK.firstLongKey();
        dev/sober/util/LightLeak.BLOCK.removeFirst();
        dev/sober/util/LightLeak.WHEN.remove(o16);
        dev/sober/util/LightLeak.CHANGED.remove(o16);
        goto L301;
          L349:
        i9 = o5.nextSetBit(i9 + 1);
        i6 += 1;
        goto L28;
          L366:
        i9 = class_6606.method_38606();
        i10 = class_6606.method_38601();
        i6 = 0;
        l11 = i10.nextSetBit(0);
          L389:
        if (l11 < 0) goto L505;
        if (i6 >= i9.size()) goto L505;
        i12 = int3 - 1 + l11;
        if (i12 * 16 >= 16) goto L488;
        if (i12 >= -4) goto L434;
        goto L488;
          L434:
        dev/sober/util/LightLeak.SKY.putAndMoveToLast(net/minecraft/class_4076.method_18685(int, i12, int2), (([B) (([B) i9.get(i6)).clone()));
          L466:
        if (dev/sober/util/LightLeak.SKY.size() <= 6000) goto L488;
        dev/sober/util/LightLeak.SKY.removeFirst();
        goto L466;
          L488:
        l11 = i10.nextSetBit(l11 + 1);
        i6 += 1;
        goto L389;
          L505:
        l11 = class_6606.method_38609();
        i12 = l11.nextSetBit(0);
          L519:
        if (i12 < 0) goto L600;
        o13 = int3 - 1 + i12;
        if (o13 * 16 >= 16) goto L586;
        if (o13 >= -4) goto L552;
        goto L586;
          L552:
        o14 = net/minecraft/class_4076.method_18685(int, o13, int2);
        o14.putAndMoveToLast(2048, new prim array);
        dev/sober/util/LightLeak.WHEN.put(o14, l7);
          L586:
        i12 = l11.nextSetBit(i12 + 1);
        goto L519;
          L600:
        return;
    }
    
    private static int nib(byte[] byteArr, int int) {
            // stack=3 locals=3 len=20
        i2 = byteArr[int >> 1];
        if (int & 1 != 0) goto L19;
        goto L25;
          L19:
          L25:
        return i2 >> 4 & 15;
    }
    
    static synchronized long[] changed(long long) {
            // stack=3 locals=3 len=12
        o2 = (([J) dev/sober/util/LightLeak.CHANGED.get(long));
        if (o2 != null) goto L21;
        goto L22;
          L21:
          L22:
        return o2;
    }
    
    static synchronized int sky(int int, int int2, int int3) {
            // stack=5 locals=4 len=36
        o3 = (([B) dev/sober/util/LightLeak.SKY.get(net/minecraft/class_4076.method_18685(int >> 4, int2 >> 4, int3 >> 4)));
        if (o3 != null) goto L28;
        return 1;
          L28:
        return dev/sober/util/LightLeak.nib(o3, int2 & 15 << 8 | int3 & 15 << 4 | int & 15);
    }
    
    static synchronized int block(int int, int int2, int int3) {
            // stack=5 locals=6 len=54
        o3 = (([B) dev/sober/util/LightLeak.BLOCK.get(net/minecraft/class_4076.method_18685(int >> 4, int2 >> 4, int3 >> 4)));
        if (o3 != null) goto L28;
        return 1;
          L28:
        i4 = int2 & 15 << 8 | int3 & 15 << 4 | int & 15;
        i5 = o3[i4 >> 1];
        if (i4 & 1 != 0) goto L72;
        goto L79;
          L72:
          L79:
        return i5 >> 4 & 15;
    }
    
    static synchronized List fresh() {
            // stack=3 locals=1 len=9
        new java/util/ArrayList(dev/sober/util/LightLeak.FRESH);
        o0 = new java/util/ArrayList(dev/sober/util/LightLeak.FRESH);
        dev/sober/util/LightLeak.FRESH.clear();
        return o0;
    }
    
    static synchronized long when(long long) {
            // stack=3 locals=2 len=4
        return dev/sober/util/LightLeak.WHEN.get(long);
    }
    
    static synchronized long[] sections() {
            // stack=1 locals=0 len=4
        return dev/sober/util/LightLeak.BLOCK.keySet().toLongArray();
    }
    
    static synchronized int size() {
            // stack=1 locals=0 len=3
        return dev/sober/util/LightLeak.BLOCK.size();
    }
    
    static String what(int int) {
            // stack=1 locals=1 len=17
        switch (int) {
          // (switch bodies unparsed)
        }
          L76:
        goto L112;
          L81:
        goto L112;
          L86:
        goto L112;
          L91:
        goto L112;
          L96:
        goto L112;
          L101:
        goto L112;
          L106:
          L112:
        return [lambda: makeConcatWithConstants(int)];
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=21
        new it/unimi/dsi/fastutil/longs/Long2ObjectLinkedOpenHashMap();
        dev/sober/util/LightLeak.BLOCK = new it/unimi/dsi/fastutil/longs/Long2ObjectLinkedOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2ObjectLinkedOpenHashMap();
        dev/sober/util/LightLeak.SKY = new it/unimi/dsi/fastutil/longs/Long2ObjectLinkedOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2LongOpenHashMap();
        dev/sober/util/LightLeak.WHEN = new it/unimi/dsi/fastutil/longs/Long2LongOpenHashMap();
        new java/util/ArrayDeque();
        dev/sober/util/LightLeak.FRESH = new java/util/ArrayDeque();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        dev/sober/util/LightLeak.CHANGED = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        return;
    }
}
