// === dev/sober/modules/AutoLog   (dev/sober/modules/AutoLog.class)
 class AutoLog extends dev/sober/module/Module {
    private final Setting range;
    private final Setting health;
    private final Setting autoOff;
    
     void <init>() {
            // stack=10 locals=1 len=42
        super('Auto Log', 'Leaves the server when a player comes near you or your health gets low.', dev/sober/module/Category.DONUT);
        new dev/sober/modules/AutoLog$1(this, 'Range', 'Logs out when another player comes within this many blocks. 0 turns it off.', 32, 0, 128);
        this.range = this.add(new dev/sober/modules/AutoLog$1(this, 'Range', 'Logs out when another player comes within this many blocks. 0 turns it off.', 32, 0, 128));
        new dev/sober/modules/AutoLog$2(this, 'Health', 'Also logs out at or below this many hearts. 0 turns it off.', 0, 0, 20);
        this.health = this.add(new dev/sober/modules/AutoLog$2(this, 'Health', 'Also logs out at or below this many hearts. 0 turns it off.', 0, 0, 20));
        new dev/sober/setting/BoolSetting('Auto Off', 'Turns Auto Log off after it logged you out, so you can join again.', 1);
        this.autoOff = this.add(new dev/sober/setting/BoolSetting('Auto Off', 'Turns Auto Log off after it logged you out, so you can join again.', 1));
        return;
    }
    
     void onTick() {
            // stack=3 locals=3 len=94
        if (dev/sober/modules/AutoLog.mc.field_1724 == null) goto L236;
        if (dev/sober/modules/AutoLog.mc.field_1687 == null) goto L236;
        if (dev/sober/modules/AutoLog.mc.method_1562() == null) goto L236;
        if (dev/sober/modules/AutoLog.mc.method_1542() != 0) goto L236;
        if (dev/sober/modules/AutoLog.mc.field_1724.field_6012 < 40) goto L236;
        o1 = null;
        if (((java/lang/Integer) this.health.get()).intValue() <= 0) goto L130;
        if (Float.compare(dev/sober/modules/AutoLog.mc.field_1724.method_6032() + dev/sober/modules/AutoLog.mc.field_1724.method_6067(), (float) ((java/lang/Integer) this.health.get()).intValue() * 2.0f) > 0) goto L130;
        o1 = [lambda: makeConcatWithConstants(java/lang/Math.round(dev/sober/modules/AutoLog.mc.field_1724.method_6032() / 2.0f))];
        goto L181;
          L130:
        if (((java/lang/Integer) this.range.get()).intValue() <= 0) goto L181;
        o2 = this.nearest();
        if (o2 == null) goto L181;
        o1 = [lambda: makeConcatWithConstants(o2.method_7334().name(), java/lang/Math.round(o2.method_5739(dev/sober/modules/AutoLog.mc.field_1724)))];
          L181:
        if (o1 == null) goto L236;
        if (((java/lang/Boolean) this.autoOff.get()).booleanValue() == 0) goto L212;
        this.setEnabledSilently(0);
        dev/sober/SoberClient.CONFIG.save();
          L212:
        dev/sober/modules/AutoReconnect.skipNext();
        dev/sober/modules/AutoLog.mc.method_1562().method_48296().method_10747(net/minecraft/class_2561.method_43470([lambda: makeConcatWithConstants(o1)]));
          L236:
        return;
    }
    
    private class_1657 nearest() {
            // stack=4 locals=8 len=56
        o1 = null;
        d2 = (double) ((java/lang/Integer) this.range.get()).intValue() * ((java/lang/Integer) this.range.get()).intValue();
        o4 = dev/sober/modules/AutoLog.mc.field_1687.method_18456().iterator();
          L47:
        if (o4.hasNext() == 0) goto L134;
        o5 = ((net/minecraft/class_1657) o4.next());
        if (o5 == dev/sober/modules/AutoLog.mc.field_1724) goto L131;
        if (o5.method_7325() != 0) goto L131;
        if (dev/sober/modules/AutoLog.mc.method_1562().method_2871(o5.method_5667()) == null) goto L131;
        d6 = o5.method_5858(dev/sober/modules/AutoLog.mc.field_1724);
        if (Double.compare(d6, d2) > 0) goto L131;
        d2 = d6;
        o1 = o5;
          L131:
        goto L47;
          L134:
        return o1;
    }
    
     String getInfoString() {
            // stack=1 locals=1 len=14
        if (((java/lang/Integer) this.range.get()).intValue() <= 0) goto L34;
        goto L35;
          L34:
          L35:
        return null;
    }
}
