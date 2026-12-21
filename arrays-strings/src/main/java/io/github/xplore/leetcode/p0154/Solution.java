package io.github.xplore.leetcode.p0154;

import java.util.*;
import java.math.*;

// Approach: binary search like the no-duplicate version; when middle equals right we cannot decide, so shrink right by one.
// Time: O(log n) average, O(n) worst case, Space: O(1).
public class Solution {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] < nums[right]) right = middle;
            else if (nums[middle] > nums[right]) left = middle + 1;
            // Equal: cannot tell which side holds the minimum.
            else right--;
        }
        return nums[left];
    }
}
