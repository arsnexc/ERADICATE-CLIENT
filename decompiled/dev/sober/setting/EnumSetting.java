// === dev/sober/setting/EnumSetting   (dev/sober/setting/EnumSetting.class)
 class EnumSetting extends dev/sober/setting/Setting {
    private final Enum[] values;
    
     void <init>(String s, String s2, Enum enum) {
            // stack=4 locals=4 len=12
        super(s, s2, enum);
        this.values = (([Ljava/lang/Enum;) enum.getDeclaringClass().getEnumConstants());
        return;
    }
    
     void cycle(boolean boolean) {
            // stack=3 locals=3 len=33
        if (boolean == 0) goto L18;
        goto L19;
          L18:
          L19:
        i2 = 1 + 1;
        if (i2 >= 0) goto L33;
        i2 = this.values.length - 1;
          L33:
        if (i2 < this.values.length) goto L44;
        i2 = 0;
          L44:
        this.set(this.values[i2]);
        return;
    }
    
     String display() {
            // stack=1 locals=1 len=5
        return ((java/lang/Enum) this.value).toString();
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=8
        new com/google/gson/JsonPrimitive(((java/lang/Enum) this.value).name());
        return new com/google/gson/JsonPrimitive(((java/lang/Enum) this.value).name());
    }
    
     void load(JsonElement jsonElement) {
            // stack=2 locals=7 len=32
        if (jsonElement.isJsonPrimitive() == 0) goto L61;
        o2 = jsonElement.getAsString();
        o3 = this.values;
        i4 = o3.length;
        i5 = 0;
          L24:
        if (i5 >= i4) goto L61;
        o6 = o3[i5];
        if (o6.name().equals(o2) == 0) goto L55;
        this.value = o6;
          L55:
        i5 += 1;
        goto L24;
          L61:
        return;
    }
}
