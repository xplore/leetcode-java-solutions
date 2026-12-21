package io.github.xplore.leetcode.p0153;

import java.util.*;
import java.math.*;

// Approach: binary search comparing the middle with the right end.
// If middle > right, the minimum is on the right side; otherwise it is at middle or to its left.
// Time: O(log n), Space: O(1).
public class Solution {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] > nums[right]) left = middle + 1;
            else right = middle;
        }
        return nums[left];
    }
}
