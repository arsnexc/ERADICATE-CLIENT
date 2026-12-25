// === dusk/Dusk$Sky   (dusk/Dusk$Sky.class)
final enum class Dusk$Sky extends java/lang/Enum {
    static final enum Dusk$Sky WinterVeil;
    static final enum Dusk$Sky Andromeda;
    static final enum Dusk$Sky SolarParade;
    static final enum Dusk$Sky AuroraFjord;
    static final enum Dusk$Sky PeachSorbet;
    static final enum Dusk$Sky BloodEclipse;
    static final enum Dusk$Sky JadeTempest;
    static final enum Dusk$Sky SakuraMoon;
    static final enum Dusk$Sky OceanofStars;
    static final enum Dusk$Sky GoldenHour;
    private static final String[] TITLES;
    private static final /*syn*/ Dusk$Sky[] $VALUES;
    
    static Dusk$Sky[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/Dusk$Sky;) dusk/Dusk$Sky.$VALUES.clone());
    }
    
    static Dusk$Sky valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/Dusk$Sky) java/lang/Enum.valueOf(class dusk/Dusk$Sky, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
     String toString() {
            // stack=2 locals=1 len=5
        return dusk/Dusk$Sky.TITLES[this.ordinal()];
    }
    
    private static /*syn*/ Dusk$Sky[] $values() {
            // stack=4 locals=0 len=43
        /* new dusk/Dusk$Sky[] */
        new array[0] = dusk/Dusk$Sky.WinterVeil;
        new array[1] = dusk/Dusk$Sky.Andromeda;
        new array[2] = dusk/Dusk$Sky.SolarParade;
        new array[3] = dusk/Dusk$Sky.AuroraFjord;
        new array[4] = dusk/Dusk$Sky.PeachSorbet;
        new array[5] = dusk/Dusk$Sky.BloodEclipse;
        new array[6] = dusk/Dusk$Sky.JadeTempest;
        new array[7] = dusk/Dusk$Sky.SakuraMoon;
        new array[8] = dusk/Dusk$Sky.OceanofStars;
        new array[9] = dusk/Dusk$Sky.GoldenHour;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=65
        new dusk/Dusk$Sky('WinterVeil', 0);
        dusk/Dusk$Sky.WinterVeil = new dusk/Dusk$Sky('WinterVeil', 0);
        new dusk/Dusk$Sky('Andromeda', 1);
        dusk/Dusk$Sky.Andromeda = new dusk/Dusk$Sky('Andromeda', 1);
        new dusk/Dusk$Sky('SolarParade', 2);
        dusk/Dusk$Sky.SolarParade = new dusk/Dusk$Sky('SolarParade', 2);
        new dusk/Dusk$Sky('AuroraFjord', 3);
        dusk/Dusk$Sky.AuroraFjord = new dusk/Dusk$Sky('AuroraFjord', 3);
        new dusk/Dusk$Sky('PeachSorbet', 4);
        dusk/Dusk$Sky.PeachSorbet = new dusk/Dusk$Sky('PeachSorbet', 4);
        new dusk/Dusk$Sky('BloodEclipse', 5);
        dusk/Dusk$Sky.BloodEclipse = new dusk/Dusk$Sky('BloodEclipse', 5);
        new dusk/Dusk$Sky('JadeTempest', 6);
        dusk/Dusk$Sky.JadeTempest = new dusk/Dusk$Sky('JadeTempest', 6);
        new dusk/Dusk$Sky('SakuraMoon', 7);
        dusk/Dusk$Sky.SakuraMoon = new dusk/Dusk$Sky('SakuraMoon', 7);
        new dusk/Dusk$Sky('OceanofStars', 8);
        dusk/Dusk$Sky.OceanofStars = new dusk/Dusk$Sky('OceanofStars', 8);
        new dusk/Dusk$Sky('GoldenHour', 9);
        dusk/Dusk$Sky.GoldenHour = new dusk/Dusk$Sky('GoldenHour', 9);
        dusk/Dusk$Sky.$VALUES = dusk/Dusk$Sky.$values();
        dusk/Dusk$Sky.TITLES = dusk/Panorama.labels();
        return;
    }
}
