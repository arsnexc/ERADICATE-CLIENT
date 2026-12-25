// === dev/sober/util/SeedCarvers   (dev/sober/util/SeedCarvers.class)
final class SeedCarvers extends java/lang/Object {
    private static final ExecutorService WORKER;
    private static final Long2ObjectOpenHashMap CHUNKS;
    private static final Set PENDING;
    private static long forSeed;
    private static boolean warned;
    private static final class_5539 OVERWORLD;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static class_6643 in(int int, int int2) {
            // stack=8 locals=7 len=69
        if (dev/sober/util/SeedWorld.ready() == 0) goto L15;
        if (net/minecraft/class_310.method_1551().field_1687 != null) goto L17;
          L15:
        return null;
          L17:
        l2 = net/minecraft/class_1923.method_8331(int, int2);
        o4 = dev/sober/util/SeedCarvers.CHUNKS;
        synchronized (dev/sober/util/SeedCarvers.CHUNKS) { /* ... */ }
        // lcmp dev/sober/util/SeedCarvers.forSeed <=> dev/sober/util/SeedWorld.seed()
        if (cmp == 0) goto L60;
        dev/sober/util/SeedCarvers.forSeed = dev/sober/util/SeedWorld.seed();
        dev/sober/util/SeedCarvers.CHUNKS.clear();
        dev/sober/util/SeedCarvers.PENDING.clear();
          L60:
        o5 = ((net/minecraft/class_6643) dev/sober/util/SeedCarvers.CHUNKS.get(l2));
        if (o5 == null) goto L83;
        return o4;
          L83:
        goto L97;
        o6 = o4;
        throw o6;
          L97:
        if (dev/sober/util/SeedCarvers.PENDING.size() >= 4000) goto L162;
        if (dev/sober/util/SeedCarvers.PENDING.add(java/lang/Long.valueOf(l2)) == 0) goto L162;
        o4 = net/minecraft/class_310.method_1551().field_1687.method_30349();
        o5 = dev/sober/util/SeedWorld.seed();
        dev/sober/util/SeedCarvers.WORKER.execute([lambda: run(int, int2, o5, o4, l2)]);
          L162:
        return null;
    }
    
    static boolean cut(int int, int int2, int int3) {
            // stack=5 locals=4 len=30
        o3 = dev/sober/util/SeedCarvers.in(int >> 4, int3 >> 4);
        if (o3 == null) goto L47;
        if (int2 < -64) goto L47;
        if (int2 >= 320) goto L47;
        if (o3.method_38868(int & 15, int2, int3 & 15) == 0) goto L47;
        goto L48;
          L47:
          L48:
        return 0;
    }
    
    static class_6643 carve(int int, int int2, long long, class_5455 class_5455) {
            // stack=8 locals=23 len=187
        o5 = dev/sober/util/SeedWorld.generator();
        o6 = dev/sober/util/SeedWorld.noise();
        new net/minecraft/class_1923(int, int2);
        o7 = new net/minecraft/class_1923(int, int2);
        new net/minecraft/class_2839(o7, net/minecraft/class_2843.field_12950, dev/sober/util/SeedCarvers.OVERWORLD, net/minecraft/class_11897.method_74159(class_5455), null);
        o8 = new net/minecraft/class_2839(o7, net/minecraft/class_2843.field_12950, dev/sober/util/SeedCarvers.OVERWORLD, net/minecraft/class_11897.method_74159(class_5455), null);
        o9 = o8.method_12006();
        i10 = 0;
          L54:
        if (i10 >= 13) goto L164;
        if (i10 >= o9.length) goto L164;
        o11 = o9[i10];
        i12 = 0;
          L79:
        if (i12 >= 16) goto L158;
        i13 = 0;
          L89:
        if (i13 >= 16) goto L152;
        i14 = 0;
          L99:
        if (i14 >= 16) goto L146;
        if (i10 >= 4) goto L129;
        goto L135;
          L129:
          L135:
        i14.method_12256(i12, i13, net/minecraft/class_2246.field_28888.method_9564(), net/minecraft/class_2246.field_10340.method_9564(), 0);
        i14 += 1;
        goto L99;
          L146:
        i13 += 1;
        goto L89;
          L152:
        i12 += 1;
        goto L79;
          L158:
        i10 += 1;
        goto L54;
          L164:
        i10 = o8.method_28510();
        o11 = net/minecraft/class_6350.method_36381([lambda: computeFluid()]);
        new net/minecraft/class_5873(o5, class_5455, dev/sober/util/SeedCarvers.OVERWORLD, null, o6, null);
        i12 = new net/minecraft/class_5873(o5, class_5455, dev/sober/util/SeedCarvers.OVERWORLD, null, o6, null);
        new net/minecraft/class_5820(net/minecraft/class_6673.method_39001());
        new net/minecraft/class_2919(new net/minecraft/class_5820(net/minecraft/class_6673.method_39001()));
        i13 = new net/minecraft/class_2919(new net/minecraft/class_5820(net/minecraft/class_6673.method_39001()));
        i14 = [lambda: apply(o5, o6)];
        i15 = -8;
          L235:
        if (i15 > 8) goto L430;
        i16 = -8;
          L246:
        if (i16 > 8) goto L424;
        new net/minecraft/class_1923(int + i15, int2 + i16);
        o17 = new net/minecraft/class_1923(int + i15, int2 + i16);
        o18 = o5.method_12098().method_38109(net/minecraft/class_5742.method_33100(o17.method_8326()), 0, net/minecraft/class_5742.method_33100(o17.method_8328()), o6.method_42371());
        i19 = 0;
        o20 = ((net/minecraft/class_1959) o18.comp_349()).method_30970().method_30976().iterator();
          L328:
        if (o20.hasNext() == 0) goto L418;
        o21 = ((net/minecraft/class_6880) o20.next());
        o22 = ((net/minecraft/class_2922) o21.comp_349());
        i13.method_12663(long + (long) i19, o17.field_9181, o17.field_9180);
        if (o22.method_12669(i13) == 0) goto L412;
        o22.method_12668(i12, o8, i14, i13, o11, o17, i10);
          L412:
        i19 += 1;
        goto L328;
          L418:
        i16 += 1;
        goto L246;
          L424:
        i15 += 1;
        goto L235;
          L430:
        return i10;
    }
    
    private static /*syn*/ class_6880 lambda$carve$3(class_3754 class_3754, class_7138 class_7138, class_2338 class_2338) {
            // stack=5 locals=3 len=15
        return class_3754.method_12098().method_38109(net/minecraft/class_5742.method_33100(class_2338.method_10263()), net/minecraft/class_5742.method_33100(class_2338.method_10264()), net/minecraft/class_5742.method_33100(class_2338.method_10260()), class_7138.method_42371());
    }
    
    private static /*syn*/ class_6350$class_6351 lambda$carve$2(int int, int int2, int int3) {
            // stack=4 locals=3 len=7
        new net/minecraft/class_6350$class_6351(-2147483648, net/minecraft/class_2246.field_10124.method_9564());
        return new net/minecraft/class_6350$class_6351(-2147483648, net/minecraft/class_2246.field_10124.method_9564());
    }
    
    private static /*syn*/ void lambda$in$1(int int, int int2, long long, class_5455 class_5455, long long2) {
            // stack=5 locals=11 len=63
        o7 = dev/sober/util/SeedCarvers.carve(int, int2, long, class_5455);
        o8 = dev/sober/util/SeedCarvers.CHUNKS;
        synchronized (dev/sober/util/SeedCarvers.CHUNKS) { /* ... */ }
        // lcmp dev/sober/util/SeedCarvers.forSeed <=> long
        if (cmp != 0) goto L54;
        if (dev/sober/util/SeedCarvers.CHUNKS.size() <= 6000) goto L43;
        dev/sober/util/SeedCarvers.CHUNKS.clear();
          L43:
        dev/sober/util/SeedCarvers.CHUNKS.put(long2, o7);
          L54:
        goto L68;
        o9 = o8;
        throw o9;
          L68:
        dev/sober/util/SeedCarvers.PENDING.remove(java/lang/Long.valueOf(long2));
        goto L146;
        o7 = o8;
        if (dev/sober/util/SeedCarvers.warned != 0) goto L110;
        dev/sober/util/SeedCarvers.warned = 1;
        dev/sober/SoberClient.LOG.warn('Seed carvers failed', o7);
          L110:
        dev/sober/util/SeedCarvers.PENDING.remove(java/lang/Long.valueOf(long2));
        goto L146;
        o10 = <stack-empty>;
        dev/sober/util/SeedCarvers.PENDING.remove(java/lang/Long.valueOf(long2));
        throw o10;
          L146:
        return;
    }
    
    private static /*syn*/ Thread lambda$static$0(Runnable runnable) {
            // stack=4 locals=2 len=14
        new java/lang/Thread(runnable, 'Sober seed carvers');
        o1 = new java/lang/Thread(runnable, 'Sober seed carvers');
        o1.setDaemon(1);
        o1.setPriority(1);
        return o1;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=17
        dev/sober/util/SeedCarvers.WORKER = java/util/concurrent/Executors.newFixedThreadPool(2, [lambda: newThread()]);
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        dev/sober/util/SeedCarvers.CHUNKS = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        dev/sober/util/SeedCarvers.PENDING = java/util/concurrent/ConcurrentHashMap.newKeySet();
        dev/sober/util/SeedCarvers.forSeed = -9223372036854775808;
        new dev/sober/util/SeedCarvers$1();
        dev/sober/util/SeedCarvers.OVERWORLD = new dev/sober/util/SeedCarvers$1();
        return;
    }
}
