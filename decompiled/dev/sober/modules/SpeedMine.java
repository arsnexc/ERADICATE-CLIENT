// === dev/sober/modules/SpeedMine   (dev/sober/modules/SpeedMine.class)
 class SpeedMine extends dev/sober/module/Module {
    private final Setting mode;
    private final Setting speed;
    private final Setting finishAt;
    private final Setting haste;
    private final Setting noDelay;
    private class_2338 lastPos;
    private float lastProgress;
    private boolean gaveHaste;
    
     void <init>() {
            // stack=9 locals=1 len=71
        super('Speed Mine', 'Mines blocks faster. Servers with an anticheat can flag it, so keep the speed low there.', dev/sober/module/Category.MOVEMENT);
        new dev/sober/setting/EnumSetting('Mode', 'Damage mines every block faster by the speed below. Early Finish breaks the block as soon as it reaches the progress below. Haste gives you a Haste effect that only you can see.', dev/sober/modules/SpeedMine$Mode.Damage);
        this.mode = this.add(new dev/sober/setting/EnumSetting('Mode', 'Damage mines every block faster by the speed below. Early Finish breaks the block as soon as it reaches the progress below. Haste gives you a Haste effect that only you can see.', dev/sober/modules/SpeedMine$Mode.Damage));
        new dev/sober/setting/IntSetting('Speed', 'How much faster you mine in percent. 100 is normal speed.', 140, 100, 300);
        this.speed = this.add(new dev/sober/setting/IntSetting('Speed', 'How much faster you mine in percent. 100 is normal speed.', 140, 100, 300)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Finish At', 'Progress in percent at which the block breaks.', 75, 40, 100);
        this.finishAt = this.add(new dev/sober/setting/IntSetting('Finish At', 'Progress in percent at which the block breaks.', 75, 40, 100)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/IntSetting('Haste Level', 'Level of the Haste effect.', 2, 1, 4);
        this.haste = this.add(new dev/sober/setting/IntSetting('Haste Level', 'Level of the Haste effect.', 2, 1, 4)).visible([lambda: getAsBoolean(this)]);
        new dev/sober/setting/BoolSetting('No Break Delay', 'Removes the short pause before you can start on the next block.', 1);
        this.noDelay = this.add(new dev/sober/setting/BoolSetting('No Break Delay', 'Removes the short pause before you can start on the next block.', 1));
        return;
    }
    
     void onDisable() {
            // stack=2 locals=1 len=6
        this.removeHaste();
        this.lastPos = null;
        return;
    }
    
     void onTick() {
            // stack=9 locals=5 len=151
        if (dev/sober/modules/SpeedMine.mc.field_1724 == null) goto L326;
        if (dev/sober/modules/SpeedMine.mc.field_1761 == null) goto L326;
        o1 = ((dev/sober/mixin/InteractionManagerAccessor) dev/sober/modules/SpeedMine.mc.field_1761);
        if (((java/lang/Boolean) this.noDelay.get()).booleanValue() == 0) goto L51;
        o1.sober$setBreakingCooldown(0);
          L51:
        if (this.mode.get() == dev/sober/modules/SpeedMine$Mode.Haste) goto L247;
        this.removeHaste();
        if (o1.sober$breaking() != 0) goto L85;
        this.lastPos = null;
        goto L326;
          L85:
        o2 = o1.sober$breakingPos();
        f3 = o1.sober$breakingProgress();
        if (this.mode.get() != dev/sober/modules/SpeedMine$Mode.Finish) goto L150;
        if (Float.compare(f3, (float) ((java/lang/Integer) this.finishAt.get()).intValue() / 100.0) < 0) goto L223;
        if (Float.compare(f3, 1.0f) >= 0) goto L223;
        o1.sober$setBreakingProgress(1.0f);
        goto L223;
          L150:
        if (o2 == null) goto L223;
        if (o2.equals(this.lastPos) == 0) goto L223;
        if (Float.compare(f3, this.lastProgress) <= 0) goto L223;
        f4 = f3 + f3 - this.lastProgress * (float) ((java/lang/Integer) this.speed.get()).intValue() / 100.0 - 1.0f;
        o1.sober$setBreakingProgress(java/lang/Math.min(1.0f, f4));
        f3 = java/lang/Math.min(1.0f, f4);
          L223:
        if (o2 != null) goto L232;
        goto L236;
          L232:
          L236:
        null.lastPos = o2.method_10062();
        this.lastProgress = f3;
        goto L326;
          L247:
        o2 = dev/sober/modules/SpeedMine.mc.field_1724.method_6112(net/minecraft/class_1294.field_5917);
        if (o2 == null) goto L280;
        if (o2.method_5584() >= 40) goto L326;
        if (this.gaveHaste == 0) goto L326;
          L280:
        new net/minecraft/class_1293(net/minecraft/class_1294.field_5917, 200, ((java/lang/Integer) this.haste.get()).intValue() - 1, 0, 0, 0);
        dev/sober/modules/SpeedMine.mc.field_1724.method_6092(new net/minecraft/class_1293(net/minecraft/class_1294.field_5917, 200, ((java/lang/Integer) this.haste.get()).intValue() - 1, 0, 0, 0));
        this.gaveHaste = 1;
          L326:
        return;
    }
    
    private void removeHaste() {
            // stack=2 locals=1 len=15
        if (this.gaveHaste == 0) goto L34;
        if (dev/sober/modules/SpeedMine.mc.field_1724 == null) goto L34;
        dev/sober/modules/SpeedMine.mc.field_1724.method_6016(net/minecraft/class_1294.field_5917);
        this.gaveHaste = 0;
          L34:
        return;
    }
    
     String getInfoString() {
            // stack=4 locals=1 len=30
        switch (((dev/sober/modules/SpeedMine$Mode) this.mode.get()).ordinal()) {
          // (switch bodies unparsed)
        }
          L40:
        new java/lang/MatchException(null, null);
        throw new java/lang/MatchException(null, null);
          L50:
        goto L101;
          L68:
        goto L101;
          L86:
          L101:
        return [lambda: makeConcatWithConstants(java/lang/String.valueOf(this.haste.get()))];
    }
    
    private /*syn*/ boolean lambda$new$2() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/SpeedMine$Mode.Haste) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$1() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/SpeedMine$Mode.Finish) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    private /*syn*/ boolean lambda$new$0() {
            // stack=2 locals=1 len=9
        if (this.mode.get() != dev/sober/modules/SpeedMine$Mode.Damage) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
}
