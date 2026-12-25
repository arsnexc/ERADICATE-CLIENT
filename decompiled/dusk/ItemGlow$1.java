// === dusk/ItemGlow$1   (dusk/ItemGlow$1.class)
 class ItemGlow$1 extends dev/sober/setting/IntSetting {
    final /*syn*/ int val$unit;
    
     void <init>(ItemGlow itemGlow, String s, String s2, int int, int int2, int int3, int int4) {
            // stack=6 locals=8 len=11
        this.val$unit = int4;
        super(s, s2, int, int2, int3);
        return;
    }
    
     String display() {
            // stack=7 locals=1 len=24
        if (this.val$unit != 2) goto L42;
        /* new java/lang/Object[] */
        new array[0] = java/lang/Float.valueOf((float) ((java/lang/Integer) this.get()).intValue() / 2.0f);
        goto L46;
          L42:
          L46:
        return this.display();
    }
}
