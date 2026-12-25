// === dev/sober/modules/ElytraSwap   (dev/sober/modules/ElytraSwap.class)
final class ElytraSwap extends dev/sober/module/BusModule {
    private static final int[] SOURCE_INDICES;
    private static final int MAX_WAIT_TICKS;
    private static final int CHEST_SLOT_ID;
    private static final class_2561 SWAP_FAILED;
    private final KeySetting key;
    private final BooleanSetting swapBackOnLanding;
    private final NumberSetting landingDelay;
    private boolean pending;
    private int pendingTicks;
    private boolean armed;
    private boolean glided;
    private int groundTicks;
    private int settleTicks;
    private int storedIndex;
    private class_1792 storedItem;
    
     void <init>() {
            // stack=9 locals=1 len=60
        super('elytra-swap', 'Elytra Swap', 'Swaps between your chestplate and elytra with one key.', dev/sober/module/ModuleCategory.MOVEMENT);
        new dev/sober/setting/lite/KeySetting('Key', 1);
        this.key = ((dev/sober/setting/lite/KeySetting) this.addSetting('key', new dev/sober/setting/lite/KeySetting('Key', 1)));
        new dev/sober/setting/lite/BooleanSetting('Swap Back on Landing', 1);
        this.swapBackOnLanding = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('swap-back-on-landing', new dev/sober/setting/lite/BooleanSetting('Swap Back on Landing', 1)));
        new dev/sober/setting/lite/NumberSetting('Landing Delay', 4.0, 0.0f, 20.0);
        this.landingDelay = ((dev/sober/setting/lite/NumberSetting) this.addSetting('landing-delay', new dev/sober/setting/lite/NumberSetting('Landing Delay', 4.0, 0.0f, 20.0).step(1.0f)));
        this.storedIndex = 1;
        this.usesNotifications();
        java/util/Objects.requireNonNull(this.swapBackOnLanding);
        this.landingDelay.visibleWhen([lambda: getAsBoolean(this.swapBackOnLanding)]);
        return;
    }
    
     void onEnable() {
            // stack=5 locals=1 len=24
        this.reset();
        this.on(dev/sober/event/impl/KeyInputEvent.TYPE, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.HIGH, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/MouseInputEvent.TYPE, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.HIGH, [lambda: accept(this)]);
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.LOWEST, [lambda: accept(this)]);
        return;
    }
    
     void onDisable() {
            // stack=1 locals=1 len=3
        this.reset();
        return;
    }
    
    private void reset() {
            // stack=2 locals=1 len=9
        this.pending = 0;
        this.pendingTicks = 0;
        this.disarm();
        return;
    }
    
    private void disarm() {
            // stack=2 locals=1 len=19
        this.armed = 0;
        this.glided = 0;
        this.groundTicks = 0;
        this.settleTicks = 0;
        this.storedIndex = 1;
        this.storedItem = null;
        return;
    }
    
    private void onKey(KeyInputEvent keyInputEvent) {
            // stack=2 locals=2 len=9
        if (keyInputEvent.action != 1) goto L16;
        this.onPress(keyInputEvent.key);
          L16:
        return;
    }
    
    private void onMouse(MouseInputEvent mouseInputEvent) {
            // stack=3 locals=2 len=11
        if (mouseInputEvent.action != 1) goto L20;
        this.onPress(1000 + mouseInputEvent.button);
          L20:
        return;
    }
    
    private void onPress(int int) {
            // stack=2 locals=4 len=25
        i2 = this.key.value();
        if (dev/sober/input/ModuleKeybinds.isBindable(i2) == 0) goto L48;
        if (int != i2) goto L48;
        o3 = net/minecraft/class_310.method_1551();
        if (o3.field_1755 != null) goto L48;
        if (o3.field_1724 == null) goto L48;
        this.pending = 1;
        this.pendingTicks = 0;
          L48:
        return;
    }
    
    private void onTick(TickEvent tickEvent) {
            // stack=3 locals=5 len=68
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1724;
        if (o3 == null) goto L27;
        if (o2.field_1687 == null) goto L27;
        if (o2.field_1761 != null) goto L34;
          L27:
        this.reset();
        goto L140;
          L34:
        if (this.pending != 0) goto L57;
        if (this.armed == 0) goto L140;
        this.followFlight(o2, o3);
        goto L140;
          L57:
        o4 = this.busyReason(o3);
        if (o4 != null) goto L96;
        if (o2.field_1755 != null) goto L85;
        if (this.swap(o2, o3) == 0) goto L91;
          L85:
        this.pending = 0;
        return;
          L91:
        o4 = 'you kept moving';
          L96:
        this.pendingTicks + 1.pendingTicks = this.pendingTicks + 1;
        if (this <= 20) goto L140;
        this.pending = 0;
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().warn('Swap skipped').text([lambda: makeConcatWithConstants(o4)]));
          L140:
        return;
    }
    
    private String busyReason(class_746 class_746) {
            // stack=1 locals=2 len=19
        if (dev/sober/module/CombatMacroLock.heldByOther(this) == 0) goto L11;
        return 'another macro kept the inventory busy';
          L11:
        if (class_746.method_6115() == 0) goto L22;
        return 'you kept using an item';
          L22:
        if (((dev/sober/mixin/ClientPlayerStateAccessor) class_746).sober$lastSentInput().comp_3164() == 0) goto L43;
        goto L44;
          L43:
          L44:
        return null;
    }
    
    private void followFlight(class_310 class_310, class_746 class_746) {
            // stack=4 locals=4 len=115
        if (this.swapBackOnLanding.get() == 0) goto L26;
        if (class_746.method_6118(net/minecraft/class_1304.field_6174).method_57826(net/minecraft/class_9334.field_54197) != 0) goto L33;
          L26:
        this.disarm();
        goto L253;
          L33:
        if (class_746.method_6128() == 0) goto L53;
        this.glided = 1;
        this.groundTicks = 0;
        goto L253;
          L53:
        if (this.glided == 0) goto L253;
        if (class_746.method_24828() != 0) goto L82;
        if (class_746.method_5799() != 0) goto L82;
        this.groundTicks = 0;
        goto L253;
          L82:
        this.groundTicks.groundTicks = this.groundTicks + 1;
        if (this < this.landingDelay.getInt()) goto L253;
        if (class_310.field_1755 != null) goto L253;
        if (dev/sober/modules/ElytraSwap.inventoryReady(class_746) == 0) goto L253;
        if (this.busyReason(class_746) != null) goto L253;
        if (dev/sober/modules/ElytraSwap.isBound(class_746, class_746.method_6118(net/minecraft/class_1304.field_6174)) != 0) goto L249;
        i3 = this.chestplateToEquip(class_746);
        if (i3 != 1) goto L184;
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().danger("Can't swap back").text(', no ').name('chestplate').text(' left in your inventory'));
        goto L249;
          L184:
        if (dev/sober/modules/ElytraSwap.clickSafe(class_746) != 0) goto L233;
        this.settleTicks + 1.settleTicks = this.settleTicks + 1;
        if (this > 20) goto L211;
        dev/sober/util/pvp/InputControl.idle();
        return;
          L211:
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().warn('Swap back skipped').text(', you kept moving'));
        goto L249;
          L233:
        if (dev/sober/modules/ElytraSwap.equip(class_310, class_746, i3) != 0) goto L249;
        dev/sober/chat/ModuleChat.send(this, dev/sober/modules/ElytraSwap.SWAP_FAILED);
          L249:
        this.disarm();
          L253:
        return;
    }
    
    private boolean swap(class_310 class_310, class_746 class_746) {
            // stack=3 locals=6 len=137
        if (class_746.method_7325() == 0) goto L9;
        return 1;
          L9:
        if (dev/sober/modules/ElytraSwap.inventoryReady(class_746) != 0) goto L37;
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().warn('Swap skipped').text(', close the open container first'));
        return 1;
          L37:
        o3 = class_746.method_6118(net/minecraft/class_1304.field_6174);
        if (dev/sober/modules/ElytraSwap.isBound(class_746, o3) == 0) goto L80;
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().danger("Can't swap").text(', your chest piece has ').name('Curse of Binding'));
        return 1;
          L80:
        if (o3.method_57826(net/minecraft/class_9334.field_54197) == 0) goto L172;
        i4 = this.chestplateToEquip(class_746);
        if (i4 != 1) goto L137;
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().danger("Can't swap").text(', no ').name('chestplate').text(' in your inventory'));
        goto L166;
          L137:
        if (dev/sober/modules/ElytraSwap.clickSafe(class_746) != 0) goto L149;
        dev/sober/util/pvp/InputControl.idle();
        return 0;
          L149:
        if (dev/sober/modules/ElytraSwap.equip(class_310, class_746, i4) != 0) goto L166;
        dev/sober/chat/ModuleChat.send(this, dev/sober/modules/ElytraSwap.SWAP_FAILED);
          L166:
        this.disarm();
        return 1;
          L172:
        i4 = dev/sober/modules/ElytraSwap.findElytra(class_746);
        if (i4 != 1) goto L217;
        dev/sober/chat/ModuleChat.send(this, dev/sober/chat/ModuleChat.body().danger("Can't swap").text(', no usable ').name('elytra').text(' in your inventory'));
        return 1;
          L217:
        if (dev/sober/modules/ElytraSwap.clickSafe(class_746) != 0) goto L229;
        dev/sober/util/pvp/InputControl.idle();
        return 0;
          L229:
        if (dev/sober/modules/ElytraSwap.isChestplate(o3) == 0) goto L243;
        goto L244;
          L243:
          L244:
        o5 = null;
        if (dev/sober/modules/ElytraSwap.equip(class_310, class_746, i4) != 0) goto L265;
        dev/sober/chat/ModuleChat.send(this, dev/sober/modules/ElytraSwap.SWAP_FAILED);
        return 1;
          L265:
        this.disarm();
        if (o5 == null) goto L297;
        this.armed = this.swapBackOnLanding.get();
        this.storedIndex = i4;
        this.storedItem = o5;
          L297:
        return 1;
    }
    
    private int chestplateToEquip(class_746 class_746) {
            // stack=2 locals=3 len=27
        if (this.storedIndex < 0) goto L50;
        if (this.storedItem == null) goto L50;
        o2 = class_746.method_31548().method_5438(this.storedIndex);
        if (o2.method_31574(this.storedItem) == 0) goto L50;
        if (dev/sober/modules/ElytraSwap.isBound(class_746, o2) != 0) goto L50;
        return this.storedIndex;
          L50:
        return dev/sober/modules/ElytraSwap.findBestChestplate(class_746);
    }
    
    private static boolean equip(class_310 class_310, class_746 class_746, int int) {
            // stack=6 locals=4 len=42
        o3 = class_746.method_31548().method_5438(int).method_7909();
        ((dev/sober/mixin/InteractionManagerAccessor) class_310.field_1761).sober$elytraFlySyncSelected();
        if (net/minecraft/class_1661.method_7380(int) != 0) goto L44;
        if (int == 40) goto L44;
        dev/sober/modules/elytrafly/ElytraFlyInventory.moveToChest(int);
        goto L65;
          L44:
        class_310.field_1761.method_2906(class_746.field_7498.field_7763, 6, int, net/minecraft/class_1713.field_7791, class_746);
          L65:
        new net/minecraft/class_2815(0);
        class_746.field_3944.method_52787(new net/minecraft/class_2815(0));
        return class_746.method_6118(net/minecraft/class_1304.field_6174).method_31574(o3);
    }
    
    private static boolean inventoryReady(class_746 class_746) {
            // stack=2 locals=1 len=14
        if (class_746.field_7512 != class_746.field_7498) goto L28;
        if (class_746.field_7512.method_34255().method_7960() == 0) goto L28;
        goto L29;
          L28:
          L29:
        return 0;
    }
    
    private static boolean isBound(class_746 class_746, class_1799 class_1799) {
            // stack=2 locals=2 len=11
        if (class_746.method_68878() != 0) goto L21;
        if (net/minecraft/class_1890.method_60142(class_1799, net/minecraft/class_9701.field_51656) == 0) goto L21;
        goto L22;
          L21:
          L22:
        return 0;
    }
    
    private static int findElytra(class_746 class_746) {
            // stack=2 locals=10 len=47
        o1 = class_746.method_31548();
        i2 = 1;
        i3 = 1;
        o4 = dev/sober/modules/ElytraSwap.SOURCE_INDICES;
        i5 = o4.length;
        i6 = 0;
          L22:
        if (i6 >= i5) goto L89;
        i7 = o4[i6];
        o8 = o1.method_5438(i7);
        if (net/minecraft/class_1309.method_63624(o8, net/minecraft/class_1304.field_6174) == 0) goto L83;
        if (dev/sober/modules/ElytraSwap.isBound(class_746, o8) != 0) goto L83;
        i9 = dev/sober/modules/ElytraSwap.durabilityLeft(o8);
        if (i9 <= i3) goto L83;
        i2 = i7;
        i3 = i9;
          L83:
        i6 += 1;
        goto L22;
          L89:
        return i2;
    }
    
    private static int findBestChestplate(class_746 class_746) {
            // stack=4 locals=14 len=61
        o1 = class_746.method_31548();
        i2 = 1;
        d3 = -1.0;
        i5 = 1;
        o6 = dev/sober/modules/ElytraSwap.SOURCE_INDICES;
        i7 = o6.length;
        i8 = 0;
          L27:
        if (i8 >= i7) goto L117;
        i9 = o6[i8];
        o10 = o1.method_5438(i9);
        if (dev/sober/modules/ElytraSwap.isChestplate(o10) == 0) goto L111;
        if (dev/sober/modules/ElytraSwap.isBound(class_746, o10) != 0) goto L111;
        d11 = dev/sober/modules/ElytraSwap.armorScore(o10);
        i13 = dev/sober/modules/ElytraSwap.durabilityLeft(o10);
        if (Double.compare(d11, d3) > 0) goto L101;
        if (Double.compare(d11, d3) != 0) goto L111;
        if (i13 <= i5) goto L111;
          L101:
        i2 = i9;
        d3 = d11;
        i5 = i13;
          L111:
        i8 += 1;
        goto L27;
          L117:
        return i2;
    }
    
    private static boolean isChestplate(class_1799 class_1799) {
            // stack=2 locals=2 len=24
        if (class_1799.method_7960() != 0) goto L48;
        if (class_1799.method_57826(net/minecraft/class_9334.field_54197) != 0) goto L48;
        o1 = ((net/minecraft/class_10192) class_1799.method_58694(net/minecraft/class_9334.field_54196));
        if (o1 == null) goto L46;
        if (o1.comp_3174() != net/minecraft/class_1304.field_6174) goto L46;
        goto L47;
          L46:
          L47:
        return 0;
          L48:
        return 0;
    }
    
    private static double armorScore(class_1799 class_1799) {
            // stack=7 locals=2 len=18
        o1 = ((net/minecraft/class_9285) class_1799.method_58695(net/minecraft/class_9334.field_49636, net/minecraft/class_9285.field_49326));
        return o1.method_57481(net/minecraft/class_5134.field_23724, 0.0, net/minecraft/class_1304.field_6174) + o1.method_57481(net/minecraft/class_5134.field_23725, 0.0, net/minecraft/class_1304.field_6174);
    }
    
    private static int durabilityLeft(class_1799 class_1799) {
            // stack=2 locals=1 len=11
        if (class_1799.method_7963() == 0) goto L19;
        goto L22;
          L19:
          L22:
        return 2147483647;
    }
    
    private static int[] sourceIndices() {
            // stack=3 locals=2 len=20
        o0 = new prim array;
        i1 = 0;
          L7:
        if (i1 >= 36) goto L23;
        i1 += 1;
        o0[i1] = i1;
        goto L7;
          L23:
        o0[36] = 40;
        return o0;
    }
    
    private static boolean clickSafe(class_746 class_746) {
            // stack=1 locals=3 len=31
        o1 = ((dev/sober/mixin/ClientPlayerStateAccessor) class_746);
        o2 = o1.sober$lastSentInput();
        if (o1.sober$wasSprinting() != 0) goto L67;
        if (o2.comp_3159() != 0) goto L67;
        if (o2.comp_3160() != 0) goto L67;
        if (o2.comp_3161() != 0) goto L67;
        if (o2.comp_3162() != 0) goto L67;
        if (o2.comp_3163() != 0) goto L67;
        if (o2.comp_3164() != 0) goto L67;
        goto L68;
          L67:
          L68:
        return 0;
    }
    
    static void <clinit>() {
            // stack=2 locals=0 len=10
        dev/sober/modules/ElytraSwap.SOURCE_INDICES = dev/sober/modules/ElytraSwap.sourceIndices();
        dev/sober/modules/ElytraSwap.SWAP_FAILED = dev/sober/chat/ModuleChat.body().danger('Swap failed').text(", the item didn't move into the chest slot").build();
        return;
    }
}
