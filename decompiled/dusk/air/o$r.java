// === dusk/air/o$r   (dusk/air/o$r.class)
final class o$r extends net/minecraft/class_1101 {
    private final class_638 owner;
    private final int ownerGeneration;
    private final long createdAt;
    private final boolean continuous;
    private final float oneShotGain;
    private float targetVolume;
    private float targetPitch;
    private boolean retiring;
    private int age;
    
     void <init>(class_3414 class_3414, boolean boolean, float float, float float2) {
            // stack=7 locals=5 len=60
        super(class_3414, net/minecraft/class_3419.field_15252, net/minecraft/class_5819.method_43047());
        this.owner = dusk/air/o.level;
        this.ownerGeneration = dusk/air/o.generation;
        this.createdAt = dusk/air/o.ticks;
        boolean.field_5446 = boolean;
        this.continuous = this;
        this.oneShotGain = float / java/lang/Math.max(0.0010000000474974513, dusk/Atmosphere.WEATHER.volume.floatValue());
        this.field_5451 = 0;
        this.field_18936 = 1;
        this.field_5440 = net/minecraft/class_1113$class_1114.field_5478;
        this.field_5449 = 0.0;
        this.field_5450 = 0.0;
        this.field_5439 = 0.0;
        float.targetVolume = float;
        this.field_5442 = this;
        float2.targetPitch = float2;
        this.field_5441 = this;
        return;
    }
    
     void target(float float, float float2) {
            // stack=4 locals=3 len=13
        this.targetVolume = java/lang/Math.clamp(float, 0.0f, 1.0f);
        this.targetPitch = java/lang/Math.clamp(float2, 0.5, 2.0f);
        return;
    }
    
     boolean method_4785() {
            // stack=1 locals=1 len=3
        return this.continuous;
    }
    
     boolean method_26273() {
            // stack=2 locals=2 len=35
        o1 = net/minecraft/class_310.method_1551();
        if (this.method_4793() != 0) goto L82;
        if (dusk/air/o.active == 0) goto L82;
        if (this.ownerGeneration != dusk/air/o.generation) goto L82;
        if (this.owner != o1.field_1687) goto L82;
        if (dusk/air/o.allowed(o1) == 0) goto L82;
        if (this.continuous != 0) goto L78;
        if (dusk/Atmosphere.WEATHER.storm.enabled() == 0) goto L82;
        if (dusk/Atmosphere.WEATHER.mode.is('Rain') == 0) goto L82;
          L78:
        goto L83;
          L82:
          L83:
        return 0;
    }
    
     void method_16896() {
            // stack=4 locals=2 len=69
        o1 = net/minecraft/class_310.method_1551();
        this.age = this.age + 1;
        if (this.method_26273() == 0) goto L38;
        if (this.continuous != 0) goto L44;
        if (this.age <= 320) goto L44;
          L38:
        this.finish(o1);
        return;
          L44:
        if (this.continuous != 0) goto L69;
        this.targetVolume = this.oneShotGain * dusk/Atmosphere.WEATHER.volume.floatValue();
          L69:
        this.field_5442 = this.field_5442 + this.targetVolume - this.field_5442 * 0.12999999523162842;
        this.field_5441 = this.field_5441 + this.targetPitch - this.field_5441 * 0.10000000149011612;
        if (this.retiring == 0) goto L133;
        if (Float.compare(this.field_5442, 0.0010000000474974513) >= 0) goto L133;
        this.finish(o1);
          L133:
        return;
    }
    
     void finish(class_310 class_310) {
            // stack=2 locals=2 len=7
        this.method_24876();
        class_310.method_1483().method_4870(this);
        return;
    }
    
    static void <clinit>() {
            // stack=0 locals=0 len=1
        return;
    }
}
