// === dusk/gifts/Reel   (dusk/gifts/Reel.class)
final class Reel extends java/lang/Object {
    final Collection book;
     int sky;
    private final Path file;
     int phase;
     int stop;
     int won;
     Wrap wrap;
     double start;
     double lastTear;
    
     void <init>(Path path) {
            // stack=5 locals=3 len=48
        super();
        this.sky = 1;
        this.won = 1;
        new dusk/gifts/Wrap();
        this.wrap = new dusk/gifts/Wrap();
        this.lastTear = -10.0;
        new dusk/gifts/Collection(path.resolve('sober-packs.properties'));
        this.book = new dusk/gifts/Collection(path.resolve('sober-packs.properties'));
        this.file = path.resolve('sober-pack-sky.txt');
        i2 = java/lang/Integer.parseInt(java/nio/file/Files.readString(this.file));
        if (dusk/gifts/Reel.foil(i2) != 0) goto L97;
        if (this.book.has(i2) == 0) goto L97;
        this.sky = i2;
          L97:
        goto L101;
        i2 = <stack-empty>;
          L101:
        return;
    }
    
     void equip(int int) {
            // stack=2 locals=2 len=18
        if (this.book.has(int) != 0) goto L12;
        return;
          L12:
        if (dusk/gifts/Reel.foil(int) == 0) goto L30;
        this.book.equip(int);
        goto L35;
          L30:
        this.sky(int);
          L35:
        return;
    }
    
    static boolean foil(int int) {
            // stack=2 locals=1 len=15
        if (int < 0) goto L25;
        if (int < 3) goto L21;
        if (int < 6) goto L25;
        if (int > 12) goto L25;
          L21:
        goto L26;
          L25:
          L26:
        return 0;
    }
    
     void sky(int int) {
            // stack=3 locals=3 len=17
        this.sky = int;
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.writeString([lambda: makeConcatWithConstants(int)], 0, new array);
        goto L34;
        o2 = this.file;
        java/lang/System.err.println(o2);
          L34:
        return;
    }
    
     void restore() {
            // stack=2 locals=1 len=8
        this.book.equip(1);
        this.sky(1);
        return;
    }
    
     void spin(double double) {
            // stack=4 locals=3 len=41
        if (this.phase == 1) goto L37;
        if (this.phase == 2) goto L37;
        if (this.phase != 3) goto L38;
        if (Double.compare(double - this.start, 0.9) >= 0) goto L38;
          L37:
        return;
          L38:
        this.phase = 1;
        this.start = double;
        new java/util/Random();
        this.stop = 19 + new java/util/Random().nextInt(9);
        new dusk/gifts/Wrap();
        this.wrap = new dusk/gifts/Wrap();
        return;
    }
    
     double offset(double double) {
            // stack=8 locals=5 len=45
        if (this.phase != 0) goto L9;
        return 0.0;
          L9:
        if (this.phase == 1) goto L23;
        return (double) this.stop;
          L23:
        d3 = java/lang/Math.clamp(double - this.start / 3.8, 0.0, 1.0);
        if (Double.compare(d3, 1.0) < 0) goto L55;
        this.phase = 2;
        this.start = double;
          L55:
        return (double) this.stop * 1.0 - java/lang/Math.pow(1.0 - d3, 3.0);
    }
    
     int tear(double double, double double2, double double3) {
            // stack=5 locals=9 len=51
        if (this.phase != 2) goto L21;
        if (Double.compare(double - this.start, 0.32) >= 0) goto L23;
          L21:
        return 0;
          L23:
        i7 = this.wrap.progress();
        this.wrap.move(double2, double3);
        i8 = this.wrap.progress() - i7;
        if (i8 <= 0) goto L64;
        this.lastTear = double;
          L64:
        if (this.wrap.progress() < 14) goto L97;
        this.phase = 3;
        this.start = double;
        this.won = this.book.open();
          L97:
        return i8;
    }
}
