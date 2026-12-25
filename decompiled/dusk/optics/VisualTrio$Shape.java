// === dusk/optics/VisualTrio$Shape   (dusk/optics/VisualTrio$Shape.class)
final class VisualTrio$Shape extends java/lang/Record {
    private final float width;
    private final float height;
    private final float lift;
    private final int argb;
    
     void <init>(float float, float float2, float float3, int int) {
            // stack=2 locals=5 len=15
        super();
        this.width = float;
        this.height = float2;
        this.lift = float3;
        this.argb = int;
        return;
    }
    
     Vector3fc point(Vector3fc vector3fc) {
            // stack=7 locals=2 len=30
        new org/joml/Vector3f(0.5 + vector3fc.x() - 0.5 * this.width, vector3fc.y() * this.height + this.lift, 0.5 + vector3fc.z() - 0.5 * this.width);
        return new org/joml/Vector3f(0.5 + vector3fc.x() - 0.5 * this.width, vector3fc.y() * this.height + this.lift, 0.5 + vector3fc.z() - 0.5 * this.width);
    }
    
     class_777 quad(class_777 class_777) {
            // stack=19 locals=5 len=116
        o2 = class_777.comp_3724();
        if (this.argb >>> 24 <= 0) goto L165;
        o3 = net/minecraft/class_310.method_1551().method_72703().method_73025(net/minecraft/class_10725.field_56382);
        if (o2.method_45851().method_45816().toString().endsWith('_1') == 0) goto L53;
        goto L56;
          L53:
          L56:
        o4 = dusk/optics/VisualTrio$Sprites.B.method_4608(dusk/optics/VisualTrio$Sprites.A);
        if (o4 == o3.method_73023()) goto L165;
        new net/minecraft/class_777(this.point(class_777.comp_5238()), this.point(class_777.comp_5239()), this.point(class_777.comp_5240()), this.point(class_777.comp_5241()), dusk/optics/VisualTrio.map(class_777.comp_5242(), o2, o4), dusk/optics/VisualTrio.map(class_777.comp_5243(), o2, o4), dusk/optics/VisualTrio.map(class_777.comp_5244(), o2, o4), dusk/optics/VisualTrio.map(class_777.comp_5245(), o2, o4), 0, class_777.comp_3723(), o4, class_777.comp_3725(), class_777.comp_3726());
        return new net/minecraft/class_777(this.point(class_777.comp_5238()), this.point(class_777.comp_5239()), this.point(class_777.comp_5240()), this.point(class_777.comp_5241()), dusk/optics/VisualTrio.map(class_777.comp_5242(), o2, o4), dusk/optics/VisualTrio.map(class_777.comp_5243(), o2, o4), dusk/optics/VisualTrio.map(class_777.comp_5244(), o2, o4), dusk/optics/VisualTrio.map(class_777.comp_5245(), o2, o4), 0, class_777.comp_3723(), o4, class_777.comp_3725(), class_777.comp_3726());
          L165:
        new net/minecraft/class_777(this.point(class_777.comp_5238()), this.point(class_777.comp_5239()), this.point(class_777.comp_5240()), this.point(class_777.comp_5241()), class_777.comp_5242(), class_777.comp_5243(), class_777.comp_5244(), class_777.comp_5245(), class_777.comp_3722(), class_777.comp_3723(), class_777.comp_3724(), class_777.comp_3725(), class_777.comp_3726());
        return new net/minecraft/class_777(this.point(class_777.comp_5238()), this.point(class_777.comp_5239()), this.point(class_777.comp_5240()), this.point(class_777.comp_5241()), class_777.comp_5242(), class_777.comp_5243(), class_777.comp_5244(), class_777.comp_5245(), class_777.comp_3722(), class_777.comp_3723(), class_777.comp_3724(), class_777.comp_3725(), class_777.comp_3726());
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     float width() {
            // stack=1 locals=1 len=3
        return this.width;
    }
    
     float height() {
            // stack=1 locals=1 len=3
        return this.height;
    }
    
     float lift() {
            // stack=1 locals=1 len=3
        return this.lift;
    }
    
     int argb() {
            // stack=1 locals=1 len=3
        return this.argb;
    }
}
