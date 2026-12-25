// === dusk/GlintFilter   (dusk/GlintFilter.class)
final class GlintFilter extends java/lang/Object {
    static boolean only;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void load(Properties properties) {
            // stack=3 locals=1 len=7
        dusk/GlintFilter.only = java/lang/Boolean.parseBoolean(properties.getProperty('glint.enchantedOnly', 'false'));
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=1 len=7
        properties.setProperty('glint.enchantedOnly', java/lang/Boolean.toString(dusk/GlintFilter.only));
        return;
    }
    
    static BoolSetting option() {
            // stack=5 locals=1 len=13
        new dev/sober/setting/BoolSetting('Enchanted Only', 'On for enchanted items and books. Off for all items unless another filter applies.', dusk/GlintFilter.only);
        o0 = new dev/sober/setting/BoolSetting('Enchanted Only', 'On for enchanted items and books. Off for all items unless another filter applies.', dusk/GlintFilter.only);
        o0.onChanged([lambda: accept()]);
        return o0;
    }
    
    static boolean allow(boolean boolean, class_1799 class_1799) {
            // stack=3 locals=2 len=18
        if (boolean == 0) goto L40;
        if (dusk/GlintFilter.only == 0) goto L36;
        if (class_1799.method_7942() != 0) goto L36;
        if (((net/minecraft/class_9304) class_1799.method_58695(net/minecraft/class_9334.field_49643, net/minecraft/class_9304.field_49385)).method_57543() != 0) goto L40;
          L36:
        goto L41;
          L40:
          L41:
        return 0;
    }
    
    private static /*syn*/ void lambda$option$0(Boolean boolean) {
            // stack=1 locals=1 len=5
        dusk/GlintFilter.only = boolean.booleanValue();
        dusk/Dusk.save();
        return;
    }
}
