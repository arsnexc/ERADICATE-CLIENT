package dev.sober.combat;

import dev.sober.setting.BlockListSetting;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ItemSetting;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Filter missed attacks and block swings: cancels the attack swing when
 * aiming at air (if Air is on) or at a non-whitelisted block (if Blocks is
 * on), optionally only while holding the configured item.
 */
public final class NoHitDelayModule extends SoberModule {

    private final BoolSetting onlyItem;
    private final ItemSetting item;
    private final BoolSetting air;
    private final BoolSetting blocks;
    private final BlockListSetting whitelist;

    public NoHitDelayModule() {
        super("No Hit Delay", "Filter missed attacks and block swings");
        group("Options");
        onlyItem = flag("Only item", true);
        item = item("Item", Items.NETHERITE_SWORD);
        air = flag("Air", true);
        blocks = flag("Blocks", false);
        whitelist = blocks("Allowed blocks");
    }

    private boolean matchesItem() {
        if (mc.player == null) {
            return false;
        }
        return !onlyItem.get() || mc.player.getMainHandItem().is(item.getItem());
    }

    private boolean cancelBlockAction() {
        if (!blocks.get()) {
            return false;
        }
        if (whitelist.blocks().isEmpty()) {
            return true;
        }
        if (mc.level == null) {
            return true;
        }
        if (mc.hitResult instanceof BlockHitResult blockHit) {
            return !whitelist.contains(mc.level.getBlockState(blockHit.getBlockPos()).getBlock());
        }
        return true;
    }

    @Override
    public void attack(Action action) {
        if (!matchesItem() || mc.hitResult == null) {
            return;
        }
        if (mc.hitResult.getType() == HitResult.Type.MISS) {
            if (air.get()) {
                action.cancel();
            }
        } else if (cancelBlockAction()) {
            action.cancel();
        }
    }

    @Override
    public void mine(Action action) {
        if (!matchesItem() || mc.hitResult == null) {
            return;
        }
        if (mc.hitResult.getType() == HitResult.Type.BLOCK && cancelBlockAction()) {
            action.cancel();
        }
    }
}
