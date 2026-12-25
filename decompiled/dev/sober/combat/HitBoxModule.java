// === dev/sober/combat/HitBoxModule   (dev/sober/combat/HitBoxModule.class)
final class HitBoxModule extends dev/sober/combat/SoberModule {
    private final SoberModule$NumberOption expansion;
    private final BoolSetting renderExpansion;
    
     void <init>() {
            // stack=11 locals=1 len=23
        super('Hit Box', 'Adjust player targeting margins');
        this.group('Options');
        this.expansion = this.number('Expansion', 0.0, 2.0, 0.5, 0.05);
        this.renderExpansion = this.flag('Render expansion', 1);
        return;
    }
    
     void margin(Action action) {
            // stack=3 locals=2 len=13
        if ((action.entity instanceof net/minecraft/class_1657) == 0) goto L28;
        action.callback.setReturnValue(java/lang/Float.valueOf((float) this.expansion.getDoubleValue()));
          L28:
        return;
    }
    
     double getRenderExpansion() {
            // stack=2 locals=1 len=12
        if (((java/lang/Boolean) this.renderExpansion.get()).booleanValue() == 0) goto L26;
        goto L27;
          L26:
          L27:
        return 0.0;
    }
    
    /*syn*/ /*bridge*/ void packet(Action action) {
            // stack=2 locals=2 len=4
        this.packet(action);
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
