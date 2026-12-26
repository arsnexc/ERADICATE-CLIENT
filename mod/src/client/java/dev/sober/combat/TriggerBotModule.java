package dev.sober.combat;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.ItemSetting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;

/**
 * Attack a valid target under the crosshair after a randomized hit delay,
 * gated by left-click, held item, food/shield in hand, ascending state,
 * same-target, entity type, skip list, shield facing and crit conditions.
 */
public final class TriggerBotModule extends SoberModule {

    private final BoolSetting onLeftClick;
    private final BoolSetting checkShield;
    private final BoolSetting onlyCrit;
    private final BoolSetting whileAscending;
    private final BoolSetting allEntities;
    private final BoolSetting samePlayer;
    private final BoolSetting onlyItem;
    private final RangeOption hitDelay;
    private final ItemSetting item;
    private int cooldown;
    private Entity lastAttackedTarget;

    public TriggerBotModule() {
        super("Trigger Bot", "Attack a valid target under the crosshair");
        group("Options");
        onLeftClick = flag("On left click", false);
        group("Timing");
        hitDelay = range("Hit delay", 20.0, 1.0, 9.0, 11.0);
        group("Options");
        checkShield = flag("Check shield", false);
        onlyCrit = flag("Only crit", false);
        whileAscending = flag("While ascending", false);
        allEntities = flag("All entities", false);
        samePlayer = flag("Same player", false);
        onlyItem = flag("Only item", false);
        item = item("Item", Items.DIAMOND_SWORD);
        excluded = text("Skip players");
    }

    private boolean mousePressed(int button) {
        return GLFW.glfwGetMouseButton(mc.getWindow().handle(), button) == GLFW.GLFW_PRESS;
    }

    private static boolean foodOrShield(ItemStack stack) {
        return stack.getItem().getDefaultInstance().has(DataComponents.FOOD)
                || stack.getItem() instanceof ShieldItem;
    }

    /** True when you are behind the target (its shield faces away). */
    private boolean behindShield(Player target) {
        Vec3 toPlayer = target.position().subtract(mc.player.position()).normalize();
        double yaw = Math.toRadians(target.getYRot());
        double pitch = Math.toRadians(target.getXRot());
        Vec3 facing = new Vec3(
                -Math.sin(yaw) * Math.cos(pitch), -Math.sin(pitch), Math.cos(yaw) * Math.cos(pitch)).normalize();
        return facing.dot(toPlayer) < 0.0;
    }

    @Override
    public void tick(Action action) {
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (mc.gui.screen() != null || mc.player == null || mc.gameMode == null) {
            return;
        }
        Player player = mc.player;
        if (onlyItem.get() && !player.getMainHandItem().is(item.getItem())) {
            return;
        }
        if (onLeftClick.get() && !mousePressed(GLFW.GLFW_MOUSE_BUTTON_LEFT)) {
            return;
        }
        if ((foodOrShield(player.getMainHandItem()) || foodOrShield(player.getOffhandItem()))
                && mousePressed(GLFW.GLFW_MOUSE_BUTTON_RIGHT)) {
            return;
        }
        if (!whileAscending.get()) {
            boolean risingIntoAir = !player.onGround()
                    && player.getDeltaMovement().y > 0.0
                    && !player.isInWater()
                    && !mc.level.getBlockState(player.blockPosition().below()).is(Blocks.WATER);
            if (risingIntoAir) {
                return;
            }
            if (!player.onGround() && player.fallDistance <= 0.0) {
                return;
            }
        }
        if (!(mc.hitResult instanceof EntityHitResult entityHit)) {
            return;
        }
        Entity target = entityHit.getEntity();
        if (samePlayer.get() && lastAttackedTarget != null && target != lastAttackedTarget) {
            return;
        }
        if (!(target instanceof Player || target instanceof Mob || allEntities.get())) {
            return;
        }
        if (target instanceof Player targetPlayer) {
            if (skip(targetPlayer)) {
                return;
            }
            if (checkShield.get() && targetPlayer.isBlocking() && !behindShield(targetPlayer)) {
                return;
            }
        }
        if (onlyCrit.get() && player.fallDistance <= 0.0) {
            return;
        }
        mc.gameMode.attack(player, target);
        player.swing(InteractionHand.MAIN_HAND);
        lastAttackedTarget = target;
        cooldown = hitDelay.sampleInt();
    }

    @Override
    public void attack(Action action) {
        if (!mousePressed(GLFW.GLFW_MOUSE_BUTTON_LEFT)) {
            action.cancel();
        }
    }
}
