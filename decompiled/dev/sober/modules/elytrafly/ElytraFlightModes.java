// === dev/sober/modules/elytrafly/ElytraFlightModes   (dev/sober/modules/elytrafly/ElytraFlightModes.class)
final enum class ElytraFlightModes extends java/lang/Enum {
    static final enum ElytraFlightModes Vanilla;
    static final enum ElytraFlightModes Pitch40;
    static final enum ElytraFlightModes Bounce;
    private static final /*syn*/ ElytraFlightModes[] $VALUES;
    
    static ElytraFlightModes[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/elytrafly/ElytraFlightModes;) dev/sober/modules/elytrafly/ElytraFlightModes.$VALUES.clone());
    }
    
    static ElytraFlightModes valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/elytrafly/ElytraFlightModes) java/lang/Enum.valueOf(class dev/sober/modules/elytrafly/ElytraFlightModes, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ElytraFlightModes[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/modules/elytrafly/ElytraFlightModes[] */
        new array[0] = dev/sober/modules/elytrafly/ElytraFlightModes.Vanilla;
        new array[1] = dev/sober/modules/elytrafly/ElytraFlightModes.Pitch40;
        new array[2] = dev/sober/modules/elytrafly/ElytraFlightModes.Bounce;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dev/sober/modules/elytrafly/ElytraFlightModes('Vanilla', 0);
        dev/sober/modules/elytrafly/ElytraFlightModes.Vanilla = new dev/sober/modules/elytrafly/ElytraFlightModes('Vanilla', 0);
        new dev/sober/modules/elytrafly/ElytraFlightModes('Pitch40', 1);
        dev/sober/modules/elytrafly/ElytraFlightModes.Pitch40 = new dev/sober/modules/elytrafly/ElytraFlightModes('Pitch40', 1);
        new dev/sober/modules/elytrafly/ElytraFlightModes('Bounce', 2);
        dev/sober/modules/elytrafly/ElytraFlightModes.Bounce = new dev/sober/modules/elytrafly/ElytraFlightModes('Bounce', 2);
        dev/sober/modules/elytrafly/ElytraFlightModes.$VALUES = dev/sober/modules/elytrafly/ElytraFlightModes.$values();
        return;
    }
}
