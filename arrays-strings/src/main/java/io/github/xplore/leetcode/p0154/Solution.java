package io.github.xplore.leetcode.p0154;

import java.util.*;
import java.math.*;

public class Solution {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] < nums[right]) right = middle;
            else if (nums[middle] > nums[right]) left = middle + 1;
            else right--;
        }
        return nums[left];
    }
}
