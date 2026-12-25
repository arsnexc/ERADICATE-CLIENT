// === dev/sober/module/CombatMacroLock   (dev/sober/module/CombatMacroLock.class)
final class CombatMacroLock extends java/lang/Object {
    private static Object holder;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean tryAcquire(Object object) {
            // stack=2 locals=3 len=24
        o2 = dev/sober/module/CombatMacroLock.holder;
        if ((o2 instanceof dev/sober/module/BusModule) == 0) goto L27;
        o1 = ((dev/sober/module/BusModule) o2);
        if (o1.isEnabled() != 0) goto L27;
        dev/sober/module/CombatMacroLock.holder = null;
          L27:
        if (dev/sober/module/CombatMacroLock.holder == null) goto L42;
        if (dev/sober/module/CombatMacroLock.holder == object) goto L42;
        return 0;
          L42:
        dev/sober/module/CombatMacroLock.holder = object;
        return 1;
    }
    
    static void release(Object object) {
            // stack=2 locals=1 len=6
        if (dev/sober/module/CombatMacroLock.holder != object) goto L11;
        dev/sober/module/CombatMacroLock.holder = null;
          L11:
        return;
    }
    
    static boolean heldByOther(Object object) {
            // stack=2 locals=3 len=22
        o2 = dev/sober/module/CombatMacroLock.holder;
        if ((o2 instanceof dev/sober/module/BusModule) == 0) goto L27;
        o1 = ((dev/sober/module/BusModule) o2);
        if (o1.isEnabled() != 0) goto L27;
        dev/sober/module/CombatMacroLock.holder = null;
          L27:
        if (dev/sober/module/CombatMacroLock.holder == null) goto L44;
        if (dev/sober/module/CombatMacroLock.holder == object) goto L44;
        goto L45;
          L44:
          L45:
        return 0;
    }
}
