package dev.sober.gui;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.zip.CRC32;

/**
 * Short shareable profile codes: a set of catalogue names encoded as a
 * combinadic rank plus a 16-bit CRC, rendered in a 64-symbol alphabet
 * (prefixed with {@code ~} in the clipboard format, optionally preceded
 * by {@code alias:}).
 */
final class PublicCodes {

    private static final String DIGITS =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_";

    private PublicCodes() {
    }

    /** Validates a share alias: 3-26 lowercase letters/digits/-/_ not starting with the full-code prefix. */
    static String clean(String s) {
        String cleaned = s.strip().toLowerCase(Locale.ROOT);
        if (!cleaned.matches("[a-z0-9][a-z0-9_-]{2,25}") || cleaned.startsWith("sober-1-")) {
            throw new IllegalArgumentException("invalid alias");
        }
        return cleaned;
    }

    static String envelope(String alias, Profiles.Slot slot) {
        return clean(alias) + ":" + slot.code();
    }

    static BigInteger choose(int n, int k) {
        if (k < 0 || k > n) {
            return BigInteger.ZERO;
        }
        BigInteger result = BigInteger.ONE;
        int lim = Math.min(k, n - k);
        for (int i = 1; i <= lim; i++) {
            result = result.multiply(BigInteger.valueOf((long) n - i + 1))
                    .divide(BigInteger.valueOf(i));
        }
        return result;
    }

    static int check(List<String> catalog, BigInteger value) {
        CRC32 crc = new CRC32();
        String text = String.join("\n", catalog) + value.toString(16);
        crc.update(text.getBytes(StandardCharsets.UTF_8));
        return (int) crc.getValue() & 65535;
    }

    static String compact(List<String> catalog, Set<String> set) {
        BigInteger rank = BigInteger.ZERO;
        int picked = 0;
        for (int i = 0; i < catalog.size(); i++) {
            if (set.contains(catalog.get(i))) {
                picked++;
                rank = rank.add(choose(i, picked));
            }
        }
        if (picked != set.size()) {
            throw new IllegalArgumentException("set outside catalogue");
        }
        for (int k = 0; k < picked; k++) {
            rank = rank.add(choose(catalog.size(), k));
        }
        BigInteger value = rank.shiftLeft(16).add(BigInteger.valueOf(check(catalog, rank)));
        StringBuilder out = new StringBuilder();
        while (value.signum() != 0 || out.length() < 3) {
            out.append(DIGITS.charAt(value.intValue() & 63));
            value = value.shiftRight(6);
        }
        return out.reverse().toString();
    }

    static Set<String> decode(List<String> catalog, String code) {
        if (!code.startsWith("~") || code.length() < 4 || code.length() > 64) {
            throw new IllegalArgumentException("bad short code");
        }
        BigInteger value = BigInteger.ZERO;
        for (int i = 1; i < code.length(); i++) {
            int digit = DIGITS.indexOf(code.charAt(i));
            if (digit < 0) {
                throw new IllegalArgumentException("bad short code digit");
            }
            value = value.shiftLeft(6).add(BigInteger.valueOf(digit));
        }
        BigInteger rank = value.shiftRight(16);
        int n = catalog.size();
        if (rank.bitLength() > n || check(catalog, rank) != (value.intValue() & 65535)) {
            throw new IllegalArgumentException("short code checksum mismatch");
        }
        int k = 0;
        while (true) {
            BigInteger bucket = choose(n, k);
            if (rank.compareTo(bucket) < 0) {
                break;
            }
            rank = rank.subtract(bucket);
            k++;
        }
        Set<String> result = new TreeSet<>();
        for (int i = n - 1; i >= 0 && k > 0; i--) {
            BigInteger bucket = choose(i, k);
            if (rank.compareTo(bucket) >= 0) {
                result.add(catalog.get(i));
                rank = rank.subtract(bucket);
                k--;
            }
        }
        if (!compact(catalog, result).equals(code.substring(1))) {
            throw new IllegalArgumentException("short code does not round-trip");
        }
        return result;
    }
}
