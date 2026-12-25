// === dusk/Dusk$Weapon   (dusk/Dusk$Weapon.class)
final enum class Dusk$Weapon extends java/lang/Enum {
    static final enum Dusk$Weapon Amethyst;
    static final enum Dusk$Weapon Sunfire;
    static final enum Dusk$Weapon Frost;
    private static final /*syn*/ Dusk$Weapon[] $VALUES;
    
    static Dusk$Weapon[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Dusk$Weapon;) dusk/Dusk$Weapon.$VALUES.clone());
    }
    
    static Dusk$Weapon valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Dusk$Weapon) java/lang/Enum.valueOf(class dusk/Dusk$Weapon, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Dusk$Weapon[] $values() {
            // stack=4 locals=0 len=15
        /* new dusk/Dusk$Weapon[] */
        new array[0] = dusk/Dusk$Weapon.Amethyst;
        new array[1] = dusk/Dusk$Weapon.Sunfire;
        new array[2] = dusk/Dusk$Weapon.Frost;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=21
        new dusk/Dusk$Weapon('Amethyst', 0);
        dusk/Dusk$Weapon.Amethyst = new dusk/Dusk$Weapon('Amethyst', 0);
        new dusk/Dusk$Weapon('Sunfire', 1);
        dusk/Dusk$Weapon.Sunfire = new dusk/Dusk$Weapon('Sunfire', 1);
        new dusk/Dusk$Weapon('Frost', 2);
        dusk/Dusk$Weapon.Frost = new dusk/Dusk$Weapon('Frost', 2);
        dusk/Dusk$Weapon.$VALUES = dusk/Dusk$Weapon.$values();
        return;
    }
}
