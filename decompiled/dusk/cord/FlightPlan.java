// === dusk/cord/FlightPlan   (dusk/cord/FlightPlan.class)
final class FlightPlan extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static double wrap(double double) {
            // stack=8 locals=2 len=11
        return double - 360.0 * java/lang/Math.floor(double + 180.0 / 360.0);
    }
    
    static double cruise(double double, double double2) {
            // stack=6 locals=4 len=13
        return java/lang/Math.clamp(-2.0 - double * 1.55 + double2 * 13.0, -26.0, 17.0);
    }
    
    static double ease(double double, double double2, double double3) {
            // stack=10 locals=10 len=34
        d6 = java/lang/Math.clamp(double * 0.24, (-double3), double3);
        d8 = double2 + java/lang/Math.clamp(d6 - double2, (-double3) * 0.22, double3 * 0.22);
        return java/lang/Math.copySign(java/lang/Math.min(java/lang/Math.abs(double), java/lang/Math.max(0.0, d8 * java/lang/Math.signum(double))), double);
    }
    
    static boolean detourBoost(double double, long long, long long2) {
            // stack=4 locals=6 len=18
        if (Double.compare(double, 1.15) >= 0) goto L30;
        // lcmp long2 <=> 0L
        if (cmp == 0) goto L26;
        // lcmp long - long2 <=> 1000000000
        if (cmp < 0) goto L30;
          L26:
        goto L31;
          L30:
          L31:
        return 0;
    }
    
    static boolean needsRocket(double double, long long, long long2, double double2) {
            // stack=4 locals=8 len=16
        if (Double.compare(double, 0.9) >= 0) goto L28;
        // lcmp long <=> long2
        if (cmp < 0) goto L28;
        if (Double.compare(double2, 25.0) < 0) goto L28;
        goto L29;
          L28:
          L29:
        return 0;
    }
    
    static FlightPlan$Heading select(FlightPlan$Heading flightPlanHeading, FlightPlan$Heading flightPlanHeading2, double double, FlightPlan$Probe flightPlanProbe) {
            // stack=10 locals=25 len=225
        d5 = flightPlanProbe.clear(flightPlanHeading);
        if (Double.compare(d5, double) < 0) goto L19;
        return flightPlanHeading;
          L19:
        o7 = null;
        d8 = -inf;
        new prim array[0] = 0;
        new prim array[1] = 22;
        new prim array[2] = -22;
        new prim array[3] = 45;
        new prim array[4] = -45;
        new prim array[5] = 70;
        new prim array[6] = -70;
        new prim array[7] = 95;
        new prim array[8] = -95;
        new prim array[9] = 125;
        new prim array[10] = -125;
        o10 = new prim array;
        i11 = o10.length;
        i12 = 0;
          L100:
        if (i12 >= i11) goto L400;
        i13 = o10[i12];
        new prim array[0] = 0;
        new prim array[1] = -17;
        new prim array[2] = -34;
        new prim array[3] = 14;
        new prim array[4] = 28;
        o14 = new prim array;
        i15 = o14.length;
        i16 = 0;
          L151:
        if (i16 >= i15) goto L394;
        i17 = o14[i16];
        if (i13 != 0) goto L178;
        if (i17 != 0) goto L178;
        goto L388;
          L178:
        if (i17 != 0) goto L199;
        goto L202;
          L199:
          L202:
        d18 = (double) i17;
        new dusk/cord/FlightPlan$Heading(flightPlanHeading.yaw + (double) i13, d18);
        o20 = new dusk/cord/FlightPlan$Heading(flightPlanHeading.yaw + (double) i13, d18);
        d21 = flightPlanProbe.clear(o20);
        if (Double.compare(d21, java/lang/Math.min(6.0, double)) < 0) goto L388;
        if (Double.compare(d21, double) >= 0) goto L265;
        if (Double.compare(d21, d5) > 0) goto L265;
        goto L388;
          L265:
        if (Double.compare(d18, 0.0) <= 0) goto L308;
        goto L309;
          L308:
          L309:
        if (Double.compare(d21, double) < 0) goto L323;
        goto L324;
          L323:
          L324:
        d23 = 15 + (double) 0;
        if (flightPlanHeading2 == null) goto L372;
        d23 = d23 - 0.09 * java/lang/Math.abs(dusk/cord/FlightPlan.wrap(flightPlanHeading2.yaw - o20.yaw)) + 0.06 * java/lang/Math.abs(flightPlanHeading2.pitch - d18);
          L372:
        if (Double.compare(d23, d8) <= 0) goto L388;
        d8 = d23;
        o7 = o20;
          L388:
        i16 += 1;
        goto L151;
          L394:
        i12 += 1;
        goto L100;
          L400:
        return o7;
    }
}
