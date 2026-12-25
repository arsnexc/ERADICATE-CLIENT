// === dusk/gifts/Collection   (dusk/gifts/Collection.class)
final class Collection extends java/lang/Object {
    static final String[] NAMES;
    static final int[] COLORS;
     int owned;
     int active;
     int last;
    private final Path file;
    private final int limit;
    
     void <init>(Path path) {
            // stack=3 locals=6 len=99
        super();
        this.active = 1;
        this.last = 1;
        this.file = path;
        if (path.getFileName().toString().equals('sober-packs.properties') == 0) goto L44;
        goto L46;
          L44:
          L46:
        1048575.limit = 63;
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L210;
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newInputStream(0, new array);
        new java/util/Properties();
        o3 = new java/util/Properties();
        o3.load(o2);
        this.owned = java/lang/Integer.parseInt(o3.getProperty('owned')) & this.limit;
        i4 = java/lang/Integer.parseInt(o3.getProperty('active'));
        if (this.has(i4) == 0) goto L132;
        this.active = i4;
          L132:
        i5 = java/lang/Integer.parseInt(o3.getProperty('last'));
        if (this.has(i5) == 0) goto L158;
        this.last = i5;
          L158:
        if (o2 == null) goto L191;
        o2.close();
        goto L191;
        o3 = this.file;
        if (o2 == null) goto L189;
        o2.close();
        goto L189;
        i4 = this.file;
        o3.addSuppressed(i4);
          L189:
        throw o3;
          L191:
        goto L210;
        o2 = this;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L210:
        return;
    }
    
     boolean has(int int) {
            // stack=3 locals=2 len=16
        if (int < 0) goto L25;
        if (int >= 20) goto L25;
        if (this.owned & 1 << int == 0) goto L25;
        goto L26;
          L25:
          L26:
        return 0;
    }
    
     int open() {
            // stack=4 locals=3 len=49
        if (this.owned != this.limit) goto L18;
        goto L27;
          L18:
          L27:
        i1 = this.limit ^ this.owned;
        new java/util/Random();
        i2 = new java/util/Random().nextInt(java/lang/Integer.bitCount(i1));
          L43:
        i2 += 255;
        if (i2 <= 0) goto L59;
        i1 = i1 & i1 - 1;
        goto L43;
          L59:
        this.last = java/lang/Integer.numberOfTrailingZeros(i1);
        this.owned = this.owned | 1 << this.last;
        this.save();
        return this.last;
    }
    
     void equip(int int) {
            // stack=2 locals=2 len=13
        if (int == 1) goto L13;
        if (this.has(int) == 0) goto L22;
          L13:
        this.active = int;
        this.save();
          L22:
        return;
    }
    
     void save() {
            // stack=3 locals=5 len=60
        new java/util/Properties();
        o1 = new java/util/Properties();
        o1.setProperty('owned', [lambda: makeConcatWithConstants(this.owned)]);
        o1.setProperty('active', [lambda: makeConcatWithConstants(this.active)]);
        o1.setProperty('last', [lambda: makeConcatWithConstants(this.last)]);
        /* new java/nio/file/OpenOption[] */
        o2 = java/nio/file/Files.newOutputStream(0, new array);
        o1.store(o2, 'Sober glints');
        if (o2 == null) goto L108;
        o2.close();
        goto L108;
        o3 = this.file;
        if (o2 == null) goto L106;
        o2.close();
        goto L106;
        o4 = <stack-empty>;
        o3.addSuppressed(o4);
          L106:
        throw o3;
          L108:
        goto L127;
        o2 = <stack-empty>;
        java/lang/System.err.println([lambda: makeConcatWithConstants(java/lang/String.valueOf(o2))]);
          L127:
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=55
        /* new java/lang/String[] */
        new array[0] = 'Polar Silk';
        new array[1] = 'Rose Circuit';
        new array[2] = 'Honeycomb';
        new array[3] = 'Purple Nova';
        new array[4] = 'Mint Current';
        new array[5] = 'Solar Flare';
        dusk/gifts/Collection.NAMES = new array;
        new prim array[0] = -8790017;
        new prim array[1] = -28743;
        new prim array[2] = -9855;
        new prim array[3] = -3562497;
        new prim array[4] = -9306156;
        new prim array[5] = -28317;
        dusk/gifts/Collection.COLORS = new prim array;
        return;
    }
}
