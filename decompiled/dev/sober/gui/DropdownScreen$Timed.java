// === dev/sober/gui/DropdownScreen$Timed   (dev/sober/gui/DropdownScreen$Timed.class)
final class DropdownScreen$Timed extends java/lang/Object {
     float from;
     float target;
     long start;
     long duration;
     boolean eased;
    
     void <init>(float float) {
            // stack=4 locals=2 len=9
        super();
        float.target = float;
        this.from = this;
        return;
    }
    
     float at(long long) {
            // stack=5 locals=8 len=106
        l3 = long - this.start;
        // lcmp this.duration <=> 0L
        if (cmp <= 0) goto L171;
        // lcmp l3 <=> this.duration
        if (cmp >= 0) goto L171;
        f5 = (float) l3 / (float) this.duration;
        f6 = f5 - 1.0f;
        if (this.eased == 0) goto L85;
        if (Float.compare(this.target, this.from) <= 0) goto L85;
        f7 = 1.0f + 2.0f * f6 * f6 * f6 + 1.0f * f6 * f6;
        goto L153;
          L85:
        if (this.eased == 0) goto L138;
        if (Float.compare(f5, 0.5) >= 0) goto L114;
        goto L133;
          L114:
          L133:
        f7 = 1.0f - (float) java/lang/Math.pow((double) -2.0 * f5 + 2.0f, 3.0) / 2.0f;
        goto L153;
          L138:
        f7 = 1.0f - f6 * f6 * f6 * f6;
          L153:
        return this.from + this.target - this.from * f7;
          L171:
        return this.target;
    }
}
