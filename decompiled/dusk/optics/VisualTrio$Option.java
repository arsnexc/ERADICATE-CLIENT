// === dusk/optics/VisualTrio$Option   (dusk/optics/VisualTrio$Option.class)
final class VisualTrio$Option extends dev/sober/module/Module {
    final String key;
    
     void <init>(String s, String s2, String s3) {
            // stack=4 locals=4 len=9
        super(s2, s3, dev/sober/module/Category.VISUALS);
        this.key = s;
        return;
    }
    
     BoolSetting smoke() {
            // stack=5 locals=2 len=17
        new dev/sober/setting/BoolSetting('No Smoke', 'Hide smoke from fire and soul fire blocks.', 0);
        o1 = new dev/sober/setting/BoolSetting('No Smoke', 'Hide smoke from fire and soul fire blocks.', 0);
        this.add(o1);
        o1.onChanged([lambda: accept()]);
        return o1;
    }
    
     ColorSetting tint() {
            // stack=10 locals=2 len=24
        new dev/sober/render/Color(255, 139, 48, 255);
        new dev/sober/setting/ColorSetting('Flame color', 'Recolor regular and soul fire. Set alpha to zero for vanilla textures.', new dev/sober/render/Color(255, 139, 48, 255));
        o1 = new dev/sober/setting/ColorSetting('Flame color', 'Recolor regular and soul fire. Set alpha to zero for vanilla textures.', new dev/sober/render/Color(255, 139, 48, 255));
        this.add(o1);
        o1.onChanged([lambda: accept(this)]);
        return o1;
    }
    
     IntSetting slider(String s, String s2, String s3, int int, int int2, int int3) {
            // stack=7 locals=8 len=25
        new dev/sober/setting/IntSetting(s2, s3, int, int2, int3);
        o7 = new dev/sober/setting/IntSetting(s2, s3, int, int2, int3);
        this.add(o7);
        dusk/optics/VisualTrio.sliders.put(s, o7);
        o7.onChanged([lambda: accept(this)]);
        return o7;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=3
        dusk/optics/VisualTrio.changed(this);
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        dusk/optics/VisualTrio.changed(this);
        return;
    }
    
    private /*syn*/ void lambda$slider$2(Integer integer) {
            // stack=1 locals=2 len=3
        dusk/optics/VisualTrio.changed(this);
        return;
    }
    
    private /*syn*/ void lambda$tint$1(Color color) {
            // stack=1 locals=2 len=3
        dusk/optics/VisualTrio.changed(this);
        return;
    }
    
    private static /*syn*/ void lambda$smoke$0(Boolean boolean) {
            // stack=1 locals=1 len=3
        dusk/optics/VisualTrio.changed(null);
        return;
    }
}
