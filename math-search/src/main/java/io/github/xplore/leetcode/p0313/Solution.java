package io.github.xplore.leetcode.p0313;

import java.util.*;
import java.math.*;

// Approach: like Ugly Number II with k pointers; each prime keeps the position of its next multiplier.
// Time: O(n * k), Space: O(n + k).
public class Solution {
    public int nthSuperUglyNumber(int nth, int[] primes) {
        int[] values = new int[nth], positions = new int[primes.length];
        long[] candidates = new long[primes.length];
        values[0] = 1;
        for (int primeIndex = 0; primeIndex < primes.length; primeIndex++) candidates[primeIndex] = primes[primeIndex];
        for (int index = 1; index < nth; index++) {
            // The next ugly number is the smallest candidate.
            long next = Long.MAX_VALUE;
            for (long candidate : candidates) next = Math.min(next, candidate);
            values[index] = (int) next;
            // Advance every prime whose candidate was used.
            for (int primeIndex = 0; primeIndex < primes.length; primeIndex++) {
                if (candidates[primeIndex] == next) candidates[primeIndex] = (long) primes[primeIndex] * values[++positions[primeIndex]];
            }
        }
        return values[nth - 1];
    }
}
