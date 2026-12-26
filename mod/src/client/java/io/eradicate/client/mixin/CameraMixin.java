package io.eradicate.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import dusk.Cameras;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Places the camera for Freecam (free position) and Freelook (orbiting the
 * player at the animated distance, wall-clipped unless Through Walls is
 * on), replacing the vanilla camera update while either module is active.
 */
@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Shadow
    protected abstract void setPosition(Vec3 pos);

    @Shadow
    protected abstract void move(float x, float y, float z);

    @Shadow
    protected abstract double getMaxZoom(double distance);

    @Inject(method = "update", at = @At("HEAD"), cancellable = true)
    private void eradicate$moveCamera(BlockGetter area, Entity focusedEntity,
                                      boolean thirdPerson, boolean inverseView,
                                      float tickDelta, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (focusedEntity != mc.player) {
            return;
        }
        Freecam fly = Cameras.fly();
        if (fly.isActive()) {
            setRotation(fly.yaw(), fly.pitch());
            setPosition(fly.update());
            ci.cancel();
            return;
        }
        Freelook look = Cameras.look();
        if (look.isActive() || look.exiting()) {
            setRotation(look.yaw(), look.pitch());
            double x = Mth.lerp(tickDelta, focusedEntity.xo, focusedEntity.getX());
            double y = Mth.lerp(tickDelta, focusedEntity.yo, focusedEntity.getY())
                    + focusedEntity.getEyeHeight();
            double z = Mth.lerp(tickDelta, focusedEntity.zo, focusedEntity.getZ());
            setPosition(new Vec3(x, y, z));
            float dist = (float) look.distance();
            float clipped = look.throughWalls() ? dist : (float) getMaxZoom(dist);
            move(-clipped, 0.0f, 0.0f);
            ci.cancel();
        }
    }
}
