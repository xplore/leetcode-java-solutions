package io.github.xplore.leetcode.p0164;

import java.util.*;
import java.math.*;

// Approach: bucket (pigeonhole) sort.
// The maximum gap is at least ceil(range / (n-1)), so only gaps between consecutive buckets matter; track each bucket's min and max.
// Time: O(n), Space: O(n).
import java.util.Arrays;
public class Solution {
    public int maximumGap(int[] nums) {
        if (nums.length < 2) return 0;
        int minimum = nums[0], maximum = nums[0];
        for (int value : nums) {
            minimum = Math.min(minimum, value);
            maximum = Math.max(maximum, value);
        }
        if (minimum == maximum) return 0;
        // Bucket width guarantees the answer is not inside a single bucket.
        long range = (long) maximum - minimum;
        long width = Math.max(1, (range + nums.length - 2) / (nums.length - 1));
        int bucketCount = (int) (range / width) + 1;
        int[] lows = new int[bucketCount], highs = new int[bucketCount];
        Arrays.fill(lows, Integer.MAX_VALUE);
        Arrays.fill(highs, Integer.MIN_VALUE);
        // Place each value in its bucket and keep the bucket's low and high.
        for (int value : nums) {
            int bucket = (int) (((long) value - minimum) / width);
            lows[bucket] = Math.min(lows[bucket], value);
            highs[bucket] = Math.max(highs[bucket], value);
        }
        int best = 0, previous = minimum;
        // Gap between this bucket's low and the previous non-empty bucket's high.
        for (int index = 0; index < bucketCount; index++) {
            if (highs[index] == Integer.MIN_VALUE) continue;
            best = Math.max(best, lows[index] - previous);
            previous = highs[index];
        }
        return best;
    }
}
