// === dev/sober/modules/FakeStats$Stat   (dev/sober/modules/FakeStats$Stat.class)
final class FakeStats$Stat extends java/lang/Record {
    private final Setting value;
    private final Setting line;
    private final String[] labels;
    private final int donutLine;
    
    private void <init>(Setting setting, Setting setting2, String[] stringArr, int int) {
            // stack=2 locals=5 len=15
        super();
        this.value = setting;
        this.line = setting2;
        this.labels = stringArr;
        this.donutLine = int;
        return;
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
    
     Setting value() {
            // stack=1 locals=1 len=3
        return this.value;
    }
    
     Setting line() {
            // stack=1 locals=1 len=3
        return this.line;
    }
    
     String[] labels() {
            // stack=1 locals=1 len=3
        return this.labels;
    }
    
     int donutLine() {
            // stack=1 locals=1 len=3
        return this.donutLine;
    }
}
