package io.github.xplore.leetcode.p0719;

import java.util.*;
import java.math.*;

public class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        java.util.Arrays.sort(nums);
        int n = nums.length, lo = 0, hi = nums[n - 1] - nums[0];
        while (lo < hi) {
            int mid = (lo + hi) >>> 1, count = 0;
            for (int left = 0, right = 1; right < n; right++) {
                while (nums[right] - nums[left] > mid) left++;
                count += right - left;
            }
            if (count >= k) hi = mid; else lo = mid + 1;
        }
        return lo;
    }
}
