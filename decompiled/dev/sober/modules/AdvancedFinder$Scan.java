// === dev/sober/modules/AdvancedFinder$Scan   (dev/sober/modules/AdvancedFinder$Scan.class)
final class AdvancedFinder$Scan extends java/lang/Object {
    final NetheriteChunkTracker$Candidate section;
    final BitSet probed;
    final int[] stamp;
    final int total;
    final int[] missing;
     int missingCount;
     int missingAt;
     int sent;
     boolean dirty;
    
     void <init>(NetheriteChunkTracker$Candidate netheriteChunkTrackerCandidate, int int) {
            // stack=4 locals=3 len=26
        super();
        new java/util/BitSet(4096);
        this.probed = new java/util/BitSet(4096);
        4096.stamp = new prim array;
        4096.missing = new prim array;
        this.missingAt = -1000;
        this.section = netheriteChunkTrackerCandidate;
        this.total = int;
        return;
    }
}
