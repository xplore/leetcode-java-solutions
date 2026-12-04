package io.github.xplore.leetcode.p0209;

import java.util.*;
import java.math.*;

public class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, sum = 0, best = nums.length + 1;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best > nums.length ? 0 : best;
    }
}
