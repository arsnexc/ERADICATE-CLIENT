// === dev/sober/gui/ScWidgets$Metrics   (dev/sober/gui/ScWidgets$Metrics.class)
final class ScWidgets$Metrics extends java/lang/Object {
    private static double lastX;
    private static double lastZ;
    private static double speed;
    private static long lastNanos;
    private static final Map FIELDS;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static double bps(class_746 class_746) {
            // stack=6 locals=15 len=69
        l1 = java/lang/System.nanoTime();
        d3 = class_746.method_23317();
        d5 = class_746.method_23321();
        if (java/lang/Double.isNaN(dev/sober/gui/ScWidgets$Metrics.lastX) == 0) goto L41;
        dev/sober/gui/ScWidgets$Metrics.lastX = d3;
        dev/sober/gui/ScWidgets$Metrics.lastZ = d5;
        dev/sober/gui/ScWidgets$Metrics.lastNanos = l1;
        return dev/sober/gui/ScWidgets$Metrics.speed;
          L41:
        d7 = (double) l1 - dev/sober/gui/ScWidgets$Metrics.lastNanos / 1000000000.0;
        if (Double.compare(d7, 0.05) < 0) goto L135;
        d9 = d3 - dev/sober/gui/ScWidgets$Metrics.lastX;
        d11 = d5 - dev/sober/gui/ScWidgets$Metrics.lastZ;
        d13 = java/lang/Math.sqrt(d9 * d9 + d11 * d11) / d7;
        if (Double.compare(d13, 200.0) >= 0) goto L122;
        dev/sober/gui/ScWidgets$Metrics.speed = dev/sober/gui/ScWidgets$Metrics.speed + d13 - dev/sober/gui/ScWidgets$Metrics.speed * 0.5;
          L122:
        dev/sober/gui/ScWidgets$Metrics.lastX = d3;
        dev/sober/gui/ScWidgets$Metrics.lastZ = d5;
        dev/sober/gui/ScWidgets$Metrics.lastNanos = l1;
          L135:
        return dev/sober/gui/ScWidgets$Metrics.speed;
    }
    
    static double tps() {
            // stack=4 locals=2 len=14
        d0 = dev/sober/gui/ScWidgets$Metrics.readStatic('dev.sober.gui.HudMetrics', 'tps');
        if (Double.compare(d0, 0.0) <= 0) goto L16;
        return d0;
          L16:
        return dev/sober/gui/ScWidgets$Metrics.readStatic('dusk.cord.ClientWidgets', 'tps');
    }
    
    private static double readStatic(String s, String s2) {
            // stack=4 locals=6 len=54
        o2 = [lambda: makeConcatWithConstants(s, s2)];
        o3 = ((java/lang/reflect/Field) dev/sober/gui/ScWidgets$Metrics.FIELDS.get(o2));
        if (o3 != null) goto L66;
        if (dev/sober/gui/ScWidgets$Metrics.FIELDS.containsKey(o2) == 0) goto L41;
        return -1.0;
          L41:
        o3 = java/lang/Class.forName(s).getDeclaredField(s2);
        o3.setAccessible(1);
        dev/sober/gui/ScWidgets$Metrics.FIELDS.put(o2, o3);
          L66:
        d4 = o3.getDouble(null);
        if (Double.compare(d4, 0.0) <= 0) goto L94;
        if (Double.compare(d4, 25.0) > 0) goto L94;
        goto L97;
          L94:
          L97:
        return -1.0;
        o3 = d4;
        dev/sober/gui/ScWidgets$Metrics.FIELDS.put(o2, null);
        return -1.0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=7
        dev/sober/gui/ScWidgets$Metrics.lastX = nan;
        new java/util/HashMap();
        dev/sober/gui/ScWidgets$Metrics.FIELDS = new java/util/HashMap();
        return;
    }
}
