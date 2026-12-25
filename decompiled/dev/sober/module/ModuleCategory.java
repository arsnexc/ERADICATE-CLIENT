// === dev/sober/module/ModuleCategory   (dev/sober/module/ModuleCategory.class)
final class ModuleCategory extends java/lang/Object {
    static final ModuleCategory COMBAT;
    static final ModuleCategory MISC;
    static final ModuleCategory DONUT;
    static final ModuleCategory DONUT_MACROS;
    static final ModuleCategory RENDER;
    static final ModuleCategory CLIENT;
    static final ModuleCategory MOVEMENT;
    static final ModuleCategory BASE_RAID;
    static final ModuleCategory VISUALS;
    private final Category category;
    
    private void <init>(Category category) {
            // stack=2 locals=2 len=6
        super();
        this.category = category;
        return;
    }
    
     Category category() {
            // stack=1 locals=1 len=3
        return this.category;
    }
    
    static void <clinit>() {
            // stack=3 locals=0 len=46
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.COMBAT);
        dev/sober/module/ModuleCategory.COMBAT = new dev/sober/module/ModuleCategory(dev/sober/module/Category.COMBAT);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.VISUALS);
        dev/sober/module/ModuleCategory.MISC = new dev/sober/module/ModuleCategory(dev/sober/module/Category.VISUALS);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.DONUT);
        dev/sober/module/ModuleCategory.DONUT = new dev/sober/module/ModuleCategory(dev/sober/module/Category.DONUT);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.DONUT);
        dev/sober/module/ModuleCategory.DONUT_MACROS = new dev/sober/module/ModuleCategory(dev/sober/module/Category.DONUT);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.BASE_FINDING);
        dev/sober/module/ModuleCategory.RENDER = new dev/sober/module/ModuleCategory(dev/sober/module/Category.BASE_FINDING);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.CLIENT);
        dev/sober/module/ModuleCategory.CLIENT = new dev/sober/module/ModuleCategory(dev/sober/module/Category.CLIENT);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.MOVEMENT);
        dev/sober/module/ModuleCategory.MOVEMENT = new dev/sober/module/ModuleCategory(dev/sober/module/Category.MOVEMENT);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.BASE_FINDING);
        dev/sober/module/ModuleCategory.BASE_RAID = new dev/sober/module/ModuleCategory(dev/sober/module/Category.BASE_FINDING);
        new dev/sober/module/ModuleCategory(dev/sober/module/Category.VISUALS);
        dev/sober/module/ModuleCategory.VISUALS = new dev/sober/module/ModuleCategory(dev/sober/module/Category.VISUALS);
        return;
    }
}
