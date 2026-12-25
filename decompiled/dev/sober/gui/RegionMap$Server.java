// === dev/sober/gui/RegionMap$Server   (dev/sober/gui/RegionMap$Server.class)
final enum class RegionMap$Server extends java/lang/Enum {
    static final enum RegionMap$Server EUC;
    static final enum RegionMap$Server EUW;
    static final enum RegionMap$Server NAE;
    static final enum RegionMap$Server NAW;
    static final enum RegionMap$Server ASIA;
    static final enum RegionMap$Server OCE;
    final String title;
    final String name;
    final int color;
    private static final /*syn*/ RegionMap$Server[] $VALUES;
    
    static RegionMap$Server[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/RegionMap$Server;) dev/sober/gui/RegionMap$Server.$VALUES.clone());
    }
    
    static RegionMap$Server valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/RegionMap$Server) java/lang/Enum.valueOf(class dev/sober/gui/RegionMap$Server, s));
    }
    
    private void <init>(String s, int int, String s2, String s3, int int2) {
            // stack=3 locals=6 len=14
        super(s, int);
        this.title = s2;
        this.name = s3;
        this.color = int2;
        return;
    }
    
    private static /*syn*/ RegionMap$Server[] $values() {
            // stack=4 locals=0 len=27
        /* new dev/sober/gui/RegionMap$Server[] */
        new array[0] = dev/sober/gui/RegionMap$Server.EUC;
        new array[1] = dev/sober/gui/RegionMap$Server.EUW;
        new array[2] = dev/sober/gui/RegionMap$Server.NAE;
        new array[3] = dev/sober/gui/RegionMap$Server.NAW;
        new array[4] = dev/sober/gui/RegionMap$Server.ASIA;
        new array[5] = dev/sober/gui/RegionMap$Server.OCE;
        return new array;
    }
    
    static void <clinit>() {
            // stack=7 locals=0 len=57
        new dev/sober/gui/RegionMap$Server('EUC', 0, 'EU-C', 'EU Central', 10473059);
        dev/sober/gui/RegionMap$Server.EUC = new dev/sober/gui/RegionMap$Server('EUC', 0, 'EU-C', 'EU Central', 10473059);
        new dev/sober/gui/RegionMap$Server('EUW', 1, 'EU-W', 'EU West', 42595);
        dev/sober/gui/RegionMap$Server.EUW = new dev/sober/gui/RegionMap$Server('EUW', 1, 'EU-W', 'EU West', 42595);
        new dev/sober/gui/RegionMap$Server('NAE', 2, 'NA-E', 'NA East', 5221866);
        dev/sober/gui/RegionMap$Server.NAE = new dev/sober/gui/RegionMap$Server('NAE', 2, 'NA-E', 'NA East', 5221866);
        new dev/sober/gui/RegionMap$Server('NAW', 3, 'NA-W', 'NA West', 3108538);
        dev/sober/gui/RegionMap$Server.NAW = new dev/sober/gui/RegionMap$Server('NAW', 3, 'NA-W', 'NA West', 3108538);
        new dev/sober/gui/RegionMap$Server('ASIA', 4, 'ASIA', 'Asia', 16106050);
        dev/sober/gui/RegionMap$Server.ASIA = new dev/sober/gui/RegionMap$Server('ASIA', 4, 'ASIA', 'Asia', 16106050);
        new dev/sober/gui/RegionMap$Server('OCE', 5, 'OCE', 'Oceania', 16549891);
        dev/sober/gui/RegionMap$Server.OCE = new dev/sober/gui/RegionMap$Server('OCE', 5, 'OCE', 'Oceania', 16549891);
        dev/sober/gui/RegionMap$Server.$VALUES = dev/sober/gui/RegionMap$Server.$values();
        return;
    }
}
