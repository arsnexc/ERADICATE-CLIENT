// === dev/sober/module/ModuleManager   (dev/sober/module/ModuleManager.class)
final class ModuleManager extends java/lang/Object {
    private final List modules;
    private final Set heldKeys;
    
     void <init>() {
            // stack=3 locals=1 len=13
        super();
        new java/util/ArrayList();
        this.modules = new java/util/ArrayList();
        new java/util/HashSet();
        this.heldKeys = new java/util/HashSet();
        return;
    }
    
     void add(Module module) {
            // stack=2 locals=2 len=6
        this.modules.add(module);
        return;
    }
    
     List all() {
            // stack=1 locals=1 len=4
        return java/util/Collections.unmodifiableList(this.modules);
    }
    
     List inCategory(Category category) {
            // stack=2 locals=5 len=26
        new java/util/ArrayList();
        o2 = new java/util/ArrayList();
        o3 = this.modules.iterator();
          L18:
        if (o3.hasNext() == 0) goto L59;
        o4 = ((dev/sober/module/Module) o3.next());
        if (o4.category != category) goto L56;
        o2.add(o4);
          L56:
        goto L18;
          L59:
        return o2;
    }
    
     Module get(Class class) {
            // stack=2 locals=2 len=9
        if (class != class dev/sober/gui/MenuOptions) goto L10;
        return dev/sober/SoberClient.MENU;
          L10:
        return dusk/bridge/Addons.find(this, class);
    }
    
     Module byName(String s) {
            // stack=2 locals=2 len=4
        return dusk/bridge/Addons.byName(this, s);
    }
    
     boolean isBound(int int) {
            // stack=1 locals=2 len=2
        return 0;
    }
    
     void pollKeybinds(class_310 class_310) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void onTick() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void onRender(Render3D render3D) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void onChunkLoad(class_2818 class_2818) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void onBlockUpdate(class_2338 class_2338, class_2680 class_2680, class_2680 class_26802) {
            // stack=0 locals=4 len=1
        return;
    }
    
     void onGameLeft() {
            // stack=0 locals=1 len=1
        return;
    }
    
     boolean onEntitySpawn(class_2604 class_2604) {
            // stack=1 locals=2 len=2
        return 0;
    }
    
    private static void safely(Module module, Runnable runnable) {
            // stack=0 locals=2 len=1
        return;
    }
    
    private static /*syn*/ void lambda$onBlockUpdate$2(Module module, class_2338 class_2338, class_2680 class_2680, class_2680 class_26802) {
            // stack=0 locals=4 len=1
        return;
    }
    
    private static /*syn*/ void lambda$onChunkLoad$1(Module module, class_2818 class_2818) {
            // stack=0 locals=2 len=1
        return;
    }
    
    private static /*syn*/ void lambda$onRender$0(Module module, Render3D render3D) {
            // stack=0 locals=2 len=1
        return;
    }
}
