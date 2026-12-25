// === dev/sober/event/LambdaListenerFactory   (dev/sober/event/LambdaListenerFactory.class)
final class LambdaListenerFactory extends java/lang/Object {
    private static final MethodHandles$Lookup LOOKUP;
    private static final MethodType ERASED_INVOKE_TYPE;
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static Listener create(Object object, Method method) {
            // stack=4 locals=3 len=22
        if (object != null) goto L9;
        return dev/sober/event/LambdaListenerFactory.createStatic(method);
          L9:
        return dev/sober/event/LambdaListenerFactory.createFactory(method).invoke(object);
        o2 = <stack-empty>;
        throw o2;
        o2 = <stack-empty>;
        new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], o2);
        throw new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], o2);
    }
    
    static Listener createStatic(Method method) {
            // stack=6 locals=5 len=36
        dev/sober/event/LambdaListenerFactory.validateMethod(method);
        o1 = java/lang/invoke/MethodHandles.privateLookupIn(method.getDeclaringClass(), dev/sober/event/LambdaListenerFactory.LOOKUP);
        o2 = o1.unreflect(method);
        o3 = java/lang/invoke/MethodType.methodType(java/lang/Void.TYPE, method.getParameterTypes()[0]);
        o4 = java/lang/invoke/LambdaMetafactory.metafactory(o1, 'invoke', java/lang/invoke/MethodType.methodType(class dev/sober/event/Listener), dev/sober/event/LambdaListenerFactory.ERASED_INVOKE_TYPE, o2, o3);
        return o4.getTarget().invoke();
        o1 = <stack-empty>;
        throw dev/sober/event/LambdaListenerFactory.wrap(method, o1);
    }
    
    static MethodHandle createFactory(Method method) {
            // stack=6 locals=6 len=39
        dev/sober/event/LambdaListenerFactory.validateMethod(method);
        o1 = java/lang/invoke/MethodHandles.privateLookupIn(method.getDeclaringClass(), dev/sober/event/LambdaListenerFactory.LOOKUP);
        o2 = o1.unreflect(method);
        o3 = java/lang/invoke/MethodType.methodType(java/lang/Void.TYPE, method.getParameterTypes()[0]);
        o4 = java/lang/invoke/MethodType.methodType(class dev/sober/event/Listener, method.getDeclaringClass());
        o5 = java/lang/invoke/LambdaMetafactory.metafactory(o1, 'invoke', o4, dev/sober/event/LambdaListenerFactory.ERASED_INVOKE_TYPE, o2, o3);
        return o5.getTarget();
        o1 = <stack-empty>;
        throw dev/sober/event/LambdaListenerFactory.wrap(method, o1);
    }
    
    private static RuntimeException wrap(Method method, Throwable throwable) {
            // stack=4 locals=2 len=30
        if ((throwable instanceof java/lang/invoke/LambdaConversionException) == 0) goto L25;
        new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], throwable);
        return new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], throwable);
          L25:
        if ((throwable instanceof java/lang/IllegalAccessException) == 0) goto L52;
        new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], throwable);
        goto L69;
          L52:
        new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], throwable);
          L69:
        return new java/lang/RuntimeException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))], throwable);
    }
    
    private static void validateMethod(Method method) {
            // stack=3 locals=2 len=39
        if (method.getReturnType() == java/lang/Void.TYPE) goto L27;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))]);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))]);
          L27:
        o1 = method.getParameterTypes();
        if (o1.length == 1) goto L55;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))]);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))]);
          L55:
        if (class dev/sober/event/Event.isAssignableFrom(o1[0]) != 0) goto L83;
        new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))]);
        throw new java/lang/IllegalArgumentException([lambda: makeConcatWithConstants(java/lang/String.valueOf(method))]);
          L83:
        return;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=7
        dev/sober/event/LambdaListenerFactory.LOOKUP = java/lang/invoke/MethodHandles.lookup();
        dev/sober/event/LambdaListenerFactory.ERASED_INVOKE_TYPE = java/lang/invoke/MethodType.methodType(java/lang/Void.TYPE, class dev/sober/event/Event);
        return;
    }
}
