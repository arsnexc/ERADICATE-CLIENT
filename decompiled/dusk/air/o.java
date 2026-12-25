// === dusk/air/o   (dusk/air/o.class)
final class o extends java/lang/Object {
    private static final class_3414 RAIN;
    private static final class_3414 SNOW;
    private static final class_3414 FIRE;
    private static final class_3414 WIND;
    private static final class_3414 THUNDER;
    private static final List retiring;
    private static final List oneShots;
    private static final List pending;
    private static class_638 level;
    private static o$r bed;
    private static o$r wind;
    private static String playingMode;
    private static long ticks;
    private static int generation;
    private static float exposure;
    private static boolean active;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    private static class_3414 event(String s) {
            // stack=1 locals=1 len=5
        return net/minecraft/class_3414.method_47908(dusk/Atmosphere.id([lambda: makeConcatWithConstants(s)]));
    }
    
    static void tick(class_310 class_310) {
            // stack=8 locals=13 len=257
        if (dusk/air/o.allowed(class_310) != 0) goto L11;
        dusk/air/o.stop();
        return;
          L11:
        if (dusk/air/o.level == class_310.field_1687) goto L38;
        dusk/air/o.stop();
        dusk/air/o.level = class_310.field_1687;
        dusk/air/o.exposure = dusk/air/o.exposure(class_310);
          L38:
        dusk/air/o.active = 1;
        dusk/air/o.ticks = dusk/air/o.ticks + 1L;
        o1 = ((java/lang/String) dusk/Atmosphere.WEATHER.mode.get());
        if (o1.equals(dusk/air/o.playingMode) != 0) goto L97;
        if (dusk/air/o.bed == null) goto L85;
        dusk/air/o.retire(dusk/air/o.bed);
          L85:
        dusk/air/o.bed = null;
        dusk/air/o.playingMode = o1;
        dusk/air/o.cancelThunder(class_310);
          L97:
        // lcmp dusk/air/o.ticks % 5 <=> 1L
        if (cmp != 0) goto L127;
        dusk/air/o.exposure = dusk/air/o.exposure + dusk/air/o.exposure(class_310) - dusk/air/o.exposure * 0.30000001192092896;
          L127:
        f2 = dusk/Atmosphere.WEATHER.volume.floatValue() * dusk/air/o.exposure;
        f3 = java/lang/Math.clamp(dusk/Atmosphere.WEATHER.intensity.floatValue(), 0.10000000149011612, 2.0f);
        f4 = java/lang/Math.clamp(dusk/Atmosphere.WEATHER.wind.floatValue(), 0.0f, 2.0f);
        if (o1.equals('Rain') == 0) goto L198;
        if (dusk/Atmosphere.WEATHER.storm.enabled() == 0) goto L198;
        goto L199;
          L198:
          L199:
        i5 = 0;
        o7 = o1;
        i8 = 1;
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        if (o7.equals('Snow') == 0) goto L269;
        i8 = 0;
        goto L269;
        if (o7.equals('Fire') == 0) goto L269;
        i8 = 1;
          L269:
        // ! lookupswitch: AttributeError: 'dict' object has no attribute 'value'
        goto L311;
        goto L311;
          L308:
          L311:
        o6 = dusk/air/o.RAIN;
        dusk/air/o.bed = dusk/air/o.ensure(class_310, dusk/air/o.bed, o6);
        if (o1.equals('Snow') == 0) goto L339;
        goto L355;
          L339:
        if (o1.equals('Fire') == 0) goto L353;
        goto L355;
          L353:
          L355:
        o7 = 0.8500000238418579;
        dusk/air/o.bed.target(f2 * o7 * 0.3499999940395355 + 0.4000000059604645 * f3, 1.0f);
        if (i5 == 0) goto L395;
        goto L396;
          L395:
          L396:
        i8 = 0.04500000178813934 + f4 * 0.10000000149011612 * 0.17000000178813934 + 0.0f;
        dusk/air/o.wind = dusk/air/o.ensure(class_310, dusk/air/o.wind, dusk/air/o.WIND);
        dusk/air/o.wind.target(i8, 0.8999999761581421 + f4 * 0.05000000074505806);
        dusk/air/o.clean(class_310, dusk/air/o.retiring);
        dusk/air/o.clean(class_310, dusk/air/o.oneShots);
        if (i5 != 0) goto L455;
        dusk/air/o.cancelThunder(class_310);
        goto L616;
          L455:
        i9 = dusk/air/o.pending.size() - 1;
          L467:
        if (i9 < 0) goto L616;
        o10 = ((dusk/air/o$m) dusk/air/o.pending.get(i9));
        // lcmp dusk/air/o.ticks <=> o10.due
        if (cmp >= 0) goto L502;
        goto L610;
          L502:
        dusk/air/o.pending.remove(i9);
        if (dusk/air/o.oneShots.size() < 4) goto L528;
        goto L610;
          L528:
        f11 = (float) 1.0 / 1.0 + o10.distance / 180.0;
        new dusk/air/o$r(dusk/air/o.THUNDER, 0, dusk/Atmosphere.WEATHER.volume.floatValue() * f11 * 0.4000000059604645 + 0.6000000238418579 * dusk/air/o.exposure, 0.8999999761581421 + (float) java/lang/Math.random() * 0.12999999523162842);
        o12 = new dusk/air/o$r(dusk/air/o.THUNDER, 0, dusk/Atmosphere.WEATHER.volume.floatValue() * f11 * 0.4000000059604645 + 0.6000000238418579 * dusk/air/o.exposure, 0.8999999761581421 + (float) java/lang/Math.random() * 0.12999999523162842);
        dusk/air/o.oneShots.add(o12);
        class_310.method_1483().method_4873(o12);
          L610:
        i9 += 255;
        goto L467;
          L616:
        return;
    }
    
    static void thunder(double double) {
            // stack=7 locals=5 len=55
        o2 = net/minecraft/class_310.method_1551();
        if (dusk/air/o.active == 0) goto L73;
        if (dusk/air/o.level != o2.field_1687) goto L73;
        if (dusk/air/o.allowed(o2) == 0) goto L73;
        if (dusk/Atmosphere.WEATHER.storm.enabled() == 0) goto L73;
        if (dusk/Atmosphere.WEATHER.mode.is('Rain') == 0) goto L73;
        if (java/lang/Double.isFinite(double) == 0) goto L73;
        if (dusk/air/o.pending.size() < 6) goto L74;
          L73:
        return;
          L74:
        double = java/lang/Math.max(0.0, double);
        l3 = (long) java/lang/Math.clamp((long) java/lang/Math.ceil(double / 343.0 * 20.0), 1, 80);
        new dusk/air/o$m(dusk/air/o.ticks + l3, double);
        dusk/air/o.pending.add(new dusk/air/o$m(dusk/air/o.ticks + l3, double));
        return;
    }
    
    static void stop() {
            // stack=2 locals=3 len=83
        if (dusk/air/o.active != 0) goto L58;
        if (dusk/air/o.level != null) goto L58;
        if (dusk/air/o.bed != null) goto L58;
        if (dusk/air/o.wind != null) goto L58;
        if (dusk/air/o.retiring.isEmpty() == 0) goto L58;
        if (dusk/air/o.oneShots.isEmpty() == 0) goto L58;
        if (dusk/air/o.pending.isEmpty() == 0) goto L58;
        return;
          L58:
        o0 = net/minecraft/class_310.method_1551();
        dusk/air/o.active = 0;
        dusk/air/o.generation = dusk/air/o.generation + 1;
        if (dusk/air/o.bed == null) goto L87;
        dusk/air/o.bed.finish(o0);
          L87:
        if (dusk/air/o.wind == null) goto L100;
        dusk/air/o.wind.finish(o0);
          L100:
        o1 = dusk/air/o.retiring.iterator();
          L109:
        if (o1.hasNext() == 0) goto L136;
        o2 = ((dusk/air/o$r) o1.next());
        o2.finish(o0);
        goto L109;
          L136:
        o1 = dusk/air/o.oneShots.iterator();
          L145:
        if (o1.hasNext() == 0) goto L172;
        o2 = ((dusk/air/o$r) o1.next());
        o2.finish(o0);
        goto L145;
          L172:
        dusk/air/o.retiring.clear();
        dusk/air/o.oneShots.clear();
        dusk/air/o.pending.clear();
        dusk/air/o.wind = null;
        dusk/air/o.bed = null;
        dusk/air/o.level = null;
        dusk/air/o.playingMode = '';
        dusk/air/o.ticks = 0L;
        dusk/air/o.exposure = 1.0f;
        return;
    }
    
    static int ownedVoices() {
            // stack=3 locals=0 len=32
        if (dusk/air/o.bed == null) goto L19;
        if (dusk/air/o.bed.method_4793() != 0) goto L19;
        goto L20;
          L19:
          L20:
        if (dusk/air/o.wind == null) goto L39;
        if (dusk/air/o.wind.method_4793() != 0) goto L39;
        goto L40;
          L39:
          L40:
        return 1 + 0 + (int) dusk/air/o.retiring.stream().filter([lambda: test()]).count() + (int) dusk/air/o.oneShots.stream().filter([lambda: test()]).count();
    }
    
    static int pendingThunder() {
            // stack=1 locals=0 len=3
        return dusk/air/o.pending.size();
    }
    
    private static boolean allowed(class_310 class_310) {
            // stack=1 locals=1 len=2
        return 0;
    }
    
    private static float exposure(class_310 class_310) {
            // stack=8 locals=6 len=46
        if (class_310.field_1724.method_5869() == 0) goto L14;
        return 0.03500000014901161;
          L14:
        i1 = class_310.field_1724.method_31477();
        i2 = class_310.field_1724.method_31479();
        i3 = class_310.field_1687.method_8624(net/minecraft/class_2902$class_2903.field_13197, i1, i2);
        d4 = (double) i3 - class_310.field_1724.method_23320();
        if (Double.compare(d4, 0.0) > 0) goto L64;
        return 1.0f;
          L64:
        return (float) 0.28 * java/lang/Math.clamp(1.0 - d4 / 20.0, 0.0, 1.0);
    }
    
    private static void cancelThunder(class_310 class_310) {
            // stack=2 locals=3 len=19
        dusk/air/o.pending.clear();
        o1 = dusk/air/o.oneShots.iterator();
          L17:
        if (o1.hasNext() == 0) goto L44;
        o2 = ((dusk/air/o$r) o1.next());
        o2.finish(class_310);
        goto L17;
          L44:
        dusk/air/o.oneShots.clear();
        return;
    }
    
    private static o$r ensure(class_310 class_310, o$r or, class_3414 class_3414) {
            // stack=6 locals=4 len=39
        if (or == null) goto L39;
        if (or.method_4793() != 0) goto L39;
        // lcmp dusk/air/o.ticks - or.createdAt <=> 40
        if (cmp < 0) goto L37;
        if (class_310.method_1483().method_4877(or) == 0) goto L39;
          L37:
        return or;
          L39:
        if (or == null) goto L48;
        or.finish(class_310);
          L48:
        new dusk/air/o$r(class_3414, 1, 0.0f, 1.0f);
        o3 = new dusk/air/o$r(class_3414, 1, 0.0f, 1.0f);
        class_310.method_1483().method_4873(o3);
        return o3;
    }
    
    private static void retire(o$r or) {
            // stack=3 locals=1 len=12
        or.retiring = 1;
        or.target(0.0f, 1.0f);
        dusk/air/o.retiring.add(or);
        return;
    }
    
    private static void clean(class_310 class_310, List list) {
            // stack=2 locals=2 len=6
        list.removeIf([lambda: test(class_310)]);
        return;
    }
    
    private static /*syn*/ boolean lambda$clean$2(class_310 class_310, o$r or) {
            // stack=4 locals=2 len=22
        if (or.method_4793() != 0) goto L35;
        // lcmp dusk/air/o.ticks - or.createdAt <=> 40
        if (cmp < 0) goto L33;
        if (class_310.method_1483().method_4877(or) == 0) goto L35;
          L33:
        return 0;
          L35:
        or.finish(class_310);
        return 1;
    }
    
    private static /*syn*/ boolean lambda$ownedVoices$1(o$r or) {
            // stack=1 locals=1 len=7
        if (or.method_4793() != 0) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
    private static /*syn*/ boolean lambda$ownedVoices$0(o$r or) {
            // stack=1 locals=1 len=7
        if (or.method_4793() != 0) goto L11;
        goto L12;
          L11:
          L12:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=32
        dusk/air/o.RAIN = dusk/air/o.event('rain');
        dusk/air/o.SNOW = dusk/air/o.event('snow');
        dusk/air/o.FIRE = dusk/air/o.event('rain');
        dusk/air/o.WIND = dusk/air/o.event('wind');
        dusk/air/o.THUNDER = dusk/air/o.event('thunder');
        new java/util/ArrayList();
        dusk/air/o.retiring = new java/util/ArrayList();
        new java/util/ArrayList();
        dusk/air/o.oneShots = new java/util/ArrayList();
        new java/util/ArrayList();
        dusk/air/o.pending = new java/util/ArrayList();
        dusk/air/o.playingMode = '';
        dusk/air/o.exposure = 1.0f;
        return;
    }
}
