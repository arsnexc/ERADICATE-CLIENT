// === dev/sober/util/TracerEngine   (dev/sober/util/TracerEngine.class)
final class TracerEngine extends java/lang/Object {
    private static final float WIDTH;
    private static boolean active;
    private static class_243 cameraPos;
    private static class_243 origin;
    private static FoglessLines lines;
    private static final Matrix4f viewProjection;
    private static final Matrix4f mobileInverse;
    private static final Vector4f mobileCentre;
    private static final Vector4f mobileEye;
    private static final Vector3f mobileForward;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void beginFrame(Matrix4fc matrix4fc, Matrix4fc matrix4fc2) {
            // stack=7 locals=12 len=178
        dev/sober/util/TracerEngine.active = 0;
        dev/sober/util/TracerEngine.lines = null;
        o2 = net/minecraft/class_310.method_1551();
        if (o2.field_1724 == null) goto L382;
        if (o2.field_1687 == null) goto L382;
        if (o2.field_1755 == null) goto L43;
        if ((o2.field_1755 instanceof net/minecraft/class_408) == 0) goto L382;
          L43:
        o3 = o2.field_1773.method_19418();
        if (o3 == null) goto L382;
        if (o3.method_19332() == 0) goto L382;
        dev/sober/util/TracerEngine.viewProjection.set(matrix4fc2).mul(matrix4fc);
        i4 = dev/sober/util/MobilePerformance.active();
        if (i4 == 0) goto L93;
        goto L100;
          L93:
        new org/joml/Matrix4f();
          L100:
        o5 = dev/sober/util/TracerEngine.mobileInverse.invert(new org/joml/Matrix4f());
        if (i4 == 0) goto L125;
        goto L136;
          L125:
        new org/joml/Vector4f(0.0f, 0.0f, 0.0f, 1.0f);
          L136:
        o6 = dev/sober/util/TracerEngine.mobileCentre.set(0.0f, 0.0f, 0.0f, 1.0f).transform(new org/joml/Vector4f(0.0f, 0.0f, 0.0f, 1.0f));
        if (i4 == 0) goto L162;
        goto L174;
          L162:
        new org/joml/Vector4f(0.0f, 0.0f, -1.0, 0.0f);
          L174:
        o7 = dev/sober/util/TracerEngine.mobileEye.set(0.0f, 0.0f, -1.0, 0.0f).transform(new org/joml/Vector4f(0.0f, 0.0f, -1.0, 0.0f));
        dev/sober/util/TracerEngine.cameraPos = o3.method_71156();
        dev/sober/util/TracerEngine.origin = dev/sober/util/TracerEngine.cameraPos.method_1031((double) o6.x / o6.w, (double) o6.y / o6.w, (double) o6.z / o6.w);
        o8 = dev/sober/util/TracerEngine.cameraPos.method_1031((double) o7.x / o7.w, (double) o7.y / o7.w, (double) o7.z / o7.w);
        if (i4 == 0) goto L286;
        goto L293;
          L286:
        new org/joml/Vector3f();
          L293:
        o9 = new org/joml/Vector3f().set((float) dev/sober/util/TracerEngine.origin.field_1352 - o8.field_1352, (float) dev/sober/util/TracerEngine.origin.field_1351 - o8.field_1351, (float) dev/sober/util/TracerEngine.origin.field_1350 - o8.field_1350).normalize();
        d10 = 2.0 / (double) matrix4fc2.m11() * (float) java/lang/Math.max(1, o2.method_22683().method_4506());
        dev/sober/util/TracerEngine.lines = dev/sober/util/FoglessLines.forView(o8, o9, d10);
        dev/sober/util/TracerEngine.active = 1;
          L382:
        return;
    }
    
    static void draw(class_243 class_243, int int) {
            // stack=5 locals=2 len=9
        if (dev/sober/util/TracerEngine.active == 0) goto L19;
        dev/sober/util/TracerEngine.lines.line(dev/sober/util/TracerEngine.origin, class_243, int, 1.5);
          L19:
        return;
    }
    
    static void draw(double double, double double2, double double3, int int) {
            // stack=15 locals=7 len=30
        if (dev/sober/util/TracerEngine.active == 0) goto L71;
        if (dev/sober/util/MobilePerformance.active() == 0) goto L47;
        dev/sober/util/TracerEngine.lines.line(dev/sober/util/TracerEngine.origin.field_1352, dev/sober/util/TracerEngine.origin.field_1351, dev/sober/util/TracerEngine.origin.field_1350, double, double2, double3, int, 1.5);
        goto L71;
          L47:
        new net/minecraft/class_243(double, double2, double3);
        dev/sober/util/TracerEngine.lines.line(dev/sober/util/TracerEngine.origin, new net/minecraft/class_243(double, double2, double3), int, 1.5);
          L71:
        return;
    }
    
    static void stem(class_243 class_243, double double, int int) {
            // stack=15 locals=4 len=34
        if (dev/sober/util/TracerEngine.active == 0) goto L67;
        if (dev/sober/util/MobilePerformance.active() == 0) goto L50;
        dev/sober/util/TracerEngine.lines.line(class_243.field_1352, class_243.field_1351, class_243.field_1350, class_243.field_1352, class_243.field_1351 + double, class_243.field_1350, int, 1.5);
        goto L67;
          L50:
        dev/sober/util/TracerEngine.lines.line(class_243, class_243.method_1031(0.0, double, 0.0), int, 1.5);
          L67:
        return;
    }
    
    static Vector4f clip(class_243 class_243) {
            // stack=9 locals=1 len=29
        if (dev/sober/util/TracerEngine.active != 0) goto L10;
        goto L60;
          L10:
        new org/joml/Vector4f((float) class_243.field_1352 - dev/sober/util/TracerEngine.cameraPos.field_1352, (float) class_243.field_1351 - dev/sober/util/TracerEngine.cameraPos.field_1351, (float) class_243.field_1350 - dev/sober/util/TracerEngine.cameraPos.field_1350, 1.0f);
          L60:
        return dev/sober/util/TracerEngine.viewProjection.transform(new org/joml/Vector4f((float) class_243.field_1352 - dev/sober/util/TracerEngine.cameraPos.field_1352, (float) class_243.field_1351 - dev/sober/util/TracerEngine.cameraPos.field_1351, (float) class_243.field_1350 - dev/sober/util/TracerEngine.cameraPos.field_1350, 1.0f));
    }
    
    static Vector4f clip(class_243 class_243, Vector4f vector4f) {
            // stack=8 locals=2 len=28
        if (dev/sober/util/TracerEngine.active != 0) goto L10;
        goto L57;
          L10:
          L57:
        return dev/sober/util/TracerEngine.viewProjection.transform(vector4f.set((float) class_243.field_1352 - dev/sober/util/TracerEngine.cameraPos.field_1352, (float) class_243.field_1351 - dev/sober/util/TracerEngine.cameraPos.field_1351, (float) class_243.field_1350 - dev/sober/util/TracerEngine.cameraPos.field_1350, 1.0f));
    }
    
    static boolean isInFront(class_4184 class_4184, class_243 class_243) {
            // stack=6 locals=4 len=79
        if (dev/sober/util/MobilePerformance.active() == 0) goto L82;
        o2 = class_4184.method_71156();
        o3 = class_4184.method_19335();
        if (Double.compare(class_243.field_1352 - o2.field_1352 * (double) o3.x() + class_243.field_1351 - o2.field_1351 * (double) o3.y() + class_243.field_1350 - o2.field_1350 * (double) o3.z(), 0.05) <= 0) goto L80;
        goto L81;
          L80:
          L81:
        return 0;
          L82:
        o2 = class_243.method_1020(class_4184.method_71156());
        o3 = class_4184.method_19335();
        if (Double.compare(o2.field_1352 * (double) o3.x() + o2.field_1351 * (double) o3.y() + o2.field_1350 * (double) o3.z(), 0.05) <= 0) goto L145;
        goto L146;
          L145:
          L146:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=25
        dev/sober/util/TracerEngine.cameraPos = net/minecraft/class_243.field_1353;
        dev/sober/util/TracerEngine.origin = net/minecraft/class_243.field_1353;
        new org/joml/Matrix4f();
        dev/sober/util/TracerEngine.viewProjection = new org/joml/Matrix4f();
        new org/joml/Matrix4f();
        dev/sober/util/TracerEngine.mobileInverse = new org/joml/Matrix4f();
        new org/joml/Vector4f();
        dev/sober/util/TracerEngine.mobileCentre = new org/joml/Vector4f();
        new org/joml/Vector4f();
        dev/sober/util/TracerEngine.mobileEye = new org/joml/Vector4f();
        new org/joml/Vector3f();
        dev/sober/util/TracerEngine.mobileForward = new org/joml/Vector3f();
        return;
    }
}
