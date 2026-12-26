package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.setting.lite.StringSetting;
import dev.sober.util.GeodeClock;
import dev.sober.util.LightLeak;
import dev.sober.util.SeedCarvers;
import dev.sober.util.SeedGeodes;
import dev.sober.util.SeedWorld;
import io.eradicate.client.gui.Draw;
import io.eradicate.client.mixin.GameRenderStateAccessor;
import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Finds "sus" areas: chunks where players evidently spent hours,
 * inferred from how far past their generated start stages the local
 * amethyst geodes have grown, corrected by how long the player themself
 * has been near each chunk, plus light-leak heuristics (bright peaks
 * underground and shafts of sky light through predicted-solid rock).
 * Overlapping per-geode estimates are intersected into areas.
 */
public final class SusChunks extends Module {

    private final StringSetting seedText;
    private final NumberSetting sensitivity;
    private final BooleanSetting mined;
    private final NumberSetting fill;
    private final NumberSetting edge;
    private final ColorSetting color;
    private final BooleanSetting showGeodes;
    private final NumberSetting markerY;
    private final BooleanSetting labels;
    private final BooleanSetting notify;

    private final Long2ObjectOpenHashMap<Read> reads = new Long2ObjectOpenHashMap<>();
    private final Long2DoubleOpenHashMap own = new Long2DoubleOpenHashMap();
    private List<Area> areas = new ArrayList<>();
    private final LongOpenHashSet told = new LongOpenHashSet();
    private final Long2ObjectOpenHashMap<long[]> lightsIn = new Long2ObjectOpenHashMap<>();
    private final Long2ObjectOpenHashMap<long[]> sectionFinds = new Long2ObjectOpenHashMap<>();
    private final Long2ObjectOpenHashMap<Flag> flags = new Long2ObjectOpenHashMap<>();
    private final Long2ObjectOpenHashMap<long[]> silent = new Long2ObjectOpenHashMap<>();
    private final Map<Integer, List<int[]>> offsetsCache = new HashMap<>();
    private long ticks;
    private long lightScan;
    private int lastWorking;

    public static SusChunks instance;

    public SusChunks() {
        super("sus-chunks", "Sus Chunks",
                "Finds where players spent hours from how far the amethyst geodes round them grew since the seed made them.",
                Category.BASE_FINDING);
        seedText = addSetting(new StringSetting("Seed", "6608149111735331168"));
        sensitivity = addSetting(new NumberSetting("Sensitivity", 6.0f, 1.0f, 10.0f).step(1.0f));
        mined = addSetting(new BooleanSetting("Count Mined Geodes", true));
        fill = addSetting(new NumberSetting("Fill Alpha %", 22.0f, 0.0f, 100.0f).step(1.0f));
        edge = addSetting(new NumberSetting("Edge Alpha %", 85.0f, 0.0f, 100.0f).step(1.0f));
        color = addSetting(new ColorSetting("Color", 0xFFFFBA48));
        showGeodes = addSetting(new BooleanSetting("Show Geodes", false));
        markerY = addSetting(new NumberSetting("Marker Y", 64.0f, -64.0f, 320.0f).step(1.0f));
        labels = addSetting(new BooleanSetting("Labels", false));
        notify = addSetting(new BooleanSetting("Notify", true));
    }

    @Override
    public void onEnable() {
        instance = this;
    }

    @Override
    public void onDisable() {
        areas = new ArrayList<>();
        reads.clear();
        flags.clear();
        silent.clear();
        sectionFinds.clear();
        lightsIn.clear();
        if (instance == this) {
            instance = null;
        }
    }

    @Override
    public void onGameLeft() {
        onDisable();
        told.clear();
        own.clear();
    }

    private double needed() {
        int s = Math.max(1, Math.min(10, sensitivity.getInt()));
        return new double[]{4.0, 3.5, 3.0, 2.8, 2.6, 2.4, 2.0, 1.5, 1.0, 0.5}[s - 1];
    }

    private int sim() {
        if (client.level == null) {
            return 2;
        }
        return Math.max(2, Math.min(12, client.level.getServerSimulationDistance()));
    }

    private long seed() {
        try {
            return Long.parseLong(seedText.get().trim());
        } catch (RuntimeException e) {
            return (long) seedText.get().hashCode();
        }
    }

    @Override
    public void onTick() {
        ClientLevel level = client.level;
        if (level == null || client.player == null) {
            return;
        }
        SeedWorld.use(seed());
        if (!SeedWorld.ready()) {
            return;
        }
        ticks++;
        int pcx = client.player.blockPosition().getX() >> 4;
        int pcz = client.player.blockPosition().getZ() >> 4;
        int sim = sim();
        for (int dx = -sim; dx <= sim; dx++) {
            for (int dz = -sim; dz <= sim; dz++) {
                own.addTo(ChunkPos.asLong(pcx + dx, pcz + dz), 1.388888888888889e-05);
            }
        }
        for (Flag flag : flags.values()) {
            flag.shown = Math.min(1.0f, flag.shown + 0.06f);
        }
        if (ticks % 20 != 0) {
            return;
        }
        int radius = Math.min(16, client.options.renderDistance().get());
        List<int[]> offsets = offsets(radius);
        List<Read> current = new ArrayList<>();
        int working = 0;
        long now = System.currentTimeMillis();
        for (int[] offset : offsets) {
            int cx = pcx + offset[0];
            int cz = pcz + offset[1];
            Optional<SeedGeodes.Geode> opt = SeedGeodes.in(cx, cz);
            if (opt == null) {
                working++;
                continue;
            }
            if (opt.isEmpty()) {
                continue;
            }
            SeedGeodes.Geode geode = opt.get();
            long key = BlockPos.asLong(geode.x(), geode.y(), geode.z());
            Read read = reads.get(key);
            int manhattan = read == null ? Integer.MAX_VALUE
                    : Math.abs(read.geode.x() - geode.x()) + Math.abs(read.geode.z() - geode.z());
            if (read != null && manhattan < 4 && now - read.time < 2000) {
                // fresh enough: keep the previous measurement
            } else if (read != null && manhattan < 4 && now - read.time < 6000) {
                read.m = GeodeClock.measure(geode, level);
                read.chunks = GeodeClock.byChunk(geode, level);
                read.time = now;
            } else {
                read = new Read(geode, GeodeClock.measure(geode, level), now,
                        GeodeClock.byChunk(geode, level));
                reads.put(key, read);
            }
            current.add(read);
        }
        lastWorking = working;
        int pruneRadius = radius + 2;
        reads.keySet().removeIf(key -> Math.max(
                Math.abs(ChunkPos.getX(key) - pcx), Math.abs(ChunkPos.getZ(key) - pcz)) > pruneRadius);
        List<Area> previous = areas;
        areas = place(current, previous);
        for (Area area : areas) {
            String text = hours(area.hours, area.atLeast) + "h · " + area.geodes + " geodes"
                    + (area.mined > 0 ? " · " + area.mined + " mined" : "");
            for (long chunkKey : area.chunks) {
                flag(chunkKey, "Sus area", text, false);
            }
            long centerKey = ChunkPos.asLong(((int) area.cx) >> 4, ((int) area.cz) >> 4);
            if (area.chunks.contains(centerKey)) {
                flag(centerKey, "Sus area", text, true);
            }
        }
        addLights(level);
        silentGeodes(current);
        long pruneNow = System.currentTimeMillis();
        flags.keySet().removeIf(key -> {
            Flag flag = flags.get(key);
            int chebyshev = Math.max(Math.abs(ChunkPos.getX(key) - pcx),
                    Math.abs(ChunkPos.getZ(key) - pcz));
            return pruneNow - flag.time > 1_800_000L || chebyshev > radius;
        });
    }

    private List<int[]> offsets(int radius) {
        List<int[]> cached = offsetsCache.get(radius);
        if (cached != null) {
            return cached;
        }
        List<int[]> list = new ArrayList<>();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                list.add(new int[]{dx, dz});
            }
        }
        list.sort(Comparator.comparingInt((int[] o) -> Math.abs(o[0]) + Math.abs(o[1]))
                .thenComparingInt(o -> o[0] * o[0] + o[1] * o[1]));
        offsetsCache.put(radius, list);
        return list;
    }

    private List<Area> place(List<Read> current, List<Area> previous) {
        int sim = sim();
        List<Obs> obs = new ArrayList<>();
        for (Read read : current) {
            if (!read.chunks.isEmpty()) {
                for (Long2ObjectMap.Entry<GeodeClock.Measure> entry : read.chunks.long2ObjectEntrySet()) {
                    obs.add(new Obs(read, ChunkPos.getX(entry.getLongKey()),
                            ChunkPos.getZ(entry.getLongKey()), entry.getValue()));
                }
            } else {
                obs.add(new Obs(read, read.geode.x() >> 4, read.geode.z() >> 4, read.m));
            }
        }
        List<Obs> strong = new ArrayList<>();
        List<Obs> weak = new ArrayList<>();
        double need = needed();
        for (Obs o : obs) {
            GeodeClock.Measure m = o.m();
            double adj = own.get(ChunkPos.asLong(o.cx(), o.cz())) * 1.5 + 0.1;
            boolean minedEligible = mined.get() && m.mined() >= 3 && m.confirmed() >= 2;
            if (minedEligible && m.known() && m.low() - adj >= need) {
                strong.add(o);
            } else if (m.confirmed() >= 1 && m.grew() == 0 && m.mined() == 0 && m.useful() >= 3
                    && m.high() < 0.5 && m.wrong() * 4 <= m.seen()) {
                weak.add(o);
            }
        }
        List<List<Obs>> clusters = new ArrayList<>();
        for (Obs o : strong) {
            List<Obs> home = null;
            for (List<Obs> cluster : clusters) {
                for (Obs member : cluster) {
                    if (Math.max(Math.abs(member.cx() - o.cx()),
                            Math.abs(member.cz() - o.cz())) <= 2 * sim) {
                        home = cluster;
                        break;
                    }
                }
                if (home != null) {
                    break;
                }
            }
            if (home == null) {
                home = new ArrayList<>();
                clusters.add(home);
            }
            home.add(o);
        }
        List<Area> out = new ArrayList<>();
        for (List<Obs> cluster : clusters) {
            int minX = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            int minZ = Integer.MAX_VALUE;
            int maxZ = Integer.MIN_VALUE;
            for (Obs o : cluster) {
                minX = Math.max(minX, o.cx() - sim);
                maxX = Math.min(maxX, o.cx() + sim);
                minZ = Math.max(minZ, o.cz() - sim);
                maxZ = Math.min(maxZ, o.cz() + sim);
            }
            if (minX > maxX || minZ > maxZ) {
                Obs best = cluster.get(0);
                for (Obs o : cluster) {
                    if (o.m().low() < best.m().low()) {
                        best = o;
                    }
                }
                minX = best.cx() - sim;
                maxX = best.cx() + sim;
                minZ = best.cz() - sim;
                maxZ = best.cz() + sim;
            }
            LinkedHashSet<Long> chunks = new LinkedHashSet<>();
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    chunks.add(ChunkPos.asLong(x, z));
                }
            }
            for (Obs w : weak) {
                chunks.removeIf(chunkKey -> Math.max(
                        Math.abs(ChunkPos.getX(chunkKey) - w.cx()),
                        Math.abs(ChunkPos.getZ(chunkKey) - w.cz())) <= sim);
            }
            if (chunks.isEmpty()) {
                continue;
            }
            Area area = new Area(chunks);
            Obs maxObs = null;
            Set<Read> distinct = new HashSet<>();
            int minedSum = 0;
            for (Obs o : cluster) {
                if (maxObs == null || o.m().hours() > maxObs.m().hours()) {
                    maxObs = o;
                }
                if (distinct.add(o.read())) {
                    minedSum += o.read().m.mined();
                }
            }
            area.hours = maxObs.m().hours();
            area.atLeast = maxObs.m().full();
            area.geodes = distinct.size();
            area.mined = minedSum;
            double sumX = 0.0;
            double sumZ = 0.0;
            for (long chunkKey : chunks) {
                sumX += ChunkPos.getX(chunkKey) * 16.0 + 8.0;
                sumZ += ChunkPos.getZ(chunkKey) * 16.0 + 8.0;
            }
            area.cx = sumX / chunks.size();
            area.cz = sumZ / chunks.size();
            for (Area prev : previous) {
                if (prev.chunks.equals(chunks)) {
                    area.shown = prev.shown;
                    area.verts = prev.verts;
                    area.colors = prev.colors;
                    area.quads = prev.quads;
                    area.quadCount = prev.quadCount;
                    area.edges = prev.edges;
                    area.edgeAlpha = prev.edgeAlpha;
                    area.edgeCount = prev.edgeCount;
                    area.builtFor = prev.builtFor;
                    break;
                }
            }
            long notifyKey = ChunkPos.asLong(((int) area.cx) >> 4, ((int) area.cz) >> 4);
            if (notify.get() && told.add(notifyKey)) {
                info(String.format(Locale.ROOT, "Sus area at %d %d: %s hours activity, %d geodes%s",
                        (int) area.cx, (int) area.cz, hours(area.hours, area.atLeast), area.geodes,
                        area.mined > 0 ? ", " + area.mined + " mined blocks" : ""));
            }
            out.add(area);
        }
        return out;
    }

    /** Light-leak scan: bright peaks and dug shafts inside predicted-solid rock. */
    private void addLights(ClientLevel level) {
        long now = System.currentTimeMillis();
        if (now - lightScan < 1000) {
            return;
        }
        lightScan = now;
        lightsIn.clear();
        if (client.player == null) {
            return;
        }
        int pcx = client.player.blockPosition().getX() >> 4;
        int pcz = client.player.blockPosition().getZ() >> 4;
        int radius = Math.min(16, client.options.renderDistance().get());
        LongArrayList sections = new LongArrayList(LightLeak.sections());
        sections.sort((a, b) -> {
            int da = Math.max(Math.abs(SectionPos.x(a) - pcx), Math.abs(SectionPos.z(a) - pcz));
            int db = Math.max(Math.abs(SectionPos.x(b) - pcx), Math.abs(SectionPos.z(b) - pcz));
            return Integer.compare(da, db);
        });
        int budget = 48;
        for (long sectionKey : sections) {
            int sx = SectionPos.x(sectionKey);
            int sz = SectionPos.z(sectionKey);
            if (Math.max(Math.abs(sx - pcx), Math.abs(sz - pcz)) > radius) {
                continue;
            }
            long[] counts = readSection(level, sectionKey);
            if (counts == null) {
                continue;
            }
            if (--budget <= 0) {
                break;
            }
            long[] acc = lightsIn.computeIfAbsent(ChunkPos.asLong(sx, sz), k -> new long[6]);
            for (int i = 1; i < 6; i++) {
                acc[i - 1] += counts[i];
            }
        }
        int thr = Math.max(2, 12 - sensitivity.getInt());
        for (Long2ObjectMap.Entry<long[]> entry : lightsIn.long2ObjectEntrySet()) {
            long[] c = entry.getValue();
            long score = c[0] * 6 + c[1] * 4 + c[2] * 2 + c[3] * 2;
            boolean dug = c[4] > 0;
            if (score < thr && !dug) {
                continue;
            }
            List<String> parts = new ArrayList<>();
            if (c[0] > 0) {
                parts.add(c[0] + " lantern(s)");
            }
            if (c[1] > 0) {
                parts.add(c[1] + " glowstone(s)");
            }
            if (c[2] > 0) {
                parts.add(c[2] + " torch(es)");
            }
            if (c[3] > 0) {
                parts.add(c[3] + " sea lantern(s)");
            }
            if (dug) {
                parts.add("a dug way to the sky");
            }
            flag(entry.getLongKey(), dug ? "Sus · dug to the sky" : "Sus · base lights",
                    String.join(", ", parts), true);
        }
    }

    /** Layout: [0]=stamp, [1]=15-peaks, [2]=14-peaks, [3]=10-peaks, [4]=13-peaks, [5]=dug shafts. */
    private long[] readSection(ClientLevel level, long sectionKey) {
        long stamp = LightLeak.when(sectionKey);
        long[] cached = sectionFinds.get(sectionKey);
        if (cached != null && cached[0] == stamp) {
            return cached;
        }
        int sx = SectionPos.x(sectionKey);
        int sy = SectionPos.y(sectionKey);
        int sz = SectionPos.z(sectionKey);
        int c15 = 0;
        int c14 = 0;
        int c10 = 0;
        int c13 = 0;
        int dug = 0;
        String biome = SeedWorld.biomeName(sx * 16 + 8, sy * 16 + 8, sz * 16 + 8);
        for (int y = 0; y < 16; y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    int bx = sx * 16 + x;
                    int by = sy * 16 + y;
                    int bz = sz * 16 + z;
                    int sky = LightLeak.sky(bx, by, bz);
                    int blk = LightLeak.block(bx, by, bz);
                    if (sky <= 0 && blk != 10 && blk < 13) {
                        continue;
                    }
                    if (sky > 0 && SeedWorld.density(bx, by, bz) > 0.0) {
                        ChunkAccess carved = SeedCarvers.in(bx >> 4, bz >> 4);
                        if (carved != null
                                && !carved.getBlockState(new BlockPos(bx, by, bz)).isAir()) {
                            dug++;
                        }
                    }
                    if (blk == 10 || blk >= 13) {
                        boolean peak = true;
                        for (Direction direction : Direction.values()) {
                            if (LightLeak.block(bx + direction.getStepX(), by + direction.getStepY(),
                                    bz + direction.getStepZ()) >= blk) {
                                peak = false;
                                break;
                            }
                        }
                        if (!peak) {
                            continue;
                        }
                        BlockState state = level.getBlockState(new BlockPos(bx, by, bz));
                        if (state.getLightEmission() > 0) {
                            continue;
                        }
                        if (blk == 15) {
                            c15++;
                        } else if (blk == 14) {
                            if (!biome.contains("lush")) {
                                c14++;
                            }
                        } else if (blk == 10) {
                            c10++;
                        } else if (!biome.contains("deep_dark")) {
                            c13++;
                        }
                    }
                }
            }
        }
        long[] result = {stamp, c15, c14, c10, c13, dug};
        sectionFinds.put(sectionKey, result);
        return result;
    }

    /** Geodes deep underground that stopped receiving light: someone camped nearby silently. */
    private void silentGeodes(List<Read> current) {
        long now = System.currentTimeMillis();
        int sim = sim();
        int pcx = client.player.blockPosition().getX() >> 4;
        int pcz = client.player.blockPosition().getZ() >> 4;
        Map<Long, Long> lastLight = new HashMap<>();
        int freshCount = 0;
        for (Read read : current) {
            long last = 0;
            for (long packed : read.geode.buddingBlocks()) {
                long sectionKey = SectionPos.asLong(
                        BlockPos.getX(packed) >> 4, BlockPos.getY(packed) >> 4, BlockPos.getZ(packed) >> 4);
                last = Math.max(last, LightLeak.when(sectionKey));
            }
            lastLight.put(BlockPos.asLong(read.geode.x(), read.geode.y(), read.geode.z()), last);
            if (now - last < 120_000L) {
                freshCount++;
            }
        }
        for (Read read : current) {
            long key = BlockPos.asLong(read.geode.x(), read.geode.y(), read.geode.z());
            long[] state = silent.computeIfAbsent(key, k -> new long[3]);
            state[2] = lastLight.getOrDefault(key, 0L);
            int chebyshev = Math.max(Math.abs((read.geode.x() >> 4) - pcx),
                    Math.abs((read.geode.z() >> 4) - pcz));
            boolean eligible = chebyshev <= sim - 1 && read.geode.y() < 16;
            if (!eligible) {
                state[0] = 0;
                state[1] = 0;
                continue;
            }
            if (state[1] == 0) {
                state[1] = now;
            }
            state[0] = now - state[1];
        }
        if (freshCount < 2) {
            return;
        }
        for (Read read : current) {
            long key = BlockPos.asLong(read.geode.x(), read.geode.y(), read.geode.z());
            long[] state = silent.get(key);
            if (state == null || state[0] < 45_000L) {
                continue;
            }
            if (state[2] >= state[1]) {
                continue;
            }
            GeodeClock.Measure m = read.m;
            if (m.known() && m.high() >= 1.0) {
                continue;
            }
            flag(ChunkPos.asLong(read.geode.x() >> 4, read.geode.z() >> 4),
                    "Sus · geode fully grown",
                    (state[0] / 1000) + " seconds silent · " + freshCount + " fresh lights", true);
        }
    }

    private void flag(long chunkKey, String name, String sub, boolean notifyNew) {
        Flag flag = flags.computeIfAbsent(chunkKey, k -> new Flag());
        if (notifyNew && told.add(chunkKey ^ 25214903917L)) {
            info(String.format(Locale.ROOT, "%s at %d %d: %s", name,
                    ChunkPos.getX(chunkKey) * 16 + 8, ChunkPos.getZ(chunkKey) * 16 + 8, sub));
        }
        flag.name = name;
        flag.sub = sub;
        flag.tagged = notifyNew || flag.tagged;
        flag.time = System.currentTimeMillis();
    }

    static String hours(double h, boolean full) {
        String text = h < 10.0
                ? String.format(Locale.ROOT, "%.1f", h)
                : String.valueOf(Math.round(h));
        return full ? text + "+" : text;
    }

    private int top(ClientLevel level, int x, int z) {
        return level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
    }

    private void build(ClientLevel level, Area area) {
        int key = area.chunks.hashCode() * 31 + (int) ticks + fill.getInt() * 7 + edge.getInt();
        if (area.builtFor == key && area.verts != null) {
            return;
        }
        area.builtFor = key;
        it.unimi.dsi.fastutil.floats.FloatArrayList verts = new it.unimi.dsi.fastutil.floats.FloatArrayList();
        it.unimi.dsi.fastutil.floats.FloatArrayList colors = new it.unimi.dsi.fastutil.floats.FloatArrayList();
        it.unimi.dsi.fastutil.ints.IntArrayList quads = new it.unimi.dsi.fastutil.ints.IntArrayList();
        Color rgb = color.color();
        for (long chunkKey : area.chunks) {
            int cx = ChunkPos.getX(chunkKey);
            int cz = ChunkPos.getZ(chunkKey);
            int base = verts.size() / 3;
            for (int lz = 0; lz <= 4; lz++) {
                for (int lx = 0; lx <= 4; lx++) {
                    int wx = cx * 16 + lx * 4;
                    int wz = cz * 16 + lz * 4;
                    verts.add(wx);
                    verts.add(top(level, wx, wz) + 0.06f);
                    verts.add(wz);
                    colors.add(rgb.r());
                    colors.add(rgb.g());
                    colors.add(rgb.b());
                }
            }
            for (int j = 0; j < 4; j++) {
                for (int i = 0; i < 4; i++) {
                    int a = base + j * 5 + i;
                    quads.add(a);
                    quads.add(a + 1);
                    quads.add(a + 6);
                    quads.add(a + 5);
                }
            }
        }
        it.unimi.dsi.fastutil.floats.FloatArrayList edges = new it.unimi.dsi.fastutil.floats.FloatArrayList();
        it.unimi.dsi.fastutil.floats.FloatArrayList alphas = new it.unimi.dsi.fastutil.floats.FloatArrayList();
        int edgeCount = 0;
        for (long chunkKey : area.chunks) {
            int cx = ChunkPos.getX(chunkKey);
            int cz = ChunkPos.getZ(chunkKey);
            // four sides: [dx, dz]
            int[][] sides = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] side : sides) {
                if (area.chunks.contains(ChunkPos.asLong(cx + side[0], cz + side[1]))) {
                    continue;
                }
                int x0;
                int x1;
                int z0;
                int z1;
                if (side[0] == 1) {
                    x0 = x1 = cx * 16 + 16;
                    z0 = cz * 16;
                    z1 = cz * 16 + 16;
                } else if (side[0] == -1) {
                    x0 = x1 = cx * 16;
                    z0 = cz * 16;
                    z1 = cz * 16 + 16;
                } else if (side[1] == 1) {
                    z0 = z1 = cz * 16 + 16;
                    x0 = cx * 16;
                    x1 = cx * 16 + 16;
                } else {
                    z0 = z1 = cz * 16;
                    x0 = cx * 16;
                    x1 = cx * 16 + 16;
                }
                for (int s = 0; s < 8; s++) {
                    int ax = x0 + (x1 - x0) * s / 8;
                    int az = z0 + (z1 - z0) * s / 8;
                    int bx = x0 + (x1 - x0) * (s + 1) / 8;
                    int bz = z0 + (z1 - z0) * (s + 1) / 8;
                    edges.add(ax);
                    edges.add(top(level, ax, az) + 0.12f);
                    edges.add(az);
                    edges.add(bx);
                    edges.add(top(level, bx, bz) + 0.12f);
                    edges.add(bz);
                    alphas.add(1.0f);
                    edgeCount++;
                }
            }
        }
        area.verts = verts.toFloatArray();
        area.colors = colors.toFloatArray();
        area.quads = quads.toIntArray();
        area.quadCount = quads.size() / 4;
        area.edges = edges.toFloatArray();
        area.edgeAlpha = alphas.toFloatArray();
        area.edgeCount = edgeCount;
    }

    @Override
    public void onRender(Render3D render) {
        ClientLevel level = client.level;
        if (level == null || client.player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        double t = (now % 100000L) / 1000.0;
        float pulse = 0.85f + 0.15f * (float) Math.sin(t * 1.6);
        Color base = color.color();
        for (Area area : areas) {
            build(level, area);
            float fillAlpha = fill.get() / 100.0f * area.shown * pulse;
            if (fillAlpha > 0.003f && area.verts != null) {
                Color fc = base.withAlpha((int) (255 * fillAlpha));
                for (int q = 0; q < area.quadCount; q++) {
                    int i0 = area.quads[q * 4] * 3;
                    int i1 = area.quads[q * 4 + 1] * 3;
                    int i2 = area.quads[q * 4 + 2] * 3;
                    int i3 = area.quads[q * 4 + 3] * 3;
                    render.quad(
                            area.verts[i0], area.verts[i0 + 1], area.verts[i0 + 2],
                            area.verts[i1], area.verts[i1 + 1], area.verts[i1 + 2],
                            area.verts[i2], area.verts[i2 + 1], area.verts[i2 + 2],
                            area.verts[i3], area.verts[i3 + 1], area.verts[i3 + 2],
                            fc);
                }
            }
            float edgeAlpha = edge.get() / 100.0f * area.shown;
            if (edgeAlpha > 0.003f && area.edges != null) {
                Color ec = base.withAlpha((int) (255 * edgeAlpha));
                for (int e = 0; e < area.edgeCount; e++) {
                    int i = e * 6;
                    render.line(
                            area.edges[i], area.edges[i + 1], area.edges[i + 2],
                            area.edges[i + 3], area.edges[i + 4], area.edges[i + 5],
                            ec);
                }
            }
        }
        int my = markerY.getInt();
        for (Long2ObjectMap.Entry<Flag> entry : flags.long2ObjectEntrySet()) {
            Flag flag = entry.getValue();
            if (flag.shown < 0.02f) {
                continue;
            }
            int cx = ChunkPos.getX(entry.getLongKey());
            int cz = ChunkPos.getZ(entry.getLongKey());
            double minX = cx * 16.0;
            double minZ = cz * 16.0;
            render.boxSides(minX, my, minZ, minX + 16.0, my + 1.0, minZ + 16.0,
                    base.withAlpha((int) (46 * flag.shown)));
            render.boxLines(minX, my, minZ, minX + 16.0, my + 1.0, minZ + 16.0,
                    base.withAlpha((int) (217 * flag.shown)));
        }
        if (showGeodes.get()) {
            Vec3 eye = client.player.position();
            Color glow = Color.fromPacked(0xFFB47FFF).withAlpha(128);
            for (Read read : reads.values()) {
                SeedGeodes.Geode geode = read.geode;
                double dist = eye.distanceTo(new Vec3(geode.x() + 0.5, geode.y() + 0.5, geode.z() + 0.5));
                float size = (float) Math.max(1.0, dist / 24.0) * 3.0f;
                render.billboardGlow(geode.x() + 0.5, geode.y() + 0.5, geode.z() + 0.5, size,
                        glow, glow.withAlpha(0), 10);
            }
        }
    }

    public static void renderHud(GuiGraphicsExtractor graphics) {
        SusChunks self = instance;
        if (self == null || !self.labels.get()) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.gui.screen() != null) {
            return;
        }
        List<int[]> placed = new ArrayList<>();
        int my = self.markerY.getInt();
        for (Long2ObjectMap.Entry<Flag> entry : self.flags.long2ObjectEntrySet()) {
            Flag flag = entry.getValue();
            if (!flag.tagged || flag.shown < 0.05f) {
                continue;
            }
            int cx = ChunkPos.getX(entry.getLongKey());
            int cz = ChunkPos.getZ(entry.getLongKey());
            long ageMinutes = (System.currentTimeMillis() - flag.time) / 60000L;
            String sub = ageMinutes > 0 ? flag.sub + " · " + ageMinutes + "m ago" : flag.sub;
            tag(graphics, mc, placed, cx * 16.0 + 8.0, my, cz * 16.0 + 8.0,
                    flag.name, sub, self.color.argb(), flag.shown);
        }
        Vec3 eye = mc.player.position();
        for (Read read : self.reads.values()) {
            SeedGeodes.Geode geode = read.geode;
            double distSq = eye.distanceToSqr(geode.x() + 0.5, geode.y() + 0.5, geode.z() + 0.5);
            if (distSq > 14400.0) {
                continue;
            }
            GeodeClock.Measure m = read.m;
            if (m.seen() == 0) {
                tag(graphics, mc, placed, geode.x() + 0.5, geode.y() + 0.5, geode.z() + 0.5,
                        "Geode · under the fake layer", "go below Y 16 near it to read it",
                        0xFF8C7FE0, 0.75f);
            } else if (m.known()) {
                String title = String.format(Locale.ROOT, "%.1fh~%sh",
                        m.low(), hours(m.hours(), m.full()));
                String sub = "grew " + m.grew() + " · mined " + m.mined();
                tag(graphics, mc, placed, geode.x() + 0.5, geode.y() + 0.5, geode.z() + 0.5,
                        title, sub, 0xFFB47FFF, 0.9f);
            }
        }
    }

    private static void tag(GuiGraphicsExtractor graphics, Minecraft mc, List<int[]> placed,
                            double wx, double wy, double wz, String title, String sub,
                            int rgb, float alpha) {
        CameraRenderState camera = ((GameRenderStateAccessor) mc.gameRenderer)
                .eradicate$getGameRenderState().levelRenderState.cameraRenderState;
        if (camera == null || !camera.initialized) {
            return;
        }
        Vector4f clip = new Vector4f(
                (float) (wx - camera.pos.x),
                (float) (wy - camera.pos.y),
                (float) (wz - camera.pos.z), 1.0f)
                .mul(camera.viewRotationMatrix).mul(camera.projectionMatrix);
        if (clip.w <= 0.0f) {
            return;
        }
        double ndcX = clip.x / clip.w;
        double ndcY = clip.y / clip.w;
        if (Math.abs(ndcX) > 1.0 || Math.abs(ndcY) > 1.0) {
            return;
        }
        int guiW = mc.getWindow().getGuiScaledWidth();
        int guiH = mc.getWindow().getGuiScaledHeight();
        int sx = (int) ((ndcX + 1.0) * 0.5 * guiW);
        int sy = (int) ((1.0 - ndcY) * 0.5 * guiH);
        int titleW = mc.font.width(title);
        int subW = sub == null || sub.isEmpty() ? 0 : mc.font.width(sub);
        int w = Math.max(titleW, subW) + 12;
        int h = sub == null || sub.isEmpty() ? 16 : 26;
        int x = sx - w / 2;
        int y = sy - h;
        for (int[] rect : placed) {
            if (x < rect[0] + rect[2] + 3 && x + w + 3 > rect[0]
                    && y < rect[1] + rect[3] + 2 && y + h + 2 > rect[1]) {
                return;
            }
        }
        placed.add(new int[]{x, y, w, h});
        int bgAlpha = (int) (185 * alpha);
        int borderAlpha = (int) (130 * alpha);
        int bg = bgAlpha << 24 | 1053208;
        int border = borderAlpha << 24 | (rgb & 0xFFFFFF);
        Draw.roundOutline(graphics, x, y, w, h, 4, border, bg);
        int textAlpha = (int) (255 * alpha);
        Draw.text(graphics, mc.font, title, x + 6, y + 4, textAlpha << 24 | 0xFFFFFF);
        if (sub != null && !sub.isEmpty()) {
            Draw.text(graphics, mc.font, sub, x + 6, y + 15, textAlpha << 24 | 0xAAAAAA);
        }
    }

    public String getInfoString() {
        if (!SeedWorld.ready()) {
            return "loading seed";
        }
        int knownReads = 0;
        for (Read read : reads.values()) {
            if (read.m.known()) {
                knownReads++;
            }
        }
        return areas.size() + " areas · " + knownReads + " geodes · " + lastWorking + " working";
    }

    public String report() {
        StringBuilder sb = new StringBuilder();
        for (Read read : reads.values()) {
            SeedGeodes.Geode geode = read.geode;
            GeodeClock.Measure m = read.m;
            sb.append(String.format(Locale.ROOT,
                    " [geode %d %d %d seen %d useful %d full %d grew %d empty %d mined %d confirmed %d wrong %d hours %.2f (%.2f-%.2f)]",
                    geode.x(), geode.y(), geode.z(), m.seen(), m.useful(), m.grownSpots(),
                    m.grew(), m.empty(), m.mined(), m.confirmed(), m.wrong(),
                    m.hours(), m.low(), m.high()));
        }
        for (Area area : areas) {
            StringBuilder chunkList = new StringBuilder();
            for (long chunkKey : area.chunks) {
                chunkList.append(String.format(Locale.ROOT, " %d,%d",
                        ChunkPos.getX(chunkKey), ChunkPos.getZ(chunkKey)));
            }
            sb.append(String.format(Locale.ROOT,
                    " {AREA %.0f %.0f chunks %d hours %.1f%s geodes %d:%s chunks}",
                    area.cx, area.cz, area.chunks.size(), area.hours,
                    area.atLeast ? "+" : "", area.geodes, chunkList));
        }
        return sb.toString();
    }

    private record Obs(Read read, int cx, int cz, GeodeClock.Measure m) {
    }

    private static final class Read {
        final SeedGeodes.Geode geode;
        GeodeClock.Measure m;
        long time;
        Long2ObjectOpenHashMap<GeodeClock.Measure> chunks;

        Read(SeedGeodes.Geode geode, GeodeClock.Measure measure, long time,
             Long2ObjectOpenHashMap<GeodeClock.Measure> chunks) {
            this.geode = geode;
            this.m = measure;
            this.time = time;
            this.chunks = chunks;
        }
    }

    private static final class Flag {
        String name = "";
        String sub = "";
        boolean tagged;
        long time;
        float shown;
    }

    private static final class Area {
        final Set<Long> chunks;
        double hours;
        boolean atLeast;
        int geodes;
        int mined;
        double cx;
        double cz;
        float shown = 1.0f;
        float[] verts;
        float[] colors;
        int[] quads;
        int quadCount;
        float[] edges;
        float[] edgeAlpha;
        int edgeCount;
        int builtFor = Integer.MIN_VALUE;

        Area(Set<Long> chunks) {
            this.chunks = chunks;
        }
    }
}
