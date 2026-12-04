package io.github.xplore.leetcode.p0164;

import java.util.*;
import java.math.*;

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
        long range = (long) maximum - minimum;
        long width = Math.max(1, (range + nums.length - 2) / (nums.length - 1));
        int count = (int) (range / width) + 1;
        int[] lows = new int[count], highs = new int[count];
        Arrays.fill(lows, Integer.MAX_VALUE);
        Arrays.fill(highs, Integer.MIN_VALUE);
        for (int value : nums) {
            int bucket = (int) (((long) value - minimum) / width);
            lows[bucket] = Math.min(lows[bucket], value);
            highs[bucket] = Math.max(highs[bucket], value);
        }
        int best = 0, previous = minimum;
        for (int i = 0; i < count; i++) {
            if (highs[i] == Integer.MIN_VALUE) continue;
            best = Math.max(best, lows[i] - previous);
            previous = highs[i];
        }
        return best;
    }
}
