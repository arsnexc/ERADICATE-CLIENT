package io.eradicate.client;

import io.eradicate.client.config.ConfigManager;
import io.eradicate.client.hud.EradiHud;
import io.eradicate.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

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
            dusk.Cameras.tick(client);
            EradiHud.tick();
        });

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("eradicate", "hud"),
                (graphics, deltaTracker) -> EradiHud.render(graphics));

        // World-space module rendering: collect this frame's esp-style
        // geometry through the level renderer's submit-node collector.
        LevelRenderEvents.COLLECT_SUBMITS.register(context -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null || mc.player == null || context.poseStack() == null) {
                return;
            }
            Vec3 cameraPos = context.levelState().cameraRenderState.pos;
            var pose = context.poseStack();
            dev.sober.render.Render3D render3D = new dev.sober.render.Render3D(context.submitNodeCollector());
            render3D.setCameraPos(cameraPos);
            pose.pushPose();
            pose.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);
            try {
                ModuleManager.renderAll(render3D);
                render3D.flush(pose);
            } finally {
                pose.popPose();
            }
        });

        // Always persist on the way out, even if the last change was missed.
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> ConfigManager.save());
    }
}
