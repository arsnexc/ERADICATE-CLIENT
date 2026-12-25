// === dev/sober/modules/Dialogs$1   (dev/sober/modules/Dialogs$1.class)
 class Dialogs$1 extends java/lang/Object implements net/minecraft/class_11521$class_11522 {
    final /*syn*/ boolean val$value;
    final /*syn*/ class_11437 val$input;
    
     void <init>(boolean boolean, class_11437 class_11437) {
            // stack=2 locals=3 len=9
        this.val$value = boolean;
        this.val$input = class_11437;
        super();
        return;
    }
    
     String method_72069() {
            // stack=1 locals=1 len=11
        if (this.val$value == 0) goto L17;
        goto L24;
          L17:
          L24:
        return this.val$input.comp_4335();
    }
    
     class_2520 method_72073() {
            // stack=1 locals=1 len=4
        return net/minecraft/class_2481.method_23234(this.val$value);
    }
}
