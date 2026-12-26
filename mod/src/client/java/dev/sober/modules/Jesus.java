package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Walk on liquids and powder snow like Jesus. Water/lava surfaces become
 * solid (unless a Dip setting says otherwise: burning, sneaking, falling
 * fast, or — for lava — being safely fire-resistant), and while in liquid
 * your vertical velocity is pinned so you ride the surface. The collision
 * and fluid hooks live in the Jesus* mixins; without them only the bobbing
 * applies.
 */
public final class Jesus extends Module {

    public static Jesus active;

    private static final double ASCEND_SPEED = 0.11;

    private final BooleanSetting powderSnow;
    private final ModeSetting waterMode;
    private final BooleanSetting dipIfBurning;
    private final BooleanSetting dipOnSneakWater;
    private final BooleanSetting dipOnFallWater;
    private final NumberSetting dipFallHeightWater;
    private final ModeSetting lavaMode;
    private final BooleanSetting dipIfFireResistant;
    private final BooleanSetting dipOnSneakLava;
    private final BooleanSetting dipOnFallLava;
    private final NumberSetting dipFallHeightLava;

    private int ascending = 10;
    private boolean inBubbleColumn;

    public Jesus() {
        super("jesus", "Jesus", "Walk on liquids and powder snow like Jesus.", Category.MOVEMENT);
        powderSnow = addSetting("powder-snow", new BooleanSetting("Powder Snow", true));
        waterMode = addSetting("water-mode", new ModeSetting("Water Mode", "Solid", "Solid", "Ignore"));
        dipIfBurning = addSetting("dip-if-burning", new BooleanSetting("Dip If Burning", true));
        dipOnSneakWater = addSetting("water-dip-on-sneak", new BooleanSetting("Water Dip On Sneak", true));
        dipOnFallWater = addSetting("water-dip-on-fall", new BooleanSetting("Water Dip On Fall", true));
        dipFallHeightWater = addSetting("water-dip-fall-height", new NumberSetting("Water Dip Fall Height", 4.0f, 1.0f, 255.0f).step(1.0f));
        lavaMode = addSetting("lava-mode", new ModeSetting("Lava Mode", "Solid", "Solid", "Ignore"));
        dipIfFireResistant = addSetting("dip-if-resistant", new BooleanSetting("Dip If Resistant", true));
        dipOnSneakLava = addSetting("lava-dip-on-sneak", new BooleanSetting("Lava Dip On Sneak", true));
        dipOnFallLava = addSetting("lava-dip-on-fall", new BooleanSetting("Lava Dip On Fall", true));
        dipFallHeightLava = addSetting("lava-dip-fall-height", new NumberSetting("Lava Dip Fall Height", 4.0f, 1.0f, 255.0f).step(1.0f));
        dipIfBurning.visibleWhen(() -> waterMode.get().equals("Solid"));
        dipOnSneakWater.visibleWhen(() -> waterMode.get().equals("Solid"));
        dipOnFallWater.visibleWhen(() -> waterMode.get().equals("Solid"));
        dipFallHeightWater.visibleWhen(() -> waterMode.get().equals("Solid") && dipOnFallWater.get());
        dipIfFireResistant.visibleWhen(() -> lavaMode.get().equals("Solid"));
        dipOnSneakLava.visibleWhen(() -> lavaMode.get().equals("Solid"));
        dipOnFallLava.visibleWhen(() -> lavaMode.get().equals("Solid"));
        dipFallHeightLava.visibleWhen(() -> lavaMode.get().equals("Solid") && dipOnFallLava.get());
    }

    @Override
    public void onEnable() {
        inBubbleColumn = false;
        active = this;
    }

    @Override
    public void onDisable() {
        active = null;
        inBubbleColumn = false;
    }

    @Override
    public void onTick() {
        boolean wasInBubbleColumn = inBubbleColumn;
        inBubbleColumn = false;
        Player player = mc.player;
        if (player == null || mc.level == null || player.isPassenger()) {
            return;
        }
        if (player.isInWater() && !waterShouldBeSolid(player)) {
            return;
        }
        if (player.isInLava() && !lavaShouldBeSolid(player)) {
            return;
        }
        if (wasInBubbleColumn) {
            if (mc.options.keyJump.isDown() && player.getDeltaMovement().y < ASCEND_SPEED) {
                setVelocityY(player, ASCEND_SPEED);
            }
            return;
        }
        if (player.isInWater() || player.isInLava()) {
            setVelocityY(player, ASCEND_SPEED);
            ascending = 0;
            return;
        }
        BlockState above = mc.level.getBlockState(player.blockPosition().above());
        boolean drag = above.is(Blocks.BUBBLE_COLUMN) || above.is(Blocks.KELP) || above.is(Blocks.KELP_PLANT);
        if (ascending == 0) {
            setVelocityY(player, ASCEND_SPEED);
        } else if (ascending == 1 && !drag) {
            setVelocityY(player, 0.0);
        }
        ascending++;
    }

    private static void setVelocityY(Entity entity, double y) {
        var velocity = entity.getDeltaMovement();
        entity.setDeltaMovement(velocity.x, y, velocity.z);
    }

    private boolean waterShouldBeSolid(Player player) {
        if (player.isSpectator() || player.getAbilities().flying) {
            return false;
        }
        if (player.getVehicle() instanceof AbstractBoat) {
            return false;
        }
        if (Fly.active != null) {
            return false;
        }
        if (dipIfBurning.get() && player.isOnFire()) {
            return false;
        }
        if (dipOnSneakWater.get() && mc.options.keyShift.isDown()) {
            return false;
        }
        if (dipOnFallWater.get() && player.fallDistance > (int) dipFallHeightWater.get()) {
            return false;
        }
        return waterMode.get().equals("Solid");
    }

    private boolean lavaShouldBeSolid(Player player) {
        if (player.isSpectator() || player.getAbilities().flying) {
            return false;
        }
        if (player.getVehicle() instanceof AbstractMinecart) {
            return false;
        }
        if (!lavaMode.get().equals("Solid")) {
            return false;
        }
        if (isLavaDangerous(player)) {
            return true;
        }
        if (dipOnSneakLava.get() && mc.options.keyShift.isDown()) {
            return false;
        }
        if (dipOnFallLava.get() && player.fallDistance > (int) dipFallHeightLava.get()) {
            return false;
        }
        return true;
    }

    private boolean isLavaDangerous(Player player) {
        if (!dipIfFireResistant.get()) {
            return true;
        }
        MobEffectInstance effect = player.getEffect(MobEffects.FIRE_RESISTANCE);
        if (effect == null) {
            return true;
        }
        return effect.getDuration() <= 300 * player.getMaxHealth();
    }

    /** Used by the fluid hook: should this fluid be standable right now? */
    public boolean canWalkOnFluid(Fluid fluid) {
        Player player = mc.player;
        if (player == null || player.isSpectator()) {
            return false;
        }
        if (fluid == Fluids.WATER || fluid == Fluids.FLOWING_WATER) {
            return waterShouldBeSolid(player);
        }
        if (fluid == Fluids.LAVA || fluid == Fluids.FLOWING_LAVA) {
            return lavaShouldBeSolid(player);
        }
        return false;
    }

    /** Used by the collision hook: solidify the liquid surface layer. */
    public VoxelShape collisionShape(BlockGetter level, BlockState state, net.minecraft.core.BlockPos pos, VoxelShape original) {
        FluidState fluid = state.getFluidState();
        if (fluid.isEmpty()) {
            return original;
        }
        if (level != mc.level) {
            return original;
        }
        Player player = mc.player;
        if (player == null) {
            return original;
        }
        boolean water = state.is(Blocks.WATER) || fluid.is(Fluids.WATER) || fluid.is(Fluids.FLOWING_WATER);
        boolean lava = state.is(Blocks.LAVA) || fluid.is(Fluids.LAVA) || fluid.is(Fluids.FLOWING_LAVA);
        if (water && player.isInWater() && waterShouldBeSolid(player) && pos.getY() <= player.getY() - 1.0) {
            return Shapes.block();
        }
        if (lava && player.isInLava() && lavaShouldBeSolid(player)
                && (isLavaDangerous(player) || pos.getY() <= player.getY() - 1.0)) {
            return Shapes.block();
        }
        return original;
    }

    public boolean canWalkOnPowderSnow() {
        return powderSnow.get();
    }

    public void markInBubbleColumn() {
        inBubbleColumn = true;
    }
}
