// === dusk/PlayerTools$Roles   (dusk/PlayerTools$Roles.class)
final class PlayerTools$Roles extends dev/sober/module/Module {
    final EnumSetting rank;
    
     void <init>() {
            // stack=6 locals=1 len=19
        super('Fake Roles', 'Preview a local role beside your name in Tab.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/EnumSetting('Role', 'Only your own Tab entry changes.', dusk/PlayerTools$Rank.Developer);
        this.rank = new dev/sober/setting/EnumSetting('Role', 'Only your own Tab entry changes.', dusk/PlayerTools$Rank.Developer);
        this.add(this.rank);
        return;
    }
}
