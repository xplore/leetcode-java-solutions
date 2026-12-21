package io.github.xplore.leetcode.p0033;

import java.util.*;
import java.math.*;

// Approach: modified binary search.
// At each step one half of the range is sorted; we check whether the target lies in that sorted half and discard the other half.
// Time: O(log n), Space: O(1).
public class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] == target) return middle;
            // Left half is sorted.
            if (nums[left] <= nums[middle]) {
                if (nums[left] <= target && target < nums[middle]) right = middle - 1;
                else left = middle + 1;
            // Right half is sorted.
            } else {
                if (nums[middle] < target && target <= nums[right]) left = middle + 1;
                else right = middle - 1;
            }
        }
        return -1;
    }
}
