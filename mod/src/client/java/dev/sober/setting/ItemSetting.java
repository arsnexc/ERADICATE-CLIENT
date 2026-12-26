package dev.sober.setting;

import io.eradicate.client.module.Setting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

/**
 * Original {@code ItemSetting(name, description, defaultItem[, filter])}:
 * the value is the item's registry id (what the GUI/config store), exposed
 * to logic as an {@link Item} via {@link #getItem()}.
 */
public class ItemSetting extends Setting.TextSetting {

    private final Predicate<Item> filter;

    public ItemSetting(String name, String description, Item def) {
        this(name, description, def, null);
    }

    public ItemSetting(String name, String description, Item def, Predicate<Item> filter) {
        super(name, description, "", idOf(def), "", true);
        this.filter = filter;
    }

    private static String idOf(Item item) {
        if (item == null) {
            return "";
        }
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        return id == null ? "" : id.toString();
    }

    public Item getItem() {
        String value = get();
        if (value == null || value.isEmpty()) {
            return Items.AIR;
        }
        try {
            return BuiltInRegistries.ITEM.get(Identifier.parse(value))
                    .map(holder -> holder.value())
                    .orElse(Items.AIR);
        } catch (RuntimeException e) {
            return Items.AIR;
        }
    }

    public ItemSetting visible(BooleanSupplier visible) {
        setVisible(visible);
        return this;
    }

    @Override
    public void set(String value) {
        if (filter != null && value != null && !value.isEmpty()) {
            try {
                Item item = BuiltInRegistries.ITEM.get(Identifier.parse(value))
                        .map(holder -> holder.value())
                        .orElse(null);
                if (item == null || !filter.test(item)) {
                    return;
                }
            } catch (RuntimeException e) {
                return;
            }
        }
        super.set(value);
        fireChanged();
    }
}
