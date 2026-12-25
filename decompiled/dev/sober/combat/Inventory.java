// === dev/sober/combat/Inventory   (dev/sober/combat/Inventory.class)
final class Inventory extends java/lang/Object {
    
    private void <init>() {
            // stack=1 locals=1 len=3
        super();
        return;
    }
    
    static boolean selectHotbarItem(class_310 class_310, class_1792 class_1792) {
            // stack=1 locals=2 len=3
        return dev/sober/combat/InventoryUtils.selectHotbarItem(class_1792);
    }
    
    static class_1735 focusedSlot(class_465 class_465) {
            // stack=1 locals=1 len=4
        return ((dev/sober/combat/mix/SlotAccess) class_465).sober$focusedSlot();
    }
}
