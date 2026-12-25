// === dusk/air/Settling   (dusk/air/Settling.class)
final class Settling extends java/lang/Object {
    static final Settling$Spot[] recent;
    static class_638 world;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void set(class_638 class_638) {
            // stack=2 locals=1 len=9
        if (class_638 == dusk/air/Settling.world) goto L18;
        java/util/Arrays.fill(dusk/air/Settling.recent, null);
        dusk/air/Settling.world = class_638;
          L18:
        return;
    }
    
    static int slot(int int, int int2) {
            // stack=4 locals=2 len=10
        return int & 31 + 32 * int2 & 31;
    }
    
    static void placed(class_638 class_638, int int, int int2, int int3) {
            // stack=9 locals=9 len=73
        o4 = dusk/Atmosphere.WEATHER;
        if (o4.enabled() == 0) goto L37;
        if (o4.ground.enabled() == 0) goto L37;
        if (o4.mode.is('Snow') != 0) goto L38;
          L37:
        return;
          L38:
        dusk/air/Settling.set(class_638);
        new dusk/air/Settling$Spot(int, int2, int3, java/lang/System.nanoTime());
        dusk/air/Settling.recent[dusk/air/Settling.slot(int, int3)] = new dusk/air/Settling$Spot(int, int2, int3, java/lang/System.nanoTime());
        o5 = dusk/air/Powder.caps;
        i6 = o5.length;
        i7 = 0;
          L77:
        if (i7 >= i6) goto L152;
        o8 = o5[i7];
        if (o8 == null) goto L146;
        if (o8.x != int) goto L146;
        if (o8.z != int3) goto L146;
        if (Float.compare(o8.y, (float) int2) < 0) goto L146;
        if (Float.compare(o8.y, (float) int2 + 1) > 0) goto L146;
        o8.born = dusk/air/Powder.now;
          L146:
        i7 += 1;
        goto L77;
          L152:
        return;
    }
    
    static float age(float float, float float2) {
            // stack=6 locals=2 len=14
        return java/lang/Math.min(1.0f, java/lang/Math.max(0.0f, float - 0.550000011920929 * 0.054999999701976776 + 0.07500000298023224 * float2));
    }
    
    static ByteBuffer fill(ByteBuffer byteBuffer, int int, int int2, long long, float float) {
            // stack=4 locals=10 len=69
        byteBuffer.limit(4384).position(288);
        i6 = 0;
          L17:
        if (i6 >= 1024) goto L132;
        o7 = dusk/air/Settling.recent[i6];
        f8 = 1.0f;
        if (o7 == null) goto L119;
        f9 = dusk/air/Settling.age((float) long - o7.start * 9.999999717180685e-10, float);
        if (Float.compare(f9, 1.0f) < 0) goto L76;
        dusk/air/Settling.recent[i6] = null;
        goto L119;
          L76:
        if (java/lang/Math.abs(o7.x - int) >= 16) goto L119;
        if (java/lang/Math.abs(o7.z - int2) >= 16) goto L119;
        f8 = (float) o7.y * 2.0f + f9;
          L119:
        byteBuffer.putFloat(f8);
        i6 += 1;
        goto L17;
          L132:
        return byteBuffer.flip();
    }
    
    static ByteBuffer uniforms(ByteBuffer byteBuffer, class_243 class_243, class_638 class_638) {
            // stack=6 locals=3 len=17
        dusk/air/Settling.set(class_638);
        return dusk/air/Settling.fill(byteBuffer, (int) java/lang/Math.floor(class_243.field_1352), (int) java/lang/Math.floor(class_243.field_1350), java/lang/System.nanoTime(), dusk/Atmosphere.WEATHER.intensity.floatValue());
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=4
        /* new dusk/air/Settling$Spot[] */
        dusk/air/Settling.recent = new array;
        return;
    }
}
