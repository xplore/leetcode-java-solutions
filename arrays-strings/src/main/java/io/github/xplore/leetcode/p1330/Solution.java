package io.github.xplore.leetcode.p1330;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxValueAfterReverse(int[] nums) {
        int n = nums.length;
        int base = 0;
        int gain = 0;
        int minMax = Integer.MAX_VALUE, maxMin = Integer.MIN_VALUE;
        for (int i = 0; i + 1 < n; i++) {
            int a = nums[i], b = nums[i + 1];
            base += Math.abs(a - b);
            minMax = Math.min(minMax, Math.max(a, b));
            maxMin = Math.max(maxMin, Math.min(a, b));
            // reverse prefix [0..i]
            gain = Math.max(gain, Math.abs(nums[0] - b) - Math.abs(a - b));
            // reverse suffix [i+1..n-1]
            gain = Math.max(gain, Math.abs(nums[n - 1] - a) - Math.abs(a - b));
        }
        if (n > 1) gain = Math.max(gain, 2 * (maxMin - minMax));
        return base + gain;
    }
}
