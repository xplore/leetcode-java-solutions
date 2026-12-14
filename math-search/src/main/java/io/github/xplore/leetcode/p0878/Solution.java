package io.github.xplore.leetcode.p0878;

import java.util.*;
import java.math.*;

public class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
        final long MOD = 1_000_000_007L;
        long g = gcd(a, b);
        long l = (long) a / g * b;
        long lo = Math.min(a, b), hi = (long) n * lo;
        while (lo < hi) {
            long mid = (lo + hi) >>> 1;
            if (mid / a + mid / b - mid / l >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int) (lo % MOD);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
}
