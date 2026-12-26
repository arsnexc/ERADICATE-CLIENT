package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.FakeStats;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.PlayerScoreEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Lets FakeStats rewrite sidebar score values while the sidebar is built. */
@Mixin(PlayerScoreEntry.class)
public abstract class PlayerScoreEntryMixin {

    @ModifyReturnValue(method = "formatValue", at = @At("RETURN"))
    private Component eradicate$fakeStatsScore(Component original) {
        return FakeStats.applyScoreComponent(original);
    }
}
