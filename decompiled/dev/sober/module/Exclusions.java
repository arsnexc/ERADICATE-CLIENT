// === dev/sober/module/Exclusions   (dev/sober/module/Exclusions.class)
final class Exclusions extends java/lang/Object {
    static final Set names;
    static final Map retired;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean blocked(Module module) {
            // stack=3 locals=2 len=19
        o1 = module.getClass().getName();
        if (o1.startsWith('dev.sober.modules.') == 0) goto L41;
        if (dev/sober/module/Exclusions.names.contains(o1.substring('dev.sober.modules.'.length())) == 0) goto L41;
        goto L42;
          L41:
          L42:
        return 0;
    }
    
    static boolean add(List list, Module module) {
            // stack=3 locals=2 len=15
        if (dev/sober/module/Exclusions.blocked(module) != 0) goto L15;
        return list.add(module);
          L15:
        dev/sober/module/Exclusions.retired.put(module.getClass(), module);
        return 0;
    }
    
    static Module lookup(Class class) {
            // stack=2 locals=1 len=5
        return ((dev/sober/module/Module) dev/sober/module/Exclusions.retired.get(class));
    }
    
    static boolean allow(boolean boolean, Module module) {
            // stack=1 locals=2 len=9
        if (boolean == 0) goto L15;
        if (dev/sober/module/Exclusions.blocked(module) != 0) goto L15;
        goto L16;
          L15:
          L16:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=10
        dev/sober/module/Exclusions.names = java/util/Set.of('UnshadedBlocks RealisticWater RenderDistanceToggle McLaren MainMenu ActivityInspector AmethystBypass BedrockVoidESP BlockEntityESP SkeletonESP SuspiciousESP JetSki AntiTrap'.split(' '));
        new java/util/HashMap();
        dev/sober/module/Exclusions.retired = new java/util/HashMap();
        return;
    }
}
