// === dev/sober/modules/LightFinder$Show   (dev/sober/modules/LightFinder$Show.class)
final enum class LightFinder$Show extends java/lang/Enum {
    static final enum LightFinder$Show Sources;
    static final enum LightFinder$Show LitArea;
    static final enum LightFinder$Show Both;
    private static final /*syn*/ LightFinder$Show[] $VALUES;
    
    static LightFinder$Show[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/LightFinder$Show;) dev/sober/modules/LightFinder$Show.$VALUES.clone());
    }
    
    static LightFinder$Show valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/LightFinder$Show) java/lang/Enum.valueOf(class dev/sober/modules/LightFinder$Show, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ LightFinder$Show[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/modules/LightFinder$Show[] */
        new array[0] = dev/sober/modules/LightFinder$Show.Sources;
        new array[1] = dev/sober/modules/LightFinder$Show.LitArea;
        new array[2] = dev/sober/modules/LightFinder$Show.Both;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/modules/LightFinder$Show('Sources', 0);
        dev/sober/modules/LightFinder$Show.Sources = new dev/sober/modules/LightFinder$Show('Sources', 0);
        new dev/sober/modules/LightFinder$Show('LitArea', 1);
        dev/sober/modules/LightFinder$Show.LitArea = new dev/sober/modules/LightFinder$Show('LitArea', 1);
        new dev/sober/modules/LightFinder$Show('Both', 2);
        dev/sober/modules/LightFinder$Show.Both = new dev/sober/modules/LightFinder$Show('Both', 2);
        dev/sober/modules/LightFinder$Show.$VALUES = dev/sober/modules/LightFinder$Show.$values();
        return;
    }
}
