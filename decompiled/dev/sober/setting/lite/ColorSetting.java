// === dev/sober/setting/lite/ColorSetting   (dev/sober/setting/lite/ColorSetting.class)
final class ColorSetting extends dev/sober/setting/lite/LiteSetting {
    private final int initial;
    private ColorSetting setting;
    
     void <init>(String s, int int) {
            // stack=2 locals=3 len=7
        super(s);
        this.initial = int;
        return;
    }
    
    protected Setting create() {
            // stack=6 locals=1 len=20
        new dev/sober/setting/ColorSetting(this.name(), '', dev/sober/render/Color.fromPacked(this.initial));
        this.setting = new dev/sober/setting/ColorSetting(this.name(), '', dev/sober/render/Color.fromPacked(this.initial));
        this.setting.onChanged([lambda: accept(this)]);
        return this.setting;
    }
    
     int argb() {
            // stack=1 locals=1 len=12
        if (this.setting != null) goto L14;
        goto L27;
          L14:
          L27:
        return ((dev/sober/render/Color) this.setting.get()).packed();
    }
    
     int rgb() {
            // stack=2 locals=1 len=5
        return this.argb() & 16777215;
    }
    
     int argbWithAlpha(int int) {
            // stack=2 locals=2 len=9
        return int & 255 << 24 | this.rgb();
    }
    
     void setArgb(int int) {
            // stack=2 locals=2 len=9
        if (this.setting == null) goto L18;
        this.setting.set(dev/sober/render/Color.fromPacked(int));
          L18:
        return;
    }
    
     Color color() {
            // stack=1 locals=1 len=4
        return dev/sober/render/Color.fromPacked(this.argb());
    }
    
    private /*syn*/ void lambda$create$0(Color color) {
            // stack=1 locals=2 len=3
        this.notifyChanged();
        return;
    }
}
