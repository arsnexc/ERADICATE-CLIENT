package dev.sober.setting;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;

/**
 * Comma-separated block whitelist: stored like a string setting of block
 * registry ids, exposed to logic as a {@code Set<Block>}.
 */
public class BlockListSetting extends StringSetting {

    public BlockListSetting(String name, String description) {
        super(name, description, "");
    }

    public Set<Block> blocks() {
        Set<Block> result = new LinkedHashSet<>();
        String value = get();
        if (value == null || value.isBlank()) {
            return result;
        }
        for (String part : value.split(",")) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            Identifier id = Identifier.tryParse(trimmed);
            if (id != null) {
                Block block = BuiltInRegistries.BLOCK.getValue(id);
                if (block != null) {
                    result.add(block);
                }
            }
        }
        return result;
    }

    public boolean contains(Block block) {
        return blocks().contains(block);
    }

    @Override
    public BlockListSetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }
}
