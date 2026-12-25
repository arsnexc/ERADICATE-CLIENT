// === dev/sober/module/BusModule   (dev/sober/module/BusModule.class)
abstract class BusModule extends dev/sober/module/Module {
    private final List listeners;
    private final List liteSettings;
    private BooleanSetting notifications;
    private boolean registered;
    private boolean holdMode;
    private final String id;
    
    protected void <init>(String s, String s2, ModuleCategory moduleCategory) {
            // stack=5 locals=4 len=12
        this(s.toLowerCase(java/util/Locale.ROOT).replace(32, 45), s, s2, moduleCategory);
        return;
    }
    
    protected void <init>(String s, String s2, String s3, ModuleCategory moduleCategory) {
            // stack=4 locals=5 len=20
        super(s2, s3, moduleCategory.category());
        new java/util/ArrayList();
        this.listeners = new java/util/ArrayList();
        new java/util/ArrayList();
        this.liteSettings = new java/util/ArrayList();
        this.id = s;
        return;
    }
    
    final String id() {
            // stack=1 locals=1 len=3
        return this.id;
    }
    
    protected final LiteSetting addSetting(String s, LiteSetting liteSetting) {
            // stack=2 locals=3 len=11
        this.register(liteSetting.build());
        this.liteSettings.add(liteSetting);
        return liteSetting;
    }
    
    final List settings() {
            // stack=1 locals=1 len=3
        return this.liteSettings;
    }
    
    protected final BooleanSetting usesNotifications() {
            // stack=7 locals=1 len=17
        if (this.notifications != null) goto L30;
        new dev/sober/setting/lite/BooleanSetting('Notifications', 1);
        this.notifications = ((dev/sober/setting/lite/BooleanSetting) this.addSetting('notifications', new dev/sober/setting/lite/BooleanSetting('Notifications', 1)));
          L30:
        return this.notifications;
    }
    
     boolean persistEnabled() {
            // stack=1 locals=1 len=2
        return 1;
    }
    
     boolean enabledByDefault() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     boolean inConfigs() {
            // stack=1 locals=1 len=2
        return 1;
    }
    
     int settingsVersion() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void migrateSettings(int int) {
            // stack=0 locals=2 len=1
        return;
    }
    
     boolean isAction() {
            // stack=1 locals=1 len=2
        return 0;
    }
    
     void onClick() {
            // stack=0 locals=1 len=1
        return;
    }
    
    protected final LiteSetting addSetting(LiteSetting liteSetting) {
            // stack=3 locals=2 len=6
        return this.addSetting(liteSetting.name(), liteSetting);
    }
    
    private void register(Setting setting) {
            // stack=2 locals=2 len=5
        this.add(setting);
        return;
    }
    
    final boolean isEnabled() {
            // stack=1 locals=1 len=3
        return this.isActive();
    }
    
    final String name() {
            // stack=1 locals=1 len=3
        return this.name;
    }
    
     boolean notificationsOn() {
            // stack=1 locals=1 len=11
        if (this.notifications == null) goto L17;
        if (this.notifications.get() == 0) goto L21;
          L17:
        goto L22;
          L21:
          L22:
        return 0;
    }
    
     void setEnabled(boolean boolean) {
            // stack=3 locals=2 len=41
        if (this.isActive() == boolean) goto L90;
        if (boolean == 0) goto L39;
        if (dev/sober/event/EventBus.INSTANCE.register(this) <= 0) goto L27;
        goto L28;
          L27:
          L28:
        1.registered = 0;
        this.setEnabled(1);
        goto L86;
          L39:
        this.setEnabled(0);
        this.listeners.forEach([lambda: accept()]);
        this.listeners.clear();
        if (this.registered == 0) goto L86;
        this.registered = 0;
        dev/sober/event/EventBus.INSTANCE.unregister(this);
          L86:
        dev/sober/event/impl/ModuleToggleEvent.dispatch(this);
          L90:
        return;
    }
    
    protected final void requestDisable() {
            // stack=2 locals=1 len=4
        this.setEnabled(0);
        return;
    }
    
    protected final void setKeybind(int int) {
            // stack=2 locals=2 len=4
        this.setKey(int);
        return;
    }
    
    protected final void setHoldMode(boolean boolean) {
            // stack=2 locals=2 len=4
        this.holdMode = boolean;
        return;
    }
    
     void onTick() {
            // stack=2 locals=1 len=19
        if (this.holdMode == 0) goto L44;
        if (this.getKey() < 0) goto L44;
        if (dev/sober/module/BusModule.mc.method_22683() == null) goto L44;
        if (net/minecraft/class_3675.method_15987(dev/sober/module/BusModule.mc.method_22683(), this.getKey()) != 0) goto L44;
        this.setEnabled(0);
          L44:
        return;
    }
    
    protected void on(EventType eventType, Consumer consumer) {
            // stack=5 locals=3 len=7
        this.on(eventType, dev/sober/event/Stage.PRE, dev/sober/event/EventPriority.NORMAL, consumer);
        return;
    }
    
    protected void on(EventType eventType, Stage stage, Consumer consumer) {
            // stack=5 locals=4 len=7
        this.on(eventType, stage, dev/sober/event/EventPriority.NORMAL, consumer);
        return;
    }
    
    protected void on(EventType eventType, Stage stage, EventPriority eventPriority, Consumer consumer) {
            // stack=6 locals=5 len=11
        this.listeners.add(eventType.listen(this, stage, eventPriority, consumer));
        return;
    }
}
