// === dev/sober/modules/Product   (dev/sober/modules/Product.class)
final class Product extends java/lang/Record {
    private final class_1792 item;
    private final String id;
    private final String search;
    private final String displayName;
    private final long minPrice;
    private final List enchants;
    private final boolean restock;
    private final int orderAmount;
    private final boolean beatTopOrder;
    private final long fixedPrice;
    private final long bidIncrement;
    private final long maxPrice;
    private final Predicate filter;
    
     void <init>(class_1792 class_1792, String s, String s2, String s3, long long, List list, boolean boolean, int int, boolean boolean2, long long2, long long3, long long4) {
            // stack=18 locals=17 len=16
        this(class_1792, s, s2, s3, long, list, boolean, int, boolean2, long2, long3, long4, null);
        return;
    }
    
     void <init>(class_1792 class_1792, String s, String s2, String s3, long long, List list, boolean boolean, int int, boolean boolean2, long long2, long long3, long long4, Predicate predicate) {
            // stack=3 locals=18 len=42
        super();
        this.item = class_1792;
        this.id = s;
        this.search = s2;
        this.displayName = s3;
        this.minPrice = long;
        this.enchants = list;
        this.restock = boolean;
        this.orderAmount = int;
        this.beatTopOrder = boolean2;
        this.fixedPrice = long2;
        this.bidIncrement = long3;
        this.maxPrice = long4;
        this.filter = predicate;
        return;
    }
    
    static class_1792 resolveItem(String s) {
            // stack=3 locals=4 len=47
        if (s != null) goto L9;
        goto L26;
          L9:
          L26:
        o1 = s.trim().toLowerCase(java/util/Locale.ROOT).replace(32, 95);
        if (o1.isEmpty() == 0) goto L36;
        return null;
          L36:
        if (o1.contains(':') != 0) goto L52;
        o1 = [lambda: makeConcatWithConstants(o1)];
          L52:
        o2 = net/minecraft/class_2960.method_12829(o1);
        if (o2 == null) goto L99;
        if (net/minecraft/class_7923.field_41178.method_10250(o2) == 0) goto L99;
        o3 = ((net/minecraft/class_1792) net/minecraft/class_7923.field_41178.method_63535(o2));
        if (o3 != net/minecraft/class_1802.field_8162) goto L97;
        goto L98;
          L97:
          L98:
        return o3;
          L99:
        return null;
    }
    
    static String searchText(class_1792 class_1792) {
            // stack=3 locals=1 len=8
        return net/minecraft/class_7923.field_41178.method_10221(class_1792).method_12832().replace(95, 32);
    }
    
    static List parseEnchants(String s) {
            // stack=6 locals=11 len=77
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        if (s != null) goto L14;
        return o1;
          L14:
        o2 = s.split('[,;]');
        i3 = o2.length;
        i4 = 0;
          L27:
        if (i4 >= i3) goto L155;
        o5 = o2[i4];
        o6 = o5.trim();
        if (o6.isEmpty() != 0) goto L149;
        i7 = 1;
        i8 = o6.lastIndexOf(32);
        if (i8 <= 0) goto L114;
        o9 = o6.substring(i8 + 1).trim();
        i10 = dev/sober/modules/Product.parseLevel(o9);
        if (i10 <= 0) goto L114;
        i7 = i10;
        o6 = o6.substring(0, i8).trim();
          L114:
        o9 = dev/sober/modules/ServerText.key(o6);
        if (o9.isEmpty() != 0) goto L149;
        new dev/sober/modules/Product$Enchant(o9, o6, i7);
        o1.add(new dev/sober/modules/Product$Enchant(o9, o6, i7));
          L149:
        i4 += 1;
        goto L27;
          L155:
        return o1;
    }
    
    private static int parseLevel(String s) {
            // stack=2 locals=2 len=17
        i1 = java/lang/Integer.parseInt(s);
        if (i1 < 1) goto L20;
        if (i1 > 10) goto L20;
        goto L21;
          L20:
          L21:
        return 0;
        i1 = i1;
        return dev/sober/modules/ServerText.roman(s);
    }
    
     boolean matches(class_1799 class_1799) {
            // stack=2 locals=5 len=50
        if (class_1799.method_7960() != 0) goto L109;
        if (class_1799.method_31574(this.item) == 0) goto L109;
        if (this.filter == null) goto L36;
        return this.filter.test(class_1799);
          L36:
        if (this.enchants.isEmpty() == 0) goto L50;
        return 1;
          L50:
        o2 = net/minecraft/class_1890.method_57532(class_1799);
        o3 = this.enchants.iterator();
          L65:
        if (o3.hasNext() == 0) goto L107;
        o4 = ((dev/sober/modules/Product$Enchant) o3.next());
        if (dev/sober/modules/Product.levelOf(o2, o4.key()) >= o4.level()) goto L104;
        return 0;
          L104:
        goto L65;
          L107:
        return 1;
          L109:
        return 0;
    }
    
    static boolean enchantsMatch(class_1799 class_1799, List list, boolean boolean) {
            // stack=2 locals=7 len=43
        o3 = net/minecraft/class_1890.method_57532(class_1799);
        if (boolean == 0) goto L24;
        if (o3.method_57541() == list.size()) goto L24;
        return 0;
          L24:
        o4 = list.iterator();
          L32:
        if (o4.hasNext() == 0) goto L97;
        o5 = ((dev/sober/modules/Product$Enchant) o4.next());
        i6 = dev/sober/modules/Product.levelOf(o3, o5.key());
        if (boolean == 0) goto L82;
        if (i6 == o5.level()) goto L94;
        goto L92;
          L82:
        if (i6 >= o5.level()) goto L94;
          L92:
        return 0;
          L94:
        goto L32;
          L97:
        return 1;
    }
    
    private static int levelOf(class_9304 class_9304, String s) {
            // stack=2 locals=5 len=32
        o2 = class_9304.method_57539().iterator();
          L10:
        if (o2.hasNext() == 0) goto L83;
        o3 = ((it/unimi/dsi/fastutil/objects/Object2IntMap$Entry) o2.next());
        o4 = ((java/lang/String) ((net/minecraft/class_6880) o3.getKey()).method_40230().map([lambda: apply()]).orElse(''));
        if (dev/sober/modules/ServerText.key(o4).equals(s) == 0) goto L80;
        return o3.getIntValue();
          L80:
        goto L10;
          L83:
        return 0;
    }
    
     boolean nameMatches(String s, boolean boolean) {
            // stack=2 locals=6 len=41
        o3 = dev/sober/modules/ServerText.key(s);
        o4 = dev/sober/modules/ServerText.key(net/minecraft/class_7923.field_41178.method_10221(this.item).method_12832());
        o5 = dev/sober/modules/ServerText.key(this.displayName);
        if (o3.equals(o4) != 0) goto L90;
        if (o3.equals(o5) != 0) goto L90;
        if (boolean == 0) goto L86;
        if (o3.endsWith(o4) != 0) goto L82;
        if (o5.isEmpty() != 0) goto L86;
        if (o3.endsWith(o5) == 0) goto L86;
          L82:
        goto L91;
          L86:
        goto L91;
          L90:
          L91:
        return 1;
    }
    
     String describe() {
            // stack=3 locals=5 len=44
        new java/lang/StringBuilder(this.displayName);
        o1 = new java/lang/StringBuilder(this.displayName);
        if (this.enchants.isEmpty() != 0) goto L100;
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = this.enchants.iterator();
          L42:
        if (o3.hasNext() == 0) goto L77;
        o4 = ((dev/sober/modules/Product$Enchant) o3.next());
        o2.add(o4.label());
        goto L42;
          L77:
        o1.append(' (').append(java/lang/String.join(', ', o2)).append(41);
          L100:
        return o1.toString();
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     class_1792 item() {
            // stack=1 locals=1 len=3
        return this.item;
    }
    
     String id() {
            // stack=1 locals=1 len=3
        return this.id;
    }
    
     String search() {
            // stack=1 locals=1 len=3
        return this.search;
    }
    
     String displayName() {
            // stack=1 locals=1 len=3
        return this.displayName;
    }
    
     long minPrice() {
            // stack=2 locals=1 len=3
        return this.minPrice;
    }
    
     List enchants() {
            // stack=1 locals=1 len=3
        return this.enchants;
    }
    
     boolean restock() {
            // stack=1 locals=1 len=3
        return this.restock;
    }
    
     int orderAmount() {
            // stack=1 locals=1 len=3
        return this.orderAmount;
    }
    
     boolean beatTopOrder() {
            // stack=1 locals=1 len=3
        return this.beatTopOrder;
    }
    
     long fixedPrice() {
            // stack=2 locals=1 len=3
        return this.fixedPrice;
    }
    
     long bidIncrement() {
            // stack=2 locals=1 len=3
        return this.bidIncrement;
    }
    
     long maxPrice() {
            // stack=2 locals=1 len=3
        return this.maxPrice;
    }
    
     Predicate filter() {
            // stack=1 locals=1 len=3
        return this.filter;
    }
    
    private static /*syn*/ String lambda$levelOf$0(class_5321 class_5321) {
            // stack=1 locals=1 len=4
        return class_5321.method_29177().method_12832();
    }
}
