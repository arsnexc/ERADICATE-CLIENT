// === dusk/festive/w   (dusk/festive/w.class)
final class w extends java/lang/Object {
     float leanX;
     float leanZ;
    private float speedX;
    private float speedZ;
    private float droop;
    private float droopSpeed;
     float bob;
    private float bobSpeed;
     float time;
    private long last;
    private boolean started;
    private i design;
    private float lastYaw;
    private float lastPitch;
    private double lastX;
    private double lastY;
    private double lastZ;
    private float velX;
    private float velY;
    private float velZ;
    private float turn;
    private float nod;
    
     void <init>() {
            // stack=2 locals=1 len=9
        super();
        this.droop = 1.0f;
        this.design = dusk/festive/i.SANTA;
        return;
    }
    
     boolean update(class_10055 class_10055, boolean boolean, i i) {
            // stack=7 locals=37 len=594
        l4 = java/lang/System.nanoTime();
        f6 = (float) l4 - this.last / 1000000000.0;
        if (this.started == 0) goto L43;
        if (Float.compare(f6, 0.0007999999797903001) >= 0) goto L43;
        if (i != this.design) goto L43;
        return 0;
          L43:
        this.last = l4;
        f7 = class_10055.field_53446 + class_10055.field_53447;
        f8 = class_10055.field_53448;
        d9 = class_10055.field_53325 - this.lastX;
        d11 = class_10055.field_53326 - this.lastY;
        d13 = class_10055.field_53327 - this.lastZ;
        if (Double.compare(d9 * d9 + d11 * d11 + d13 * d13, 16.0) <= 0) goto L127;
        goto L128;
          L127:
          L128:
        i15 = 0;
        if (this.started == 0) goto L158;
        if (i != this.design) goto L158;
        if (Float.compare(f6, 0.5) > 0) goto L158;
        if (i15 == 0) goto L281;
          L158:
        this.started = 1;
        this.design = i;
        0.0f.nod = 0.0f;
        this.turn = this;
        this.velZ = this;
        this.velY = this;
        this.velX = this;
        this.lastX = class_10055.field_53325;
        this.lastY = class_10055.field_53326;
        this.lastZ = class_10055.field_53327;
        this.lastYaw = f7;
        this.lastPitch = f8;
        this.droop = 1.0f;
        0.0f.bobSpeed = 0.0f;
        this.bob = this;
        this.speedZ = this;
        this.speedX = this;
        this.droopSpeed = this;
        this.leanX = this.restX(f8);
        this.leanZ = this.restZ(f8);
        return 1;
          L281:
        f6 = java/lang/Math.min(f6, 0.05000000074505806);
        this.time = this.time + f6;
        f16 = 1.0f - (float) java/lang/Math.exp((double) (-f6) * 18.0);
        this.velX = this.velX + (float) d9 / (double) f6 - this.velX * f16;
        this.velY = this.velY + (float) d11 / (double) f6 - this.velY * f16;
        this.velZ = this.velZ + (float) d13 / (double) f6 - this.velZ * f16;
        this.turn = this.turn + (float) java/lang/Math.toRadians((double) net/minecraft/class_3532.method_15393(f7 - this.lastYaw)) / f6 - this.turn * f16;
        this.nod = this.nod + (float) java/lang/Math.toRadians((double) f8 - this.lastPitch) / f6 - this.nod * f16;
        this.lastX = class_10055.field_53325;
        this.lastY = class_10055.field_53326;
        this.lastZ = class_10055.field_53327;
        this.lastYaw = f7;
        this.lastPitch = f8;
        f17 = dusk/festive/w.clamp(this.velX, 12.0);
        f18 = dusk/festive/w.clamp(this.velY, 30.0);
        f19 = dusk/festive/w.clamp(this.velZ, 12.0);
        f20 = dusk/festive/w.clamp(this.turn, 14.0);
        f21 = dusk/festive/w.clamp(this.nod, 10.0);
        d22 = java/lang/Math.toRadians((double) f7);
        f24 = (float) (-java/lang/Math.sin(d22)) * (double) f17 + java/lang/Math.cos(d22) * (double) f19;
        f25 = (float) (-java/lang/Math.cos(d22)) * (double) f17 - java/lang/Math.sin(d22) * (double) f19;
        i26 = i.cone();
        if (i26 == 0) goto L615;
        goto L629;
          L615:
        if (i != dusk/festive/i.BEANIE) goto L627;
        goto L629;
          L627:
          L629:
        f27 = 0.18000000715255737;
        if (boolean == 0) goto L655;
        goto L656;
          L655:
          L656:
        f28 = 1.0f;
        f29 = this.restX(f8) * this.droop;
        f30 = this.restZ(f8) * this.droop;
        if (boolean == 0) goto L727;
        f30 = f30 + f24 * 0.10999999940395355 + f21 * 0.09000000357627869 * f27;
        f29 = f29 + (-f25) * 0.10999999940395355 + f20 * 0.15000000596046448 * f27;
          L727:
        f29 = java/lang/Math.max(-2.0, java/lang/Math.min(2.0f, f29));
        f30 = java/lang/Math.max(-1.600000023841858, java/lang/Math.min(2.4000000953674316, f30));
        if (boolean == 0) goto L776;
        goto L777;
          L776:
          L777:
        f31 = 0.0f;
        if (boolean != 0) goto L807;
        this.leanX = f29;
        this.leanZ = f30;
        this.droop = 1.0f;
        this.bob = 0.0f;
        return 1;
          L807:
        if (i26 == 0) goto L817;
        goto L831;
          L817:
        if (i != dusk/festive/i.BEANIE) goto L829;
        goto L831;
          L829:
          L831:
        f32 = 150.0;
        if (i26 == 0) goto L843;
        goto L857;
          L843:
        if (i != dusk/festive/i.BEANIE) goto L855;
        goto L857;
          L855:
          L857:
        f33 = 9.0;
        i34 = java/lang/Math.max(1, (int) java/lang/Math.ceil((double) f6 * 120.0));
        f35 = f6 / (float) i34;
        i36 = 0;
          L886:
        if (i36 >= i34) goto L1083;
        this.speedX = this.speedX + f32 * f29 - this.leanX - f33 * this.speedX * f35;
        this.speedZ = this.speedZ + f32 * f30 - this.leanZ - f33 * this.speedZ * f35;
        this.leanX = this.leanX + this.speedX * f35;
        this.leanZ = this.leanZ + this.speedZ * f35;
        this.droopSpeed = this.droopSpeed + 60.0 * f28 - this.droop - 6.0 * this.droopSpeed * f35;
        this.droop = this.droop + this.droopSpeed * f35;
        this.bobSpeed = this.bobSpeed + 110.0 * f31 - this.bob - 7.0 * this.bobSpeed * f35;
        this.bob = this.bob + this.bobSpeed * f35;
        i36 += 1;
        goto L886;
          L1083:
        return 1;
    }
    
    private float restX(float float) {
            // stack=2 locals=2 len=14
        switch (dusk/festive/w$b.$SwitchMap$dev$sober$christmas$HatDesign[this.design.ordinal()]) {
          // (switch bodies unparsed)
        }
          L36:
        goto L52;
          L41:
        goto L52;
          L46:
        goto L52;
          L51:
          L52:
        return 0.0f;
    }
    
    private float restZ(float float) {
            // stack=3 locals=3 len=39
        f2 = (-(float) java/lang/Math.sin(java/lang/Math.toRadians((double) float)));
        switch (dusk/festive/w$b.$SwitchMap$dev$sober$christmas$HatDesign[this.design.ordinal()]) {
          // (switch bodies unparsed)
        }
          L52:
        goto L93;
          L62:
        goto L93;
          L72:
        goto L93;
          L82:
        goto L93;
          L89:
          L93:
        return f2 * 0.05999999865889549;
    }
    
     void kick(float float, float float2, float float3) {
            // stack=4 locals=4 len=27
        this.speedX = this.speedX + float;
        this.speedZ = this.speedZ + float2;
        this.droopSpeed = this.droopSpeed + float3;
        this.bobSpeed = this.bobSpeed + float3 * 9.0;
        return;
    }
    
    private static float clamp(float float, float float2) {
            // stack=3 locals=2 len=7
        return java/lang/Math.max((-float2), java/lang/Math.min(float2, float));
    }
}
