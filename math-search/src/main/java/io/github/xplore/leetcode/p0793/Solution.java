package io.github.xplore.leetcode.p0793;

import java.util.*;
import java.math.*;

// Approach: trailing zeros of x! is monotonic in x, so binary search the smallest x with at least k zeros.
// The answer is 5 if exactly k zeros are possible, otherwise 0.
// Time: O(log^2 k), Space: O(1).
public class Solution {
    public int preimageSizeFZF(int zeroCount) {
        long low = 0, high = 5L * zeroCount + 5;
        while (low < high) {
            long mid = (low + high) >>> 1;
            if (zeros(mid) >= zeroCount) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return zeros(low) == zeroCount ? 5 : 0;
    }

    // Count factors of 5 in x!.
    private long zeros(long number) {
        long count = 0;
        while (number > 0) {
            number /= 5;
            count += number;
        }
        return count;
    }
}
