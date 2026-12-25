package io.eradicate.client;

import io.eradicate.client.config.ConfigManager;
import io.eradicate.client.hud.EradiHud;
import io.eradicate.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;

/**
 * Client entrypoint. Wires the generated module catalogue, keybinds, the
 * ClickGUI open key, the HUD layer and JSON config persistence into
 * Fabric's client lifecycle. Purely client-side.
 */
public class EradicateClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModuleManager.applySeedDefaults();
        ModuleManager.registerKeybinds();
        KeybindManager.registerOpenKey();
        ConfigManager.load();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            KeybindManager.onClientTick(client);
            ModuleManager.tickAll();
            EradiHud.tick();
        });

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("eradicate", "hud"),
                (graphics, deltaTracker) -> EradiHud.render(graphics));

        // Always persist on the way out, even if the last change was missed.
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> ConfigManager.save());
    }
}
