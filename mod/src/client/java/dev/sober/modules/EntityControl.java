package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.modules.entitycontrol.EntityControlVehicleHook;
import dev.sober.setting.lite.BooleanSetting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

/**
 * Lets you control rideable entities without a saddle: boats, horses,
 * camels, pigs, striders, nautiluses and happy ghasts can each be enabled
 * or excluded, with optional saddle spoofing, max jump and yaw locking to
 * your view. Cancel Server Packets drops server velocity updates
 * (needs the packet hook; queried via {@link #shouldCancelServerPacket}).
 */
public final class EntityControl extends Module {

    public static EntityControl active;

    private final BooleanSetting boats;
    private final BooleanSetting horses;
    private final BooleanSetting camels;
    private final BooleanSetting pigs;
    private final BooleanSetting striders;
    private final BooleanSetting nautiluses;
    private final BooleanSetting happyGhasts;
    private final BooleanSetting spoofSaddle;
    private final BooleanSetting maxJump;
    private final BooleanSetting lockYaw;
    private final BooleanSetting cancelServerPackets;

    public EntityControl() {
        super("entity-control", "Entity Control", "Lets you control rideable entities without a saddle.", Category.MOVEMENT);
        boats = addSetting("boats", new BooleanSetting("Boats", true));
        horses = addSetting("horses", new BooleanSetting("Horses", true));
        camels = addSetting("camels", new BooleanSetting("Camels", true));
        pigs = addSetting("pigs", new BooleanSetting("Pigs", true));
        striders = addSetting("striders", new BooleanSetting("Striders", true));
        nautiluses = addSetting("nautiluses", new BooleanSetting("Nautiluses", true));
        happyGhasts = addSetting("happy-ghasts", new BooleanSetting("Happy Ghasts", true));
        spoofSaddle = addSetting("spoof-saddle", new BooleanSetting("Spoof Saddle", false));
        maxJump = addSetting("max-jump", new BooleanSetting("Max Jump", true));
        lockYaw = addSetting("lock-yaw", new BooleanSetting("Lock Yaw", true));
        cancelServerPackets = addSetting("cancel-server-packets", new BooleanSetting("Cancel Server Packets", false));
    }

    @Override
    public boolean persistEnabled() {
        return false;
    }

    @Override
    public void onEnable() {
        active = this;
        EntityControlVehicleHook.refresh();
    }

    @Override
    public void onDisable() {
        active = null;
        EntityControlVehicleHook.refresh();
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        Entity vehicle = mc.player.getVehicle();
        if (vehicle != null && locksYaw(vehicle)) {
            vehicle.setYRot(mc.player.getYRot());
        }
    }

    public boolean shouldCancelServerPacket(Packet<?> packet) {
        return cancelServerPackets.get() && packet instanceof ClientboundSetEntityMotionPacket;
    }

    public static boolean spoofSaddle() {
        EntityControl current = active;
        return current != null && current.spoofSaddle.get();
    }

    public static boolean maxJump() {
        EntityControl current = active;
        return current != null && current.maxJump.get();
    }

    public boolean locksYaw(Entity entity) {
        return lockYaw.get() && isTarget(entity);
    }

    private boolean isTarget(Entity entity) {
        if (entity instanceof AbstractBoat) {
            return boats.get();
        }
        String path = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getPath();
        return switch (path) {
            case "horse", "donkey", "mule", "zombie_horse", "skeleton_horse" -> horses.get();
            case "camel", "camel_husk" -> camels.get();
            case "pig" -> pigs.get();
            case "strider" -> striders.get();
            case "nautilus", "zombie_nautilus" -> nautiluses.get();
            case "happy_ghast" -> happyGhasts.get();
            default -> false;
        };
    }
}
