// === dev/sober/event/EventBus   (dev/sober/event/EventBus.class)
final class EventBus extends java/lang/Object {
    static final EventBus INSTANCE;
    private final Map subscriptions;
    private final ArrayBlockingQueue asyncQueue;
    private long failedTasks;
    private static final MethodType FACTORY_TYPE;
    private static final ClassValue HANDLER_SPECS;
    private static final ClassValue TYPE_CACHE;
    
     void <init>() {
            // stack=4 locals=1 len=14
        super();
        new java/util/IdentityHashMap();
        this.subscriptions = new java/util/IdentityHashMap();
        new java/util/concurrent/ArrayBlockingQueue(4096);
        this.asyncQueue = new java/util/concurrent/ArrayBlockingQueue(4096);
        return;
    }
    
     boolean postAsync(Runnable runnable) {
            // stack=2 locals=2 len=7
        return this.asyncQueue.offer(((java/lang/Runnable) java/util/Objects.requireNonNull(runnable)));
    }
    
     int drainAsync() {
            // stack=4 locals=1 len=5
        return this.drainAsync(512, 2000000);
    }
    
     int drainAsync(int int, long long) {
            // stack=5 locals=11 len=64
        if (int <= 0) goto L127;
        // lcmp long <=> 0L
        if (cmp <= 0) goto L127;
        l4 = java/lang/System.nanoTime();
        i6 = 0;
          L18:
        if (i6 >= int) goto L124;
        // lcmp java/lang/System.nanoTime() - l4 <=> long
        if (cmp >= 0) goto L124;
        o7 = ((java/lang/Runnable) this.asyncQueue.poll());
        if (o7 != null) goto L55;
        goto L124;
          L55:
        i6 += 1;
        o7.run();
        goto L121;
        o8 = <stack-empty>;
        this.failedTasks = this.failedTasks + 1L;
        l9 = this.failedTasks + 1L;
        // lcmp l9 <=> 4
        if (cmp <= 0) goto L103;
        // lcmp l9 % 256 <=> 0L
        if (cmp != 0) goto L121;
          L103:
        java/lang/System.err.println([lambda: makeConcatWithConstants(l9)]);
        o8.printStackTrace();
          L121:
        goto L18;
          L124:
        return i6;
          L127:
        new java/lang/IllegalArgumentException('Drain limits must be positive');
        throw new java/lang/IllegalArgumentException('Drain limits must be positive');
    }
    
     void off(ListenerHandle listenerHandle) {
            // stack=1 locals=2 len=3
        listenerHandle.unregister();
        return;
    }
    
     int register(Object object) {
            // stack=3 locals=5 len=27
        o2 = ((java/util/List) dev/sober/event/EventBus.HANDLER_SPECS.get(object.getClass()));
        if (o2.isEmpty() == 0) goto L25;
        return 0;
          L25:
        o3 = this;
        synchronized (this) { /* ... */ }
        return o3;
        o4 = this.register(object, o2);
        throw o4;
    }
    
    private int register(Object object, List list) {
            // stack=3 locals=8 len=64
        if (this.subscriptions.containsKey(object) == 0) goto L33;
        new java/lang/IllegalStateException([lambda: makeConcatWithConstants(object.getClass().getName())]);
        throw new java/lang/IllegalStateException([lambda: makeConcatWithConstants(object.getClass().getName())]);
          L33:
        o3 = dev/sober/event/EventBus.buildEntries(object, list);
        o4 = o3.iterator();
          L47:
        if (o4.hasNext() == 0) goto L77;
        o5 = ((dev/sober/event/EventBus$RegistrationEntry) o4.next());
        o5.register();
        goto L47;
          L77:
        goto L142;
        o4 = <stack-empty>;
        o5 = o3.iterator();
          L90:
        if (o5.hasNext() == 0) goto L139;
        o6 = ((dev/sober/event/EventBus$RegistrationEntry) o5.next());
        o6.unregister();
        goto L136;
        o7 = <stack-empty>;
        if (o4 == o7) goto L136;
        o4.addSuppressed(o7);
          L136:
        goto L90;
          L139:
        throw o4;
          L142:
        this.subscriptions.put(object, o3);
        return o3.size();
    }
    
    synchronized void unregister(Object object) {
            // stack=2 locals=5 len=22
        o2 = ((java/util/List) this.subscriptions.remove(object));
        if (o2 == null) goto L53;
        o3 = o2.iterator();
          L25:
        if (o3.hasNext() == 0) goto L53;
        o4 = ((dev/sober/event/EventBus$RegistrationEntry) o3.next());
        o4.unregister();
        goto L25;
          L53:
        return;
    }
    
    private static List buildEntries(Object object, List list) {
            // stack=8 locals=7 len=66
        new java/util/ArrayList(list.size());
        o2 = new java/util/ArrayList(list.size());
        o3 = list.iterator();
          L21:
        if (o3.hasNext() == 0) goto L155;
        o4 = ((dev/sober/event/EventBus$HandlerSpec) o3.next());
        o5 = o4.staticListener();
        if (o5 != null) goto L94;
        o5 = dev/sober/event/EventBus.castListener(o4.listenerFactory().invokeExact(object));
        goto L94;
        o6 = <stack-empty>;
        new java/lang/RuntimeException([lambda: makeConcatWithConstants(object.getClass().getName())], o6);
        throw new java/lang/RuntimeException([lambda: makeConcatWithConstants(object.getClass().getName())], o6);
          L94:
        java/util/Objects.requireNonNull(o5);
        new dev/sober/event/ListenerHandle(o4.type(), o4.stage(), o4.priority(), object, [lambda: accept(o5)]);
        o6 = new dev/sober/event/ListenerHandle(o4.type(), o4.stage(), o4.priority(), object, [lambda: accept(o5)]);
        new dev/sober/event/EventBus$RegistrationEntry(o4.type(), o6);
        o2.add(new dev/sober/event/EventBus$RegistrationEntry(o4.type(), o6));
        goto L21;
          L155:
        return o2;
    }
    
    private static Listener castListener(Listener listener) {
            // stack=1 locals=1 len=2
        return listener;
    }
    
    private static List scan(Class class) {
            // stack=8 locals=13 len=169
        new java/util/ArrayList();
        o1 = new java/util/ArrayList();
        o2 = class;
          L10:
        if (o2 == null) goto L90;
        o3 = o2.getDeclaredMethods();
        i4 = o3.length;
        i5 = 0;
          L26:
        if (i5 >= i4) goto L82;
        o6 = o3[i5];
        if (dev/sober/event/EventBus.isHandler(o6) == 0) goto L76;
        if (java/lang/reflect/Modifier.isPublic(o6.getModifiers()) != 0) goto L76;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(o6))]);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(o6))]);
          L76:
        i5 += 1;
        goto L26;
          L82:
        o2 = o2.getSuperclass();
        goto L10;
          L90:
        o2 = class.getMethods();
        o3 = o2.length;
        i4 = 0;
          L101:
        if (i4 >= o3) goto L358;
        i5 = o2[i4];
        o6 = dev/sober/event/Stage.PRE;
        o7 = dev/sober/event/EventPriority.NORMAL;
        i8 = 0;
        o9 = ((dev/sober/event/EventHandler) i5.getAnnotation(class dev/sober/event/EventHandler));
        if (o9 == null) goto L168;
        o6 = o9.stage();
        o7 = o9.priority();
        i8 = 1;
        goto L206;
          L168:
        o10 = ((dev/sober/event/EventListener) i5.getAnnotation(class dev/sober/event/EventListener));
        if (o10 == null) goto L206;
        o6 = dev/sober/event/Stage.PRE;
        o7 = dev/sober/event/EventPriority.fromInt(o10.priority());
        i8 = 1;
          L206:
        if (i8 == 0) goto L352;
        o10 = i5.getParameterTypes();
        if (o10.length != 1) goto L249;
        if (class dev/sober/event/Event.isAssignableFrom(o10[0]) == 0) goto L249;
        if (i5.getReturnType() == java/lang/Void.TYPE) goto L267;
          L249:
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(i5))]);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(i5))]);
          L267:
        o11 = o10[0];
        o12 = dev/sober/event/EventBus.resolveTypeFor(o11);
        if (java/lang/reflect/Modifier.isStatic(i5.getModifiers()) == 0) goto L320;
        new dev/sober/event/EventBus$HandlerSpec(o12, o6, o7, null, dev/sober/event/LambdaListenerFactory.createStatic(i5));
        o1.add(new dev/sober/event/EventBus$HandlerSpec(o12, o6, o7, null, dev/sober/event/LambdaListenerFactory.createStatic(i5)));
        goto L352;
          L320:
        new dev/sober/event/EventBus$HandlerSpec(o12, o6, o7, dev/sober/event/LambdaListenerFactory.createFactory(i5).asType(dev/sober/event/EventBus.FACTORY_TYPE), null);
        o1.add(new dev/sober/event/EventBus$HandlerSpec(o12, o6, o7, dev/sober/event/LambdaListenerFactory.createFactory(i5).asType(dev/sober/event/EventBus.FACTORY_TYPE), null));
          L352:
        i4 += 1;
        goto L101;
          L358:
        if (o1.isEmpty() == 0) goto L373;
        goto L377;
          L373:
          L377:
        return java/util/List.copyOf(o1);
    }
    
    private static boolean isHandler(Method method) {
            // stack=2 locals=1 len=12
        if (method.isAnnotationPresent(class dev/sober/event/EventHandler) != 0) goto L20;
        if (method.isAnnotationPresent(class dev/sober/event/EventListener) == 0) goto L24;
          L20:
        goto L25;
          L24:
          L25:
        return 0;
    }
    
    static EventType resolveTypeFor(Class class) {
            // stack=2 locals=1 len=5
        return ((dev/sober/event/EventType) dev/sober/event/EventBus.TYPE_CACHE.get(class));
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=17
        new dev/sober/event/EventBus();
        dev/sober/event/EventBus.INSTANCE = new dev/sober/event/EventBus();
        dev/sober/event/EventBus.FACTORY_TYPE = java/lang/invoke/MethodType.methodType(class dev/sober/event/Listener, class java/lang/Object);
        new dev/sober/event/EventBus$1();
        dev/sober/event/EventBus.HANDLER_SPECS = new dev/sober/event/EventBus$1();
        new dev/sober/event/EventBus$2();
        dev/sober/event/EventBus.TYPE_CACHE = new dev/sober/event/EventBus$2();
        return;
    }
}
