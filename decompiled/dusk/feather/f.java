// === dusk/feather/f   (dusk/feather/f.class)
final enum class f extends java/lang/Enum {
    static final enum f SERAPH;
    static final enum f RAVEN;
    static final enum f PHOENIX;
    static final enum f DRAGON;
    static final enum f BUTTERFLY;
    private static final f[] ALL;
    final String label;
    final String family;
    final String description;
    final int accent;
    final f$b kind;
    private static final /*syn*/ f[] $VALUES;
    
    static f[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/feather/f;) dusk/feather/f.$VALUES.clone());
    }
    
    static f valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/feather/f) java/lang/Enum.valueOf(class dusk/feather/f, s));
    }
    
    private void <init>(String s, int int, String s2, String s3, String s4, int int2, f$b fb) {
            // stack=3 locals=8 len=20
        super(s, int);
        this.label = s2;
        this.family = s3;
        this.description = s4;
        this.accent = int2;
        this.kind = fb;
        return;
    }
    
     boolean feathered() {
            // stack=2 locals=1 len=8
        if (this.kind != dusk/feather/f$b.FEATHERS) goto L14;
        goto L15;
          L14:
          L15:
        return 0;
    }
    
    static String[] labels() {
            // stack=4 locals=2 len=21
        /* new java/lang/String[] */
        o0 = new array;
        i1 = 0;
          L10:
        if (i1 >= dusk/feather/f.ALL.length) goto L35;
        o0[i1] = dusk/feather/f.ALL[i1].label;
        i1 += 1;
        goto L10;
          L35:
        return o0;
    }
    
    static f byLabel(String s) {
            // stack=2 locals=5 len=57
        o1 = dusk/feather/f.ALL;
        i2 = o1.length;
        i3 = 0;
          L9:
        if (i3 >= i2) goto L40;
        o4 = o1[i3];
        if (o4.label.equalsIgnoreCase(s) == 0) goto L34;
        return o4;
          L34:
        i3 += 1;
        goto L9;
          L40:
        if (s != null) goto L49;
        goto L56;
          L49:
          L56:
        o1 = s.toLowerCase(java/util/Locale.ROOT);
        i2 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o1.equals('nocturne') == 0) goto L113;
        i2 = 0;
        goto L113;
        if (o1.equals('butterfly') == 0) goto L113;
        i2 = 1;
          L113:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L155;
        goto L155;
          L152:
          L155:
        return dusk/feather/f.SERAPH;
    }
    
     int index() {
            // stack=1 locals=1 len=3
        return this.ordinal();
    }
    
    static f at(int int) {
            // stack=3 locals=1 len=7
        return dusk/feather/f.ALL[java/lang/Math.floorMod(int, dusk/feather/f.ALL.length)];
    }
    
    private static /*syn*/ f[] $values() {
            // stack=4 locals=0 len=23
        /* new dusk/feather/f[] */
        new array[0] = dusk/feather/f.SERAPH;
        new array[1] = dusk/feather/f.RAVEN;
        new array[2] = dusk/feather/f.PHOENIX;
        new array[3] = dusk/feather/f.DRAGON;
        new array[4] = dusk/feather/f.BUTTERFLY;
        return new array;
    }
    
    static void <clinit>() {
            // stack=9 locals=0 len=60
        new dusk/feather/f('SERAPH', 0, 'Seraph', 'Feathers', 'Broad, soft angel feathers that glow at their edges', -790785, dusk/feather/f$b.FEATHERS);
        dusk/feather/f.SERAPH = new dusk/feather/f('SERAPH', 0, 'Seraph', 'Feathers', 'Broad, soft angel feathers that glow at their edges', -790785, dusk/feather/f$b.FEATHERS);
        new dusk/feather/f('RAVEN', 1, 'Raven', 'Feathers', 'Dark, glossy feathers that shine in your colour', -12964516, dusk/feather/f$b.FEATHERS);
        dusk/feather/f.RAVEN = new dusk/feather/f('RAVEN', 1, 'Raven', 'Feathers', 'Dark, glossy feathers that shine in your colour', -12964516, dusk/feather/f$b.FEATHERS);
        new dusk/feather/f('PHOENIX', 2, 'Phoenix', 'Fire', 'Feathers of living flame that flicker and give off embers', -26035, dusk/feather/f$b.FEATHERS);
        dusk/feather/f.PHOENIX = new dusk/feather/f('PHOENIX', 2, 'Phoenix', 'Fire', 'Feathers of living flame that flicker and give off embers', -26035, dusk/feather/f$b.FEATHERS);
        new dusk/feather/f('DRAGON', 3, 'Dragon', 'Scales', 'Skin between long finger bones, with a claw and glowing veins', -7721147, dusk/feather/f$b.MEMBRANE);
        dusk/feather/f.DRAGON = new dusk/feather/f('DRAGON', 3, 'Dragon', 'Scales', 'Skin between long finger bones, with a claw and glowing veins', -7721147, dusk/feather/f$b.MEMBRANE);
        new dusk/feather/f('BUTTERFLY', 4, 'Fairy', 'Fae', 'Butterfly wings with an eye and white spots', -7359233, dusk/feather/f$b.BUTTERFLY);
        dusk/feather/f.BUTTERFLY = new dusk/feather/f('BUTTERFLY', 4, 'Fairy', 'Fae', 'Butterfly wings with an eye and white spots', -7359233, dusk/feather/f$b.BUTTERFLY);
        dusk/feather/f.$VALUES = dusk/feather/f.$values();
        dusk/feather/f.ALL = dusk/feather/f.values();
        return;
    }
}
