// === dev/sober/modules/sc/ScModuleList   (dev/sober/modules/sc/ScModuleList.class)
final class ScModuleList extends dev/sober/modules/sc/ScWidget {
    final Setting sort;
    final Setting info;
    
     void <init>() {
            // stack=7 locals=1 len=34
        super('Module List', 'Active modules on a glass card.', 6, 6, 1, 0);
        this.group('Module List');
        new dev/sober/setting/EnumSetting('Sort', 'How the list is ordered.', dev/sober/modules/sc/ScModuleList$Sort.Length);
        this.sort = this.add(new dev/sober/setting/EnumSetting('Sort', 'How the list is ordered.', dev/sober/modules/sc/ScModuleList$Sort.Length));
        new dev/sober/setting/BoolSetting('Module Info', "Shows each module's extra info next to its name.", 1);
        this.info = this.add(new dev/sober/setting/BoolSetting('Module Info', "Shows each module's extra info next to its name.", 1));
        this.style();
        return;
    }
}
