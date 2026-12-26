package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.render.ShapeMode;
import dev.sober.setting.lite.ColorSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import io.eradicate.client.mixin.DataLayerStorageMapAccessor;
import io.eradicate.client.mixin.LayerLightStorageAccessor;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import net.minecraft.world.level.lighting.LevelLightEngine;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds torches, lanterns and other placed lights underground, through
 * walls, for base finding. Scans the client block-light nibble data around
 * you (budgeted per tick), then either marks the light sources or outlines
 * the whole lit area.
 */
public final class LightFinder extends Module {

    private record LitBlock(int x, int y, int z, int level) {
    }

    private static final int[][] DIRECTIONS = {
            {1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    private final NumberSetting maxY;
    private final NumberSetting minLight;
    private final NumberSetting range;
    private final NumberSetting maxBlocks;
    private final NumberSetting updateInterval;
    private final ModeSetting show;
    private final ModeSetting shapeMode;
    private final ColorSetting dimColor;
    private final ColorSetting brightColor;

    private List<LitBlock> litBlocks = List.of();
    private List<LitBlock> sources = List.of();
    private int timer;
    private long[] pendingKeys;
    private int pendingIndex;
    private int perTick = 1;
    private List<LitBlock> building;
    private boolean first;

    public LightFinder() {
        super("Light Finder",
                "Finds torches, lanterns and other placed lights underground, through walls, for base finding.",
                Category.BASE_FINDING);
        maxY = addSetting(new NumberSetting("Max Y", 0.0f, -64.0f, 320.0f));
        minLight = addSetting(new NumberSetting("Min Light", 1.0f, 1.0f, 15.0f));
        range = addSetting(new NumberSetting("Range", 8.0f, 1.0f, 32.0f));
        maxBlocks = addSetting(new NumberSetting("Max Blocks", 20000.0f, 100.0f, 100000.0f));
        updateInterval = addSetting(new NumberSetting("Update Interval", 20.0f, 1.0f, 200.0f));
        show = addSetting(new ModeSetting("Show", "Sources", "Sources", "Lit Area"));
        shapeMode = addSetting(new ModeSetting("Shape Mode", "Sides", "Sides", "Lines", "Both"));
        dimColor = addSetting(new ColorSetting("Dim Color", new Color(255, 170, 60, 40).argb()));
        brightColor = addSetting(new ColorSetting("Bright Color", new Color(255, 214, 90, 150).argb()));
        shapeMode.visibleWhen(() -> show.get().equals("Lit Area"));
    }

    @Override
    public void onEnable() {
        timer = 0;
        litBlocks = List.of();
        sources = List.of();
        pendingKeys = null;
        building = null;
        first = true;
    }

    @Override
    public void onDisable() {
        litBlocks = List.of();
        pendingKeys = null;
        building = null;
    }

    @Override
    public void onTick() {
        if (pendingKeys == null) {
            if (--timer > 0) {
                return;
            }
            Long2ObjectOpenHashMap<DataLayer> arrays = arrays();
            if (arrays == null) {
                timer = (int) updateInterval.get();
                return;
            }
            long[] keys = arrays.keySet().toLongArray();
            pendingKeys = keys;
            pendingIndex = 0;
            building = new ArrayList<>();
            if (first) {
                first = false;
                collectStep(keys.length);
            } else {
                int interval = Math.max(1, (int) updateInterval.get());
                perTick = Math.max(1, (keys.length + interval - 1) / interval);
            }
        }
        collectStep(perTick);
    }

    private Long2ObjectOpenHashMap<DataLayer> arrays() {
        try {
            LevelLightEngine engine = mc.level.getChunkSource().getLightEngine();
            Object listener = engine.getLayerListener(LightLayer.BLOCK);
            if (!(listener instanceof LayerLightSectionStorage)) {
                return null;
            }
            var storage = ((LayerLightStorageAccessor) listener).eradicate$getVisibleSectionData();
            if (storage == null) {
                return null;
            }
            return ((DataLayerStorageMapAccessor) storage).eradicate$getMap();
        } catch (Exception e) {
            return null;
        }
    }

    private void collectStep(int budget) {
        Long2ObjectOpenHashMap<DataLayer> arrays = arrays();
        if (arrays == null) {
            litBlocks = List.of();
            pendingKeys = null;
            timer = (int) updateInterval.get();
            return;
        }
        ChunkPos playerChunk = mc.player.chunkPosition();
        int pcx = playerChunk.x();
        int pcz = playerChunk.z();
        int rangeChunks = (int) range.get();
        int maxYSetting = (int) maxY.get();
        int minLightSetting = (int) minLight.get();
        int maxBlocksSetting = (int) maxBlocks.get();
        boolean capped = false;
        int end = Math.min(pendingKeys.length, pendingIndex + budget);
        while (pendingIndex < end && !capped) {
            long key = pendingKeys[pendingIndex++];
            DataLayer layer = arrays.get(key);
            if (layer == null) {
                continue;
            }
            int sx = sectionX(key);
            int sy = sectionY(key);
            int sz = sectionZ(key);
            if (sy >= maxYSetting) {
                continue;
            }
            if (Math.abs(sx - pcx) > rangeChunks || Math.abs(sz - pcz) > rangeChunks) {
                continue;
            }
            int baseX = sx << 4;
            int baseY = sy << 4;
            int baseZ = sz << 4;
            outer:
            for (int lx = 0; lx < 16; lx++) {
                for (int ly = 0; ly < 16; ly++) {
                    int y = baseY + ly;
                    if (y >= maxYSetting) {
                        break;
                    }
                    for (int lz = 0; lz < 16; lz++) {
                        int level = layer.get(lx, ly, lz);
                        if (level < minLightSetting) {
                            continue;
                        }
                        building.add(new LitBlock(baseX + lx, y, baseZ + lz, level));
                        if (building.size() >= maxBlocksSetting) {
                            capped = true;
                            break outer;
                        }
                    }
                }
            }
        }
        if (capped || pendingIndex >= pendingKeys.length) {
            finish(building);
            pendingKeys = null;
            building = null;
            timer = 0;
        }
    }

    private static int sectionX(long key) {
        return (int) (key >> 42);
    }

    private static int sectionY(long key) {
        return (int) ((key << 22) >> 42);
    }

    private static int sectionZ(long key) {
        return (int) ((key << 42) >> 42);
    }

    private void finish(List<LitBlock> list) {
        Long2IntOpenHashMap levels = new Long2IntOpenHashMap(list.size() * 2);
        for (LitBlock block : list) {
            levels.put(BlockPos.asLong(block.x(), block.y(), block.z()), block.level());
        }
        List<LitBlock> exposed = new ArrayList<>();
        List<LitBlock> sourceList = new ArrayList<>();
        for (LitBlock block : list) {
            boolean open = false;
            boolean brightest = block.level() >= 9;
            for (int[] dir : DIRECTIONS) {
                int neighbor = levels.getOrDefault(BlockPos.asLong(
                        block.x() + dir[0], block.y() + dir[1], block.z() + dir[2]), 0);
                if (neighbor == 0) {
                    open = true;
                }
                if (neighbor > block.level()) {
                    brightest = false;
                }
            }
            if (open) {
                exposed.add(block);
            }
            if (brightest) {
                sourceList.add(block);
            }
        }
        litBlocks = exposed;
        sources = sourceList;
    }

    @Override
    public void onRender(Render3D render) {
        if (show.get().equals("Sources")) {
            for (LitBlock block : sources) {
                float f = block.level() / 15.0f;
                Color fill = new Color(255, 214, 90, Math.round(90 + 80 * f));
                Color line = new Color(255, 236, 160, 230);
                render.box(block.x() + 0.2, block.y() + 0.2, block.z() + 0.2,
                        block.x() + 0.8, block.y() + 0.8, block.z() + 0.8,
                        fill, line, ShapeMode.Both);
                render.billboardGlow(block.x() + 0.5, block.y() + 0.5, block.z() + 0.5,
                        0.9 + 0.5 * f,
                        new Color(255, 200, 80, Math.round(110 * f)),
                        new Color(255, 160, 40, 0), 20);
            }
            return;
        }
        Color dim = Color.fromPacked(dimColor.argb());
        Color bright = Color.fromPacked(brightColor.argb());
        Color[] gradient = new Color[16];
        for (int level = 1; level < 16; level++) {
            gradient[level] = dim.lerp(bright, (level - 1) / 14.0);
        }
        ShapeMode shape = ShapeMode.valueOf(shapeMode.get());
        for (LitBlock block : litBlocks) {
            Color color = gradient[Math.max(1, Math.min(15, block.level()))];
            render.box(block.x(), block.y(), block.z(),
                    block.x() + 1, block.y() + 1, block.z() + 1, color, color, shape);
        }
    }
}
