// === dusk/PlayerTools$Rank   (dusk/PlayerTools$Rank.class)
final enum class PlayerTools$Rank extends java/lang/Enum {
    static final enum PlayerTools$Rank Developer;
    static final enum PlayerTools$Rank Owner;
    static final enum PlayerTools$Rank Staff;
    static final enum PlayerTools$Rank Admin;
    static final enum PlayerTools$Rank Moderator;
    static final enum PlayerTools$Rank Helper;
    private static final /*syn*/ PlayerTools$Rank[] $VALUES;
    
    static PlayerTools$Rank[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/PlayerTools$Rank;) dusk/PlayerTools$Rank.$VALUES.clone());
    }
    
    static PlayerTools$Rank valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/PlayerTools$Rank) java/lang/Enum.valueOf(class dusk/PlayerTools$Rank, s));
    }
    
    private void <init>(String s, int int) {
            // stack=3 locals=3 len=5
        super(s, int);
        return;
    }
    
    private static /*syn*/ PlayerTools$Rank[] $values() {
            // stack=4 locals=0 len=27
        /* new dusk/PlayerTools$Rank[] */
        new array[0] = dusk/PlayerTools$Rank.Developer;
        new array[1] = dusk/PlayerTools$Rank.Owner;
        new array[2] = dusk/PlayerTools$Rank.Staff;
        new array[3] = dusk/PlayerTools$Rank.Admin;
        new array[4] = dusk/PlayerTools$Rank.Moderator;
        new array[5] = dusk/PlayerTools$Rank.Helper;
        return new array;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=39
        new dusk/PlayerTools$Rank('Developer', 0);
        dusk/PlayerTools$Rank.Developer = new dusk/PlayerTools$Rank('Developer', 0);
        new dusk/PlayerTools$Rank('Owner', 1);
        dusk/PlayerTools$Rank.Owner = new dusk/PlayerTools$Rank('Owner', 1);
        new dusk/PlayerTools$Rank('Staff', 2);
        dusk/PlayerTools$Rank.Staff = new dusk/PlayerTools$Rank('Staff', 2);
        new dusk/PlayerTools$Rank('Admin', 3);
        dusk/PlayerTools$Rank.Admin = new dusk/PlayerTools$Rank('Admin', 3);
        new dusk/PlayerTools$Rank('Moderator', 4);
        dusk/PlayerTools$Rank.Moderator = new dusk/PlayerTools$Rank('Moderator', 4);
        new dusk/PlayerTools$Rank('Helper', 5);
        dusk/PlayerTools$Rank.Helper = new dusk/PlayerTools$Rank('Helper', 5);
        dusk/PlayerTools$Rank.$VALUES = dusk/PlayerTools$Rank.$values();
        return;
    }
}
