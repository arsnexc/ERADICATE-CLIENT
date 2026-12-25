// === dusk/cord/ClientWidgets$Widget   (dusk/cord/ClientWidgets$Widget.class)
abstract class ClientWidgets$Widget extends dev/sober/module/Module {
     double rx;
     double ry;
     int percent;
     float scale;
    final Setting opacity;
     int x;
     int y;
     int width;
     int height;
    final /*syn*/ ClientWidgets this$0;
    
     int alpha() {
            // stack=2 locals=1 len=18
        return java/lang/Math.round((float) ((java/lang/Integer) this.this$0.hud.glass.get()).intValue() * ((java/lang/Integer) this.opacity.get()).intValue() * 0.025499999523162842);
    }
    
     boolean contains(int int, int int2) {
            // stack=3 locals=3 len=26
        if (int < this.x) goto L46;
        if (int >= this.x + this.width) goto L46;
        if (int2 < this.y) goto L46;
        if (int2 >= this.y + this.height) goto L46;
        goto L47;
          L46:
          L47:
        return 0;
    }
    
     void <init>(ClientWidgets clientWidgets, String s, String s2) {
            // stack=9 locals=4 len=48
        this.this$0 = clientWidgets;
        super(s, s2, dev/sober/module/Category.CLIENT);
        this.rx = -1.0;
        this.ry = -1.0;
        this.percent = 100;
        this.scale = 1.0f;
        if (s.equals('Input Sounds') == 0) goto L53;
        goto L73;
          L53:
        new dev/sober/setting/IntSetting('Opacity', 'Glass background only, as a percentage of HUD glass', 100, 0, 100);
          L73:
        null.opacity = this.add(new dev/sober/setting/IntSetting('Opacity', 'Glass background only, as a percentage of HUD glass', 100, 0, 100));
        if (this.opacity == null) goto L97;
        this.opacity.onChanged([lambda: accept(this)]);
          L97:
        return;
    }
    
     void onEnable() {
            // stack=1 locals=1 len=4
        this.this$0.save();
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=7
        this.this$0.clear();
        this.this$0.save();
        return;
    }
    
    private /*syn*/ void lambda$new$0(Integer integer) {
            // stack=1 locals=2 len=4
        this.this$0.save();
        return;
    }
}
