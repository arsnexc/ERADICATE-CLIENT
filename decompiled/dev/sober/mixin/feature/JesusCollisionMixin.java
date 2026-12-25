// === dev/sober/mixin/feature/JesusCollisionMixin   (dev/sober/mixin/feature/JesusCollisionMixin.class)
abstract class JesusCollisionMixin extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private class_265 sober$jesusCollisionShape(class_3726 class_3726, class_2680 class_2680, class_1941 class_1941, class_2338 class_2338, Operation operation) {
            // stack=5 locals=8 len=35
        /* new java/lang/Object[] */
        new array[0] = class_3726;
        new array[1] = class_2680;
        new array[2] = class_1941;
        new array[3] = class_2338;
        o6 = ((net/minecraft/class_265) 4.call(new array));
        o7 = dev/sober/modules/Jesus.active;
        if (o7 != null) goto L48;
        goto L59;
          L48:
          L59:
        return o7.collisionShape(class_1941, class_2680, class_2338, o6);
    }
}
