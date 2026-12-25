// === dev/sober/gui/LivePalette   (dev/sober/gui/LivePalette.class)
final class LivePalette extends java/lang/Object {
    static boolean loaded;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Enum[] tabs(Enum[] enumArr) {
            // stack=3 locals=7 len=38
        o1 = (([Ljava/lang/Enum;) java/util/Arrays.copyOf(enumArr, enumArr.length - 1));
        i2 = 0;
        o3 = enumArr;
        i4 = o3.length;
        i5 = 0;
          L23:
        if (i5 >= i4) goto L63;
        o6 = o3[i5];
        if (o6.name().equals('HUD') != 0) goto L57;
        i2 += 1;
        o1[i2] = o6;
          L57:
        i5 += 1;
        goto L23;
          L63:
        return o1;
    }
    
    static Path path() {
            // stack=2 locals=0 len=5
        return net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('sober-gui-theme.txt');
    }
    
    static void restore() {
            // stack=2 locals=2 len=33
        if (dev/sober/gui/LivePalette.loaded == 0) goto L7;
        return;
          L7:
        dev/sober/gui/LivePalette.loaded = 1;
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.exists(0, new array) == 0) goto L70;
        o0 = java/nio/file/Files.readString(dev/sober/gui/LivePalette.path()).strip();
        i1 = 0;
          L36:
        if (i1 >= dev/sober/gui/MenuKit.themeCount()) goto L70;
        if (dev/sober/gui/MenuKit.themeName(i1).equals(o0) == 0) goto L64;
        dev/sober/gui/MenuKit.selectPreset(dev/sober/SoberClient.MENU, i1);
        goto L70;
          L64:
        i1 += 1;
        goto L36;
          L70:
        goto L74;
        o0 = dev/sober/gui/LivePalette.path();
          L74:
        return;
    }
    
    static void choose(Module module, int int) {
            // stack=3 locals=4 len=33
        if ((module instanceof dev/sober/gui/MenuOptions) == 0) goto L73;
        o2 = ((dev/sober/gui/MenuOptions) module);
        o2.themeColor.set(dev/sober/render/Color.fromPacked(dev/sober/gui/Theme.accent() | -16777216));
        o2.theme.set(dev/sober/gui/UiTheme$Preset.Custom);
        /* new java/nio/file/attribute/FileAttribute[] */
        java/nio/file/Files.createDirectories(0, new array);
        /* new java/nio/file/OpenOption[] */
        java/nio/file/Files.writeString(dev/sober/gui/MenuKit.themeName(int), 0, new array);
        goto L73;
        o3 = dev/sober/gui/LivePalette.path();
          L73:
        return;
    }
    
    static int rgb() {
            // stack=2 locals=0 len=4
        return dev/sober/gui/Theme.accent() & 16777215;
    }
    
    static void glass(class_332 class_332, int int, int int2, int int3, int int4, float float) {
            // stack=9 locals=7 len=52
        dev/sober/gui/Silver.glass(class_332, int, int2, int3, int4, float);
        i6 = dev/sober/gui/Theme.accent();
        dev/sober/gui/Smooth.rect(class_332, int + 1, int2 + 1, int3 - 2, int4 - 2, 17, dev/sober/gui/MenuKit.withAlpha(i6, (int) 52.0 * float));
        dev/sober/gui/Smooth.outline(class_332, int + 1, int2 + 1, int3 - 2, int4 - 2, 17, dev/sober/gui/MenuKit.withAlpha(i6, (int) 156.0 * float));
        return;
    }
}
