package io.eradicate.client.mixin;

import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the tab-list header/footer text (used for server detection). */
@Mixin(PlayerTabOverlay.class)
public interface PlayerTabListAccessor {

    @Accessor("header")
    Component eradicate$getHeader();

    @Accessor("footer")
    Component eradicate$getFooter();
}
