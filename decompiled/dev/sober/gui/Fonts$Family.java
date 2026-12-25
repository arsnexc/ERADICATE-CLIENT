// === dev/sober/gui/Fonts$Family   (dev/sober/gui/Fonts$Family.class)
final enum class Fonts$Family extends java/lang/Enum {
    static final enum Fonts$Family Geist;
    static final enum Fonts$Family Ubuntu;
    static final enum Fonts$Family Xuong;
    static final enum Fonts$Family Inter;
    static final enum Fonts$Family Roboto;
    static final enum Fonts$Family Montserrat;
    static final enum Fonts$Family SourceSans;
    static final enum Fonts$Family Nunito;
    static final enum Fonts$Family Isometra;
    static final enum Fonts$Family RobotoMono;
    static final enum Fonts$Family Consolas;
    static final enum Fonts$Family EduQLDHand;
    static final enum Fonts$Family BlackOpsOne;
    static final enum Fonts$Family Caveat;
    static final enum Fonts$Family Minecraft;
    static final enum Fonts$Family Unifont;
    private final String title;
    private final float scale;
    private final String key;
    private final String[] files;
    private final class_11719$class_11721[] weights;
    private final class_11719$class_11721[] large;
    private static final /*syn*/ Fonts$Family[] $VALUES;
    
    static Fonts$Family[] values() {
            // stack=1 locals=0 len=4
        return (([Ldev/sober/gui/Fonts$Family;) dev/sober/gui/Fonts$Family.$VALUES.clone());
    }
    
    static Fonts$Family valueOf(String s) {
            // stack=2 locals=1 len=5
        return ((dev/sober/gui/Fonts$Family) java/lang/Enum.valueOf(class dev/sober/gui/Fonts$Family, s));
    }
    
    private /*vararg*/ void <init>(String s, int int, String s2, float float, String s3, String[] stringArr) {
            // stack=8 locals=8 len=66
        super(s, int);
        /* new net/minecraft/class_11719$class_11721[] */
        dev/sober/gui/Fonts$Weight.values().length.weights = new array;
        /* new net/minecraft/class_11719$class_11721[] */
        dev/sober/gui/Fonts$Weight.values().length.large = new array;
        this.title = s2;
        this.scale = float;
        this.key = s3;
        this.files = stringArr;
        if (s3 == null) goto L137;
        i7 = 0;
          L59:
        if (i7 >= this.weights.length) goto L137;
        new net/minecraft/class_11719$class_11721(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s3, stringArr[i7])]));
        this.weights[i7] = new net/minecraft/class_11719$class_11721(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s3, stringArr[i7])]));
        new net/minecraft/class_11719$class_11721(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s3, stringArr[i7])]));
        this.large[i7] = new net/minecraft/class_11719$class_11721(net/minecraft/class_2960.method_60655('sober', [lambda: makeConcatWithConstants(s3, stringArr[i7])]));
        i7 += 1;
        goto L59;
          L137:
        return;
    }
    
     float scale() {
            // stack=1 locals=1 len=3
        return this.scale;
    }
    
     class_11719$class_11721 large(Fonts$Weight fontsWeight) {
            // stack=2 locals=2 len=6
        return this.large[fontsWeight.ordinal()];
    }
    
     boolean custom() {
            // stack=2 locals=1 len=9
        if (this.weights[0] == null) goto L13;
        goto L14;
          L13:
          L14:
        return 0;
    }
    
     boolean hasWeights() {
            // stack=4 locals=1 len=21
        if (this.custom() == 0) goto L35;
        if (this.weights[0].equals(this.weights[this.weights.length - 1]) != 0) goto L35;
        goto L36;
          L35:
          L36:
        return 0;
    }
    
     class_11719$class_11721 font(Fonts$Weight fontsWeight) {
            // stack=2 locals=2 len=6
        return this.weights[fontsWeight.ordinal()];
    }
    
     String file(Fonts$Weight fontsWeight) {
            // stack=3 locals=2 len=14
        if (this.key != null) goto L11;
        goto L29;
          L11:
          L29:
        return [lambda: makeConcatWithConstants(this.key, this.files[fontsWeight.ordinal()])];
    }
    
     String toString() {
            // stack=1 locals=1 len=3
        return this.title;
    }
    
    private static /*syn*/ Fonts$Family[] $values() {
            // stack=4 locals=0 len=67
        /* new dev/sober/gui/Fonts$Family[] */
        new array[0] = dev/sober/gui/Fonts$Family.Geist;
        new array[1] = dev/sober/gui/Fonts$Family.Ubuntu;
        new array[2] = dev/sober/gui/Fonts$Family.Xuong;
        new array[3] = dev/sober/gui/Fonts$Family.Inter;
        new array[4] = dev/sober/gui/Fonts$Family.Roboto;
        new array[5] = dev/sober/gui/Fonts$Family.Montserrat;
        new array[6] = dev/sober/gui/Fonts$Family.SourceSans;
        new array[7] = dev/sober/gui/Fonts$Family.Nunito;
        new array[8] = dev/sober/gui/Fonts$Family.Isometra;
        new array[9] = dev/sober/gui/Fonts$Family.RobotoMono;
        new array[10] = dev/sober/gui/Fonts$Family.Consolas;
        new array[11] = dev/sober/gui/Fonts$Family.EduQLDHand;
        new array[12] = dev/sober/gui/Fonts$Family.BlackOpsOne;
        new array[13] = dev/sober/gui/Fonts$Family.Caveat;
        new array[14] = dev/sober/gui/Fonts$Family.Minecraft;
        new array[15] = dev/sober/gui/Fonts$Family.Unifont;
        return new array;
    }
    
    static void <clinit>() {
            // stack=11 locals=0 len=403
        /* new java/lang/String[] */
        new array[0] = 'medium';
        new array[1] = 'medium';
        new array[2] = 'semibold';
        new array[3] = 'semibold';
        'Geist' = new dev/sober/gui/Fonts$Family(0, 'Geist', 0.9800000190734863, 'geist', 4, new array);
        dev/sober/gui/Fonts$Family.Geist = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'medium';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'Ubuntu' = new dev/sober/gui/Fonts$Family(1, 'Ubuntu', 1.0f, 'ubuntu', 4, new array);
        dev/sober/gui/Fonts$Family.Ubuntu = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'regular';
        new array[3] = 'regular';
        'Xuong' = new dev/sober/gui/Fonts$Family(2, 'Xuong', 1.0f, 'xuong', 4, new array);
        dev/sober/gui/Fonts$Family.Xuong = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'Inter' = new dev/sober/gui/Fonts$Family(3, 'Inter', 0.9599999785423279, 'inter', 4, new array);
        dev/sober/gui/Fonts$Family.Inter = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'medium';
        new array[2] = 'bold';
        new array[3] = 'black';
        'Roboto' = new dev/sober/gui/Fonts$Family(4, 'Roboto', 0.9850000143051147, 'roboto', 4, new array);
        dev/sober/gui/Fonts$Family.Roboto = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'medium';
        new array[2] = 'bold';
        new array[3] = 'black';
        'Montserrat' = new dev/sober/gui/Fonts$Family(5, 'Montserrat', 0.9800000190734863, 'montserrat', 4, new array);
        dev/sober/gui/Fonts$Family.Montserrat = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'semibold';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'SourceSans' = new dev/sober/gui/Fonts$Family(6, 'Source Sans', 1.059999942779541, 'sourcesans', 4, new array);
        dev/sober/gui/Fonts$Family.SourceSans = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'regular';
        new array[3] = 'regular';
        'Nunito' = new dev/sober/gui/Fonts$Family(7, 'Nunito', 1.0149999856948853, 'nunito', 4, new array);
        dev/sober/gui/Fonts$Family.Nunito = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'regular';
        new array[3] = 'regular';
        'Isometra' = new dev/sober/gui/Fonts$Family(8, 'Isometra', 0.8700000047683716, 'isometra', 4, new array);
        dev/sober/gui/Fonts$Family.Isometra = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'medium';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'RobotoMono' = new dev/sober/gui/Fonts$Family(9, 'Roboto Mono', 0.9850000143051147, 'robotomono', 4, new array);
        dev/sober/gui/Fonts$Family.RobotoMono = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'Consolas' = new dev/sober/gui/Fonts$Family(10, 'Consolas', 1.0750000476837158, 'consolas', 4, new array);
        dev/sober/gui/Fonts$Family.Consolas = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'EduQLDHand' = new dev/sober/gui/Fonts$Family(11, 'Edu QLD Hand', 1.0199999809265137, 'eduqldhand', 4, new array);
        dev/sober/gui/Fonts$Family.EduQLDHand = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'regular';
        new array[3] = 'regular';
        'BlackOpsOne' = new dev/sober/gui/Fonts$Family(12, 'Black Ops One', 1.0299999713897705, 'blackopsone', 4, new array);
        dev/sober/gui/Fonts$Family.BlackOpsOne = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        new array[0] = 'regular';
        new array[1] = 'regular';
        new array[2] = 'bold';
        new array[3] = 'bold';
        'Caveat' = new dev/sober/gui/Fonts$Family(13, 'Caveat', 1.25, 'caveat', 4, new array);
        dev/sober/gui/Fonts$Family.Caveat = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        'Minecraft' = new dev/sober/gui/Fonts$Family(14, 'Minecraft', 1.0f, null, 0, new array);
        dev/sober/gui/Fonts$Family.Minecraft = new dev/sober/gui/Fonts$Family{};
        /* new java/lang/String[] */
        'Unifont' = new dev/sober/gui/Fonts$Family(15, 'Unifont', 1.0f, null, 0, new array);
        dev/sober/gui/Fonts$Family.Unifont = new dev/sober/gui/Fonts$Family{};
        dev/sober/gui/Fonts$Family.$VALUES = dev/sober/gui/Fonts$Family.$values();
        return;
    }
}
