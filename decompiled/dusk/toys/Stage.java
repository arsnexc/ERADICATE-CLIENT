// === dusk/toys/Stage   (dusk/toys/Stage.class)
final class Stage extends java/lang/Object {
    private final class_4587$class_4665 pose;
    private final class_4588 out;
    private final int tint;
    private static final float TAU;
    
    private void <init>(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, int int) {
            // stack=2 locals=4 len=12
        super();
        this.pose = class_4587class_4665;
        this.out = class_4588;
        this.tint = int;
        return;
    }
    
    private static int blend(int int, int int2, float float) {
            // stack=4 locals=5 len=36
        i3 = 0;
        i4 = 0;
          L5:
        if (i4 > 16) goto L52;
        i3 = i3 | java/lang/Math.round((float) int >> i4 & 255 * 1.0f - float + (float) int2 >> i4 & 255 * float) << i4;
        i4 += 8;
        goto L5;
          L52:
        return i3;
    }
    
    private void point(float float, float float2, float float3, int int) {
            // stack=7 locals=5 len=37
        this.out.method_56824(this.pose, float2 * (float) java/lang/Math.cos((double) float), float3, float2 * (float) java/lang/Math.sin((double) float)).method_39415(-16777216 | int).method_22913(0.5, 0.5).method_22922(net/minecraft/class_4608.field_21444).method_60803(15728880).method_60831(this.pose, 0.0f, 1.0f, 0.0f);
        return;
    }
    
    private void band(float float, float float2, float float3, float float4, int int, int int2, float float5, float float6, int int3) {
            // stack=5 locals=13 len=54
        i10 = 0;
          L3:
        if (i10 >= int3) goto L90;
        f11 = float5 + float6 * (float) i10 / (float) int3;
        f12 = float5 + float6 * (float) i10 + 1 / (float) int3;
        this.point(f11, float, float2, int);
        this.point(f12, float, float2, int);
        this.point(f12, float3, float4, int2);
        this.point(f11, float3, float4, int2);
        i10 += 1;
        goto L3;
          L90:
        return;
    }
    
    private void ring(float float, float float2, int int, int int2) {
            // stack=10 locals=5 len=12
        this.band(float, 0.0f, float2, 0.0f, int, int2, 0.0f, 6.2831854820251465, 96);
        return;
    }
    
    static void draw(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, int int, float float, float float2, float float3) {
            // stack=5 locals=6 len=11
        new dusk/toys/Stage(class_4587class_4665, class_4588, int);
        new dusk/toys/Stage(class_4587class_4665, class_4588, int).draw(float, float2, float3);
        return;
    }
    
    private void draw(float float, float float2, float float3) {
            // stack=10 locals=11 len=177
        i4 = 16449535;
        i5 = 1698559;
        i6 = 6321557;
        i7 = dusk/toys/Stage.blend(3579840, i4, float * 0.8999999761581421);
        f8 = 0.2800000011920929 * float3;
        this.ring(0.0f, f8, i7, dusk/toys/Stage.blend(i7, i4, 0.3799999952316284));
        this.ring(f8, 0.5899999737739563 * float3, dusk/toys/Stage.blend(i7, i4, 0.3799999952316284), i4);
        this.ring(0.5899999737739563 * float3, 1.1399999856948853, i4, 14548991);
        this.ring(1.1399999856948853, 1.2400000095367432, 14548991, i5);
        this.ring(1.2400000095367432, 1.2799999713897705, i5, 1994650);
        this.band(1.2799999713897705, 0.0f, 1.3600000143051147, 0.05999999865889549, 2307408, i6, 0.0f, 6.2831854820251465, 96);
        this.band(1.3600000143051147, 0.05999999865889549, 1.4199999570846558, 0.06499999761581421, 16777215, i5, 0.0f, 6.2831854820251465, 96);
        this.band(1.4199999570846558, 0.06499999761581421, 1.6799999475479126, 0.05000000074505806, 3688809, 1582649, 0.0f, 6.2831854820251465, 96);
        this.band(1.6799999475479126, 0.05000000074505806, 1.7100000381469727, 0.0f, i6, 1648185, 0.0f, 6.2831854820251465, 96);
        this.band(1.7100000381469727, 0.0f, 1.6799999475479126, -0.1899999976158142, 3428197, 1056053, 0.0f, 6.2831854820251465, 96);
        this.band(1.6799999475479126, -0.1899999976158142, 1.5499999523162842, -0.2199999988079071, i5, i6, 0.0f, 6.2831854820251465, 96);
        i9 = 0;
          L234:
        if (i9 >= 20) goto L331;
        f10 = (float) i9 * 6.2831854820251465 / 20.0;
        this.band(1.4600000381469727, 0.07000000029802322, 1.659999966621399, 0.05999999865889549, 8623788, 4347249, f10, 0.2849999964237213, 5);
        this.band(1.4900000095367432, 0.07999999821186066, 1.5299999713897705, 0.07999999821186066, 1652308, 1452354, f10 + 0.03999999910593033, 0.03999999910593033, 1);
        if (i9 % 2 != 0) goto L325;
        this.band(1.7000000476837158, -0.03999999910593033, 1.7100000381469727, -0.10999999940395355, i4, i5, f10, 0.17000000178813934, 4);
          L325:
        i9 += 1;
        goto L234;
          L331:
        return;
    }
    
    static void glow(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, float float) {
            // stack=8 locals=8 len=87
        i3 = 0;
          L2:
        if (i3 >= 24) goto L134;
        f4 = (float) i3 / 12.0 - 1.0f;
        f5 = f4 + 0.08333300054073334;
        i6 = (int) (double) 1.0f - f4 * f4 * 125.0 + 18.0 * java/lang/Math.sin((double) float * 3.0 + (float) i3);
        i7 = (int) (double) 1.0f - f5 * f5 * 125.0 + 18.0 * java/lang/Math.sin((double) float * 3.0 + (float) i3 + 1.0f);
        dusk/toys/Stage.ray(class_4587class_4665, class_4588, f4, 0.0f, i6);
        dusk/toys/Stage.ray(class_4587class_4665, class_4588, f5, 0.0f, i7);
        dusk/toys/Stage.ray(class_4587class_4665, class_4588, f5, 1.5499999523162842, 0);
        dusk/toys/Stage.ray(class_4587class_4665, class_4588, f4, 1.5499999523162842, 0);
        i3 += 1;
        goto L2;
          L134:
        return;
    }
    
    private static void ray(class_4587$class_4665 class_4587class_4665, class_4588 class_4588, float float, float float2, int int) {
            // stack=6 locals=5 len=31
        class_4588.method_56824(class_4587class_4665, float * 1.159999966621399 - float2 * 0.15000000596046448, float2, 0.2800000011920929).method_1336(14, 222, 255, int).method_22913(0.5, 0.5).method_22922(net/minecraft/class_4608.field_21444).method_60803(15728880).method_60831(class_4587class_4665, 0.0f, 1.0f, 0.0f);
        return;
    }
}
