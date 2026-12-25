// === dusk/Wave$Palette   (dusk/Wave$Palette.class)
final class Wave$Palette extends java/lang/Object {
    final int first;
    final int second;
    final int accent;
    
     void <init>(int int, int int2, int int3) {
            // stack=2 locals=4 len=12
        super();
        this.first = int;
        this.second = int2;
        this.accent = int3;
        return;
    }
    
     int first() {
            // stack=1 locals=1 len=3
        return this.first;
    }
    
     int second() {
            // stack=1 locals=1 len=3
        return this.second;
    }
    
     int accent() {
            // stack=1 locals=1 len=3
        return this.accent;
    }
    
    static Wave$Palette resolve(String s, int int) {
            // stack=8 locals=4 len=73
        o2 = s;
        i3 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o2.equals('Sober') == 0) goto L83;
        i3 = 0;
        goto L83;
        if (o2.equals('Dream') == 0) goto L83;
        i3 = 1;
        goto L83;
        if (o2.equals('Custom') == 0) goto L83;
        i3 = 2;
          L83:
        switch (i3) {
          // (switch bodies unparsed)
        }
          L112:
        new dusk/Wave$Palette(9854207, 12607999, 16740054);
        goto L209;
          L128:
        new dusk/Wave$Palette(16758499, 12890367, 10404095);
        goto L209;
          L144:
        new dusk/Wave$Palette(int & 16777215, dev/sober/render/Color.fromPacked(int).lerp(dev/sober/render/Color.WHITE, 0.35).packed() & 16777215, dev/sober/render/Color.fromPacked(int).lerp(dev/sober/render/Color.WHITE, 0.7).packed() & 16777215);
        goto L209;
          L196:
        new dusk/Wave$Palette(13481727, 11306751, 15442687);
          L209:
        return new dusk/Wave$Palette(13481727, 11306751, 15442687);
    }
}
