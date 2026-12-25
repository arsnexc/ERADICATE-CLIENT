// === dusk/Fullbright   (dusk/Fullbright.class)
final class Fullbright extends dev/sober/module/Module {
    static final Fullbright instance;
    final IntSetting strength;
    private boolean restoring;
    
    private void <init>() {
            // stack=8 locals=1 len=27
        super('Fullbright', 'Brighten dark areas without changing video settings.', dev/sober/module/Category.VISUALS);
        new dev/sober/setting/IntSetting('Brightness', 'Minimum light level in dark areas.', 100, 0, 100);
        this.strength = new dev/sober/setting/IntSetting('Brightness', 'Minimum light level in dark areas.', 100, 0, 100);
        this.strength.onChanged([lambda: accept(this)]);
        this.add(this.strength);
        return;
    }
    
    static void load(Properties properties) {
            // stack=4 locals=4 len=37
        o1 = dusk/Fullbright.instance;
        o1.restoring = 1;
        o1.setEnabledSilently(java/lang/Boolean.parseBoolean(properties.getProperty('fullbright.enabled', 'false')));
        o1.strength.set(java/lang/Integer.valueOf(java/lang/Integer.parseInt(properties.getProperty('fullbright.strength', '100'))));
        o1.restoring = 0;
        goto L70;
        o2 = <stack-empty>;
        o1.restoring = 0;
        goto L70;
        o3 = <stack-empty>;
        o1.restoring = 0;
        throw o3;
          L70:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=1 len=17
        properties.setProperty('fullbright.enabled', [lambda: makeConcatWithConstants(dusk/Fullbright.instance.isActive())]);
        properties.setProperty('fullbright.strength', [lambda: makeConcatWithConstants(java/lang/String.valueOf(dusk/Fullbright.instance.strength.get()))]);
        return;
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=2 locals=1 len=4
        moduleManager.add(dusk/Fullbright.instance);
        return;
    }
    
    static float lift(float float) {
            // stack=3 locals=1 len=16
        if (dusk/Fullbright.instance.isActive() == 0) goto L35;
        goto L36;
          L35:
          L36:
        return float;
    }
    
     void onEnable() {
            // stack=0 locals=1 len=2
        dusk/Dusk.save();
        return;
    }
    
     void onDisable() {
            // stack=0 locals=1 len=2
        dusk/Dusk.save();
        return;
    }
    
     boolean bindable() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private /*syn*/ void lambda$new$0(Integer integer) {
            // stack=1 locals=2 len=5
        if (this.restoring != 0) goto L10;
        dusk/Dusk.save();
          L10:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=5
        new dusk/Fullbright();
        dusk/Fullbright.instance = new dusk/Fullbright();
        return;
    }
}
