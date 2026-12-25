// === dev/sober/modules/AdvancedFinder   (dev/sober/modules/AdvancedFinder.class)
final class AdvancedFinder extends java/lang/Object {
    private static final double REACH;
    private static final double PROBES_PER_TICK;
    private static final double BURST;
    private static final int RECOUNT_INTERVAL_TICKS;
    private static final int MAX_REVEALED;
    private final NetheriteFinder module;
    private final Map scans;
    private final Set done;
    private final Set revealed;
    private boolean armed;
    private int ticks;
    private double budget;
    private int recountCooldown;
    private static final int MISSING_REFRESH_TICKS;
    private int handWarning;
    private String lastReason;
    private class_638 level;
    
     void <init>(NetheriteFinder netheriteFinder) {
            // stack=3 locals=2 len=24
        super();
        new java/util/HashMap();
        this.scans = new java/util/HashMap();
        new java/util/HashSet();
        this.done = new java/util/HashSet();
        new java/util/LinkedHashSet();
        this.revealed = new java/util/LinkedHashSet();
        this.lastReason = '';
        this.module = netheriteFinder;
        return;
    }
    
     boolean armed() {
            // stack=1 locals=1 len=3
        return this.armed;
    }
    
     Collection revealed() {
            // stack=1 locals=1 len=3
        return this.revealed;
    }
    
     boolean isDone(NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate) {
            // stack=2 locals=2 len=5
        return this.done.contains(netheriteChunkTrackerCandidate);
    }
    
     float progress(NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate) {
            // stack=2 locals=3 len=18
        if (this.armed == 0) goto L23;
        goto L24;
          L23:
          L24:
        o2 = null;
        if (o2 != null) goto L34;
        goto L38;
          L34:
          L38:
        return dev/sober/modules/AdvancedFinder.fraction(o2);
    }
    
    private static float fraction(AdvancedFinder$Scan advancedFinderScan) {
            // stack=3 locals=1 len=15
        if (advancedFinderScan.total != 0) goto L11;
        goto L26;
          L11:
          L26:
        return java/lang/Math.min(1.0f, (float) advancedFinderScan.sent / (float) advancedFinderScan.total);
    }
    
     void forEachProbe(class_243 class_243, double double, int int, float float, AdvancedFinder$ProbeVisitor advancedFinderProbeVisitor) {
            // stack=6 locals=26 len=134
        if (this.armed == 0) goto L265;
        d7 = double * double;
        i9 = 0;
        o10 = this.scans.values().iterator();
          L31:
        if (o10.hasNext() == 0) goto L265;
        o11 = ((dev/sober/modules/AdvancedFinder$Scan) o10.next());
        if (Float.compare(dev/sober/modules/AdvancedFinder.fraction(o11), float) >= 0) goto L262;
        i12 = o11.section.chunkX() << 4;
        i13 = o11.section.sectionY() << 4;
        i14 = o11.section.chunkZ() << 4;
        i15 = 0;
          L103:
        if (i15 >= 4096) goto L262;
        i16 = o11.stamp[i15];
        if (i16 == 0) goto L256;
        i17 = i12 + i15 & 15;
        i18 = i13 + i15 >> 8;
        i19 = i14 + i15 >> 4 & 15;
        d20 = (double) i17 + 0.5 - class_243.field_1352;
        d22 = (double) i18 + 0.5 - class_243.field_1351;
        d24 = (double) i19 + 0.5 - class_243.field_1350;
        if (Double.compare(d20 * d20 + d22 * d22 + d24 * d24, d7) > 0) goto L256;
        advancedFinderProbeVisitor.visit(i17, i18, i19, this.ticks - i16 + 1);
        i9 += 1;
        if (i9 < int) goto L256;
        return;
          L256:
        i15 += 1;
        goto L103;
          L262:
        goto L31;
          L265:
        return;
    }
    
     void forEachMissing(class_243 class_243, double double, int int, float float, AdvancedFinder$MissingVisitor advancedFinderMissingVisitor) {
            // stack=6 locals=26 len=135
        if (this.armed == 0) goto L272;
        d7 = double * double;
        i9 = 0;
        o10 = this.scans.values().iterator();
          L31:
        if (o10.hasNext() == 0) goto L272;
        o11 = ((dev/sober/modules/AdvancedFinder$Scan) o10.next());
        if (Float.compare(dev/sober/modules/AdvancedFinder.fraction(o11), float) < 0) goto L269;
        this.refreshMissing(o11);
        i12 = o11.section.chunkX() << 4;
        i13 = o11.section.sectionY() << 4;
        i14 = o11.section.chunkZ() << 4;
        i15 = 0;
          L109:
        if (i15 >= o11.missingCount) goto L269;
        i16 = o11.missing[i15];
        if (o11.probed.get(i16) != 0) goto L263;
        i17 = i12 + i16 & 15;
        i18 = i13 + i16 >> 8;
        i19 = i14 + i16 >> 4 & 15;
        d20 = (double) i17 + 0.5 - class_243.field_1352;
        d22 = (double) i18 + 0.5 - class_243.field_1351;
        d24 = (double) i19 + 0.5 - class_243.field_1350;
        if (Double.compare(d20 * d20 + d22 * d22 + d24 * d24, d7) > 0) goto L263;
        advancedFinderMissingVisitor.visit(i17, i18, i19);
        i9 += 1;
        if (i9 < int) goto L263;
        return;
          L263:
        i15 += 1;
        goto L109;
          L269:
        goto L31;
          L272:
        return;
    }
    
    private void refreshMissing(AdvancedFinder$Scan advancedFinderScan) {
            // stack=6 locals=8 len=89
        if (this.level == null) goto L166;
        if (this.ticks - advancedFinderScan.missingAt < 10) goto L166;
        advancedFinderScan.missingAt = this.ticks;
        i2 = advancedFinderScan.section.chunkX() << 4;
        i3 = advancedFinderScan.section.sectionY() << 4;
        i4 = advancedFinderScan.section.chunkZ() << 4;
        new net/minecraft/class_2338$class_2339();
        o5 = new net/minecraft/class_2338$class_2339();
        i6 = 0;
        i7 = advancedFinderScan.probed.nextClearBit(0);
          L82:
        if (i7 >= 4096) goto L160;
        o5.method_10103(i2 + i7 & 15, i3 + i7 >> 8, i4 + i7 >> 4 & 15);
        if (dev/sober/modules/AdvancedFinder.worthProbing(this.level, o5) == 0) goto L144;
        i6 += 1;
        advancedFinderScan.missing[i6] = i7;
          L144:
        i7 = advancedFinderScan.probed.nextClearBit(i7 + 1);
        goto L82;
          L160:
        advancedFinderScan.missingCount = i6;
          L166:
        return;
    }
    
     void arm() {
            // stack=2 locals=1 len=7
        this.armed = 1;
        this.lastReason = '';
        return;
    }
    
     void disarm(class_310 class_310) {
            // stack=2 locals=2 len=7
        this.armed = 0;
        this.lastReason = '';
        return;
    }
    
     void reset(class_310 class_310) {
            // stack=3 locals=2 len=19
        this.disarm(class_310);
        this.scans.clear();
        this.done.clear();
        this.revealed.clear();
        this.budget = 0.0;
        this.level = null;
        return;
    }
    
     boolean onRevealed(class_2338 class_2338) {
            // stack=6 locals=4 len=69
        new dev/sober/util/netherite/NetheriteChunkTracker$Candidate(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4, class_2338.method_10264() >> 4);
        o2 = new dev/sober/util/netherite/NetheriteChunkTracker$Candidate(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4, class_2338.method_10264() >> 4);
        if (this.revealed.add(class_2338) != 0) goto L41;
        return 0;
          L41:
        if (this.revealed.size() <= 256) goto L79;
        o3 = this.revealed.iterator();
        o3.next();
        o3.remove();
          L79:
        if (this.armed == 0) goto L153;
        if (this.scans.remove(o2) == null) goto L153;
        this.done.add(o2);
        dev/sober/chat/ModuleChat.send(this.module, dev/sober/chat/ModuleChat.body().text('Ancient debris ').good('found').text(' at ').coords(class_2338.method_10263(), class_2338.method_10264(), class_2338.method_10260()));
          L153:
        return 1;
    }
    
     void maintain(class_310 class_310) {
            // stack=2 locals=3 len=29
        o2 = class_310.field_1687;
        if (o2 != this.level) goto L36;
        if (o2 == null) goto L68;
        this.revealed.removeIf([lambda: test(o2)]);
        goto L68;
          L36:
        this.scans.clear();
        this.done.clear();
        this.revealed.clear();
        this.level = o2;
          L68:
        return;
    }
    
     void tick(class_310 class_310) {
            // stack=7 locals=11 len=196
        if (this.armed == 0) goto L436;
        o2 = class_310.field_1724;
        o3 = class_310.field_1687;
        if (o2 == null) goto L436;
        if (o3 == null) goto L436;
        if (o2.field_3944 == null) goto L436;
        if (class_310.field_1761 == null) goto L436;
        this.ticks = this.ticks + 1;
        this.budget = java/lang/Math.min(600.0, this.budget + 18.0);
        if (this.handWarning <= 0) goto L84;
        this.handWarning = this.handWarning - 1;
          L84:
        if (dev/sober/util/netherite/NetheriteChunkTracker.isNether(o3) != 0) goto L101;
        this.hold('Not in the Nether');
        goto L436;
          L101:
        this.lastReason = '';
        if (class_310.field_1755 != null) goto L436;
        if (o2.method_6115() != 0) goto L436;
        if (class_310.field_1761.method_2923() != 0) goto L436;
        o4 = o2.method_33571();
        this.refreshScans(o3, o4);
        if (this.scans.isEmpty() != 0) goto L436;
        if (Double.compare(this.budget, 1.0) < 0) goto L436;
        o5 = this.collect(o3, o4);
        if (o5.isEmpty() != 0) goto L436;
        i6 = o2.method_31548().method_67532();
        i7 = dev/sober/modules/AdvancedFinder.probeSlot(o2, i6);
        if (i7 >= 0) goto L239;
        if (this.handWarning > 0) goto L436;
        this.handWarning = 200;
        dev/sober/chat/ModuleChat.send(this.module, dev/sober/chat/ModuleChat.body().text('Hotbar needs an empty or non-tool slot'));
        goto L436;
          L239:
        if (i7 == i6) goto L262;
        new net/minecraft/class_2868(i7);
        o2.field_3944.method_52787(new net/minecraft/class_2868(i7));
          L262:
        o8 = null;
        o9 = o5.iterator();
          L274:
        if (o9.hasNext() == 0) goto L398;
        o10 = ((dev/sober/modules/AdvancedFinder$Probe) o9.next());
        if (Double.compare(this.budget, 1.0) >= 0) goto L308;
        goto L398;
          L308:
        dev/sober/modules/AdvancedFinder.sendAction(o2, o3, net/minecraft/class_2846$class_2847.field_12968, o10.pos());
        o10.scan().probed.set(o10.index());
        o10.scan().sent = o10.scan().sent + 1;
        o10.scan().stamp[o10.index()] = this.ticks;
        o10.scan().dirty = 1;
        this.budget = this.budget - 1.0;
        o8 = o10.pos();
        goto L274;
          L398:
        if (o8 == null) goto L413;
        dev/sober/modules/AdvancedFinder.sendAction(o2, o3, net/minecraft/class_2846$class_2847.field_12971, o8);
          L413:
        if (i7 == i6) goto L436;
        new net/minecraft/class_2868(i6);
        o2.field_3944.method_52787(new net/minecraft/class_2868(i6));
          L436:
        return;
    }
    
    private void refreshScans(class_638 class_638, class_243 class_243) {
            // stack=7 locals=7 len=125
        new java/util/HashSet(dev/sober/util/netherite/NetheriteChunkTracker.snapshot());
        o3 = new java/util/HashSet(dev/sober/util/netherite/NetheriteChunkTracker.snapshot());
        this.scans.keySet().retainAll(o3);
        o4 = o3.iterator();
          L35:
        if (o4.hasNext() == 0) goto L128;
        o5 = ((dev/sober/util/netherite/NetheriteChunkTracker$Candidate) o4.next());
        if (this.done.contains(o5) != 0) goto L125;
        if (this.scans.containsKey(o5) != 0) goto L125;
        if (Double.compare(dev/sober/modules/AdvancedFinder.distanceToSectionSq(class_243, o5), 25.0) > 0) goto L125;
        new dev/sober/modules/AdvancedFinder$Scan(o5, dev/sober/modules/AdvancedFinder.countProbeable(class_638, o5));
        this.scans.put(o5, new dev/sober/modules/AdvancedFinder$Scan(o5, dev/sober/modules/AdvancedFinder.countProbeable(class_638, o5)));
          L125:
        goto L35;
          L128:
        this.recountCooldown.recountCooldown = this.recountCooldown - 1;
        if (this > 0) goto L305;
        this.recountCooldown = 10;
        o4 = this.scans.values().iterator();
          L164:
        if (o4.hasNext() == 0) goto L305;
        o5 = ((dev/sober/modules/AdvancedFinder$Scan) o4.next());
        if (o5.dirty == 0) goto L302;
        o5.dirty = 0;
        if (dev/sober/modules/AdvancedFinder.hasUnprobed(class_638, o5) != 0) goto L302;
        o4.remove();
        this.done.add(o5.section);
        o6 = o5.section;
        dev/sober/chat/ModuleChat.send(this.module, dev/sober/chat/ModuleChat.body().text('Section ').good('clean').text(' at ').coords(o6.chunkX() * 16 + 8, o6.sectionY() * 16 + 8, o6.chunkZ() * 16 + 8));
          L302:
        goto L164;
          L305:
        return;
    }
    
    private List collect(class_638 class_638, class_243 class_243) {
            // stack=7 locals=31 len=222
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
        i5 = (int) java/lang/Math.ceil(5.0);
        i6 = (int) java/lang/Math.floor(class_243.field_1352);
        i7 = (int) java/lang/Math.floor(class_243.field_1351);
        i8 = (int) java/lang/Math.floor(class_243.field_1350);
        new net/minecraft/class_2338$class_2339();
        o9 = new net/minecraft/class_2338$class_2339();
        o10 = this.scans.values().iterator();
          L81:
        if (o10.hasNext() == 0) goto L440;
        o11 = ((dev/sober/modules/AdvancedFinder$Scan) o10.next());
        i12 = o11.section.chunkX() << 4;
        i13 = o11.section.sectionY() << 4;
        i14 = o11.section.chunkZ() << 4;
        i15 = java/lang/Math.max(i12, i6 - i5);
        i16 = java/lang/Math.min(i12 + 15, i6 + i5);
        i17 = java/lang/Math.max(i13, i7 - i5);
        i18 = java/lang/Math.min(i13 + 15, i7 + i5);
        i19 = java/lang/Math.max(i14, i8 - i5);
        i20 = java/lang/Math.min(i14 + 15, i8 + i5);
        i21 = i15;
          L224:
        if (i21 > i16) goto L437;
        i22 = i17;
          L235:
        if (i22 > i18) goto L431;
        i23 = i19;
          L246:
        if (i23 > i20) goto L425;
        i24 = i21 & 15;
        i25 = i22 & 15;
        i26 = i23 & 15;
        i27 = i25 << 8 | i26 << 4 | i24;
        if (o11.probed.get(i27) != 0) goto L419;
        o9.method_10103(i21, i22, i23);
        d28 = dev/sober/modules/AdvancedFinder.distanceToBlockSq(class_243, o9);
        if (Double.compare(d28, 25.0) > 0) goto L419;
        if (dev/sober/modules/AdvancedFinder.worthProbing(class_638, o9) != 0) goto L353;
        o11.probed.set(i27);
        goto L419;
          L353:
        new dev/sober/modules/AdvancedFinder$Probe(o11, i27, o9.method_10062(), d28);
        o30 = new dev/sober/modules/AdvancedFinder$Probe(o11, i27, o9.method_10062(), d28);
        if (i24 % 3 != 1) goto L409;
        if (i25 % 3 != 1) goto L409;
        if (i26 % 3 != 1) goto L409;
        o3.add(o30);
        goto L419;
          L409:
        o4.add(o30);
          L419:
        i23 += 1;
        goto L246;
          L425:
        i22 += 1;
        goto L235;
          L431:
        i21 += 1;
        goto L224;
          L437:
        goto L81;
          L440:
        o3.sort(java/util/Comparator.comparingDouble([lambda: applyAsDouble()]));
        o4.sort(java/util/Comparator.comparingDouble([lambda: applyAsDouble()]));
        o3.addAll(o4);
        return o3;
    }
    
    private static int countProbeable(class_638 class_638, NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate) {
            // stack=6 locals=8 len=55
        i2 = netheriteChunkTrackerCandidate.chunkX() << 4;
        i3 = netheriteChunkTrackerCandidate.sectionY() << 4;
        i4 = netheriteChunkTrackerCandidate.chunkZ() << 4;
        new net/minecraft/class_2338$class_2339();
        o5 = new net/minecraft/class_2338$class_2339();
        i6 = 0;
        i7 = 0;
          L37:
        if (i7 >= 4096) goto L93;
        o5.method_10103(i2 + i7 & 15, i3 + i7 >> 8, i4 + i7 >> 4 & 15);
        if (dev/sober/modules/AdvancedFinder.worthProbing(class_638, o5) == 0) goto L87;
        i6 += 1;
          L87:
        i7 += 1;
        goto L37;
          L93:
        return i6;
    }
    
    private static boolean hasUnprobed(class_638 class_638, AdvancedFinder$Scan advancedFinderScan) {
            // stack=6 locals=7 len=66
        i2 = advancedFinderScan.section.chunkX() << 4;
        i3 = advancedFinderScan.section.sectionY() << 4;
        i4 = advancedFinderScan.section.chunkZ() << 4;
        new net/minecraft/class_2338$class_2339();
        o5 = new net/minecraft/class_2338$class_2339();
        i6 = advancedFinderScan.probed.nextClearBit(0);
          L50:
        if (i6 >= 4096) goto L115;
        o5.method_10103(i2 + i6 & 15, i3 + i6 >> 8, i4 + i6 >> 4 & 15);
        if (dev/sober/modules/AdvancedFinder.worthProbing(class_638, o5) == 0) goto L99;
        return 1;
          L99:
        i6 = advancedFinderScan.probed.nextClearBit(i6 + 1);
        goto L50;
          L115:
        return 0;
    }
    
    private static boolean worthProbing(class_638 class_638, class_2338 class_2338) {
            // stack=3 locals=3 len=31
        o2 = class_638.method_8320(class_2338);
        if (o2.method_26215() != 0) goto L59;
        if (o2.method_26227().method_15769() == 0) goto L59;
        if (o2.method_27852(net/minecraft/class_2246.field_22109) != 0) goto L59;
        if (o2.method_26216() == 0) goto L55;
        if (Float.compare(o2.method_26214(class_638, class_2338), 0.0f) <= 0) goto L55;
        goto L60;
          L55:
        goto L60;
          L59:
          L60:
        return 0;
    }
    
    private void hold(String s) {
            // stack=3 locals=2 len=15
        if (s.equals(this.lastReason) != 0) goto L30;
        this.lastReason = s;
        dev/sober/chat/ModuleChat.send(this.module, dev/sober/chat/ModuleChat.body().text(s));
          L30:
        return;
    }
    
    private static void sendAction(class_746 class_746, class_638 class_638, class_2846$class_2847 class_2846class_2847, class_2338 class_2338) {
            // stack=7 locals=8 len=36
        o4 = ((dev/sober/mixin/ClientWorldAccessor) class_638).sober$blockStatePredictionHandler();
        o5 = o4.method_41937();
        new net/minecraft/class_2846(class_2846class_2847, class_2338, net/minecraft/class_2350.field_11036, o5.method_41942());
        class_746.field_3944.method_52787(new net/minecraft/class_2846(class_2846class_2847, class_2338, net/minecraft/class_2350.field_11036, o5.method_41942()));
        if (o5 == null) goto L82;
        o5.close();
        goto L82;
        o6 = <stack-empty>;
        if (o5 == null) goto L79;
        o5.close();
        goto L79;
        o7 = <stack-empty>;
        o6.addSuppressed(o7);
          L79:
        throw o6;
          L82:
        return;
    }
    
    private static double distanceToSectionSq(class_243 class_243, NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate) {
            // stack=10 locals=14 len=72
        d2 = (double) netheriteChunkTrackerCandidate.chunkX() * 16.0;
        d4 = (double) netheriteChunkTrackerCandidate.sectionY() * 16.0;
        d6 = (double) netheriteChunkTrackerCandidate.chunkZ() * 16.0;
        d8 = java/lang/Math.max(0.0, java/lang/Math.max(d2 - class_243.field_1352, class_243.field_1352 - d2 + 16.0));
        d10 = java/lang/Math.max(0.0, java/lang/Math.max(d4 - class_243.field_1351, class_243.field_1351 - d4 + 16.0));
        d12 = java/lang/Math.max(0.0, java/lang/Math.max(d6 - class_243.field_1350, class_243.field_1350 - d6 + 16.0));
        return d8 * d8 + d10 * d10 + d12 * d12;
    }
    
    private static double distanceToBlockSq(class_243 class_243, class_2338 class_2338) {
            // stack=10 locals=8 len=66
        d2 = java/lang/Math.max(0.0, java/lang/Math.max((double) class_2338.method_10263() - class_243.field_1352, class_243.field_1352 - (double) class_2338.method_10263() + 1.0));
        d4 = java/lang/Math.max(0.0, java/lang/Math.max((double) class_2338.method_10264() - class_243.field_1351, class_243.field_1351 - (double) class_2338.method_10264() + 1.0));
        d6 = java/lang/Math.max(0.0, java/lang/Math.max((double) class_2338.method_10260() - class_243.field_1350, class_243.field_1350 - (double) class_2338.method_10260() + 1.0));
        return d2 * d2 + d4 * d4 + d6 * d6;
    }
    
    private static int probeSlot(class_746 class_746, int int) {
            // stack=2 locals=3 len=40
        if (dev/sober/modules/AdvancedFinder.isTool(class_746.method_31548().method_5438(int)) != 0) goto L16;
        return int;
          L16:
        i2 = 0;
          L18:
        if (i2 >= 9) goto L46;
        if (class_746.method_31548().method_5438(i2).method_7960() == 0) goto L40;
        return i2;
          L40:
        i2 += 1;
        goto L18;
          L46:
        i2 = 0;
          L48:
        if (i2 >= 9) goto L76;
        if (dev/sober/modules/AdvancedFinder.isTool(class_746.method_31548().method_5438(i2)) != 0) goto L70;
        return i2;
          L70:
        i2 += 1;
        goto L48;
          L76:
        return 1;
    }
    
    private static boolean isTool(class_1799 class_1799) {
            // stack=2 locals=1 len=4
        return class_1799.method_57826(net/minecraft/class_9334.field_50077);
    }
    
    private static /*syn*/ boolean lambda$maintain$0(class_638 class_638, class_2338 class_2338) {
            // stack=2 locals=2 len=10
        if (class_638.method_8320(class_2338).method_27852(net/minecraft/class_2246.field_22109) != 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
}
