package io.github.xplore.leetcode.p0992;

import java.util.*;
import java.math.*;

// Approach: exactly(k) = atMost(k) - atMost(k - 1); atMost uses a sliding window with a frequency array.
// Time: O(n), Space: O(n).
public class Solution {
    public int subarraysWithKDistinct(int[] nums, int distinctLimit) {
        return atMost(nums, distinctLimit) - atMost(nums, distinctLimit - 1);
    }

    private int atMost(int[] nums, int distinctLimit) {
        int numsLength = nums.length;
        int[] freq = new int[numsLength + 1];
        int left = 0, distinct = 0, res = 0;
        for (int right = 0; right < numsLength; right++) {
            if (freq[nums[right]]++ == 0) {
                distinct++;
            }
            // Too many distinct values: shrink from the left.
            while (distinct > distinctLimit) {
                if (--freq[nums[left++]] == 0) {
                    distinct--;
                }
            }
            // All subarrays ending at 'right' that start at or after 'left'.
            res += right - left + 1;
        }
        return res;
    }
}
