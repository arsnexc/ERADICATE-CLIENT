// === dev/sober/combat/AutoJumpResetModule   (dev/sober/combat/AutoJumpResetModule.class)
final class AutoJumpResetModule extends dev/sober/combat/SoberModule {
    
     void <init>() {
            // stack=3 locals=1 len=5
        super('Auto Jump Reset', 'Time jumps after combat hits');
        return;
    }
    
     void tick(Action action) {
            // stack=3 locals=3 len=52
        if (dev/sober/combat/AutoJumpResetModule.mc.field_1724 == null) goto L57;
        if ((dev/sober/combat/AutoJumpResetModule.mc.field_1755 instanceof net/minecraft/class_465) != 0) goto L57;
        if (dev/sober/combat/AutoJumpResetModule.mc.field_1724.method_6039() != 0) goto L57;
        if (dev/sober/combat/AutoJumpResetModule.mc.field_1724.method_6115() != 0) goto L57;
        if (dev/sober/combat/AutoJumpResetModule.mc.field_1724.method_5799() == 0) goto L58;
          L57:
        return;
          L58:
        o2 = dev/sober/combat/AutoJumpResetModule.mc.field_1724.method_6065();
        if ((o2 instanceof net/minecraft/class_1657) == 0) goto L118;
        if (o2.method_24828() == 0) goto L118;
        if (o2.field_6235 <= 0) goto L118;
        if (o2.field_6235 >= 10) goto L118;
        if (o2.field_6235 != o2.field_6254 - 1) goto L118;
        if (o2.method_5809() == 0) goto L119;
          L118:
        return;
          L119:
        dev/sober/combat/AutoJumpResetModule.mc.field_1724.method_6043();
        return;
    }
    
    /*syn*/ /*bridge*/ void packet(Action action) {
            // stack=2 locals=2 len=4
        this.packet(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void margin(Action action) {
            // stack=2 locals=2 len=4
        this.margin(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void mine(Action action) {
            // stack=2 locals=2 len=4
        this.mine(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void use(Action action) {
            // stack=2 locals=2 len=4
        this.use(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void attack(Action action) {
            // stack=2 locals=2 len=4
        this.attack(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void pop(Action action) {
            // stack=2 locals=2 len=4
        this.pop(action);
        return;
    }
    
    /*syn*/ /*bridge*/ void frame(Action action) {
            // stack=2 locals=2 len=4
        this.frame(action);
        return;
    }
}
