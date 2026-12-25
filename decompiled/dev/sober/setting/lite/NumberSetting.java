// === dev/sober/setting/lite/NumberSetting   (dev/sober/setting/lite/NumberSetting.class)
final class NumberSetting extends dev/sober/setting/lite/LiteSetting {
    private final float initial;
    private final float min;
    private final float max;
    private float step;
    private NumberSetting$Grid setting;
    
     void <init>(String s, float float, float float2, float float3) {
            // stack=2 locals=5 len=13
        super(s);
        this.initial = float;
        this.min = float2;
        this.max = float3;
        return;
    }
    
     NumberSetting step(float float) {
            // stack=2 locals=2 len=5
        this.step = float;
        return this;
    }
    
     float step() {
            // stack=1 locals=1 len=3
        return this.step;
    }
    
    private float unit() {
            // stack=2 locals=1 len=17
        if (Float.compare(this.step, 0.0f) <= 0) goto L14;
        return this.step;
          L14:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L55;
        goto L55;
          L53:
          L55:
        return 0.009999999776482582;
    }
    
     int decimals() {
            // stack=4 locals=2 len=51
        if (Float.compare(this.step, 0.0f) <= 0) goto L27;
        return java/lang/Math.max(dev/sober/setting/lite/NumberSetting.decimalsOf(this.step), dev/sober/setting/lite/NumberSetting.decimalsOf(this.min));
          L27:
        f1 = this.max - this.min;
        if (Double.compare((double) this.min, java/lang/Math.rint((double) this.min)) != 0) goto L80;
        if (Double.compare((double) this.max, java/lang/Math.rint((double) this.max)) != 0) goto L80;
        if (Float.compare(f1, 20.0) < 0) goto L80;
        return 0;
          L80:
        if (Float.compare(f1, 2.0f) > 0) goto L90;
        goto L91;
          L90:
          L91:
        return 1;
    }
    
    private static int decimalsOf(float float) {
            // stack=3 locals=4 len=32
        o1 = java/lang/Float.toString(java/lang/Math.abs(float));
        if (o1.contains('E') == 0) goto L19;
        return 4;
          L19:
        i2 = o1.indexOf(46);
        if (i2 >= 0) goto L32;
        return 0;
          L32:
        o3 = o1.substring(i2 + 1).replaceAll('0+$', '');
        return java/lang/Math.min(4, o3.length());
    }
    
    protected Setting create() {
            // stack=7 locals=3 len=40
        f1 = this.unit();
        i2 = java/lang/Math.max(1, java/lang/Math.round(this.max - this.min / f1));
        new dev/sober/setting/lite/NumberSetting$Grid(this, this.name(), java/lang/Math.round(this.initial - this.min / f1), i2);
        this.setting = new dev/sober/setting/lite/NumberSetting$Grid(this, this.name(), java/lang/Math.round(this.initial - this.min / f1), i2);
        this.setting.onChanged([lambda: accept(this)]);
        return this.setting;
    }
    
     float get() {
            // stack=5 locals=1 len=25
        if (this.setting != null) goto L14;
        goto L52;
          L14:
          L52:
        return java/lang/Math.max(this.min, java/lang/Math.min(this.max, this.min + (float) ((java/lang/Integer) this.setting.get()).intValue() * this.unit()));
    }
    
     int getInt() {
            // stack=1 locals=1 len=4
        return java/lang/Math.round(this.get());
    }
    
     void set(float float) {
            // stack=3 locals=2 len=16
        if (this.setting == null) goto L31;
        this.setting.set(java/lang/Integer.valueOf(java/lang/Math.round(float - this.min / this.unit())));
          L31:
        return;
    }
    
     float[] value() {
            // stack=4 locals=1 len=8
        new prim array[0] = this.get();
        return new prim array;
    }
    
     float min() {
            // stack=1 locals=1 len=3
        return this.min;
    }
    
     float max() {
            // stack=1 locals=1 len=3
        return this.max;
    }
    
     String formatted() {
            // stack=6 locals=2 len=23
        i1 = this.decimals();
        if (i1 != 0) goto L22;
        goto L48;
          L22:
        /* new java/lang/Object[] */
        new array[0] = java/lang/Float.valueOf(this.get());
          L48:
        return java/lang/String.format([lambda: makeConcatWithConstants(i1)], 1, new array);
    }
    
    private /*syn*/ void lambda$create$0(Integer integer) {
            // stack=1 locals=2 len=3
        this.notifyChanged();
        return;
    }
}
