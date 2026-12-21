package io.github.xplore.leetcode.p0034;

import java.util.*;
import java.math.*;

// Approach: two binary searches (lower bound and upper bound) on the sorted array.
// Time: O(log n), Space: O(1).
public class Solution {
    public int[] searchRange(int[] nums, int target) {
        // First index with value >= target.
        int first = boundary(nums, target, false);
        if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
        // boundary(..., true) is the first index with value > target, so the last occurrence is one before it.
        return new int[]{first, boundary(nums, target, true) - 1};
    }
    // Binary search: when 'after' is true find the first index greater than target, otherwise the first greater or equal.
    private int boundary(int[] nums, int target, boolean after) {
        int low = 0, high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] < target || (after && nums[middle] == target)) low = middle + 1;
            else high = middle;
        }
        return low;
    }
}
