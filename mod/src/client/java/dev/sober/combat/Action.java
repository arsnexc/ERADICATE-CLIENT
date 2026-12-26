package dev.sober.combat;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Combat hook event object: the targeted entity (for margin/pop style
 * hooks), the vanilla callback being modified, and a cancel flag the
 * dispatcher reads back.
 */
public class Action {

    public Entity entity;
    public CallbackInfoReturnable<?> callback;
    public boolean cancelled;

    public void cancel() {
        cancelled = true;
    }
}
