// === dusk/cord/ClientWidgets$Preset   (dusk/cord/ClientWidgets$Preset.class)
final enum class ClientWidgets$Preset extends java/lang/Enum {
    static final enum ClientWidgets$Preset Custom;
    static final enum ClientWidgets$Preset Clean;
    static final enum ClientWidgets$Preset Combat;
    static final enum ClientWidgets$Preset Explore;
    private static final /*syn*/ ClientWidgets$Preset[] $VALUES;
    
    static ClientWidgets$Preset[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/ClientWidgets$Preset;) dusk/cord/ClientWidgets$Preset.$VALUES.clone());
    }
    
    static ClientWidgets$Preset valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/ClientWidgets$Preset) java/lang/Enum.valueOf(class dusk/cord/ClientWidgets$Preset, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ClientWidgets$Preset[] $values() {
            // stack=4 locals=0 len=19
        /* new dusk/cord/ClientWidgets$Preset[] */
        new array[0] = dusk/cord/ClientWidgets$Preset.Custom;
        new array[1] = dusk/cord/ClientWidgets$Preset.Clean;
        new array[2] = dusk/cord/ClientWidgets$Preset.Combat;
        new array[3] = dusk/cord/ClientWidgets$Preset.Explore;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=27
        new dusk/cord/ClientWidgets$Preset('Custom', 0);
        dusk/cord/ClientWidgets$Preset.Custom = new dusk/cord/ClientWidgets$Preset('Custom', 0);
        new dusk/cord/ClientWidgets$Preset('Clean', 1);
        dusk/cord/ClientWidgets$Preset.Clean = new dusk/cord/ClientWidgets$Preset('Clean', 1);
        new dusk/cord/ClientWidgets$Preset('Combat', 2);
        dusk/cord/ClientWidgets$Preset.Combat = new dusk/cord/ClientWidgets$Preset('Combat', 2);
        new dusk/cord/ClientWidgets$Preset('Explore', 3);
        dusk/cord/ClientWidgets$Preset.Explore = new dusk/cord/ClientWidgets$Preset('Explore', 3);
        dusk/cord/ClientWidgets$Preset.$VALUES = dusk/cord/ClientWidgets$Preset.$values();
        return;
    }
}
