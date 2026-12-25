// === dev/sober/modules/sc/ScCoords   (dev/sober/modules/sc/ScCoords.class)
final class ScCoords extends dev/sober/modules/sc/ScWidget {
    final Setting facing;
    
     void <init>() {
            // stack=7 locals=1 len=24
        super('Coordinates', 'Your block coordinates on a glass card.', 6, 118, 0, 0);
        this.group('Coordinates');
        new dev/sober/setting/BoolSetting('Facing', 'Adds the direction you face.', 1);
        this.facing = this.add(new dev/sober/setting/BoolSetting('Facing', 'Adds the direction you face.', 1));
        this.style();
        return;
    }
}
