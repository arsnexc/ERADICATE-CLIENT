// === dev/sober/modules/FakeStats   (dev/sober/modules/FakeStats.class)
 class FakeStats extends dev/sober/module/Module {
    private static FakeStats instance;
    private static final String SMALL;
    private static final int LINES;
    private final Setting money;
    private final Setting shards;
    private final Setting kills;
    private final Setting deaths;
    private final Setting playtime;
    private final Setting lineNumbers;
    private final Setting moneyLine;
    private final Setting shardsLine;
    private final Setting killsLine;
    private final Setting deathsLine;
    private final Setting playtimeLine;
    private final List stats;
    private final String[] scoreValues;
    
     void <init>() {
            // stack=13 locals=1 len=233
        super('Fake Stats', 'Changes your money, shards, kills, deaths and playtime on the scoreboard. Only you see it.', dev/sober/module/Category.DONUT);
        this.group('Values');
        new dev/sober/setting/StringSetting('Money', 'Money shown on the scoreboard, for example 25.4B. Empty keeps your real money.', '');
        this.money = this.add(new dev/sober/setting/StringSetting('Money', 'Money shown on the scoreboard, for example 25.4B. Empty keeps your real money.', '')).onChanged([lambda: accept(this)]);
        new dev/sober/setting/StringSetting('Shards', 'Shards shown on the scoreboard. Empty keeps your real shards.', '');
        this.shards = this.add(new dev/sober/setting/StringSetting('Shards', 'Shards shown on the scoreboard. Empty keeps your real shards.', '')).onChanged([lambda: accept(this)]);
        new dev/sober/setting/StringSetting('Kills', 'Kills shown on the scoreboard. Empty keeps your real kills.', '');
        this.kills = this.add(new dev/sober/setting/StringSetting('Kills', 'Kills shown on the scoreboard. Empty keeps your real kills.', '')).onChanged([lambda: accept(this)]);
        new dev/sober/setting/StringSetting('Deaths', 'Deaths shown on the scoreboard. Empty keeps your real deaths.', '');
        this.deaths = this.add(new dev/sober/setting/StringSetting('Deaths', 'Deaths shown on the scoreboard. Empty keeps your real deaths.', '')).onChanged([lambda: accept(this)]);
        new dev/sober/setting/StringSetting('Playtime', 'Playtime shown on the scoreboard, for example 30d 4h. Empty keeps your real playtime.', '');
        this.playtime = this.add(new dev/sober/setting/StringSetting('Playtime', 'Playtime shown on the scoreboard, for example 30d 4h. Empty keeps your real playtime.', '')).onChanged([lambda: accept(this)]);
        this.group('Lines');
        new dev/sober/setting/BoolSetting('Show Line Numbers', 'Writes the line number in front of every scoreboard line, so you know which number to pick below. Turn it off again afterwards.', 0);
        this.lineNumbers = this.add(new dev/sober/setting/BoolSetting('Show Line Numbers', 'Writes the line number in front of every scoreboard line, so you know which number to pick below. Turn it off again afterwards.', 0));
        this.moneyLine = this.add(dev/sober/modules/FakeStats.line('Money Line', 'money'));
        this.shardsLine = this.add(dev/sober/modules/FakeStats.line('Shards Line', 'shards'));
        this.killsLine = this.add(dev/sober/modules/FakeStats.line('Kills Line', 'kills'));
        this.deathsLine = this.add(dev/sober/modules/FakeStats.line('Deaths Line', 'deaths'));
        this.playtimeLine = this.add(dev/sober/modules/FakeStats.line('Playtime Line', 'playtime'));
        /* new java/lang/String[] */
        new array[0] = 'money';
        new array[1] = 'balance';
        new array[2] = 'bal';
        new array[3] = 'coins';
        this.money = new dev/sober/modules/FakeStats$Stat(this.moneyLine, 4, new array, 1);
        /* new java/lang/String[] */
        new array[0] = 'shards';
        new array[1] = 'shard';
        this.shards = new dev/sober/modules/FakeStats$Stat(this.shardsLine, 2, new array, 2);
        /* new java/lang/String[] */
        new array[0] = 'kills';
        new array[1] = 'kill';
        this.kills = new dev/sober/modules/FakeStats$Stat(this.killsLine, 2, new array, 3);
        /* new java/lang/String[] */
        new array[0] = 'deaths';
        new array[1] = 'death';
        this.deaths = new dev/sober/modules/FakeStats$Stat(this.deathsLine, 2, new array, 4);
        /* new java/lang/String[] */
        new array[0] = 'playtime';
        new array[1] = 'play time';
        new array[2] = 'time played';
        this.playtime = new dev/sober/modules/FakeStats$Stat(this.playtimeLine, 3, new array, 5);
        new dev/sober/modules/FakeStats$Stat{}.stats = java/util/List.of(new dev/sober/modules/FakeStats$Stat{}, new dev/sober/modules/FakeStats$Stat{}, new dev/sober/modules/FakeStats$Stat{}, new dev/sober/modules/FakeStats$Stat{}, new dev/sober/modules/FakeStats$Stat{});
        /* new java/lang/String[] */
        17.scoreValues = new array;
        dev/sober/modules/FakeStats.instance = this;
        return;
    }
    
    private static IntSetting line(String s, String s2) {
            // stack=7 locals=2 len=10
        new dev/sober/modules/FakeStats$1(s, [lambda: makeConcatWithConstants(s2)], 0, 0, 15);
        return new dev/sober/modules/FakeStats$1(s, [lambda: makeConcatWithConstants(s2)], 0, 0, 15);
    }
    
    private void changed(String s) {
            // stack=2 locals=2 len=12
        if (s == null) goto L23;
        if (s.isBlank() != 0) goto L23;
        if (this.isActive() != 0) goto L23;
        this.setEnabled(1);
          L23:
        return;
    }
    
    static void beginSidebar() {
            // stack=2 locals=1 len=9
        o0 = dev/sober/modules/FakeStats.instance;
        if (o0 == null) goto L16;
        java/util/Arrays.fill(o0.scoreValues, null);
          L16:
        return;
    }
    
    static class_2561 applyLine(int int, class_2561 class_2561) {
            // stack=3 locals=17 len=146
        o2 = dev/sober/modules/FakeStats.instance;
        if (o2 == null) goto L332;
        if (class_2561 == null) goto L332;
        if (o2.isActive() == 0) goto L332;
        if (int < 1) goto L332;
        if (int > 15) goto L332;
        o3 = class_2561;
        o4 = class_2561.getString();
        o5 = dev/sober/modules/FakeStats.normalize(o4);
        i6 = dev/sober/util/DonutUtils.onDonut();
        o7 = o2.stats.iterator();
          L63:
        if (o7.hasNext() == 0) goto L288;
        o8 = ((dev/sober/modules/FakeStats$Stat) o7.next());
        o9 = ((java/lang/String) o8.value().get()).trim();
        if (o9.isEmpty() != 0) goto L285;
        i10 = ((java/lang/Integer) o8.line().get()).intValue();
        i11 = 1;
        if (i10 != 0) goto L223;
        o12 = o8.labels();
        i13 = o12.length;
        i14 = 0;
          L148:
        if (i14 >= i13) goto L195;
        o15 = o12[i14];
        i16 = dev/sober/modules/FakeStats.indexOfWord(o5, o15);
        if (i16 < 0) goto L189;
        i11 = i16 + o15.length();
        goto L195;
          L189:
        i14 += 1;
        goto L148;
          L195:
        if (i11 >= 0) goto L244;
        if (i6 == 0) goto L63;
        if (o8.donutLine() == int) goto L217;
        goto L63;
          L217:
        i11 = 0;
        goto L244;
          L223:
        if (i10 == int) goto L232;
        goto L63;
          L232:
        i11 = dev/sober/modules/FakeStats.labelEnd(o5, o8.labels());
          L244:
        o12 = dev/sober/modules/FakeStats.valueStart(o4, java/lang/Math.max(0, i11));
        if (o12 >= 0) goto L273;
        o2.scoreValues[int] = o9;
        goto L288;
          L273:
        o3 = dev/sober/modules/FakeStats.replace(class_2561, o12, o9);
        goto L288;
          L285:
        goto L63;
          L288:
        if (((java/lang/Boolean) o2.lineNumbers.get()).booleanValue() == 0) goto L330;
        o3 = net/minecraft/class_2561.method_43473().method_10852(net/minecraft/class_2561.method_43470([lambda: makeConcatWithConstants(int)]).method_27692(net/minecraft/class_124.field_1080)).method_10852(o3);
          L330:
        return o3;
          L332:
        return class_2561;
    }
    
    static class_2561 applyScore(int int, class_2561 class_2561) {
            // stack=2 locals=5 len=38
        o2 = dev/sober/modules/FakeStats.instance;
        if (o2 == null) goto L71;
        if (class_2561 == null) goto L71;
        if (o2.isActive() == 0) goto L71;
        if (int < 1) goto L71;
        if (int > 15) goto L71;
        o3 = o2.scoreValues[int];
        if (o3 == null) goto L69;
        if (class_2561.getString().isBlank() != 0) goto L69;
        o4 = dev/sober/modules/FakeStats.firstStyle(class_2561);
        return net/minecraft/class_2561.method_43470(o3).method_10862(o4);
          L69:
        return class_2561;
          L71:
        return class_2561;
    }
    
    private static int labelEnd(String s, String[] stringArr) {
            // stack=2 locals=7 len=29
        o2 = stringArr;
        i3 = o2.length;
        i4 = 0;
          L8:
        if (i4 >= i3) goto L48;
        o5 = o2[i4];
        i6 = dev/sober/modules/FakeStats.indexOfWord(s, o5);
        if (i6 < 0) goto L42;
        return i6 + o5.length();
          L42:
        i4 += 1;
        goto L8;
          L48:
        return 0;
    }
    
    private static int indexOfWord(String s, String s2) {
            // stack=3 locals=6 len=54
        i2 = 0;
          L2:
        i3 = s.indexOf(s2, i2);
        if (i3 >= 0) goto L15;
        return 1;
          L15:
        if (i3 == 0) goto L32;
        if (java/lang/Character.isLetter(s.charAt(i3 - 1)) != 0) goto L36;
          L32:
        goto L37;
          L36:
          L37:
        i4 = 0;
        if (i3 + s2.length() >= s.length()) goto L68;
        if (java/lang/Character.isLetter(s.charAt(i3 + s2.length())) != 0) goto L72;
          L68:
        goto L73;
          L72:
          L73:
        i5 = 0;
        if (i4 == 0) goto L87;
        if (i5 == 0) goto L87;
        return i3;
          L87:
        i2 = i3 + 1;
        goto L2;
    }
    
    private static String normalize(String s) {
            // stack=3 locals=5 len=37
        new java/lang/StringBuilder(s.length());
        o1 = new java/lang/StringBuilder(s.length());
        i2 = 0;
          L14:
        if (i2 >= s.length()) goto L65;
        i3 = s.charAt(i2);
        i4 = 'ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ'.indexOf(i3);
        if (i4 < 0) goto L51;
        goto L55;
          L51:
          L55:
        (char) 97 + i4.append(java/lang/Character.toLowerCase(i3));
        i2 += 1;
        goto L14;
          L65:
        return o1.toString();
    }
    
    private static int valueStart(String s, int int) {
            // stack=3 locals=4 len=41
        i2 = int;
          L2:
        if (i2 >= s.length()) goto L29;
        if (java/lang/Character.isDigit(s.charAt(i2)) == 0) goto L23;
        return i2;
          L23:
        i2 += 1;
        goto L2;
          L29:
        i2 = s.indexOf(58, int);
        if (i2 < 0) goto L72;
        i3 = i2 + 1;
          L45:
        if (i3 >= s.length()) goto L72;
        if (java/lang/Character.isWhitespace(s.charAt(i3)) != 0) goto L66;
        return i3;
          L66:
        i3 += 1;
        goto L45;
          L72:
        return 1;
    }
    
    private static class_2583 firstStyle(class_2561 class_2561) {
            // stack=4 locals=2 len=23
        /* new net/minecraft/class_2583[] */
        new array[0] = null;
        o1 = new array;
        class_2561.method_27658([lambda: accept(o1)], net/minecraft/class_2583.field_24360);
        if (o1[0] != null) goto L37;
        goto L40;
          L37:
          L40:
        return o1[0];
    }
    
    private static class_2561 replace(class_2561 class_2561, int int, String s) {
            // stack=4 locals=12 len=83
        new java/util/ArrayList();
        o3 = new java/util/ArrayList();
        new java/util/ArrayList();
        o4 = new java/util/ArrayList();
        class_2561.method_27658([lambda: accept(o3, o4)], net/minecraft/class_2583.field_24360);
        o5 = net/minecraft/class_2561.method_43473();
        i6 = 0;
        i7 = 0;
          L46:
        if (i7 >= o4.size()) goto L182;
        o8 = ((java/lang/String) o4.get(i7));
        o9 = ((net/minecraft/class_2583) o3.get(i7));
        i10 = i6 + o8.length();
        if (i10 <= int) goto L156;
        i11 = java/lang/Math.max(0, int - i6);
        if (i11 <= 0) goto L138;
        o5.method_10852(net/minecraft/class_2561.method_43470(o8.substring(0, i11)).method_10862(o9));
          L138:
        o5.method_10852(net/minecraft/class_2561.method_43470(s).method_10862(o9));
        return o5;
          L156:
        o5.method_10852(net/minecraft/class_2561.method_43470(o8).method_10862(o9));
        i6 = i10;
        i7 += 1;
        goto L46;
          L182:
        return class_2561;
    }
    
     String getInfoString() {
            // stack=1 locals=4 len=28
        i1 = 0;
        o2 = this.stats.iterator();
          L12:
        if (o2.hasNext() == 0) goto L53;
        o3 = ((dev/sober/modules/FakeStats$Stat) o2.next());
        if (((java/lang/String) o3.value().get()).isBlank() != 0) goto L50;
        i1 += 1;
          L50:
        goto L12;
          L53:
        if (i1 != 0) goto L61;
        goto L65;
          L61:
          L65:
        return java/lang/String.valueOf(i1);
    }
    
    private static /*syn*/ Optional lambda$replace$1(List list, List list2, class_2583 class_2583, String s) {
            // stack=2 locals=4 len=10
        list.add(class_2583);
        list2.add(s);
        return java/util/Optional.empty();
    }
    
    private static /*syn*/ Optional lambda$firstStyle$0(class_2583[] class_2583Arr, class_2583 class_2583, String s) {
            // stack=3 locals=3 len=13
        if (s.isEmpty() != 0) goto L17;
        if (class_2583Arr[0] != null) goto L17;
        class_2583Arr[0] = class_2583;
          L17:
        return java/util/Optional.empty();
    }
}
