// === dusk/Username   (dusk/Username.class)
final class Username extends dev/sober/setting/StringSetting {
    static final Username field;
    private static String saved;
    private static String status;
    static Module owner;
    private static int ticket;
    private static boolean pending;
    private static class_8685 skin;
    
    static int count(int int, int int2) {
            // stack=2 locals=2 len=7
        if (int2 != 5) goto L9;
        goto L10;
          L9:
          L10:
        return int;
    }
    
    private void <init>() {
            // stack=4 locals=1 len=6
        super('Minecraft username', 'Press Enter to look up a Java skin. Clear or choose a preset to reset.', '');
        return;
    }
    
     String display() {
            // stack=1 locals=1 len=17
        dusk/Username.resume();
        if (dusk/Username.status.isEmpty() != 0) goto L18;
        goto L43;
          L18:
        if (((java/lang/String) this.get()).isEmpty() == 0) goto L36;
        goto L43;
          L36:
          L43:
        return ((java/lang/String) this.get());
    }
    
    static void load(Properties properties) {
            // stack=3 locals=1 len=29
        dusk/Username.ticket = dusk/Username.ticket + 1;
        dusk/Username.skin = null;
        dusk/Username.status = '';
        dusk/Username.saved = properties.getProperty('skin.username', '');
        if (dusk/Username.valid(dusk/Username.saved) != 0) goto L42;
        dusk/Username.saved = '';
          L42:
        dusk/Username.field.value = dusk/Username.saved;
        if (dusk/Username.saved.isEmpty() != 0) goto L64;
        goto L65;
          L64:
          L65:
        dusk/Username.pending = 0;
        return;
    }
    
    static boolean valid(String s) {
            // stack=2 locals=1 len=4
        return s.matches('[A-Za-z0-9_]{1,16}');
    }
    
    static void save(Properties properties) {
            // stack=3 locals=1 len=6
        properties.setProperty('skin.username', dusk/Username.saved);
        return;
    }
    
    static void resume() {
            // stack=3 locals=0 len=9
        if (dusk/Username.pending == 0) goto L20;
        dusk/Username.pending = 0;
        dusk/Username.field.search(dusk/Username.saved, 0);
          L20:
        return;
    }
    
     void set(String s) {
            // stack=3 locals=2 len=5
        this.search(s, 1);
        return;
    }
    
    private void search(String s, boolean boolean) {
            // stack=4 locals=7 len=63
        dusk/Username.ticket = dusk/Username.ticket + 1;
        i3 = dusk/Username.ticket + 1;
        dusk/Username.pending = 0;
        this.value = s.trim();
        if (((java/lang/String) this.value).isEmpty() == 0) goto L52;
        dusk/Username.skin = null;
        dusk/Username.status = '';
        dusk/Username.saved = '';
        dusk/Dusk.save();
        return;
          L52:
        if (dusk/Username.valid(((java/lang/String) this.value)) != 0) goto L71;
        dusk/Username.status = 'Invalid username';
        return;
          L71:
        o4 = ((java/lang/String) this.value);
        dusk/Username.status = 'Searching...';
        o5 = net/minecraft/class_310.method_1551();
        o6 = o5.method_73361();
        java/util/concurrent/CompletableFuture.supplyAsync([lambda: get(o6, o4)]).thenComposeAsync([lambda: apply(o5)], o5).orTimeout(20, java/util/concurrent/TimeUnit.SECONDS).whenCompleteAsync([lambda: accept(i3, o4, boolean)], o5);
        return;
    }
    
    static void preset(int int) {
            // stack=2 locals=1 len=12
        if (int != 5) goto L28;
        if (((java/lang/String) dusk/Username.field.get()).isEmpty() != 0) goto L28;
        dusk/Username.field.set('');
          L28:
        return;
    }
    
    static boolean active(boolean boolean, int int) {
            // stack=2 locals=2 len=11
        if (boolean == 0) goto L19;
        if (int != 5) goto L15;
        if (dusk/Username.skin != null) goto L19;
          L15:
        goto L20;
          L19:
          L20:
        return 0;
    }
    
    static String title(String s, Module module) {
            // stack=2 locals=2 len=15
        if (module == null) goto L33;
        if ('Custom Skins'.equals(module.name) == 0) goto L33;
        if (dusk/Username.skin == null) goto L28;
        goto L34;
          L28:
        goto L34;
          L33:
          L34:
        return s;
    }
    
    static void equip(CallbackInfoReturnable callbackInfoReturnable) {
            // stack=8 locals=2 len=48
        if (dusk/Username.owner == null) goto L15;
        if (dusk/Username.owner.isActive() != 0) goto L16;
          L15:
        return;
          L16:
        dusk/Username.resume();
        if (dusk/Username.skin != null) goto L26;
        return;
          L26:
        o1 = ((net/minecraft/class_8685) callbackInfoReturnable.getReturnValue());
        if (o1.comp_1626() != dusk/Username.skin.comp_1626()) goto L61;
        if (o1.comp_1629() != dusk/Username.skin.comp_1629()) goto L61;
        return;
          L61:
        if (o1.comp_1630() == 0) goto L106;
        if (dusk/Username.skin.comp_1630() == 0) goto L106;
        goto L107;
          L106:
          L107:
        dusk/Username.skin.comp_1626() = new net/minecraft/class_8685(o1.comp_1627(), o1.comp_1628(), dusk/Username.skin.comp_1629(), 1, 0);
        net/minecraft/class_8685.setReturnValue(new net/minecraft/class_8685{});
        return;
    }
    
    static boolean draw(class_332 class_332, Module module, float float, float float2, float float3, float float4, float float5) {
            // stack=15 locals=19 len=405
        if (module == null) goto L16;
        if ('Custom Skins'.equals(module.name) != 0) goto L18;
          L16:
        return 0;
          L18:
        dusk/Username.resume();
        o7 = dusk/Username.skin;
        if (o7 != null) goto L68;
        o8 = net/minecraft/class_310.method_1551();
        if (o8.field_1724 == null) goto L55;
        goto L66;
          L55:
          L66:
        o7 = net/minecraft/class_1068.method_4648(o8.method_53462().id());
          L68:
        o8 = (int) java/lang/Math.min(float4 / 36.0, float3 / 20.0);
        if (o8 >= 1) goto L92;
        return 1;
          L92:
        i9 = java/lang/Math.round(float + float3 / 2.0f);
        i10 = java/lang/Math.round(float2 + float4 / 2.0f) - 16 * o8;
        i11 = java/lang/Math.clamp((long) java/lang/Math.round(float5 * 255.0), 0, 255);
        class_332.method_25294(java/lang/Math.round(float), java/lang/Math.round(float2), java/lang/Math.round(float + float3), java/lang/Math.round(float2 + float4), i11 * 4 / 5 << 24 | 1383469);
        if (o7.comp_1629() != net/minecraft/class_7920.field_41122) goto L191;
        goto L192;
          L191:
          L192:
        i12 = 4;
        /* new [I[] */
        new prim array[0] = -4;
        new prim array[1] = 0;
        new prim array[2] = 8;
        new prim array[3] = 8;
        new prim array[4] = 8;
        new prim array[5] = 8;
        new prim array[6] = 40;
        new prim array[7] = 8;
        0[8] = new prim array;
        new prim array[0] = -4;
        new prim array[1] = 8;
        new prim array[2] = 8;
        new prim array[3] = 12;
        new prim array[4] = 20;
        new prim array[5] = 20;
        new prim array[6] = 20;
        new prim array[7] = 36;
        1[8] = new prim array;
        new prim array[0] = -4 - i12;
        new prim array[1] = 8;
        new prim array[2] = i12;
        new prim array[3] = 12;
        new prim array[4] = 44;
        new prim array[5] = 20;
        new prim array[6] = 44;
        new prim array[7] = 36;
        2[8] = new prim array;
        new prim array[0] = 4;
        new prim array[1] = 8;
        new prim array[2] = i12;
        new prim array[3] = 12;
        new prim array[4] = 36;
        new prim array[5] = 52;
        new prim array[6] = 52;
        new prim array[7] = 52;
        3[8] = new prim array;
        new prim array[0] = -4;
        new prim array[1] = 20;
        new prim array[2] = 4;
        new prim array[3] = 12;
        new prim array[4] = 4;
        new prim array[5] = 20;
        new prim array[6] = 4;
        new prim array[7] = 36;
        4[8] = new prim array;
        new prim array[0] = 0;
        new prim array[1] = 20;
        new prim array[2] = 4;
        new prim array[3] = 12;
        new prim array[4] = 20;
        new prim array[5] = 52;
        new prim array[6] = 4;
        new prim array[7] = 52;
        5[8] = new prim array;
        o13 = new array;
        o14 = o13;
        i15 = o14.length;
        i16 = 0;
          L502:
        if (i16 >= i15) goto L624;
        o17 = o14[i16];
        i18 = 4;
          L519:
        if (i18 > 6) goto L618;
        class_332.method_25293(net/minecraft/class_10799.field_56883, o7.comp_1626().comp_3627(), i9 + o17[0] * o8, i10 + o17[1] * o8, (float) o17[i18], (float) o17[i18 + 1], o17[2] * o8, o17[3] * o8, o17[2], o17[3], 64, 64, i11 << 24 | 16777215);
        i18 += 2;
        goto L519;
          L618:
        i16 += 1;
        goto L502;
          L624:
        return 1;
    }
    
    /*syn*/ /*bridge*/ void set(Object object) {
            // stack=2 locals=2 len=5
        this.set(((java/lang/String) object));
        return;
    }
    
    private static /*syn*/ void lambda$search$2(int int, String s, boolean boolean, Optional optional, Throwable throwable) {
            // stack=2 locals=5 len=30
        if (dusk/Username.ticket == int) goto L8;
        return;
          L8:
        if (throwable == null) goto L20;
        dusk/Username.status = 'Lookup failed';
        return;
          L20:
        if (optional.isEmpty() == 0) goto L34;
        dusk/Username.status = 'No skin found';
        return;
          L34:
        dusk/Username.skin = ((net/minecraft/class_8685) optional.get());
        dusk/Username.saved = s;
        dusk/Username.status = '';
        if (boolean == 0) goto L64;
        dusk/Username.owner.setEnabled(1);
          L64:
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ CompletionStage lambda$search$1(class_310 class_310, GameProfile gameProfile) {
            // stack=2 locals=2 len=10
        if (gameProfile != null) goto L13;
        goto L21;
          L13:
          L21:
        return class_310.method_1582().method_52863(gameProfile);
    }
    
    private static /*syn*/ GameProfile lambda$search$0(class_7497 class_7497, String s) {
            // stack=3 locals=4 len=28
        o2 = class_7497.comp_839().findProfileByName(s);
        if (o2.isEmpty() == 0) goto L20;
        return null;
          L20:
        o3 = class_7497.comp_837().fetchProfile(((com/mojang/authlib/yggdrasil/response/NameAndId) o2.get()).id(), 1);
        if (o3 != null) goto L53;
        new java/lang/IllegalStateException();
        throw new java/lang/IllegalStateException();
          L53:
        return o3.profile();
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=9
        new dusk/Username();
        dusk/Username.field = new dusk/Username();
        dusk/Username.saved = '';
        dusk/Username.status = '';
        return;
    }
}
