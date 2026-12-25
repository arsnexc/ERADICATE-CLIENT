// === dev/sober/modules/ClickTp   (dev/sober/modules/ClickTp.class)
final class ClickTp extends dev/sober/module/BusModule {
    private static final double RAYCAST_DISTANCE;
    private static final double BLOCKS_PER_PACKET;
    private static final int MAX_PADDING_PACKETS;
    
     void <init>() {
            // stack=5 locals=1 len=7
        super('click-tp', 'Click TP', 'Teleports you to the block you click on.', dev/sober/module/ModuleCategory.MOVEMENT);
        return;
    }
    
     void onEnable() {
            // stack=4 locals=1 len=7
        this.on(dev/sober/event/impl/TickEvent.TYPE, dev/sober/event/Stage.POST, [lambda: accept(this)]);
        return;
    }
    
    private void onPostTick(TickEvent tickEvent) {
            // stack=11 locals=21 len=236
        o2 = net/minecraft/class_310.method_1551();
        o3 = o2.field_1724;
        o4 = o2.field_1687;
        if (o3 == null) goto L534;
        if (o4 == null) goto L534;
        if (o3.method_31548().method_7391().method_7976() != net/minecraft/class_1839.field_8952) goto L534;
        if (o2.field_1690.field_1904.method_1434() == 0) goto L534;
        o5 = o2.field_1773.method_19418();
        o6 = o5.method_71156();
        o7 = net/minecraft/class_243.method_1030(o5.method_19329(), o5.method_19330());
        o8 = ((dev/sober/modules/Freecam) dev/sober/module/ModuleRegistry.get(class dev/sober/modules/Freecam));
        if (o8 == null) goto L111;
        if (o8.isActive() == 0) goto L111;
        goto L112;
          L111:
          L112:
        i9 = 0;
        if (i9 == 0) goto L132;
        goto L136;
          L132:
          L136:
        o10 = o2.field_1765;
        if (o10 == null) goto L201;
        if (o10.method_17783() != net/minecraft/class_239$class_240.field_1331) goto L176;
        if (o3.method_7287(((net/minecraft/class_3966) o10).method_17782(), net/minecraft/class_1268.field_5808) == net/minecraft/class_1269.field_5811) goto L176;
        return;
          L176:
        if (o10.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L201;
        if ((o3.method_6047().method_7909() instanceof net/minecraft/class_1747) == 0) goto L201;
        return;
          L201:
        new net/minecraft/class_3959(o6, o6.method_1019(o7.method_1021(210.0)), net/minecraft/class_3959$class_3960.field_17559, net/minecraft/class_3959$class_242.field_1348, o3);
        o11 = o4.method_17742(new net/minecraft/class_3959(o6, o6.method_1019(o7.method_1021(210.0)), net/minecraft/class_3959$class_3960.field_17559, net/minecraft/class_3959$class_242.field_1348, o3));
        if (o11.method_17783() != net/minecraft/class_239$class_240.field_1332) goto L534;
        if (o11.method_17781() == 0) goto L286;
        if (i9 != 0) goto L286;
        o12 = ((dev/sober/modules/Freelook) dev/sober/module/ModuleRegistry.get(class dev/sober/modules/Freelook));
        if (o12 == null) goto L286;
        if (o12.isActive() == 0) goto L286;
        return;
          L286:
        o12 = o11.method_17777();
        o13 = o11.method_17780();
        if (o4.method_8320(o12).method_55781(o4, o3, o11) != net/minecraft/class_1269.field_5811) goto L534;
        o14 = o4.method_8320(o12);
        o15 = o14.method_26220(o4, o12);
        if (o15.method_1110() == 0) goto L360;
        o15 = o14.method_26218(o4, o12);
          L360:
        if (o15.method_1110() == 0) goto L372;
        goto L380;
          L372:
          L380:
        d16 = o15.method_1105(net/minecraft/class_2350$class_2351.field_11052);
        new net/minecraft/class_243((double) o12.method_10263() + 0.5 + (double) o13.method_10148(), (double) o12.method_10264() + d16, (double) o12.method_10260() + 0.5 + (double) o13.method_10165());
        o18 = new net/minecraft/class_243((double) o12.method_10263() + 0.5 + (double) o13.method_10148(), (double) o12.method_10264() + d16, (double) o12.method_10260() + 0.5 + (double) o13.method_10165());
        i19 = (int) java/lang/Math.ceil(o3.method_73189().method_1022(o18) / 10.0) - 1;
        if (i19 <= 19) goto L465;
        i19 = 0;
          L465:
        i20 = 0;
          L468:
        if (i20 >= i19) goto L497;
        new net/minecraft/class_2828$class_5911(1, 1);
        o3.field_3944.method_52787(new net/minecraft/class_2828$class_5911(1, 1));
        i20 += 1;
        goto L468;
          L497:
        new net/minecraft/class_2828$class_2829(o18.field_1352, o18.field_1351, o18.field_1350, 1, 1);
        o3.field_3944.method_52787(new net/minecraft/class_2828$class_2829(o18.field_1352, o18.field_1351, o18.field_1350, 1, 1));
        o3.method_33574(o18);
          L534:
        return;
    }
    
    private static class_239 pickFromCamera(class_746 class_746, class_638 class_638, class_243 class_243, class_243 class_2432) {
            // stack=8 locals=18 len=94
        d4 = class_746.method_55754();
        d6 = class_746.method_55755();
        d8 = java/lang/Math.max(d4, d6);
        d10 = d8 * d8;
        new net/minecraft/class_3959(class_243, class_243.method_1019(class_2432.method_1021(d8)), net/minecraft/class_3959$class_3960.field_17559, net/minecraft/class_3959$class_242.field_1348, class_746);
        o12 = class_638.method_17742(new net/minecraft/class_3959(class_243, class_243.method_1019(class_2432.method_1021(d8)), net/minecraft/class_3959$class_3960.field_17559, net/minecraft/class_3959$class_242.field_1348, class_746));
        d13 = o12.method_17784().method_1025(class_243);
        if (o12.method_17783() == net/minecraft/class_239$class_240.field_1333) goto L92;
        d10 = d13;
        d8 = java/lang/Math.sqrt(d13);
          L92:
        o15 = class_243.method_1019(class_2432.method_1021(d8));
        new net/minecraft/class_238(class_243, o15);
        o16 = new net/minecraft/class_238(class_243, o15).method_1014(1.0);
        o17 = net/minecraft/class_1675.method_18075(class_746, class_243, o15, o16, net/minecraft/class_1301.field_52443, d10);
        if (o17 == null) goto L177;
        if (Double.compare(o17.method_17784().method_1025(class_243), d13) >= 0) goto L177;
        if (o17.method_17784().method_24802(class_243, d6) == 0) goto L175;
        goto L176;
          L175:
          L176:
        return null;
          L177:
        if (o12.method_17784().method_24802(class_243, d4) == 0) goto L196;
        goto L197;
          L196:
          L197:
        return null;
    }
}
