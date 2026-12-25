// === dusk/cord/FieldKit$Debug   (dusk/cord/FieldKit$Debug.class)
final class FieldKit$Debug extends dusk/cord/FieldKit$Lens {
     Setting nbt;
     Setting unique;
     Setting updates;
    
     void <init>() {
            // stack=4 locals=1 len=31
        super('Block Entity Debug', 'Highlight loaded block entities and inspect updates locally.', 13802751);
        this.group('Updates');
        this.updates = this.flag('Print updates', 0);
        this.nbt = this.flag('Show NBT', 0);
        this.unique = this.flag('Deduplicate', 1);
        this.types('Chests,Trapped chests,Ender chests,Barrels,Shulkers,Hoppers,Furnaces,Dispensers,Spawners,Enchanting tables,Brewing stands,Beacons,Signs,Beds,Other entities', 'Pistons');
        return;
    }
}
