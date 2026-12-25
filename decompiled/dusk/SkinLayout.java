// === dusk/SkinLayout   (dusk/SkinLayout.class)
final class SkinLayout extends java/lang/Object {
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static float trim(String s, float float, float float2, int int) {
            // stack=4 locals=4 len=25
        if ('Custom Skins'.equals(s) == 0) goto L15;
        if (Float.compare(float, 0.0f) > 0) goto L17;
          L15:
        return 0.0f;
          L17:
        return java/lang/Math.min(java/lang/Math.max(0.0f, float - 36.0), java/lang/Math.max(0.0f, float2 - (float) int + 2.0f));
    }
}
