// === dusk/festive/i   (dusk/festive/i.class)
final enum class i extends java/lang/Enum {
    static final enum i SANTA;
    static final enum i ELF;
    static final enum i FROST;
    static final enum i REINDEER;
    static final enum i BEANIE;
    final String label;
    final boolean tinted;
    private static final /*syn*/ i[] $VALUES;
    
    static i[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/festive/i;) dusk/festive/i.$VALUES.clone());
    }
    
    static i valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/festive/i) java/lang/Enum.valueOf(class dusk/festive/i, s));
    }
    
    private void <init>(String s, int int, String s2, boolean boolean) {
            // stack=3 locals=5 len=11
        super(s, int);
        this.label = s2;
        this.tinted = boolean;
        return;
    }
    
    static String[] labels() {
            // stack=2 locals=0 len=8
        return (([Ljava/lang/String;) java/util/Arrays.stream(dusk/festive/i.values()).map([lambda: apply()]).toArray([lambda: apply()]));
    }
    
    static i byLabel(String s) {
            // stack=2 locals=5 len=25
        o1 = dusk/festive/i.values();
        i2 = o1.length;
        i3 = 0;
          L9:
        if (i3 >= i2) goto L40;
        o4 = o1[i3];
        if (o4.label.equals(s) == 0) goto L34;
        return o4;
          L34:
        i3 += 1;
        goto L9;
          L40:
        return dusk/festive/i.SANTA;
    }
    
     boolean cone() {
            // stack=2 locals=1 len=13
        if (this == dusk/festive/i.SANTA) goto L21;
        if (this == dusk/festive/i.ELF) goto L21;
        if (this != dusk/festive/i.FROST) goto L25;
          L21:
        goto L26;
          L25:
          L26:
        return 0;
    }
    
    private static /*syn*/ String[] lambda$labels$1(int int) {
            // stack=1 locals=1 len=3
        /* new java/lang/String[] */
        return new array;
    }
    
    private static /*syn*/ String lambda$labels$0(i i) {
            // stack=1 locals=1 len=3
        return i.label;
    }
    
    private static /*syn*/ i[] $values() {
            // stack=4 locals=0 len=23
        /* new dusk/festive/i[] */
        new array[0] = dusk/festive/i.SANTA;
        new array[1] = dusk/festive/i.ELF;
        new array[2] = dusk/festive/i.FROST;
        new array[3] = dusk/festive/i.REINDEER;
        new array[4] = dusk/festive/i.BEANIE;
        return new array;
    }
    
    static void <clinit>() {
            // stack=6 locals=0 len=43
        new dusk/festive/i('SANTA', 0, 'Santa', 0);
        dusk/festive/i.SANTA = new dusk/festive/i('SANTA', 0, 'Santa', 0);
        new dusk/festive/i('ELF', 1, 'Elf', 0);
        dusk/festive/i.ELF = new dusk/festive/i('ELF', 1, 'Elf', 0);
        new dusk/festive/i('FROST', 2, 'Frost', 1);
        dusk/festive/i.FROST = new dusk/festive/i('FROST', 2, 'Frost', 1);
        new dusk/festive/i('REINDEER', 3, 'Reindeer', 0);
        dusk/festive/i.REINDEER = new dusk/festive/i('REINDEER', 3, 'Reindeer', 0);
        new dusk/festive/i('BEANIE', 4, 'Beanie', 1);
        dusk/festive/i.BEANIE = new dusk/festive/i('BEANIE', 4, 'Beanie', 1);
        dusk/festive/i.$VALUES = dusk/festive/i.$values();
        return;
    }
}
