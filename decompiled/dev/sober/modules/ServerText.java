// === dev/sober/modules/ServerText   (dev/sober/modules/ServerText.class)
final class ServerText extends java/lang/Object {
    private static final Pattern FORMATTING;
    private static final Pattern MONEY_EXACT;
    private static final Pattern MONEY_ANY;
    private static final String SMALL_CAPS;
    private static final String SMALL_CAPS_PLAIN;
    private static final String[] ROMAN;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static String normalize(String s) {
            // stack=3 locals=6 len=65
        if (s != null) goto L7;
        return '';
          L7:
        o1 = dev/sober/modules/ServerText.FORMATTING.matcher(s).replaceAll('');
        new java/lang/StringBuilder(o1.length());
        o2 = new java/lang/StringBuilder(o1.length());
        i3 = 0;
          L34:
        if (i3 >= o1.length()) goto L117;
        i4 = o1.charAt(i3);
        i5 = 'ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘʀѕꜱᴛᴜᴠᴡʏᴢ'.indexOf(i4);
        if (i5 < 0) goto L78;
        o2.append('abcdefghijklmnoprsstuvwyz'.charAt(i5));
        goto L111;
          L78:
        if (i4 == 10140) goto L104;
        if (i4 == 8594) goto L104;
        o2.append(i4);
        goto L111;
          L104:
        o2.append(45);
          L111:
        i3 += 1;
        goto L34;
          L117:
        return o2.toString().toLowerCase(java/util/Locale.ROOT).replaceAll('\\s+', ' ').trim();
    }
    
    static String normalize(class_2561 class_2561) {
            // stack=1 locals=1 len=8
        if (class_2561 != null) goto L9;
        goto L18;
          L9:
          L18:
        return dev/sober/modules/ServerText.normalize(class_2561.getString());
    }
    
    static String key(String s) {
            // stack=3 locals=5 len=40
        o1 = dev/sober/modules/ServerText.normalize(s);
        new java/lang/StringBuilder(o1.length());
        o2 = new java/lang/StringBuilder(o1.length());
        i3 = 0;
          L19:
        if (i3 >= o1.length()) goto L75;
        i4 = o1.charAt(i3);
        if (i4 < 97) goto L48;
        if (i4 <= 122) goto L62;
          L48:
        if (i4 < 48) goto L69;
        if (i4 > 57) goto L69;
          L62:
        o2.append(i4);
          L69:
        i3 += 1;
        goto L19;
          L75:
        return o2.toString();
    }
    
    static long parseMoney(String s) {
            // stack=3 locals=2 len=25
        if (s != null) goto L8;
        return -1;
          L8:
        o1 = dev/sober/modules/ServerText.MONEY_EXACT.matcher(s.trim().toLowerCase(java/util/Locale.ROOT));
        if (o1.matches() != 0) goto L38;
        goto L54;
          L38:
          L54:
        return java/lang/Math.round(dev/sober/modules/ServerText.scale(o1.group(1), o1.group(2)));
    }
    
    static List moneyAll(String s) {
            // stack=4 locals=5 len=36
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        if (s != null) goto L14;
        return o1;
          L14:
        o2 = dev/sober/modules/ServerText.MONEY_ANY.matcher(dev/sober/modules/ServerText.normalize(s));
          L25:
        if (o2.find() == 0) goto L66;
        d3 = dev/sober/modules/ServerText.scale(o2.group(1), o2.group(2));
        if (Double.compare(d3, 0.0) <= 0) goto L63;
        o1.add(java/lang/Double.valueOf(d3));
          L63:
        goto L25;
          L66:
        return o1;
    }
    
    static String moneyToken(String s) {
            // stack=3 locals=3 len=27
        o1 = dev/sober/modules/ServerText.MONEY_ANY.matcher(dev/sober/modules/ServerText.normalize(s));
        if (o1.find() != 0) goto L20;
        return null;
          L20:
        o2 = o1.group(2);
        if (o2 != null) goto L47;
        goto L48;
          L47:
          L48:
        return [lambda: makeConcatWithConstants('', o2)];
    }
    
    static double displayStep(String s) {
            // stack=8 locals=5 len=42
        o1 = dev/sober/modules/ServerText.MONEY_ANY.matcher(dev/sober/modules/ServerText.normalize(s));
        if (o1.find() != 0) goto L20;
        return 1.0;
          L20:
        o2 = o1.group(1);
        i3 = o2.indexOf(46);
        if (i3 >= 0) goto L41;
        goto L49;
          L41:
          L49:
        i4 = o2.length() - i3 - 1;
        return java/lang/Math.max(1.0, dev/sober/modules/ServerText.scale('1', o1.group(2)) / java/lang/Math.pow(10.0, (double) i4));
    }
    
    private static double scale(String s, String s2) {
            // stack=4 locals=6 len=57
        d2 = java/lang/Double.parseDouble(s.replace(',', ''));
        goto L21;
        o4 = <stack-empty>;
        return -1.0;
          L21:
        if (s2 != null) goto L27;
        return d2;
          L27:
        o4 = s2;
        i5 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o4.equals('k') == 0) goto L117;
        i5 = 0;
        goto L117;
        if (o4.equals('m') == 0) goto L117;
        i5 = 1;
        goto L117;
        if (o4.equals('b') == 0) goto L117;
        i5 = 2;
          L117:
        switch (i5) {
          // (switch bodies unparsed)
        }
          L144:
        goto L169;
          L152:
        goto L169;
          L160:
        goto L169;
          L168:
          L169:
        return d2;
    }
    
    static String exactMoney(long long) {
            // stack=6 locals=2 len=68
        // lcmp long <=> 1000000000
        if (cmp < 0) goto L29;
        // lcmp long % 1000000000 <=> 0L
        if (cmp != 0) goto L29;
        return [lambda: makeConcatWithConstants(long / 1000000000)];
          L29:
        // lcmp long <=> 1000000
        if (cmp < 0) goto L58;
        // lcmp long % 1000000 <=> 0L
        if (cmp != 0) goto L58;
        return [lambda: makeConcatWithConstants(long / 1000000)];
          L58:
        // lcmp long <=> 1000000
        if (cmp < 0) goto L96;
        // lcmp long % 100000 <=> 0L
        if (cmp != 0) goto L96;
        return [lambda: makeConcatWithConstants(long / 1000000, long % 1000000 / 100000)];
          L96:
        // lcmp long <=> 1000
        if (cmp < 0) goto L127;
        // lcmp long % 1000 <=> 0L
        if (cmp != 0) goto L127;
        goto L131;
          L127:
          L131:
        return java/lang/Long.toString(long);
    }
    
    static String shortMoney(double double) {
            // stack=4 locals=2 len=34
        if (Double.compare(double, 1000000000.0) < 0) goto L22;
        return [lambda: makeConcatWithConstants(dev/sober/modules/ServerText.trim(double / 1000000000.0))];
          L22:
        if (Double.compare(double, 1000000.0) < 0) goto L44;
        return [lambda: makeConcatWithConstants(dev/sober/modules/ServerText.trim(double / 1000000.0))];
          L44:
        if (Double.compare(double, 1000.0) < 0) goto L68;
        goto L75;
          L68:
          L75:
        return java/lang/Long.toString(java/lang/Math.round(double));
    }
    
    private static String trim(double double) {
            // stack=7 locals=3 len=25
        /* new java/lang/Object[] */
        new array[0] = java/lang/Double.valueOf(double);
        o2 = java/lang/String.format('%.2f', 1, new array);
        if (o2.contains('.') == 0) goto L51;
        goto L52;
          L51:
          L52:
        return o2;
    }
    
    static int roman(String s) {
            // stack=2 locals=3 len=23
        o1 = dev/sober/modules/ServerText.normalize(s);
        i2 = 0;
          L7:
        if (i2 >= dev/sober/modules/ServerText.ROMAN.length) goto L37;
        if (dev/sober/modules/ServerText.ROMAN[i2].equals(o1) == 0) goto L31;
        return i2 + 1;
          L31:
        i2 += 1;
        goto L7;
          L37:
        return 0;
    }
    
    static String withoutRoman(String s) {
            // stack=3 locals=3 len=23
        o1 = dev/sober/modules/ServerText.normalize(s);
        i2 = o1.lastIndexOf(32);
        if (i2 <= 0) goto L38;
        if (dev/sober/modules/ServerText.roman(o1.substring(i2 + 1)) <= 0) goto L38;
        goto L39;
          L38:
          L39:
        return o1;
    }
    
    static List lore(class_1799 class_1799) {
            // stack=3 locals=4 len=27
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = ((net/minecraft/class_9290) class_1799.method_58695(net/minecraft/class_9334.field_49632, net/minecraft/class_9290.field_49340)).comp_2400().iterator();
          L30:
        if (o2.hasNext() == 0) goto L65;
        o3 = ((net/minecraft/class_2561) o2.next());
        o1.add(o3.getString());
        goto L30;
          L65:
        return o1;
    }
    
    static double listingPrice(class_1799 class_1799) {
            // stack=4 locals=10 len=108
        o1 = dev/sober/modules/ServerText.lore(class_1799);
        d2 = -1.0;
        o4 = o1.iterator();
          L17:
        if (o4.hasNext() == 0) goto L147;
        o5 = ((java/lang/String) o4.next());
        o6 = dev/sober/modules/ServerText.normalize(o5);
        if (o6.contains('price') != 0) goto L79;
        if (o6.contains('cost') != 0) goto L79;
        if (o6.contains('buy') == 0) goto L144;
          L79:
        o7 = dev/sober/modules/ServerText.moneyAll(o5).iterator();
          L91:
        if (o7.hasNext() == 0) goto L144;
        d8 = ((java/lang/Double) o7.next()).doubleValue();
        if (Double.compare(d8, 100.0) < 0) goto L141;
        if (Double.compare(d2, 0.0) < 0) goto L138;
        if (Double.compare(d8, d2) >= 0) goto L141;
          L138:
        d2 = d8;
          L141:
        goto L91;
          L144:
        goto L17;
          L147:
        if (Double.compare(d2, 0.0) <= 0) goto L155;
        return d2;
          L155:
        o4 = o1.iterator();
          L163:
        if (o4.hasNext() == 0) goto L264;
        o5 = ((java/lang/String) o4.next());
        if (o5.contains('$') == 0) goto L261;
        o6 = dev/sober/modules/ServerText.moneyAll(o5).iterator();
          L208:
        if (o6.hasNext() == 0) goto L261;
        o7 = ((java/lang/Double) o6.next()).doubleValue();
        if (Double.compare(o7, 100.0) < 0) goto L258;
        if (Double.compare(d2, 0.0) < 0) goto L255;
        if (Double.compare(o7, d2) >= 0) goto L258;
          L255:
        d2 = o7;
          L258:
        goto L208;
          L261:
        goto L163;
          L264:
        return d2;
    }
    
    static double orderPrice(class_1799 class_1799) {
            // stack=4 locals=10 len=101
        o1 = dev/sober/modules/ServerText.lore(class_1799);
        d2 = -1.0;
        o4 = o1.iterator();
          L17:
        if (o4.hasNext() == 0) goto L167;
        o5 = ((java/lang/String) o4.next());
        o6 = dev/sober/modules/ServerText.normalize(o5);
        if (o5.contains('$') == 0) goto L164;
        if (o6.contains('price') != 0) goto L101;
        if (o6.contains('each') != 0) goto L101;
        if (o6.contains('per item') != 0) goto L101;
        if (o6.contains('pay') == 0) goto L164;
          L101:
        o7 = dev/sober/modules/ServerText.moneyAll(o5).iterator();
          L113:
        if (o7.hasNext() == 0) goto L164;
        d8 = ((java/lang/Double) o7.next()).doubleValue();
        if (Double.compare(d8, 0.0) <= 0) goto L161;
        if (Double.compare(d2, 0.0) < 0) goto L158;
        if (Double.compare(d8, d2) >= 0) goto L161;
          L158:
        d2 = d8;
          L161:
        goto L113;
          L164:
        goto L17;
          L167:
        if (Double.compare(d2, 0.0) <= 0) goto L175;
        return d2;
          L175:
        o4 = o1.iterator();
          L183:
        if (o4.hasNext() == 0) goto L251;
        o5 = ((java/lang/String) o4.next());
        if (o5.contains('$') == 0) goto L248;
        o6 = dev/sober/modules/ServerText.moneyAll(o5);
        if (o6.isEmpty() != 0) goto L248;
        return ((java/lang/Double) o6.get(0)).doubleValue();
          L248:
        goto L183;
          L251:
        return -1.0;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=53
        dev/sober/modules/ServerText.FORMATTING = java/util/regex/Pattern.compile('§.');
        dev/sober/modules/ServerText.MONEY_EXACT = java/util/regex/Pattern.compile('^\\$?\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kmb])?$');
        dev/sober/modules/ServerText.MONEY_ANY = java/util/regex/Pattern.compile('\\$?[ \\t]*([0-9][0-9,]*(?:\\.[0-9]+)?)[ \\t]*([kmb])?(?![a-z])');
        /* new java/lang/String[] */
        new array[0] = 'i';
        new array[1] = 'ii';
        new array[2] = 'iii';
        new array[3] = 'iv';
        new array[4] = 'v';
        new array[5] = 'vi';
        new array[6] = 'vii';
        new array[7] = 'viii';
        new array[8] = 'ix';
        new array[9] = 'x';
        dev/sober/modules/ServerText.ROMAN = new array;
        return;
    }
}
