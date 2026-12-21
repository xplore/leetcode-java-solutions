package io.github.xplore.leetcode.p0878;

import java.util.*;
import java.math.*;

// Approach: binary search the answer; count of magical numbers <= x is x/a + x/b - x/lcm(a, b) (inclusion-exclusion).
// Time: O(log(n * min(a, b))), Space: O(1).
public class Solution {
    public int nthMagicalNumber(int nth, int first, int second) {
        final long MOD = 1_000_000_007L;
        long group = gcd(first, second);
        // Least common multiple of a and b.
        long left = (long) first / group * second;
        long low = Math.min(first, second), high = (long) nth * low;
        while (low < high) {
            long mid = (low + high) >>> 1;
            // Count of numbers <= mid divisible by a or b.
            if (mid / first + mid / second - mid / left >= nth) high = mid;
            else low = mid + 1;
        }
        return (int) (low % MOD);
    }

    private long gcd(long dividend, long divisor) {
        while (divisor != 0) {
            long target = dividend % divisor;
            dividend = divisor;
            divisor = target;
        }
        return dividend;
    }
}
