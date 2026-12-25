// === dev/sober/input/ModuleKeybinds   (dev/sober/input/ModuleKeybinds.class)
final class ModuleKeybinds extends java/lang/Object {
    static final int MOUSE_OFFSET;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean isBindable(int int) {
            // stack=2 locals=1 len=16
        if (int < 32) goto L13;
        if (int <= 348) goto L27;
          L13:
        if (int < 1000) goto L31;
        if (int >= 1008) goto L31;
          L27:
        goto L32;
          L31:
          L32:
        return 0;
    }
}
