// === dev/sober/setting/KeySetting   (dev/sober/setting/KeySetting.class)
 class KeySetting extends dev/sober/setting/Setting {
    private final Supplier fallback;
    
     void <init>(String s, String s2, Supplier supplier) {
            // stack=4 locals=4 len=10
        super(s, s2, java/lang/Integer.valueOf(1));
        this.fallback = supplier;
        return;
    }
    
     void <init>(String s, String s2, int int) {
            // stack=4 locals=4 len=10
        super(s, s2, java/lang/Integer.valueOf(int));
        this.fallback = null;
        return;
    }
    
     boolean isPressed() {
            // stack=2 locals=3 len=39
        o1 = net/minecraft/class_310.method_1551();
        if (o1.field_1755 == null) goto L13;
        return 0;
          L13:
        if (((java/lang/Integer) this.value).intValue() < 0) goto L44;
        return net/minecraft/class_3675.method_15987(o1.method_22683(), ((java/lang/Integer) this.value).intValue());
          L44:
        if (this.fallback != null) goto L55;
        goto L67;
          L55:
          L67:
        o2 = ((net/minecraft/class_304) this.fallback.get());
        if (o2 == null) goto L83;
        if (o2.method_1434() == 0) goto L83;
        goto L84;
          L83:
          L84:
        return 0;
    }
    
     void bind(int int) {
            // stack=2 locals=2 len=9
        if (int >= 0) goto L9;
        goto L10;
          L9:
          L10:
        1.set(java/lang/Integer.valueOf(int));
        return;
    }
    
     String display() {
            // stack=2 locals=2 len=33
        if (((java/lang/Integer) this.value).intValue() < 0) goto L38;
        return net/minecraft/class_3675$class_307.field_1668.method_1447(((java/lang/Integer) this.value).intValue()).method_27445().getString();
          L38:
        if (this.fallback != null) goto L49;
        goto L61;
          L49:
          L61:
        o1 = ((net/minecraft/class_304) this.fallback.get());
        if (o1 != null) goto L71;
        goto L85;
          L71:
          L85:
        return [lambda: makeConcatWithConstants(o1.method_16007().getString())];
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=7
        new com/google/gson/JsonPrimitive(((java/lang/Number) this.value));
        return new com/google/gson/JsonPrimitive(((java/lang/Number) this.value));
    }
    
     void load(JsonElement jsonElement) {
            // stack=2 locals=2 len=14
        if (jsonElement.isJsonPrimitive() == 0) goto L29;
        if (jsonElement.getAsInt() >= 0) goto L19;
        goto L23;
          L19:
          L23:
        1.value = java/lang/Integer.valueOf(jsonElement.getAsInt());
          L29:
        return;
    }
}
