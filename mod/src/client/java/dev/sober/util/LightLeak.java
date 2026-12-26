package dev.sober.util;

import it.unimi.dsi.fastutil.longs.Long2LongLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacketData;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/**
 * Shadow copy of the server-sent light nibble arrays (block + sky),
 * keyed by section. Tracks which blocks changed light between updates
 * so underground light anomalies (hidden bases, dug shafts) can be
 * spotted against the seed terrain. Only the lowest five sections
 * (y -64..15) are kept, matching the original tracker.
 */
public final class LightLeak {

    private static final Long2ObjectLinkedOpenHashMap<byte[]> BLOCK = new Long2ObjectLinkedOpenHashMap<>();
    private static final Long2ObjectLinkedOpenHashMap<byte[]> SKY = new Long2ObjectLinkedOpenHashMap<>();
    private static final Long2LongOpenHashMap WHEN = new Long2LongOpenHashMap();
    private static final ArrayDeque<long[]> FRESH = new ArrayDeque<>();
    private static final Long2ObjectOpenHashMap<long[]> CHANGED = new Long2ObjectOpenHashMap<>();

    private LightLeak() {
    }

    public static synchronized void clear() {
        BLOCK.clear();
        SKY.clear();
        WHEN.clear();
        FRESH.clear();
        CHANGED.clear();
    }

    public static synchronized void update(int chunkX, int chunkZ,
                                           ClientboundLightUpdatePacketData data, int minSectionY) {
        long now = System.currentTimeMillis();
        // Block light sections.
        List<byte[]> blockUpdates = data.getBlockUpdates();
        BitSet blockMask = data.getBlockYMask();
        int index = 0;
        for (int bit = blockMask.nextSetBit(0);
             bit >= 0 && index < blockUpdates.size();
             bit = blockMask.nextSetBit(bit + 1), index++) {
            int sectionY = minSectionY - 1 + bit;
            if (sectionY * 16 >= 16 || sectionY < -4) {
                continue;
            }
            long key = SectionPos.asLong(chunkX, sectionY, chunkZ);
            byte[] updated = blockUpdates.get(index).clone();
            byte[] previous = BLOCK.get(key);
            long[] changed = new long[0];
            if (previous != null) {
                it.unimi.dsi.fastutil.longs.LongArrayList diffs = new it.unimi.dsi.fastutil.longs.LongArrayList();
                for (int i = 0; i < 4096 && diffs.size() < 400; i++) {
                    if (nib(previous, i) == nib(updated, i)) {
                        continue;
                    }
                    diffs.add(BlockPos.asLong(
                            chunkX * 16 + (i & 15),
                            sectionY * 16 + (i >> 8),
                            chunkZ * 16 + ((i >> 4) & 15)));
                }
                changed = diffs.toLongArray();
            }
            BLOCK.putAndMoveToLast(key, updated);
            WHEN.put(key, now);
            FRESH.addLast(new long[]{key, now, changed.length});
            CHANGED.put(key, changed);
            while (BLOCK.size() > 6000) {
                long eldest = BLOCK.firstLongKey();
                BLOCK.removeFirst();
                WHEN.remove(eldest);
                CHANGED.remove(eldest);
            }
        }
        // Sky light sections.
        List<byte[]> skyUpdates = data.getSkyUpdates();
        BitSet skyMask = data.getSkyYMask();
        index = 0;
        for (int bit = skyMask.nextSetBit(0);
             bit >= 0 && index < skyUpdates.size();
             bit = skyMask.nextSetBit(bit + 1), index++) {
            int sectionY = minSectionY - 1 + bit;
            if (sectionY * 16 >= 16 || sectionY < -4) {
                continue;
            }
            SKY.putAndMoveToLast(SectionPos.asLong(chunkX, sectionY, chunkZ),
                    skyUpdates.get(index).clone());
            while (SKY.size() > 6000) {
                SKY.removeFirst();
            }
        }
        // Sections the server declares empty: zero light.
        BitSet emptyMask = data.getEmptyBlockYMask();
        for (int bit = emptyMask.nextSetBit(0); bit >= 0; bit = emptyMask.nextSetBit(bit + 1)) {
            int sectionY = minSectionY - 1 + bit;
            if (sectionY * 16 >= 16 || sectionY < -4) {
                continue;
            }
            long key = SectionPos.asLong(chunkX, sectionY, chunkZ);
            BLOCK.putAndMoveToLast(key, new byte[2048]);
            WHEN.put(key, now);
        }
    }

    private static int nib(byte[] data, int index) {
        int value = data[index >> 1];
        return (index & 1) != 0 ? (value >> 4) & 15 : value & 15;
    }

    public static synchronized long[] changed(long sectionKey) {
        long[] result = CHANGED.get(sectionKey);
        return result != null ? result : new long[0];
    }

    public static synchronized int sky(int x, int y, int z) {
        byte[] data = SKY.get(SectionPos.asLong(x >> 4, y >> 4, z >> 4));
        if (data == null) {
            return -1;
        }
        return nib(data, (y & 15) << 8 | (z & 15) << 4 | (x & 15));
    }

    public static synchronized int block(int x, int y, int z) {
        byte[] data = BLOCK.get(SectionPos.asLong(x >> 4, y >> 4, z >> 4));
        if (data == null) {
            return -1;
        }
        return nib(data, (y & 15) << 8 | (z & 15) << 4 | (x & 15));
    }

    public static synchronized List<long[]> fresh() {
        List<long[]> out = new ArrayList<>(FRESH);
        FRESH.clear();
        return out;
    }

    public static synchronized long when(long sectionKey) {
        return WHEN.get(sectionKey);
    }

    public static synchronized long[] sections() {
        return BLOCK.keySet().toLongArray();
    }

    public static synchronized int size() {
        return BLOCK.size();
    }
}
