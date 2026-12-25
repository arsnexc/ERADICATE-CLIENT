// === dusk/cord/BlockDodge   (dusk/cord/BlockDodge.class)
final class BlockDodge extends java/lang/Object {
    private FlightPlan$Heading last;
    private int timer;
    private boolean blocked;
    private int climbTicks;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
     void reset() {
            // stack=2 locals=1 len=13
        this.climbTicks = 0;
        this.last = null;
        this.timer = 0;
        this.blocked = 0;
        return;
    }
    
     boolean diverting() {
            // stack=1 locals=1 len=10
        if (this.blocked != 0) goto L14;
        if (this.last == null) goto L18;
          L14:
        goto L19;
          L18:
          L19:
        return 0;
    }
    
     boolean waterAhead(class_310 class_310, FlightPlan$Heading flightPlanHeading) {
            // stack=6 locals=8 len=55
        o3 = class_310.field_1724;
        o4 = o3.method_18798();
        o5 = net/minecraft/class_243.method_1030((float) flightPlanHeading.pitch(), (float) flightPlanHeading.yaw());
        d6 = java/lang/Math.clamp(o4.method_1033() * 21.0, 18.0, 54.0);
        if (this.wet(class_310, o4.method_1029(), d6) != 0) goto L73;
        if (this.wet(class_310, o5, d6) == 0) goto L82;
          L73:
        this.climbTicks = 10;
        goto L99;
          L82:
        if (this.climbTicks <= 0) goto L99;
        this.climbTicks = this.climbTicks - 1;
          L99:
        if (this.climbTicks <= 0) goto L110;
        goto L111;
          L110:
          L111:
        return 0;
    }
    
    private boolean wet(class_310 class_310, class_243 class_243, double double) {
            // stack=7 locals=9 len=48
        o5 = class_310.field_1724.method_5829().method_1009(0.45, 0.1, 0.45).method_1012(0.0, -4.0, 0.0);
        o6 = class_243.method_1021(2.0);
        i7 = 0;
          L41:
        if (Double.compare((double) i7, double) >= 0) goto L100;
        o8 = o5.method_18804(o6);
        if (this.loaded(class_310, o8) != 0) goto L71;
        goto L100;
          L71:
        if (class_310.field_1687.method_22345(o8) == 0) goto L85;
        return 1;
          L85:
        o5 = o5.method_997(o6);
        i7 += 2;
        goto L41;
          L100:
        return 0;
    }
    
    private boolean loaded(class_310 class_310, class_238 class_238) {
            // stack=6 locals=3 len=20
        return class_310.field_1687.method_33597((int) java/lang/Math.floor(class_238.field_1323), (int) java/lang/Math.floor(class_238.field_1321), (int) java/lang/Math.floor(class_238.field_1320), (int) java/lang/Math.floor(class_238.field_1324));
    }
    
     boolean clearForBoost(class_310 class_310, boolean boolean) {
            // stack=6 locals=9 len=89
        o3 = class_310.field_1724;
        o4 = o3.method_18798();
        o5 = o3.method_5720();
        new dusk/cord/FlightPlan$Heading((double) o3.method_36454(), (double) o3.method_36455());
        o6 = new dusk/cord/FlightPlan$Heading((double) o3.method_36454(), (double) o3.method_36455());
        if (this.blocked == 0) goto L45;
        return 0;
          L45:
        if (this.last == null) goto L89;
        o7 = net/minecraft/class_243.method_1030((float) this.last.pitch(), (float) this.last.yaw());
        if (Double.compare(o5.method_1026(o7), 0.94) >= 0) goto L89;
        return 0;
          L89:
        o7 = 36.0;
        if (this.wet(class_310, o5, o7) != 0) goto L140;
        if (Double.compare(this.scan(class_310, o6, o4, o7), o7) < 0) goto L140;
        if (Double.compare(this.scan(class_310, o6, o5, o7), o7) >= 0) goto L142;
          L140:
        return 0;
          L142:
        if (Double.compare(o4.method_1027(), 0.01) < 0) goto L170;
        if (this.wet(class_310, o4.method_1029(), 10.0) != 0) goto L174;
          L170:
        goto L175;
          L174:
          L175:
        return 0;
    }
    
     FlightPlan$Heading choose(class_310 class_310, FlightPlan$Heading flightPlanHeading, double double) {
            // stack=9 locals=11 len=121
        this.timer.timer = this.timer - 1;
        if (this <= 0) goto L59;
        if (this.last == null) goto L59;
        if (this.climbTicks != 0) goto L59;
        if (Double.compare(this.scan(class_310, this.last, class_310.field_1724.method_18798(), 24.0), 24.0) < 0) goto L59;
        return this.last;
          L59:
        o5 = class_310.field_1724;
        o6 = o5.method_18798();
        d7 = java/lang/Math.min(double, java/lang/Math.clamp(o6.method_1033() * 32.0, 36.0, 88.0));
        o9 = dusk/cord/FlightPlan.select(flightPlanHeading, this.last, d7, [lambda: clear(this, class_310, o6, d7)]);
        if (o9 != null) goto L173;
        if (this.climbTicks <= 0) goto L173;
        new dusk/cord/FlightPlan$Heading((double) o5.method_36454(), -38.0);
        o10 = new dusk/cord/FlightPlan$Heading((double) o5.method_36454(), -38.0);
        if (Double.compare(this.scan(class_310, o10, net/minecraft/class_243.field_1353, 8.0), 8.0) < 0) goto L173;
        o9 = o10;
          L173:
        if (o9 != null) goto L222;
        if (this.blocked == 0) goto L196;
        if (o5.field_6012 % 30 != 0) goto L210;
          L196:
        class_310.field_1705.method_1758(net/minecraft/class_2561.method_43470('Block Dodge: no clear route - steer manually'), 0);
          L210:
        this.blocked = 1;
        this.last = null;
        return null;
          L222:
        this.blocked = 0;
        if (o9.equals(flightPlanHeading) == 0) goto L241;
        goto L243;
          L241:
          L243:
        null.last = o9;
        this.timer = 2;
        return o9;
    }
    
    private double scan(class_310 class_310, FlightPlan$Heading flightPlanHeading, class_243 class_243, double double) {
            // stack=8 locals=18 len=101
        o6 = class_310.field_1687;
        o7 = class_310.field_1724;
        o8 = o7.method_5829().method_1009(0.35, 0.12, 0.35);
        o9 = net/minecraft/class_243.method_1030((float) flightPlanHeading.pitch(), (float) flightPlanHeading.yaw());
        o10 = class_243.method_1029();
        d11 = java/lang/Math.clamp(class_243.method_1033() * 6.0, 2.0, 24.0);
        d13 = 0.0;
          L74:
        if (Double.compare(d13, double) >= 0) goto L215;
        o15 = o10.method_35590(o9, java/lang/Math.min(1.0, d13 + 1.0 / d11)).method_1029();
        if (Double.compare(o15.method_1027(), 0.5) >= 0) goto L120;
        return d13;
          L120:
        o16 = o15.method_1021(java/lang/Math.min(2.0, double - d13));
        o17 = o8.method_18804(o16);
        if (this.loaded(class_310, o17) == 0) goto L192;
        if (o6.method_22345(o17) != 0) goto L192;
        if (o6.method_8621().method_11966(o17) == 0) goto L192;
        if (o6.method_52569(o7, o17) != 0) goto L195;
          L192:
        return d13;
          L195:
        o8 = o8.method_997(o16);
        d13 = d13 + 2.0;
        goto L74;
          L215:
        return double;
    }
    
    private /*syn*/ double lambda$choose$0(class_310 class_310, class_243 class_243, double double, FlightPlan$Heading flightPlanHeading) {
            // stack=6 locals=6 len=17
        if (this.climbTicks <= 0) goto L21;
        if (Double.compare(flightPlanHeading.pitch(), 0.0) <= 0) goto L21;
        goto L30;
          L21:
          L30:
        return this.scan(class_310, flightPlanHeading, class_243, double);
    }
}
