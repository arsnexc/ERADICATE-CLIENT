// === dev/sober/setting/StringSetting   (dev/sober/setting/StringSetting.class)
 class StringSetting extends dev/sober/setting/Setting {
    private final boolean hidden;
    
     void <init>(String s, String s2, String s3) {
            // stack=5 locals=4 len=7
        this(s, s2, s3, 0);
        return;
    }
    
     void <init>(String s, String s2, String s3, boolean boolean) {
            // stack=4 locals=5 len=9
        super(s, s2, s3);
        this.hidden = boolean;
        return;
    }
    
     boolean isHidden() {
            // stack=1 locals=1 len=3
        return this.hidden;
    }
    
     String display() {
            // stack=3 locals=1 len=21
        if (this.hidden == 0) goto L43;
        if (((java/lang/String) this.value).isEmpty() != 0) goto L43;
        goto L50;
          L43:
          L50:
        return ((java/lang/String) this.value);
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=7
        new com/google/gson/JsonPrimitive(((java/lang/String) this.value));
        return new com/google/gson/JsonPrimitive(((java/lang/String) this.value));
    }
    
     void load(JsonElement jsonElement) {
            // stack=2 locals=2 len=8
        if (jsonElement.isJsonPrimitive() == 0) goto L15;
        this.value = jsonElement.getAsString();
          L15:
        return;
    }
}
