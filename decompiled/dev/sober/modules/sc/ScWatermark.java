// === dev/sober/modules/sc/ScWatermark   (dev/sober/modules/sc/ScWatermark.class)
final class ScWatermark extends dev/sober/modules/sc/ScWidget {
    final Setting showName;
    
     void <init>() {
            // stack=7 locals=1 len=24
        super('Watermark', 'SC logo and the client name on a glass card.', 6, 6, 0, 0);
        this.group('Watermark');
        new dev/sober/setting/BoolSetting('Player Name', 'Shows your name under the client name.', 1);
        this.showName = this.add(new dev/sober/setting/BoolSetting('Player Name', 'Shows your name under the client name.', 1));
        this.style();
        return;
    }
}
