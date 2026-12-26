package dev.sober.util.netherite;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Reads raw chunk-section packets off the wire and flags sections whose
 * block palette still contains the target state (ancient debris) even
 * though no cell in the section actually uses it — the fingerprint of a
 * disguised debris block the server never showed the client.
 */
public final class HiddenDebrisScanner {

    private static final int BLOCK_VALUES = 4096;
    private static final int BIOME_VALUES = 64;
    private static final int BLOCK_PALETTE_BITS = 8;
    private static final int BIOME_PALETTE_BITS = 3;

    /** paletteHasTarget: the palette (or direct stream) may hold the target. targetUnused: no cell referenced it. */
    record PaletteRead(boolean paletteHasTarget, boolean targetUnused) {
        boolean hiddenTarget() {
            return paletteHasTarget && targetUnused;
        }
    }

    private HiddenDebrisScanner() {
    }

    public static List<Integer> findHiddenSections(ClientboundLevelChunkPacketData data,
                                                   int sectionCount, int minSectionY, int targetStateId) {
        Objects.requireNonNull(data, "data");
        if (targetStateId < 0) {
            throw new IllegalArgumentException("targetStateId must be non-negative");
        }
        FriendlyByteBuf buf = data.getReadBuffer();
        try {
            List<Integer> found = scanSections(buf, sectionCount, minSectionY, targetStateId);
            return buf.readableBytes() == 0 ? found : List.of();
        } catch (RuntimeException e) {
            return List.of();
        } finally {
            buf.release();
        }
    }

    static List<Integer> scanSections(FriendlyByteBuf buf, int sectionCount,
                                      int minSectionY, int targetStateId) {
        Objects.requireNonNull(buf, "buf");
        if (sectionCount < 0 || targetStateId < 0) {
            throw new IllegalArgumentException("invalid section scan arguments");
        }
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < sectionCount; i++) {
            int nonEmpty = buf.readUnsignedShort();
            PaletteRead blocks = readPalette(buf, BLOCK_VALUES, BLOCK_PALETTE_BITS, 4, targetStateId);
            readPalette(buf, BIOME_VALUES, BIOME_PALETTE_BITS, 1, 1);
            if (nonEmpty > 0 && blocks.hiddenTarget()) {
                out.add(minSectionY + i);
            }
        }
        return List.copyOf(out);
    }

    private static PaletteRead readPalette(FriendlyByteBuf buf, int values, int maxBits,
                                           int minBits, int target) {
        int bits = buf.readUnsignedByte();
        int paletteBits;
        int[] palette;
        if (bits == 0) {
            paletteBits = 0;
            palette = new int[]{buf.readVarInt()};
        } else if (bits <= maxBits) {
            paletteBits = Math.max(minBits, bits);
            int size = buf.readVarInt();
            if (size <= 0 || size > (1 << paletteBits)) {
                throw new IllegalArgumentException("invalid local palette size");
            }
            palette = new int[size];
            for (int i = 0; i < size; i++) {
                palette[i] = buf.readVarInt();
            }
        } else {
            paletteBits = bits;
            if (bits > 30) {
                throw new IllegalArgumentException("direct palette is too wide");
            }
            palette = null;
        }

        int perLong = paletteBits == 0 ? values : 64 / paletteBits;
        if (paletteBits != 0 && perLong == 0) {
            throw new IllegalArgumentException("invalid palette storage width");
        }
        int longs = (values + perLong - 1) / perLong;
        long byteLen = (long) longs * 8;
        if (byteLen > buf.readableBytes()) {
            throw new IndexOutOfBoundsException("truncated palette data");
        }

        boolean hasTarget = palette == null || contains(palette, target);
        if (!hasTarget) {
            buf.skipBytes((int) byteLen);
            return new PaletteRead(false, true);
        }

        int count = 0;
        if (paletteBits == 0) {
            if (palette[0] == target) {
                count = values;
            }
        } else {
            int start = buf.readerIndex();
            long mask = (1L << paletteBits) - 1;
            for (int i = 0; i < values; i++) {
                int word = (int) (start + (long) (i / perLong) * 8);
                int index = (int) ((buf.getLong(word) >>> ((i % perLong) * paletteBits)) & mask);
                int value = palette == null ? index : paletteValue(palette, index);
                if (value == target) {
                    count++;
                }
            }
        }
        buf.skipBytes((int) byteLen);
        return new PaletteRead(true, count == 0);
    }

    private static int paletteValue(int[] palette, int index) {
        if (index < 0 || index >= palette.length) {
            throw new IllegalArgumentException("packed palette index is invalid");
        }
        return palette[index];
    }

    private static boolean contains(int[] palette, int target) {
        for (int value : palette) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }
}
