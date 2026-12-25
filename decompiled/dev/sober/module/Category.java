// === dev/sober/module/Category   (dev/sober/module/Category.class)
final enum class Category extends java/lang/Enum {
    static final enum Category BASE_FINDING;
    static final enum Category DONUT;
    static final enum Category COMBAT;
    static final enum Category VISUALS;
    static final enum Category MOVEMENT;
    static final enum Category CLIENT;
    static final enum Category CONFIG;
    static final enum Category EMODES;
    static final enum Category PLAYER;
    final String title;
    private static final /*syn*/ Category[] $VALUES;
    static final enum Category PACKS;
    
    static Category[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/module/Category;) dev/sober/module/Category.$VALUES.clone());
    }
    
    static Category valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/module/Category) java/lang/Enum.valueOf(class dev/sober/module/Category, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.title = s2;
        return;
    }
    
    private static /*syn*/ Category[] $values() {
            // stack=4 locals=0 len=43
        /* new dev/sober/module/Category[] */
        new array[0] = dev/sober/module/Category.BASE_FINDING;
        new array[1] = dev/sober/module/Category.DONUT;
        new array[2] = dev/sober/module/Category.COMBAT;
        new array[3] = dev/sober/module/Category.VISUALS;
        new array[4] = dev/sober/module/Category.MOVEMENT;
        new array[5] = dev/sober/module/Category.CLIENT;
        new array[6] = dev/sober/module/Category.CONFIG;
        new array[7] = dev/sober/module/Category.EMODES;
        new array[8] = dev/sober/module/Category.PLAYER;
        new array[9] = dev/sober/module/Category.PACKS;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=73
        new dev/sober/module/Category('BASE_FINDING', 0, 'Base Finding');
        dev/sober/module/Category.BASE_FINDING = new dev/sober/module/Category('BASE_FINDING', 0, 'Base Finding');
        new dev/sober/module/Category('DONUT', 1, 'Donut');
        dev/sober/module/Category.DONUT = new dev/sober/module/Category('DONUT', 1, 'Donut');
        new dev/sober/module/Category('COMBAT', 2, 'Combat');
        dev/sober/module/Category.COMBAT = new dev/sober/module/Category('COMBAT', 2, 'Combat');
        new dev/sober/module/Category('VISUALS', 3, 'Visuals');
        dev/sober/module/Category.VISUALS = new dev/sober/module/Category('VISUALS', 3, 'Visuals');
        new dev/sober/module/Category('MOVEMENT', 4, 'AC OFF');
        dev/sober/module/Category.MOVEMENT = new dev/sober/module/Category('MOVEMENT', 4, 'AC OFF');
        new dev/sober/module/Category('CLIENT', 5, 'Client');
        dev/sober/module/Category.CLIENT = new dev/sober/module/Category('CLIENT', 5, 'Client');
        new dev/sober/module/Category('CONFIG', 6, 'Config');
        dev/sober/module/Category.CONFIG = new dev/sober/module/Category('CONFIG', 6, 'Config');
        new dev/sober/module/Category('EMODES', 7, 'Emotes');
        dev/sober/module/Category.EMODES = new dev/sober/module/Category('EMODES', 7, 'Emotes');
        new dev/sober/module/Category('PLAYER', 8, 'Player');
        dev/sober/module/Category.PLAYER = new dev/sober/module/Category('PLAYER', 8, 'Player');
        new dev/sober/module/Category('PACKS', 9, 'Packs');
        dev/sober/module/Category.PACKS = new dev/sober/module/Category('PACKS', 9, 'Packs');
        dev/sober/module/Category.$VALUES = dev/sober/module/Category.$values();
        return;
    }
}
