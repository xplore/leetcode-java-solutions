package io.github.xplore.leetcode.p0034;

import java.util.*;
import java.math.*;

public class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = boundary(nums, target, false);
        if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
        return new int[]{first, boundary(nums, target, true) - 1};
    }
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
