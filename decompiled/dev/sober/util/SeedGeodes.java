// === dev/sober/util/SeedGeodes   (dev/sober/util/SeedGeodes.class)
final class SeedGeodes extends java/lang/Object {
    private static final ExecutorService WORKER;
    private static final Long2ObjectOpenHashMap CHUNKS;
    private static final Set PENDING;
    private static long forSeed;
    private static class_6880 feature;
    private static int index;
    private static final Map ALIAS;
    private static final class_5539 OVERWORLD;
    
    static int stage(class_2680 class_2680) {
            // stack=2 locals=1 len=39
        if (class_2680.method_27852(net/minecraft/class_2246.field_27164) == 0) goto L12;
        return 1;
          L12:
        if (class_2680.method_27852(net/minecraft/class_2246.field_27163) == 0) goto L24;
        return 2;
          L24:
        if (class_2680.method_27852(net/minecraft/class_2246.field_27162) == 0) goto L36;
        return 3;
          L36:
        if (class_2680.method_27852(net/minecraft/class_2246.field_27161) == 0) goto L48;
        return 4;
          L48:
        if (class_2680.method_26215() != 0) goto L75;
        if (class_2680.method_27852(net/minecraft/class_2246.field_10382) == 0) goto L77;
        if (class_2680.method_26227().method_15771() == 0) goto L77;
          L75:
        return 0;
          L77:
        return 1;
    }
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static synchronized boolean prepare() {
            // stack=4 locals=3 len=76
        if (dev/sober/util/SeedWorld.ready() != 0) goto L8;
        return 0;
          L8:
        // lcmp dev/sober/util/SeedGeodes.forSeed <=> dev/sober/util/SeedWorld.seed()
        if (cmp == 0) goto L62;
        dev/sober/util/SeedGeodes.forSeed = dev/sober/util/SeedWorld.seed();
        o0 = dev/sober/util/SeedGeodes.CHUNKS;
        synchronized (dev/sober/util/SeedGeodes.CHUNKS) { /* ... */ }
        dev/sober/util/SeedGeodes.CHUNKS.clear();
        goto L46;
        o1 = o0;
        throw o1;
          L46:
        dev/sober/util/SeedGeodes.PENDING.clear();
        dev/sober/util/SeedGeodes.feature = null;
        dev/sober/util/SeedGeodes.index = 1;
          L62:
        if (dev/sober/util/SeedGeodes.feature != null) goto L186;
        o0 = dev/sober/util/SeedWorld.registries().method_46762(net/minecraft/class_7924.field_41245).method_46747(net/minecraft/class_6812.field_35996);
        o1 = ((java/util/List) ((dev/sober/mixin/ChunkGeneratorAccessor) dev/sober/util/SeedWorld.generator()).sober$indexedFeatures().get());
        i2 = net/minecraft/class_2893$class_2895.field_13171.ordinal();
        dev/sober/util/SeedGeodes.index = ((net/minecraft/class_7510$class_6827) o1.get(i2)).comp_304().applyAsInt(((net/minecraft/class_6796) o0.comp_349()));
        dev/sober/util/SeedGeodes.feature = o0;
        dev/sober/SoberClient.LOG.info('Seed geodes: amethyst geode is feature {} of step {}', java/lang/Integer.valueOf(dev/sober/util/SeedGeodes.index), java/lang/Integer.valueOf(i2));
        goto L186;
        o0 = o0;
        dev/sober/SoberClient.LOG.error('Seed geodes could not find the geode feature', o0);
        return 0;
          L186:
        return 1;
    }
    
    static Optional in(int int, int int2) {
            // stack=5 locals=7 len=48
        if (dev/sober/util/SeedGeodes.prepare() != 0) goto L8;
        return null;
          L8:
        l2 = net/minecraft/class_1923.method_8331(int, int2);
        o4 = dev/sober/util/SeedGeodes.CHUNKS;
        synchronized (dev/sober/util/SeedGeodes.CHUNKS) { /* ... */ }
        o5 = ((java/util/Optional) dev/sober/util/SeedGeodes.CHUNKS.get(l2));
        if (o5 == null) goto L44;
        return o4;
          L44:
        goto L58;
        o6 = o4;
        throw o6;
          L58:
        if (dev/sober/util/SeedGeodes.PENDING.size() >= 2000) goto L103;
        if (dev/sober/util/SeedGeodes.PENDING.add(java/lang/Long.valueOf(l2)) == 0) goto L103;
        dev/sober/util/SeedGeodes.WORKER.execute([lambda: run(int, int2, l2)]);
          L103:
        return null;
    }
    
    static SeedGeodes$Geode generateNow(int int, int int2) {
            // stack=2 locals=2 len=8
        if (dev/sober/util/SeedGeodes.prepare() == 0) goto L14;
        goto L15;
          L14:
          L15:
        return null;
    }
    
    private static SeedGeodes$Geode generate(int int, int int2) {
            // stack=13 locals=32 len=304
        l2 = dev/sober/util/SeedWorld.seed();
        o4 = dev/sober/util/SeedWorld.generator();
        o5 = dev/sober/util/SeedWorld.noise();
        new net/minecraft/class_6677(net/minecraft/class_6673.method_39001());
        new net/minecraft/class_2919(new net/minecraft/class_6677(net/minecraft/class_6673.method_39001()));
        o6 = new net/minecraft/class_2919(new net/minecraft/class_6677(net/minecraft/class_6673.method_39001()));
        l7 = o6.method_12661(l2, int * 16, int2 * 16);
        o6.method_12664(l7, dev/sober/util/SeedGeodes.index, net/minecraft/class_2893$class_2895.field_13171.ordinal());
        new dev/sober/util/SeedGeodes$Stand(l2, o4, o5);
        o9 = new dev/sober/util/SeedGeodes$Stand(l2, o4, o5);
        /* new java/lang/Class[] */
        new array[0] = class net/minecraft/class_5281;
        o10 = ((net/minecraft/class_5281) java/lang/reflect/Proxy.newProxyInstance(1, new array, o9));
        new net/minecraft/class_2338(int * 16, -64, int2 * 16);
        i11 = ((net/minecraft/class_6796) dev/sober/util/SeedGeodes.feature.comp_349()).method_39650(o10, o4, o6, new net/minecraft/class_2338(int * 16, -64, int2 * 16));
        if (i11 == 0) goto L160;
        if (o9.placed.isEmpty() == 0) goto L162;
          L160:
        return null;
          L162:
        new it/unimi/dsi/fastutil/longs/LongArrayList();
        o12 = new it/unimi/dsi/fastutil/longs/LongArrayList();
        i13 = 0;
        i14 = 0;
        l15 = 0L;
        l17 = 0L;
        l19 = 0L;
        i21 = 0;
        o22 = o9.placed.long2ObjectEntrySet().iterator();
          L204:
        if (o22.hasNext() == 0) goto L394;
        o23 = ((it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry) o22.next());
        o24 = ((net/minecraft/class_2680) o23.getValue());
        o25 = net/minecraft/class_2338.method_10092(o23.getLongKey());
        if (o24.method_27852(net/minecraft/class_2246.field_27160) == 0) goto L277;
        o12.add(o23.getLongKey());
        goto L333;
          L277:
        if (o24.method_27852(net/minecraft/class_2246.field_27161) == 0) goto L297;
        i14 += 1;
        i13 += 1;
        goto L333;
          L297:
        if (o24.method_27852(net/minecraft/class_2246.field_27164) != 0) goto L330;
        if (o24.method_27852(net/minecraft/class_2246.field_27163) != 0) goto L330;
        if (o24.method_27852(net/minecraft/class_2246.field_27162) == 0) goto L333;
          L330:
        i13 += 1;
          L333:
        if (o24.method_27852(net/minecraft/class_2246.field_27159) != 0) goto L355;
        if (o24.method_27852(net/minecraft/class_2246.field_27160) == 0) goto L391;
          L355:
        l15 = l15 + (long) o25.method_10263();
        l17 = l17 + (long) o25.method_10264();
        l19 = l19 + (long) o25.method_10260();
        i21 += 1;
          L391:
        goto L204;
          L394:
        if (o12.isEmpty() != 0) goto L407;
        if (i21 != 0) goto L409;
          L407:
        return null;
          L409:
        new it/unimi/dsi/fastutil/longs/Long2IntLinkedOpenHashMap();
        o22 = new it/unimi/dsi/fastutil/longs/Long2IntLinkedOpenHashMap();
        o23 = o12.iterator();
          L425:
        if (o23.hasNext() == 0) goto L527;
        o24 = ((java/lang/Long) o23.next()).longValue();
        o26 = net/minecraft/class_2338.method_10092(o24);
        o27 = net/minecraft/class_2350.values();
        i28 = o27.length;
        i29 = 0;
          L470:
        if (i29 >= i28) goto L524;
        o30 = o27[i29];
        o31 = o26.method_10093(o30);
        if (dev/sober/util/SeedGeodes.stage(o9.state(o31)) < 0) goto L518;
        o22.addTo(o31.method_10063(), 1);
          L518:
        i29 += 1;
        goto L470;
          L524:
        goto L425;
          L527:
        o23 = new prim array;
        o24 = new prim array;
        o25 = new prim array;
        o26 = 0;
        o27 = o22.long2IntEntrySet().iterator();
          L565:
        if (o27.hasNext() == 0) goto L642;
        i28 = ((it/unimi/dsi/fastutil/longs/Long2IntMap$Entry) o27.next());
        o23[o26] = i28.getLongKey();
        o24[o26] = (byte) dev/sober/util/SeedGeodes.stage(o9.state(net/minecraft/class_2338.method_10092(i28.getLongKey())));
        o25[o26] = (byte) i28.getIntValue();
        o26 += 1;
        goto L565;
          L642:
        new dev/sober/util/SeedGeodes$Geode((int) l15 / (long) i21, (int) l17 / (long) i21, (int) l19 / (long) i21, o12.size(), o23.length, i13, i14, o12.toLongArray(), o23, o24, o25);
        return new dev/sober/util/SeedGeodes$Geode((int) l15 / (long) i21, (int) l17 / (long) i21, (int) l19 / (long) i21, o12.size(), o23.length, i13, i14, o12.toLongArray(), o23, o24, o25);
    }
    
    private static /*syn*/ void lambda$in$1(int int, int int2, long long) {
            // stack=6 locals=7 len=58
        o4 = java/util/Optional.ofNullable(dev/sober/util/SeedGeodes.generate(int, int2));
        goto L57;
        o5 = <stack-empty>;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Integer.valueOf(int);
        new array[1] = java/lang/Integer.valueOf(int2);
        new array[2] = o5.toString();
        'Seed geode failed at chunk {} {}: {}'.warn(3, new array);
        o4 = java/util/Optional.empty();
          L57:
        o5 = dev/sober/util/SeedGeodes.CHUNKS;
        synchronized (dev/sober/util/SeedGeodes.CHUNKS) { /* ... */ }
        if (dev/sober/util/SeedGeodes.CHUNKS.size() <= 50000) goto L82;
        dev/sober/util/SeedGeodes.CHUNKS.clear();
          L82:
        dev/sober/util/SeedGeodes.CHUNKS.put(long, o4);
        goto L106;
        o6 = o5;
        throw o6;
          L106:
        dev/sober/util/SeedGeodes.PENDING.remove(java/lang/Long.valueOf(long));
        return;
    }
    
    private static /*syn*/ Thread lambda$static$0(Runnable runnable) {
            // stack=4 locals=2 len=14
        new java/lang/Thread(runnable, 'Sober seed geodes');
        o1 = new java/lang/Thread(runnable, 'Sober seed geodes');
        o1.setDaemon(1);
        o1.setPriority(1);
        return o1;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=710
        dev/sober/util/SeedGeodes.WORKER = java/util/concurrent/Executors.newFixedThreadPool(java/lang/Math.max(1, java/lang/Math.min(2, java/lang/Runtime.getRuntime().availableProcessors() / 4)), [lambda: newThread()]);
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        dev/sober/util/SeedGeodes.CHUNKS = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        dev/sober/util/SeedGeodes.PENDING = java/util/concurrent/ConcurrentHashMap.newKeySet();
        dev/sober/util/SeedGeodes.forSeed = -9223372036854775808;
        dev/sober/util/SeedGeodes.index = 1;
        new java/util/HashMap();
        dev/sober/util/SeedGeodes.ALIAS = new java/util/HashMap();
        dev/sober/util/SeedGeodes.ALIAS.put('method_10278', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_10462', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_10943', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_11371', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_11681', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_11713', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12010', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12234', 'getFluidState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12254', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12255', 'getFluidState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12256', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12497', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_12578', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_13153', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_13964', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_14286', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_14326', 'getBiome');
        dev/sober/util/SeedGeodes.ALIAS.put('method_15759', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_15763', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_15788', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_16358', 'testBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_16397', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_16675', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_1669', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_17397', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_17413', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_17682', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_17686', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_1810', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_1818', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_2032', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_20784', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_20785', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_22347', 'isAir');
        dev/sober/util/SeedGeodes.ALIAS.put('method_22352', 'breakBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_22393', 'getBiome');
        dev/sober/util/SeedGeodes.ALIAS.put('method_23377', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_23753', 'getBiome');
        dev/sober/util/SeedGeodes.ALIAS.put('method_25364', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_26215', 'isAir');
        dev/sober/util/SeedGeodes.ALIAS.put('method_26227', 'getFluidState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_26993', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_28028', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_2899', 'breakBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_29050', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_30092', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_30093', 'breakBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_30394', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_30458', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_30461', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_30496', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31597', 'getTopSectionCoord');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31600', 'getTopYInclusive');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31605', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31607', 'getBottomY');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31687', 'scheduleBlockTick');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31928', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_31929', 'getBottomY');
        dev/sober/util/SeedGeodes.ALIAS.put('method_32661', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_32891', 'getBottomSectionCoord');
        dev/sober/util/SeedGeodes.ALIAS.put('method_32992', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_33004', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_3320', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_33868', 'getBottomY');
        dev/sober/util/SeedGeodes.ALIAS.put('method_33946', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35237', 'testFluidState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35303', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35361', 'getBottomY');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35946', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35947', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35980', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35984', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_35986', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_36044', 'removeBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_36972', 'setCurrentlyGeneratingStructureName');
        dev/sober/util/SeedGeodes.ALIAS.put('method_37368', 'isValidForSetBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_38109', 'getBiome');
        dev/sober/util/SeedGeodes.ALIAS.put('method_38293', 'getBiome');
        dev/sober/util/SeedGeodes.ALIAS.put('method_38318', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_38323', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_39001', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_39344', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_39963', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_40371', 'isAir');
        dev/sober/util/SeedGeodes.ALIAS.put('method_41945', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_4323', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_43235', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_43236', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_43311', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_43317', 'isAir');
        dev/sober/util/SeedGeodes.ALIAS.put('method_4507', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_4555', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_45815', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_46422', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_46728', 'getBiome');
        dev/sober/util/SeedGeodes.ALIAS.put('method_48725', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_48883', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_48884', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_49714', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_53475', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_54455', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_54456', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_57623', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_57761', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_59992', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_59996', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_61630', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_61816', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_61817', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_61983', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_64310', 'scheduleBlockTick');
        dev/sober/util/SeedGeodes.ALIAS.put('method_64311', 'scheduleBlockTick');
        dev/sober/util/SeedGeodes.ALIAS.put('method_64312', 'scheduleFluidTick');
        dev/sober/util/SeedGeodes.ALIAS.put('method_64313', 'scheduleFluidTick');
        dev/sober/util/SeedGeodes.ALIAS.put('method_65370', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_65582', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_66433', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_66475', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_66480', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_6962', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_72095', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_75301', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_75823', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_76622', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8158', 'getHeight');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8316', 'getFluidState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8320', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8412', 'getSeed');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8501', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8650', 'removeBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8651', 'breakBlock');
        dev/sober/util/SeedGeodes.ALIAS.put('method_8652', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_9494', 'getBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_9495', 'setBlockState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_9545', 'getFluidState');
        dev/sober/util/SeedGeodes.ALIAS.put('method_9655', 'getBlockState');
        new dev/sober/util/SeedGeodes$1();
        dev/sober/util/SeedGeodes.OVERWORLD = new dev/sober/util/SeedGeodes$1();
        return;
    }
}
