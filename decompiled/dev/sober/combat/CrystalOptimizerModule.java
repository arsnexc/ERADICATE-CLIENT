// === dev/sober/combat/CrystalOptimizerModule   (dev/sober/combat/CrystalOptimizerModule.class)
final class CrystalOptimizerModule extends dev/sober/combat/SoberModule {
    
     void <init>() {
            // stack=3 locals=1 len=5
        super('Crystal Optimizer', 'Remove struck crystals locally');
        return;
    }
    
     void packet(Action action) {
            // stack=2 locals=5 len=22
        o4 = dev/sober/combat/CrystalOptimizerModule.mc.field_1765;
        if ((o4 instanceof net/minecraft/class_3966) == 0) goto L49;
        o2 = ((net/minecraft/class_3966) o4);
        o4 = o2.method_17782();
        if ((o4 instanceof net/minecraft/class_1511) == 0) goto L49;
        o3 = ((net/minecraft/class_1511) o4);
        o3.method_5650(net/minecraft/class_1297$class_5529.field_26998);
          L49:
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
    
    /*syn*/ /*bridge*/ void tick(Action action) {
            // stack=2 locals=2 len=4
        this.tick(action);
        return;
    }
}
