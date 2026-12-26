package dev.sober.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.sober.gui.Notifications;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;

import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.ProxySelector;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Notifies you when Pastagamer08, W1zox_ or Munkerlich goes live on TikTok or
 * YouTube. Polls each stream page on an interval; a going-live transition
 * fires a notification and an optional clickable chat link.
 */
public final class StaffLive extends Module {

    private static final Pattern LIVE_STATUS = Pattern.compile(
            "\"liveRoom(?:UserInfo)?\"\\s*:\\s*\\{.{0,4000}?\"status\"\\s*:\\s*(\\d)",
            Pattern.DOTALL);
    private static final String USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0 Safari/537.36";

    private enum Platform {
        TikTok("TikTok"), YouTube("YouTube");

        final String title;

        Platform(String title) {
            this.title = title;
        }
    }

    private record Stream(String name, Platform platform, String handle, String link,
                          Supplier<Boolean> enabled) {
    }

    private final BooleanSetting pasta;
    private final BooleanSetting wizox;
    private final BooleanSetting munkerlich;
    private final NumberSetting interval;
    private final BooleanSetting chatLink;
    private final BooleanSetting hud;

    private final List<Stream> streams;
    private final Map<Stream, Boolean> live = new ConcurrentHashMap<>();
    private final Set<Stream> failed = ConcurrentHashMap.newKeySet();
    private HttpClient http;
    private ScheduledExecutorService executor;
    private long nextCheck;

    public StaffLive() {
        super("Staff Live",
                "Notifies you when Pastagamer08, W1zox_ or Munkerlich goes live on TikTok or YouTube.",
                Category.DONUT);
        pasta = addSetting(new BooleanSetting("Pastagamer08", true));
        wizox = addSetting(new BooleanSetting("W1zox_", true));
        munkerlich = addSetting(new BooleanSetting("Munkerlich", true));
        interval = addSetting(new NumberSetting("Interval", 2.0f, 1.0f, 15.0f));
        chatLink = addSetting(new BooleanSetting("Chat Link", true));
        hud = addSetting(new BooleanSetting("HUD", true));
        streams = List.of(
                new Stream("Pastagamer08", Platform.TikTok, "pastagamer08",
                        "https://www.tiktok.com/@pastagamer08/live", pasta::get),
                new Stream("Pastagamer08", Platform.YouTube, "pastagamer08",
                        "https://www.youtube.com/@pastagamer08/streams", pasta::get),
                new Stream("W1zox_", Platform.YouTube, "wizoxlol",
                        "https://www.youtube.com/@wizoxlol/streams", wizox::get),
                new Stream("Munkerlich", Platform.YouTube, "Munkerlich",
                        "https://www.youtube.com/@Munkerlich/streams", munkerlich::get));
    }

    @Override
    public void onEnable() {
        live.clear();
        failed.clear();
        nextCheck = 0;
        http = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .cookieHandler(new CookieManager(null, CookiePolicy.ACCEPT_ALL))
                .proxy(ProxySelector.getDefault())
                .build();
        executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "Sober Staff Live");
            thread.setDaemon(true);
            return thread;
        });
        executor.scheduleWithFixedDelay(this::poll, 0, 15, TimeUnit.SECONDS);
    }

    @Override
    public void onDisable() {
        if (executor != null) {
            executor.shutdownNow();
        }
        executor = null;
        live.clear();
        failed.clear();
    }

    private void poll() {
        long now = System.currentTimeMillis();
        if (now < nextCheck) {
            return;
        }
        nextCheck = now + (long) interval.get() * 60000;
        for (Stream stream : streams) {
            if (!stream.enabled().get()) {
                live.remove(stream);
                failed.remove(stream);
                continue;
            }
            Boolean result = check(stream);
            if (result == null) {
                failed.add(stream);
                continue;
            }
            failed.remove(stream);
            Boolean previous = live.put(stream, result);
            if (result && !Boolean.TRUE.equals(previous)) {
                announce(stream);
            }
        }
    }

    private Boolean check(Stream stream) {
        try {
            return stream.platform() == Platform.YouTube
                    ? youtube(stream.handle())
                    : tiktok(stream.handle());
        } catch (Exception e) {
            return null;
        }
    }

    private HttpResponse<String> get(String url, boolean jsonAccept, boolean consentCookie)
            throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("User-Agent", USER_AGENT)
                .header("Accept-Language", "en-US,en;q=0.9");
        if (consentCookie) {
            builder.header("Cookie", "SOCS=CAI");
        }
        if (jsonAccept) {
            builder.header("Accept", "application/json");
        }
        return http.send(builder.GET().build(), HttpResponse.BodyHandlers.ofString());
    }

    private boolean youtube(String handle) throws Exception {
        HttpResponse<String> response = get(
                "https://www.youtube.com/@" + handle + "/streams", false, true);
        if (response.statusCode() != 200) {
            throw new IllegalStateException("status " + response.statusCode());
        }
        if (response.body().contains("consent.youtube.com/m")) {
            throw new IllegalStateException("consent page");
        }
        return response.body().contains("\"isLiveNow\":true");
    }

    private boolean tiktok(String handle) throws Exception {
        try {
            return tiktokApi(handle);
        } catch (Exception e) {
            return tiktokPage(handle);
        }
    }

    private boolean tiktokPage(String handle) throws Exception {
        HttpResponse<String> response = get(
                "https://www.tiktok.com/@" + handle + "/live", false, false);
        if (response.statusCode() != 200) {
            throw new IllegalStateException("status " + response.statusCode());
        }
        Matcher matcher = LIVE_STATUS.matcher(response.body());
        if (matcher.find()) {
            return matcher.group(1).equals("2");
        }
        throw new IllegalStateException("no status");
    }

    private boolean tiktokApi(String handle) throws Exception {
        HttpResponse<String> response = get(
                "https://www.tiktok.com/api-live/gain?aid=1988&unique_id=" + handle, true, false);
        if (response.statusCode() != 200) {
            throw new IllegalStateException("status " + response.statusCode());
        }
        JsonElement data = JsonParser.parseString(response.body()).getAsJsonObject().get("data");
        if (data == null) {
            throw new IllegalStateException("no data");
        }
        JsonObject object = data.getAsJsonObject();
        JsonElement status = null;
        JsonElement liveRoom = object.get("liveRoom");
        if (liveRoom != null && liveRoom.isJsonObject()) {
            status = liveRoom.getAsJsonObject().get("status");
        }
        if (status == null) {
            JsonElement user = object.get("user");
            if (user != null && user.isJsonObject()) {
                status = user.getAsJsonObject().get("status");
            }
        }
        if (status != null && status.isJsonPrimitive() && status.getAsInt() == 2) {
            return true;
        }
        if (status == null) {
            throw new IllegalStateException("no status");
        }
        return false;
    }

    private void announce(Stream stream) {
        String platform = stream.platform().title;
        Notifications.push("Staff Live",
                stream.name() + " is live on " + platform + "!", Notifications.Type.WARNING);
        if (!chatLink.get()) {
            return;
        }
        mc.execute(() -> {
            if (mc.player == null) {
                return;
            }
            ClickEvent click = new ClickEvent.OpenUrl(URI.create(stream.link()));
            HoverEvent hover = new HoverEvent.ShowText(Component.literal(stream.link()));
            Component link = Component.literal(stream.link())
                    .withStyle(style -> style.withClickEvent(click).withHoverEvent(hover)
                            .applyFormats(ChatFormatting.UNDERLINE));
            Component message = Component.literal("[Staff Live] ")
                    .withStyle(ChatFormatting.GOLD)
                    .append(Component.literal(stream.name() + " is live on " + platform + ": ")
                            .withStyle(style -> style.withClickEvent(click).withHoverEvent(hover)
                                    .applyFormats(ChatFormatting.AQUA)))
                    .append(link);
            mc.gui.hud.getChat().addClientSystemMessage(message);
        });
    }

    @Override
    public String getInfoString() {
        long count = live.values().stream().filter(Boolean::booleanValue).count();
        return count > 0 ? count + " live" : null;
    }
}
