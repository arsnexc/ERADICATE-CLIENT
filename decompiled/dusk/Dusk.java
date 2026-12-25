// === dusk/Dusk   (dusk/Dusk.class)
final class Dusk extends java/lang/Object {
    static final String[] titles;
    static final String[][] choices;
    static final int[] colors;
    static final boolean[] enabled;
    static final int[] modes;
    static Path path;
    static final String[] files;
    static int speed;
    static int strength;
    static Dusk$Finish finish;
    static final String[] info;
    
     void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static void install(ModuleManager moduleManager, Path path) {
            // stack=10 locals=6 len=180
        dusk/Dusk.path = path;
        new java/util/Properties();
        o2 = new java/util/Properties();
        /* new java/nio/file/LinkOption[] */
        if (java/nio/file/Files.isRegularFile(0, new array) == 0) goto L282;
        /* new java/nio/file/OpenOption[] */
        o3 = java/nio/file/Files.newInputStream(0, new array);
        o2.load(o3);
        dusk/Atmosphere.load(o2);
        dusk/SkyMotion.load(o2);
        dusk/Plates.load(o2);
        dusk/PlayerTools.load(o2);
        dusk/Cameras.load(o2);
        dusk/Wardrobe.load(o2);
        dusk/ItemGlow.load(o2);
        dusk/Wave.load(o2);
        dusk/Username.load(o2);
        dusk/Landing.load(o2);
        dusk/GlintFilter.load(o2);
        dusk/Dusk.speed = java/lang/Math.clamp((long) java/lang/Integer.parseInt(o2.getProperty('glint.speed', '100')), 0, 200);
        dusk/Dusk.strength = java/lang/Math.clamp((long) java/lang/Integer.parseInt(o2.getProperty('glint.strength', '100')), 0, 100);
        dusk/Dusk.finish = dusk/Dusk$Finish.valueOf(o2.getProperty('glint.texture', 'Galaxy'));
        goto L155;
        o4 = dusk/Dusk.path;
        dusk/Dusk.finish = dusk/Dusk$Finish.Galaxy;
          L155:
        o4 = 0;
          L158:
        if (o4 >= 7) goto L242;
        dusk/Dusk.enabled[o4] = java/lang/Boolean.parseBoolean(o2.getProperty(dusk/Dusk.titles[o4]));
        if (o4 != 2) goto L227;
        goto L232;
          L227:
          L232:
        o4[dusk/Landing.decode(java/lang/Integer.parseInt(o2.getProperty([lambda: makeConcatWithConstants(dusk/Dusk.titles[o4])], '0')), o4)] = java/lang/Math.floorMod(dusk/Dusk$Totem.values().length, dusk/Dusk$Pearl.count(o4));
        o4 += 1;
        goto L158;
          L242:
        if (o3 == null) goto L278;
        o3.close();
        goto L278;
        o4 = dusk/Dusk.modes;
        if (o3 == null) goto L275;
        o3.close();
        goto L275;
        o5 = dusk/Dusk.path;
        o4.addSuppressed(o5);
          L275:
        throw o4;
          L278:
        goto L282;
        o3 = <stack-empty>;
          L282:
        dusk/Dusk.add(moduleManager, 0, dusk/Dusk$Glint.values());
        dusk/Dusk.add(moduleManager, 1, dusk/Dusk$Sky.values());
        dusk/Dusk.add(moduleManager, 2, dusk/Dusk$Totem.values());
        dusk/Dusk.add(moduleManager, 3, dusk/Dusk$Pearl.values());
        dusk/Plates.add(moduleManager, 4, dusk/Dusk$Tags.values());
        dusk/Dusk.add(moduleManager, 5, dusk/Dusk$Skin.values());
        dusk/PlayerTools.register(moduleManager);
        dusk/Cameras.register(moduleManager);
        dusk/Wardrobe.register(moduleManager);
        dusk/ItemGlow.register(moduleManager);
        dusk/Wave.register(moduleManager);
        dusk/Fullbright.register(moduleManager);
        dusk/Atmosphere.register(moduleManager);
        return;
    }
    
    static int mode(int int) {
            // stack=2 locals=1 len=10
        if (dusk/Dusk.enabled[int] == 0) goto L16;
        goto L17;
          L16:
          L17:
        return 1;
    }
    
    static void save() {
            // stack=10 locals=4 len=108
        new java/util/Properties();
        o0 = new java/util/Properties();
        dusk/Atmosphere.save(o0);
        i1 = 0;
          L14:
        if (i1 >= 7) goto L75;
        o0.setProperty(dusk/Dusk.titles[i1], [lambda: makeConcatWithConstants(dusk/Dusk.enabled[i1])]);
        o0.setProperty([lambda: makeConcatWithConstants(dusk/Dusk.titles[i1])], [lambda: makeConcatWithConstants(dusk/Landing.encode(dusk/Dusk.modes[i1], i1))]);
        i1 += 1;
        goto L14;
          L75:
        dusk/SkyMotion.save(o0);
        dusk/Plates.save(o0);
        dusk/PlayerTools.save(o0);
        dusk/Cameras.save(o0);
        dusk/Wardrobe.save(o0);
        dusk/ItemGlow.save(o0);
        dusk/Wave.save(o0);
        dusk/Username.save(o0);
        dusk/Landing.save(o0);
        dusk/GlintFilter.save(o0);
        o0.setProperty('glint.speed', [lambda: makeConcatWithConstants(dusk/Dusk.speed)]);
        o0.setProperty('glint.strength', [lambda: makeConcatWithConstants(dusk/Dusk.strength)]);
        o0.setProperty('glint.texture', dusk/Dusk.finish.name());
        /* new java/nio/file/OpenOption[] */
        i1 = java/nio/file/Files.newOutputStream(0, new array);
        o0.store(i1, 'Dusk Visuals');
        if (i1 == null) goto L210;
        i1.close();
        goto L210;
        o2 = dusk/Dusk.path;
        if (i1 == null) goto L208;
        i1.close();
        goto L208;
        o3 = <stack-empty>;
        o2.addSuppressed(o3);
          L208:
        throw o2;
          L210:
        goto L221;
        i1 = <stack-empty>;
        java/lang/System.err.println(i1);
          L221:
        return;
    }
    
    static class_2960 item(class_2960 class_2960) {
            // stack=3 locals=3 len=47
        if (class_2960 == null) goto L17;
        if (class_2960.method_12836().equals('minecraft') != 0) goto L19;
          L17:
        return class_2960;
          L19:
        o1 = class_2960.method_12832();
        if (o1.equals('totem_of_undying') == 0) goto L38;
        goto L68;
          L38:
        if (o1.equals('ender_pearl') == 0) goto L52;
        goto L68;
          L52:
        if (o1.endsWith('_sword') == 0) goto L67;
        goto L68;
          L67:
          L68:
        i2 = 1;
        if (i2 < 0) goto L80;
        if (dusk/Dusk.mode(i2) >= 0) goto L82;
          L80:
        return class_2960;
          L82:
        return net/minecraft/class_2960.method_60655('dusk', [lambda: makeConcatWithConstants(i2, dusk/Dusk.mode(i2))]);
    }
    
    static String textureName() {
            // stack=2 locals=0 len=5
        return dusk/Dusk.files[dusk/Dusk.finish.ordinal()];
    }
    
    static class_2960 glintTexture(class_2960 class_2960) {
            // stack=2 locals=2 len=34
        if (dusk/LiveGlint.mode(0) < 0) goto L32;
        if (dusk/LiveGlint.mode(0) == 2) goto L32;
        if (class_2960 == null) goto L32;
        if (class_2960.method_12836().equals('minecraft') != 0) goto L34;
          L32:
        return class_2960;
          L34:
        o1 = class_2960.method_12832();
        if (o1.equals('textures/misc/enchanted_glint_item.png') != 0) goto L61;
        if (o1.equals('textures/misc/enchanted_glint_armor.png') != 0) goto L61;
        return class_2960;
          L61:
        return net/minecraft/class_2960.method_60655('dusk', [lambda: makeConcatWithConstants(dusk/Dusk.textureName())]);
    }
    
    static void add(ModuleManager moduleManager, int int, Enum[] enumArr) {
            // stack=5 locals=3 len=8
        new dusk/Dusk$Visual(int, enumArr);
        moduleManager.add(new dusk/Dusk$Visual(int, enumArr));
        return;
    }
    
    static void register(ModuleManager moduleManager) {
            // stack=3 locals=1 len=7
        dusk/Dusk.install(moduleManager, net/fabricmc/loader/api/FabricLoader.getInstance().getConfigDir().resolve('dusk-visuals.properties'));
        return;
    }
    
    static void <clinit>() {
            // stack=7 locals=0 len=530
        /* new java/lang/String[] */
        new array[0] = 'Custom Glint';
        new array[1] = 'Custom Sky';
        new array[2] = 'Custom Totems';
        new array[3] = 'Custom Pearls';
        new array[4] = 'Custom Name Tags';
        new array[5] = 'Custom Skins';
        new array[6] = 'Custom Weapons';
        dusk/Dusk.titles = new array;
        /* new [Ljava/lang/String;[] */
        /* new java/lang/String[] */
        new array[0] = 'All items';
        new array[1] = 'Swords only';
        new array[2] = 'No glint';
        0[3] = new array;
        /* new java/lang/String[] */
        new array[0] = '';
        new array[1] = '';
        new array[2] = '';
        1[3] = new array;
        /* new java/lang/String[] */
        new array[0] = 'Moth';
        new array[1] = 'Ember';
        new array[2] = 'Mint';
        new array[3] = 'Void Knight';
        new array[4] = 'Prism Shadow';
        new array[5] = 'Arctic Glow';
        new array[6] = 'Amethyst';
        new array[7] = 'Midnight';
        new array[8] = 'Rainbow Eyes';
        new array[9] = 'Dark Angel';
        new array[10] = 'Rose';
        new array[11] = 'Sunburst';
        new array[12] = 'Gold Mask';
        new array[13] = 'Cotton Candy';
        new array[14] = 'Red Alert';
        new array[15] = 'Glacier';
        new array[16] = 'Crimson';
        new array[17] = 'Silver Gilt';
        new array[18] = 'Moonstone';
        new array[19] = 'Batman';
        new array[20] = 'Holiday';
        new array[21] = 'Wire Cat';
        new array[22] = 'Blue Orbit';
        2[23] = new array;
        /* new java/lang/String[] */
        new array[0] = 'Purple';
        new array[1] = 'Amber';
        new array[2] = 'Arctic';
        3[3] = new array;
        /* new java/lang/String[] */
        new array[0] = 'Lilac';
        new array[1] = 'Coral';
        new array[2] = 'Aqua';
        4[3] = new array;
        /* new java/lang/String[] */
        new array[0] = 'Nightfall';
        new array[1] = 'Solar';
        new array[2] = 'Glacier';
        5[3] = new array;
        /* new java/lang/String[] */
        new array[0] = 'Amethyst';
        new array[1] = 'Sunfire';
        new array[2] = 'Frost';
        6[3] = new array;
        /* new java/lang/String[] */
        new array[0] = 'Rose Eclipse';
        new array[1] = 'Frostbite';
        new array[2] = 'Deep Sea';
        new array[3] = 'Black Gold';
        new array[4] = 'Dusk Rose';
        new array[5] = 'Pink Lemonade';
        new array[6] = 'Blue Ice';
        new array[7] = 'Snow Ghost';
        new array[8] = 'Ruby Glow';
        new array[9] = 'Lavender';
        new array[10] = 'Lilac Dawn';
        new array[11] = 'Hot Pink';
        new array[12] = 'Amethyst';
        new array[13] = 'Garnet';
        new array[14] = 'Purple';
        new array[15] = 'Orchid';
        new array[16] = 'Sky Blue';
        new array[17] = 'Sapphire';
        new array[18] = 'Copper';
        new array[19] = 'Blush';
        new array[20] = 'Ocean';
        new array[21] = 'Emerald';
        new array[22] = 'Aqua';
        new array[23] = 'Magenta';
        new array[24] = 'Peach';
        new array[25] = 'Honey';
        new array[26] = 'Ember';
        new array[27] = 'Purple Haze';
        new array[28] = 'Bubblegum';
        new array[29] = 'Cotton Candy';
        new array[30] = 'Glacier';
        new array[31] = 'Rainbow Eyes';
        new array[32] = 'Moonstone';
        new array[33] = 'Sunburst';
        new array[34] = 'Gold Mask';
        new array[35] = 'Holiday';
        new array[36] = 'Shadow Iris';
        new array[37] = 'Dark Ruby';
        2[38] = new array;
        new array[1] = dusk/Panorama.labels();
        dusk/Dusk.choices = new array;
        new prim array[0] = -4679169;
        new prim array[1] = -26511;
        new prim array[2] = -9834788;
        dusk/Dusk.colors = new prim array;
        dusk/Dusk.enabled = new prim array;
        dusk/Dusk.modes = new prim array;
        /* new java/lang/String[] */
        new array[0] = 'aqua';
        new array[1] = 'borealis_xxvi';
        new array[2] = 'copper';
        new array[3] = 'fancy';
        new array[4] = 'fire';
        new array[5] = 'galaxy';
        new array[6] = 'gamma';
        new array[7] = 'golden';
        new array[8] = 'ice';
        new array[9] = 'jade';
        new array[10] = 'mirror';
        new array[11] = 'pink';
        new array[12] = 'purple_default';
        new array[13] = 'rainbow';
        new array[14] = 'scarlet_crimson';
        new array[15] = 'shockblue';
        new array[16] = 'summer';
        new array[17] = 'sunset';
        dusk/Dusk.files = new array;
        dusk/Dusk.speed = 100;
        dusk/Dusk.strength = 100;
        dusk/Dusk.finish = dusk/Dusk$Finish.Galaxy;
        /* new java/lang/String[] */
        new array[0] = 'Choose which items show an enchantment shimmer.';
        new array[1] = 'Choose a sky color or a panoramic scene.';
        new array[2] = 'Choose a totem design.';
        new array[3] = 'Choose an ender pearl design.';
        new array[4] = 'Color player name tags.';
        new array[5] = 'Change your own skin on this client.';
        new array[6] = 'Choose a sword design.';
        dusk/Dusk.info = new array;
        dusk/Dusk$Pearl.labels(dusk/Dusk.choices);
        return;
    }
}
