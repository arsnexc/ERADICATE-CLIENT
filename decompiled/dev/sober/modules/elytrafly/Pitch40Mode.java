// === dev/sober/modules/elytrafly/Pitch40Mode   (dev/sober/modules/elytrafly/Pitch40Mode.class)
final class Pitch40Mode extends dev/sober/modules/elytrafly/ElytraFlightMode {
    private static final int MIN_START_ABOVE_LOWER;
    private boolean pitchingDown;
    private float pitch;
    
     void <init>(ElytraFly elytraFly) {
            // stack=2 locals=2 len=7
        super(elytraFly);
        this.pitchingDown = 1;
        return;
    }
    
     void onActivate() {
            // stack=4 locals=2 len=76
        o1 = this.mc.field_1724;
        if (Double.compare(o1.method_23318(), (double) this.elytraFly.pitch40upperBounds.get()) >= 0) goto L83;
        dev/sober/chat/ModuleChat.send(this.elytraFly, dev/sober/chat/ModuleChat.body().text('Pitch40 ').danger("can't start").text(', you must be above the upper bound (Y ').value(java/lang/Integer.valueOf(this.elytraFly.pitch40upperBounds.getInt())).text(')'));
        this.elytraFly.disableFromMode();
        goto L172;
          L83:
        if (Double.compare(o1.method_23318() - 40.0, (double) this.elytraFly.pitch40lowerBounds.get()) >= 0) goto L172;
        dev/sober/chat/ModuleChat.send(this.elytraFly, dev/sober/chat/ModuleChat.body().text('Pitch40 ').danger("can't start").text(', you must be at least ').value(java/lang/Integer.valueOf(40)).text(' blocks above the lower bound (Y ').value(java/lang/Integer.valueOf(this.elytraFly.pitch40lowerBounds.getInt())).text(')'));
        this.elytraFly.disableFromMode();
          L172:
        this.pitch = 37.720001220703125;
        return;
    }
    
    private float randPitch(float float, float float2) {
            // stack=8 locals=3 len=11
        return (float) (double) float + (double) float2 * java/lang/Math.random() - 0.5;
    }
    
     void onTick() {
            // stack=5 locals=2 len=88
        this.onTick();
        o1 = this.mc.field_1724;
        if (o1 == null) goto L179;
        if (this.pitchingDown == 0) goto L50;
        if (Double.compare(o1.method_23318(), (double) this.elytraFly.pitch40lowerBounds.get()) > 0) goto L50;
        this.pitchingDown = 0;
        goto L81;
          L50:
        if (this.pitchingDown != 0) goto L81;
        if (Double.compare(o1.method_23318(), (double) this.elytraFly.pitch40upperBounds.get()) < 0) goto L81;
        this.pitchingDown = 1;
          L81:
        if (this.pitchingDown != 0) goto L136;
        this.pitch = this.pitch - this.randPitch(this.elytraFly.pitch40rotationSpeedUp.get(), 1.0f);
        if (Float.compare(this.pitch, -54.77000045776367) >= 0) goto L171;
        this.pitch = -54.77000045776367;
        this.pitchingDown = 1;
        goto L171;
          L136:
        if (Float.compare(this.pitch, 37.720001220703125) >= 0) goto L171;
        this.pitch = this.pitch + this.randPitch(this.elytraFly.pitch40rotationSpeedDown.get(), 0.5);
          L171:
        o1.method_36457(this.pitch);
          L179:
        return;
    }
    
     void autoTakeoff() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void handleHorizontalSpeed(PlayerMoveEvent playerMoveEvent) {
            // stack=3 locals=2 len=9
        this.velX = playerMoveEvent.x;
        this.velZ = playerMoveEvent.z;
        return;
    }
    
     void handleVerticalSpeed(PlayerMoveEvent playerMoveEvent) {
            // stack=0 locals=2 len=1
        return;
    }
    
     void handleFallMultiplier() {
            // stack=0 locals=1 len=1
        return;
    }
    
     void handleAutopilot() {
            // stack=0 locals=1 len=1
        return;
    }
}
