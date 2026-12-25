// === dev/sober/util/DonutUtils   (dev/sober/util/DonutUtils.class)
final class DonutUtils extends java/lang/Object {
    private static final class_310 mc;
    private static final Pattern PRICE_LINE;
    private static final Pattern PRICE_NUMBER;
    private static final class_5251 WHITE;
    private static long donutCheckedAt;
    private static boolean donut;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static double parsePrice(String s) {
            // stack=4 locals=6 len=63
        if (s != null) goto L8;
        return -1.0;
          L8:
        o1 = s.trim().replace(',', '').replace('$', '').toUpperCase(java/util/Locale.ROOT);
        if (o1.isEmpty() == 0) goto L44;
        return -1.0;
          L44:
        d2 = 1.0;
        i4 = o1.charAt(o1.length() - 1);
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        d2 = 1000000000.0;
        goto L129;
        d2 = 1000.0;
        goto L129;
        d2 = 1000000.0;
        goto L129;
        d2 = 1000000000000.0;
          L129:
        if (Double.compare(d2, 1.0) == 0) goto L150;
        o1 = o1.substring(0, o1.length() - 1).trim();
          L150:
        return java/lang/Double.parseDouble(o1) * d2;
        o5 = i4;
        return -1.0;
    }
    
    static String formatPrice(double double) {
            // stack=9 locals=2 len=62
        if (Double.compare(double, 1000000000.0) < 0) goto L32;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(double / 1000000000.0);
        return java/lang/String.format('%.2fB', 1, new array);
          L32:
        if (Double.compare(double, 1000000.0) < 0) goto L64;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(double / 1000000.0);
        return java/lang/String.format('%.2fM', 1, new array);
          L64:
        if (Double.compare(double, 1000.0) < 0) goto L98;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(double / 1000.0);
        goto L117;
          L98:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(double);
          L117:
        return java/lang/String.format('%.2f', 1, new array);
    }
    
    static List tooltip(class_1799 class_1799) {
            // stack=4 locals=1 len=9
        return class_1799.method_7950(net/minecraft/class_1792$class_9635.method_59528(dev/sober/util/DonutUtils.mc.field_1687), dev/sober/util/DonutUtils.mc.field_1724, net/minecraft/class_1836.field_41070);
    }
    
    static double extractPrice(class_1799 class_1799) {
            // stack=3 locals=7 len=60
        o1 = dev/sober/util/DonutUtils.tooltip(class_1799).iterator();
          L10:
        if (o1.hasNext() == 0) goto L137;
        o2 = ((net/minecraft/class_2561) o1.next());
        o3 = o2.getString();
        if (dev/sober/util/DonutUtils.PRICE_LINE.matcher(o3).matches() == 0) goto L134;
        o4 = o3.substring(o3.indexOf(58) + 1).replace(',', '').replace('$', '');
        o5 = dev/sober/util/DonutUtils.PRICE_NUMBER.matcher(o4);
        if (o5.find() == 0) goto L134;
        if (o5.group(2) == null) goto L113;
        goto L115;
          L113:
          L115:
        o6 = '';
        return dev/sober/util/DonutUtils.parsePrice([lambda: makeConcatWithConstants(o5.group(1), o6)]);
          L134:
        goto L10;
          L137:
        return -1.0;
    }
    
    static boolean isSortActive(class_1799 class_1799, String s) {
            // stack=3 locals=5 len=36
        o2 = dev/sober/util/DonutUtils.tooltip(class_1799).iterator();
          L10:
        if (o2.hasNext() == 0) goto L83;
        o3 = ((net/minecraft/class_2561) o2.next());
        if (o3.getString().contains(s) == 0) goto L80;
        new java/util/concurrent/atomic/AtomicBoolean(0);
        o4 = new java/util/concurrent/atomic/AtomicBoolean(0);
        o3.method_27658([lambda: accept(s, o4)], net/minecraft/class_2583.field_24360);
        if (o4.get() == 0) goto L80;
        return 1;
          L80:
        goto L10;
          L83:
        return 0;
    }
    
    static boolean isShulkerBox(class_1799 class_1799) {
            // stack=2 locals=1 len=13
        if (class_1799.method_7960() != 0) goto L27;
        if (class_1799.method_7909().toString().contains('shulker_box') == 0) goto L27;
        goto L28;
          L27:
          L28:
        return 0;
    }
    
    static void click(int int, int int2, int int3, class_1713 class_1713) {
            // stack=6 locals=4 len=10
        dev/sober/util/DonutUtils.mc.field_1761.method_2906(int, int2, int3, class_1713, dev/sober/util/DonutUtils.mc.field_1724);
        return;
    }
    
    static void command(String s) {
            // stack=2 locals=1 len=8
        if (dev/sober/util/DonutUtils.mc.method_1562() == null) goto L19;
        dev/sober/util/DonutUtils.mc.method_1562().method_45730(s);
          L19:
        return;
    }
    
    static String brand() {
            // stack=1 locals=1 len=15
        if (dev/sober/util/DonutUtils.mc.method_1562() != null) goto L12;
        return '';
          L12:
        o0 = dev/sober/util/DonutUtils.mc.method_1562().method_52790();
        if (o0 != null) goto L31;
        goto L32;
          L31:
          L32:
        return o0;
    }
    
    static boolean onDonut() {
            // stack=4 locals=6 len=87
        l0 = java/lang/System.currentTimeMillis();
        // lcmp l0 - dev/sober/util/DonutUtils.donutCheckedAt <=> 1000
        if (cmp >= 0) goto L20;
        return dev/sober/util/DonutUtils.donut;
          L20:
        dev/sober/util/DonutUtils.donutCheckedAt = l0;
        dev/sober/util/DonutUtils.donut = 0;
        if (dev/sober/util/DonutUtils.mc.method_1562() != null) goto L39;
        return 0;
          L39:
        o2 = dev/sober/util/DonutUtils.mc.method_1558();
        if (o2 == null) goto L82;
        if (o2.field_3761 == null) goto L82;
        if (o2.field_3761.toLowerCase(java/util/Locale.ROOT).contains('donut') == 0) goto L82;
        dev/sober/util/DonutUtils.donut = 1;
        return 1;
          L82:
        if (dev/sober/util/DonutUtils.brand().toLowerCase(java/util/Locale.ROOT).contains('donut') == 0) goto L106;
        dev/sober/util/DonutUtils.donut = 1;
        return 1;
          L106:
        o3 = ((dev/sober/mixin/PlayerListHudAccessor) dev/sober/util/DonutUtils.mc.field_1705.method_1750());
        o4 = o3.sober$getHeader();
        o5 = o3.sober$getFooter();
        if (o4 == null) goto L168;
        if (o4.getString().toLowerCase(java/util/Locale.ROOT).contains('donut') == 0) goto L168;
        dev/sober/util/DonutUtils.donut = 1;
        return 1;
          L168:
        if (o5 == null) goto L199;
        if (o5.getString().toLowerCase(java/util/Locale.ROOT).contains('donut') == 0) goto L199;
        goto L200;
          L199:
          L200:
        dev/sober/util/DonutUtils.donut = 0;
        return 0;
    }
    
    private static /*syn*/ Optional lambda$isSortActive$0(String s, AtomicBoolean atomicBoolean, class_2583 class_2583, String s2) {
            // stack=2 locals=4 len=14
        if (s2.contains(s) == 0) goto L26;
        if (dev/sober/util/DonutUtils.WHITE.equals(class_2583.method_10973()) == 0) goto L26;
        atomicBoolean.set(1);
          L26:
        return java/util/Optional.empty();
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=13
        dev/sober/util/DonutUtils.mc = net/minecraft/class_310.method_1551();
        dev/sober/util/DonutUtils.PRICE_LINE = java/util/regex/Pattern.compile('(?i).*price\\s*:.*');
        dev/sober/util/DonutUtils.PRICE_NUMBER = java/util/regex/Pattern.compile('(\\d+(?:\\.\\d+)?)\\s*([KMBT])?', 2);
        dev/sober/util/DonutUtils.WHITE = net/minecraft/class_5251.method_27718(net/minecraft/class_124.field_1068);
        return;
    }
}
