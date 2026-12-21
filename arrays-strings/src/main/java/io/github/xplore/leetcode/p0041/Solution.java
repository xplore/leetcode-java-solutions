package io.github.xplore.leetcode.p0041;

import java.util.*;
import java.math.*;

// Approach: cyclic sort - put every value v (1 <= v <= n) at index v-1 by swapping.
// The first index whose value is not index+1 reveals the smallest missing positive.
// Time: O(n), Space: O(1).
public class Solution {
    public int firstMissingPositive(int[] nums) {
        int numsLength = nums.length;
        // Place each number in its 'home' slot (value v belongs at index v - 1).
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            // Keep swapping while the current value is in range and its home slot does not already hold it.
            while (nums[numsIndex] > 0 && nums[numsIndex] <= numsLength && nums[nums[numsIndex] - 1] != nums[numsIndex]) {
                int destination = nums[numsIndex] - 1;
                int displaced = nums[destination];
                nums[destination] = nums[numsIndex];
                nums[numsIndex] = displaced;
            }
        }
        // The first slot with the wrong number tells us which positive is missing.
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            if (nums[numsIndex] != numsIndex + 1) return numsIndex + 1;
        }
        return numsLength + 1;
    }
}
