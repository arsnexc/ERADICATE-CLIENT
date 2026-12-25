// === dev/sober/util/netherite/HiddenDebrisScanner$PaletteRead   (dev/sober/util/netherite/HiddenDebrisScanner$PaletteRead.class)
final class HiddenDebrisScanner$PaletteRead extends java/lang/Record {
    private final boolean paletteHasTarget;
    private final boolean targetUnused;
    
    private void <init>(boolean boolean, boolean boolean2) {
            // stack=2 locals=3 len=9
        super();
        this.paletteHasTarget = boolean;
        this.targetUnused = boolean2;
        return;
    }
    
     boolean hiddenTarget() {
            // stack=1 locals=1 len=10
        if (this.paletteHasTarget == 0) goto L18;
        if (this.targetUnused == 0) goto L18;
        goto L19;
          L18:
          L19:
        return 0;
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     boolean paletteHasTarget() {
            // stack=1 locals=1 len=3
        return this.paletteHasTarget;
    }
    
     boolean targetUnused() {
            // stack=1 locals=1 len=3
        return this.targetUnused;
    }
}
