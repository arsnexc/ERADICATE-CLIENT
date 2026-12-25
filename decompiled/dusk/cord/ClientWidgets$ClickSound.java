// === dusk/cord/ClientWidgets$ClickSound   (dusk/cord/ClientWidgets$ClickSound.class)
final enum class ClientWidgets$ClickSound extends java/lang/Enum {
    static final enum ClientWidgets$ClickSound Off;
    static final enum ClientWidgets$ClickSound Honey;
    static final enum ClientWidgets$ClickSound Original;
    static final enum ClientWidgets$ClickSound Creamy;
    static final enum ClientWidgets$ClickSound V3;
    static final enum ClientWidgets$ClickSound Typing;
    static final enum ClientWidgets$ClickSound Spacebar;
    static final enum ClientWidgets$ClickSound Mouse;
    private final class_3414 sound;
    private static final /*syn*/ ClientWidgets$ClickSound[] $VALUES;
    
    static ClientWidgets$ClickSound[] values() {
            // stack=1 locals=0 len=4
        return (([Ldusk/cord/ClientWidgets$ClickSound;) dusk/cord/ClientWidgets$ClickSound.$VALUES.clone());
    }
    
    static ClientWidgets$ClickSound valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dusk/cord/ClientWidgets$ClickSound) java/lang/Enum.valueOf(class dusk/cord/ClientWidgets$ClickSound, s));
    }
    
    private void <init>(String s, int int, String s2) {
            // stack=3 locals=4 len=16
        super(s, int);
        if (s2.isEmpty() == 0) goto L18;
        goto L27;
          L18:
          L27:
        null.sound = net/minecraft/class_3414.method_47908(net/minecraft/class_2960.method_60655('sobercord', s2));
        return;
    }
    
     void play(int int) {
            // stack=5 locals=2 len=18
        if (this.sound == null) goto L34;
        if (int <= 0) goto L34;
        net/minecraft/class_310.method_1551().method_1483().method_4873(net/minecraft/class_1109.method_4757(this.sound, 1.0f, (float) int / 100.0));
          L34:
        return;
    }
    
    private static /*syn*/ ClientWidgets$ClickSound[] $values() {
            // stack=4 locals=0 len=35
        /* new dusk/cord/ClientWidgets$ClickSound[] */
        new array[0] = dusk/cord/ClientWidgets$ClickSound.Off;
        new array[1] = dusk/cord/ClientWidgets$ClickSound.Honey;
        new array[2] = dusk/cord/ClientWidgets$ClickSound.Original;
        new array[3] = dusk/cord/ClientWidgets$ClickSound.Creamy;
        new array[4] = dusk/cord/ClientWidgets$ClickSound.V3;
        new array[5] = dusk/cord/ClientWidgets$ClickSound.Typing;
        new array[6] = dusk/cord/ClientWidgets$ClickSound.Spacebar;
        new array[7] = dusk/cord/ClientWidgets$ClickSound.Mouse;
        return new array;
    }
    
    static void <clinit>() {
            // stack=5 locals=0 len=59
        new dusk/cord/ClientWidgets$ClickSound('Off', 0, '');
        dusk/cord/ClientWidgets$ClickSound.Off = new dusk/cord/ClientWidgets$ClickSound('Off', 0, '');
        new dusk/cord/ClientWidgets$ClickSound('Honey', 1, 'honey');
        dusk/cord/ClientWidgets$ClickSound.Honey = new dusk/cord/ClientWidgets$ClickSound('Honey', 1, 'honey');
        new dusk/cord/ClientWidgets$ClickSound('Original', 2, 'creamy');
        dusk/cord/ClientWidgets$ClickSound.Original = new dusk/cord/ClientWidgets$ClickSound('Original', 2, 'creamy');
        new dusk/cord/ClientWidgets$ClickSound('Creamy', 3, 'soft');
        dusk/cord/ClientWidgets$ClickSound.Creamy = new dusk/cord/ClientWidgets$ClickSound('Creamy', 3, 'soft');
        new dusk/cord/ClientWidgets$ClickSound('V3', 4, 'v3');
        dusk/cord/ClientWidgets$ClickSound.V3 = new dusk/cord/ClientWidgets$ClickSound('V3', 4, 'v3');
        new dusk/cord/ClientWidgets$ClickSound('Typing', 5, 'typing');
        dusk/cord/ClientWidgets$ClickSound.Typing = new dusk/cord/ClientWidgets$ClickSound('Typing', 5, 'typing');
        new dusk/cord/ClientWidgets$ClickSound('Spacebar', 6, 'spacebar');
        dusk/cord/ClientWidgets$ClickSound.Spacebar = new dusk/cord/ClientWidgets$ClickSound('Spacebar', 6, 'spacebar');
        new dusk/cord/ClientWidgets$ClickSound('Mouse', 7, 'mouse');
        dusk/cord/ClientWidgets$ClickSound.Mouse = new dusk/cord/ClientWidgets$ClickSound('Mouse', 7, 'mouse');
        dusk/cord/ClientWidgets$ClickSound.$VALUES = dusk/cord/ClientWidgets$ClickSound.$values();
        return;
    }
}
