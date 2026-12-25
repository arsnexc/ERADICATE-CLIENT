// === dev/sober/util/SeedWorld   (dev/sober/util/SeedWorld.class)
final class SeedWorld extends java/lang/Object {
    private static final ExecutorService WORKER;
    private static final ExecutorService URGENT;
    private static long seed;
    private static class_3754 generator;
    private static class_7138 config;
    private static boolean failed;
    private static boolean building;
    private static class_7225$class_7874 registries;
    private static final class_5539 OVERWORLD;
    private static final Map COLUMNS;
    private static final Set PENDING;
    private static final Set PENDING_NEAR;
    private static class_6910 exact;
    private static class_7138 exactFor;
    private static boolean exactWarned;
    private static final ExecutorService CAVE_WORKER;
    private static final Map CAVES;
    private static final Set CAVE_PENDING;
    private static long caveSeed;
    private static boolean caveFailWarned;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static synchronized void use(long long) {
            // stack=4 locals=4 len=45
        // lcmp long <=> dev/sober/util/SeedWorld.seed
        if (cmp != 0) goto L27;
        if (dev/sober/util/SeedWorld.generator != null) goto L26;
        if (dev/sober/util/SeedWorld.failed != 0) goto L26;
        if (dev/sober/util/SeedWorld.building == 0) goto L27;
          L26:
        return;
          L27:
        dev/sober/util/SeedWorld.seed = long;
        dev/sober/util/SeedWorld.generator = null;
        dev/sober/util/SeedWorld.config = null;
        dev/sober/util/SeedWorld.failed = 0;
        o2 = dev/sober/util/SeedWorld.COLUMNS;
        synchronized (dev/sober/util/SeedWorld.COLUMNS) { /* ... */ }
        dev/sober/util/SeedWorld.COLUMNS.clear();
        goto L67;
        o3 = o2;
        throw o3;
          L67:
        dev/sober/util/SeedWorld.PENDING.clear();
        dev/sober/util/SeedWorld.PENDING_NEAR.clear();
        dev/sober/util/SeedWorld.building = 1;
        java/util/concurrent/CompletableFuture.runAsync([lambda: run(long)], dev/sober/util/SeedWorld.WORKER);
        return;
    }
    
    static long seed() {
            // stack=2 locals=0 len=2
        return dev/sober/util/SeedWorld.seed;
    }
    
    static class_3754 generator() {
            // stack=1 locals=0 len=2
        return dev/sober/util/SeedWorld.generator;
    }
    
    static class_7138 noise() {
            // stack=1 locals=0 len=2
        return dev/sober/util/SeedWorld.config;
    }
    
    static class_7225$class_7874 registries() {
            // stack=1 locals=0 len=2
        return dev/sober/util/SeedWorld.registries;
    }
    
    private static class_6910 buildExact(class_7138 class_7138) {
            // stack=6 locals=5 len=79
        o1 = ((net/minecraft/class_5284) dev/sober/util/SeedWorld.generator.method_41541().comp_349());
        o2 = net/fabricmc/loader/api/FabricLoader.getInstance().getMappingResolver().mapClassName('intermediary', 'net.minecraft.class_7138$class_7271');
        /* new java/lang/Class[] */
        new array[0] = class net/minecraft/class_7138;
        new array[1] = java/lang/Long.TYPE;
        new array[2] = java/lang/Boolean.TYPE;
        o3 = 3.getDeclaredConstructor(new array);
        o3.setAccessible(1);
        /* new java/lang/Object[] */
        new array[0] = class_7138;
        new array[1] = java/lang/Long.valueOf(dev/sober/util/SeedWorld.seed);
        new array[2] = java/lang/Boolean.valueOf(o1.comp_483());
        o4 = ((net/minecraft/class_6910$class_6915) 3.newInstance(new array));
        return dev/sober/util/ExactDensity.of(o1.comp_477().comp_487().method_40469(o4));
        o1 = o3;
        if (dev/sober/util/SeedWorld.exactWarned != 0) goto L143;
        dev/sober/util/SeedWorld.exactWarned = 1;
        dev/sober/SoberClient.LOG.warn('Exact terrain could not be built, using the plain terrain function', o1);
          L143:
        return dev/sober/util/ExactDensity.of(class_7138.method_42370().comp_487());
        o1 = java/lang/Class.forName(o2);
        return class_7138.method_42370().comp_487();
    }
    
    static double density(int int, int int2, int int3) {
            // stack=6 locals=7 len=42
        o3 = dev/sober/util/SeedWorld.config;
        o4 = dev/sober/util/SeedWorld.exact;
        if (o4 == null) goto L21;
        if (dev/sober/util/SeedWorld.exactFor == o3) goto L70;
          L21:
        o5 = class dev/sober/util/SeedWorld;
        synchronized (class dev/sober/util/SeedWorld) { /* ... */ }
        if (dev/sober/util/SeedWorld.exact == null) goto L40;
        if (dev/sober/util/SeedWorld.exactFor == o3) goto L51;
          L40:
        dev/sober/util/SeedWorld.exact = dev/sober/util/SeedWorld.buildExact(o3);
        dev/sober/util/SeedWorld.exactFor = o3;
          L51:
        o4 = dev/sober/util/SeedWorld.exact;
        goto L70;
        o6 = o5;
        throw o6;
          L70:
        new net/minecraft/class_6910$class_6914(int, int2, int3);
        return o4.method_40464(new net/minecraft/class_6910$class_6914(int, int2, int3));
    }
    
    static boolean solidNow(int int, int int2, int int3) {
            // stack=4 locals=3 len=16
        if (int2 >= -63) goto L8;
        return 1;
          L8:
        if (Double.compare(dev/sober/util/SeedWorld.density(int, int2, int3), 0.0) <= 0) goto L23;
        goto L24;
          L23:
          L24:
        return 0;
    }
    
    static boolean[] caves(int int, int int2) {
            // stack=7 locals=7 len=64
        if (dev/sober/util/SeedWorld.ready() != 0) goto L8;
        return null;
          L8:
        l2 = dev/sober/util/SeedWorld.key(int, int2);
        o4 = dev/sober/util/SeedWorld.CAVES;
        synchronized (dev/sober/util/SeedWorld.CAVES) { /* ... */ }
        // lcmp dev/sober/util/SeedWorld.caveSeed <=> dev/sober/util/SeedWorld.seed
        if (cmp == 0) goto L53;
        dev/sober/util/SeedWorld.caveSeed = dev/sober/util/SeedWorld.seed;
        dev/sober/util/SeedWorld.CAVES.clear();
        dev/sober/util/SeedWorld.CAVE_PENDING.clear();
          L53:
        o5 = (([Z) dev/sober/util/SeedWorld.CAVES.get(java/lang/Long.valueOf(l2)));
        if (o5 == null) goto L81;
        return o4;
          L81:
        goto L95;
        o6 = o4;
        throw o6;
          L95:
        if (dev/sober/util/SeedWorld.CAVE_PENDING.size() >= 30000) goto L152;
        if (dev/sober/util/SeedWorld.CAVE_PENDING.add(java/lang/Long.valueOf(l2)) == 0) goto L152;
        o4 = dev/sober/util/SeedWorld.config;
        o5 = dev/sober/util/SeedWorld.seed;
        dev/sober/util/SeedWorld.CAVE_WORKER.execute([lambda: run(int, int2, o5, l2)]);
          L152:
        return null;
    }
    
    static boolean ready() {
            // stack=1 locals=0 len=8
        if (dev/sober/util/SeedWorld.generator == null) goto L16;
        if (dev/sober/util/SeedWorld.config == null) goto L16;
        goto L17;
          L16:
          L17:
        return 0;
    }
    
    static int cached() {
            // stack=2 locals=2 len=14
        o0 = dev/sober/util/SeedWorld.COLUMNS;
        synchronized (dev/sober/util/SeedWorld.COLUMNS) { /* ... */ }
        return o0;
        o1 = dev/sober/util/SeedWorld.COLUMNS.size();
        throw o1;
    }
    
    static int pending() {
            // stack=1 locals=0 len=3
        return dev/sober/util/SeedWorld.PENDING.size();
    }
    
    static boolean failed() {
            // stack=1 locals=0 len=2
        return dev/sober/util/SeedWorld.failed;
    }
    
    private static long key(int int, int int2) {
            // stack=6 locals=2 len=10
        return (long) int << 32 | (long) int2 & 4294967295;
    }
    
    static int solid(int int, int int2, int int3) {
            // stack=3 locals=5 len=29
        o3 = dev/sober/util/SeedWorld.column(int, int3, 0);
        if (o3 != null) goto L13;
        return 1;
          L13:
        i4 = int2 + 64;
        if (i4 < 0) goto L31;
        if (i4 < o3.length) goto L35;
          L31:
        goto L47;
          L35:
        if (o3[i4] == 0) goto L46;
        goto L47;
          L46:
          L47:
        return 0;
    }
    
    static int solidNear(int int, int int2, int int3) {
            // stack=3 locals=5 len=29
        o3 = dev/sober/util/SeedWorld.column(int, int3, 1);
        if (o3 != null) goto L13;
        return 1;
          L13:
        i4 = int2 + 64;
        if (i4 < 0) goto L31;
        if (i4 < o3.length) goto L35;
          L31:
        goto L47;
          L35:
        if (o3[i4] == 0) goto L46;
        goto L47;
          L46:
          L47:
        return 0;
    }
    
    static boolean[] column(int int, int int2) {
            // stack=3 locals=2 len=5
        return dev/sober/util/SeedWorld.column(int, int2, 0);
    }
    
    static boolean[] column(int int, int int2, boolean boolean) {
            // stack=7 locals=10 len=80
        if (dev/sober/util/SeedWorld.ready() != 0) goto L8;
        return null;
          L8:
        l3 = dev/sober/util/SeedWorld.key(int, int2);
        o6 = dev/sober/util/SeedWorld.COLUMNS;
        synchronized (dev/sober/util/SeedWorld.COLUMNS) { /* ... */ }
        o5 = (([Z) dev/sober/util/SeedWorld.COLUMNS.get(java/lang/Long.valueOf(l3)));
        goto L52;
        o7 = o6;
        throw o7;
          L52:
        if (o5 == null) goto L60;
        return o5;
          L60:
        if (boolean == 0) goto L70;
        goto L73;
          L70:
          L73:
        o6 = dev/sober/util/SeedWorld.PENDING;
        if (boolean == 0) goto L99;
        if (dev/sober/util/SeedWorld.PENDING.contains(java/lang/Long.valueOf(l3)) == 0) goto L99;
        o6 = dev/sober/util/SeedWorld.PENDING_NEAR;
          L99:
        if (boolean == 0) goto L116;
        goto L119;
          L116:
          L119:
        if (4000 >= 20000) goto L181;
        if (o6.add(java/lang/Long.valueOf(l3)) == 0) goto L181;
        o7 = o6;
        o8 = dev/sober/util/SeedWorld.generator;
        o9 = dev/sober/util/SeedWorld.config;
        if (boolean == 0) goto L174;
        goto L177;
          L174:
          L177:
        java/util/concurrent/CompletableFuture.runAsync(dev/sober/util/SeedWorld.URGENT, dev/sober/util/SeedWorld.WORKER);
          L181:
        return null;
    }
    
    static int surface(int int, int int2) {
            // stack=2 locals=4 len=27
        o2 = dev/sober/util/SeedWorld.column(int, int2);
        if (o2 != null) goto L14;
        return -2147483648;
          L14:
        i3 = o2.length - 1;
          L19:
        if (i3 < 0) goto L40;
        if (o2[i3] == 0) goto L34;
        return i3 - 64;
          L34:
        i3 += 255;
        goto L19;
          L40:
        return -64;
    }
    
    private static /*syn*/ void lambda$column$5(class_3754 class_3754, int int, int int2, class_7138 class_7138, long long, Set set) {
            // stack=6 locals=14 len=105
        o7 = class_3754.method_26261(int, int2, dev/sober/util/SeedWorld.OVERWORLD, class_7138);
        o8 = class_7138.method_42370().comp_487();
        o9 = new prim array;
        i10 = -64;
          L32:
        if (i10 >= 40) goto L77;
        if (i10 < -59) goto L65;
        if (Double.compare(dev/sober/util/SeedWorld.density(int, i10, int2), 0.0) <= 0) goto L69;
          L65:
        goto L70;
          L69:
          L70:
        i10 + 64[1] = 0;
        i10 += 1;
        goto L32;
          L77:
        i10 = 40;
          L81:
        if (i10 >= 320) goto L136;
        o11 = o7.method_32892(i10);
        if (o11.method_26215() != 0) goto L128;
        if (o11.method_26227().method_15769() == 0) goto L128;
        goto L129;
          L128:
          L129:
        i10 + 64[1] = 0;
        i10 += 1;
        goto L81;
          L136:
        i10 = dev/sober/util/SeedWorld.COLUMNS;
        synchronized (dev/sober/util/SeedWorld.COLUMNS) { /* ... */ }
        dev/sober/util/SeedWorld.COLUMNS.put(java/lang/Long.valueOf(long), o9);
        goto L173;
        o12 = i10;
        throw o12;
          L173:
        set.remove(java/lang/Long.valueOf(long));
        goto L225;
        o7 = i10;
        set.remove(java/lang/Long.valueOf(long));
        goto L225;
        o13 = o9;
        set.remove(java/lang/Long.valueOf(long));
        throw o13;
          L225:
        return;
    }
    
    private static /*syn*/ void lambda$caves$4(int int, int int2, long long, long long2) {
            // stack=6 locals=11 len=84
        o6 = new prim array;
        i7 = 0;
          L9:
        if (i7 >= 32) goto L60;
        i8 = -64 + i7 * 2;
        if (i8 <= -60) goto L52;
        if (Double.compare(dev/sober/util/SeedWorld.density(int, i8, int2), 0.0) > 0) goto L52;
        goto L53;
          L52:
          L53:
        i7[1] = 0;
        i7 += 1;
        goto L9;
          L60:
        i7 = dev/sober/util/SeedWorld.CAVES;
        synchronized (dev/sober/util/SeedWorld.CAVES) { /* ... */ }
        // lcmp long <=> dev/sober/util/SeedWorld.seed
        if (cmp != 0) goto L91;
        dev/sober/util/SeedWorld.CAVES.put(java/lang/Long.valueOf(long2), o6);
          L91:
        goto L105;
        o9 = i7;
        throw o9;
          L105:
        dev/sober/util/SeedWorld.CAVE_PENDING.remove(java/lang/Long.valueOf(long2));
        goto L183;
        o6 = i7;
        if (dev/sober/util/SeedWorld.caveFailWarned != 0) goto L147;
        dev/sober/util/SeedWorld.caveFailWarned = 1;
        dev/sober/SoberClient.LOG.warn('Seed cave column failed', o6);
          L147:
        dev/sober/util/SeedWorld.CAVE_PENDING.remove(java/lang/Long.valueOf(long2));
        goto L183;
        o10 = o6;
        dev/sober/util/SeedWorld.CAVE_PENDING.remove(java/lang/Long.valueOf(long2));
        throw o10;
          L183:
        return;
    }
    
    private static /*syn*/ Thread lambda$static$3(Runnable runnable) {
            // stack=4 locals=2 len=11
        new java/lang/Thread(runnable, 'Sober seed caves');
        o1 = new java/lang/Thread(runnable, 'Sober seed caves');
        o1.setDaemon(1);
        return o1;
    }
    
    private static /*syn*/ void lambda$use$2(long long) {
            // stack=4 locals=8 len=72
        o2 = net/minecraft/class_7887.method_46817();
        o3 = o2.method_46762(net/minecraft/class_7924.field_41243).method_46747(net/minecraft/class_5284.field_26355);
        o4 = o2.method_46762(net/minecraft/class_7924.field_43089).method_46747(net/minecraft/class_8198.field_42992);
        new net/minecraft/class_3754(net/minecraft/class_4766.method_49503(o4), o3);
        o5 = new net/minecraft/class_3754(net/minecraft/class_4766.method_49503(o4), o3);
        o6 = net/minecraft/class_7138.method_41557(o2, net/minecraft/class_5284.field_26355, long);
        // lcmp dev/sober/util/SeedWorld.seed <=> long
        if (cmp != 0) goto L103;
        dev/sober/util/SeedWorld.registries = o2;
        dev/sober/util/SeedWorld.config = o6;
        dev/sober/util/SeedWorld.generator = o5;
        dev/sober/SoberClient.LOG.info('Seed world ready for seed {}', java/lang/Long.valueOf(long));
          L103:
        // lcmp dev/sober/util/SeedWorld.seed <=> long
        if (cmp != 0) goto L167;
        dev/sober/util/SeedWorld.building = 0;
        goto L167;
        o2 = <stack-empty>;
        dev/sober/util/SeedWorld.failed = 1;
        dev/sober/SoberClient.LOG.error('Could not build the seed world', o2);
        // lcmp dev/sober/util/SeedWorld.seed <=> long
        if (cmp != 0) goto L167;
        dev/sober/util/SeedWorld.building = 0;
        goto L167;
        o7 = <stack-empty>;
        // lcmp dev/sober/util/SeedWorld.seed <=> long
        if (cmp != 0) goto L164;
        dev/sober/util/SeedWorld.building = 0;
          L164:
        throw o7;
          L167:
        return;
    }
    
    private static /*syn*/ Thread lambda$static$1(Runnable runnable) {
            // stack=4 locals=2 len=11
        new java/lang/Thread(runnable, 'Sober seed world (near)');
        o1 = new java/lang/Thread(runnable, 'Sober seed world (near)');
        o1.setDaemon(1);
        return o1;
    }
    
    private static /*syn*/ Thread lambda$static$0(Runnable runnable) {
            // stack=4 locals=2 len=14
        new java/lang/Thread(runnable, 'Sober seed world');
        o1 = new java/lang/Thread(runnable, 'Sober seed world');
        o1.setDaemon(1);
        o1.setPriority(1);
        return o1;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=41
        dev/sober/util/SeedWorld.WORKER = java/util/concurrent/Executors.newFixedThreadPool(2, [lambda: newThread()]);
        dev/sober/util/SeedWorld.URGENT = java/util/concurrent/Executors.newFixedThreadPool(2, [lambda: newThread()]);
        dev/sober/util/SeedWorld.seed = -9223372036854775808;
        new dev/sober/util/SeedWorld$1();
        dev/sober/util/SeedWorld.OVERWORLD = new dev/sober/util/SeedWorld$1();
        new dev/sober/util/SeedWorld$2(4096, 0.75, 1);
        dev/sober/util/SeedWorld.COLUMNS = new dev/sober/util/SeedWorld$2(4096, 0.75, 1);
        dev/sober/util/SeedWorld.PENDING = java/util/concurrent/ConcurrentHashMap.newKeySet();
        dev/sober/util/SeedWorld.PENDING_NEAR = java/util/concurrent/ConcurrentHashMap.newKeySet();
        dev/sober/util/SeedWorld.CAVE_WORKER = java/util/concurrent/Executors.newFixedThreadPool(3, [lambda: newThread()]);
        new dev/sober/util/SeedWorld$3(4096, 0.75, 1);
        dev/sober/util/SeedWorld.CAVES = new dev/sober/util/SeedWorld$3(4096, 0.75, 1);
        dev/sober/util/SeedWorld.CAVE_PENDING = java/util/concurrent/ConcurrentHashMap.newKeySet();
        dev/sober/util/SeedWorld.caveSeed = -9223372036854775808;
        return;
    }
}
