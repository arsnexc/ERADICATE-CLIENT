// === dev/sober/modules/sc/ScClock   (dev/sober/modules/sc/ScClock.class)
final class ScClock extends dev/sober/modules/sc/ScWidget {
    final Setting twelveHour;
    
     void <init>() {
            // stack=7 locals=1 len=24
        super('Clock', 'The time on its own glass card.', 6, 137, 0, 0);
        this.group('Clock');
        new dev/sober/setting/BoolSetting('12 Hour', 'Shows the time as 12 hour with AM and PM.', 0);
        this.twelveHour = this.add(new dev/sober/setting/BoolSetting('12 Hour', 'Shows the time as 12 hour with AM and PM.', 0));
        this.style();
        return;
    }
}
