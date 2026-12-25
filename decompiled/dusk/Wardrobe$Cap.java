// === dusk/Wardrobe$Cap   (dusk/Wardrobe$Cap.class)
final enum class Wardrobe$Cap extends java/lang/Enum {
    static final enum Wardrobe$Cap Santa;
    static final enum Wardrobe$Cap Elf;
    static final enum Wardrobe$Cap Frost;
    static final enum Wardrobe$Cap Reindeer;
    static final enum Wardrobe$Cap Beanie;
    private static final /*syn*/ Wardrobe$Cap[] $VALUES;
    
    static Wardrobe$Cap[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Wardrobe$Cap;) dusk/Wardrobe$Cap.$VALUES.clone());
    }
    
    static Wardrobe$Cap valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Wardrobe$Cap) java/lang/Enum.valueOf(class dusk/Wardrobe$Cap, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ Wardrobe$Cap[] $values() {
            // stack=4 locals=0 len=23
        /* new dusk/Wardrobe$Cap[] */
        new array[0] = dusk/Wardrobe$Cap.Santa;
        new array[1] = dusk/Wardrobe$Cap.Elf;
        new array[2] = dusk/Wardrobe$Cap.Frost;
        new array[3] = dusk/Wardrobe$Cap.Reindeer;
        new array[4] = dusk/Wardrobe$Cap.Beanie;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=33
        new dusk/Wardrobe$Cap('Santa', 0);
        dusk/Wardrobe$Cap.Santa = new dusk/Wardrobe$Cap('Santa', 0);
        new dusk/Wardrobe$Cap('Elf', 1);
        dusk/Wardrobe$Cap.Elf = new dusk/Wardrobe$Cap('Elf', 1);
        new dusk/Wardrobe$Cap('Frost', 2);
        dusk/Wardrobe$Cap.Frost = new dusk/Wardrobe$Cap('Frost', 2);
        new dusk/Wardrobe$Cap('Reindeer', 3);
        dusk/Wardrobe$Cap.Reindeer = new dusk/Wardrobe$Cap('Reindeer', 3);
        new dusk/Wardrobe$Cap('Beanie', 4);
        dusk/Wardrobe$Cap.Beanie = new dusk/Wardrobe$Cap('Beanie', 4);
        dusk/Wardrobe$Cap.$VALUES = dusk/Wardrobe$Cap.$values();
        return;
    }
}
