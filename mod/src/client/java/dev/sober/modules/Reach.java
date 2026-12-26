package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.IntSetting;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

/**
 * Lets you hit players and reach blocks from further away: transient
 * modifiers on the entity/block interaction range attributes, in tenths of
 * a block. The original's statics ({@link #entityExtra} / {@link #blockExtra})
 * feed its reach hooks; the modifiers here produce the same reach directly.
 */
public final class Reach extends Module {

    private static final Identifier ENTITY_ID = Identifier.fromNamespaceAndPath("eradicate", "reach_entity");
    private static final Identifier BLOCK_ID = Identifier.fromNamespaceAndPath("eradicate", "reach_block");

    private static Reach instance;

    private final IntSetting entity;
    private final IntSetting block;

    public Reach() {
        super("Reach", "Lets you hit players and reach blocks from further away.", Category.MOVEMENT);
        entity = add(new IntSetting("Entity Reach", "Extra reach for hitting players and mobs, in tenths of a block.", 5, 0, 30));
        block = add(new IntSetting("Block Reach", "Extra reach for breaking and placing blocks, in tenths of a block.", 5, 0, 30));
        instance = this;
    }

    private static Reach active(Player player) {
        if (instance == null || !instance.isEnabled() || player == null || player != mc.player) {
            return null;
        }
        return instance;
    }

    /** Extra entity reach in blocks for the local player, or 0. */
    public static double entityExtra(Player player) {
        Reach self = active(player);
        return self != null ? self.entity.intValue() / 10.0 : 0.0;
    }

    /** Extra block reach in blocks for the local player, or 0. */
    public static double blockExtra(Player player) {
        Reach self = active(player);
        return self != null ? self.block.intValue() / 10.0 : 0.0;
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }
        apply(mc.player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE), ENTITY_ID, entity.intValue() / 10.0);
        apply(mc.player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE), BLOCK_ID, block.intValue() / 10.0);
    }

    private static void apply(AttributeInstance instanceAttr, Identifier id, double amount) {
        if (instanceAttr == null) {
            return;
        }
        instanceAttr.removeModifier(id);
        if (amount != 0.0) {
            instanceAttr.addTransientModifier(new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_VALUE));
        }
    }

    private void clearModifiers() {
        if (mc.player == null) {
            return;
        }
        AttributeInstance entityAttr = mc.player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (entityAttr != null) {
            entityAttr.removeModifier(ENTITY_ID);
        }
        AttributeInstance blockAttr = mc.player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE);
        if (blockAttr != null) {
            blockAttr.removeModifier(BLOCK_ID);
        }
    }

    @Override
    public void onDisable() {
        clearModifiers();
    }

    @Override
    public void onGameLeft() {
        clearModifiers();
    }

    @Override
    public String getInfoString() {
        return String.format("+%.1f", entity.intValue() / 10.0);
    }
}
