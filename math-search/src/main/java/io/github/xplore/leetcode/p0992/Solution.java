package io.github.xplore.leetcode.p0992;

import java.util.*;
import java.math.*;

public class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        int n = nums.length;
        int[] freq = new int[n + 1];
        int left = 0, distinct = 0, res = 0;
        for (int right = 0; right < n; right++) {
            if (freq[nums[right]]++ == 0) {
                distinct++;
            }
            while (distinct > k) {
                if (--freq[nums[left++]] == 0) {
                    distinct--;
                }
            }
            res += right - left + 1;
        }
        return res;
    }
}
