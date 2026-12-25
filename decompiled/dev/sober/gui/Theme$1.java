// === dev/sober/gui/Theme$1   (dev/sober/gui/Theme$1.class)
/*syn*/ class Theme$1 extends java/lang/Object {
    static final /*syn*/ int[] $SwitchMap$dev$sober$modules$ClickGui$AccentMode;
    static final /*syn*/ int[] $SwitchMap$dev$sober$gui$Fonts$Family;
    
    static void <clinit>() {
            // stack=3 locals=1 len=44
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$gui$Fonts$Family = new prim array;
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$gui$Fonts$Family[dev/sober/gui/Fonts$Family.Minecraft.ordinal()] = 1;
        goto L24;
        o0 = dev/sober/gui/Fonts$Family.values().length;
          L24:
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$gui$Fonts$Family[dev/sober/gui/Fonts$Family.Unifont.ordinal()] = 2;
        goto L39;
        o0 = <stack-empty>;
          L39:
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$modules$ClickGui$AccentMode = new prim array;
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$modules$ClickGui$AccentMode[dev/sober/gui/MenuOptions$AccentMode.Static.ordinal()] = 1;
        goto L63;
        o0 = dev/sober/gui/MenuOptions$AccentMode.values().length;
          L63:
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$modules$ClickGui$AccentMode[dev/sober/gui/MenuOptions$AccentMode.Rainbow.ordinal()] = 2;
        goto L78;
        o0 = <stack-empty>;
          L78:
        dev/sober/gui/Theme$1.$SwitchMap$dev$sober$modules$ClickGui$AccentMode[dev/sober/gui/MenuOptions$AccentMode.Galaxy.ordinal()] = 3;
        goto L93;
        o0 = <stack-empty>;
          L93:
        return;
    }
}
