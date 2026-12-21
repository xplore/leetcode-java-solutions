package io.github.xplore.leetcode.p1330;

import java.util.*;
import java.math.*;

// Approach: reversing a subarray only changes the two boundary differences. Compute the base sum, then the best gain from reversing a prefix, a suffix, or an inner segment (2 * (max of mins - min of maxes)).
// Time: O(n), Space: O(1).
public class Solution {
    public int maxValueAfterReverse(int[] nums) {
        int numsLength = nums.length;
        int base = 0;
        int gain = 0;
        // minMax = smallest pair-maximum, maxMin = largest pair-minimum.
        int minMax = Integer.MAX_VALUE, maxMin = Integer.MIN_VALUE;
        for (int index = 0; index + 1 < numsLength; index++) {
            int first = nums[index], second = nums[index + 1];
            base += Math.abs(first - second);
            minMax = Math.min(minMax, Math.max(first, second));
            maxMin = Math.max(maxMin, Math.min(first, second));
            // Reverse a prefix [0..i]: only the boundary after i changes.
            // reverse prefix [0..i]
            gain = Math.max(gain, Math.abs(nums[0] - second) - Math.abs(first - second));
            // Reverse a suffix [i+1..n-1]: only the boundary before it changes.
            // reverse suffix [i+1..n-1]
            gain = Math.max(gain, Math.abs(nums[numsLength - 1] - first) - Math.abs(first - second));
        }
        // Reverse a middle segment: gain from the best pair of disjoint adjacent pairs.
        if (numsLength > 1) gain = Math.max(gain, 2 * (maxMin - minMax));
        return base + gain;
    }
}
