// === dev/sober/modules/sc/ScWidget   (dev/sober/modules/sc/ScWidget.class)
abstract class ScWidget extends dev/sober/module/Module {
     float edgeX;
     float edgeY;
     float scale;
     boolean right;
     boolean bottom;
     boolean placed;
     float w;
     float h;
    final int defaultX;
    final int defaultY;
    final boolean defaultRight;
    final boolean defaultBottom;
    protected Setting glass;
    
    protected void <init>(String s, String s2, int int, int int2, boolean boolean, boolean boolean2) {
            // stack=8 locals=7 len=10
        this(s, s2, dev/sober/module/Category.CLIENT, int, int2, boolean, boolean2);
        return;
    }
    
    protected void <init>(String s, String s2, Category category, int int, int int2, boolean boolean, boolean boolean2) {
            // stack=4 locals=8 len=21
        super(s, s2, category);
        this.scale = 1.0f;
        this.defaultX = int;
        this.defaultY = int2;
        this.defaultRight = boolean;
        this.defaultBottom = boolean2;
        return;
    }
    
    protected final void style() {
            // stack=9 locals=1 len=16
        this.group('Style');
        new dev/sober/setting/IntSetting('Glass', 'How strong the liquid glass is, in percent.', 90, 10, 100);
        this.glass = this.add(new dev/sober/setting/IntSetting('Glass', 'How strong the liquid glass is, in percent.', 90, 10, 100));
        return;
    }
    
     float glassStrength() {
            // stack=2 locals=1 len=14
        if (this.glass != null) goto L12;
        goto L29;
          L12:
          L29:
        return (float) ((java/lang/Integer) this.glass.get()).intValue() / 100.0;
    }
    
     void resetLayout() {
            // stack=2 locals=1 len=25
        this.edgeX = (float) this.defaultX;
        this.edgeY = (float) this.defaultY;
        this.right = this.defaultRight;
        this.bottom = this.defaultBottom;
        this.scale = 1.0f;
        this.placed = 1;
        return;
    }
    
     boolean showInHud() {
            // stack=1 locals=1 len=2
        return 0;
    }
}
