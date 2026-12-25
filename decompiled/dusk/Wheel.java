// === dusk/Wheel   (dusk/Wheel.class)
final class Wheel extends net/minecraft/class_437 {
    static final Dance[] choices;
    static final String[] labels;
     int hover;
    
     void <init>() {
            // stack=2 locals=1 len=8
        super(net/minecraft/class_2561.method_43470('Emotes'));
        this.hover = 1;
        return;
    }
    
    static void key(long long, int int, int int2) {
            // stack=0 locals=4 len=1
        return;
    }
    
     void pick() {
            // stack=2 locals=1 len=18
        if (this.hover < 0) goto L22;
        dusk/Wheel.choices[this.hover].setEnabled(1);
        goto L35;
          L22:
        if (dusk/Dance.live == null) goto L35;
        dusk/Dance.live.setEnabled(0);
          L35:
        this.method_25419();
        return;
    }
    
     boolean method_25421() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     boolean method_25402(class_11909 class_11909, boolean boolean) {
            // stack=7 locals=3 len=23
        this.hover = dusk/Wheel.slot(class_11909.comp_4798() - (double) this.field_22789 / 2, class_11909.comp_4799() - (double) this.field_22790 / 2);
        this.pick();
        return 1;
    }
    
    static int slot(double double, double double2) {
            // stack=6 locals=4 len=34
        if (Double.compare(double * double + double2 * double2, 576.0) >= 0) goto L16;
        return 1;
          L16:
        if (Double.compare(java/lang/Math.abs(double), java/lang/Math.abs(double2)) <= 0) goto L42;
        if (Double.compare(double, 0.0) <= 0) goto L38;
        goto L53;
          L38:
        goto L53;
          L42:
        if (Double.compare(double2, 0.0) <= 0) goto L52;
        goto L53;
          L52:
          L53:
        return 0;
    }
    
    static void box(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=10 locals=10 len=94
        i6 = int - int3 / 2;
        i7 = int2 - int4 / 2;
        i8 = 0;
          L18:
        if (i8 >= 5) goto L128;
        i9 = (int) java/lang/Math.round(5.0 - java/lang/Math.sqrt(25.0 - 4.5 - (double) i8 * 4.5 - (double) i8));
        class_332.method_25294(i6 + i9, i7 + i8, i6 + int3 - i9, i7 + i8 + 1, int5);
        class_332.method_25294(i6 + i9, i7 + int4 - i8 - 1, i6 + int3 - i9, i7 + int4 - i8, int5);
        i8 += 1;
        goto L18;
          L128:
        class_332.method_25294(i6, i7 + 5, i6 + int3, i7 + int4 - 5, int5);
        return;
    }
    
    static void limb(class_332 class_332, int int, int int2, int int3, int int4, int int5) {
            // stack=6 locals=9 len=39
        i6 = 0;
          L3:
        if (i6 > 8) goto L61;
        i7 = int + int3 * i6 / 8;
        i8 = int2 + int4 * i6 / 8;
        class_332.method_25294(i7 - 1, i8 - 1, i7 + 2, i8 + 2, int5);
        i6 += 1;
        goto L3;
          L61:
        return;
    }
    
     void method_25420(class_332 class_332, int int, int int2, float float) {
            // stack=0 locals=5 len=1
        return;
    }
    
     void method_25394(class_332 class_332, int int, int int2, float float) {
            // stack=6 locals=19 len=326
        i5 = this.field_22789 / 2;
        i6 = this.field_22790 / 2;
        this.hover = dusk/Wheel.slot((double) int - i5, (double) int2 - i6);
        i7 = java/lang/Math.min(100, i5 - 44);
        i8 = java/lang/Math.min(74, i6 - 31);
        class_332.method_25294(0, 0, this.field_22789, this.field_22790, 1644497174);
        d9 = (double) java/lang/System.nanoTime() * 1e-09;
        i11 = 0;
          L86:
        if (i11 >= 4) goto L538;
        if (i11 != 1) goto L105;
        goto L118;
          L105:
        if (i11 != 3) goto L117;
        goto L118;
          L117:
          L118:
        i12 = (-i7) + 0;
        if (i11 != 0) goto L134;
        goto L146;
          L134:
        if (i11 != 2) goto L145;
        goto L146;
          L145:
          L146:
        i13 = i8 + 0;
        if (this.hover != i11) goto L162;
        goto L163;
          L162:
          L163:
        i14 = 0;
        if (i14 == 0) goto L174;
        goto L193;
          L174:
        if (dusk/Wheel.choices[i11].isActive() == 0) goto L191;
        goto L193;
          L191:
          L193:
        i15 = -4400897;
        if (i14 == 0) goto L214;
        goto L216;
          L214:
          L216:
        dusk/Wheel.box(i12, i13, 88, 50, -6893569, -2141624191);
        if (i14 == 0) goto L238;
        goto L240;
          L238:
          L240:
        dusk/Wheel.box(i12, i13, 86, 48, -15569198, -266657230);
        i16 = (int) 6.0 * java/lang/Math.sin(d9 * (double) 6 + i11 + (double) i11);
        if (i11 != 1) goto L287;
        goto L288;
          L287:
          L288:
        i17 = java/lang/Math.abs(i16) - 3 + 0;
        if (i11 != 3) goto L304;
        goto L305;
          L304:
          L305:
        i18 = i16 + 0;
        class_332.method_25294(i18 - 3, i17 - 11, i18 + 3, i17 - 5, i15);
        class_332.method_25294(i18 - 2, i17 - 4, i18 + 2, i17 + 4, i15);
        if (i11 != 0) goto L372;
        goto L390;
          L372:
        if (i11 != 2) goto L386;
        goto L390;
          L386:
          L390:
        dusk/Wheel.limb(i17 - 3, -7, -7, -5 + i16, 4 + i16, i15);
        if (i11 != 2) goto L418;
        goto L422;
          L418:
          L422:
        dusk/Wheel.limb(i18, i17 - 3, 7, -6 - i16, 4 - i16, i15);
        if (i11 != 3) goto L447;
        goto L448;
          L447:
          L448:
        if (i11 != 0) goto L462;
        goto L464;
          L462:
          L464:
        dusk/Wheel.limb(i17 + 3, -5, i16 - 0, 6 + i16, 6, i15);
        if (i11 != 3) goto L488;
        goto L489;
          L488:
          L489:
        if (i11 != 0) goto L503;
        goto L505;
          L503:
          L505:
        dusk/Wheel.limb(i17 + 3, 5, i16 - 0, 6 - i16, 6, i15);
        class_332.method_25300(this.field_22793, dusk/Wheel.labels[i11], i12, i13 + 11, 1);
        i11 += 1;
        goto L86;
          L538:
        if (this.hover >= 0) goto L559;
        goto L561;
          L559:
          L561:
        dusk/Wheel.box(i5, i6, 60, 32, -13216126, -300408267);
        class_332.method_25300(this.field_22793, 'Emotes', i5, i6 - 10, 1);
        if (dusk/Dance.live != null) goto L598;
        goto L600;
          L598:
          L600:
        this.field_22793.method_25300('Cancel', 'Stop', i5, i6 + 2, -4400897);
        return;
    }
    
    static void <clinit>() {
            // stack=4 locals=0 len=39
        /* new dusk/Dance[] */
        new array[0] = dusk/Dance.kick;
        new array[1] = dusk/Dance.bounce;
        new array[2] = dusk/Dance.wave;
        new array[3] = dusk/Dance.slide;
        dusk/Wheel.choices = new array;
        /* new java/lang/String[] */
        new array[0] = 'L-Step';
        new array[1] = 'Billy Bounce';
        new array[2] = 'Sky Wave';
        new array[3] = 'Side Glide';
        dusk/Wheel.labels = new array;
        return;
    }
}
