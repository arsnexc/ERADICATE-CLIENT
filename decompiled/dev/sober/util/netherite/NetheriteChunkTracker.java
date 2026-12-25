// === dev/sober/util/netherite/NetheriteChunkTracker   (dev/sober/util/netherite/NetheriteChunkTracker.class)
final class NetheriteChunkTracker extends java/lang/Object {
    static final int MAXIMUM_CANDIDATES;
    private static final int ANCIENT_STATE_ID;
    private static final class_5321 DONUT_NETHER;
    private static final Set CANDIDATES;
    private static WeakReference lastLevel;
    private static class_5321 lastDimension;
    private static NetheriteChunkTracker$CandidateListener listener;
    private static NetheriteChunkTracker$RevealListener revealListener;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void onPacketApplied(class_2596 class_2596) {
            // stack=5 locals=7 len=67
        o1 = net/minecraft/class_310.method_1551().field_1687;
        if (o1 == null) goto L159;
        if (dev/sober/util/netherite/NetheriteChunkTracker.isNether(o1) == 0) goto L159;
        if ((class_2596 instanceof net/minecraft/class_2672) == 0) goto L110;
        o2 = ((net/minecraft/class_2672) class_2596);
        dev/sober/util/netherite/NetheriteChunkTracker.trackLevel(o1);
        o5 = dev/sober/util/netherite/HiddenDebrisScanner.findHiddenSections(o2.method_38598(), o1.method_32890(), o1.method_32891(), dev/sober/util/netherite/NetheriteChunkTracker.ANCIENT_STATE_ID).iterator();
          L59:
        if (o5.hasNext() == 0) goto L107;
        i6 = ((java/lang/Integer) o5.next()).intValue();
        new dev/sober/util/netherite/NetheriteChunkTracker$Candidate(o2.method_11523(), o2.method_11524(), i6);
        dev/sober/util/netherite/NetheriteChunkTracker.add(new dev/sober/util/netherite/NetheriteChunkTracker$Candidate(o2.method_11523(), o2.method_11524(), i6));
        goto L59;
          L107:
        goto L159;
          L110:
        if ((class_2596 instanceof net/minecraft/class_2626) == 0) goto L136;
        o3 = ((net/minecraft/class_2626) class_2596);
        dev/sober/util/netherite/NetheriteChunkTracker.onBlockUpdate(o3.method_11309(), o3.method_11308());
        goto L159;
          L136:
        if ((class_2596 instanceof net/minecraft/class_2637) == 0) goto L159;
        o4 = ((net/minecraft/class_2637) class_2596);
        o4.method_30621([lambda: accept()]);
          L159:
        return;
    }
    
    private static void onBlockUpdate(class_2338 class_2338, class_2680 class_2680) {
            // stack=7 locals=2 len=29
        if (net/minecraft/class_2248.method_9507(class_2680) != dev/sober/util/netherite/NetheriteChunkTracker.ANCIENT_STATE_ID) goto L62;
        if (dev/sober/util/netherite/NetheriteChunkTracker.revealListener == null) goto L28;
        dev/sober/util/netherite/NetheriteChunkTracker.revealListener.onRevealed(class_2338.method_10062());
          L28:
        new dev/sober/util/netherite/NetheriteChunkTracker$Candidate(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4, class_2338.method_10264() >> 4);
        dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES.remove(new dev/sober/util/netherite/NetheriteChunkTracker$Candidate(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4, class_2338.method_10264() >> 4));
          L62:
        return;
    }
    
    private static void add(NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate) {
            // stack=2 locals=2 len=26
        if (dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES.contains(netheriteChunkTrackerCandidate) != 0) goto L73;
        if (dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES.size() < 512) goto L48;
        o1 = dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES.iterator();
        o1.next();
        o1.remove();
          L48:
        dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES.add(netheriteChunkTrackerCandidate);
        if (dev/sober/util/netherite/NetheriteChunkTracker.listener == null) goto L73;
        dev/sober/util/netherite/NetheriteChunkTracker.listener.onCandidate(netheriteChunkTrackerCandidate);
          L73:
        return;
    }
    
    private static void trackLevel(class_638 class_638) {
            // stack=3 locals=2 len=21
        o1 = class_638.method_27983();
        if (class_638 != dev/sober/util/netherite/NetheriteChunkTracker.lastLevel.get()) goto L25;
        if (o1.equals(dev/sober/util/netherite/NetheriteChunkTracker.lastDimension) != 0) goto L48;
          L25:
        dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES.clear();
        new java/lang/ref/WeakReference(class_638);
        dev/sober/util/netherite/NetheriteChunkTracker.lastLevel = new java/lang/ref/WeakReference(class_638);
        dev/sober/util/netherite/NetheriteChunkTracker.lastDimension = o1;
          L48:
        return;
    }
    
    static boolean isNether(class_638 class_638) {
            // stack=2 locals=2 len=19
        o1 = class_638.method_27983();
        if (o1 == net/minecraft/class_1937.field_25180) goto L37;
        if (dev/sober/util/netherite/NetheriteChunkTracker.DONUT_NETHER.equals(o1) != 0) goto L37;
        if (class_638.method_40134().method_40225(net/minecraft/class_7134.field_37667) == 0) goto L41;
          L37:
        goto L42;
          L41:
          L42:
        return 0;
    }
    
    static List snapshot() {
            // stack=2 locals=0 len=10
        if (net/minecraft/class_310.method_1551().field_1687 == dev/sober/util/netherite/NetheriteChunkTracker.lastLevel.get()) goto L21;
        goto L27;
          L21:
          L27:
        return java/util/List.copyOf(dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES);
    }
    
    static void setListener(NetheriteChunkTracker$CandidateListener netheriteChunkTrackerCandidateListener) {
            // stack=1 locals=1 len=3
        dev/sober/util/netherite/NetheriteChunkTracker.listener = netheriteChunkTrackerCandidateListener;
        return;
    }
    
    static void setRevealListener(NetheriteChunkTracker$RevealListener netheriteChunkTrackerRevealListener) {
            // stack=1 locals=1 len=3
        dev/sober/util/netherite/NetheriteChunkTracker.revealListener = netheriteChunkTrackerRevealListener;
        return;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=20
        dev/sober/util/netherite/NetheriteChunkTracker.ANCIENT_STATE_ID = net/minecraft/class_2248.method_9507(net/minecraft/class_2246.field_22109.method_9564());
        dev/sober/util/netherite/NetheriteChunkTracker.DONUT_NETHER = net/minecraft/class_5321.method_29179(net/minecraft/class_7924.field_41223, net/minecraft/class_2960.method_60655('worlds', 'smp_nether'));
        new java/util/LinkedHashSet();
        dev/sober/util/netherite/NetheriteChunkTracker.CANDIDATES = new java/util/LinkedHashSet();
        new java/lang/ref/WeakReference(null);
        dev/sober/util/netherite/NetheriteChunkTracker.lastLevel = new java/lang/ref/WeakReference(null);
        return;
    }
}
