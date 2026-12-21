package io.github.xplore.leetcode.p0162;

import java.util.*;
import java.math.*;

// Approach: binary search on the slope.
// If nums[middle] < nums[middle+1] a peak exists on the right, otherwise at middle or to the left.
// Time: O(log n), Space: O(1).
public class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] < nums[middle + 1]) left = middle + 1;
            else right = middle;
        }
        return left;
    }
}
