// === dev/sober/modules/sc/NameProtect   (dev/sober/modules/sc/NameProtect.class)
final class NameProtect extends dev/sober/module/Module {
    private static NameProtect instance;
    private static String real;
    final Setting fakeName;
    
     void <init>() {
            // stack=7 locals=1 len=21
        super('Name Protect', 'Hides your Minecraft username and shows the name you type below everywhere instead. Only changes what you see.', dev/sober/module/Category.CLIENT);
        this.group('Customize Your Name');
        new dev/sober/setting/StringSetting('Fake Name', 'The name shown instead of your username.', 'Player');
        this.fakeName = this.add(new dev/sober/setting/StringSetting('Fake Name', 'The name shown instead of your username.', 'Player'));
        dev/sober/modules/sc/NameProtect.instance = this;
        return;
    }
    
    private static String realName() {
            // stack=1 locals=1 len=17
        if (dev/sober/modules/sc/NameProtect.real != null) goto L35;
        o0 = net/minecraft/class_310.method_1551().method_1548().method_1676();
        if (o0 == null) goto L31;
        if (o0.isBlank() != 0) goto L31;
        dev/sober/modules/sc/NameProtect.real = o0;
          L31:
        goto L35;
        o0 = <stack-empty>;
          L35:
        return dev/sober/modules/sc/NameProtect.real;
    }
    
    static String replace(String s) {
            // stack=4 locals=8 len=97
        o1 = dev/sober/modules/sc/NameProtect.instance;
        if (o1 == null) goto L26;
        if (s == null) goto L26;
        if (s.isEmpty() != 0) goto L26;
        if (o1.isActive() != 0) goto L28;
          L26:
        return s;
          L28:
        o2 = dev/sober/modules/sc/NameProtect.realName();
        if (o2 == null) goto L47;
        if (s.length() >= o2.length()) goto L49;
          L47:
        return s;
          L49:
        o3 = ((java/lang/String) o1.fakeName.get());
        if (o3 == null) goto L71;
        if (o3.isEmpty() == 0) goto L74;
          L71:
        o3 = 'Player';
          L74:
        o4 = o2.toLowerCase(java/util/Locale.ROOT);
        if (o3.toLowerCase(java/util/Locale.ROOT).contains(o4) == 0) goto L100;
        return s;
          L100:
        i5 = dev/sober/modules/sc/NameProtect.indexOfIgnoreCase(s, o2, 0);
        if (i5 >= 0) goto L115;
        return s;
          L115:
        new java/lang/StringBuilder(s.length() + 8);
        o6 = new java/lang/StringBuilder(s.length() + 8);
        i7 = 0;
          L134:
        if (i5 < 0) goto L175;
        o6.append(s, i7, i5).append(o3);
        i7 = i5 + o2.length();
        i5 = dev/sober/modules/sc/NameProtect.indexOfIgnoreCase(s, o2, i7);
        goto L134;
          L175:
        return o6.append(s, i7, s.length()).toString();
    }
    
    private static int indexOfIgnoreCase(String s, String s2, int int) {
            // stack=6 locals=5 len=26
        i3 = s.length() - s2.length();
        i4 = int;
          L13:
        if (i4 > i3) goto L44;
        if (s.regionMatches(1, i4, s2, 0, s2.length()) == 0) goto L38;
        return i4;
          L38:
        i4 += 1;
        goto L13;
          L44:
        return 1;
    }
}
