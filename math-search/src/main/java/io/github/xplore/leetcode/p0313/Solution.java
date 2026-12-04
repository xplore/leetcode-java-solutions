package io.github.xplore.leetcode.p0313;

import java.util.*;
import java.math.*;

public class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] values = new int[n], positions = new int[primes.length];
        long[] candidates = new long[primes.length];
        values[0] = 1;
        for (int j = 0; j < primes.length; j++) candidates[j] = primes[j];
        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;
            for (long candidate : candidates) next = Math.min(next, candidate);
            values[i] = (int) next;
            for (int j = 0; j < primes.length; j++) {
                if (candidates[j] == next) candidates[j] = (long) primes[j] * values[++positions[j]];
            }
        }
        return values[n - 1];
    }
}
