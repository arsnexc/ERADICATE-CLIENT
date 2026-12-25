// === dusk/toys/Wardrobe   (dusk/toys/Wardrobe.class)
final class Wardrobe extends java/lang/Object {
    static final String[] titles;
    static final int[] colors;
    static final String[] names;
    static final int[] sizes;
    static int worn;
    static int selected;
    private static final String[] keys;
    private static final Path path;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static int resolve(Properties properties, String s, int int) {
            // stack=5 locals=5 len=38
        o3 = properties.getProperty([lambda: makeConcatWithConstants(s)]);
        if (o3 == null) goto L51;
        i4 = 0;
          L18:
        if (i4 >= dusk/toys/Wardrobe.keys.length) goto L49;
        if (dusk/toys/Wardrobe.keys[i4].equals(o3) == 0) goto L43;
        return i4;
          L43:
        i4 += 1;
        goto L18;
          L49:
        return int;
          L51:
        i4 = dusk/toys/Wardrobe.number(properties, s, int, 1, 5);
        if (i4 != 0) goto L71;
        goto L72;
          L71:
          L72:
        return int;
    }
    
    private static int number(Properties properties, String s, int int, int int2, int int3) {
            // stack=4 locals=6 len=12
        return java/lang/Math.clamp((long) java/lang/Integer.parseInt(properties.getProperty(s)), int2, int3);
        o5 = <stack-empty>;
        return int;
    }
    
    static void toggle() {
            // stack=2 locals=0 len=9
        if (dusk/toys/Wardrobe.worn != dusk/toys/Wardrobe.selected) goto L13;
        goto L16;
          L13:
          L16:
        dusk/toys/Wardrobe.worn = dusk/toys/Wardrobe.selected;
        dusk/toys/Wardrobe.save();
        return;
    }
    
    static void save() {
            // stack=4 locals=4 len=85
        new java/util/Properties();
        o0 = new java/util/Properties();
        if (dusk/toys/Wardrobe.worn >= 0) goto L22;
        goto L29;
          L22:
          L29:
        'worn.id'.setProperty('normal', dusk/toys/Wardrobe.keys[dusk/toys/Wardrobe.worn]);
        o0.setProperty('selected.id', dusk/toys/Wardrobe.keys[dusk/toys/Wardrobe.selected]);
        i1 = 0;
          L49:
        if (i1 >= dusk/toys/Wardrobe.keys.length) goto L108;
        o0.setProperty([lambda: makeConcatWithConstants(dusk/toys/Wardrobe.keys[i1])], dusk/toys/Wardrobe.names[i1]);
        o0.setProperty([lambda: makeConcatWithConstants(dusk/toys/Wardrobe.keys[i1])], [lambda: makeConcatWithConstants(dusk/toys/Wardrobe.sizes[i1])]);
        i1 += 1;
        goto L49;
          L108:
        /* new java/nio/file/OpenOption[] */
        i1 = java/nio/file/Files.newOutputStream(0, new array);
        o0.store(i1, 'Sober toy skins');
        if (i1 == null) goto L157;
        i1.close();
        goto L157;
        o2 = dusk/toys/Wardrobe.path;
        if (i1 == null) goto L155;
        i1.close();
        goto L155;
        o3 = o0;
        o2.addSuppressed(o3);
          L155:
        throw o2;
          L157:
        goto L176;
        i1 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(i1))]);
          L176:
        return;
    }
    
    static void <clinit>() {
            // stack=7 locals=5 len=254
        /* new java/lang/String[] */
        new array[0] = 'Maple Bear';
        new array[1] = 'Petal Bunny';
        new array[2] = 'Cocoa Reindeer';
        new array[3] = 'Cloud Panda';
        new array[4] = 'Peach Fox';
        new array[5] = 'Pip Penguin';
        new array[6] = 'Santa';
        new array[7] = 'Holiday Elf';
        dusk/toys/Wardrobe.titles = new array;
        new prim array[0] = -1266827;
        new prim array[1] = -15908;
        new prim array[2] = -15204;
        new prim array[3] = -3870515;
        new prim array[4] = -18805;
        new prim array[5] = -5443841;
        new prim array[6] = 1;
        new prim array[7] = 1;
        dusk/toys/Wardrobe.colors = new prim array;
        dusk/toys/Wardrobe.names = (([Ljava/lang/String;) dusk/toys/Wardrobe.titles.clone());
        new prim array[0] = 100;
        new prim array[1] = 100;
        new prim array[2] = 100;
        new prim array[3] = 100;
        new prim array[4] = 100;
        new prim array[5] = 100;
        new prim array[6] = 100;
        new prim array[7] = 100;
        dusk/toys/Wardrobe.sizes = new prim array;
        dusk/toys/Wardrobe.worn = 1;
        /* new java/lang/String[] */
        new array[0] = 'maple';
        new array[1] = 'petal';
        new array[2] = 'cocoa';
        new array[3] = 'cloud';
        new array[4] = 'peach';
        new array[5] = 'pip';
        new array[6] = 'santa';
        new array[7] = 'elf';
        dusk/toys/Wardrobe.keys = new array;
        dusk/toys/Wardrobe.path = net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-toys.properties');
        new java/util/Properties();
        o0 = new java/util/Properties();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L453;
        /* new java/nio/file/OpenOption[] */
        o1 = java/nio/file/Files.newInputStream(0, new array);
        o0.load(o1);
        dusk/toys/Wardrobe.worn = dusk/toys/Wardrobe.resolve(o0, 'worn', 1);
        dusk/toys/Wardrobe.selected = dusk/toys/Wardrobe.resolve(o0, 'selected', java/lang/Math.max(0, dusk/toys/Wardrobe.worn));
        i2 = 0;
          L298:
        if (i2 >= dusk/toys/Wardrobe.keys.length) goto L403;
        o3 = dusk/toys/Wardrobe.keys[i2];
        if (o0.containsKey('worn.id') != 0) goto L332;
        if (i2 != 0) goto L332;
        o3 = [lambda: makeConcatWithConstants(i2)];
          L332:
        o4 = o0.getProperty([lambda: makeConcatWithConstants(o3)], '').strip();
        if (o4.isEmpty() != 0) goto L375;
        if (o4.length() > 36) goto L375;
        dusk/toys/Wardrobe.names[i2] = o4;
          L375:
        dusk/toys/Wardrobe.sizes[i2] = dusk/toys/Wardrobe.number(o0, [lambda: makeConcatWithConstants(o3)], 100, 50, 150);
        i2 += 1;
        goto L298;
          L403:
        if (o1 == null) goto L434;
        o1.close();
        goto L434;
        i2 = dusk/toys/Wardrobe.path;
        if (o1 == null) goto L432;
        o1.close();
        goto L432;
        o3 = dusk/toys/Wardrobe.path;
        i2.addSuppressed(o3);
          L432:
        throw i2;
          L434:
        goto L453;
        o1 = 8;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o1))]);
          L453:
        return;
    }
}
