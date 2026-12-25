// === dev/sober/modules/AutoReconnect   (dev/sober/modules/AutoReconnect.class)
 class AutoReconnect extends dev/sober/module/Module {
    private static boolean skip;
    private final Setting delay;
    private final Setting attempts;
    private class_642 server;
    private class_419 waitingOn;
    private long reconnectAt;
    private int tries;
    
     void <init>() {
            // stack=10 locals=1 len=35
        super('Auto Reconnect', 'Joins the server again a few seconds after you were kicked or lost the connection.', dev/sober/module/Category.DONUT);
        new dev/sober/setting/IntSetting('Delay', 'Seconds to wait before joining again.', 5, 1, 60);
        this.delay = this.add(new dev/sober/setting/IntSetting('Delay', 'Seconds to wait before joining again.', 5, 1, 60));
        new dev/sober/modules/AutoReconnect$1(this, 'Attempts', 'How often it tries in a row before giving up. 0 tries forever.', 5, 0, 50);
        this.attempts = this.add(new dev/sober/modules/AutoReconnect$1(this, 'Attempts', 'How often it tries in a row before giving up. 0 tries forever.', 5, 0, 50));
        net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents.END_CLIENT_TICK.register([lambda: onEndTick(this)]);
        return;
    }
    
    static void skipNext() {
            // stack=1 locals=0 len=3
        dev/sober/modules/AutoReconnect.skip = 1;
        return;
    }
    
    private void tickAlways(class_310 class_310) {
            // stack=7 locals=5 len=149
        if (class_310.field_1687 == null) goto L60;
        o3 = class_310.method_1558();
        if (o3 == null) goto L28;
        if (class_310.method_1542() != 0) goto L28;
        this.server = o3;
          L28:
        if (class_310.field_1724 == null) goto L52;
        if (class_310.field_1724.field_6012 <= 100) goto L52;
        this.tries = 0;
          L52:
        this.waitingOn = null;
        goto L325;
          L60:
        o3 = class_310.field_1755;
        if ((o3 instanceof net/minecraft/class_419) == 0) goto L320;
        o2 = ((net/minecraft/class_419) o3);
        if (this.isActive() == 0) goto L325;
        if (this.server == null) goto L325;
        o3 = java/lang/System.currentTimeMillis();
        if (this.waitingOn == o2) goto L248;
        this.waitingOn = o2;
        if (dev/sober/modules/AutoReconnect.skip == 0) goto L128;
        dev/sober/modules/AutoReconnect.skip = 0;
        this.reconnectAt = -1;
        goto L317;
          L128:
        if (((java/lang/Integer) this.attempts.get()).intValue() <= 0) goto L191;
        if (this.tries < ((java/lang/Integer) this.attempts.get()).intValue()) goto L191;
        dev/sober/gui/Notifications.push('Auto Reconnect', [lambda: makeConcatWithConstants(this.tries)], dev/sober/gui/Notifications$Type.WARNING);
        this.reconnectAt = -1;
        goto L317;
          L191:
        this.reconnectAt = o3 + (long) ((java/lang/Integer) this.delay.get()).intValue() * 1000;
        dev/sober/gui/Notifications.push('Auto Reconnect', [lambda: makeConcatWithConstants(this.server.field_3761, java/lang/String.valueOf(this.delay.get()))], dev/sober/gui/Notifications$Type.INFO);
        goto L317;
          L248:
        // lcmp this.reconnectAt <=> 0L
        if (cmp < 0) goto L317;
        // lcmp o3 <=> this.reconnectAt
        if (cmp < 0) goto L317;
        this.reconnectAt = -1;
        this.tries = this.tries + 1;
        new net/minecraft/class_442();
        new net/minecraft/class_500(new net/minecraft/class_442());
        net/minecraft/class_412.method_36877(new net/minecraft/class_500(new net/minecraft/class_442()), class_310, net/minecraft/class_639.method_2950(this.server.field_3761), this.server, 0, null);
          L317:
        goto L325;
          L320:
        this.waitingOn = null;
          L325:
        return;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=6
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.delay.get()))];
    }
}
