package io.github.xplore.leetcode.p0213;

import java.util.*;
import java.math.*;

// Approach: the houses form a circle, so either skip the first or skip the last house; take the better of the two linear robberies.
// Time: O(n), Space: O(1).
public class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        // Rob houses 0..n-2 or 1..n-1.
        return Math.max(robRange(nums, 0, nums.length - 1), robRange(nums, 1, nums.length));
    }
    private int robRange(int[] nums, int start, int end) {
        int twoBack = 0, previous = 0;
        for (int index = start; index < end; index++) {
            // Linear House Robber: skip this house or take it plus the best from two back.
            int current = Math.max(previous, twoBack + nums[index]);
            twoBack = previous;
            previous = current;
        }
        return previous;
    }
}
