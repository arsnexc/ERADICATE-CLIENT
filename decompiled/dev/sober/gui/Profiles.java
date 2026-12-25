// === dev/sober/gui/Profiles   (dev/sober/gui/Profiles.class)
final class Profiles extends java/lang/Object {
    static final String PREFIX;
    final Path file;
    final String[] labels;
    final Profiles$Slot[] slots;
     Profiles$Slot before;
     int active;
    
    static boolean valid(String s) {
            // stack=2 locals=1 len=11
        if (s.matches('[a-zA-Z0-9 _.-]{1,26}') == 0) goto L20;
        if (s.isBlank() != 0) goto L20;
        goto L21;
          L20:
          L21:
        return 0;
    }
    
    static Profiles$Slot parse(String s) {
            // stack=5 locals=6 len=97
        if (s.startsWith('SOBER-1-') == 0) goto L19;
        if (s.length() <= 32000) goto L27;
          L19:
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L27:
        new java/lang/String(java/util/Base64.getUrlDecoder().decode(s.substring('SOBER-1-'.length())), java/nio/charset/StandardCharsets.UTF_8);
        o1 = new java/lang/String(java/util/Base64.getUrlDecoder().decode(s.substring('SOBER-1-'.length())), java/nio/charset/StandardCharsets.UTF_8);
        o2 = o1.split('\n', 1);
        if (o2.length < 2) goto L84;
        if (o2.length > 513) goto L84;
        if (dev/sober/gui/Profiles.valid(o2[0]) != 0) goto L92;
          L84:
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L92:
        new java/util/TreeSet();
        o3 = new java/util/TreeSet();
        i4 = 1;
          L103:
        if (i4 >= o2.length) goto L195;
        o5 = o2[i4];
        if (o5.isEmpty() == 0) goto L133;
        if (o2.length != 2) goto L133;
        goto L189;
          L133:
        if (o5.isBlank() != 0) goto L181;
        if (o5.length() > 160) goto L181;
        if (o5.chars().anyMatch([lambda: test()]) != 0) goto L181;
        if (o3.add(o5) != 0) goto L189;
          L181:
        new java/lang/IllegalArgumentException();
        throw new java/lang/IllegalArgumentException();
          L189:
        i4 += 1;
        goto L103;
          L195:
        new dev/sober/gui/Profiles$Slot(o2[0], o3);
        return new dev/sober/gui/Profiles$Slot(o2[0], o3);
    }
    
     void <init>(Path path) {
            // stack=5 locals=6 len=138
        super();
        /* new java/lang/String[] */
        new array[0] = '';
        new array[1] = '';
        new array[2] = '';
        new array[3] = '';
        new array[4] = '';
        5.labels = new array;
        /* new dev/sober/gui/Profiles$Slot[] */
        5.slots = new array;
        this.active = 1;
        this.file = path;
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L263;
        new java/util/Properties();
        o2 = new java/util/Properties();
        /* new java/nio/file/OpenOption[] */
        o3 = java/nio/file/Files.newInputStream(0, new array);
        o2.load(o3);
        if (o3 == null) goto L124;
        o3.close();
        goto L124;
        o4 = path;
        if (o3 == null) goto L121;
        o3.close();
        goto L121;
        o5 = path;
        o4.addSuppressed(o5);
          L121:
        throw o4;
          L124:
        o3 = 0;
          L126:
        if (o3 >= 5) goto L169;
        if (o2.containsKey([lambda: makeConcatWithConstants(o3)]) == 0) goto L163;
        this.slots[o3] = dev/sober/gui/Profiles.parse(o2.getProperty([lambda: makeConcatWithConstants(o3)]));
          L163:
        o3 += 1;
        goto L126;
          L169:
        o3 = 0;
          L171:
        if (o3 >= 5) goto L200;
        this.labels[o3] = o2.getProperty([lambda: makeConcatWithConstants(o3)], '');
        o3 += 1;
        goto L171;
          L200:
        this.active = java/lang/Integer.parseInt(o2.getProperty('active', '-1'));
        if (this.active < 0) goto L263;
        this.before = dev/sober/gui/Profiles.parse(o2.getProperty('before'));
        if (this.active >= 5) goto L255;
        if (this.slots[this.active] != null) goto L263;
          L255:
        new java/io/IOException();
        throw new java/io/IOException();
          L263:
        return;
    }
    
     void write() {
            // stack=6 locals=7 len=140
        new java/util/Properties();
        o1 = new java/util/Properties();
        i2 = 0;
          L10:
        if (i2 >= 5) goto L50;
        if (this.slots[i2] == null) goto L44;
        o1.setProperty([lambda: makeConcatWithConstants(i2)], this.slots[i2].code());
          L44:
        i2 += 1;
        goto L10;
          L50:
        i2 = 0;
          L52:
        if (i2 >= 5) goto L80;
        o1.setProperty([lambda: makeConcatWithConstants(i2)], this.labels[i2]);
        i2 += 1;
        goto L52;
          L80:
        if (this.active < 0) goto L117;
        o1.setProperty('active', [lambda: makeConcatWithConstants(this.active)]);
        o1.setProperty('before', this.before.code());
          L117:
        /* new java/nio/file/attribute/FileAttribute[] */
        java/nio/file/Files.createDirectories(0, new array);
        /* new java/nio/file/attribute/FileAttribute[] */
        i2 = java/nio/file/Files.createTempFile('sober-slots', '.tmp', 0, new array);
        /* new java/nio/file/OpenOption[] */
        o3 = java/nio/file/Files.newOutputStream(0, new array);
        o1.store(o3, 'Sober module profiles');
        if (o3 == null) goto L207;
        o3.close();
        goto L207;
        o4 = i2;
        if (o3 == null) goto L204;
        o3.close();
        goto L204;
        o5 = this.file.getParent();
        o4.addSuppressed(o5);
          L204:
        throw o4;
          L207:
        /* new java/nio/file/CopyOption[] */
        new array[0] = java/nio/file/StandardCopyOption.REPLACE_EXISTING;
        new array[1] = java/nio/file/StandardCopyOption.ATOMIC_MOVE;
        java/nio/file/Files.move(this.file, 2, new array);
        goto L255;
        o3 = i2;
        /* new java/nio/file/CopyOption[] */
        new array[0] = java/nio/file/StandardCopyOption.REPLACE_EXISTING;
        java/nio/file/Files.move(this.file, 1, new array);
          L255:
        java/nio/file/Files.deleteIfExists(i2);
        goto L273;
        o6 = i2;
        java/nio/file/Files.deleteIfExists(i2);
        throw o6;
          L273:
        return;
    }
    
     void store(int int, Profiles$Slot profilesSlot) {
            // stack=3 locals=5 len=22
        o3 = this.slots[int];
        this.slots[int] = profilesSlot;
        this.write();
        goto L33;
        o4 = <stack-empty>;
        this.slots[int] = o3;
        throw o4;
          L33:
        return;
    }
    
     Set toggle(int int, Set set) {
            // stack=6 locals=8 len=84
        o3 = ((dev/sober/gui/Profiles$Slot) java/util/Objects.requireNonNull(this.slots[int]));
        i4 = this.active;
        o5 = this.before;
        if (i4 >= 0) goto L34;
        goto L41;
          L34:
          L41:
        o6 = this.slots[i4];
        if (i4 >= 0) goto L65;
        new dev/sober/gui/Profiles$Slot('Previous', set);
        this.before = new dev/sober/gui/Profiles$Slot('Previous', set);
        goto L90;
          L65:
        new dev/sober/gui/Profiles$Slot(this.slots[i4].name, set);
        this.slots[i4] = new dev/sober/gui/Profiles$Slot(this.slots[i4].name, set);
          L90:
        if (i4 != int) goto L101;
        goto L102;
          L101:
          L102:
        1.active = int;
        if (this.active >= 0) goto L122;
        o3 = this.before;
        this.before = null;
          L122:
        this.write();
        goto L160;
        o7 = this;
        this.before = o5;
        this.active = i4;
        if (i4 < 0) goto L157;
        this.slots[i4] = o6;
          L157:
        throw o7;
          L160:
        return o3.on;
    }
}
