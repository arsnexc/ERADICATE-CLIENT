// === dev/sober/module/Module   (dev/sober/module/Module.class)
abstract class Module extends java/lang/Object {
    protected static class_310 mc;
    final String name;
    final String description;
    final Category category;
    private final List settings;
    private String currentGroup;
    private boolean enabled;
    private int key;
    private long enabledAt;
    
    static void bindClient() {
            // stack=1 locals=0 len=5
        if (dev/sober/module/Module.mc != null) goto L12;
        dev/sober/module/Module.mc = net/minecraft/class_310.method_1551();
          L12:
        return;
    }
    
    protected void <init>(String s, String s2, Category category) {
            // stack=3 locals=4 len=23
        super();
        new java/util/ArrayList();
        this.settings = new java/util/ArrayList();
        this.currentGroup = 'General';
        this.key = 1;
        this.name = s;
        this.description = s2;
        this.category = category;
        return;
    }
    
    protected void group(String s) {
            // stack=2 locals=2 len=4
        this.currentGroup = s;
        return;
    }
    
    protected Setting add(Setting setting) {
            // stack=2 locals=2 len=11
        setting.setGroup(this.currentGroup);
        this.settings.add(setting);
        return setting;
    }
    
     List getSettings() {
            // stack=1 locals=1 len=4
        return java/util/Collections.unmodifiableList(this.settings);
    }
    
     boolean isActive() {
            // stack=2 locals=1 len=5
        return dev/sober/module/Exclusions.allow(this.enabled, this);
    }
    
     void toggle() {
            // stack=2 locals=1 len=9
        if (this.enabled != 0) goto L12;
        goto L13;
          L12:
          L13:
        1.setEnabled(0);
        return;
    }
    
     void setEnabled(boolean boolean) {
            // stack=3 locals=2 len=26
        boolean = dev/sober/module/Exclusions.allow(boolean, this);
        if (this.enabled == boolean) goto L49;
        this.enabled = dev/sober/module/Exclusions.allow(boolean, this);
        if (boolean == 0) goto L41;
        this.enabledAt = java/lang/System.currentTimeMillis();
        this.onEnable();
        goto L45;
          L41:
        this.onDisable();
          L45:
        dev/sober/gui/Notifications.toggled(this);
          L49:
        return;
    }
    
     float fadeIn() {
            // stack=5 locals=3 len=22
        f1 = java/lang/Math.min(1.0f, (float) java/lang/System.currentTimeMillis() - this.enabledAt / 600.0);
        f2 = 1.0f - f1;
        return 1.0f - f2 * f2 * f2;
    }
    
     void setEnabledSilently(boolean boolean) {
            // stack=3 locals=2 len=10
        boolean = dev/sober/module/Exclusions.allow(boolean, this);
        this.enabled = dev/sober/module/Exclusions.allow(boolean, this);
        return;
    }
    
     int getKey() {
            // stack=1 locals=1 len=3
        return this.key;
    }
    
     void setKey(int int) {
            // stack=2 locals=2 len=4
        this.key = int;
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=2
        return null;
    }
    
     boolean showInHud() {
            // stack=1 locals=1 len=2
        return 1;
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 1;
    }
    
     void onEnable() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void onDisable() {
            // stack=0 locals=1 len=1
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
    
    protected /*vararg*/ void info(String s, Object[] objectArr) {
            // stack=3 locals=3 len=7
        dev/sober/util/Chat.info(this.name, java/lang/String.format(s, objectArr));
        return;
    }
    
    protected /*vararg*/ void warning(String s, Object[] objectArr) {
            // stack=3 locals=3 len=7
        dev/sober/util/Chat.warning(this.name, java/lang/String.format(s, objectArr));
        return;
    }
    
    protected /*vararg*/ void error(String s, Object[] objectArr) {
            // stack=3 locals=3 len=7
        dev/sober/util/Chat.error(this.name, java/lang/String.format(s, objectArr));
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=3
        dev/sober/module/Module.mc = net/minecraft/class_310.method_1551();
        return;
    }
}
