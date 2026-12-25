// === dev/sober/gui/SettingsPane$Palette   (dev/sober/gui/SettingsPane$Palette.class)
final class SettingsPane$Palette extends java/lang/Record {
    private final boolean dark;
    private final int text;
    private final int muted;
    private final int faint;
    private final int soft;
    private final int softHover;
    private final int line;
    private final int lineHover;
    private final int track;
    private final int hover;
    private final int knob;
    private final int toggleOff;
    private final int toggleOn;
    private final boolean glow;
    private final int accent;
    
     void <init>(boolean boolean, int int, int int2, int int3, int int4, int int5, int int6, int int7, int int8, int int9, int int10, int int11, int int12, boolean boolean2, int int13) {
            // stack=2 locals=16 len=48
        super();
        this.dark = boolean;
        this.text = int;
        this.muted = int2;
        this.faint = int3;
        this.soft = int4;
        this.softHover = int5;
        this.line = int6;
        this.lineHover = int7;
        this.track = int8;
        this.hover = int9;
        this.knob = int10;
        this.toggleOff = int11;
        this.toggleOn = int12;
        this.glow = boolean2;
        this.accent = int13;
        return;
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
    
     boolean dark() {
            // stack=1 locals=1 len=3
        return this.dark;
    }
    
     int text() {
            // stack=1 locals=1 len=3
        return this.text;
    }
    
     int muted() {
            // stack=1 locals=1 len=3
        return this.muted;
    }
    
     int faint() {
            // stack=1 locals=1 len=3
        return this.faint;
    }
    
     int soft() {
            // stack=1 locals=1 len=3
        return this.soft;
    }
    
     int softHover() {
            // stack=1 locals=1 len=3
        return this.softHover;
    }
    
     int line() {
            // stack=1 locals=1 len=3
        return this.line;
    }
    
     int lineHover() {
            // stack=1 locals=1 len=3
        return this.lineHover;
    }
    
     int track() {
            // stack=1 locals=1 len=3
        return this.track;
    }
    
     int hover() {
            // stack=1 locals=1 len=3
        return this.hover;
    }
    
     int knob() {
            // stack=1 locals=1 len=3
        return this.knob;
    }
    
     int toggleOff() {
            // stack=1 locals=1 len=3
        return this.toggleOff;
    }
    
     int toggleOn() {
            // stack=1 locals=1 len=3
        return this.toggleOn;
    }
    
     boolean glow() {
            // stack=1 locals=1 len=3
        return this.glow;
    }
    
     int accent() {
            // stack=1 locals=1 len=3
        return this.accent;
    }
}
