// === dusk/cord/ClientWidgets$Creamy   (dusk/cord/ClientWidgets$Creamy.class)
final class ClientWidgets$Creamy extends dusk/cord/ClientWidgets$Widget {
    final Setting volume;
    final Setting mouseVolume;
    final Setting keys;
    final Setting buttons;
    final /*syn*/ ClientWidgets this$0;
    
     void <init>(ClientWidgets clientWidgets) {
            // stack=9 locals=2 len=83
        this.this$0 = clientWidgets;
        super(clientWidgets, 'Input Sounds', 'Honey keys and mouse clicks. Creamy Keys takes priority for keyboard sounds.');
        this.group('Keyboard');
        new dev/sober/setting/EnumSetting('Key sound', 'Choose a key sound or Off', dusk/cord/ClientWidgets$ClickSound.Honey);
        this.keys = this.add(new dev/sober/setting/EnumSetting('Key sound', 'Choose a key sound or Off', dusk/cord/ClientWidgets$ClickSound.Honey));
        new dev/sober/setting/IntSetting('Key volume', 'Keyboard volume', 35, 0, 100);
        this.volume = this.add(new dev/sober/setting/IntSetting('Key volume', 'Keyboard volume', 35, 0, 100));
        this.group('Mouse');
        new dev/sober/setting/EnumSetting('Mouse sound', 'Left, right and middle clicks or Off', dusk/cord/ClientWidgets$ClickSound.Mouse);
        this.buttons = this.add(new dev/sober/setting/EnumSetting('Mouse sound', 'Left, right and middle clicks or Off', dusk/cord/ClientWidgets$ClickSound.Mouse));
        new dev/sober/setting/IntSetting('Mouse volume', 'Mouse volume', 35, 0, 100);
        this.mouseVolume = this.add(new dev/sober/setting/IntSetting('Mouse volume', 'Mouse volume', 35, 0, 100));
        this.volume.onChanged([lambda: accept(this)]);
        this.mouseVolume.onChanged([lambda: accept(this)]);
        this.keys.onChanged([lambda: accept(this)]);
        this.buttons.onChanged([lambda: accept(this)]);
        return;
    }
    
    private /*syn*/ void lambda$new$3(ClientWidgets$ClickSound clientWidgetsClickSound) {
            // stack=2 locals=2 len=15
        if (this.this$0.ready == 0) goto L34;
        this.this$0.save();
        clientWidgetsClickSound.play(((java/lang/Integer) this.mouseVolume.get()).intValue());
          L34:
        return;
    }
    
    private /*syn*/ void lambda$new$2(ClientWidgets$ClickSound clientWidgetsClickSound) {
            // stack=2 locals=2 len=15
        if (this.this$0.ready == 0) goto L34;
        this.this$0.save();
        clientWidgetsClickSound.play(((java/lang/Integer) this.volume.get()).intValue());
          L34:
        return;
    }
    
    private /*syn*/ void lambda$new$1(Integer integer) {
            // stack=1 locals=2 len=4
        this.this$0.save();
        return;
    }
    
    private /*syn*/ void lambda$new$0(Integer integer) {
            // stack=1 locals=2 len=4
        this.this$0.save();
        return;
    }
}
