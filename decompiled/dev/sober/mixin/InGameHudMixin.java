// === dev/sober/mixin/InGameHudMixin   (dev/sober/mixin/InGameHudMixin.class)
abstract class InGameHudMixin extends java/lang/Object {
    private int sober$drawIndex;
    private int sober$widthIndex;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private void sober$sidebarStart(class_332 class_332, class_266 class_266, CallbackInfo callbackInfo) {
            // stack=2 locals=4 len=8
        this.sober$drawIndex = 0;
        this.sober$widthIndex = 0;
        dev/sober/modules/FakeStats.beginSidebar();
        return;
    }
    
    private void sober$sidebarRole(class_332 class_332, class_327 class_327, class_2561 class_2561, int int, int int2, int int3, boolean boolean, Operation operation) {
            // stack=6 locals=13 len=160
        this.sober$drawIndex.sober$drawIndex = this.sober$drawIndex + 1;
        i9 = this;
        if (i9 != 0) goto L79;
        /* new java/lang/Object[] */
        new array[0] = class_332;
        new array[1] = class_327;
        new array[2] = class_2561;
        new array[3] = java/lang/Integer.valueOf(int);
        new array[4] = java/lang/Integer.valueOf(int2);
        new array[5] = java/lang/Integer.valueOf(int3);
        new array[6] = java/lang/Boolean.valueOf(boolean);
        7.call(new array);
        goto L259;
          L79:
        i10 = i9 - 1 / 2 + 1;
        if (i9 - 1 % 2 != 1) goto L196;
        o11 = dev/sober/modules/FakeStats.applyScore(i10, class_2561);
        if (o11 != class_2561) goto L117;
        goto L129;
          L117:
          L129:
        i12 = class_327.method_27525(class_2561) - class_327.method_27525(o11);
        /* new java/lang/Object[] */
        new array[0] = class_332;
        new array[1] = class_327;
        new array[2] = o11;
        new array[3] = java/lang/Integer.valueOf(int + i12);
        new array[4] = java/lang/Integer.valueOf(int2);
        new array[5] = java/lang/Integer.valueOf(int3);
        new array[6] = java/lang/Boolean.valueOf(boolean);
        7.call(new array);
        goto L259;
          L196:
        /* new java/lang/Object[] */
        new array[0] = class_332;
        new array[1] = class_327;
        new array[2] = dev/sober/modules/FakeStats.applyLine(i10, class_2561);
        new array[3] = java/lang/Integer.valueOf(int);
        new array[4] = java/lang/Integer.valueOf(int2);
        new array[5] = java/lang/Integer.valueOf(int3);
        new array[6] = java/lang/Boolean.valueOf(boolean);
        7.call(new array);
          L259:
        return;
    }
    
    private int sober$sidebarWidth(class_327 class_327, class_5348 class_5348, Operation operation) {
            // stack=6 locals=6 len=62
        this.sober$widthIndex.sober$widthIndex = this.sober$widthIndex + 1;
        i4 = this;
        if ((class_5348 instanceof net/minecraft/class_2561) == 0) goto L87;
        o5 = ((net/minecraft/class_2561) class_5348);
        if (i4 != 0) goto L56;
        /* new java/lang/Object[] */
        new array[0] = class_327;
        new array[1] = o5;
        goto L83;
          L56:
        /* new java/lang/Object[] */
        new array[0] = class_327;
        new array[1] = dev/sober/modules/FakeStats.applyLine(i4, o5);
          L83:
        return ((java/lang/Integer) 2.call(new array)).intValue();
          L87:
        /* new java/lang/Object[] */
        new array[0] = class_327;
        new array[1] = class_5348;
        return ((java/lang/Integer) 2.call(new array)).intValue();
    }
}
