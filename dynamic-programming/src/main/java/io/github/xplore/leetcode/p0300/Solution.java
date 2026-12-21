package io.github.xplore.leetcode.p0300;

import java.util.*;
import java.math.*;

// Approach: patience sorting; tails[i] = smallest tail of an increasing subsequence of length i+1.
// Binary search the position for each value.
// Time: O(n log n), Space: O(n).
public class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int length = 0;
        for (int value : nums) {
            int low = 0, high = length;
            // Find the first tail that is >= value.
            while (low < high) {
                int middle = low + (high - low) / 2;
                if (tails[middle] < value) low = middle + 1;
                else high = middle;
            }
            tails[low] = value;
            // Extended the longest subsequence.
            if (low == length) length++;
        }
        return length;
    }
}
