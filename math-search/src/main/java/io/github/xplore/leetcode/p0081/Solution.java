package io.github.xplore.leetcode.p0081;

import java.util.*;
import java.math.*;

// Approach: binary search for a rotated array that may contain duplicates.
// When left, middle and right values are equal we cannot tell which half is sorted, so shrink both ends.
// Time: O(log n) average, O(n) worst case, Space: O(1).
public class Solution {
    public boolean search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] == target) return true;
            // Duplicates hide the sorted half: just shrink the window.
            if (nums[left] == nums[middle] && nums[middle] == nums[right]) {
                left++;
                right--;
            // Left half is sorted: check whether the target lies in it.
            } else if (nums[left] <= nums[middle]) {
                if (nums[left] <= target && target < nums[middle]) right = middle - 1;
                else left = middle + 1;
            // Otherwise the right half is sorted.
            } else {
                if (nums[middle] < target && target <= nums[right]) left = middle + 1;
                else right = middle - 1;
            }
        }
        return false;
    }
}
