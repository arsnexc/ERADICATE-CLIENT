// === dusk/ItemGlow$Mobs   (dusk/ItemGlow$Mobs.class)
final enum class ItemGlow$Mobs extends java/lang/Enum {
    static final enum ItemGlow$Mobs Off;
    static final enum ItemGlow$Mobs Monsters;
    static final enum ItemGlow$Mobs All;
    private static final /*syn*/ ItemGlow$Mobs[] $VALUES;
    
    static ItemGlow$Mobs[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/ItemGlow$Mobs;) dusk/ItemGlow$Mobs.$VALUES.clone());
    }
    
    static ItemGlow$Mobs valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/ItemGlow$Mobs) java/lang/Enum.valueOf(class dusk/ItemGlow$Mobs, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ ItemGlow$Mobs[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/ItemGlow$Mobs[] */
        new array[0] = dusk/ItemGlow$Mobs.Off;
        new array[1] = dusk/ItemGlow$Mobs.Monsters;
        new array[2] = dusk/ItemGlow$Mobs.All;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/ItemGlow$Mobs('Off', 0);
        dusk/ItemGlow$Mobs.Off = new dusk/ItemGlow$Mobs('Off', 0);
        new dusk/ItemGlow$Mobs('Monsters', 1);
        dusk/ItemGlow$Mobs.Monsters = new dusk/ItemGlow$Mobs('Monsters', 1);
        new dusk/ItemGlow$Mobs('All', 2);
        dusk/ItemGlow$Mobs.All = new dusk/ItemGlow$Mobs('All', 2);
        dusk/ItemGlow$Mobs.$VALUES = dusk/ItemGlow$Mobs.$values();
        return;
    }
}
