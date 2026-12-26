package dev.sober.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.DonutUtils;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Snipes cheap items from the auction house. Manual mode keeps refreshing the
 * /ah GUI; Api mode polls the DonutSMP API and only opens /ah on a hit.
 * Supports enchantment requirements/blacklist, a max price, quick-buy,
 * optional auto-resell and a Discord webhook for every sniped item.
 */
public final class AuctionSniper extends Module {

    private static final String API_URL = "https://api.donutsmp.net/v1/auction/list/1";

    private record Purchase(Item item, String name, int count, double price,
                            int countBefore, int timeout) {
    }

    private final ItemSetting item;
    private final StringSetting enchantments;
    private final StringSetting blacklist;
    private final StringSetting maxPrice;
    private final ModeSetting mode;
    private final BooleanSetting quickBuy;
    private final NumberSetting refreshDelay;
    private final NumberSetting buyDelay;
    private final StringSetting apiKey;
    private final NumberSetting apiRefreshRate;
    private final BooleanSetting apiNotifications;
    private final BooleanSetting autoResell;
    private final StringSetting resellPrice;
    private final StringSetting webhook;
    private final HttpClient http;

    private int wait;
    private boolean readyToBuy;
    private boolean apiQuerying;
    private long lastApiQuery;
    private String apiSeller;
    private int apiStep = 1;
    private Purchase purchase;
    private boolean resellQueued;
    private int resellTimeout;

    public AuctionSniper() {
        super("Auction Sniper", "Snipes cheap items from the auction house.", Category.DONUT);
        item = add(new ItemSetting("Item", "Item to snipe (item id, e.g. elytra).", Items.ELYTRA));
        enchantments = addSetting(new StringSetting("Enchantments", ""));
        blacklist = addSetting(new StringSetting("Blacklist", ""));
        maxPrice = addSetting(new StringSetting("Max Price", "1k"));
        mode = addSetting(new ModeSetting("Mode", "Manual", "Manual", "Api"));
        quickBuy = addSetting(new BooleanSetting("Quick Buy", false));
        refreshDelay = addSetting(new NumberSetting("Refresh Delay", 2.0f, 0.0f, 100.0f));
        buyDelay = addSetting(new NumberSetting("Buy Delay", 2.0f, 0.0f, 100.0f));
        apiKey = addSetting(new StringSetting("Api Key", ""));
        apiRefreshRate = addSetting(new NumberSetting("Api Refresh Rate", 250.0f, 10.0f, 5000.0f));
        apiNotifications = addSetting(new BooleanSetting("Api Notifications", true));
        autoResell = addSetting(new BooleanSetting("Auto Resell", false));
        resellPrice = addSetting(new StringSetting("Resell Price", "1k"));
        webhook = addSetting(new StringSetting("Webhook Url", ""));
        refreshDelay.visibleWhen(() -> mode.get().equals("Manual"));
        apiKey.visibleWhen(() -> mode.get().equals("Api"));
        apiRefreshRate.visibleWhen(() -> mode.get().equals("Api"));
        apiNotifications.visibleWhen(() -> mode.get().equals("Api"));
        resellPrice.visibleWhen(autoResell::get);
        http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    }

    @Override
    public void onEnable() {
        wait = 0;
        readyToBuy = false;
        apiQuerying = false;
        lastApiQuery = 0;
        apiSeller = null;
        apiStep = 1;
        purchase = null;
        resellQueued = false;
        if (item.getItem() == Items.ELYTRA) {
            error("Select an item first.");
            setEnabled(false);
            return;
        }
        if (DonutUtils.parsePrice(maxPrice.get()) < 0) {
            error("Invalid max price.");
            setEnabled(false);
        }
    }

    @Override
    public void onTick() {
        trackPurchase();
        if (resellQueued) {
            if (handleResell()) {
                return;
            }
        }
        if (wait > 0) {
            wait--;
            return;
        }
        if (mode.get().equals("Api")) {
            tickApi();
        } else {
            tickManual();
        }
    }

    private void tickManual() {
        if (mc.player.containerMenu instanceof ChestMenu chest) {
            if (chest.getRowCount() == 6) {
                handleAuctionList(chest);
            } else if (chest.getRowCount() == 3) {
                handleConfirm(chest);
            }
            return;
        }
        StringBuilder command = new StringBuilder(item.getItem().getDescription().getString());
        for (ResourceLocation id : enchantmentIds(enchantments.get())) {
            command.append(' ').append(id.getPath().replace('_', ' '));
        }
        DonutUtils.command("ah " + command);
        wait = 20;
    }

    private void tickApi() {
        if (apiSeller != null) {
            if (mc.player.containerMenu instanceof ChestMenu chest) {
                apiStep = 1;
                if (chest.getRowCount() == 6) {
                    handleAuctionList(chest);
                } else if (chest.getRowCount() == 3) {
                    handleConfirm(chest);
                }
                return;
            }
            if (apiStep == 1) {
                DonutUtils.command("ah " + apiSeller);
                apiStep = 0;
                return;
            }
            apiStep++;
            if (apiStep > 40) {
                apiSeller = null;
            }
            return;
        }
        if (mc.player.containerMenu instanceof ChestMenu
                && mc.gui.screen() instanceof AbstractContainerScreen screen
                && screen.getTitle().getString().contains("Page")) {
            mc.player.closeContainer();
            wait = 20;
            return;
        }
        if (apiQuerying) {
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastApiQuery < apiRefreshRate.get()) {
            return;
        }
        lastApiQuery = now;
        if (apiKey.get().isBlank()) {
            error("API key is not set. Get one with /api.");
            setEnabled(false);
            return;
        }
        apiQuerying = true;
        String key = apiKey.get().trim();
        String itemId = BuiltInRegistries.ITEM.getKey(item.getItem()).getPath();
        double max = DonutUtils.parsePrice(maxPrice.get());
        HttpRequest request = HttpRequest.newBuilder(URI.create(API_URL))
                .timeout(Duration.ofSeconds(10))
                .header("Authorization", "Bearer " + key)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString("{\"sort\": \"recently_listed\"}"))
                .build();
        http.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .whenComplete((response, throwable) -> mc.execute(() -> {
                    apiQuerying = false;
                    if (!isActive()) {
                        return;
                    }
                    if (throwable != null) {
                        if (apiNotifications.get()) {
                            warning("API error: %s", throwable.getMessage());
                        }
                        return;
                    }
                    if (response.statusCode() != 200) {
                        if (apiNotifications.get()) {
                            warning("API error: %d", response.statusCode());
                        }
                        return;
                    }
                    handleApiResponse(response.body(), itemId, max);
                }));
    }

    private void handleApiResponse(String body, String itemPath, double maxPriceValue) {
        try {
            JsonElement result = JsonParser.parseString(body).getAsJsonObject().get("result");
            if (result == null) {
                return;
            }
            for (JsonElement element : result.getAsJsonArray()) {
                JsonObject entry = element.getAsJsonObject();
                JsonObject stack = entry.getAsJsonObject("item");
                String id = stack.get("id").getAsString();
                if (id.contains("shulker_box")) {
                    continue;
                }
                String path = id.contains(":") ? id.substring(id.indexOf(':') + 1) : id;
                if (!path.equals(itemPath)) {
                    continue;
                }
                int count = stack.has("count") ? stack.get("count").getAsInt() : 1;
                double price = entry.get("price").getAsDouble();
                if (price / count > maxPriceValue) {
                    continue;
                }
                String seller = entry.getAsJsonObject("seller").get("name").getAsString();
                if (apiNotifications.get()) {
                    info("Found %s x%d for %s from %s", path, count,
                            DonutUtils.formatPrice(price), seller);
                }
                apiSeller = seller;
                apiStep = 1;
                return;
            }
        } catch (Exception e) {
            if (apiNotifications.get()) {
                warning("Could not read API response: %s", e.getMessage());
            }
        }
    }

    private void handleAuctionList(ChestMenu chest) {
        ItemStack sort = chest.getSlot(47).getItem();
        if (sort.isEmpty()) {
            wait = 2;
            return;
        }
        if (!DonutUtils.isSortActive(sort, "Recently Listed")) {
            DonutUtils.click(chest.containerId, 47, 1, ContainerInput.QUICK_MOVE);
            wait = 5;
            return;
        }
        for (int i = 0; i < 45; i++) {
            ItemStack stack = chest.getSlot(i).getItem();
            if (!stack.is(item.getItem()) || DonutUtils.isShulkerBox(stack) || !matches(stack)) {
                continue;
            }
            if (!readyToBuy) {
                readyToBuy = true;
                wait = (int) buyDelay.get();
                return;
            }
            readyToBuy = false;
            if (quickBuy.get()) {
                startPurchase(stack, DonutUtils.extractPrice(stack));
                DonutUtils.click(chest.containerId, i, 1, ContainerInput.QUICK_MOVE);
            } else {
                DonutUtils.click(chest.containerId, i, 0, ContainerInput.PICKUP);
            }
            wait = 5;
            return;
        }
        readyToBuy = false;
        if (apiSeller != null) {
            apiSeller = null;
            mc.player.closeContainer();
            return;
        }
        DonutUtils.click(chest.containerId, 49, 1, ContainerInput.QUICK_MOVE);
        wait = (int) refreshDelay.get();
    }

    private void handleConfirm(ChestMenu chest) {
        ItemStack stack = chest.getSlot(13).getItem();
        if (!DonutUtils.isShulkerBox(stack) && stack.is(item.getItem()) && matches(stack)) {
            startPurchase(stack, DonutUtils.extractPrice(stack));
            DonutUtils.click(chest.containerId, 15, 1, ContainerInput.QUICK_MOVE);
            wait = 20;
        } else {
            mc.player.closeContainer();
            wait = 10;
        }
        apiSeller = null;
    }

    private boolean matches(ItemStack stack) {
        for (ResourceLocation id : enchantmentIds(enchantments.get())) {
            if (!hasEnchantment(stack, id)) {
                return false;
            }
        }
        for (ResourceLocation id : enchantmentIds(blacklist.get())) {
            if (hasEnchantment(stack, id)) {
                return false;
            }
        }
        double price = DonutUtils.extractPrice(stack);
        double max = DonutUtils.parsePrice(maxPrice.get());
        if (price < 0 || max < 0) {
            return false;
        }
        return price / stack.getCount() <= max;
    }

    private static List<ResourceLocation> enchantmentIds(String text) {
        List<ResourceLocation> out = new ArrayList<>();
        for (String part : text.split(",")) {
            String cleaned = part.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
            if (cleaned.isEmpty()) {
                continue;
            }
            if (!cleaned.contains(":")) {
                cleaned = "minecraft:" + cleaned;
            }
            ResourceLocation id = ResourceLocation.tryParse(cleaned);
            if (id != null) {
                out.add(id);
            }
        }
        return out;
    }

    private static boolean hasEnchantment(ItemStack stack, ResourceLocation id) {
        return hasEnchantment(stack.get(net.minecraft.core.component.DataComponents.ENCHANTMENTS), id)
                || hasEnchantment(stack.get(net.minecraft.core.component.DataComponents.STORED_ENCHANTMENTS), id);
    }

    private static boolean hasEnchantment(ItemEnchantments enchantments, ResourceLocation id) {
        if (enchantments == null) {
            return false;
        }
        return enchantments.keySet().stream().anyMatch(holder ->
                holder.unwrapKey().map(key -> key.identifier().equals(id)).orElse(false));
    }

    private void startPurchase(ItemStack stack, double price) {
        purchase = new Purchase(stack.getItem(), stack.getHoverName().getString(),
                stack.getCount(), price, countItem(stack.getItem()), 100);
    }

    private void trackPurchase() {
        if (purchase == null) {
            return;
        }
        if (countItem(purchase.item()) > purchase.countBefore()) {
            sendWebhook(purchase);
            if (autoResell.get()) {
                resellQueued = true;
                resellTimeout = 100;
            }
            purchase = null;
            return;
        }
        purchase = new Purchase(purchase.item(), purchase.name(), purchase.count(),
                purchase.price(), purchase.countBefore(), purchase.timeout() - 1);
        if (purchase.timeout() <= 0) {
            purchase = null;
        }
    }

    private int countItem(Item target) {
        int total = 0;
        for (int i = 0; i < 36; i++) {
            ItemStack stack = mc.player.getInventory().getItem(i);
            if (stack.is(target)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private boolean handleResell() {
        resellTimeout--;
        if (resellTimeout <= 0) {
            resellQueued = false;
            return false;
        }
        if (mc.player.containerMenu instanceof ChestMenu) {
            return false;
        }
        double price = DonutUtils.parsePrice(resellPrice.get());
        if (price < 0) {
            error("Invalid resell price.");
            resellQueued = false;
            return false;
        }
        int hotbar = findHotbar(item.getItem());
        if (hotbar < 0) {
            int main = findMain(item.getItem());
            if (main < 0) {
                resellQueued = false;
                return false;
            }
            DonutUtils.click(mc.player.inventoryMenu.containerId, main + 9,
                    mc.player.getInventory().selected, ContainerInput.SWAP);
            return true;
        }
        mc.player.getInventory().selected = hotbar;
        int count = mc.player.getInventory().getItem(hotbar).getCount();
        DonutUtils.command("sellitem " + (long) (price * count));
        resellQueued = false;
        wait = 20;
        return true;
    }

    private int findHotbar(Item target) {
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getItem(i).is(target)) {
                return i;
            }
        }
        return -1;
    }

    private int findMain(Item target) {
        for (int i = 9; i < 36; i++) {
            if (mc.player.getInventory().getItem(i).is(target)) {
                return i;
            }
        }
        return -1;
    }

    private void sendWebhook(Purchase sniped) {
        String url = webhook.get().trim();
        if (url.isEmpty()) {
            return;
        }
        try {
            JsonObject embed = new JsonObject();
            embed.addProperty("title", "Item Sniped");
            embed.addProperty("color", 16766720);
            JsonArray fields = new JsonArray();
            fields.add(field("Item", sniped.name() + (sniped.count() > 1 ? " x" + sniped.count() : "")));
            fields.add(field("Price",
                    sniped.price() > 0 ? DonutUtils.formatPrice(sniped.price()) : "Unknown"));
            embed.add("fields", fields);
            JsonArray embeds = new JsonArray();
            embeds.add(embed);
            JsonObject body = new JsonObject();
            body.addProperty("username", "Auction Sniper");
            body.add("embeds", embeds);
            http.sendAsync(HttpRequest.newBuilder(URI.create(url))
                            .timeout(Duration.ofSeconds(10))
                            .header("Content-Type", "application/json")
                            .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                            .build(),
                    HttpResponse.BodyHandlers.discarding());
        } catch (Exception e) {
            warning("Invalid webhook URL.");
        }
    }

    private static JsonObject field(String name, String value) {
        JsonObject field = new JsonObject();
        field.addProperty("name", name);
        field.addProperty("value", value);
        field.addProperty("inline", true);
        return field;
    }
}
