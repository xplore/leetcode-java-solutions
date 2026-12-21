package io.github.xplore.leetcode.p0719;

import java.util.*;
import java.math.*;

// Approach: binary search on the distance; count pairs with difference <= mid using two pointers on the sorted array.
// Time: O(n log(max - min)), Space: O(1).
public class Solution {
    public int smallestDistancePair(int[] nums, int rank) {
        java.util.Arrays.sort(nums);
        int numsLength = nums.length, low = 0, high = nums[numsLength - 1] - nums[0];
        while (low < high) {
            int mid = (low + high) >>> 1, count = 0;
            for (int left = 0, right = 1; right < numsLength; right++) {
                // Shrink the window until the difference is within mid.
                while (nums[right] - nums[left] > mid) left++;
                // All pairs (left..right-1, right) are within mid.
                count += right - left;
            }
            if (count >= rank) high = mid; else low = mid + 1;
        }
        return low;
    }
}
