// === dev/sober/gui/PanelScreen$Tab   (dev/sober/gui/PanelScreen$Tab.class)
final enum class PanelScreen$Tab extends java/lang/Enum {
    static final enum PanelScreen$Tab MODULES;
    static final enum PanelScreen$Tab SKINS;
    static final enum PanelScreen$Tab HUD;
    static final enum PanelScreen$Tab CONFIGS;
    static final enum PanelScreen$Tab SETTINGS;
    final String label;
    private static final /*syn*/ PanelScreen$Tab[] $VALUES;
    
    static PanelScreen$Tab[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/PanelScreen$Tab;) dev/sober/gui/PanelScreen$Tab.$VALUES.clone());
    }
    
    static PanelScreen$Tab valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/PanelScreen$Tab) java/lang/Enum.valueOf(class dev/sober/gui/PanelScreen$Tab, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=8
        super(s, int);
        this.label = s2;
        return;
    }
    
    private static /*syn*/ PanelScreen$Tab[] $values() {
            // stack=4 locals=0 len=23
        /* new dev/sober/gui/PanelScreen$Tab[] */
        new array[0] = dev/sober/gui/PanelScreen$Tab.MODULES;
        new array[1] = dev/sober/gui/PanelScreen$Tab.SKINS;
        new array[2] = dev/sober/gui/PanelScreen$Tab.HUD;
        new array[3] = dev/sober/gui/PanelScreen$Tab.CONFIGS;
        new array[4] = dev/sober/gui/PanelScreen$Tab.SETTINGS;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=38
        new dev/sober/gui/PanelScreen$Tab('MODULES', 0, 'Modules');
        dev/sober/gui/PanelScreen$Tab.MODULES = new dev/sober/gui/PanelScreen$Tab('MODULES', 0, 'Modules');
        new dev/sober/gui/PanelScreen$Tab('SKINS', 1, '3D Skins');
        dev/sober/gui/PanelScreen$Tab.SKINS = new dev/sober/gui/PanelScreen$Tab('SKINS', 1, '3D Skins');
        new dev/sober/gui/PanelScreen$Tab('HUD', 2, 'HUD');
        dev/sober/gui/PanelScreen$Tab.HUD = new dev/sober/gui/PanelScreen$Tab('HUD', 2, 'HUD');
        new dev/sober/gui/PanelScreen$Tab('CONFIGS', 3, 'Configs');
        dev/sober/gui/PanelScreen$Tab.CONFIGS = new dev/sober/gui/PanelScreen$Tab('CONFIGS', 3, 'Configs');
        new dev/sober/gui/PanelScreen$Tab('SETTINGS', 4, 'Themes');
        dev/sober/gui/PanelScreen$Tab.SETTINGS = new dev/sober/gui/PanelScreen$Tab('SETTINGS', 4, 'Themes');
        dev/sober/gui/PanelScreen$Tab.$VALUES = dev/sober/gui/PanelScreen$Tab.$values();
        return;
    }
}
