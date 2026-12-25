// === dev/sober/modules/RelogMethod$Trigger   (dev/sober/modules/RelogMethod$Trigger.class)
final enum class RelogMethod$Trigger extends java/lang/Enum {
    static final enum RelogMethod$Trigger Below;
    static final enum RelogMethod$Trigger Above;
    private static final /*syn*/ RelogMethod$Trigger[] $VALUES;
    
    static RelogMethod$Trigger[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/RelogMethod$Trigger;) dev/sober/modules/RelogMethod$Trigger.$VALUES.clone());
    }
    
    static RelogMethod$Trigger valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/RelogMethod$Trigger) java/lang/Enum.valueOf(class dev/sober/modules/RelogMethod$Trigger, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ RelogMethod$Trigger[] $values() {
            // stack=4 locals=0 len=11
        /* new dev/sober/modules/RelogMethod$Trigger[] */
        new array[0] = dev/sober/modules/RelogMethod$Trigger.Below;
        new array[1] = dev/sober/modules/RelogMethod$Trigger.Above;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=15
        new dev/sober/modules/RelogMethod$Trigger('Below', 0);
        dev/sober/modules/RelogMethod$Trigger.Below = new dev/sober/modules/RelogMethod$Trigger('Below', 0);
        new dev/sober/modules/RelogMethod$Trigger('Above', 1);
        dev/sober/modules/RelogMethod$Trigger.Above = new dev/sober/modules/RelogMethod$Trigger('Above', 1);
        dev/sober/modules/RelogMethod$Trigger.$VALUES = dev/sober/modules/RelogMethod$Trigger.$values();
        return;
    }
}
