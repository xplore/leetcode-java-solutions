package io.github.xplore.leetcode.p0410;

import java.util.*;
import java.math.*;

// Approach: binary search on the answer (largest subarray sum); greedily count how many groups are needed for a given limit.
// Time: O(n log(sum)), Space: O(1).
public class Solution {
    public int splitArray(int[] nums, int groupCount) {
        // The answer lies between max element and the total sum.
        int low = 0, high = 0;
        for (int value : nums) {
            low = Math.max(low, value);
            high += value;
        }
        while (low < high) {
            int maxSum = low + (high - low) / 2;
            // Greedily pack elements; start a new group when the limit would be exceeded.
            int groups = 1, sum = 0;
            for (int value : nums) {
                if (sum + value > maxSum) {
                    groups++;
                    sum = value;
                } else sum += value;
            }
            // Feasible with at most m groups: try a smaller limit.
            if (groups <= groupCount) high = maxSum;
            else low = maxSum + 1;
        }
        return low;
    }
}
