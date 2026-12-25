// === dev/sober/gui/TypedText$Arrivals   (dev/sober/gui/TypedText$Arrivals.class)
final class TypedText$Arrivals extends java/lang/Object {
    private final Map since;
    private Set seen;
    private int fresh;
    
     void <init>() {
            // stack=3 locals=1 len=13
        super();
        new java/util/HashMap();
        this.since = new java/util/HashMap();
        new java/util/HashSet();
        this.seen = new java/util/HashSet();
        return;
    }
    
     void begin() {
            // stack=3 locals=1 len=9
        new java/util/HashSet();
        this.seen = new java/util/HashSet();
        this.fresh = 0;
        return;
    }
    
     float alpha(Object object) {
            // stack=6 locals=5 len=48
        this.seen.add(object);
        l2 = java/lang/System.nanoTime();
        o4 = ((java/lang/Long) this.since.get(object));
        if (o4 != null) goto L71;
        this.fresh.fresh = this.fresh + 1;
        o4 = java/lang/Long.valueOf(l2 + (long) this * 25000000);
        this.since.put(object, o4);
          L71:
        return dev/sober/gui/MenuKit.quint(java/lang/Math.max(0.0f, (float) l2 - o4.longValue() / 1000000000.0 / 0.2800000011920929));
    }
    
     void end() {
            // stack=2 locals=1 len=8
        this.since.keySet().retainAll(this.seen);
        return;
    }
    
     void reset() {
            // stack=1 locals=1 len=4
        this.since.clear();
        return;
    }
}
