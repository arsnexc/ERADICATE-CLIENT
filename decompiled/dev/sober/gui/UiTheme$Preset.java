// === dev/sober/gui/UiTheme$Preset   (dev/sober/gui/UiTheme$Preset.class)
final enum class UiTheme$Preset extends java/lang/Enum {
    static final enum UiTheme$Preset Frost;
    static final enum UiTheme$Preset Sakura;
    static final enum UiTheme$Preset Lilac;
    static final enum UiTheme$Preset Midnight;
    static final enum UiTheme$Preset Mint;
    static final enum UiTheme$Preset Ember;
    static final enum UiTheme$Preset Noir;
    static final enum UiTheme$Preset Custom;
    final String title;
    final int accent;
    final int tint;
    final int deep;
    final int text;
    final boolean colored;
    private static final /*syn*/ UiTheme$Preset[] $VALUES;
    
    static UiTheme$Preset[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/UiTheme$Preset;) dev/sober/gui/UiTheme$Preset.$VALUES.clone());
    }
    
    static UiTheme$Preset valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/UiTheme$Preset) java/lang/Enum.valueOf(class dev/sober/gui/UiTheme$Preset, s));
    }
    
    private void <init>(String s, int int, String s2, int int2, int int3, int int4, int int5, boolean boolean) {
            // stack=3 locals=9 len=23
        super(s, int);
        this.title = s2;
        this.accent = int2;
        this.tint = int3;
        this.deep = int4;
        this.text = int5;
        this.colored = boolean;
        return;
    }
    
     String toString() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
    private static /*syn*/ UiTheme$Preset[] $values() {
            // stack=4 locals=0 len=35
        /* new dev/sober/gui/UiTheme$Preset[] */
        new array[0] = dev/sober/gui/UiTheme$Preset.Frost;
        new array[1] = dev/sober/gui/UiTheme$Preset.Sakura;
        new array[2] = dev/sober/gui/UiTheme$Preset.Lilac;
        new array[3] = dev/sober/gui/UiTheme$Preset.Midnight;
        new array[4] = dev/sober/gui/UiTheme$Preset.Mint;
        new array[5] = dev/sober/gui/UiTheme$Preset.Ember;
        new array[6] = dev/sober/gui/UiTheme$Preset.Noir;
        new array[7] = dev/sober/gui/UiTheme$Preset.Custom;
        return new array;
    }
    
    static void <clinit>() {
            // stack=10 locals=0 len=99
        new dev/sober/gui/UiTheme$Preset('Frost', 0, 'Frost', 15922431, 16777215, 790036, 16119807, 0);
        dev/sober/gui/UiTheme$Preset.Frost = new dev/sober/gui/UiTheme$Preset('Frost', 0, 'Frost', 15922431, 16777215, 790036, 16119807, 0);
        new dev/sober/gui/UiTheme$Preset('Sakura', 1, 'Sakura', 16757721, 15240128, 2756126, 16774394, 1);
        dev/sober/gui/UiTheme$Preset.Sakura = new dev/sober/gui/UiTheme$Preset('Sakura', 1, 'Sakura', 16757721, 15240128, 2756126, 16774394, 1);
        new dev/sober/gui/UiTheme$Preset('Lilac', 2, 'Lilac', 13219327, 10322674, 1511212, 16249855, 1);
        dev/sober/gui/UiTheme$Preset.Lilac = new dev/sober/gui/UiTheme$Preset('Lilac', 2, 'Lilac', 13219327, 10322674, 1511212, 16249855, 1);
        new dev/sober/gui/UiTheme$Preset('Midnight', 3, 'Midnight', 9417983, 4482776, 461854, 15791615, 1);
        dev/sober/gui/UiTheme$Preset.Midnight = new dev/sober/gui/UiTheme$Preset('Midnight', 3, 'Midnight', 9417983, 4482776, 461854, 15791615, 1);
        new dev/sober/gui/UiTheme$Preset('Mint', 4, 'Mint', 10483154, 4179866, 399892, 15794169, 1);
        dev/sober/gui/UiTheme$Preset.Mint = new dev/sober/gui/UiTheme$Preset('Mint', 4, 'Mint', 10483154, 4179866, 399892, 15794169, 1);
        new dev/sober/gui/UiTheme$Preset('Ember', 5, 'Ember', 16757642, 15231034, 2099716, 16774896, 1);
        dev/sober/gui/UiTheme$Preset.Ember = new dev/sober/gui/UiTheme$Preset('Ember', 5, 'Ember', 16757642, 15231034, 2099716, 16774896, 1);
        new dev/sober/gui/UiTheme$Preset('Noir', 6, 'Noir', 16777215, 2894896, 0, 16777215, 1);
        dev/sober/gui/UiTheme$Preset.Noir = new dev/sober/gui/UiTheme$Preset('Noir', 6, 'Noir', 16777215, 2894896, 0, 16777215, 1);
        new dev/sober/gui/UiTheme$Preset('Custom', 7, 'Custom', 16777215, 16777215, 790036, 16777215, 1);
        dev/sober/gui/UiTheme$Preset.Custom = new dev/sober/gui/UiTheme$Preset('Custom', 7, 'Custom', 16777215, 16777215, 790036, 16777215, 1);
        dev/sober/gui/UiTheme$Preset.$VALUES = dev/sober/gui/UiTheme$Preset.$values();
        return;
    }
}
