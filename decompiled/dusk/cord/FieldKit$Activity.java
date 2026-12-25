// === dusk/cord/FieldKit$Activity   (dusk/cord/FieldKit$Activity.class)
final class FieldKit$Activity extends dusk/cord/FieldKit$Lens {
     Setting plants;
     Setting grass;
     Setting kelp;
     Setting alerts;
     Setting show;
     Setting mark;
     Setting clear;
     Setting amount;
     Setting window;
     Setting life;
     Setting y;
     Setting height;
     Setting vertical;
    
     void <init>() {
            // stack=6 locals=1 len=102
        super('Activity Inspector', 'Flag nearby grass and kelp changes. Flagged chunks show as sus chunks on the surface. Signals may be natural.', 16749130);
        this.group('Signals');
        this.plants = this.flag('Grass patches', 1);
        this.grass = this.flag('Grass blocks', 0);
        this.kelp = this.flag('Kelp changes', 1);
        this.amount = this.num('Patch size', 3, 1, 12);
        this.window = this.num('Patch seconds', 5, 1, 30);
        this.vertical = this.num('Vertical range', 64, 8, 384);
        this.group('Sus chunks');
        this.show = this.flag('Show chunks', 1);
        this.alerts = this.flag('Chat alerts', 0);
        this.life = this.num('Lifetime seconds', 120, 5, 900);
        this.y = this.num('Fallback Y', 60, -64, 319);
        this.height = this.num('Plate height', 1, 1, 384);
        this.mark = this.flag('Mark here', 0);
        this.clear = this.flag('Clear marks', 0);
        return;
    }
}
