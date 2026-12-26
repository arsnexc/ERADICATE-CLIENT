package io.eradicate.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.sober.modules.FakeStats;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.PlayerTeam;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Lets FakeStats rewrite sidebar entry names while the sidebar is built. */
@Mixin(PlayerTeam.class)
public abstract class PlayerTeamNameMixin {

    @ModifyReturnValue(method = "formatNameForTeam", at = @At("RETURN"))
    private static Component eradicate$fakeStatsName(Component original) {
        return FakeStats.applyNameComponent(original);
    }
}
