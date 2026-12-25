// === dev/sober/setting/BoolSetting   (dev/sober/setting/BoolSetting.class)
 class BoolSetting extends dev/sober/setting/Setting {
    
     void <init>(String s, String s2, boolean boolean) {
            // stack=4 locals=4 len=7
        super(s, s2, java/lang/Boolean.valueOf(boolean));
        return;
    }
    
     void toggle() {
            // stack=2 locals=1 len=12
        if (((java/lang/Boolean) this.value).booleanValue() != 0) goto L18;
        goto L19;
          L18:
          L19:
        1.set(java/lang/Boolean.valueOf(0));
        return;
    }
    
     String display() {
            // stack=1 locals=1 len=9
        if (((java/lang/Boolean) this.value).booleanValue() == 0) goto L18;
        goto L20;
          L18:
          L20:
        return 'Off';
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=7
        new com/google/gson/JsonPrimitive(((java/lang/Boolean) this.value));
        return new com/google/gson/JsonPrimitive(((java/lang/Boolean) this.value));
    }
    
     void load(JsonElement jsonElement) {
            // stack=2 locals=2 len=9
        if (jsonElement.isJsonPrimitive() == 0) goto L18;
        this.value = java/lang/Boolean.valueOf(jsonElement.getAsBoolean());
          L18:
        return;
    }
}
