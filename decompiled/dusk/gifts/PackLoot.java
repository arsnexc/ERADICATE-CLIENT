// === dusk/gifts/PackLoot   (dusk/gifts/PackLoot.class)
final class PackLoot extends java/lang/Object {
    static final Reel reel;
    static final String[] names;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static int slot(int int) {
            // stack=2 locals=1 len=16
        if (int >= 3) goto L9;
        goto L25;
          L9:
        if (int >= 13) goto L21;
        goto L25;
          L21:
          L25:
        return int - 10;
    }
    
    static int mode(int int) {
            // stack=2 locals=1 len=8
        if (dusk/gifts/PackLoot.reel.sky < 3) goto L14;
        goto L15;
          L14:
          L15:
        return int;
    }
    
    static String panorama(String s) {
            // stack=2 locals=1 len=11
        if (dusk/gifts/PackLoot.reel.sky < 3) goto L27;
        goto L28;
          L27:
          L28:
        return s;
    }
    
    static class_2960 tex(int int) {
            // stack=2 locals=1 len=15
        if (dusk/gifts/Reel.foil(int) == 0) goto L24;
        goto L38;
          L24:
          L38:
        return net/minecraft/class_2960.method_60655('dusk', [lambda: makeConcatWithConstants(dusk/gifts/PackLoot.slot(int))]);
    }
    
    static int sidebarCount(int int, Category category) {
            // stack=2 locals=2 len=12
        if (category.name().equals('PACKS') == 0) goto L27;
        goto L28;
          L27:
          L28:
        return int;
    }
    
    static void disabled(int int) {
            // stack=2 locals=1 len=20
        if (int != 0) goto L26;
        if (dusk/gifts/PackLoot.reel.book.active < 0) goto L26;
        dusk/gifts/PackLoot.reel.book.equip(1);
          L26:
        if (int != 1) goto L47;
        if (dusk/gifts/PackLoot.reel.sky < 0) goto L47;
        dusk/gifts/PackLoot.reel.sky(1);
          L47:
        return;
    }
    
    static Category choose(Category category, class_437 class_437, Category category2) {
            // stack=1 locals=3 len=2
        return category;
    }
    
    static int count(int int, int int2) {
            // stack=2 locals=3 len=28
        if (int2 == 0) goto L9;
        if (int2 != 1) goto L55;
          L9:
        i2 = 0;
          L11:
        if (i2 >= 20) goto L55;
        if (dusk/gifts/PackLoot.reel.book.has(i2) == 0) goto L49;
        if (int2 != 0) goto L42;
        goto L43;
          L42:
          L43:
        if (1 != 0) goto L49;
        int += 1;
          L49:
        i2 += 1;
        goto L11;
          L55:
        return int;
    }
    
    static int entry(int int, int int2, int int3) {
            // stack=2 locals=4 len=36
        if (int3 < int2) goto L67;
        if (int == 0) goto L14;
        if (int != 1) goto L67;
          L14:
        i3 = 0;
          L16:
        if (i3 >= 20) goto L67;
        if (dusk/gifts/PackLoot.reel.book.has(i3) == 0) goto L61;
        if (int != 0) goto L47;
        goto L48;
          L47:
          L48:
        if (1 != 0) goto L61;
        int2 += 1;
        if (int2 != int3) goto L61;
        return i3;
          L61:
        i3 += 1;
        goto L16;
          L67:
        return 1;
    }
    
    static String label(int int) {
            // stack=2 locals=1 len=4
        return dusk/gifts/PackLoot.names[int];
    }
    
    static boolean active(int int, int int2, boolean boolean) {
            // stack=2 locals=4 len=25
        if (int != 0) goto L16;
        goto L31;
          L16:
        if (int != 1) goto L30;
        goto L31;
          L30:
          L31:
        i3 = 1;
        if (i3 >= 0) goto L40;
        goto L50;
          L40:
        if (i3 != int2) goto L49;
        goto L50;
          L49:
          L50:
        return 0;
    }
    
    static boolean select(int int, int int2) {
            // stack=2 locals=2 len=34
        if (int2 < 0) goto L13;
        dusk/gifts/PackLoot.reel.equip(int2);
        return 1;
          L13:
        if (int != 0) goto L55;
        if (dusk/gifts/PackLoot.reel.book.active < 0) goto L39;
        dusk/gifts/PackLoot.reel.book.equip(1);
          L39:
        if (dusk/gifts/Prizes.items.active < 0) goto L55;
        dusk/gifts/Prizes.items.equip(1);
          L55:
        if (int != 1) goto L76;
        if (dusk/gifts/PackLoot.reel.sky < 0) goto L76;
        dusk/gifts/PackLoot.reel.sky(1);
          L76:
        return 0;
    }
    
    private static double time() {
            // stack=4 locals=0 len=5
        return (double) java/lang/System.nanoTime() * 1e-09;
    }
    
    static String veil() {
            // stack=1 locals=0 len=5
        return [lambda: makeConcatWithConstants(dusk/gifts/PackLoot.slot(dusk/gifts/PackLoot.reel.sky))];
    }
    
    static Matrix4f drift(Matrix4f mat) {
            // stack=9 locals=4 len=40
        d1 = dusk/gifts/PackLoot.time();
        i3 = dusk/gifts/PackLoot.slot(dusk/gifts/PackLoot.reel.sky);
        if (i3 % 2 != 0) goto L37;
        goto L38;
          L37:
          L38:
        return d1 * 0.022 + (double) i3 * 0.004.rotateY((float) 1 * (double) 1 % 6.283185307179586).rotateX((float) 0.055 * java/lang/Math.sin(d1 * 0.45 + (double) i3));
    }
    
    static float shimmer() {
            // stack=8 locals=0 len=19
        if (dusk/gifts/PackLoot.reel.sky >= 0) goto L13;
        goto L40;
          L13:
          L40:
        return (float) 0.61 + 0.26 * java/lang/Math.sin(dusk/gifts/PackLoot.time() * 0.87 + (double) dusk/gifts/PackLoot.reel.sky);
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=90
        new dusk/gifts/Reel(net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir());
        dusk/gifts/PackLoot.reel = new dusk/gifts/Reel(net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir());
        /* new java/lang/String[] */
        new array[0] = 'Pearl Arc';
        new array[1] = 'Wild Berry';
        new array[2] = 'Lime Spark';
        new array[3] = 'Peach Moon';
        new array[4] = 'Ice Curtain';
        new array[5] = 'Iris Eclipse';
        new array[6] = 'Ruby Lattice';
        new array[7] = 'North Star';
        new array[8] = 'Blue Pulse';
        new array[9] = 'Gilt Scales';
        new array[10] = 'Orchid';
        new array[11] = 'Emberfall';
        new array[12] = 'Sea Glass';
        new array[13] = 'Solar Reef';
        new array[14] = 'Star River';
        new array[15] = 'Velvet Dawn';
        new array[16] = 'Jade Storm';
        new array[17] = 'Copper Sun';
        new array[18] = 'Blue Orbit';
        new array[19] = 'Pink Frost';
        dusk/gifts/PackLoot.names = new array;
        return;
    }
}
