// === dev/sober/modules/sc/ScModuleList$Sort   (dev/sober/modules/sc/ScModuleList$Sort.class)
final enum class ScModuleList$Sort extends java/lang/Enum {
    static final enum ScModuleList$Sort Length;
    static final enum ScModuleList$Sort Alphabetical;
    private static final /*syn*/ ScModuleList$Sort[] $VALUES;
    
    static ScModuleList$Sort[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/sc/ScModuleList$Sort;) dev/sober/modules/sc/ScModuleList$Sort.$VALUES.clone());
    }
    
    static ScModuleList$Sort valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/sc/ScModuleList$Sort) java/lang/Enum.valueOf(class dev/sober/modules/sc/ScModuleList$Sort, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ScModuleList$Sort[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/sc/ScModuleList$Sort[] */
        new array[0] = dev/sober/modules/sc/ScModuleList$Sort.Length;
        new array[1] = dev/sober/modules/sc/ScModuleList$Sort.Alphabetical;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/sc/ScModuleList$Sort('Length', 0);
        dev/sober/modules/sc/ScModuleList$Sort.Length = new dev/sober/modules/sc/ScModuleList$Sort('Length', 0);
        new dev/sober/modules/sc/ScModuleList$Sort('Alphabetical', 1);
        dev/sober/modules/sc/ScModuleList$Sort.Alphabetical = new dev/sober/modules/sc/ScModuleList$Sort('Alphabetical', 1);
        dev/sober/modules/sc/ScModuleList$Sort.$VALUES = dev/sober/modules/sc/ScModuleList$Sort.$values();
        return;
    }
}
