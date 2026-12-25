// === dev/sober/util/SeedGeodes$Stand   (dev/sober/util/SeedGeodes$Stand.class)
final class SeedGeodes$Stand extends java/lang/Object implements java/lang/reflect/InvocationHandler {
     Function base;
     BiFunction chunks;
    final Long2ObjectOpenHashMap placed;
    private final Long2ObjectOpenHashMap terrain;
    private final long seed;
    private final class_3754 gen;
    private final class_7138 noise;
    private static final Set WARNED;
    private final Long2ObjectOpenHashMap columns;
    
     void <init>(long long, class_3754 class_3754, class_7138 class_7138) {
            // stack=3 locals=5 len=27
        super();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.placed = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.terrain = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.columns = new it/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap();
        this.seed = long;
        this.gen = class_3754;
        this.noise = class_7138;
        return;
    }
    
     class_4966 column(int int, int int2) {
            // stack=6 locals=6 len=35
        l3 = (long) int << 32 | (long) int2 & 4294967295;
        o5 = ((net/minecraft/class_4966) this.columns.get(l3));
        if (o5 != null) goto L60;
        o5 = this.gen.method_26261(int, int2, dev/sober/util/SeedGeodes.OVERWORLD, this.noise);
        this.columns.put(l3, o5);
          L60:
        return o5;
    }
    
     class_2680 state(class_2338 class_2338) {
            // stack=4 locals=7 len=99
        l2 = class_2338.method_10063();
        o4 = ((net/minecraft/class_2680) this.placed.get(l2));
        if (o4 == null) goto L26;
        return o4;
          L26:
        o4 = ((net/minecraft/class_2680) this.terrain.get(l2));
        if (o4 != null) goto L74;
        if (this.base == null) goto L74;
        o4 = ((net/minecraft/class_2680) this.base.apply(class_2338));
        if (o4 == null) goto L74;
        return o4;
          L74:
        if (o4 != null) goto L227;
        i5 = class_2338.method_10264();
        if (i5 > -64) goto L103;
        o4 = net/minecraft/class_2246.field_9987.method_9564();
        goto L216;
          L103:
        if (dev/sober/util/SeedWorld.solidNow(class_2338.method_10263(), i5, class_2338.method_10260()) == 0) goto L144;
        if (i5 >= 0) goto L133;
        goto L139;
          L133:
          L139:
        o4 = net/minecraft/class_2246.field_10340.method_9564();
        goto L216;
          L144:
        o6 = this.column(class_2338.method_10263(), class_2338.method_10260()).method_32892(i5);
        if (o6.method_27852(net/minecraft/class_2246.field_10382) != 0) goto L185;
        if (o6.method_27852(net/minecraft/class_2246.field_10164) == 0) goto L192;
          L185:
        o4 = o6;
        goto L216;
          L192:
        if (i5 >= -54) goto L208;
        goto L214;
          L208:
          L214:
        o4 = net/minecraft/class_2246.field_10543.method_9564();
          L216:
        this.terrain.put(l2, o4);
          L227:
        return o4;
    }
    
     Object invoke(Object object, Method method, Object[] objectArr) {
            // stack=5 locals=10 len=522
        if (this.chunks == null) goto L139;
        if (objectArr == null) goto L139;
        if (objectArr.length < 1) goto L139;
        if (class net/minecraft/class_2791.isAssignableFrom(method.getReturnType()) == 0) goto L139;
        if (objectArr.length < 2) goto L89;
        o6 = objectArr[0];
        if ((o6 instanceof java/lang/Integer) == 0) goto L89;
        o4 = ((java/lang/Integer) o6);
        o6 = objectArr[1];
        if ((o6 instanceof java/lang/Integer) == 0) goto L89;
        o5 = ((java/lang/Integer) o6);
        return this.chunks.apply(o4, o5);
          L89:
        o5 = objectArr[0];
        if ((o5 instanceof net/minecraft/class_2338) == 0) goto L139;
        o4 = ((net/minecraft/class_2338) o5);
        return this.chunks.apply(java/lang/Integer.valueOf(o4.method_10263() >> 4), java/lang/Integer.valueOf(o4.method_10260() >> 4));
          L139:
        if (this.chunks == null) goto L301;
        if (objectArr == null) goto L301;
        if (objectArr.length != 3) goto L301;
        if (method.getReturnType() != java/lang/Integer.TYPE) goto L301;
        o7 = objectArr[0];
        if ((o7 instanceof net/minecraft/class_2902$class_2903) == 0) goto L301;
        o4 = ((net/minecraft/class_2902$class_2903) o7);
        o7 = objectArr[1];
        if ((o7 instanceof java/lang/Integer) == 0) goto L301;
        o5 = ((java/lang/Integer) o7);
        o7 = objectArr[2];
        if ((o7 instanceof java/lang/Integer) == 0) goto L301;
        o6 = ((java/lang/Integer) o7);
        o7 = this.chunks.apply(java/lang/Integer.valueOf(o5.intValue() >> 4), java/lang/Integer.valueOf(o6.intValue() >> 4));
        if ((o7 instanceof net/minecraft/class_2791) == 0) goto L301;
        o8 = ((net/minecraft/class_2791) o7);
        return java/lang/Integer.valueOf(o8.method_12005(o4, o5.intValue() & 15, o6.intValue() & 15) + 1);
          L301:
        o4 = ((java/lang/String) dev/sober/util/SeedGeodes.ALIAS.getOrDefault(method.getName(), method.getName()));
        o5 = o4;
        o6 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o5.equals('getBlockState') == 0) goto L898;
        o6 = 0;
        goto L898;
        if (o5.equals('getFluidState') == 0) goto L898;
        o6 = 1;
        goto L898;
        if (o5.equals('setBlockState') == 0) goto L898;
        o6 = 2;
        goto L898;
        if (o5.equals('removeBlock') == 0) goto L898;
        o6 = 3;
        goto L898;
        if (o5.equals('breakBlock') == 0) goto L898;
        o6 = 4;
        goto L898;
        if (o5.equals('testBlockState') == 0) goto L898;
        o6 = 5;
        goto L898;
        if (o5.equals('testFluidState') == 0) goto L898;
        o6 = 6;
        goto L898;
        if (o5.equals('isAir') == 0) goto L898;
        o6 = 7;
        goto L898;
        if (o5.equals('getBottomY') == 0) goto L898;
        o6 = 8;
        goto L898;
        if (o5.equals('getHeight') == 0) goto L898;
        o6 = 9;
        goto L898;
        if (o5.equals('getTopYInclusive') == 0) goto L898;
        o6 = 10;
        goto L898;
        if (o5.equals('getBottomSectionCoord') == 0) goto L898;
        o6 = 11;
        goto L898;
        if (o5.equals('getTopSectionCoord') == 0) goto L898;
        o6 = 12;
        goto L898;
        if (o5.equals('getSeed') == 0) goto L898;
        o6 = 13;
        goto L898;
        if (o5.equals('isValidForSetBlock') == 0) goto L898;
        o6 = 14;
        goto L898;
        if (o5.equals('getBiome') == 0) goto L898;
        o6 = 15;
        goto L898;
        if (o5.equals('scheduleBlockTick') == 0) goto L898;
        o6 = 16;
        goto L898;
        if (o5.equals('scheduleFluidTick') == 0) goto L898;
        o6 = 17;
        goto L898;
        if (o5.equals('setCurrentlyGeneratingStructureName') == 0) goto L898;
        o6 = 18;
        goto L898;
        if (o5.equals('hashCode') == 0) goto L898;
        o6 = 19;
        goto L898;
        if (o5.equals('equals') == 0) goto L898;
        o6 = 20;
        goto L898;
        if (o5.equals('toString') == 0) goto L898;
        o6 = 21;
          L898:
        switch (o6) {
          // (switch bodies unparsed)
        }
          L1004:
        return this.state(((net/minecraft/class_2338) objectArr[0]));
          L1015:
        return this.state(((net/minecraft/class_2338) objectArr[0])).method_26227();
          L1029:
        this.placed.put(((net/minecraft/class_2338) objectArr[0]).method_10063(), ((net/minecraft/class_2680) objectArr[1]));
        return java/lang/Boolean.valueOf(1);
          L1057:
        this.placed.put(((net/minecraft/class_2338) objectArr[0]).method_10063(), net/minecraft/class_2246.field_10124.method_9564());
        return java/lang/Boolean.valueOf(1);
          L1085:
        return java/lang/Boolean.valueOf(((java/util/function/Predicate) objectArr[1]).test(this.state(((net/minecraft/class_2338) objectArr[0]))));
          L1110:
        return java/lang/Boolean.valueOf(((java/util/function/Predicate) objectArr[1]).test(this.state(((net/minecraft/class_2338) objectArr[0])).method_26227()));
          L1138:
        return java/lang/Boolean.valueOf(this.state(((net/minecraft/class_2338) objectArr[0])).method_26215());
          L1155:
        return java/lang/Integer.valueOf(-64);
          L1161:
        return java/lang/Integer.valueOf(384);
          L1168:
        return java/lang/Integer.valueOf(319);
          L1175:
        return java/lang/Integer.valueOf(-4);
          L1181:
        return java/lang/Integer.valueOf(20);
          L1187:
        return java/lang/Long.valueOf(this.seed);
          L1195:
        return java/lang/Boolean.valueOf(1);
          L1200:
        o7 = ((net/minecraft/class_2338) objectArr[0]);
        return this.gen.method_12098().method_38109(net/minecraft/class_5742.method_33100(o7.method_10263()), net/minecraft/class_5742.method_33100(o7.method_10264()), net/minecraft/class_5742.method_33100(o7.method_10260()), this.noise.method_42371());
          L1250:
        return null;
          L1252:
        return java/lang/Integer.valueOf(java/lang/System.identityHashCode(object));
          L1260:
        if (object != objectArr[0]) goto L1271;
        goto L1272;
          L1271:
          L1272:
        return java/lang/Boolean.valueOf(0);
          L1276:
        return 'SeedGeodes.Stand';
          L1280:
        if (method.isDefault() == 0) goto L1294;
        return java/lang/reflect/InvocationHandler.invokeDefault(object, method, objectArr);
          L1294:
        o5 = dev/sober/util/SeedGeodes$Stand.WARNED;
        synchronized (dev/sober/util/SeedGeodes$Stand.WARNED) { /* ... */ }
        if (dev/sober/util/SeedGeodes$Stand.WARNED.add(o4) == 0) goto L1327;
        dev/sober/SoberClient.LOG.info('Seed geodes: stand in world asked for {}', o4);
          L1327:
        goto L1341;
        o9 = o5;
        throw o9;
          L1341:
        o5 = method.getReturnType();
        if (o5 != java/lang/Boolean.TYPE) goto L1360;
        return java/lang/Boolean.valueOf(0);
          L1360:
        if (o5 != java/lang/Integer.TYPE) goto L1373;
        return java/lang/Integer.valueOf(0);
          L1373:
        if (o5 != java/lang/Long.TYPE) goto L1386;
        return java/lang/Long.valueOf(0L);
          L1386:
        if (o5 != java/lang/Float.TYPE) goto L1399;
        return java/lang/Float.valueOf(0.0f);
          L1399:
        if (o5 != java/lang/Double.TYPE) goto L1412;
        return java/lang/Double.valueOf(0.0);
          L1412:
        return null;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new java/util/HashSet();
        dev/sober/util/SeedGeodes$Stand.WARNED = new java/util/HashSet();
        return;
    }
}
