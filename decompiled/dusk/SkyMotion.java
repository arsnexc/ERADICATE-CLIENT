// === dusk/SkyMotion   (dusk/SkyMotion.class)
final class SkyMotion extends java/lang/Object {
    static boolean clouds;
    static int brightness;
    static boolean enabled;
    static boolean meteors;
    static int speed;
    static long prev;
    static double time;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean hideClouds() {
            // stack=1 locals=0 len=9
        if (dusk/SkyMotion.clouds != 0) goto L17;
        if (dusk/Dusk.mode(1) < 0) goto L17;
        goto L18;
          L17:
          L18:
        return 0;
    }
    
    static float light() {
            // stack=2 locals=0 len=5
        return (float) dusk/SkyMotion.brightness * 0.009999999776482582;
    }
    
    static int tint(int int) {
            // stack=4 locals=3 len=34
        if (dusk/SkyMotion.brightness != 100) goto L10;
        return int;
          L10:
        i1 = int & -16777216;
        i2 = 0;
          L17:
        if (i2 >= 24) goto L55;
        i1 = i1 | java/lang/Math.min(255, java/lang/Math.round((float) int >>> i2 & 255 * dusk/SkyMotion.light())) << i2;
        i2 += 8;
        goto L17;
          L55:
        return i1;
    }
    
    static BoolSetting cloudOption() {
            // stack=5 locals=1 len=13
        new dev/sober/setting/BoolSetting('Minecraft Clouds', 'Off hides only blocky clouds. On follows Minecraft video settings.', dusk/SkyMotion.clouds);
        o0 = new dev/sober/setting/BoolSetting('Minecraft Clouds', 'Off hides only blocky clouds. On follows Minecraft video settings.', dusk/SkyMotion.clouds);
        o0.onChanged([lambda: accept()]);
        return o0;
    }
    
    static IntSetting brightnessOption() {
            // stack=7 locals=1 len=15
        new dev/sober/setting/IntSetting('Brightness', 'Sky brightness in percent. 100 restores the original colors.', dusk/SkyMotion.brightness, 0, 200);
        o0 = new dev/sober/setting/IntSetting('Brightness', 'Sky brightness in percent. 100 restores the original colors.', dusk/SkyMotion.brightness, 0, 200);
        o0.onChanged([lambda: accept()]);
        return o0;
    }
    
    static void load(Properties properties) {
            // stack=5 locals=2 len=47
        dusk/SkyMotion.clouds = java/lang/Boolean.parseBoolean(properties.getProperty('sky.minecraftClouds', 'false'));
        dusk/SkyMotion.brightness = java/lang/Math.max(0, java/lang/Math.min(200, java/lang/Integer.parseInt(properties.getProperty('sky.brightness', '100'))));
        goto L47;
        o1 = <stack-empty>;
        dusk/SkyMotion.brightness = 100;
          L47:
        dusk/SkyMotion.enabled = java/lang/Boolean.parseBoolean(properties.getProperty('sky.animations', 'true'));
        dusk/SkyMotion.meteors = java/lang/Boolean.parseBoolean(properties.getProperty('sky.meteors', 'true'));
        dusk/SkyMotion.speed = java/lang/Math.max(0, java/lang/Math.min(300, java/lang/Integer.parseInt(properties.getProperty('sky.speed', '100'))));
        goto L108;
        o1 = <stack-empty>;
        dusk/SkyMotion.speed = 100;
          L108:
        return;
    }
    
    static void save(Properties properties) {
            // stack=3 locals=1 len=31
        properties.setProperty('sky.minecraftClouds', [lambda: makeConcatWithConstants(dusk/SkyMotion.clouds)]);
        properties.setProperty('sky.brightness', [lambda: makeConcatWithConstants(dusk/SkyMotion.brightness)]);
        properties.setProperty('sky.animations', [lambda: makeConcatWithConstants(dusk/SkyMotion.enabled)]);
        properties.setProperty('sky.speed', [lambda: makeConcatWithConstants(dusk/SkyMotion.speed)]);
        properties.setProperty('sky.meteors', [lambda: makeConcatWithConstants(dusk/SkyMotion.meteors)]);
        return;
    }
    
    static BoolSetting animations() {
            // stack=5 locals=1 len=13
        new dev/sober/setting/BoolSetting('Animations', 'Animate the ten panoramic skies. Turn off to freeze the scene.', dusk/SkyMotion.enabled);
        o0 = new dev/sober/setting/BoolSetting('Animations', 'Animate the ten panoramic skies. Turn off to freeze the scene.', dusk/SkyMotion.enabled);
        o0.onChanged([lambda: accept()]);
        return o0;
    }
    
    static BoolSetting stars() {
            // stack=5 locals=1 len=13
        new dev/sober/setting/BoolSetting('Shooting Stars', 'Meteor trails in the night skies.', dusk/SkyMotion.meteors);
        o0 = new dev/sober/setting/BoolSetting('Shooting Stars', 'Meteor trails in the night skies.', dusk/SkyMotion.meteors);
        o0.onChanged([lambda: accept()]);
        return o0;
    }
    
    static IntSetting rate() {
            // stack=7 locals=1 len=15
        new dev/sober/setting/IntSetting('Speed', 'Animation speed in percent. 100 is normal, 0 pauses motion.', dusk/SkyMotion.speed, 0, 300);
        o0 = new dev/sober/setting/IntSetting('Speed', 'Animation speed in percent. 100 is normal, 0 pauses motion.', dusk/SkyMotion.speed, 0, 300);
        o0.onChanged([lambda: accept()]);
        return o0;
    }
    
    static double tick(long long) {
            // stack=6 locals=4 len=32
        l2 = long - dusk/SkyMotion.prev;
        // lcmp dusk/SkyMotion.prev <=> 0L
        if (cmp == 0) goto L52;
        if (dusk/SkyMotion.enabled == 0) goto L52;
        // lcmp l2 <=> 0L
        if (cmp <= 0) goto L52;
        // lcmp l2 <=> 1000000000
        if (cmp >= 0) goto L52;
        dusk/SkyMotion.time = dusk/SkyMotion.time + (double) l2 * 1e-11 * (double) dusk/SkyMotion.speed;
          L52:
        dusk/SkyMotion.prev = long;
        return dusk/SkyMotion.time;
    }
    
    private static /*syn*/ void lambda$rate$4(Integer integer) {
            // stack=1 locals=1 len=5
        dusk/SkyMotion.speed = integer.intValue();
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ void lambda$stars$3(Boolean boolean) {
            // stack=1 locals=1 len=5
        dusk/SkyMotion.meteors = boolean.booleanValue();
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ void lambda$animations$2(Boolean boolean) {
            // stack=1 locals=1 len=5
        dusk/SkyMotion.enabled = boolean.booleanValue();
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ void lambda$brightnessOption$1(Integer integer) {
            // stack=1 locals=1 len=5
        dusk/SkyMotion.brightness = integer.intValue();
        dusk/Dusk.save();
        return;
    }
    
    private static /*syn*/ void lambda$cloudOption$0(Boolean boolean) {
            // stack=1 locals=1 len=5
        dusk/SkyMotion.clouds = boolean.booleanValue();
        dusk/Dusk.save();
        return;
    }
    
    static void <clinit>() {
            // stack=1 locals=0 len=11
        dusk/SkyMotion.clouds = 0;
        dusk/SkyMotion.brightness = 100;
        dusk/SkyMotion.enabled = 1;
        dusk/SkyMotion.meteors = 1;
        dusk/SkyMotion.speed = 100;
        return;
    }
}
