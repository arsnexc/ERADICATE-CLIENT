package io.eradicate.client.mixin;

import dusk.CreamyKeys;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Feeds raw key presses/releases to Creamy Keys. */
@Mixin(KeyboardHandler.class)
public abstract class KeyboardSoundMixin {

    @Inject(method = "keyPress", at = @At("HEAD"))
    private void eradicate$creamyKey(long handle, int action, KeyEvent event, CallbackInfo ci) {
        CreamyKeys.onKey(event.key(), action);
    }
}
