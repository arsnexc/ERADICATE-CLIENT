package dev.sober.util;

import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.DensityFunctions;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Wraps a density function so Interpolated and FlatCache marker nodes
 * evaluate exactly per point instead of from the coarse 4x8x4 / 4x4
 * cell grid — needed to reproduce vanilla terrain solidity at
 * arbitrary block coordinates from a seed.
 */
public final class ExactDensity {

    private ExactDensity() {
    }

    public static DensityFunction of(DensityFunction function) {
        return function.mapAll(ExactDensity::apply);
    }

    private static DensityFunction apply(DensityFunction function) {
        if (function instanceof DensityFunctions.MarkerOrMarked marker) {
            // Marker.Type is not accessible outside its nest; compare by enum name.
            String type = ((Enum<?>) marker.type()).name();
            if (type.equals("Interpolated")) {
                return new Interpolated(marker.wrapped());
            }
            if (type.equals("FlatCache")) {
                return new Flat(marker.wrapped());
            }
        }
        return function;
    }

    static long key(int x, int y, int z) {
        return ((long) x & 67108863L) << 38 | ((long) y & 4095L) << 26 | ((long) z & 67108863L);
    }

    static double lerp(double t, double a, double b) {
        return a + (b - a) * t;
    }

    /** Interpolated marker: trilinear blend of the 8 cell corners, evaluated exactly. */
    static final class Interpolated implements DensityFunction {
        private final DensityFunction wrapped;
        private final ConcurrentHashMap<Long, Double> corners = new ConcurrentHashMap<>();

        Interpolated(DensityFunction wrapped) {
            this.wrapped = wrapped;
        }

        private double corner(int x, int y, int z) {
            long key = ExactDensity.key(x, y, z);
            Double cached = corners.get(key);
            if (cached != null) {
                return cached;
            }
            double value = wrapped.compute(new DensityFunction.SinglePointContext(x * 4, y * 8, z * 4));
            if (corners.size() > 1_500_000) {
                corners.clear();
            }
            corners.put(key, value);
            return value;
        }

        @Override
        public double compute(FunctionContext context) {
            int x = context.blockX();
            int y = context.blockY();
            int z = context.blockZ();
            int cx = Math.floorDiv(x, 4);
            int cy = Math.floorDiv(y, 8);
            int cz = Math.floorDiv(z, 4);
            double tx = (x - cx * 4) / 4.0;
            double ty = (y - cy * 8) / 8.0;
            double tz = (z - cz * 4) / 4.0;
            double c000 = corner(cx, cy, cz);
            double c100 = corner(cx + 1, cy, cz);
            double c010 = corner(cx, cy + 1, cz);
            double c110 = corner(cx + 1, cy + 1, cz);
            double c001 = corner(cx, cy, cz + 1);
            double c101 = corner(cx + 1, cy, cz + 1);
            double c011 = corner(cx, cy + 1, cz + 1);
            double c111 = corner(cx + 1, cy + 1, cz + 1);
            return ExactDensity.lerp(tz,
                    ExactDensity.lerp(ty,
                            ExactDensity.lerp(tx, c000, c100),
                            ExactDensity.lerp(tx, c010, c110)),
                    ExactDensity.lerp(ty,
                            ExactDensity.lerp(tx, c001, c101),
                            ExactDensity.lerp(tx, c011, c111)));
        }

        @Override
        public void fillArray(double[] output, ContextProvider contextProvider) {
            contextProvider.fillAllDirectly(output, this);
        }

        @Override
        public KeyDispatchDataCodec<? extends DensityFunction> codec() {
            return wrapped.codec();
        }

        @Override
        public DensityFunction mapAll(Visitor visitor) {
            return visitor.apply(new Interpolated(wrapped.mapAll(visitor)));
        }

        @Override
        public DensityFunction mapChildren(Visitor visitor) {
            return visitor.apply(new Interpolated(wrapped.mapChildren(visitor)));
        }

        @Override
        public double minValue() {
            return wrapped.minValue();
        }

        @Override
        public double maxValue() {
            return wrapped.maxValue();
        }
    }

    /** FlatCache marker: one exact sample per 4x4 column cell. */
    static final class Flat implements DensityFunction {
        private final DensityFunction wrapped;
        private final ConcurrentHashMap<Long, Double> cells = new ConcurrentHashMap<>();

        Flat(DensityFunction wrapped) {
            this.wrapped = wrapped;
        }

        @Override
        public double compute(FunctionContext context) {
            int cx = Math.floorDiv(context.blockX(), 4);
            int cz = Math.floorDiv(context.blockZ(), 4);
            long key = ExactDensity.key(cx, 0, cz);
            Double cached = cells.get(key);
            if (cached != null) {
                return cached;
            }
            double value = wrapped.compute(new DensityFunction.SinglePointContext(cx * 4, 0, cz * 4));
            if (cells.size() > 500_000) {
                cells.clear();
            }
            cells.put(key, value);
            return value;
        }

        @Override
        public void fillArray(double[] output, ContextProvider contextProvider) {
            contextProvider.fillAllDirectly(output, this);
        }

        @Override
        public KeyDispatchDataCodec<? extends DensityFunction> codec() {
            return wrapped.codec();
        }

        @Override
        public DensityFunction mapAll(Visitor visitor) {
            return visitor.apply(new Flat(wrapped.mapAll(visitor)));
        }

        @Override
        public DensityFunction mapChildren(Visitor visitor) {
            return visitor.apply(new Flat(wrapped.mapChildren(visitor)));
        }

        @Override
        public double minValue() {
            return wrapped.minValue();
        }

        @Override
        public double maxValue() {
            return wrapped.maxValue();
        }
    }
}
