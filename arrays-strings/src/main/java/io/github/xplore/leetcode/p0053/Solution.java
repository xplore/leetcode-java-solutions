package io.github.xplore.leetcode.p0053;

import java.util.*;
import java.math.*;

// Approach: Kadane's algorithm.
// Keep the best sum of a subarray ending at the current index (either extend the previous one or start fresh) and the overall best.
// Time: O(n), Space: O(1).
public class Solution {
    public int maxSubArray(int[] nums) {
        int ending = nums[0], best = nums[0];
        for (int numIndex = 1; numIndex < nums.length; numIndex++) {
            // Either extend the running subarray or start a new one at this element.
            ending = Math.max(nums[numIndex], ending + nums[numIndex]);
            // Track the best subarray seen anywhere.
            best = Math.max(best, ending);
        }
        return best;
    }
}
