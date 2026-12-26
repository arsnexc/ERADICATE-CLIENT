package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.core.Direction;

/**
 * Teleports you to the block you click on (creative only): while holding
 * the use key, raycast 210 blocks; a usable crosshair block is interacted
 * with instead, and holding a block item suppresses the teleport. The jump
 * is padded with on-ground move packets (one per 10 blocks, up to 19) before
 * the position packet and the local snap.
 */
public final class ClickTp extends Module {

    private static final double RAYCAST_DISTANCE = 210.0;
    private static final double BLOCKS_PER_PACKET = 10.0;
    private static final int MAX_PADDING_PACKETS = 20;

    public ClickTp() {
        super("Click TP", "Teleports you to the block you click on.", Category.MOVEMENT);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.level == null || mc.options == null || mc.gameMode == null) {
            return;
        }
        if (mc.gameMode.getPlayerMode() != GameType.CREATIVE) {
            return;
        }
        if (!mc.options.keyUse.isDown()) {
            return;
        }
        if (mc.hitResult instanceof BlockHitResult crosshair) {
            BlockState crosshairState = mc.level.getBlockState(crosshair.getBlockPos());
            if (crosshairState.useItemOn(mc.player, InteractionHand.MAIN_HAND, crosshair) == InteractionResult.SUCCESS) {
                return;
            }
            if (mc.player.getMainHandItem().getItem() instanceof BlockItem) {
                return;
            }
        }
        Vec3 eye = mc.player.getEyePosition();
        Vec3 look = mc.player.getViewVector(1.0f);
        Vec3 end = eye.add(look.scale(RAYCAST_DISTANCE));
        BlockHitResult clip = mc.level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, mc.player));
        if (clip.getType() != HitResult.Type.BLOCK) {
            return;
        }
        var pos = clip.getBlockPos();
        Direction face = clip.getDirection();
        BlockState state = mc.level.getBlockState(pos);
        VoxelShape shape = state.getCollisionShape(mc.level, pos);
        if (shape.isEmpty()) {
            shape = state.getVisualShape(mc.level, pos);
        }
        double topY = pos.getY() + (shape.isEmpty() ? 1.0 : shape.max(Direction.Axis.Y));
        Vec3 target = new Vec3(
                pos.getX() + 0.5 + face.getStepX(),
                topY,
                pos.getZ() + 0.5 + face.getStepZ());
        if (mc.getConnection() == null) {
            return;
        }
        double distance = mc.player.position().distanceTo(target);
        int padding = (int) Math.ceil(distance / BLOCKS_PER_PACKET) - 1;
        if (padding >= MAX_PADDING_PACKETS) {
            padding = 0;
        }
        if (padding < 0) {
            padding = 0;
        }
        for (int i = 0; i < padding; i++) {
            mc.getConnection().send(new ServerboundMovePlayerPacket.StatusOnly(true, true));
        }
        mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(target.x, target.y, target.z, true, true));
        mc.player.setPos(target.x, target.y, target.z);
    }
}
