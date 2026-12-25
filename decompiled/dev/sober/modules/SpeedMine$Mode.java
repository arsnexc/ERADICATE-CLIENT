// === dev/sober/modules/SpeedMine$Mode   (dev/sober/modules/SpeedMine$Mode.class)
final enum class SpeedMine$Mode extends java/lang/Enum {
    static final enum SpeedMine$Mode Damage;
    static final enum SpeedMine$Mode Finish;
    static final enum SpeedMine$Mode Haste;
    private final String title;
    private static final /*syn*/ SpeedMine$Mode[] $VALUES;
    
    static SpeedMine$Mode[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/modules/SpeedMine$Mode;) dev/sober/modules/SpeedMine$Mode.$VALUES.clone());
    }
    
    static SpeedMine$Mode valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/modules/SpeedMine$Mode) java/lang/Enum.valueOf(class dev/sober/modules/SpeedMine$Mode, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.title = s2;
        return;
    }
    
     String toString() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
    private static /*syn*/ SpeedMine$Mode[] $values() {
            // stack=4 locals=0 len=15
        /* new dev/sober/modules/SpeedMine$Mode[] */
        new array[0] = dev/sober/modules/SpeedMine$Mode.Damage;
        new array[1] = dev/sober/modules/SpeedMine$Mode.Finish;
        new array[2] = dev/sober/modules/SpeedMine$Mode.Haste;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=24
        new dev/sober/modules/SpeedMine$Mode('Damage', 0, 'Damage');
        dev/sober/modules/SpeedMine$Mode.Damage = new dev/sober/modules/SpeedMine$Mode('Damage', 0, 'Damage');
        new dev/sober/modules/SpeedMine$Mode('Finish', 1, 'Early Finish');
        dev/sober/modules/SpeedMine$Mode.Finish = new dev/sober/modules/SpeedMine$Mode('Finish', 1, 'Early Finish');
        new dev/sober/modules/SpeedMine$Mode('Haste', 2, 'Haste');
        dev/sober/modules/SpeedMine$Mode.Haste = new dev/sober/modules/SpeedMine$Mode('Haste', 2, 'Haste');
        dev/sober/modules/SpeedMine$Mode.$VALUES = dev/sober/modules/SpeedMine$Mode.$values();
        return;
    }
}
