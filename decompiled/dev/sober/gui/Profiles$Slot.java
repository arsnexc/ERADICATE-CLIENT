// === dev/sober/gui/Profiles$Slot   (dev/sober/gui/Profiles$Slot.class)
final class Profiles$Slot extends java/lang/Record {
    private final String name;
    private final Set on;
    
     void <init>(String s, Set set) {
            // stack=2 locals=3 len=12
        super();
        set = java/util/Set.copyOf(set);
        this.name = s;
        this.on = set;
        return;
    }
    
     String code() {
            // stack=5 locals=2 len=19
        new java/util/TreeSet(this.on);
        o1 = [lambda: makeConcatWithConstants(this.name, java/lang/String.join('\n', new java/util/TreeSet(this.on)))];
        return [lambda: makeConcatWithConstants(java/util/Base64.getUrlEncoder().withoutPadding().encodeToString(o1.getBytes(java/nio/charset/StandardCharsets.UTF_8)))];
    }
    
    final String toString() {
            // stack=1 locals=1 len=3
        return [lambda: toString(this)];
    }
    
    final int hashCode() {
            // stack=1 locals=1 len=3
        return [lambda: hashCode(this)];
    }
    
    final boolean equals(Object object) {
            // stack=2 locals=2 len=4
        return [lambda: equals(this, object)];
    }
    
     String name() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
     Set on() {
            // stack=1 locals=1 len=3
        return this.on;
    }
}
