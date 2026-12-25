// === dev/sober/gui/PublicCodes   (dev/sober/gui/PublicCodes.class)
final class PublicCodes extends java/lang/Object {
    static final String DIGITS;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static String clean(String s) {
            // stack=2 locals=2 len=19
        o1 = s.strip().toLowerCase(java/util/Locale.ROOT);
        if (o1.matches('[a-z0-9][a-z0-9_-]{2,25}') == 0) goto L29;
        if (o1.startsWith('sober-1-') == 0) goto L37;
          L29:
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L37:
        return o1;
    }
    
    static String envelope(String s, Profiles$Slot profilesSlot) {
            // stack=2 locals=2 len=6
        return [lambda: makeConcatWithConstants(dev/sober/gui/PublicCodes.clean(s), profilesSlot.code())];
    }
    
    static BigInteger choose(int int, int int2) {
            // stack=4 locals=4 len=36
        if (int2 < 0) goto L9;
        if (int2 <= int) goto L13;
          L9:
        return java/math/BigInteger.ZERO;
          L13:
        o2 = java/math/BigInteger.ONE;
        i3 = 1;
          L19:
        if (i3 > java/lang/Math.min(int2, int - int2)) goto L58;
        o2 = o2.multiply(java/math/BigInteger.valueOf((long) int - i3 + 1)).divide(java/math/BigInteger.valueOf((long) i3));
        i3 += 1;
        goto L19;
          L58:
        return o2;
    }
    
    static int check(List list, BigInteger bigInteger) {
            // stack=4 locals=3 len=21
        new java/util/zip/CRC32();
        o2 = new java/util/zip/CRC32();
        o2.update([lambda: makeConcatWithConstants(java/lang/String.join('\n', list), bigInteger.toString(16))].getBytes(java/nio/charset/StandardCharsets.UTF_8));
        return (int) o2.getValue() & 65535;
    }
    
    static String compact(List list, Set set) {
            // stack=4 locals=6 len=87
        o2 = java/math/BigInteger.ZERO;
        i3 = 0;
        i4 = 0;
          L9:
        if (i4 >= list.size()) goto L57;
        if (set.contains(list.get(i4)) == 0) goto L51;
        i3 += 1;
        o2 = o2.add(dev/sober/gui/PublicCodes.choose(i4, i3));
          L51:
        i4 += 1;
        goto L9;
          L57:
        if (i3 == set.size()) goto L75;
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L75:
        i4 = 0;
          L78:
        if (i4 >= i3) goto L106;
        o2 = o2.add(dev/sober/gui/PublicCodes.choose(list.size(), i4));
        i4 += 1;
        goto L78;
          L106:
        i4 = o2.shiftLeft(16).add(java/math/BigInteger.valueOf((long) dev/sober/gui/PublicCodes.check(list, o2)));
        new java/lang/StringBuilder();
        o5 = new java/lang/StringBuilder();
          L135:
        if (i4.signum() != 0) goto L152;
        if (o5.length() >= 3) goto L183;
          L152:
        o5.append('0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_'.charAt(i4.intValue() & 63));
        i4 = i4.shiftRight(6);
        goto L135;
          L183:
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(o5.reverse()))];
    }
    
    static Set decode(List list, String s) {
            // stack=4 locals=9 len=142
        if (s.startsWith('~') == 0) goto L38;
        if (s.length() < 4) goto L38;
        if (s.length() <= 1 + list.size() + 21 / 6) goto L46;
          L38:
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L46:
        o2 = java/math/BigInteger.ZERO;
        i3 = 1;
          L52:
        if (i3 >= s.length()) goto L107;
        i4 = '0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_'.indexOf(s.charAt(i3));
        if (i4 >= 0) goto L85;
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L85:
        o2 = o2.shiftLeft(6).add(java/math/BigInteger.valueOf((long) i4));
        i3 += 1;
        goto L52;
          L107:
        i3 = o2.shiftRight(16);
        i4 = list.size();
        i5 = 0;
        if (i3.bitLength() > i4) goto L149;
        if (dev/sober/gui/PublicCodes.check(list, i3) == o2.intValue() & 65535) goto L157;
          L149:
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L157:
        if (i5 >= i4) goto L198;
        o6 = dev/sober/gui/PublicCodes.choose(i4, i5);
        if (i3.compareTo(o6) >= 0) goto L185;
        goto L198;
          L185:
        i3 = i3.subtract(o6);
        i5 += 1;
        goto L157;
          L198:
        new java/util/TreeSet();
        o6 = new java/util/TreeSet();
        i7 = i4 - 1;
          L213:
        if (i7 < 0) goto L276;
        if (i5 <= 0) goto L276;
        o8 = dev/sober/gui/PublicCodes.choose(i7, i5);
        if (i3.compareTo(o8) < 0) goto L270;
        o6.add(((java/lang/String) list.get(i7)));
        i3 = i3.subtract(o8);
        i5 += 255;
          L270:
        i7 += 255;
        goto L213;
          L276:
        if (dev/sober/gui/PublicCodes.compact(list, o6).equals(s) != 0) goto L297;
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L297:
        return o6;
    }
}
