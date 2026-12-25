// === dev/sober/gui/GlassScreen$Tab   (dev/sober/gui/GlassScreen$Tab.class)
final enum class GlassScreen$Tab extends java/lang/Enum {
    static final enum GlassScreen$Tab MODULES;
    static final enum GlassScreen$Tab SKINS;
    static final enum GlassScreen$Tab HUD;
    static final enum GlassScreen$Tab CONFIGS;
    static final enum GlassScreen$Tab SETTINGS;
    final String label;
    private static final /*syn*/ GlassScreen$Tab[] $VALUES;
    
    static GlassScreen$Tab[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/GlassScreen$Tab;) dev/sober/gui/GlassScreen$Tab.$VALUES.clone());
    }
    
    static GlassScreen$Tab valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/GlassScreen$Tab) java/lang/Enum.valueOf(class dev/sober/gui/GlassScreen$Tab, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.label = s2;
        return;
    }
    
    private static /*syn*/ GlassScreen$Tab[] $values() {
            // stack=4 locals=0 len=23
        /* new dev/sober/gui/GlassScreen$Tab[] */
        new array[0] = dev/sober/gui/GlassScreen$Tab.MODULES;
        new array[1] = dev/sober/gui/GlassScreen$Tab.SKINS;
        new array[2] = dev/sober/gui/GlassScreen$Tab.HUD;
        new array[3] = dev/sober/gui/GlassScreen$Tab.CONFIGS;
        new array[4] = dev/sober/gui/GlassScreen$Tab.SETTINGS;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=38
        new dev/sober/gui/GlassScreen$Tab('MODULES', 0, 'Modules');
        dev/sober/gui/GlassScreen$Tab.MODULES = new dev/sober/gui/GlassScreen$Tab('MODULES', 0, 'Modules');
        new dev/sober/gui/GlassScreen$Tab('SKINS', 1, '3D Skins');
        dev/sober/gui/GlassScreen$Tab.SKINS = new dev/sober/gui/GlassScreen$Tab('SKINS', 1, '3D Skins');
        new dev/sober/gui/GlassScreen$Tab('HUD', 2, 'HUD');
        dev/sober/gui/GlassScreen$Tab.HUD = new dev/sober/gui/GlassScreen$Tab('HUD', 2, 'HUD');
        new dev/sober/gui/GlassScreen$Tab('CONFIGS', 3, 'Configs');
        dev/sober/gui/GlassScreen$Tab.CONFIGS = new dev/sober/gui/GlassScreen$Tab('CONFIGS', 3, 'Configs');
        new dev/sober/gui/GlassScreen$Tab('SETTINGS', 4, 'Themes');
        dev/sober/gui/GlassScreen$Tab.SETTINGS = new dev/sober/gui/GlassScreen$Tab('SETTINGS', 4, 'Themes');
        dev/sober/gui/GlassScreen$Tab.$VALUES = dev/sober/gui/GlassScreen$Tab.$values();
        return;
    }
}
