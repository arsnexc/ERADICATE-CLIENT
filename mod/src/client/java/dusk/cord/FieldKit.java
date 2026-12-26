package dusk.cord;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.render.ShapeMode;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Field kit lenses: Storage ESP, Block ESP, Block Entity Debug and the
 * Activity Inspector. A budgeted chunk scanner (block entities every pass,
 * block scans capped per tick) fills each lens' boxes; rendering draws them
 * through the shared world renderer. Activity flags chunk columns where
 * grass/kelp changed recently.
 */
public final class FieldKit {

    private static FieldKit kit;

    /** Base lens: appearance settings + type includes + found boxes. */
    public abstract static class Lens extends Module {

        final ColorSetting color;
        final ModeSetting style;
        final NumberSetting outlineWidth;
        final NumberSetting outlineAlpha;
        final NumberSetting fillAlpha;
        final BooleanSetting tracers;
        final NumberSetting traceWidth;
        final NumberSetting traceAlpha;
        final NumberSetting range;
        final NumberSetting limit;

        final Map<String, BooleanSetting> include = new LinkedHashMap<>();
        final Map<String, ColorSetting> palette = new HashMap<>();
        final Map<BlockPos, String> boxes = new LinkedHashMap<>();
        final Map<BlockState, String> cache = new HashMap<>();
        Set<String> ids = Set.of();
        StringSetting custom;
        BooleanSetting individual;
        private String lastCustom;

        Lens(String name, String description, int rgb) {
            super(name, description, Category.BASE_FINDING);
            color = addSetting(new ColorSetting("Color", -536870912 | rgb));
            style = addSetting(new ModeSetting("Shape", "Glass", "Glass", "Outline", "Solid"));
            outlineWidth = addSetting(new NumberSetting("Outline width", 10.0f, 0.0f, 50.0f));
            outlineAlpha = addSetting(new NumberSetting("Outline opacity", 64.0f, 0.0f, 100.0f));
            fillAlpha = addSetting(new NumberSetting("Fill opacity", 9.0f, 0.0f, 100.0f));
            tracers = addSetting(new BooleanSetting("Tracers", false));
            traceWidth = addSetting(new NumberSetting("Tracer width", 8.0f, 1.0f, 40.0f));
            traceAlpha = addSetting(new NumberSetting("Tracer opacity", 28.0f, 0.0f, 100.0f));
            traceWidth.visibleWhen(tracers::get);
            traceAlpha.visibleWhen(tracers::get);
            range = addSetting(new NumberSetting("Range", 48.0f, 8.0f, 128.0f));
            limit = addSetting(new NumberSetting("Marker limit", 96.0f, 1.0f, 256.0f));
        }

        void types(String onDefault, String offDefault) {
            for (String name : onDefault.split(",")) {
                include.put(name, addSetting(new BooleanSetting(name, true)));
            }
            if (!offDefault.isEmpty()) {
                for (String name : offDefault.split(",")) {
                    include.put(name, addSetting(new BooleanSetting(name, false)));
                }
            }
            custom = addSetting(new StringSetting("Other IDs", ""));
            individual = addSetting(new BooleanSetting("Per type", false));
            for (String type : include.keySet()) {
                ColorSetting override = addSetting(
                        new ColorSetting(type + " color", color.argb()));
                override.visibleWhen(() -> individual.get()
                        && include.get(type) != null && include.get(type).get());
                palette.put(type, override);
            }
        }

        void refresh() {
            boxes.clear();
            cache.clear();
            if (custom == null) {
                return;
            }
            Set<String> parsed = new HashSet<>();
            for (String part : custom.get().toLowerCase(Locale.ROOT).split("[, ]+")) {
                if (part.isBlank()) {
                    continue;
                }
                parsed.add(part.contains(":") ? part : "minecraft:" + part);
            }
            ids = parsed;
        }

        String match(BlockState state) {
            if (state == null) {
                return null;
            }
            if (cache.containsKey(state)) {
                return cache.get(state);
            }
            String result = resolve(state);
            cache.put(state, result);
            return result;
        }

        private String resolve(BlockState state) {
            String id = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
            if (ids.contains(id)) {
                return "Other";
            }
            String family = FieldKit.family(
                    BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath());
            BooleanSetting toggle = include.get(family);
            return toggle != null && toggle.get() ? family : null;
        }

        boolean includeOn(String type) {
            BooleanSetting toggle = include.get(type);
            return toggle != null && toggle.get();
        }

        @Override
        public void onEnable() {
            refresh();
        }

        @Override
        public void onDisable() {
            boxes.clear();
            if (kit != null && this == kit.activity) {
                kit.reset();
            }
        }

        @Override
        public void onRender(Render3D render) {
            if (mc.level == null) {
                return;
            }
            for (Map.Entry<BlockPos, String> entry : boxes.entrySet()) {
                BlockPos pos = entry.getKey();
                Color base = colorFor(entry.getValue());
                Color outline = base.withAlpha(
                        (int) (base.a() * outlineAlpha.get() / 100.0f));
                ShapeMode shape = switch (style.get()) {
                    case "Solid" -> ShapeMode.Sides;
                    case "Outline" -> ShapeMode.Lines;
                    default -> ShapeMode.Both;
                };
                double fillPct = fillAlpha.get() / 100.0
                        * (style.get().equals("Glass") ? 0.5 : 1.0);
                Color fill = base.withAlpha((int) (base.a() * fillPct));
                render.setLineWidth(Math.max(1.0f, outlineWidth.get() / 10.0f));
                render.box(pos.getX() + 0.015, pos.getY() + 0.015, pos.getZ() + 0.015,
                        pos.getX() + 0.985, pos.getY() + 0.985, pos.getZ() + 0.985,
                        fill, outline, shape);
                if (tracers.get() && traceAlpha.get() > 0) {
                    Color trace = base.withAlpha(
                            (int) (base.a() * traceAlpha.get() / 100.0f));
                    render.setLineWidth(Math.max(1.0f, traceWidth.get() / 10.0f));
                    render.tracer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, trace);
                }
            }
            render.setLineWidth(2.0f);
        }

        Color colorFor(String label) {
            if (individual != null && individual.get() && palette.containsKey(label)) {
                return Color.fromPacked(palette.get(label).argb());
            }
            return Color.fromPacked(color.argb());
        }
    }

    public static final class Storage extends Lens {
        public Storage() {
            super("Storage ESP", "Highlight selected containers in loaded chunks.", 16761443);
            types("Chests,Trapped chests,Ender chests,Barrels,Shulkers,Hoppers",
                    "Furnaces,Dispensers,Spawners,Enchanting tables,Brewing stands,Beacons,Pistons");
        }
    }

    public static final class Blocks extends Lens {
        public Blocks() {
            super("Block ESP", "Select ores, building blocks or custom IDs.", 5627647);
            types("Diamond,Ancient debris",
                    "Gold,Emerald,Redstone,Iron,Copper,Coal,Lapis,Obsidian,Portals,Crafting tables,Beds,Pistons,Beacons,Spawners,Chests,Trapped chests,Ender chests,Barrels,Shulkers,Hoppers");
        }
    }

    public static final class Debug extends Lens {
        final BooleanSetting updates;
        final BooleanSetting nbt;
        final BooleanSetting unique;

        public Debug() {
            super("Block Entity Debug",
                    "Highlight loaded block entities and inspect updates locally.", 13802751);
            updates = addSetting(new BooleanSetting("Print updates", false));
            nbt = addSetting(new BooleanSetting("Show NBT", false));
            unique = addSetting(new BooleanSetting("Deduplicate", true));
            types("Chests,Trapped chests,Ender chests,Barrels,Shulkers,Hoppers,Furnaces,Dispensers,Spawners,Enchanting tables,Brewing stands,Beacons,Signs,Beds,Other entities",
                    "Pistons");
        }
    }

    public static final class Activity extends Lens {

        final BooleanSetting plants;
        final BooleanSetting grass;
        final BooleanSetting kelp;
        final NumberSetting amount;
        final NumberSetting window;
        final NumberSetting vertical;
        final BooleanSetting show;
        final BooleanSetting alerts;
        final NumberSetting life;
        final NumberSetting fallbackY;
        final NumberSetting plateHeight;
        final BooleanSetting mark;
        final BooleanSetting clear;

        public Activity() {
            super("Activity Inspector",
                    "Flag nearby grass and kelp changes. Flagged chunks show as sus chunks on the surface. Signals may be natural.",
                    16749130);
            plants = addSetting(new BooleanSetting("Grass patches", true));
            grass = addSetting(new BooleanSetting("Grass blocks", false));
            kelp = addSetting(new BooleanSetting("Kelp changes", true));
            amount = addSetting(new NumberSetting("Patch size", 3.0f, 1.0f, 12.0f));
            window = addSetting(new NumberSetting("Patch seconds", 5.0f, 1.0f, 30.0f));
            vertical = addSetting(new NumberSetting("Vertical range", 64.0f, 8.0f, 384.0f));
            show = addSetting(new BooleanSetting("Show chunks", true));
            alerts = addSetting(new BooleanSetting("Chat alerts", false));
            life = addSetting(new NumberSetting("Lifetime seconds", 120.0f, 5.0f, 900.0f));
            fallbackY = addSetting(new NumberSetting("Fallback Y", 60.0f, -64.0f, 319.0f));
            plateHeight = addSetting(new NumberSetting("Plate height", 1.0f, 1.0f, 384.0f));
            mark = addSetting(new BooleanSetting("Mark here", false));
            clear = addSetting(new BooleanSetting("Clear marks", false));
        }

        @Override
        public void onRender(Render3D render) {
            if (kit == null || !show.get() || mc.level == null) {
                return;
            }
            Color base = Color.fromPacked(color.argb());
            Color outline = base.withAlpha((int) (base.a() * outlineAlpha.get() / 100.0f));
            double fillPct = fillAlpha.get() / 100.0
                    * (style.get().equals("Glass") ? 0.5 : 1.0);
            Color fill = base.withAlpha((int) (base.a() * fillPct));
            ShapeMode shape = switch (style.get()) {
                case "Solid" -> ShapeMode.Sides;
                case "Outline" -> ShapeMode.Lines;
                default -> ShapeMode.Both;
            };
            int rangeBlocks = (int) range.get();
            for (BlockPos markPos : kit.marks.keySet()) {
                if (Math.abs(mc.player.getX() - markPos.getX() - 8) > rangeBlocks + 8
                        || Math.abs(mc.player.getZ() - markPos.getZ() - 8) > rangeBlocks + 8) {
                    continue;
                }
                int y = surfaceY(markPos);
                render.box(markPos.getX() + 0.03, y, markPos.getZ() + 0.03,
                        markPos.getX() + 15.97, y + plateHeight.get(), markPos.getZ() + 15.97,
                        fill, outline, shape);
            }
        }

        private int surfaceY(BlockPos chunkBase) {
            int x = chunkBase.getX() + 8;
            int z = chunkBase.getZ() + 8;
            if (mc.level.hasChunkAt(x, z)) {
                return mc.level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, x, z);
            }
            return (int) fallbackY.get();
        }
    }

    public final Storage storage = new Storage();
    public final Blocks blocks = new Blocks();
    public final Debug debug = new Debug();
    public final Activity activity = new Activity();
    final List<Lens> lenses = List.of(storage, blocks, debug, activity);

    private Object world;
    private int scan;
    private int tick;
    private long lastLog;
    private final Map<Long, Integer> previous = new LinkedHashMap<>();
    private final Map<BlockPos, Long> marks = new LinkedHashMap<>();
    private final Map<Long, Long> plants = new LinkedHashMap<>();

    public FieldKit() {
        kit = this;
        ClientTickEvents.END_CLIENT_TICK.register(client -> step());
    }

    void reset() {
        marks.clear();
        plants.clear();
    }

    static void say(String text) {
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.sendSystemMessage(Component.literal(text));
        }
    }

    static boolean near(BlockPos pos, int range) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) {
            return false;
        }
        return client.player.blockPosition().distSqr(pos) <= (double) range * range;
    }

    static void put(Lens lens, BlockPos pos, String label) {
        if (label == null) {
            return;
        }
        if (!near(pos, (int) lens.range.get())
                || lens.boxes.size() >= (int) lens.limit.get()) {
            return;
        }
        lens.boxes.put(pos.immutable(), label);
    }

    static int spread(int i) {
        return i % 2 == 0 ? -(i / 2) : (i + 1) / 2;
    }

    static String family(String path) {
        if (path.endsWith("shulker_box")) {
            return "Shulkers";
        }
        if (path.endsWith("_sign")) {
            return "Signs";
        }
        if (path.endsWith("_bed")) {
            return "Beds";
        }
        if (path.endsWith("_piston") || path.equals("piston")) {
            return "Pistons";
        }
        if (path.equals("blast_furnace") || path.equals("smoker")) {
            return "Furnaces";
        }
        String name = path;
        if (name.endsWith("_ore")) {
            name = name.replace("deepslate_", "").replace("nether_gold", "gold")
                    .replace("_ore", "");
        }
        return switch (name) {
            case "chest" -> "Chests";
            case "trapped_chest" -> "Trapped chests";
            case "ender_chest" -> "Ender chests";
            case "barrel" -> "Barrels";
            case "hopper" -> "Hoppers";
            case "furnace" -> "Furnaces";
            case "dispenser", "dropper" -> "Dispensers";
            case "spawner", "trial_spawner" -> "Spawners";
            case "enchanting_table" -> "Enchanting tables";
            case "brewing_stand" -> "Brewing stands";
            case "ancient_debris" -> "Ancient debris";
            case "nether_portal" -> "Portals";
            case "crafting_table" -> "Crafting tables";
            case "beacon" -> "Beacons";
            case "obsidian" -> "Obsidian";
            case "diamond" -> "Diamond";
            case "gold" -> "Gold";
            case "redstone" -> "Redstone";
            case "iron" -> "Iron";
            case "copper" -> "Copper";
            case "coal" -> "Coal";
            case "emerald" -> "Emerald";
            case "lapis" -> "Lapis";
            default -> "Other entities";
        };
    }

    private void step() {
        Minecraft client = Minecraft.getInstance();
        if (world != client.level) {
            world = client.level;
            reset();
            previous.clear();
            scan = 0;
            for (Lens lens : lenses) {
                lens.boxes.clear();
            }
        }
        if (world == null || client.player == null) {
            return;
        }
        Level level = client.level;
        BlockPos playerPos = client.player.blockPosition();
        long now = System.nanoTime();

        if (activity.clear.get()) {
            reset();
            activity.clear.set(false);
        }
        if (activity.mark.get()) {
            activity.mark.set(false);
            if (activity.isActive()) {
                mark(playerPos, "Manual");
            } else {
                say("Enable Activity Inspector first.");
            }
        }
        if (activity.isActive()) {
            while (marks.size() > (int) activity.limit.get()) {
                marks.remove(marks.keySet().iterator().next());
            }
            marks.values().removeIf(t -> now - t > activity.life.get() * 1_000_000_000L);
            plants.values().removeIf(t -> now - t > activity.window.get() * 1_000_000_000L);
        }

        int maxRange = 0;
        for (Lens lens : lenses) {
            if (lens != activity && lens.isActive()) {
                maxRange = Math.max(maxRange, (int) lens.range.get());
            }
        }
        if (maxRange == 0) {
            return;
        }
        tick++;
        if (tick % 10 == 1) {
            for (Lens lens : lenses) {
                if (lens == activity || !lens.isActive()) {
                    continue;
                }
                lens.boxes.keySet().removeIf(pos -> {
                    if (!near(pos, (int) lens.range.get()) || !level.hasChunkAt(pos)) {
                        return true;
                    }
                    BlockEntity be = level.getBlockEntity(pos);
                    return be == null || lens.match(be.getBlockState()) == null;
                });
            }
        }

        int cols = (maxRange + 15) / 16 * 2 + 1;
        int playerSectionY = playerPos.getY() >> 4;
        int topSection = Math.min(level.getMaxSectionY(),
                (playerPos.getY() + maxRange) >> 4);
        int bottomSection = Math.max(level.getMinSectionY(),
                (playerPos.getY() - maxRange) >> 4);
        if (topSection < bottomSection) {
            return;
        }
        int sections = topSection - bottomSection + 1;
        int total = cols * cols * sections;
        int columnCount = cols * cols;
        ChunkPos playerChunk = client.player.chunkPosition();
        int scannedSections = 0;
        for (int iter = 0; iter < Math.min(total, 48); iter++) {
            int idx = scan;
            scan = (scan + 1) % total;
            int cx = (playerPos.getX() >> 4) + spread(idx % cols);
            int cz = (playerPos.getZ() >> 4) + spread(idx / cols % cols);
            int cy = bottomSection + Math.floorMod(
                    playerSectionY - bottomSection + spread(idx / columnCount), sections);
            LevelChunk chunk = level.getChunk(cx, cz);
            if (chunk == null) {
                continue;
            }
            if (idx < columnCount) {
                for (BlockEntity be : chunk.getBlockEntities().values()) {
                    BlockState state = be.getBlockState();
                    if (storage.isActive()) {
                        put(storage, be.getBlockPos(), storage.match(state));
                    }
                    if (debug.isActive()) {
                        put(debug, be.getBlockPos(), debug.match(state));
                    }
                }
                continue;
            }
            boolean needBlocks = blocks.isActive()
                    && blocks.boxes.size() < (int) blocks.limit.get();
            boolean needStorageBlocks = storage.isActive() && storage.includeOn("Pistons")
                    && storage.boxes.size() < (int) storage.limit.get();
            if (!needBlocks && !needStorageBlocks) {
                continue;
            }
            int sectionIndex = cy - chunk.getMinSectionY();
            if (sectionIndex < 0 || sectionIndex >= chunk.getSectionsCount()) {
                continue;
            }
            LevelChunkSection section = chunk.getSection(sectionIndex);
            for (int i = 0; i < 4096; i++) {
                int lx = i & 15;
                int ly = i >> 8;
                int lz = i >> 4 & 15;
                BlockState state = section.getBlockState(lx, ly, lz);
                if (state.isAir()) {
                    continue;
                }
                BlockPos pos = new BlockPos(cx * 16 + lx, cy * 16 + ly, cz * 16 + lz);
                if (needBlocks) {
                    put(blocks, pos, blocks.match(state));
                }
                if (needStorageBlocks) {
                    String label = storage.match(state);
                    if (label != null && label.equals("Pistons")) {
                        put(storage, pos, label);
                    }
                }
            }
            scannedSections++;
            if (scannedSections >= 2) {
                break;
            }
        }
    }

    void mark(BlockPos pos, String kind) {
        BlockPos chunkBase = new BlockPos(pos.getX() & -16, 0, pos.getZ() & -16);
        boolean fresh = marks.put(chunkBase, System.nanoTime()) == null;
        if (fresh && activity.alerts.get()) {
            say(kind + " near " + chunkBase.getX() + " " + chunkBase.getZ());
        }
        while (marks.size() > (int) activity.limit.get()) {
            marks.remove(marks.keySet().iterator().next());
        }
    }

    static boolean plant(String path) {
        return path.equals("short_grass") || path.equals("tall_grass");
    }

    /** Called from the block-update mixin. */
    public static void change(BlockPos pos, BlockState oldState, BlockState newState) {
        FieldKit self = kit;
        Minecraft client = Minecraft.getInstance();
        if (self == null || client.player == null || oldState == newState) {
            return;
        }
        if (self.world != client.level) {
            return;
        }
        Activity activity = self.activity;
        if (!activity.isActive()) {
            return;
        }
        BlockPos playerPos = client.player.blockPosition();
        if (Math.abs(playerPos.getY() - pos.getY()) > activity.vertical.get()
                || Math.abs(playerPos.getX() - pos.getX()) > activity.range.get()
                || Math.abs(playerPos.getZ() - pos.getZ()) > activity.range.get()) {
            return;
        }
        String newPath = BuiltInRegistries.BLOCK.getKey(newState.getBlock()).getPath();
        String oldPath = BuiltInRegistries.BLOCK.getKey(oldState.getBlock()).getPath();
        if (activity.kelp.get() && (newPath.equals("kelp") || newPath.equals("kelp_plant"))) {
            self.mark(pos, "Kelp");
        }
        if (activity.grass.get() && newPath.equals("grass_block")) {
            self.mark(pos, "Grass block");
        }
        if (activity.plants.get() && plant(newPath) && !plant(oldPath)) {
            long now = System.nanoTime();
            long key = pos.asLong();
            self.plants.put(key, now);
            while (self.plants.size() > 512) {
                self.plants.remove(self.plants.keySet().iterator().next());
            }
            int count = 0;
            for (Map.Entry<Long, Long> entry : self.plants.entrySet()) {
                if (now - entry.getValue() > activity.window.get() * 1_000_000_000L) {
                    continue;
                }
                long packed = entry.getKey();
                int px = (int) (packed >> 38);
                int pz = (int) ((packed << 26) >> 38);
                int py = (int) ((packed << 52) >> 52);
                double dx = px - pos.getX();
                double dy = py - pos.getY();
                double dz = pz - pos.getZ();
                if (dx * dx + dy * dy + dz * dz > 64.0) {
                    continue;
                }
                if (++count >= activity.amount.get()) {
                    self.mark(pos, "Grass patch");
                    break;
                }
            }
        }
    }

    /** Called from the block-entity packet mixin (Debug lens). */
    public static void update(ClientboundBlockEntityDataPacket packet,
                              ClientPacketListener listener) {
        FieldKit self = kit;
        Minecraft client = Minecraft.getInstance();
        if (self == null || client.player == null || client.level == null) {
            return;
        }
        Debug debug = self.debug;
        BlockPos pos = packet.getPos();
        if (!debug.isActive() || !debug.updates.get()
                || !near(pos, (int) debug.range.get())
                || !client.level.hasChunkAt(pos)) {
            return;
        }
        BlockEntity be = client.level.getBlockEntity(pos);
        if (be == null || debug.match(be.getBlockState()) == null) {
            return;
        }
        int hash = Objects.hash(packet.getType(), packet.getTag());
        if (debug.unique.get()
                && Objects.equals(self.previous.put(pos.asLong(), hash), hash)) {
            return;
        }
        if (self.previous.size() > 512) {
            self.previous.remove(self.previous.keySet().iterator().next());
        }
        long now = System.nanoTime();
        if (now - self.lastLog < 300_000_000L) {
            return;
        }
        self.lastLog = now;
        String nbtText = debug.nbt.get() && packet.getTag() != null
                ? packet.getTag().toString() : "";
        String blockId = BuiltInRegistries.BLOCK
                .getKey(be.getBlockState().getBlock()).getPath();
        say(blockId + " update at " + pos.toShortString() + " "
                + nbtText.substring(0, Math.min(nbtText.length(), 160)));
    }
}
