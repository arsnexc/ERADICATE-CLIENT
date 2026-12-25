// === dev/sober/util/ChunkScanner   (dev/sober/util/ChunkScanner.class)
 class ChunkScanner extends java/lang/Object {
    private final String name;
    private final Consumer task;
    private ExecutorService executor;
    
     void <init>(String s, Consumer consumer) {
            // stack=2 locals=3 len=9
        super();
        this.name = s;
        this.task = consumer;
        return;
    }
    
     void start() {
            // stack=2 locals=1 len=8
        this.stop();
        this.executor = java/util/concurrent/Executors.newSingleThreadExecutor([lambda: newThread(this)]);
        return;
    }
    
     void stop() {
            // stack=2 locals=1 len=11
        if (this.executor == null) goto L17;
        this.executor.shutdownNow();
          L17:
        this.executor = null;
        return;
    }
    
     void submit(class_2818 class_2818) {
            // stack=3 locals=3 len=17
        o2 = this.executor;
        if (o2 == null) goto L36;
        if (o2.isShutdown() != 0) goto L36;
        if (class_2818 == null) goto L36;
        o2.submit([lambda: run(this, class_2818)]);
          L36:
        return;
    }
    
     void submitLoaded() {
            // stack=2 locals=3 len=15
        o1 = dev/sober/util/ChunkScanner.loadedChunks().iterator();
          L9:
        if (o1.hasNext() == 0) goto L36;
        o2 = ((net/minecraft/class_2818) o1.next());
        this.submit(o2);
        goto L9;
          L36:
        return;
    }
    
    static List loadedChunks() {
            // stack=5 locals=8 len=70
        o0 = net/minecraft/class_310.method_1551();
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        if (o0.field_1687 == null) goto L137;
        if (o0.field_1724 == null) goto L137;
        o2 = o0.field_1724.method_31476();
        i3 = o0.field_1690.method_38521() + 2;
        i4 = o2.field_9181 - i3;
          L52:
        if (i4 > o2.field_9181 + i3) goto L135;
        i5 = o2.field_9180 - i3;
          L71:
        if (i5 > o2.field_9180 + i3) goto L129;
        o7 = o0.field_1687.method_2935().method_2857(i4, i5, net/minecraft/class_2806.field_12803, 0);
        if ((o7 instanceof net/minecraft/class_2818) == 0) goto L123;
        o6 = o7;
        o1.add(o6);
          L123:
        i5 += 1;
        goto L71;
          L129:
        i4 += 1;
        goto L52;
          L135:
        return o1;
          L137:
        return o1;
    }
    
    private /*syn*/ void lambda$submit$1(class_2818 class_2818) {
            // stack=2 locals=3 len=7
        this.task.accept(class_2818);
        goto L14;
        o2 = <stack-empty>;
          L14:
        return;
    }
    
    private /*syn*/ Thread lambda$start$0(Runnable runnable) {
            // stack=4 locals=3 len=13
        new java/lang/Thread(runnable, [lambda: makeConcatWithConstants(this.name)]);
        o2 = new java/lang/Thread(runnable, [lambda: makeConcatWithConstants(this.name)]);
        o2.setDaemon(1);
        return o2;
    }
}
