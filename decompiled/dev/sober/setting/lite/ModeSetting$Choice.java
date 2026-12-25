// === dev/sober/setting/lite/ModeSetting$Choice   (dev/sober/setting/lite/ModeSetting$Choice.class)
final class ModeSetting$Choice extends dev/sober/setting/EnumSetting {
    final /*syn*/ ModeSetting this$0;
    
     void <init>(ModeSetting modeSetting, String s, ModeSetting$Slot modeSettingSlot) {
            // stack=4 locals=4 len=9
        this.this$0 = modeSetting;
        super(s, '', modeSettingSlot);
        return;
    }
    
     void cycle(boolean boolean) {
            // stack=3 locals=3 len=38
        if (boolean == 0) goto L18;
        goto L19;
          L18:
          L19:
        i2 = 1 + 1;
        if (i2 >= 0) goto L40;
        i2 = this.this$0.modes.size() - 1;
          L40:
        if (i2 < this.this$0.modes.size()) goto L58;
        i2 = 0;
          L58:
        this.this$0.pending = null;
        this.set(dev/sober/setting/lite/ModeSetting$Slot.values()[i2]);
        return;
    }
    
     String display() {
            // stack=2 locals=2 len=20
        i1 = ((dev/sober/setting/lite/ModeSetting$Slot) this.value).ordinal();
        if (i1 >= this.this$0.modes.size()) goto L46;
        goto L48;
          L46:
          L48:
        return '';
    }
    
     JsonElement save() {
            // stack=3 locals=1 len=6
        new com/google/gson/JsonPrimitive(this.display());
        return new com/google/gson/JsonPrimitive(this.display());
    }
    
     void load(JsonElement jsonElement) {
            // stack=3 locals=3 len=24
        if (jsonElement.isJsonPrimitive() == 0) goto L51;
        i2 = this.this$0.modes.indexOf(jsonElement.getAsString());
        if (i2 < 0) goto L40;
        this.value = dev/sober/setting/lite/ModeSetting$Slot.values()[i2];
        goto L51;
          L40:
        this.this$0.pending = jsonElement.getAsString();
          L51:
        return;
    }
}
