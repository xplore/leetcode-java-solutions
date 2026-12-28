package io.github.xplore.leetcode.p1622;

import java.util.*;
import java.math.*;

// Approach: Keep a global affine transform value -> value * multiplier + adder (mod p). Store each appended value
// in normalized form so that applying the current transform yields it; undo uses precomputed modular inverses.
// Time: O(1) per operation, Space: O(n)
import java.util.*;

public class Fancy {
    private static final long MODULUS = 1_000_000_007L;
    private static final int MAX_MULTIPLIER = 100;
    // Modular inverses of 1..100, computed once
    private static final long[] INVERSES = new long[MAX_MULTIPLIER + 1];

    static {
        for (int number = 1; number <= MAX_MULTIPLIER; number++) {
            INVERSES[number] = powerMod(number, MODULUS - 2);
        }
    }

    private static long powerMod(long base, long exponent) {
        long result = 1;
        long current = base % MODULUS;
        while (exponent > 0) {
            // Multiply in the current square when the bit is set
            if ((exponent & 1) == 1) {
                result = result * current % MODULUS;
            }
            current = current * current % MODULUS;
            exponent >>= 1;
        }
        return result;
    }

    private long[] normalizedValues;
    private int size;
    private long totalMultiplier;
    private long totalAdder;
    private long inverseTotalMultiplier;

    public Fancy() {
        normalizedValues = new long[16];
        size = 0;
        totalMultiplier = 1;
        totalAdder = 0;
        inverseTotalMultiplier = 1;
    }

    public void append(int val) {
        // Grow storage by doubling when full
        if (size == normalizedValues.length) {
            normalizedValues = Arrays.copyOf(normalizedValues, size * 2);
        }
        // Normalize so that applying the current transform returns val
        long shifted = ((long) val - totalAdder + MODULUS) % MODULUS;
        normalizedValues[size++] = shifted * inverseTotalMultiplier % MODULUS;
    }

    public void addAll(int inc) {
        totalAdder = (totalAdder + inc) % MODULUS;
    }

    public void multAll(int m) {
        // Both the multiplier and the adder scale; the inverse tracks the multiplier
        totalMultiplier = totalMultiplier * m % MODULUS;
        totalAdder = totalAdder * m % MODULUS;
        inverseTotalMultiplier = inverseTotalMultiplier * INVERSES[m] % MODULUS;
    }

    public int getIndex(int idx) {
        if (idx < 0 || idx >= size) {
            return -1;
        }
        // Apply the global transform to the stored value
        return (int) ((normalizedValues[idx] * totalMultiplier + totalAdder) % MODULUS);
    }
}
